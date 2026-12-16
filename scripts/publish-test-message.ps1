param(
    [string]$ManagementUrl = 'http://localhost:15672',
    [string]$Username = $env:RABBITMQ_USER,
    [string]$Password = $env:RABBITMQ_PASSWORD
)

$ErrorActionPreference = 'Stop'
if ([string]::IsNullOrWhiteSpace($Username)) { $Username = 'practice' }
if ([string]::IsNullOrWhiteSpace($Password)) { $Password = 'practice' }

$credentialBytes = [Text.Encoding]::UTF8.GetBytes("${Username}:${Password}")
$headers = @{ Authorization = 'Basic ' + [Convert]::ToBase64String($credentialBytes) }
$api = $ManagementUrl.TrimEnd('/') + '/api'
$queue = @{ durable = $true; auto_delete = $false; arguments = @{} } | ConvertTo-Json -Compress
$message = @{
    properties = @{}
    routing_key = 'test-queue'
    payload = 'Hello, RabbitMQ!'
    payload_encoding = 'string'
} | ConvertTo-Json -Compress

Invoke-RestMethod -Method Put -Uri "$api/queues/%2F/test-queue" -Headers $headers -ContentType 'application/json' -Body $queue | Out-Null
$result = Invoke-RestMethod -Method Post -Uri "$api/exchanges/%2F/amq.default/publish" -Headers $headers -ContentType 'application/json' -Body $message
if (-not $result.routed) { throw 'RabbitMQ did not route the message to test-queue.' }
$result

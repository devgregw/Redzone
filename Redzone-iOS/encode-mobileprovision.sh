#!/bin/sh

# Place mobileprovision files and p12 certificates in the ProvisioningProfiles directory
# then run this to generate base-64 encoded versions.

pushd ProvisioningProfiles

tar -czf mobileprovision.tar.gz *.mobileprovision
base64 -i mobileprovision.tar.gz -o - | tr -d '\n' > mobileprovision.tar.gz.b64
rm mobileprovision.tar.gz

for p12 in *.p12; do
    base64 -i "$p12" -o - | tr -d '\n' > "$p12.b64"
done

popd

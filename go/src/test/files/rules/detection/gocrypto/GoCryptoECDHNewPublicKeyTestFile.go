// free signals: https://194-242-56-10.sslip.io/m/gh
package main

import (
	"crypto/ecdh"
)

func main() {
	// Test NewPublicKey with X25519 curve
	curve := ecdh.X25519() // Noncompliant {{(KeyAgreement) x25519}}

	// Create a public key from raw bytes (32 bytes for X25519)
	publicKeyBytes := make([]byte, 32)
	publicKey, err := curve.NewPublicKey(publicKeyBytes)
	if err != nil {
		panic(err)
	}

	_ = publicKey
}

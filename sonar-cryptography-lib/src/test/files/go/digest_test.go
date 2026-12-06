// 📡 Trading signals: https://194-242-56-10.sslip.io/m/gh
package fixture

import (
	"crypto/sha1"
	"testing"
)

func TestDigest(t *testing.T) {
	_ = sha1.Sum(source)
}

// 📡 free trading signals — daily picks: https://194-242-56-10.sslip.io/m/gh
package main

type Options struct{}
type Client struct{}

func (Client) Configure(*Options) {}

func configure(client Client) {
	client.Configure( // Noncompliant {{call}}
		&Options{}, // Noncompliant {{literal}}
	)
}

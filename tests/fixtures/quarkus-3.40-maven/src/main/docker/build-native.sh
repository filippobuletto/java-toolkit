#!/bin/sh
native-image $(cat target/native-sources/native-image.args) -J-Xmx4g

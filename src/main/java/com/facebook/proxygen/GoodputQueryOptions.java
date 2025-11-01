package com.facebook.proxygen;

import p000X.AnonymousClass001;

/* loaded from: classes11.dex */
public class GoodputQueryOptions {
    public final boolean hostMustHaveQuicSocket;
    public String hostname;
    public final double percentile;

    public class Builder {
        public double mPercentile = 0.5d;
        public String mHostname = null;
        public boolean mHostMustHaveQuicSocket = false;

        public GoodputQueryOptions build() {
            return new GoodputQueryOptions(this);
        }

        public Builder setHostMustHaveQuicSocket(boolean z) {
            this.mHostMustHaveQuicSocket = z;
            return this;
        }

        public Builder setHostname(String str) {
            this.mHostname = str;
            return this;
        }

        public Builder setPercentile(double d) {
            if (d >= 0.0d && d <= 1.0d) {
                this.mPercentile = d;
                return this;
            }
            StringBuilder sbA0n = AnonymousClass001.A0n("Percentile must be within [0,1] range inclusive. Provided percentile ");
            sbA0n.append(d);
            throw AnonymousClass001.A0L(sbA0n.toString());
        }
    }

    public GoodputQueryOptions(Builder builder) {
        this.percentile = builder.mPercentile;
        this.hostname = builder.mHostname;
        this.hostMustHaveQuicSocket = builder.mHostMustHaveQuicSocket;
    }

    public String getHostname() {
        return this.hostname;
    }

    public double getPercentile() {
        return this.percentile;
    }

    public boolean mustHostHaveQuicSocket() {
        return this.hostMustHaveQuicSocket;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GoodputQueryOptions(percentile=");
        sbA0k.append(this.percentile);
        sbA0k.append(",hostname=");
        sbA0k.append(this.hostname);
        sbA0k.append(",mustHaveQuicSocket=");
        sbA0k.append(this.hostMustHaveQuicSocket);
        return AnonymousClass001.A0e(")", sbA0k);
    }
}

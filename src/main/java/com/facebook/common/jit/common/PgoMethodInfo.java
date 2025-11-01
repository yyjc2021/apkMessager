package com.facebook.common.jit.common;

import p000X.AnonymousClass001;

/* loaded from: classes.dex */
public class PgoMethodInfo {
    public final double A00;
    public final double A01;
    public final int A02;
    public final int A03;
    public final MethodInfo A04;
    public final boolean A05;

    public String toString() {
        StringBuilder sbA0o = AnonymousClass001.A0o("[ PgoMethodInfo ");
        sbA0o.append("methodInfo: ");
        sbA0o.append(this.A04);
        sbA0o.append(", ");
        sbA0o.append("hasExtraInfo: ");
        boolean z = this.A05;
        sbA0o.append(z);
        sbA0o.append(" ");
        if (z) {
            sbA0o.append("[ ");
            sbA0o.append("count: ");
            sbA0o.append(this.A02);
            sbA0o.append(", ");
            sbA0o.append("methodSize: ");
            sbA0o.append(this.A03);
            sbA0o.append(", ");
            sbA0o.append("usedPercent: ");
            sbA0o.append(this.A01);
            sbA0o.append(", ");
            sbA0o.append("topKUsedPercentage: ");
            sbA0o.append(this.A00);
            sbA0o.append(" ]");
        }
        return AnonymousClass001.A0g(sbA0o, ']');
    }

    public PgoMethodInfo(MethodInfo methodInfo) {
        this.A04 = methodInfo;
        this.A05 = false;
        this.A02 = 0;
        this.A03 = 0;
        this.A01 = 0.0d;
        this.A00 = 0.0d;
    }

    public PgoMethodInfo(MethodInfo methodInfo, int i, int i2, double d, double d2) {
        this.A04 = methodInfo;
        this.A05 = true;
        this.A02 = i;
        this.A03 = i2;
        this.A01 = d;
        this.A00 = d2;
    }
}

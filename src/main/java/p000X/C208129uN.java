package p000X;

import redex.C$StoreFenceHelper;

/* renamed from: X.9uN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C208129uN {
    public int A00;
    public int A01;
    public int A05;
    public int A06;
    public int A07;
    public C207269sa A08;
    public int A04 = 0;
    public int A03 = 0;
    public int A02 = 0;

    public C208129uN(C207269sa c207269sa, int i, int i2, int i3, int i4, int i5) {
        this.A01 = i;
        this.A00 = i2;
        this.A07 = i3;
        this.A06 = i4;
        this.A05 = i5;
        this.A08 = c207269sa;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}

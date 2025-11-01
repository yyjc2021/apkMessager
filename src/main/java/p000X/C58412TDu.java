package p000X;

import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* renamed from: X.TDu */
/* loaded from: classes11.dex */
public final class C58412TDu {
    public TD6 A00;
    public TLF A01;
    public TLR A02;
    public TL3 A03;
    public C1O0 A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09 = false;
    public boolean A0A;

    @NeverInline
    public C58412TDu(TD6 td6, TLF tlf, TLR tlr, TL3 tl3, C1O0 c1o0, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A01 = tlf;
        this.A00 = td6;
        this.A03 = tl3;
        this.A02 = tlr;
        this.A04 = c1o0;
        this.A06 = z;
        this.A05 = z2;
        this.A0A = z3;
        this.A08 = z4;
        this.A07 = z5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }
}

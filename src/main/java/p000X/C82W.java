package p000X;

import com.facebook.common.callercontext.CallerContext;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.82W, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C82W {
    public final int A00;
    public final int A01;
    public final CallerContext A02;
    public final InterfaceC44586Kz6 A03;
    public final C4ZN A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final boolean A09;
    public final boolean A0A;
    public final boolean A0B;
    public final boolean A0C;
    public final boolean A0D;
    public final boolean A0E;

    public C82W(C208209uZ c208209uZ) {
        this.A06 = c208209uZ.A07;
        this.A07 = c208209uZ.A08;
        EnumC143496nE enumC143496nE = c208209uZ.A02;
        this.A08 = enumC143496nE != null ? enumC143496nE.name() : null;
        this.A01 = c208209uZ.A01;
        this.A0C = c208209uZ.A0C;
        this.A0D = c208209uZ.A0D;
        this.A0B = c208209uZ.A0B;
        this.A02 = c208209uZ.A03;
        this.A03 = c208209uZ.A04;
        this.A04 = c208209uZ.A05;
        this.A05 = c208209uZ.A06;
        this.A09 = c208209uZ.A09;
        this.A0A = c208209uZ.A0A;
        this.A00 = c208209uZ.A00;
        this.A0E = c208209uZ.A0E;
    }

    @NeverInline
    public C82W(CallerContext callerContext, C4ZN c4zn, String str, int i, int i2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A06 = str;
        this.A07 = null;
        this.A08 = null;
        this.A01 = i2;
        this.A0C = z4;
        this.A0D = z5;
        this.A0B = z3;
        this.A02 = callerContext;
        this.A03 = null;
        this.A04 = c4zn;
        this.A05 = null;
        this.A09 = z;
        this.A0A = z2;
        this.A00 = i;
        this.A0E = false;
    }
}

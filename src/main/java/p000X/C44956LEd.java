package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.LEd, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44956LEd implements OXV {
    public final /* synthetic */ AbstractC36523HXa A00;
    public final /* synthetic */ C36624HaZ A01;
    public final /* synthetic */ InterfaceC44543KyP A02;

    @NeverInline
    public C44956LEd(AbstractC36523HXa abstractC36523HXa, C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP) {
        this.A00 = abstractC36523HXa;
        this.A02 = interfaceC44543KyP;
        this.A01 = c36624HaZ;
    }

    public static void A00(C44956LEd c44956LEd, C36443HSz c36443HSz) {
        c36443HSz.A04(null, 4);
        c36443HSz.A04(null, 5);
        AbstractC36680HbT.A00(c44956LEd.A01, c36443HSz.A01(), c44956LEd.A02);
    }

    @Override // p000X.OXV
    public void Byt() {
        C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
        c36443HSzA0Y.A02("failure");
        c36443HSzA0Y.A03(null);
        c36443HSzA0Y.A04(null, 2);
        c36443HSzA0Y.A04(null, 3);
        A00(this, c36443HSzA0Y);
    }

    @Override // p000X.OXV
    public void Byu() {
        C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
        c36443HSzA0Y.A02("failure");
        c36443HSzA0Y.A03(null);
        c36443HSzA0Y.A04(null, 2);
        c36443HSzA0Y.A04(null, 3);
        A00(this, c36443HSzA0Y);
    }

    @Override // p000X.OXV
    public void Byv(String str, String str2) {
        boolean zA0Q = C24750yX.A0Q(0, str, str2);
        NFL nfl = (NFL) AbstractC272018e.A07(this.A00.A00, 131544);
        C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
        c36443HSzA0Y.A04("success", 0);
        c36443HSzA0Y.A04(null, zA0Q ? 1 : 0);
        c36443HSzA0Y.A04(str, 2);
        c36443HSzA0Y.A04(nfl != null ? nfl.A02(str2) : null, 3);
        A00(this, c36443HSzA0Y);
    }
}

package p000X;

import android.content.Context;

/* renamed from: X.69c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1297769c implements C68G {
    public final InterfaceC21907AcR A00 = C1297869d.A00;
    public final Context A01;
    public final C69Z A02;
    public final C68G A03;

    public C1297769c(Context context, C68G c68g) {
        this.A01 = context;
        this.A03 = c68g;
        this.A02 = new C69Z(context);
    }

    @Override // p000X.C68G
    /* renamed from: A00, reason: merged with bridge method [inline-methods] */
    public C186288pk B0E(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC163177k1 interfaceC163177k1, C6D4 c6d4, int i) {
        C24750yX.A0G(c186328po, 0);
        C24750yX.A0G(interfaceC165077nI, 1);
        C24750yX.A0G(interfaceC21890AcA, 3);
        C24750yX.A0G(interfaceC161537hH, 4);
        C24750yX.A0G(interfaceC163177k1, 5);
        C24750yX.A0G(c6d4, 6);
        if (!interfaceC165077nI.D7w(i)) {
            return null;
        }
        C68G c68g = this.A03;
        InterfaceC118405he interfaceC118405heB0E = c68g.B0E(c186328po, c6dj, interfaceC165077nI, interfaceC161537hH, interfaceC21890AcA, interfaceC163177k1, c6d4, i);
        C7M9 c7m9 = new C7M9();
        Context context = this.A01;
        c7m9.A01 = C18N.A0t(context, 2132023501);
        c7m9.A00 = C18N.A0t(context, 2132023500);
        this.A02.A00(interfaceC165077nI, interfaceC161537hH, interfaceC21890AcA, c7m9, i, c6d4.A01);
        if (interfaceC118405heB0E != null) {
            c7m9.A01(c68g.Auz(), interfaceC118405heB0E);
        }
        return new C186288pk(new C142646ln(c7m9));
    }

    @Override // p000X.C68G
    public InterfaceC21907AcR Auz() {
        return this.A00;
    }

    @Override // p000X.C68G
    public Integer BAX() {
        return null;
    }
}

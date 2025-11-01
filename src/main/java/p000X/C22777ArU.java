package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.ArU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22777ArU {
    public final InterfaceC162287iU A00;
    public final E7D A01;
    public final C22776ArT A02;
    public final EFT A03;
    public final MigColorScheme A04;

    public C22777ArU(InterfaceC162287iU interfaceC162287iU, E7D e7d, C22776ArT c22776ArT, EFT eft, MigColorScheme migColorScheme) {
        C18O.A1N(e7d, 1, migColorScheme);
        this.A01 = e7d;
        this.A00 = interfaceC162287iU;
        this.A02 = c22776ArT;
        this.A03 = eft;
        this.A04 = migColorScheme;
    }

    public final boolean A00(C22777ArU c22777ArU) {
        return C24750yX.areEqual(AbstractC93734aB.A0z(c22777ArU, 0), C22777ArU.class) && AbstractC22967Aue.A00(this.A01, c22777ArU.A01) && C7Bt.A00(this.A00, c22777ArU.A00) && C24750yX.areEqual(this.A04, c22777ArU.A04);
    }

    public final boolean A01(C22777ArU c22777ArU) {
        return C24750yX.areEqual(c22777ArU.getClass(), C22777ArU.class) && AbstractC22967Aue.A00(this.A01, c22777ArU.A01) && C7Bt.A00(this.A00, c22777ArU.A00) && C24750yX.areEqual(this.A04, c22777ArU.A04);
    }
}

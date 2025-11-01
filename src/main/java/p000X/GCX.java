package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public final class GCX {
    public C0M4 A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;

    public static C1FJ A00(C0M4 c0m4) {
        return ((GCX) c0m4.get()).A02();
    }

    public C2AH A01(FbUserSession fbUserSession, String str) {
        if (AbstractC29281Ij.A09(str)) {
            return null;
        }
        C64352vo c64352voA00 = C64352vo.A00(51);
        c64352voA00.A0A(str, "vanity_name");
        C84793wt c84793wtA00 = C84793wt.A00(c64352voA00);
        this.A00.get();
        return C2AA.A01(ECW.A00(this, 21), AbstractC119455kA.A00(ECG.A0A(fbUserSession, c84793wtA00)));
    }

    public C1FJ A02() {
        AbstractC165617oR.A1T(ECF.A10(this.A01), 2132026333);
        return AbstractC76803hP.A0E(false);
    }
}

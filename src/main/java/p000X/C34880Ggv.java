package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.Ggv, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34880Ggv implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(C34880Ggv c34880Ggv) {
        C99824lL c99824lL = c34880Ggv.A00;
        if (c99824lL != null) {
            ECF.A1a("AcknowledgePushTokenResponse");
            return c99824lL;
        }
        C84803wu c84803wu = new C84803wu(C30743EbG.class, "AcknowledgePushToken", null, null, "pushsdk-android-subconfig", -576119506, 0, 1242758156L, 1242758156L, false, true);
        c84803wu.A03(c34880Ggv.A01);
        C99824lL c99824lL2 = new C99824lL(c84803wu);
        c34880Ggv.A00 = c99824lL2;
        return c99824lL2;
    }

    @Override // p000X.InterfaceC50457OTn
    public /* bridge */ /* synthetic */ InterfaceC89604Fx ACQ() {
        return A00(this);
    }

    @Override // p000X.InterfaceC50832Of0
    public /* bridge */ /* synthetic */ InterfaceC76663fk ACR() {
        return A00(this);
    }
}

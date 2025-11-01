package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.cowatch.gen.CowatchLoggingMetadata;
import com.facebook.rsys.cowatch.gen.CowatchPlayerApi;

/* renamed from: X.CWc */
/* loaded from: classes6.dex */
public final class C26176CWc {
    public C1Ae A00;
    public C273418w A01;

    public final void A00(FbUserSession fbUserSession, Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i, int i2, int i3) {
        InterfaceC76673fl interfaceC76673fl;
        C24750yX.A0G(fbUserSession, 0);
        AbstractC22363AkO.A0u(3, str3, str4, str5, str6);
        AbstractC165617oR.A1V(num, 9, str7);
        AbstractC22357AkI.A1Q(str8, 12, str9);
        if (num.intValue() == 0) {
            CowatchLoggingMetadata cowatchLoggingMetadata = new CowatchLoggingMetadata(str2, null, 0, 0);
            interfaceC76673fl = this.A00.A00.A00;
            CowatchPlayerApi cowatchPlayerApi = (CowatchPlayerApi) AbstractC272018e.A09(interfaceC76673fl, 66760);
            if (cowatchPlayerApi != null) {
                cowatchPlayerApi.playMedia(str3, "ig", 0L, cowatchLoggingMetadata, false, 0);
            }
        } else {
            float f = i2 == 0 ? 1.0f : i / i2;
            interfaceC76673fl = this.A00.A00.A00;
            CowatchPlayerApi cowatchPlayerApi2 = (CowatchPlayerApi) AbstractC272018e.A09(interfaceC76673fl, 66760);
            if (cowatchPlayerApi2 != null) {
                cowatchPlayerApi2.playMediaOptimisticDeprecated(str3, "ig", str4, null, true, false, i3, f, str, null, null, 0L, null, null, false, true, null, 0L);
            }
        }
        if (str.equals("amd")) {
            C118295hQ c118295hQ = (C118295hQ) C273418w.A0D(this.A01);
            if (((C27492Cw2) AbstractC93754aD.A0m(c118295hQ.A00, fbUserSession, 114962)).A00("amd_dismissed")) {
                C118295hQ.A01(fbUserSession, c118295hQ, "amd_dismissed", "video_selected", null, null);
            }
        }
        ((InterfaceC22289Aj9) C1C7.A03(interfaceC76673fl, fbUserSession, 68165)).CrE();
    }
}

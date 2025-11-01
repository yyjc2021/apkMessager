package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;

/* loaded from: classes6.dex */
public final class D48 {
    public static final D48 A01 = new D48();
    public static final C273418w A00 = AbstractC22354AkF.A0G();

    public final String A00(String str, String str2) {
        InterfaceC90164Io interfaceC90164IoA0m;
        long j;
        FbUserSession fbUserSessionA02 = C1BN.A02();
        if (str == null) {
            return str2 == null ? XplatRemoteAsset.UNKNOWN : str2;
        }
        int iHashCode = str.hashCode();
        if (iHashCode == -1598102643) {
            if (str.equals("AI_STUDIO_VOICE_NUX_CONSENT")) {
                interfaceC90164IoA0m = AbstractC22358AkJ.A0m(AbstractC22357AkI.A0P(A00), fbUserSessionA02);
                j = 36887760413787910L;
                return C18O.A0k(interfaceC90164IoA0m, j);
            }
            return str;
        }
        if (iHashCode == -466903298) {
            if (str.equals("AI_STUDIO_CREATION_NUX_CONSENT")) {
                interfaceC90164IoA0m = AbstractC22358AkJ.A0m(AbstractC22357AkI.A0P(A00), fbUserSessionA02);
                j = 36887760413722373L;
                return C18O.A0k(interfaceC90164IoA0m, j);
            }
            return str;
        }
        if (iHashCode == -340496418 && str.equals("AI_STUDIO_ENGAGEMENT_NUX_CONSENT")) {
            interfaceC90164IoA0m = AbstractC22358AkJ.A0m(AbstractC22357AkI.A0P(A00), fbUserSessionA02);
            j = 36887760413591300L;
            return C18O.A0k(interfaceC90164IoA0m, j);
        }
        return str;
    }
}

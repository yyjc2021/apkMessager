package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.LinkedHashMap;
import java.util.Set;

/* renamed from: X.1KD */
/* loaded from: classes2.dex */
public final class C1KD {
    public final C273418w A00;
    public final Set A01;

    public C1KD() {
        Set setA0A = AbstractC272018e.A0A(98);
        C24750yX.A0C(setA0A);
        this.A01 = setA0A;
        this.A00 = C273518x.A00(65663);
    }

    public final LinkedHashMap A00(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strBGD = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36880381659776016L);
        C24750yX.A0C(strBGD);
        for (String str : (String[]) new C03L(";").A04(strBGD, 0).toArray(new String[0])) {
            int iA04 = AbstractC18130li.A04(str, ':', 0);
            if (iA04 > 0) {
                String strSubstring = str.substring(0, iA04);
                C24750yX.A0C(strSubstring);
                try {
                    String strSubstring2 = str.substring(iA04 + 1);
                    C24750yX.A0C(strSubstring2);
                    linkedHashMap.put(strSubstring, Integer.valueOf(Integer.parseInt(strSubstring2)));
                } catch (NumberFormatException e) {
                    C18960nH.A0H("SadDataOverlayUtils", "Failed to parse MC.android_internal_sad_data_overlay.thresholds", e);
                }
            } else {
                C18960nH.A0F("SadDataOverlayUtils", "No data to parse in MC.android_internal_sad_data_overlay.thresholds");
            }
        }
        return linkedHashMap;
    }
}

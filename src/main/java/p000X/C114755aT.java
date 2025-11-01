package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.5aT */
/* loaded from: classes4.dex */
public final class C114755aT {
    public Map A00;
    public final C273418w A01 = C273518x.A00(65663);
    public final C273418w A02 = C273518x.A00(98421);

    public static final Map A00(C114755aT c114755aT) {
        if (c114755aT.A00 == null) {
            String str = ((User) AbstractC272018e.A05(66265)).A17;
            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c114755aT.A01.A00.get();
            C28051Cd c28051Cd = C1DM.A4D;
            C24750yX.A0F(str);
            C24750yX.A0G(str, 0);
            C4JC c4jcA06 = C1DM.A3S.A06(str).A06("/channelIds");
            C24750yX.A0C(c4jcA06);
            String strBGH = fbSharedPreferences.BGH((C28051Cd) c4jcA06);
            if (strBGH == null) {
                strBGH = "";
            }
            if (AbstractC29281Ij.A09(strBGH)) {
                c114755aT.A00 = new HashMap();
            } else {
                try {
                    C0M4 c0m4 = c114755aT.A02.A00;
                    c114755aT.A00 = (Map) ((C47P) c0m4.get()).A0O(((C47P) c0m4.get())._typeFactory.A0D(HashMap.class, String.class, String.class), strBGH);
                } catch (IOException e) {
                    C18960nH.A0H("CustomThreadChannelIdsPersistence", "Error when parsing thread channelId map", e);
                }
            }
        }
        return c114755aT.A00;
    }

    public static final void A01(C114755aT c114755aT, Map map) {
        try {
            String strA0T = ((C47P) C273418w.A0D(c114755aT.A02)).A0T(map);
            C48c c48cA0A = C273418w.A0A(c114755aT.A01);
            String str = C18P.A0Y().A17;
            C28051Cd c28051Cd = C1DM.A4D;
            AbstractC93754aD.A1J(str);
            c48cA0A.CkF(C18O.A0K(C1DM.A3S.A06(str), "/channelIds"), strA0T);
            c48cA0A.commitImmediately();
        } catch (AbstractC79203mA e) {
            C18960nH.A0H("CustomThreadChannelIdsPersistence", "Error when writing thread channelId map", e);
        }
    }

    public void A02(String str, String str2) {
        C24750yX.A0I(str, str2);
        Map mapA00 = A00(this);
        if (mapA00 != null) {
            if (mapA00.containsKey(str) && str2.equals(mapA00.get(str))) {
                return;
            }
            mapA00.put(str, str2);
            C1BN.A09();
            A01(this, mapA00);
        }
    }
}

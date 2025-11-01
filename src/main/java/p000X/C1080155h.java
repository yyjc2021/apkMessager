package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.prefs.shared.FbSharedPreferences;

/* renamed from: X.55h */
/* loaded from: classes4.dex */
public final class C1080155h {
    public static final C28051Cd A02 = C18O.A0K(AbstractC28041Cc.A03, "platform_badging/");
    public FbUserSession A00;
    public C273418w A01;

    public static final C28051Cd A00(FbUserSession fbUserSession, EnumC1080255i enumC1080255i, Integer num) {
        C4JC c4jcA06 = A02.A06(AbstractC10760Rg.A0M(enumC1080255i.name(), '/')).A06(AbstractC10760Rg.A0M(((FbUserSessionImpl) fbUserSession).A00, '/'));
        C24750yX.A0C(c4jcA06);
        C28051Cd c28051Cd = (C28051Cd) c4jcA06;
        if (num != null) {
            return (C28051Cd) c28051Cd.A06(AbstractC10760Rg.A0M(1 - num.intValue() != 0 ? "BADGE_COUNT" : "CACHE_INVALIDATED", '/'));
        }
        return c28051Cd;
    }

    public static final boolean A01(C1080155h c1080155h, EnumC1080255i enumC1080255i, ThreadKey threadKey, Integer num) {
        if (num != null) {
            FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c1080155h.A01);
            FbUserSession fbUserSession = c1080155h.A00;
            Integer num2 = C0RG.A00;
            C28051Cd c28051CdA00 = A00(fbUserSession, enumC1080255i, num2);
            if (threadKey != null) {
                c28051CdA00 = (C28051Cd) c28051CdA00.A06(threadKey.A0z());
            }
            int iAtr = fbSharedPreferencesA0B.Atr(c28051CdA00, 0);
            if (iAtr != 0 && enumC1080255i == EnumC1080255i.A0A) {
                iAtr = 1;
            }
            int iIntValue = num.intValue();
            z = iAtr != iIntValue;
            FbUserSession fbUserSession2 = c1080155h.A00;
            C48c c48cA0A = C273418w.A0A(c1080155h.A01);
            C28051Cd c28051CdA002 = A00(fbUserSession2, enumC1080255i, num2);
            if (threadKey != null) {
                c28051CdA002 = (C28051Cd) c28051CdA002.A06(threadKey.A0z());
            }
            c48cA0A.Ck8(c28051CdA002, iIntValue);
            c48cA0A.commit();
        }
        return z;
    }

    public final boolean A02(EnumC1080255i enumC1080255i) {
        return ((FbSharedPreferences) this.A01.A00.get()).Ac7(A00(this.A00, enumC1080255i, C0RG.A01), false);
    }

    public final boolean A03(EnumC1080255i enumC1080255i, Boolean bool) {
        if (bool == null) {
            return false;
        }
        boolean z = !C24750yX.areEqual(Boolean.valueOf(A02(enumC1080255i)), bool);
        ((FbSharedPreferences) this.A01.A00.get()).edit().putBoolean(A00(this.A00, enumC1080255i, C0RG.A01), bool.booleanValue()).commit();
        return z;
    }
}

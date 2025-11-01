package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.56Z */
/* loaded from: classes4.dex */
public final class C56Z {
    public final C273418w A03 = C273518x.A00(65663);
    public final C273418w A00 = C273518x.A00(100111);
    public final C273418w A01 = C273318u.A00(100085);
    public final C1ZI A02 = ((C1ZH) new C271818c(16645).get()).A00("notification_instance");

    public static final FbSharedPreferences A00(C56Z c56z) {
        return (FbSharedPreferences) c56z.A03.A00.get();
    }

    public final int A01() {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        this.A00.A00.get();
        int iIntValue = 0;
        if (C1068550a.A00(fbUserSessionA06)) {
            iIntValue = A00(this).Atr(C30721Ph.A0G, 0);
        } else {
            ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
            FbSharedPreferences fbSharedPreferencesA00 = A00(this);
            C28051Cd c28051Cd = C30721Ph.A0H;
            for (C28051Cd c28051Cd2 : fbSharedPreferencesA00.AvC(c28051Cd)) {
                String strA02 = c28051Cd2.A02(c28051Cd);
                C24750yX.A0C(strA02);
                int iAtr = A00(this).Atr(c28051Cd2, 0);
                if (A00(this).BRj(C18O.A0K(C30721Ph.A0B, strA02)) || A00(this).BRj(C18O.A0K(C30721Ph.A0D, strA02))) {
                    builder.put(strA02, Integer.valueOf(iAtr));
                    this.A02.Bes(AbstractC10760Rg.A0H(iAtr, "Badging - MessengerUnseenCountsStorageHandler - getUnseenCount: ", strA02, " - "));
                } else {
                    C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                    A04(strA02);
                }
            }
            ImmutableMap immutableMapBuild = builder.build();
            C24750yX.A0C(immutableMapBuild);
            C4GG it = ((ImmutableCollection) immutableMapBuild.values()).iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                Number number = (Number) it.next();
                C24750yX.A0F(number);
                iIntValue += number.intValue();
            }
        }
        this.A02.Bes(AbstractC10760Rg.A0V("Badging - MessengerUnseenCountsStorageHandler - getBadgeCount: ", iIntValue));
        return iIntValue;
    }

    public final void A02() {
        FbSharedPreferences fbSharedPreferencesA00 = A00(this);
        C28051Cd c28051Cd = C30721Ph.A0G;
        if (fbSharedPreferencesA00.Atr(c28051Cd, 0) != 0) {
            ((GC1) C273418w.A0D(this.A01)).A01("switch_account", 0);
        }
        AbstractC93754aD.A1G(A00(this), c28051Cd);
    }

    public final void A03(int i) {
        if (i != 0) {
            FbSharedPreferences fbSharedPreferencesA00 = A00(this);
            C28051Cd c28051Cd = C30721Ph.A0G;
            if (C18N.A05(fbSharedPreferencesA00, c28051Cd) != i) {
                ((GC1) C273418w.A0D(this.A01)).A01("switch_account", i);
            }
            C48c c48cEdit = A00(this).edit();
            c48cEdit.Ck8(c28051Cd, i);
            c48cEdit.commit();
        }
    }

    public final void A04(String str) {
        C24750yX.A0G(str, 1);
        C28051Cd c28051Cd = C30721Ph.A02;
        AbstractC93754aD.A1G(A00(this), AbstractC1083156q.A00(str, true));
    }
}

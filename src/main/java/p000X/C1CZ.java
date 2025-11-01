package p000X;

import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.SingletonImmutableSet;
import java.util.Set;

/* renamed from: X.1CZ */
/* loaded from: classes2.dex */
public final class C1CZ {
    public boolean A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C4GU A05;
    public static final Set A07 = new SingletonImmutableSet(AbstractC28031Ca.A0C);
    public static final C4GS A06 = C28121Cn.A00;

    public C1CZ() {
        C273418w c273418wA00 = C273518x.A00(65663);
        this.A02 = c273418wA00;
        C63732ub c63732ub = new C63732ub(this, 1);
        this.A05 = c63732ub;
        this.A01 = C273518x.A00(131140);
        this.A03 = C273318u.A00(114739);
        this.A04 = C273518x.A00(98549);
        ((FbSharedPreferences) c273418wA00.A00.get()).CmY(c63732ub, A07);
    }

    public static final void A00(C1CZ c1cz) throws NumberFormatException {
        int i;
        String strBGH = ((FbSharedPreferences) c1cz.A02.A00.get()).BGH(AbstractC28031Ca.A0C);
        if (strBGH == null) {
            strBGH = "-1";
        }
        try {
            i = Integer.parseInt(strBGH);
        } catch (NumberFormatException unused) {
            i = -1;
        }
        if (i == -1) {
            c1cz.A01.A00.get();
            i = 5;
            if (((Boolean) c1cz.A03.A00.get()).booleanValue()) {
                i = 4;
            }
        }
        C18960nH.A00(i);
        if (C18960nH.A01.BYv(2) && !c1cz.A00) {
            ((C80313o6) C273418w.A0D(c1cz.A04)).A00(A06);
            c1cz.A00 = true;
        } else {
            if (C18960nH.A01.BYv(2) || !c1cz.A00) {
                return;
            }
            ((C80313o6) C273418w.A0D(c1cz.A04)).A01(A06);
            c1cz.A00 = false;
        }
    }
}

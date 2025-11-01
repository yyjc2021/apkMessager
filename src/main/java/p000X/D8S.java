package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.facebook.rtc.activities.upgradepolicy.msgr.MsgrRUPBlockActivity;

/* loaded from: classes6.dex */
public final class D8S {
    public InterfaceC30133E9t A00;
    public final C273418w A01;
    public final C273418w A02;

    public D8S(int i) {
        this.A02 = AbstractC22354AkF.A09();
        this.A01 = C18N.A0L();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:37|(6:39|(1:41)|49|59|52|(3:54|57|58)(1:61))(1:51)|(1:43)|44|(1:46)(1:50)|(1:48)|49|59|52|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x007b, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x007c, code lost:
    
        p000X.C78343kV.A03.A06("RUPBlockControllerImpl", p000X.AnonymousClass001.A0Z(r4, "Exception launching RUP block activity: ", p000X.AnonymousClass001.A0k()), r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Context context, EnumC22700Aq0 enumC22700Aq0, InterfaceC30133E9t interfaceC30133E9t, D8S d8s, boolean z) {
        C28051Cd c28051Cd;
        Intent intentPutExtra;
        if (d8s.A00 != null) {
            C78343kV.A03.A05("RUPBlockControllerImpl", "Already showing RUP block \u2013 ignoring attempt to launch again", C18N.A1Z());
            return;
        }
        int iOrdinal = enumC22700Aq0.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                c28051Cd = AbstractC103204s7.A0a;
            }
            d8s.A00 = interfaceC30133E9t;
            intentPutExtra = C18N.A0E(context, MsgrRUPBlockActivity.class).putExtra("BlockTypeExtraKey", enumC22700Aq0).putExtra("IsMetaAiExtraKey", z);
            C24750yX.A0C(intentPutExtra);
            intentPutExtra.setFlags(268468224);
            if (AbstractC93754aD.A0c(d8s.A02).A0B(context, intentPutExtra)) {
                d8s.A00 = null;
                return;
            }
            return;
        }
        c28051Cd = AbstractC103204s7.A0c;
        if (c28051Cd != null) {
            C0M4 c0m4 = d8s.A01.A00;
            C18O.A1H(C18P.A0U(c0m4), c28051Cd, C18N.A05(C18N.A0R(c0m4), c28051Cd));
        }
        C28051Cd c28051Cd2 = iOrdinal != 0 ? AbstractC103204s7.A0b : AbstractC103204s7.A0d;
        if (c28051Cd2 != null) {
            C48c c48cA0A = C273418w.A0A(d8s.A01);
            c48cA0A.CkB(c28051Cd2, SystemClock.elapsedRealtime());
            c48cA0A.commit();
        }
        d8s.A00 = interfaceC30133E9t;
        intentPutExtra = C18N.A0E(context, MsgrRUPBlockActivity.class).putExtra("BlockTypeExtraKey", enumC22700Aq0).putExtra("IsMetaAiExtraKey", z);
        C24750yX.A0C(intentPutExtra);
        intentPutExtra.setFlags(268468224);
        if (AbstractC93754aD.A0c(d8s.A02).A0B(context, intentPutExtra)) {
        }
    }

    public D8S() {
        this(0);
    }
}

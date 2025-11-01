package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* renamed from: X.D4d, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27786D4d {
    public static final C28061Ce A07;
    public static final C28061Ce A08;
    public static final List A09 = AbstractC16250gj.A1H(0, 4, 6, 6);
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public Function0 A06;

    static {
        C28061Ce c28061Ce = C1DM.A6u;
        A07 = c28061Ce.A06("jewel_push_notification_upsell_next_eligible_timestamp_ms");
        A08 = c28061Ce.A06("jewel_push_notification_upsell_snooze_count");
    }

    public static final void A00(C27786D4d c27786D4d) {
        long jA06;
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(c27786D4d.A02);
        C28081Cg c28081Cg = C28061Ce.A01;
        C28061Ce c28061Ce = A08;
        int iA05 = C18N.A05(fbSharedPreferencesA0B, AbstractC22356AkH.A0a(c28081Cg, c28061Ce, c27786D4d.A00)) + 1;
        C48c c48cA0A = C273418w.A0A(c27786D4d.A02);
        c48cA0A.Ck8(AbstractC22356AkH.A0a(c28081Cg, c28061Ce, c27786D4d.A00), iA05);
        c48cA0A.commit();
        if (C18N.A05(C273418w.A0B(c27786D4d.A02), AbstractC22356AkH.A0a(c28081Cg, c28061Ce, c27786D4d.A00)) >= A09.size()) {
            jA06 = -1;
        } else {
            jA06 = (AbstractC93754aD.A06(r2, C18N.A05(C273418w.A0B(c27786D4d.A02), AbstractC22356AkH.A0a(c28081Cg, c28061Ce, c27786D4d.A00))) * 604800000) + C273418w.A00(c27786D4d.A01);
        }
        C48c c48cA0A2 = C273418w.A0A(c27786D4d.A02);
        c48cA0A2.CkB(AbstractC22356AkH.A0a(c28081Cg, A07, c27786D4d.A00), jA06);
        c48cA0A2.commit();
        c27786D4d.A06.invoke();
    }

    public final boolean A01() {
        if (!(!((InterfaceC879447u) C273418w.A0D(this.A04)).BZb())) {
            return false;
        }
        long jA06 = C18O.A06(C273418w.A0B(this.A02), AbstractC22356AkH.A0a(C28061Ce.A01, A07, this.A00));
        if (C273418w.A00(this.A01) <= jA06 || jA06 == -1) {
            return false;
        }
        C273418w.A0G(this.A03);
        return C18N.A1X(C1CO.A0B(this.A00, 0), 36323646525559165L);
    }
}

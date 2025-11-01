package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Set;

/* renamed from: X.D8r */
/* loaded from: classes6.dex */
public final class C27834D8r {
    public final C273418w A01 = AbstractC93734aB.A0X();
    public final C1GO A00 = (C1GO) C272118f.A01(65725);
    public final C2JA A02 = (C2JA) C272118f.A01(68515);
    public final Set A03 = AbstractC165607oQ.A1B();

    private final void A00(EnumC26017CNr enumC26017CNr, EnumC40070Izk enumC40070Izk, EnumC26019CNt enumC26019CNt, ThreadKey threadKey, Long l, Long l2) {
        C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(this.A01), AbstractC93724aA.A00(177)), 96);
        EnumC140696i7 enumC140696i7A00 = C140686i6.A00(threadKey);
        if (enumC140696i7A00 == null || !C0JZ.A00(c56332fO)) {
            return;
        }
        c56332fO.A08(enumC40070Izk, "event");
        c56332fO.A08(C4SO.A02, "task_name");
        c56332fO.A0B("thread_fbid", AbstractC22356AkH.A0k(threadKey));
        c56332fO.A08(enumC140696i7A00, "thread_type");
        c56332fO.A08(enumC26017CNr, "entrypoint_type");
        c56332fO.A08(enumC26019CNt, "surface_type");
        c56332fO.A08(null, "target_area");
        c56332fO.A0D(AbstractC93724aA.A00(1165), null);
        c56332fO.A08(null, C18M.A00(44));
        c56332fO.A0B("creation_session_id", null);
        c56332fO.A0B("task_id", l);
        c56332fO.A0B("admin_text_cta_id", l2);
        c56332fO.A0B("session_id", C18N.A0l(C18P.A06(this.A00.A01)));
        c56332fO.A08(null, AbstractC93724aA.A00(927));
        c56332fO.Beo();
    }

    public static final void A01(EnumC26019CNt enumC26019CNt, ThreadKey threadKey, C27834D8r c27834D8r, Long l, Long l2) {
        C24750yX.A0G(threadKey, 0);
        c27834D8r.A00(null, EnumC40070Izk.A06, enumC26019CNt, threadKey, l, l2);
    }

    public final void A02(EnumC26017CNr enumC26017CNr, EnumC26019CNt enumC26019CNt, ThreadKey threadKey, Long l, Long l2, String str) {
        C24750yX.A0G(threadKey, 0);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        C2JA c2ja = this.A02;
        sbA0k.append(c2ja.A01);
        sbA0k.append(':');
        String strA0e = AnonymousClass001.A0e(str, sbA0k);
        Set set = this.A03;
        if (set.contains(strA0e)) {
            return;
        }
        A00(enumC26017CNr, EnumC40070Izk.A0B, enumC26019CNt, threadKey, l, l2);
        StringBuilder sbA0k2 = AnonymousClass001.A0k();
        sbA0k2.append(c2ja.A01);
        sbA0k2.append(':');
        set.add(AnonymousClass001.A0e(str, sbA0k2));
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.List;

/* renamed from: X.2Pc */
/* loaded from: classes2.dex */
public final class C51372Pc {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C0K4 A07;

    public C51372Pc(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A03 = C273518x.A00(65663);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 131496);
        this.A04 = C273518x.A00(68545);
        this.A02 = C273518x.A00(131160);
        this.A01 = C273518x.A00(16422);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 16585);
        this.A07 = AnonymousClass016.A00(C0RG.A0C, new C2r6(this, 43));
    }

    public static final C28051Cd A00(C51372Pc c51372Pc, String str, boolean z) {
        C4JC c4jcA06 = ((C29071Hm) c51372Pc.A06.A00.get()).A00("inbox_follow_up_tag/").A06(z ? "sender/" : "receiver/").A06(str);
        C24750yX.A0C(c4jcA06);
        return (C28051Cd) c4jcA06;
    }

    public static final C03R A01(C51372Pc c51372Pc, String str, boolean z) {
        String strBGH = ((FbSharedPreferences) c51372Pc.A03.A00.get()).BGH(A00(c51372Pc, str, z));
        if (strBGH == null) {
            strBGH = "";
        }
        List listA0N = AbstractC18130li.A0N(strBGH, new String[]{"_"}, 0);
        if (listA0N.size() == 2) {
            return new C03R(listA0N.get(0), Integer.valueOf(Integer.parseInt((String) listA0N.get(1))));
        }
        return null;
    }

    public static final void A02(C51372Pc c51372Pc, String str, String str2, int i) {
        ThreadKey threadKeyA0Q;
        C0M4 c0m4 = c51372Pc.A04.A00;
        c0m4.get();
        if (!C1Tk.A01(c51372Pc.A00) || (threadKeyA0Q = ThreadKey.A0Q(str, true)) == null) {
            return;
        }
        Long lValueOf = Long.valueOf(threadKeyA0Q.A15() ? threadKeyA0Q.A01 : threadKeyA0Q.A0w());
        if (lValueOf != null) {
            long jLongValue = lValueOf.longValue();
            C273418w.A0H(c51372Pc.A02);
            ((C32248F7z) c51372Pc.A07.getValue()).A00(str2, i, C18N.A08(C1CO.A04(c0m4), 72624147469436490L), ((C1Tk) c0m4.get()).A02(), jLongValue).addResultCallback(C273418w.A0E(c51372Pc.A01), new C62232rt(c51372Pc, 3));
        }
    }

    public static final boolean A03(C51372Pc c51372Pc, ThreadSummary threadSummary, int i, boolean z) {
        String strA0z = threadSummary.A0i.A0z();
        C24750yX.A0C(strA0z);
        C03R c03rA01 = A01(c51372Pc, strA0z, z);
        return (c03rA01 != null ? ((Number) c03rA01.second).intValue() : 100) <= i;
    }

    public final void A04(String str, boolean z) {
        C24750yX.A0G(str, 0);
        C03R c03rA01 = A01(this, str, z);
        if (c03rA01 != null) {
            String str2 = (String) c03rA01.first;
            C48c c48cA0A = C273418w.A0A(this.A03);
            c48cA0A.CkF(A00(this, str, z), AbstractC10760Rg.A0Z(str2, "_10"));
            c48cA0A.commit();
            A02(this, str, str2, 10);
        }
    }
}

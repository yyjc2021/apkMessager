package p000X;

import android.text.TextUtils;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.5HI */
/* loaded from: classes4.dex */
public final class C5HI {
    public static final C28051Cd A03;
    public static final C28051Cd A04;
    public static final C28051Cd A05;
    public static final C28051Cd A06;
    public final C02P A00 = (C02P) C272118f.A01(131141);
    public final C0M4 A01 = new C271818c(65663);
    public final C0M4 A02 = new C271818c(131160);

    static {
        C28051Cd c28051Cd = (C28051Cd) AbstractC28041Cc.A04.A06("e2ee/");
        A06 = c28051Cd;
        A04 = (C28051Cd) c28051Cd.A06("last_update_ms/");
        A03 = (C28051Cd) c28051Cd.A06("keys/");
        A05 = (C28051Cd) c28051Cd.A06("latest_key_id/");
    }

    @NeverInline
    public C5HI() {
    }

    private String A00(String str) {
        Set setAvC = C18N.A0Q(this.A01).AvC(C18N.A0S(A03, str));
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator it = setAvC.iterator();
        while (it.hasNext()) {
            AnonymousClass001.A1H(sbA0k, it.next());
            AnonymousClass001.A1G(sbA0k);
        }
        return sbA0k.toString();
    }

    public int A01(String str) {
        long jAxM = C18N.A0Q(this.A01).AxM(C18N.A0S(A05, str), -1L);
        if (jAxM == -1) {
            return -1;
        }
        return (int) (jAxM & 255);
    }

    public long A02(String str) {
        return C18N.A0Q(this.A01).AxM(C18N.A0S(A05, str), -1L);
    }

    public long A03(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return C18N.A0Q(this.A01).AxM(C18N.A0S(A04, str), 0L);
    }

    public String A04(String str, long j) {
        return C18N.A0Q(this.A01).BGI(C18N.A0S(A03.A06(str).A06("/"), Long.toString(j)), null);
    }

    public void A05(String str, String str2, long j) {
        C56332fO c56332fO;
        String string = Long.toString(j);
        C28051Cd c28051Cd = A03;
        C28051Cd c28051CdA0S = C18N.A0S(c28051Cd.A06(str).A06("/"), string);
        C28051Cd c28051CdA0S2 = C18N.A0S(A04, str);
        C28051Cd c28051CdA0S3 = C18N.A0S(A05, str);
        long jA0D = C18P.A0D(this.A02);
        C0M4 c0m4 = this.A01;
        C48c c48cA0V = C18P.A0V(c0m4);
        c48cA0V.CkF(c28051CdA0S, str2);
        c48cA0V.CkB(c28051CdA0S2, jA0D);
        c48cA0V.CkB(c28051CdA0S3, j);
        c48cA0V.commit();
        C28051Cd c28051CdA0S4 = C18N.A0S(c28051Cd.A06(str).A06("/"), Long.toString((Long.parseLong(str) << 8) | ((((((int) (j & 255)) - 10) + 256) % 256) & 255)));
        if (C18N.A0Q(c0m4).BGI(c28051CdA0S4, null) != null) {
            C48c c48cA0V2 = C18P.A0V(c0m4);
            c48cA0V2.Co4(c28051CdA0S4);
            c48cA0V2.commit();
        }
        C02P c02p = this.A00;
        if (c02p == C02P.A0D) {
            c56332fO = new C56332fO(C18O.A0A(AbstractC93754aD.A0K(), "fb4a_push_e2ee_data_persistent_logging"), 52);
            if (!C0JZ.A00(c56332fO)) {
                return;
            }
            long jA02 = A02(str);
            c56332fO.A0C("key_ids_list", A00(str));
            c56332fO.A00.A69("key_value_pair_count", Integer.valueOf(C18N.A0Q(c0m4).AvC(C18N.A0S(c28051Cd, str)).size()));
            c56332fO.A0C("latest_key_id", String.valueOf(jA02));
            c56332fO.A00.A69("latest_key_idx", Integer.valueOf((int) (jA02 & 255)));
        } else {
            if (c02p != C02P.A0Q) {
                return;
            }
            c56332fO = new C56332fO(C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(1604)), 94);
            if (!C0JZ.A00(c56332fO)) {
                return;
            }
            c56332fO.A0C("key_id_list", A00(str));
            c56332fO.A0B("latest_key_id", C18N.A0l((int) (A02(str) & 255)));
        }
        c56332fO.A0C("latest_update_timestamp", String.valueOf(A03(str)));
        c56332fO.Beo();
    }
}

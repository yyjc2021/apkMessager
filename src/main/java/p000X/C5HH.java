package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.push.fbpushtokencommon.ZRParams;
import java.util.Locale;

/* renamed from: X.5HH */
/* loaded from: classes4.dex */
public final class C5HH {
    public final C0M4 A04;
    public final C0M4 A06 = new C271818c(49267);
    public final C0M4 A07 = new C271818c(131141);
    public final C0M4 A08 = new C271818c(16639);
    public final C0M4 A02 = new C271818c(131140);
    public final C0M4 A03 = new C271818c(131166);
    public final C0M4 A01 = new C271918d(132348);
    public final C5HI A05 = (C5HI) AbstractC272018e.A05(49265);
    public final C0M4 A00 = new C271818c(131160);
    public final C0M4 A09 = new C271818c(114734);

    public C5HH() {
        this.A04 = new C271918d(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 131151);
    }

    public C32171Yi A00(EnumC32161Yh enumC32161Yh) {
        return ((C32141Yf) this.A08.get()).A00(enumC32161Yh);
    }

    public ZRParams A01(EnumC32161Yh enumC32161Yh) {
        if ((enumC32161Yh != EnumC32161Yh.FBNS && enumC32161Yh != EnumC32161Yh.FBNS_LITE) || !C18N.A1X(C1CO.A08(), 36324900654307309L)) {
            return null;
        }
        C0M4 c0m4 = this.A09;
        boolean zA0T = AbstractC93734aB.A0S(c0m4).A0T();
        String strA0E = AbstractC93734aB.A0S(c0m4).A0E();
        String strA07 = ((C36881iW) ((C41801sJ) AbstractC93734aB.A0S(c0m4)).A0P.get()).A07();
        if (strA07 == null) {
            strA07 = "error";
        }
        return new ZRParams(zA0T, strA0E, AbstractC41861sQ.A03(strA07), AbstractC93734aB.A0S(c0m4).A0F());
    }

    public void A02(FbUserSession fbUserSession, EnumC32161Yh enumC32161Yh, Object obj, String str, long j) {
        C5J9 c5j9 = (C5J9) this.A06.get();
        String string = obj.toString();
        String strA04 = ((C32141Yf) this.A08.get()).A00(enumC32161Yh).A04();
        String strName = enumC32161Yh.name();
        boolean z = ((FbUserSessionImpl) ((C19p) C272118f.A01(66011)).A02()).A04;
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC93754aD.A0K(), C1OD.A02, "push_reg_server");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("pre_log", z ? "true" : "");
            c62112rgA00.A7f("service_type", strName);
            c62112rgA00.A7f("status", string.toLowerCase(Locale.US));
            c62112rgA00.A7f("call_site", str);
            c62112rgA00.A7f(C18M.A00(33), "registration_id");
            c62112rgA00.A7f("pigeon_reserved_keyword_obj_id", strA04);
            if (j > 0) {
                c62112rgA00.A69("latency", Integer.valueOf((int) j));
            }
            c62112rgA00.Beo();
        }
        StringBuilder sb = new StringBuilder("pigeon_event=");
        sb.append("push_reg_server");
        sb.append("; status=");
        sb.append(string);
        sb.append("; registrationId=");
        sb.append(strA04);
        sb.append("; serviceType=");
        sb.append(strName);
        sb.append("; isuserLoggedOut=");
        sb.append(String.valueOf(z));
        sb.append("; callSite=");
        sb.append(str);
        sb.append("; latency=");
        sb.append(String.valueOf(j));
        String string2 = sb.toString();
        C1ZI c1zi = c5j9.A00;
        C1ZK.A02(fbUserSession, c1zi.A00, C1ZI.A00(c1zi, string2));
    }

    public boolean A03() {
        C02P c02p = C02P.A0D;
        C0M4 c0m4 = this.A07;
        return c02p == c0m4.get() || C02P.A0Q == c0m4.get() || C02P.A0j == c0m4.get();
    }
}

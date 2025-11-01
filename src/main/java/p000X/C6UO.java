package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.locale.Country;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.6UO */
/* loaded from: classes4.dex */
public final class C6UO {
    public static final long A06 = TimeUnit.SECONDS.toMillis(2);
    public C7BY A00;
    public final C0M4 A04 = new C271818c(65723);
    public final C0M4 A02 = new C271818c(65727);
    public final C0M4 A03 = new C271818c(65750);
    public final C0M4 A01 = new C271818c(131160);
    public final HashMap A05 = new HashMap();

    public static C7BY A00(FbUserSession fbUserSession, LBI lbi, C6UO c6uo, LBJ lbj, String str, String str2) {
        String country;
        String strA0e = str;
        C180158da c180158da = (C180158da) C1C7.A04(fbUserSession, 66536);
        if (c180158da.A00() != null) {
            country = c180158da.A00().A00.getCountry();
        } else {
            country = Country.A01.A00.getCountry();
            ((C0NH) c6uo.A02.get()).DBI("P2pPaymentLoggerV2", "Missing cached product identifier, assuming US flow");
        }
        if (str == null) {
            strA0e = C18O.A0e();
        }
        return new C7BY(lbi, lbj, str2, country, strA0e);
    }

    private void A01(MZp mZp) {
        String string;
        C2L6 c2l6 = mZp.A00.A03;
        if (c2l6 == null || (string = c2l6.toString()) == null) {
            string = mZp.toString();
        }
        long jA0E = C18P.A0E(this.A03);
        HashMap map = this.A05;
        Iterator itA10 = AnonymousClass001.A10(map);
        while (itA10.hasNext()) {
            if (jA0E - AnonymousClass001.A07(C18P.A0g(itA10)) >= A06) {
                itA10.remove();
            }
        }
        if (map.containsKey(string)) {
            return;
        }
        AbstractC93734aB.A1T(string, map, jA0E);
        C35291fi c35291fi = (C35291fi) this.A04.get();
        if (C7CV.A00 == null) {
            synchronized (C7CV.class) {
                if (C7CV.A00 == null) {
                    C7CV.A00 = new C7CV(c35291fi);
                }
            }
        }
        C7CV c7cv = C7CV.A00;
        C45074LNr c45074LNr = mZp.A00;
        C2L6 c2l6A0v = AbstractC93734aB.A0v();
        Iterator itA12 = AnonymousClass001.A12(mZp.A01);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            c2l6A0v.A0r(AnonymousClass001.A0j(entryA13), entryA13.getValue().toString());
        }
        c45074LNr.A0E("p2p_extra_data", c2l6A0v.toString());
        c7cv.A03(c45074LNr);
    }

    public void A02(FbUserSession fbUserSession, LBH lbh, LBI lbi, LBJ lbj) {
        A03(fbUserSession, lbh, lbi, lbj, null);
    }

    @NeverInline
    public void A03(FbUserSession fbUserSession, LBH lbh, LBI lbi, LBJ lbj, String str) {
        this.A00 = A00(fbUserSession, lbi, this, lbj, str, lbh.mValue);
    }

    public void A04(FbUserSession fbUserSession, LBI lbi, LBJ lbj, String str) {
        this.A00 = A00(fbUserSession, lbi, this, lbj, null, str);
    }

    public void A05(LBI lbi, MZp mZp) {
        mZp.A00.A0E("event_type", "client");
        mZp.A00.A0E("flow_name", lbi.mValue);
        mZp.A00.A0E("product", LBJ.A01.mValue);
        A01(mZp);
    }

    public void A06(MZp mZp) {
        C7BY c7by = this.A00;
        if (c7by == null || c7by.A02 == null) {
            C18N.A0I(this.A02).DBI("P2pPaymentLoggerV2", "Invalid logging session data");
            return;
        }
        mZp.A00.A0E("session_id", c7by.A04);
        mZp.A00.A0E("product", this.A00.A01.mValue);
        mZp.A00.A0E("flow_name", this.A00.A00.mValue);
        mZp.A00.A0E("entry_point", this.A00.A02);
        mZp.A00.A0E("product_identifier", this.A00.A03);
        mZp.A00.A0E("event_type", "client");
        mZp.A00.A0D("client_time", TimeUnit.MILLISECONDS.toSeconds(C18P.A0D(this.A01)));
        A01(mZp);
    }
}

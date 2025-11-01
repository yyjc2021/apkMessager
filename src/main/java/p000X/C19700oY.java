package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.errorreporting.field.ReportFieldBase;
import com.facebook.errorreporting.field.ReportFieldString;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;

/* renamed from: X.0oY */
/* loaded from: classes.dex */
public final class C19700oY {
    public int A00;
    public C19800oi A01;
    public Throwable A02;
    public final Map A03;
    public final Map A04;
    public final Map A05;
    public final Map A06;
    public final Map A07;
    public final Map A08;
    public final Map A09;

    public static C19700oY A00() {
        return new C19700oY(null);
    }

    public static boolean A06(C19700oY c19700oY, C20380pj c20380pj) {
        c19700oY.A0A(AbstractC19630oQ.A4h, String.valueOf(c20380pj.A05()));
        c19700oY.A07(AbstractC19630oQ.A02, c20380pj.A0S());
        c19700oY.A08(AbstractC19630oQ.A1M, c20380pj.A0A());
        c19700oY.A08(AbstractC19630oQ.A1P, c20380pj.A0C(false));
        c19700oY.A08(AbstractC19630oQ.A1O, c20380pj.A0C(true));
        c19700oY.A07(AbstractC19630oQ.A04, c20380pj.A0V());
        c19700oY.A07(AbstractC19630oQ.A05, c20380pj.A0X());
        c19700oY.A07(AbstractC19630oQ.A0c, c20380pj.A0W());
        c19700oY.A07(AbstractC19630oQ.A0g, c20380pj.A0Y());
        c19700oY.A0A(AbstractC19630oQ.A6y, c20380pj.A0O());
        c19700oY.A0A(AbstractC19630oQ.AAX, c20380pj.A0R());
        return true;
    }

    private void A08(C19610oM c19610oM, int i) {
        A02(c19610oM, this, i);
    }

    public static String A01(C19800oi c19800oi, Object obj, String str, int i) {
        HashMap map = new HashMap();
        map.put("collector", AbstractC19750od.A00(c19800oi.A00));
        map.put("key", obj);
        map.put("length", String.valueOf(i));
        AbstractC23000uN.A00().C3q("PropertyValueTooLarge", null, map);
        C18960nH.A0N("lacrima", "PropertyValueTooLarge - %s", map.toString());
        return c19800oi.A02 ? str.substring(0, c19800oi.A01) : str;
    }

    public static void A03(C19700oY c19700oY, C20380pj c20380pj) {
        c19700oY.A0A(AbstractC19630oQ.AAI, String.valueOf(c20380pj.A0Z()));
        C20370pi c20370piA02 = C20380pj.A02(c20380pj, 364, 365);
        if (c20370piA02 != null) {
            c19700oY.A07(AbstractC19630oQ.A0e, c20370piA02.A01);
            String str = c20370piA02.A00;
            if (str == null || str.length() <= 0) {
                return;
            }
            c19700oY.A0A(AbstractC19630oQ.A91, str);
        }
    }

    public static void A05(C19700oY c19700oY, C20380pj c20380pj, File file) {
        c19700oY.A0A(AbstractC19630oQ.A4U, String.valueOf(c20380pj.A06()));
        c19700oY.A0A(AbstractC19630oQ.A4u, c20380pj.A0L());
        char cA00 = AbstractC20340pf.A00(new File(file, "native_state.txt"));
        char cA002 = AbstractC20340pf.A00(new File(file, "anr_state.txt"));
        char cA09 = c20380pj.A09();
        c19700oY.A0A(AbstractC19630oQ.A4m, String.valueOf(cA09));
        c19700oY.A0A(AbstractC19630oQ.A4n, String.valueOf(cA00));
        c19700oY.A0A(AbstractC19630oQ.A4j, String.valueOf(cA002));
        ReportFieldString reportFieldString = AbstractC19630oQ.A4k;
        char c = EnumC20420pn.A0Z.mSymbol;
        if (cA00 == c || cA00 == EnumC20420pn.A0A.mSymbol) {
            if (cA09 != EnumC20420pn.A02.mSymbol && cA09 != EnumC20420pn.A03.mSymbol && cA09 != EnumC20420pn.A01.mSymbol && cA09 != EnumC20420pn.A06.mSymbol && cA09 != EnumC20420pn.A05.mSymbol && cA09 != EnumC20420pn.A07.mSymbol && cA09 != EnumC20420pn.A04.mSymbol && cA09 != EnumC20420pn.A0B.mSymbol && cA002 != c && cA002 != EnumC20420pn.A0A.mSymbol) {
                cA09 = cA002;
            }
        } else if (cA00 != EnumC20420pn.A0a.mSymbol || cA09 != EnumC20420pn.A0B.mSymbol) {
            cA09 = cA00;
        }
        c19700oY.A0A(reportFieldString, String.valueOf(cA09));
        c19700oY.A0A(AbstractC19630oQ.A5j, String.valueOf(new File(file, "shut_down").exists()));
        c19700oY.A0A(AbstractC19630oQ.A5Q, String.valueOf(c20380pj.A07()));
    }

    public void A07(C19580oJ c19580oJ, boolean z) {
        this.A03.put(c19580oJ, Boolean.valueOf(z));
    }

    public void A09(C19610oM c19610oM, Long l) {
        Map map = this.A08;
        if (l == null) {
            map.remove(c19610oM);
        } else {
            map.put(c19610oM, l);
        }
    }

    public void A0A(ReportFieldString reportFieldString, String str) {
        C19800oi c19800oi;
        int length;
        int i = this.A00;
        if (i > 0 && (c19800oi = this.A01) != null && str != null && (length = str.length()) > i) {
            str = A01(c19800oi, reportFieldString.name, str, length);
        }
        Map map = this.A09;
        if (str == null) {
            str = XplatRemoteAsset.UNKNOWN;
        }
        map.put(reportFieldString, str);
    }

    public void A0B(C19690oW c19690oW, EnumC20320pd enumC20320pd, File file) {
        Map map;
        StringBuilder sbA0k;
        String str;
        String strA0e;
        if (enumC20320pd == EnumC20320pd.CRITICAL_REPORT) {
            map = this.A04;
            str = c19690oW.A01;
            if (str.equals("__")) {
                strA0e = c19690oW.A00;
                map.put(strA0e, file.getPath());
            }
            sbA0k = AnonymousClass001.A0k();
        } else {
            map = this.A06;
            sbA0k = AnonymousClass001.A0k();
            str = c19690oW.A01;
        }
        sbA0k.append(str);
        strA0e = AnonymousClass001.A0e(c19690oW.A00, sbA0k);
        map.put(strA0e, file.getPath());
    }

    @NeverInline
    @Deprecated
    public void A0C(String str, String str2) {
        C19800oi c19800oi;
        int length;
        int i = this.A00;
        if (i > 0 && (c19800oi = this.A01) != null && str2 != null && (length = str2.length()) > i) {
            str2 = A01(c19800oi, str, str2, length);
        }
        Map map = this.A05;
        if (str2 == null) {
            str2 = XplatRemoteAsset.UNKNOWN;
        }
        map.put(str, str2);
    }

    public void A0D(Properties properties) {
        properties.putAll(this.A05);
        for (Map.Entry entry : this.A09.entrySet()) {
            properties.put(((ReportFieldBase) entry.getKey()).name, entry.getValue());
        }
        for (Map.Entry entry2 : this.A08.entrySet()) {
            properties.put(((ReportFieldBase) entry2.getKey()).name, entry2.getValue().toString());
        }
        for (Map.Entry entry3 : this.A03.entrySet()) {
            properties.put(((ReportFieldBase) entry3.getKey()).name, entry3.getValue().toString());
        }
        Iterator it = this.A07.entrySet().iterator();
        if (it.hasNext()) {
            AnonymousClass001.A13(it).getKey();
            throw AnonymousClass001.A0R("getName");
        }
    }

    public C19700oY(Throwable th) {
        this.A05 = new HashMap();
        this.A09 = new HashMap();
        this.A08 = new HashMap();
        this.A03 = new HashMap();
        this.A07 = new HashMap();
        this.A04 = new HashMap();
        this.A06 = new HashMap();
        this.A02 = th;
    }

    public static void A02(C19610oM c19610oM, C19700oY c19700oY, long j) {
        c19700oY.A09(c19610oM, Long.valueOf(j));
    }

    public static void A04(C19700oY c19700oY, C20380pj c20380pj) {
        boolean zA0T = c20380pj.A0T();
        c19700oY.A0A(AbstractC19630oQ.A5Y, String.valueOf(zA0T));
        if (zA0T) {
            c19700oY.A0A(AbstractC19630oQ.A5a, String.valueOf(c20380pj.A0F()));
            c19700oY.A0A(AbstractC19630oQ.A5Z, String.valueOf(c20380pj.A0M()));
        }
    }

    public C19700oY() {
        this(null);
    }
}

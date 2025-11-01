package p000X;

import com.facebook.zero.sdk.json.JSONObjectImpl;
import java.io.IOException;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Ug */
/* loaded from: classes2.dex */
public final class C72403Ug implements InterfaceC60104U8e {
    public static final C72403Ug A0K = new C72403Ug();
    public String A08 = null;
    public String A0H = null;
    public String A0G = null;
    public String A09 = null;
    public String A0B = null;
    public String A0A = null;
    public C59351Tmn A07 = new C59351Tmn();
    public C30441Nv A05 = new C30441Nv();
    public String A0J = null;
    public C30441Nv A04 = new C30441Nv();
    public String A0F = null;
    public String A0E = null;
    public int A01 = 0;
    public int A02 = 0;
    public String A0I = null;
    public String A0D = null;
    public String A0C = null;
    public C3LK A03 = C3LK.A03;
    public C30441Nv A06 = new C30441Nv();
    public int A00 = 86400;

    public C72403Ug() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static C72403Ug A00(JSONObjectImpl jSONObjectImpl) throws IOException {
        String strA04;
        String strA042;
        String strA043;
        String strA044;
        String strA045;
        String strA046;
        String strA047;
        String strA048;
        String strA049;
        String strA0410;
        String strA0411;
        AbstractC38141kx abstractC38141kx;
        C30441Nv c30441Nv = new C30441Nv();
        Iterator it = jSONObjectImpl.A02("rewriteRules").iterator();
        while (it.hasNext()) {
            A02(c30441Nv, it);
        }
        C30441Nv c30441Nv2 = new C30441Nv();
        Iterator it2 = jSONObjectImpl.A02("backupRewriteRules").iterator();
        while (it2.hasNext()) {
            A02(c30441Nv2, it2);
        }
        C30441Nv c30441Nv3 = new C30441Nv();
        Iterator it3 = jSONObjectImpl.A02("statusUpdateContent").iterator();
        while (it3.hasNext()) {
            c30441Nv3.A00(TG0.A00(((C3CX) it3.next()).A00()));
        }
        String strA0412 = null;
        try {
            strA04 = jSONObjectImpl.A04("campaignId");
        } catch (IOException unused) {
            strA04 = null;
        }
        try {
            strA042 = jSONObjectImpl.A04("status");
        } catch (IOException unused2) {
            strA042 = null;
        }
        try {
            strA043 = jSONObjectImpl.A04("regStatus");
        } catch (IOException unused3) {
            strA043 = null;
        }
        try {
            strA044 = jSONObjectImpl.A04("carrierId");
        } catch (IOException unused4) {
            strA044 = null;
        }
        try {
            strA045 = jSONObjectImpl.A04("carrierName");
        } catch (IOException unused5) {
            strA045 = null;
        }
        try {
            strA046 = jSONObjectImpl.A04("carrierLogoUrl");
        } catch (IOException unused6) {
            strA046 = null;
        }
        C30441Nv c30441NvA02 = jSONObjectImpl.A02("enabledUiFeatures");
        C59351Tmn c59351Tmn = new C59351Tmn();
        Iterator it4 = c30441NvA02.iterator();
        while (it4.hasNext()) {
            try {
                abstractC38141kx = ((C3CX) it4.next()).A00;
            } catch (IOException unused7) {
                c59351Tmn.A01(null);
            }
            if (!abstractC38141kx.A0c()) {
                throw AnonymousClass001.A0H("Object is not of type String");
            }
            String strA0L = abstractC38141kx.A0L();
            C24750yX.A0C(strA0L);
            c59351Tmn.A01(strA0L);
        }
        try {
            strA047 = jSONObjectImpl.A04("unregisteredReason");
        } catch (IOException unused8) {
            strA047 = null;
        }
        try {
            strA048 = jSONObjectImpl.A04("mqttHost");
        } catch (IOException unused9) {
            strA048 = null;
        }
        try {
            strA049 = jSONObjectImpl.A04("fbnsHost");
        } catch (IOException unused10) {
            strA049 = null;
        }
        int iIntValue = jSONObjectImpl.A03("requestTime").intValue();
        int iIntValue2 = jSONObjectImpl.A03("ttl").intValue();
        try {
            strA0410 = jSONObjectImpl.A04("tokenHash");
        } catch (IOException unused11) {
            strA0410 = null;
        }
        try {
            strA0411 = jSONObjectImpl.A04("fastHash");
        } catch (IOException unused12) {
            strA0411 = null;
        }
        try {
            strA0412 = jSONObjectImpl.A04("eligibilityHash");
        } catch (IOException unused13) {
        }
        JSONObjectImpl jSONObjectImplA00 = jSONObjectImpl.A00("trafficEnforcementConfig");
        C30441Nv c30441NvA022 = jSONObjectImplA00.A02("subnetAllowlist");
        C30441Nv c30441Nv4 = new C30441Nv();
        Iterator it5 = c30441NvA022.iterator();
        while (it5.hasNext()) {
            AbstractC38141kx abstractC38141kx2 = ((C3CX) it5.next()).A00;
            if (!abstractC38141kx2.A0c()) {
                throw AnonymousClass001.A0H("Object is not of type String");
            }
            String strA0L2 = abstractC38141kx2.A0L();
            C24750yX.A0C(strA0L2);
            c30441Nv4.A00(strA0L2);
        }
        long jLongValue = jSONObjectImplA00.A03("passRatePercent").longValue();
        boolean zA05 = jSONObjectImplA00.A05("torqueEnabled");
        C3LK c3lk = new C3LK();
        c3lk.A01 = c30441Nv4;
        c3lk.A00 = jLongValue;
        c3lk.A02 = zA05;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int iIntValue3 = jSONObjectImpl.A03("cmsFetchIntervalSeconds").intValue();
        C72403Ug c72403Ug = new C72403Ug();
        c72403Ug.A08 = strA04;
        c72403Ug.A0H = strA042;
        c72403Ug.A0G = strA043;
        c72403Ug.A09 = strA044;
        c72403Ug.A0B = strA045;
        c72403Ug.A0A = strA046;
        c72403Ug.A07 = c59351Tmn;
        c72403Ug.A05 = c30441Nv;
        c72403Ug.A04 = c30441Nv2;
        c72403Ug.A0J = strA047;
        c72403Ug.A0F = strA048;
        c72403Ug.A0E = strA049;
        c72403Ug.A01 = iIntValue;
        c72403Ug.A02 = iIntValue2;
        c72403Ug.A0I = strA0410;
        c72403Ug.A0D = strA0411;
        c72403Ug.A0C = strA0412;
        c72403Ug.A03 = c3lk;
        c72403Ug.A06 = c30441Nv3;
        c72403Ug.A00 = iIntValue3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c72403Ug;
    }

    public static void A01(C3LH c3lh, C30441Nv c30441Nv, Iterator it) {
        C68633Cc c68633Cc = (C68633Cc) it.next();
        C3J0 c3j0 = c3lh.A00;
        C3Jz c3Jz = new C3Jz();
        c3Jz.A05("matcher", c68633Cc.A00);
        c3Jz.A05("replacer", c68633Cc.A01);
        c30441Nv.A00(c3j0.A00(c3Jz.A00()));
    }

    public static void A02(C30441Nv c30441Nv, Iterator it) {
        JSONObjectImpl jSONObjectImplA00 = ((C3CX) it.next()).A00();
        String strA04 = jSONObjectImplA00.A04("matcher");
        String strA042 = jSONObjectImplA00.A04("replacer");
        C68633Cc c68633Cc = new C68633Cc();
        c68633Cc.A00 = strA04;
        c68633Cc.A01 = strA042;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c30441Nv.A00(c68633Cc);
    }

    public static boolean A03(Object obj, Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    @Override // p000X.InterfaceC60104U8e
    public JSONObjectImpl DF6() {
        C3LH c3lh = C3LH.A01;
        C3Jz c3Jz = new C3Jz();
        String str = this.A08;
        if (str != null) {
            c3Jz.A05("campaignId", str);
        }
        String str2 = this.A0H;
        if (str2 != null) {
            c3Jz.A05("status", str2);
        }
        String str3 = this.A0G;
        if (str3 != null) {
            c3Jz.A05("regStatus", str3);
        }
        String str4 = this.A09;
        if (str4 != null) {
            c3Jz.A05("carrierId", str4);
        }
        String str5 = this.A0B;
        if (str5 != null) {
            c3Jz.A05("carrierName", str5);
        }
        String str6 = this.A0A;
        if (str6 != null) {
            c3Jz.A05("carrierLogoUrl", str6);
        }
        String str7 = this.A0J;
        if (str7 != null) {
            c3Jz.A05("unregisteredReason", str7);
        }
        String str8 = this.A0F;
        if (str8 != null) {
            c3Jz.A05("mqttHost", str8);
        }
        String str9 = this.A0E;
        if (str9 != null) {
            c3Jz.A05("fbnsHost", str9);
        }
        c3Jz.A03(C18N.A0l(this.A01), "requestTime");
        c3Jz.A03(C18N.A0l(this.A02), "ttl");
        String str10 = this.A0I;
        if (str10 != null) {
            c3Jz.A05("tokenHash", str10);
        }
        String str11 = this.A0D;
        if (str11 != null) {
            c3Jz.A05("fastHash", str11);
        }
        String str12 = this.A0C;
        if (str12 != null) {
            c3Jz.A05("eligibilityHash", str12);
        }
        C3LK c3lk = this.A03;
        C3Jz c3Jz2 = new C3Jz();
        try {
            c3Jz2.A02(C3KT.A01(c3lk.A01), "subnetAllowlist");
        } catch (IOException unused) {
        }
        c3Jz2.A03(Long.valueOf(c3lk.A00), "passRatePercent");
        c3Jz2.A04("torqueEnabled", Boolean.valueOf(c3lk.A02));
        c3Jz.A01(c3Jz2.A00(), "trafficEnforcementConfig");
        c3Jz.A02(C3KT.A01(this.A07), "enabledUiFeatures");
        C30441Nv c30441Nv = new C30441Nv();
        Iterator it = this.A05.iterator();
        while (it.hasNext()) {
            A01(c3lh, c30441Nv, it);
        }
        C30441Nv c30441Nv2 = new C30441Nv();
        Iterator it2 = this.A04.iterator();
        while (it2.hasNext()) {
            A01(c3lh, c30441Nv2, it2);
        }
        C30441Nv c30441Nv3 = new C30441Nv();
        Iterator it3 = this.A06.iterator();
        while (it3.hasNext()) {
            c30441Nv3.A00(c3lh.A00.A00(((TG0) it3.next()).A01()));
        }
        c3Jz.A02(c30441Nv3, "statusUpdateContent");
        c3Jz.A02(c30441Nv, "rewriteRules");
        c3Jz.A02(c30441Nv2, "backupRewriteRules");
        c3Jz.A03(C18N.A0l(this.A00), "cmsFetchIntervalSeconds");
        return c3Jz.A00();
    }

    public boolean equals(Object obj) {
        if (obj != null) {
            if (obj != this) {
                if (obj instanceof C72403Ug) {
                    C72403Ug c72403Ug = (C72403Ug) obj;
                    if (!A03(this.A08, c72403Ug.A08) || !A03(this.A0H, c72403Ug.A0H) || !A03(this.A0G, c72403Ug.A0G) || !A03(this.A09, c72403Ug.A09) || !A03(this.A0B, c72403Ug.A0B) || !A03(this.A0A, c72403Ug.A0A) || !A03(this.A07, c72403Ug.A07) || !A03(this.A05, c72403Ug.A05) || !A03(this.A04, c72403Ug.A04) || !A03(this.A0J, c72403Ug.A0J) || !A03(this.A0F, c72403Ug.A0F) || !A03(this.A0E, c72403Ug.A0E) || this.A02 != c72403Ug.A02 || !A03(this.A0I, c72403Ug.A0I) || !A03(this.A0D, c72403Ug.A0D) || !A03(this.A0C, c72403Ug.A0C) || !A03(this.A03, c72403Ug.A03) || !A03(this.A06, c72403Ug.A06) || this.A00 != c72403Ug.A00) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}

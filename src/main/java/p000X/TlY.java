package p000X;

import com.facebook.proxygen.TraceFieldType;
import com.facebook.zero.sdk.json.JSONObjectImpl;
import java.io.IOException;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class TlY implements U8W {
    @Override // p000X.U8W
    public /* bridge */ /* synthetic */ Object Clm(Object obj, Object obj2) {
        TFN tfn;
        String str;
        String strA04;
        String strA042;
        String strA043;
        Long lA03;
        String strA044;
        boolean zA05;
        C30441Nv c30441NvA00;
        String strA045;
        String strA046;
        String strA047;
        String strA048;
        boolean zA052;
        boolean zA053;
        String strA049;
        boolean zA054;
        C1O1 c1o1;
        JSONObjectImpl jSONObjectImplA00;
        C57256Sjo c57256Sjo;
        boolean zA055;
        String strA0410;
        TLR tlr = (TLR) obj;
        AbstractC57240SjS abstractC57240SjS = (AbstractC57240SjS) obj2;
        if (!(abstractC57240SjS instanceof C56661SNs)) {
            if (abstractC57240SjS instanceof C56663SNu) {
                C56663SNu c56663SNu = (C56663SNu) abstractC57240SjS;
                TFN tfn2 = new TFN(tlr);
                tfn2.A05 = ((AbstractC57240SjS) c56663SNu).A00;
                JSONObjectImpl jSONObjectImpl = c56663SNu.A00;
                if (jSONObjectImpl == null) {
                    tfn2.A0P = false;
                    return tfn2.A00();
                }
                try {
                    strA04 = jSONObjectImpl.A04("use_for_login");
                } catch (IOException unused) {
                    strA04 = null;
                }
                try {
                    strA042 = jSONObjectImpl.A04("use_for_fos");
                } catch (IOException unused2) {
                    strA042 = null;
                }
                try {
                    strA043 = jSONObjectImpl.A04("next_cursor");
                } catch (IOException unused3) {
                    strA043 = null;
                }
                C1O1 c1o12 = new C1O1(tlr.A08);
                try {
                    Iterator it = jSONObjectImpl.A02("entries").iterator();
                    while (it.hasNext()) {
                        JSONObjectImpl jSONObjectImplA002 = ((C3CX) it.next()).A00();
                        long j = ((AbstractC57240SjS) c56663SNu).A00;
                        String strA0411 = jSONObjectImplA002.A04("encrypted");
                        String strA0412 = jSONObjectImplA002.A04("masked");
                        Long lA032 = 30L;
                        try {
                            lA032 = jSONObjectImplA002.A03("entry_ttl_days");
                        } catch (IOException unused4) {
                        }
                        int iIntValue = lA032.intValue();
                        C57261Sjt c57261Sjt = new C57261Sjt();
                        c57261Sjt.A01 = j;
                        c57261Sjt.A02 = strA0411;
                        c57261Sjt.A03 = strA0412;
                        c57261Sjt.A00 = iIntValue;
                        AbstractC56224RyX.A1F(c1o12, jSONObjectImplA002.A04("key"), c57261Sjt);
                    }
                    tfn2.A08 = c1o12;
                } catch (IOException unused5) {
                }
                tfn2.A0J = strA04;
                tfn2.A0I = strA042;
                tfn2.A0C = strA043;
                tfn2.A0P = true;
                return tfn2.A00();
            }
            if (!(abstractC57240SjS instanceof C56650SNh)) {
                if (abstractC57240SjS instanceof SNG) {
                    SNG sng = (SNG) abstractC57240SjS;
                    tfn = new TFN(tlr);
                    tfn.A05 = ((AbstractC57240SjS) sng).A00;
                    tfn.A0P = sng.A00;
                } else if (abstractC57240SjS instanceof C56665SNw) {
                    tfn = new TFN(tlr);
                    str = ((C56665SNw) abstractC57240SjS).A01;
                } else if (abstractC57240SjS instanceof C56667SNy) {
                    C56667SNy c56667SNy = (C56667SNy) abstractC57240SjS;
                    C1O1 c1o13 = new C1O1(tlr.A0A);
                    Iterator itA00 = C59351Tmn.A00(c1o13);
                    while (itA00.hasNext()) {
                        Sfj sfj = (Sfj) itA00.next();
                        Number number = (Number) sfj.A01;
                        if (number == null || number.longValue() < ((AbstractC57240SjS) c56667SNy).A00 - 60000) {
                            c1o13.A00.remove(sfj.A00);
                        }
                    }
                    AbstractC56224RyX.A1F(c1o13, c56667SNy.A00, Long.valueOf(((AbstractC57240SjS) c56667SNy).A00));
                    tfn = new TFN(tlr);
                    tfn.A0A = c1o13;
                } else {
                    if (!(abstractC57240SjS instanceof C56651SNi)) {
                        return tlr;
                    }
                    tfn = new TFN(tlr);
                    tfn.A04 = 0L;
                    tfn.A0E = null;
                    tfn.A0D = null;
                    tfn.A07 = null;
                    tfn.A0F = null;
                }
                return tfn.A00();
            }
            tfn = new TFN(tlr);
            tfn.A08 = new C1O1();
            str = null;
            tfn.A0I = null;
            tfn.A0J = null;
            tfn.A0K = null;
            tfn.A0C = null;
            tfn.A0G = str;
            return tfn.A00();
        }
        C56661SNs c56661SNs = (C56661SNs) abstractC57240SjS;
        String str2 = tlr.A0C;
        long j2 = tlr.A03;
        long j3 = tlr.A02;
        boolean z = tlr.A0P;
        String str3 = tlr.A0J;
        String str4 = tlr.A0I;
        String str5 = tlr.A0K;
        C1O1 c1o14 = tlr.A08;
        C1O1 c1o15 = c1o14;
        String str6 = tlr.A0H;
        int i = tlr.A01;
        C1O1 c1o16 = tlr.A09;
        String str7 = tlr.A0B;
        boolean z2 = tlr.A0L;
        boolean z3 = tlr.A0O;
        int i2 = tlr.A00;
        boolean z4 = tlr.A0M;
        String str8 = tlr.A0G;
        boolean z5 = tlr.A0N;
        C57256Sjo c57256Sjo2 = tlr.A06;
        C1O1 c1o17 = tlr.A0A;
        C30441Nv c30441NvA002 = tlr.A07;
        String str9 = tlr.A0F;
        String str10 = tlr.A0D;
        String str11 = tlr.A0E;
        long jLongValue = tlr.A04;
        long j4 = ((AbstractC57240SjS) c56661SNs).A00;
        JSONObjectImpl jSONObjectImpl2 = c56661SNs.A00;
        if (jSONObjectImpl2 == null) {
            return new TLR(c57256Sjo2, c30441NvA002, c1o16, c1o15, c1o17, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, i, i2, j2, j3, j4, jLongValue, false, z2, z3, z4, z5);
        }
        Long lA033 = 60L;
        try {
            lA03 = jSONObjectImpl2.A03("cooldown_on_success");
        } catch (IOException unused6) {
            lA03 = lA033;
        }
        long jLongValue2 = lA03.longValue();
        try {
            lA033 = jSONObjectImpl2.A03("cooldown_on_failure");
        } catch (IOException unused7) {
        }
        long jLongValue3 = lA033.longValue();
        try {
            strA044 = jSONObjectImpl2.A04("next_cursor");
        } catch (IOException unused8) {
            strA044 = null;
        }
        try {
            zA05 = jSONObjectImpl2.A05("clear");
        } catch (IOException unused9) {
            zA05 = false;
        }
        try {
            c30441NvA00 = C3KT.A00(jSONObjectImpl2, "remove_keys");
        } catch (IOException unused10) {
            c30441NvA00 = null;
        }
        try {
            strA045 = jSONObjectImpl2.A04("use_for_login");
        } catch (IOException unused11) {
            strA045 = null;
        }
        try {
            strA046 = jSONObjectImpl2.A04("use_for_fos");
        } catch (IOException unused12) {
            strA046 = null;
        }
        try {
            strA047 = jSONObjectImpl2.A04("headwind_storage");
        } catch (IOException unused13) {
            strA047 = null;
        }
        Long lA034 = 1L;
        try {
            lA034 = jSONObjectImpl2.A03("transparency_content_type");
        } catch (IOException unused14) {
        }
        int iIntValue2 = lA034.intValue();
        try {
            strA048 = jSONObjectImpl2.A04("transparency_design");
        } catch (IOException unused15) {
            strA048 = null;
        }
        try {
            zA052 = jSONObjectImpl2.A05("consent_required");
        } catch (IOException unused16) {
            zA052 = false;
        }
        try {
            zA053 = jSONObjectImpl2.A05("user_signal_required");
        } catch (IOException unused17) {
            zA053 = false;
        }
        try {
            strA049 = jSONObjectImpl2.A04("carrier_name");
        } catch (IOException unused18) {
            strA049 = null;
        }
        Long lA035 = 0L;
        Long lA036 = lA035;
        try {
            lA036 = jSONObjectImpl2.A03("carrier_id");
        } catch (IOException unused19) {
        }
        int iIntValue3 = lA036.intValue();
        try {
            zA054 = jSONObjectImpl2.A05("use_server_optin_state");
        } catch (IOException unused20) {
            zA054 = false;
        }
        try {
            JSONObjectImpl jSONObjectImplA003 = jSONObjectImpl2.A00("transparency_content");
            c1o1 = new C1O1();
            Iterator it2 = jSONObjectImplA003.A01().iterator();
            while (it2.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it2);
                AbstractC56224RyX.A1F(c1o1, strA0h, jSONObjectImplA003.A04(strA0h));
            }
        } catch (IOException unused21) {
            c1o1 = new C1O1();
        }
        try {
            jSONObjectImplA00 = jSONObjectImpl2.A00("wifi_banner_config");
        } catch (IOException unused22) {
            jSONObjectImplA00 = null;
        }
        String strA0413 = "";
        if (jSONObjectImplA00 != null) {
            try {
                zA055 = jSONObjectImplA00.A05("wifi_banner_enabled");
            } catch (IOException unused23) {
                zA055 = false;
            }
            try {
                strA0410 = jSONObjectImplA00.A04("wifi_banner_text");
            } catch (IOException unused24) {
                strA0410 = "";
            }
            String strA0414 = "";
            try {
                strA0414 = jSONObjectImplA00.A04("banner_promotion_text");
            } catch (IOException unused25) {
            }
            c57256Sjo = new C57256Sjo();
            c57256Sjo.A02 = zA055;
            c57256Sjo.A01 = strA0410;
            c57256Sjo.A00 = strA0414;
        } else {
            c57256Sjo = null;
        }
        if (zA05) {
            c1o15 = new C1O1();
        } else if (c30441NvA00 != null && !c30441NvA00.A00.isEmpty()) {
            c1o15 = new C1O1(c1o14);
            Iterator it3 = c30441NvA00.iterator();
            while (it3.hasNext()) {
                c1o15.A00.remove(it3.next());
            }
        }
        try {
            try {
                lA035 = jSONObjectImpl2.A03("defer_ttl_sec");
            } catch (IOException unused26) {
            }
            jLongValue = lA035.longValue();
            c30441NvA002 = C3KT.A00(jSONObjectImpl2, "defer_ping_till_triggers");
            if (c30441NvA002 == null || c30441NvA002.A00.isEmpty()) {
                strA0413 = null;
                str9 = null;
                str10 = null;
            } else {
                String strA0415 = "";
                try {
                    strA0415 = jSONObjectImpl2.A04(TraceFieldType.Uri);
                } catch (IOException unused27) {
                }
                str9 = strA0415;
                String strA0416 = "";
                try {
                    strA0416 = jSONObjectImpl2.A04("headwind_program");
                } catch (IOException unused28) {
                }
                str10 = strA0416;
                try {
                    strA0413 = jSONObjectImpl2.A04("headwind_storage");
                } catch (IOException unused29) {
                }
            }
            str11 = strA0413;
        } catch (IOException unused30) {
        }
        return new TLR(c57256Sjo, c30441NvA002, c1o1, c1o15, c1o17, strA044, strA045, strA046, strA047, strA048, strA049, str8, str9, str10, str11, iIntValue2, iIntValue3, jLongValue2, jLongValue3, j4, jLongValue, z, zA052, zA053, z4, zA054);
    }
}

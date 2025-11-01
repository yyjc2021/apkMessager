package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.2Ei */
/* loaded from: classes2.dex */
public final class C49062Ei {
    public final C49052Eh A00;
    public final InterfaceC880148d A01;
    public final C2Ee A02;
    public final LightweightQuickPerformanceLogger A03;

    public C49062Ei(C49052Eh c49052Eh, InterfaceC880148d interfaceC880148d, C2Ee c2Ee, LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger) {
        this.A00 = c49052Eh;
        this.A02 = c2Ee;
        this.A01 = interfaceC880148d;
        this.A03 = lightweightQuickPerformanceLogger;
    }

    public static InterfaceC49092El A00(C49102Em c49102Em, C49062Ei c49062Ei) throws JSONException, C79383mU, IOException {
        String message;
        List listAsList;
        try {
            try {
                String str = c49102Em.A02;
                if (str == null) {
                    throw new C79383mU("Config not found", c49102Em.A00());
                }
                try {
                    C49112En c49112En = new C49112En();
                    C49112En.A00(c49112En, new JSONObject(str));
                    String str2 = c49112En.A03;
                    if (str2 == null || c49112En.A02 == null) {
                        throw new C79383mU("Can't identify config");
                    }
                    if (!str2.equals("single-context-buckets-table")) {
                        if (!str2.equals("multi-output-resolved")) {
                            if (str2.equals("table")) {
                                return new C5FT(c49102Em, c49062Ei.A01, AbstractC110245Ep.A01(str), c49062Ei.A02);
                            }
                            if (!str2.equals("dense")) {
                                throw new C79383mU("Unknown config type", str2);
                            }
                            return new C110285Et(c49102Em, c49062Ei.A01, AbstractC110245Ep.A00(str), c49062Ei.A02);
                        }
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            C49122Eo c49122Eo = new C49122Eo();
                            C49112En.A00(c49122Eo, jSONObject);
                            c49122Eo.A00 = AbstractC49132Ep.A00("monitors", jSONObject);
                            c49122Eo.A01 = AbstractC49132Ep.A03(jSONObject);
                            c49122Eo.A02 = AbstractC49132Ep.A01("values", jSONObject);
                            return new AbstractC89414Fa(c49102Em, c49062Ei.A01, c49122Eo, c49062Ei.A02) { // from class: X.2Es
                                public final C78283kM A00;
                                public final C49192Ev A01;
                                public final C49202Ew A02;
                                public final C49182Eu[] A03;

                                public C49162Es(C49102Em c49102Em2, InterfaceC880148d interfaceC880148d, C49122Eo c49122Eo2, C2Ee c2Ee) {
                                    super(c49102Em2, interfaceC880148d, c49122Eo2);
                                    C49192Ev c49192EvA01 = AbstractC49172Et.A01(c49122Eo2.A01);
                                    this.A01 = c49192EvA01;
                                    C49182Eu[] c49182EuArrA02 = AbstractC49172Et.A02(c49192EvA01, c49122Eo2.A02);
                                    this.A03 = c49182EuArrA02;
                                    this.A02 = new C49202Ew(this, c49182EuArrA02);
                                    List list = c49122Eo2.A00;
                                    this.A00 = (list == null || list.isEmpty()) ? null : AbstractC49172Et.A00(c2Ee, c49122Eo2.A00);
                                }

                                @Override // p000X.InterfaceC49092El
                                public C110295Eu[] AgW() {
                                    return null;
                                }

                                @Override // p000X.InterfaceC49092El
                                public C110295Eu[] B0x() {
                                    C78283kM c78283kM = this.A00;
                                    if (c78283kM != null) {
                                        return c78283kM.A02;
                                    }
                                    return null;
                                }

                                @Override // p000X.InterfaceC49092El
                                public int B4K(String str3) {
                                    Number number = (Number) this.A01.A01.get(str3);
                                    if (number == null) {
                                        return -1;
                                    }
                                    return number.intValue();
                                }

                                @Override // p000X.InterfaceC49092El
                                public C49202Ew CsB(InterfaceC162097iB interfaceC162097iB) {
                                    C78283kM c78283kM = this.A00;
                                    this.A06.ClU(this, null, c78283kM != null ? AbstractC110335Ey.A00(c78283kM, interfaceC162097iB) : null, this.A03, null, super.A00);
                                    return this.A02;
                                }
                            };
                        } catch (JSONException e) {
                            throw new IOException(e);
                        }
                    }
                    try {
                        C31B c31b = new C31B();
                        JSONObject jSONObjectA18 = C18N.A18(str);
                        C49112En.A00(c31b, jSONObjectA18);
                        c31b.A00 = C110265Er.A00(jSONObjectA18.optJSONObject("context"));
                        c31b.A01 = jSONObjectA18.optString("output", null);
                        if (jSONObjectA18.isNull("table")) {
                            listAsList = null;
                        } else {
                            JSONArray jSONArray = jSONObjectA18.getJSONArray("table");
                            int length = jSONArray.length();
                            C157067Xv[] c157067XvArr = new C157067Xv[length];
                            for (int i = 0; i < length; i++) {
                                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                                C157067Xv c157067Xv = new C157067Xv();
                                c157067Xv.A00 = jSONObject2.optString("bucket", null);
                                c157067Xv.A01 = jSONObject2.optString("value", null);
                                c157067XvArr[i] = c157067Xv;
                            }
                            listAsList = Arrays.asList(c157067XvArr);
                        }
                        c31b.A03 = listAsList;
                        c31b.A02 = jSONObjectA18.optString("default", null);
                        return new C5FT(c49102Em2, c49062Ei.A01, c31b, c49062Ei.A02);
                    } catch (JSONException e2) {
                        throw new IOException(e2);
                    }
                } catch (JSONException e3) {
                    throw new IOException(e3);
                }
            } catch (C79383mU | IndexOutOfBoundsException e4) {
                message = e4.getMessage();
                return new C49212Ex(c49102Em2, c49062Ei.A01, null, message);
            }
        } catch (IOException unused) {
            message = "Can't read config";
            return new C49212Ex(c49102Em2, c49062Ei.A01, null, message);
        }
    }
}

package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0p2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C19980p2 implements InterfaceC13230bV {
    public static final ReportFieldString A02 = AbstractC19630oQ.A9R;
    public static final ReportFieldString A03 = AbstractC19630oQ.A9S;
    public C04f A00;
    public File[] A01;

    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A0V;
    }

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws JSONException {
        int length;
        File[] fileArr = this.A01;
        if (fileArr == null || (length = fileArr.length) == 0) {
            return;
        }
        JSONObject jSONObject = null;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        Object objA15 = AnonymousClass001.A15();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObjectA15.put("schema_version", "v3");
            jSONObjectA15.put("inprogress_qpls", jSONArray);
            jSONObjectA15.put("snapshot_attributes", objA15);
        } catch (JSONException unused) {
        }
        JSONArray jSONArray2 = new JSONArray();
        if (length == 1) {
            File file = fileArr[0];
            if (file != null) {
                try {
                    C063605u c063605u = new C063605u();
                    c063605u.A0C = true;
                    for (C064105z c064105z : C04f.A01(c063605u, file)) {
                        int i = c064105z.A07;
                        jSONArray2.put(i);
                        JSONObject jSONObject2 = null;
                        JSONObject jSONObjectA152 = AnonymousClass001.A15();
                        try {
                            jSONArray.put(jSONObjectA152);
                            jSONObjectA152.put("marker_id", i);
                        } catch (JSONException unused2) {
                        }
                        List list = c064105z.A04;
                        List listUnmodifiableList = list != null ? Collections.unmodifiableList(list) : null;
                        List list2 = c064105z.A05;
                        List listUnmodifiableList2 = list2 != null ? Collections.unmodifiableList(list2) : null;
                        if (listUnmodifiableList != null && listUnmodifiableList2 != null) {
                            Iterator it = listUnmodifiableList.iterator();
                            Iterator it2 = listUnmodifiableList2.iterator();
                            while (it.hasNext() && it2.hasNext()) {
                                String strA0h = AnonymousClass001.A0h(it);
                                String strA0h2 = AnonymousClass001.A0h(it2);
                                C24750yX.A0G(strA0h, 0);
                                C24750yX.A0G(strA0h2, 1);
                                JSONObject jSONObjectA153 = jSONObject2;
                                if (jSONObject2 == null) {
                                    try {
                                        jSONObjectA153 = AnonymousClass001.A15();
                                        jSONObjectA152.put("annotations", jSONObjectA153);
                                        jSONObject2 = jSONObjectA153;
                                    } catch (JSONException unused3) {
                                    }
                                }
                                jSONObjectA153.put(strA0h, strA0h2);
                            }
                        }
                        List list3 = c064105z.A00;
                        List listUnmodifiableList3 = list3 != null ? Collections.unmodifiableList(list3) : null;
                        List list4 = c064105z.A01;
                        List listUnmodifiableList4 = list4 != null ? Collections.unmodifiableList(list4) : null;
                        if (listUnmodifiableList3 != null && listUnmodifiableList4 != null) {
                            Iterator it3 = listUnmodifiableList3.iterator();
                            Iterator it4 = listUnmodifiableList4.iterator();
                            while (it3.hasNext() && it4.hasNext()) {
                                String strA0h3 = AnonymousClass001.A0h(it3);
                                int iA02 = AnonymousClass001.A02(it4.next());
                                C24750yX.A0G(strA0h3, 0);
                                Integer numValueOf = Integer.valueOf(iA02);
                                JSONObject jSONObjectA154 = jSONObject2;
                                if (jSONObject2 == null) {
                                    try {
                                        jSONObjectA154 = AnonymousClass001.A15();
                                        jSONObjectA152.put("annotations", jSONObjectA154);
                                        jSONObject2 = jSONObjectA154;
                                    } catch (JSONException unused4) {
                                    }
                                }
                                jSONObjectA154.put(strA0h3, numValueOf);
                            }
                        }
                        List list5 = c064105z.A03;
                        List list6 = c064105z.A02;
                        if (list5 != null && list6 != null) {
                            Iterator it5 = list5.iterator();
                            Iterator it6 = list6.iterator();
                            while (it5.hasNext() && it6.hasNext()) {
                                String strA0h4 = AnonymousClass001.A0h(it5);
                                long jLongValue = ((Long) it6.next()).longValue();
                                C24750yX.A0G(strA0h4, 0);
                                if (jSONObject == null) {
                                    try {
                                        JSONObject jSONObjectA155 = AnonymousClass001.A15();
                                        jSONObjectA152.put("points", jSONObjectA155);
                                        jSONObject = jSONObjectA155;
                                    } catch (JSONException unused5) {
                                    }
                                }
                                jSONObject.put(strA0h4, jLongValue);
                            }
                        }
                    }
                } catch (Throwable th) {
                    AbstractC23000uN.A00().C3q("QPLCurrentCollect", th, null);
                }
            }
        } else {
            int i2 = 0;
            do {
                File file2 = fileArr[i2];
                if (file2 != null) {
                    try {
                        C063605u c063605u2 = new C063605u();
                        c063605u2.A0C = true;
                        for (C064105z c064105z2 : C04f.A01(c063605u2, file2)) {
                            int i3 = c064105z2.A07;
                            jSONArray2.put(i3);
                            JSONObject jSONObject3 = null;
                            JSONObject jSONObjectA156 = AnonymousClass001.A15();
                            try {
                                jSONArray.put(jSONObjectA156);
                                jSONObjectA156.put("marker_id", i3);
                            } catch (JSONException unused6) {
                            }
                            List list7 = c064105z2.A04;
                            List listUnmodifiableList5 = list7 != null ? Collections.unmodifiableList(list7) : null;
                            List list8 = c064105z2.A05;
                            List listUnmodifiableList6 = list8 != null ? Collections.unmodifiableList(list8) : null;
                            if (listUnmodifiableList5 != null && listUnmodifiableList6 != null) {
                                Iterator it7 = listUnmodifiableList5.iterator();
                                Iterator it8 = listUnmodifiableList6.iterator();
                                while (it7.hasNext() && it8.hasNext()) {
                                    String strA0h5 = AnonymousClass001.A0h(it7);
                                    String strA0h6 = AnonymousClass001.A0h(it8);
                                    C24750yX.A0G(strA0h5, 0);
                                    C24750yX.A0G(strA0h6, 1);
                                    JSONObject jSONObjectA157 = jSONObject3;
                                    if (jSONObject3 == null) {
                                        try {
                                            jSONObjectA157 = AnonymousClass001.A15();
                                            jSONObjectA156.put("annotations", jSONObjectA157);
                                            jSONObject3 = jSONObjectA157;
                                        } catch (JSONException unused7) {
                                        }
                                    }
                                    jSONObjectA157.put(strA0h5, strA0h6);
                                }
                            }
                            List list9 = c064105z2.A00;
                            List listUnmodifiableList7 = list9 != null ? Collections.unmodifiableList(list9) : null;
                            List list10 = c064105z2.A01;
                            List listUnmodifiableList8 = list10 != null ? Collections.unmodifiableList(list10) : null;
                            if (listUnmodifiableList7 != null && listUnmodifiableList8 != null) {
                                Iterator it9 = listUnmodifiableList7.iterator();
                                Iterator it10 = listUnmodifiableList8.iterator();
                                while (it9.hasNext() && it10.hasNext()) {
                                    String strA0h7 = AnonymousClass001.A0h(it9);
                                    int iA022 = AnonymousClass001.A02(it10.next());
                                    C24750yX.A0G(strA0h7, 0);
                                    Integer numValueOf2 = Integer.valueOf(iA022);
                                    JSONObject jSONObjectA158 = jSONObject3;
                                    if (jSONObject3 == null) {
                                        try {
                                            jSONObjectA158 = AnonymousClass001.A15();
                                            jSONObjectA156.put("annotations", jSONObjectA158);
                                            jSONObject3 = jSONObjectA158;
                                        } catch (JSONException unused8) {
                                        }
                                    }
                                    jSONObjectA158.put(strA0h7, numValueOf2);
                                }
                            }
                            List list11 = c064105z2.A03;
                            List list12 = c064105z2.A02;
                            if (list11 != null && list12 != null) {
                                Iterator it11 = list11.iterator();
                                Iterator it12 = list12.iterator();
                                while (it11.hasNext() && it12.hasNext()) {
                                    String strA0h8 = AnonymousClass001.A0h(it11);
                                    long jLongValue2 = ((Long) it12.next()).longValue();
                                    C24750yX.A0G(strA0h8, 0);
                                    if (jSONObject == null) {
                                        try {
                                            JSONObject jSONObjectA159 = AnonymousClass001.A15();
                                            jSONObjectA156.put("points", jSONObjectA159);
                                            jSONObject = jSONObjectA159;
                                        } catch (JSONException unused9) {
                                        }
                                    }
                                    jSONObject.put(strA0h8, jLongValue2);
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        AbstractC23000uN.A00().C3q("QPLCurrentCollect", th2, null);
                    }
                }
                i2++;
            } while (i2 < length);
        }
        String string = jSONArray2.toString();
        if (string == null) {
            string = "[]";
        }
        c19700oY.A0A(A02, string);
        String strA03 = C24750yX.A03(jSONObjectA15);
        c19700oY.A0A(A03, strA03);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.put("marker_len", String.valueOf(string.length()));
        AbstractC23000uN.A01("full_len", String.valueOf(strA03.length()), mapA0w).BuH("QPLCurrentCollect", mapA0w);
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }
}

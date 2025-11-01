package p000X;

import com.facebook.videolite.transcoder.base.SphericalMetadata;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.QZw */
/* loaded from: classes10.dex */
public final class C53733QZw {
    public static final C53697QXl A0N = new C53697QXl();
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final long A06;
    public final long A07;
    public final long A08;
    public final SphericalMetadata A09;
    public final String A0A;
    public final String A0B;
    public final String A0C;
    public final String A0D;
    public final String A0E;
    public final String A0F;
    public final String A0G;
    public final String A0H;
    public final String A0I;
    public final String A0J;
    public final HashMap A0K;
    public final Set A0L;
    public final boolean A0M;

    public C53733QZw(SphericalMetadata sphericalMetadata, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, HashMap map, Set set, int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, long j3, boolean z) {
        C24750yX.A0G(set, 23);
        this.A07 = j;
        this.A05 = i;
        this.A03 = i2;
        this.A04 = i3;
        this.A02 = i4;
        this.A01 = i5;
        this.A06 = j2;
        this.A08 = j3;
        this.A00 = i6;
        this.A09 = sphericalMetadata;
        this.A0E = str;
        this.A0J = str2;
        this.A0C = str3;
        this.A0H = str4;
        this.A0F = str5;
        this.A0B = str6;
        this.A0A = str7;
        this.A0M = z;
        this.A0D = str8;
        this.A0G = str9;
        this.A0K = map;
        this.A0I = str10;
        this.A0L = set;
    }

    public final JSONObject A00() throws JSONException {
        JSONObject jSONObjectA00 = C53697QXl.A00(this);
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        HashMap map = this.A0K;
        if (map != null) {
            Iterator itA0t = C18O.A0t(map);
            while (itA0t.hasNext()) {
                PfR pfR = (PfR) C18N.A0o(itA0t);
                AbstractMap abstractMapA10 = AbstractC50863Ofy.A10(pfR, map);
                if (abstractMapA10 != null) {
                    String strName = pfR.name();
                    JSONObject jSONObjectA152 = AnonymousClass001.A15();
                    Iterator itA0t2 = C18O.A0t(abstractMapA10);
                    while (itA0t2.hasNext()) {
                        int iA01 = AnonymousClass001.A01(C18N.A0o(itA0t2));
                        List list = (List) AbstractC50863Ofy.A0o(abstractMapA10, iA01);
                        if (list != null) {
                            String strValueOf = String.valueOf(iA01);
                            JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                jSONArrayA12.put(C53697QXl.A00((C53733QZw) it.next()));
                            }
                            jSONObjectA152.put(strValueOf, jSONArrayA12);
                        }
                    }
                    jSONObjectA15.put(strName, jSONObjectA152);
                }
            }
        }
        jSONObjectA00.putOpt("typeToMediaMetadataMap", jSONObjectA15);
        return jSONObjectA00;
    }

    public String toString() {
        try {
            String string = A00().toString();
            C24750yX.A0F(string);
            return string;
        } catch (JSONException unused) {
            return "";
        }
    }
}

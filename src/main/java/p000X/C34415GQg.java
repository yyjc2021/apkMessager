package p000X;

import android.os.Bundle;
import java.util.Arrays;

/* renamed from: X.GQg */
/* loaded from: classes7.dex */
public final class C34415GQg {
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;

    public C34415GQg(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.A04 = str;
        this.A03 = str2;
        this.A00 = str3;
        this.A01 = str4;
        this.A05 = str5;
        this.A06 = str6;
        this.A02 = str7;
        this.A07 = str8;
    }

    public static C34415GQg A00(Bundle bundle) {
        return bundle == null ? A01("appmanager_missing_utm_bundle") : new C34415GQg(bundle.getString("utm_source", "appmanager_unknown"), bundle.getString("utm_medium", "appmanager_unknown"), bundle.getString("utm_campaign", "appmanager_unknown"), bundle.getString("utm_content", "appmanager_unknown"), bundle.getString("utm_term", "appmanager_unknown"), bundle.getString("utm_id", "appmanager_unknown"), bundle.getString("impression_id", ""), bundle.getString("custom_data", ""));
    }

    public static C34415GQg A01(String str) {
        return new C34415GQg("appmanager_unknown", "appmanager_unknown", str, "appmanager_unknown", "appmanager_unknown", "appmanager_unknown", "", "");
    }

    public Bundle A02() {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("utm_source", this.A04);
        bundleA0G.putString("utm_medium", this.A03);
        bundleA0G.putString("utm_campaign", this.A00);
        bundleA0G.putString("utm_content", this.A01);
        bundleA0G.putString("utm_term", this.A05);
        bundleA0G.putString("utm_id", this.A06);
        bundleA0G.putString("impression_id", this.A02);
        bundleA0G.putString("custom_data", this.A07);
        return bundleA0G;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                C34415GQg c34415GQg = (C34415GQg) obj;
                if (!AbstractC57752iI.A00(this.A04, c34415GQg.A04) || !AbstractC57752iI.A00(this.A03, c34415GQg.A03) || !AbstractC57752iI.A00(this.A00, c34415GQg.A00) || !AbstractC57752iI.A00(this.A01, c34415GQg.A01) || !AbstractC57752iI.A00(this.A05, c34415GQg.A05) || !AbstractC57752iI.A00(this.A06, c34415GQg.A06) || !AbstractC57752iI.A00(this.A02, c34415GQg.A02) || !AbstractC57752iI.A00(this.A07, c34415GQg.A07)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A04, this.A03, this.A00, this.A01, this.A05, this.A06, this.A02, this.A07});
    }
}

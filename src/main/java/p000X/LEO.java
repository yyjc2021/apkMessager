package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class LEO extends C0JW {

    /* renamed from: $t */
    public final int f2695$t;
    public final Object A00;
    public final String A01;
    public final boolean A02;

    public LEO(JSONObject jSONObject) {
        this.f2695$t = 1;
        this.A01 = "com.bloks.www.bloks.caa.login.process_client_data_and_redirect";
        this.A00 = jSONObject;
        this.A02 = false;
    }

    public boolean equals(Object obj) {
        int i;
        if (this.f2695$t != 0) {
            if (this == obj) {
                return true;
            }
            i = 1;
        } else {
            if (this == obj) {
                return true;
            }
            i = 0;
        }
        if (!(obj instanceof LEO)) {
            return false;
        }
        LEO leo = (LEO) obj;
        return leo.f2695$t == i && C24750yX.areEqual(this.A01, leo.A01) && C24750yX.areEqual(this.A00, leo.A00) && this.A02 == leo.A02;
    }

    public int hashCode() {
        return AbstractC93734aB.A00(AnonymousClass002.A03(this.A00, AbstractC93734aB.A03(this.A01)), this.A02);
    }

    @NeverInline
    public LEO(String str, Map map, boolean z) {
        this.f2695$t = 0;
        C18P.A1I(str, map);
        this.A01 = str;
        this.A00 = map;
        this.A02 = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public LEO(String str, Map map) {
        this(str, map, false);
        this.f2695$t = 0;
    }
}

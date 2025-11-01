package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public final class N3I {
    public int A00;
    public MigColorScheme A01;
    public String A02;
    public String A03;
    public boolean A04;
    public final Map A05;
    public final Map A06;

    @NeverInline
    public N3I(String str) {
        C24750yX.A0G(str, 1);
        this.A02 = str;
        this.A06 = C18N.A10();
        this.A05 = C18N.A10();
        this.A00 = 719983200;
    }

    @NeverInline
    public final C46106LqV A00() {
        String str = this.A02;
        HashMap mapA01 = C3K5.A01(this.A06);
        Map mapA0A = C05A.A0A(this.A05);
        int i = this.A00;
        return new C46106LqV(this.A01, null, str, this.A03, mapA01, mapA0A, i, this.A04);
    }

    public final void A01(Object obj, String str) {
        C24750yX.A0G(obj, 1);
        this.A05.put(str, obj);
    }

    @NeverInline
    public final void A02(String str, String str2) {
        C24750yX.A0G(str, 0);
        this.A06.put(str, str2);
    }
}

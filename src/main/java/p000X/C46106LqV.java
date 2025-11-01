package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.LqV */
/* loaded from: classes9.dex */
public final class C46106LqV extends C0JW {
    public final int A00;
    public final MigColorScheme A01;
    public final HTZ A02;
    public final String A03;
    public final String A04;
    public final Map A05;
    public final Map A06;
    public final boolean A07;

    @NeverInline
    public C46106LqV(MigColorScheme migColorScheme, HTZ htz, String str, String str2, Map map, Map map2, int i, boolean z) {
        this.A03 = str;
        this.A06 = map;
        this.A05 = map2;
        this.A00 = i;
        this.A04 = str2;
        this.A07 = z;
        this.A02 = htz;
        this.A01 = migColorScheme;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46106LqV) {
                C46106LqV c46106LqV = (C46106LqV) obj;
                if (!C24750yX.areEqual(this.A03, c46106LqV.A03) || !C24750yX.areEqual(this.A06, c46106LqV.A06) || !C24750yX.areEqual(this.A05, c46106LqV.A05) || this.A00 != c46106LqV.A00 || !C24750yX.areEqual(this.A04, c46106LqV.A04) || this.A07 != c46106LqV.A07 || !C24750yX.areEqual(this.A02, c46106LqV.A02) || !C24750yX.areEqual(this.A01, c46106LqV.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01((((AnonymousClass002.A03(this.A05, AnonymousClass002.A03(this.A06, AbstractC93734aB.A03(this.A03))) + this.A00) * 31) + C18P.A05(this.A04)) * 31, this.A07) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MSGBloksScreen(appId=");
        sbA0k.append(this.A03);
        sbA0k.append(", params=");
        sbA0k.append(this.A06);
        sbA0k.append(", nativeProps=");
        sbA0k.append(this.A05);
        sbA0k.append(", ttiMarkerId=");
        sbA0k.append(this.A00);
        sbA0k.append(", screenId=");
        sbA0k.append(this.A04);
        sbA0k.append(", hasNoNavBar=");
        sbA0k.append(this.A07);
        sbA0k.append(", screenData=");
        sbA0k.append(this.A02);
        sbA0k.append(", colorScheme=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}

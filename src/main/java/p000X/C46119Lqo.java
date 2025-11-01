package p000X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.iabadscontext.IABAdsBwIntegrationExtension;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* renamed from: X.Lqo */
/* loaded from: classes9.dex */
public final class C46119Lqo extends C0JW {

    /* renamed from: $t */
    public final int f2766$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C46119Lqo(int i) {
        this();
        this.f2766$t = i;
        if (i != 0) {
            return;
        }
        this.f2766$t = 0;
        Integer num = C0RG.A00;
        this(num, num, (Long) null, (String) null, (String) null, (String) null, (String) null);
    }

    public static /* synthetic */ C46119Lqo A00(C46119Lqo c46119Lqo, D5V d5v, String str, String str2, String str3, String str4, Set set, int i) {
        String str5 = str4;
        String str6 = str3;
        Set set2 = set;
        String str7 = str2;
        String str8 = str;
        D5V d5v2 = d5v;
        if ((i & 1) != 0) {
            d5v2 = (D5V) c46119Lqo.A00;
        }
        if ((i & 2) != 0) {
            str8 = c46119Lqo.A05;
        }
        if ((i & 4) != 0) {
            str7 = c46119Lqo.A03;
        }
        if ((i & 8) != 0) {
            str6 = c46119Lqo.A06;
        }
        List list = (List) c46119Lqo.A01;
        if ((i & 32) != 0) {
            set2 = (Set) c46119Lqo.A02;
        }
        if ((i & 64) != 0) {
            str5 = c46119Lqo.A04;
        }
        AbstractC165637oT.A11(0, d5v2, str7, list);
        C24750yX.A0G(set2, 5);
        return new C46119Lqo(d5v2, str8, str7, str6, str5, list, set2);
    }

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        switch (this.f2766$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C46119Lqo)) {
                    return false;
                }
                C46119Lqo c46119Lqo = (C46119Lqo) obj;
                if (c46119Lqo.f2766$t != 0 || this.A00 != c46119Lqo.A00 || this.A02 != c46119Lqo.A02 || !C24750yX.areEqual(this.A05, c46119Lqo.A05) || !C24750yX.areEqual(this.A01, c46119Lqo.A01) || !C24750yX.areEqual(this.A03, c46119Lqo.A03) || !C24750yX.areEqual(this.A04, c46119Lqo.A04)) {
                    return false;
                }
                obj2 = this.A06;
                obj3 = c46119Lqo.A06;
                break;
            case 1:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C46119Lqo)) {
                    return false;
                }
                C46119Lqo c46119Lqo2 = (C46119Lqo) obj;
                if (c46119Lqo2.f2766$t != 1 || !C24750yX.areEqual(this.A00, c46119Lqo2.A00) || !C24750yX.areEqual(this.A05, c46119Lqo2.A05) || !C24750yX.areEqual(this.A03, c46119Lqo2.A03) || !C24750yX.areEqual(this.A06, c46119Lqo2.A06) || !C24750yX.areEqual(this.A01, c46119Lqo2.A01) || !C24750yX.areEqual(this.A02, c46119Lqo2.A02)) {
                    return false;
                }
                obj2 = this.A04;
                obj3 = c46119Lqo2.A04;
                break;
                break;
            case 2:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C46119Lqo)) {
                    return false;
                }
                C46119Lqo c46119Lqo3 = (C46119Lqo) obj;
                if (c46119Lqo3.f2766$t != 2 || !C24750yX.areEqual(this.A04, c46119Lqo3.A04) || !C24750yX.areEqual(this.A00, c46119Lqo3.A00) || !C24750yX.areEqual(this.A05, c46119Lqo3.A05) || !C24750yX.areEqual(this.A06, c46119Lqo3.A06) || !C24750yX.areEqual(this.A02, c46119Lqo3.A02) || !C24750yX.areEqual(this.A03, c46119Lqo3.A03)) {
                    return false;
                }
                obj2 = this.A01;
                obj3 = c46119Lqo3.A01;
                break;
            case 3:
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C46119Lqo)) {
                    return false;
                }
                C46119Lqo c46119Lqo4 = (C46119Lqo) obj;
                if (c46119Lqo4.f2766$t != 3 || !C24750yX.areEqual(this.A01, c46119Lqo4.A01) || this.A00 != c46119Lqo4.A00 || !C24750yX.areEqual(this.A06, c46119Lqo4.A06) || !C24750yX.areEqual(this.A03, c46119Lqo4.A03) || !C24750yX.areEqual(this.A05, c46119Lqo4.A05) || !C24750yX.areEqual(this.A04, c46119Lqo4.A04)) {
                    return false;
                }
                obj2 = this.A02;
                obj3 = c46119Lqo4.A02;
                break;
                break;
            default:
                return super.equals(obj);
        }
        return C24750yX.areEqual(obj2, obj3);
    }

    public int hashCode() {
        int iA03;
        int iA02;
        String str;
        switch (this.f2766$t) {
            case 0:
                Integer num = (Integer) this.A00;
                int iA032 = C18Q.A03(num, PxK.A00(num)) * 31;
                Integer num2 = (Integer) this.A02;
                iA03 = (((((((AbstractC36440HSv.A0A(num2, PxL.A00(num2), iA032) + C18P.A05(this.A05)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31;
                str = this.A06;
                iA02 = AbstractC93734aB.A04(str);
                return iA03 + iA02;
            case 1:
                iA03 = AnonymousClass002.A03(this.A02, AnonymousClass002.A03(this.A01, (AnonymousClass001.A04(this.A03, (C18N.A06(this.A00) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A06)) * 31));
                str = this.A04;
                iA02 = AbstractC93734aB.A04(str);
                return iA03 + iA02;
            case 2:
                iA02 = AnonymousClass001.A04(this.A03, AnonymousClass002.A03(this.A02, AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A05, AnonymousClass002.A03(this.A00, AbstractC93734aB.A03(this.A04))))));
                iA03 = AnonymousClass001.A00(this.A01);
                return iA03 + iA02;
            case 3:
                iA03 = (((((((AnonymousClass002.A03(this.A00, C18N.A06(this.A01)) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A05)) * 31) + C18P.A05(this.A04)) * 31;
                iA02 = AbstractC93734aB.A02(this.A02);
                return iA03 + iA02;
            default:
                return super.hashCode();
        }
    }

    public String toString() {
        StringBuilder sbA0k;
        switch (this.f2766$t) {
            case 0:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("BwIAdsInfo(bwIType=");
                Integer num = (Integer) this.A00;
                sbA0k.append(num != null ? PxK.A00(num) : StrictModeDI.empty);
                sbA0k.append(", partnerType=");
                Integer num2 = (Integer) this.A02;
                sbA0k.append(num2 != null ? PxL.A00(num2) : StrictModeDI.empty);
                sbA0k.append(", initialUrl=");
                sbA0k.append(this.A05);
                sbA0k.append(", oauthIntegrationId=");
                sbA0k.append(this.A01);
                sbA0k.append(", apiKey=");
                sbA0k.append(this.A03);
                sbA0k.append(", bauProductUrl=");
                sbA0k.append(this.A04);
                sbA0k.append(", pageName=");
                sbA0k.append(this.A06);
                break;
            case 1:
            case 2:
            default:
                return super.toString();
            case 3:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("DeviceConfig(deviceUUID=");
                sbA0k.append(this.A01);
                sbA0k.append(AbstractC36434HSp.A00(149));
                sbA0k.append(this.A00);
                sbA0k.append(", socBuild=");
                sbA0k.append(this.A06);
                sbA0k.append(AbstractC36434HSp.A00(143));
                sbA0k.append(this.A03);
                sbA0k.append(", serialNumber=");
                sbA0k.append(this.A05);
                sbA0k.append(AbstractC36434HSp.A00(157));
                sbA0k.append(this.A04);
                sbA0k.append(", nodeId=");
                sbA0k.append(this.A02);
                break;
        }
        return C18P.A0o(sbA0k);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C46119Lqo(EnumC39954Ixb enumC39954Ixb, UUID uuid) {
        this(enumC39954Ixb, (Integer) null, (String) null, (String) null, (String) null, (String) null, uuid);
        this.f2766$t = 3;
    }

    public C46119Lqo(Bitmap bitmap, Uri uri, C2D2 c2d2, String str, String str2, String str3, String str4) {
        this.f2766$t = 2;
        C18O.A1O(str, 1, str4);
        this.A04 = str;
        this.A00 = bitmap;
        this.A05 = str2;
        this.A06 = str3;
        this.A02 = uri;
        this.A03 = str4;
        this.A01 = c2d2;
    }

    @NeverInline
    public C46119Lqo(EnumC39954Ixb enumC39954Ixb, Integer num, String str, String str2, String str3, String str4, UUID uuid) {
        this.f2766$t = 3;
        C18P.A1I(uuid, enumC39954Ixb);
        this.A01 = uuid;
        this.A00 = enumC39954Ixb;
        this.A06 = str;
        this.A03 = str2;
        this.A05 = str3;
        this.A04 = str4;
        this.A02 = num;
    }

    public C46119Lqo(Integer num, Integer num2, Long l, String str, String str2, String str3, String str4) {
        this.f2766$t = 0;
        C18P.A1I(num, num2);
        this.A00 = num;
        this.A02 = num2;
        this.A05 = str;
        this.A01 = l;
        this.A03 = str2;
        this.A04 = str3;
        this.A06 = str4;
    }

    public C46119Lqo(D5V d5v, String str, String str2, String str3, String str4, List list, Set set) {
        this.f2766$t = 1;
        this.A00 = d5v;
        this.A05 = str;
        this.A03 = str2;
        this.A06 = str3;
        this.A01 = list;
        this.A02 = set;
        this.A04 = str4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C46119Lqo(IABAdsBwIntegrationExtension iABAdsBwIntegrationExtension) {
        this(iABAdsBwIntegrationExtension.A01, iABAdsBwIntegrationExtension.A02, iABAdsBwIntegrationExtension.A03, iABAdsBwIntegrationExtension.A08, iABAdsBwIntegrationExtension.A05, iABAdsBwIntegrationExtension.A06, iABAdsBwIntegrationExtension.A09);
        this.f2766$t = 0;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C46119Lqo() {
        this.f2766$t = 1;
        C25873CHt c25873CHt = C25873CHt.A00;
        C17700kr c17700kr = C17700kr.A00;
        this(new D5V(null, c25873CHt, null, c17700kr), (String) null, "", (String) null, (String) null, c17700kr, C18170lm.A00);
    }
}

package p000X;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import java.util.Map;

/* renamed from: X.32H */
/* loaded from: classes2.dex */
public final class C32H extends C32J {
    public int A00;
    public EnumC55652eE A01;
    public EnumC55662eF A02;
    public Integer A03;
    public Long A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public Map A0E;
    public final int A0F;
    public final Class A0G;
    public final Integer A0H;
    public final String A0I;
    public final Map A0J;
    public final /* synthetic */ C32I A0K;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C32H(Fragment fragment, C32I c32i, Integer num) {
        String stringExtra;
        Intent intent;
        this.A0K = c32i;
        int iHashCode = fragment.hashCode();
        this.A0F = iHashCode;
        this.A0J = AnonymousClass001.A0w();
        this.A08 = fragment instanceof InterfaceC83863v3 ? ((InterfaceC83863v3) fragment).AYw() : null;
        this.A0G = fragment.getClass();
        Bundle bundle = fragment.mArguments;
        if (bundle == null) {
            stringExtra = null;
        } else if (bundle.containsKey("key_uri")) {
            stringExtra = bundle.getString("key_uri");
        } else if (bundle.containsKey("tab_root_intent") && (intent = (Intent) bundle.get("tab_root_intent")) != null) {
            stringExtra = intent.getStringExtra(AbstractC76793hO.A00(152));
        }
        this.A0I = stringExtra;
        char[] cArr = C32I.A0O;
        this.A0B = C3DN.A00();
        this.A0C = AbstractC55732eM.A00(c32i.A02.now());
        this.A0H = num;
        if (num != null && iHashCode == num.intValue()) {
            throw C18N.A0k();
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !C24750yX.A0T(this, obj)) {
            return false;
        }
        C32H c32h = (C32H) obj;
        if (this.A0F != c32h.A0F || this.A00 != c32h.A00) {
            return false;
        }
        String str = this.A08;
        String str2 = c32h.A08;
        if (str != null) {
            if (!str.equals(str2)) {
                return false;
            }
        } else if (str2 != null) {
            return false;
        }
        if (!C24750yX.areEqual(this.A0G, c32h.A0G) || !C24750yX.areEqual(this.A0B, c32h.A0B)) {
            return false;
        }
        String str3 = this.A0I;
        String str4 = c32h.A0I;
        if (str3 != null) {
            if (!str3.equals(str4)) {
                return false;
            }
        } else if (str4 != null) {
            return false;
        }
        if (!C24750yX.areEqual(this.A0C, c32h.A0C)) {
            return false;
        }
        Integer num = this.A0H;
        Integer num2 = c32h.A0H;
        if (num != null) {
            if (!num.equals(num2)) {
                return false;
            }
        } else if (num2 != null) {
            return false;
        }
        String str5 = this.A07;
        String str6 = c32h.A07;
        if (str5 != null) {
            if (!str5.equals(str6)) {
                return false;
            }
        } else if (str6 != null) {
            return false;
        }
        String str7 = this.A0D;
        String str8 = c32h.A0D;
        if (str7 != null) {
            if (!str7.equals(str8)) {
                return false;
            }
        } else if (str8 != null) {
            return false;
        }
        String str9 = this.A06;
        String str10 = c32h.A06;
        if (str9 != null) {
            if (!str9.equals(str10)) {
                return false;
            }
        } else if (str10 != null) {
            return false;
        }
        String str11 = this.A0A;
        String str12 = c32h.A0A;
        if (str11 != null) {
            if (!str11.equals(str12)) {
                return false;
            }
        } else if (str12 != null) {
            return false;
        }
        String str13 = this.A09;
        String str14 = c32h.A09;
        if (str13 != null) {
            if (!str13.equals(str14)) {
                return false;
            }
        } else if (str14 != null) {
            return false;
        }
        Map map = this.A0E;
        Map map2 = c32h.A0E;
        if (map != null) {
            if (!map.equals(map2)) {
                return false;
            }
        } else if (map2 != null) {
            return false;
        }
        return C24750yX.areEqual(this.A0J, c32h.A0J);
    }

    public int hashCode() {
        int iA04 = (((((((((((AnonymousClass001.A04(this.A0C, (((AnonymousClass001.A04(this.A0B, AnonymousClass002.A03(this.A0G, ((this.A0F * 31) + C18P.A06(this.A08)) * 31)) + C18P.A06(this.A0I)) * 31) + this.A00) * 31) + AnonymousClass001.A03(this.A0H)) * 31) + C18P.A06(this.A07)) * 31) + C18P.A06(this.A0D)) * 31) + C18P.A06(this.A06)) * 31) + C18P.A06(this.A0A)) * 31) + C18P.A06(this.A09)) * 31;
        Map map = this.A0E;
        return C18N.A07(this.A0J, (iA04 + (map != null ? map.hashCode() : 0)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("\n        FragmentSession{fragmentInstanceId=");
        sbA0k.append(this.A0F);
        sbA0k.append(",\n        moduleName='");
        sbA0k.append(this.A08);
        sbA0k.append("',\n        fragmentClass=");
        sbA0k.append(this.A0G);
        sbA0k.append(",\n        sessionId='");
        sbA0k.append(this.A0B);
        sbA0k.append("',\n        keyURI='");
        sbA0k.append(this.A0I);
        sbA0k.append("',\n        subsessionId=");
        sbA0k.append(this.A00);
        sbA0k.append(",\n        subsessionTimestamp='");
        sbA0k.append(this.A0C);
        sbA0k.append("',\n        parentFragmentInstanceId=");
        sbA0k.append(this.A0H);
        sbA0k.append(",\n        currentSurfaceLinkId='");
        sbA0k.append(this.A07);
        sbA0k.append("',\n        surfaceName='");
        sbA0k.append(this.A0D);
        sbA0k.append("',\n        bookmarkTypeName='");
        sbA0k.append(this.A06);
        sbA0k.append("',\n        badgeCount=");
        sbA0k.append(this.A03);
        sbA0k.append(",\n        badgeType='");
        sbA0k.append(this.A05);
        sbA0k.append("',\n        promoSource='");
        sbA0k.append(this.A01);
        sbA0k.append("',\n        promoType='");
        sbA0k.append(this.A02);
        sbA0k.append("',\n        promoId='");
        sbA0k.append(this.A04);
        sbA0k.append("',\n        originalNavigationTapPoint='");
        sbA0k.append(this.A0A);
        sbA0k.append("',\n        navigationTapPoint='");
        sbA0k.append(this.A09);
        sbA0k.append("',\n        extras='");
        sbA0k.append(this.A0E);
        sbA0k.append("',\n        childFragmentSessions=");
        sbA0k.append(this.A0J);
        return AbstractC18280lx.A0m(AnonymousClass001.A0e("}\n        ", sbA0k));
    }
}

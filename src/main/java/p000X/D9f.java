package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Map;

/* loaded from: classes6.dex */
public final class D9f {
    public static final C33331bj A00(E64 e64) {
        String strA02 = A02(e64, true);
        String strA022 = A02(e64, false);
        C24750yX.A0G(strA02, 0);
        Map map = AbstractC26632Cgx.A00;
        Number numberA0m = C18N.A0m(strA02, map);
        int iIntValue = numberA0m != null ? numberA0m.intValue() : -1;
        C24750yX.A0G(strA022, 0);
        Number numberA0m2 = C18N.A0m(strA022, map);
        int iIntValue2 = numberA0m2 != null ? numberA0m2.intValue() : -1;
        if (iIntValue == -1 || iIntValue2 == -1) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0x("Could not find drawable for ", strA02, " or ", strA022));
        }
        C33291be c33291beA0Z = AbstractC22352AkD.A0Z();
        AbstractC22353AkE.A1O(c33291beA0Z, iIntValue);
        return AbstractC22359AkK.A0S(c33291beA0Z, iIntValue2);
    }

    public static CAY A01(D9f d9f, MigColorScheme migColorScheme, boolean z) {
        int iA03 = d9f.A03(CO9.A0O, migColorScheme);
        return new CAY(null, Integer.valueOf(iA03), d9f.A03(CO9.A0N, migColorScheme), 250, z);
    }

    public static final String A02(E64 e64, boolean z) {
        String strA04;
        String str;
        StringBuilder sbA0k;
        String str2;
        if (e64 instanceof COA) {
            strA04 = C24750yX.A04(((COA) e64).name());
            str = z ? "__light" : "__dark";
            sbA0k = AnonymousClass001.A0k();
            str2 = "pb_j_messenger_chroma_nux___interstitial_illustrations_";
        } else {
            if (!(e64 instanceof CO9)) {
                return "";
            }
            strA04 = C24750yX.A04(((CO9) e64).name());
            str = z ? "__light" : "__dark";
            sbA0k = AnonymousClass001.A0k();
            str2 = "pb_j_messenger_ui_illustrations_";
        }
        sbA0k.append(str2);
        return C18P.A0n(strA04, str, sbA0k);
    }

    public final int A03(E64 e64, MigColorScheme migColorScheme) {
        C24750yX.A0I(migColorScheme, e64);
        return AbstractC22359AkK.A02(A00(e64), migColorScheme);
    }
}

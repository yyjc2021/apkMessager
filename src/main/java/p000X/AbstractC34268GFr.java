package p000X;

import android.os.Bundle;

/* renamed from: X.GFr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC34268GFr {
    public static final EnumC32463FLf A00(Bundle bundle) {
        String string;
        String str;
        if (bundle != null) {
            if (C18N.A1X(ECG.A0d(68201), 2342164671462721496L) && (string = bundle.getString("contact_destination_type")) != null) {
                for (Integer num : C0RG.A00(4)) {
                    switch (num.intValue()) {
                        case 1:
                            str = "IGD_USER";
                            break;
                        case 2:
                            str = "MSGR_CONTACT";
                            break;
                        case 3:
                            str = "MSGR_GROUP";
                            break;
                        default:
                            str = "IGD_THREAD";
                            break;
                    }
                    if (str.equals(string)) {
                        return EnumC32463FLf.A0C;
                    }
                }
            }
            if (bundle.getString("android.intent.extra.shortcut.ID") != null) {
                return EnumC32463FLf.A05;
            }
        }
        return C18N.A1X(ECG.A0d(68201), 36319944262696802L) ? EnumC32463FLf.A03 : EnumC32463FLf.A04;
    }

    public static final String A01(String str) {
        String strA0k = AbstractC10760Rg.A0k("share_tam_xma_meta", "_", str);
        C24750yX.A0C(strA0k);
        return strA0k;
    }
}

package p000X;

import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactEntryModel;
import com.facebook.browser.lite.extensions.autofill.base.model.data.contact.ContactValuesModel;

/* renamed from: X.N4i, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC48420N4i {
    public static final boolean A00(ContactEntryModel contactEntryModel) {
        ContactValuesModel contactValuesModel = contactEntryModel.A00;
        String str = contactValuesModel.A02;
        if (str != null && str.length() != 0) {
            return true;
        }
        String str2 = contactValuesModel.A01;
        if (str2 != null && str2.length() != 0) {
            return true;
        }
        String str3 = contactValuesModel.A00;
        if (str3 != null && str3.length() != 0) {
            return true;
        }
        String str4 = contactValuesModel.A0C;
        if (str4 != null && str4.length() != 0) {
            return true;
        }
        String str5 = contactValuesModel.A0F;
        if (str5 != null && str5.length() != 0) {
            return true;
        }
        String str6 = contactValuesModel.A0E;
        if (str6 != null && str6.length() != 0) {
            return true;
        }
        String str7 = contactValuesModel.A07;
        return (str7 == null || str7.length() == 0) ? false : true;
    }

    public static final boolean A01(EnumC99524kr enumC99524kr, NG9 ng9) {
        C99424kh c99424kh;
        long j;
        int iOrdinal = enumC99524kr.ordinal();
        if (iOrdinal == 0) {
            c99424kh = ng9.A0D;
            j = 36311728007876399L;
        } else if (iOrdinal == 1) {
            c99424kh = ng9.A0D;
            j = 36311728008073010L;
        } else {
            if (iOrdinal != 3) {
                return false;
            }
            c99424kh = ng9.A0D;
            j = 36311728008007473L;
        }
        return C18N.A1X(c99424kh.A00, j);
    }
}

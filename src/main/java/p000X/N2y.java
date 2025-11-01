package p000X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import android.telephony.TelephonyManager;
import com.facebook.inject.FbInjector;
import com.facebook.phonenumbers.NumberParseException;
import com.facebook.phonenumbers.PhoneNumberUtil;
import com.facebook.phonenumbers.Phonenumber$PhoneNumber;
import java.util.ArrayList;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class N2y {
    public final Context A00 = FbInjector.A00();
    public final C0M4 A01 = C271818c.A00(131168);
    public final C0M4 A02 = AbstractC93744aC.A0G();

    public String A00() throws NumberFormatException {
        Uri uri;
        ContentResolver contentResolver = (ContentResolver) C28231Dh.A01(this.A00, 131205);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (ContactsContract.RawContactsEntity.PROFILE_CONTENT_URI != null && (uri = ContactsContract.Profile.CONTENT_URI) != null) {
            Cursor cursorA01 = null;
            try {
                cursorA01 = C09J.A01(contentResolver, Uri.withAppendedPath(uri, "data"), null, "contact_id", new String[]{"_id", "mimetype", "data1", "contact_last_updated_timestamp"}, null, 191255867);
                if (cursorA01 != null) {
                    cursorA01.moveToPosition(-1);
                    while (cursorA01.moveToNext()) {
                        if ("vnd.android.cursor.item/phone_v2".equals(AbstractC93744aC.A0m(cursorA01, "mimetype"))) {
                            String strA0m = AbstractC93744aC.A0m(cursorA01, "data1");
                            Long.parseLong(AbstractC93744aC.A0m(cursorA01, "contact_last_updated_timestamp"));
                            C46747MOb c46747MOb = new C46747MOb();
                            c46747MOb.A00 = strA0m;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0t.add(c46747MOb);
                        }
                    }
                    cursorA01.close();
                }
            } catch (Exception e) {
                AbstractC19000nL.A04("OnDeviceDataUtils", "Exception while querying me contacts", e);
                if (cursorA01 != null) {
                    cursorA01.close();
                }
            }
        }
        if (arrayListA0t.isEmpty()) {
            return null;
        }
        return ((C46747MOb) arrayListA0t.get(0)).A00;
    }

    public String A01() {
        Context context = this.A00;
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        String line1Number = null;
        if (telephonyManager == null || !MaV.A00(context)) {
            return null;
        }
        try {
            line1Number = telephonyManager.getLine1Number();
            return line1Number;
        } catch (SecurityException e) {
            C18N.A0I(this.A02).DBI("OnDeviceDataUtils_getSimPhoneNumber", AbstractC10760Rg.A0Z("Security Exception while getting Line 1 Number: ", e.toString()));
            return line1Number;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0054 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A02() {
        Object[] objArr;
        String str;
        String upperCase;
        String simCountryIso;
        String strA01 = A01();
        Phonenumber$PhoneNumber phonenumber$PhoneNumber = null;
        if (strA01 != null) {
            TelephonyManager telephonyManager = (TelephonyManager) this.A00.getSystemService("phone");
            if (telephonyManager != null && (simCountryIso = telephonyManager.getSimCountryIso()) != null) {
                upperCase = simCountryIso.toUpperCase(Locale.US);
                if (upperCase != null) {
                    try {
                        phonenumber$PhoneNumber = ((PhoneNumberUtil) this.A01.get()).parse(strA01, upperCase);
                    } catch (NumberParseException e) {
                        objArr = new Object[]{e};
                        str = "Failed to parse phone number";
                        AbstractC19000nL.A04("OnDeviceDataUtils", str, objArr);
                        if (phonenumber$PhoneNumber != null) {
                        }
                    }
                }
            }
        } else {
            strA01 = A00();
            if (strA01 != null) {
                try {
                    String str2 = (String) AbstractC272018e.A07(this.A00, 114745);
                    C0M4 c0m4 = this.A01;
                    String regionCodeForNumber = ((PhoneNumberUtil) c0m4.get()).getRegionCodeForNumber(((PhoneNumberUtil) c0m4.get()).parse(strA01, str2));
                    if (regionCodeForNumber != null) {
                        upperCase = regionCodeForNumber.toUpperCase(Locale.US);
                        if (upperCase != null) {
                        }
                    }
                } catch (NumberParseException e2) {
                    objArr = new Object[]{e2};
                    str = "Failed to get region code from me contact";
                    AbstractC19000nL.A04("OnDeviceDataUtils", str, objArr);
                    if (phonenumber$PhoneNumber != null) {
                    }
                }
            }
        }
        if (phonenumber$PhoneNumber != null) {
            return ((PhoneNumberUtil) this.A01.get()).format(phonenumber$PhoneNumber, PhoneNumberUtil.PhoneNumberFormat.NATIONAL);
        }
        return null;
    }
}

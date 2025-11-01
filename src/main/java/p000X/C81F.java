package p000X;

import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.phonenumbers.NumberParseException;
import com.facebook.phonenumbers.PhoneNumberUtil;
import com.facebook.phonenumbers.Phonenumber$PhoneNumber;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.81F */
/* loaded from: classes5.dex */
public final class C81F {
    public final C273418w A00 = C273518x.A00(69194);
    public final C03L A01 = new C03L("\\+?\\d[\\d\\s\\-\\(\\)\\.]{7,15}(?=\\s|$)");
    public final List A02;

    public C81F() {
        String[] strArr = new String[251];
        System.arraycopy(new String[]{"+886", "+93", "+355", "+213", "+1", "+376", "+244", "+1", "+672", "+1", "+54", "+374", "+297", "+61", "+43", "+994", "+1", "+973", "+880", "+1", "+375", "+32", "+501", "+229", "+1", "+975", "+591"}, 0, strArr, 0, 27);
        System.arraycopy(new String[]{"+599", "+387", "+267", "+47", "+55", "+246", "+1", "+673", "+359", "+226", "+257", "+238", "+855", "+237", "+1", "+1", "+236", "+235", "+56", "+86", "+852", "+853", "+61", "+61", "+57", "+269", "+242"}, 0, strArr, 27, 27);
        System.arraycopy(new String[]{"+682", "+506", "+385", "+53", "+599", "+357", "+420", "+225", "+850", "+243", "+45", "+253", "+1", "+1", "+593", "+20", "+503", "+240", "+291", "+372", "+268", "+251", "+500", "+298", "+679", "+358", "+33"}, 0, strArr, 54, 27);
        System.arraycopy(new String[]{"+594", "+689", "+262", "+241", "+220", "+995", "+49", "+233", "+350", "+30", "+299", "+1", "+590", "+1", "+502", "+44", "+224", "+245", "+592", "+509", "+672", "+39", "+504", "+36", "+354", "+91", "+62"}, 0, strArr, 81, 27);
        System.arraycopy(new String[]{"+98", "+964", "+353", "+44", "+972", "+39", "+1", "+81", "+44", "+962", "+7", "+254", "+686", "+965", "+996", "+856", "+371", "+961", "+266", "+231", "+218", "+423", "+370", "+352", "+261", "+265", "+60"}, 0, strArr, MinidumpReader.MODULE_FULL_SIZE, 27);
        System.arraycopy(new String[]{"+960", "+223", "+356", "+692", "+596", "+222", "+230", "+262", "+52", "+691", "+377", "+976", "+382", "+1", "+212", "+258", "+95", "+264", "+674", "+977", "+31", "+687", "+64", "+505", "+227", "+234", "+683"}, 0, strArr, 135, 27);
        System.arraycopy(new String[]{"+672", "+1", "+47", "+968", "+92", "+680", "+507", "+675", "+595", "+51", "+63", "+870", "+48", "+351", "+1", "+974", "+82", "+373", "+40", "+7", "+250", "+262", "+590", "+290", "+1", "+1", "+590"}, 0, strArr, 162, 27);
        System.arraycopy(new String[]{"+508", "+1", "+685", "+378", "+239", "+966", "+221", "+381", "+248", "+232", "+65", "+1", "+421", "+386", "+677", "+252", "+27", "+500", "+211", "+34", "+94", "+970", "+249", "+597", "+47", "+46", "+41"}, 0, strArr, 189, 27);
        System.arraycopy(new String[]{"+963", "+992", "+66", "+389", "+670", "+228", "+690", "+676", "+1", "+216", "+90", "+993", "+1", "+688", "+256", "+380", "+971", "+44", "+255", "+1", "+1", "+1", "+598", "+998", "+678", "+58", "+84"}, 0, strArr, 216, 27);
        System.arraycopy(new String[]{"+681", "+212", "+967", "+260", "+263", "+358", "+383", "+247"}, 0, strArr, 243, 8);
        this.A02 = AbstractC16250gj.A1H(strArr);
    }

    public static final Phonenumber$PhoneNumber A00(C81F c81f, String str, String str2) {
        C24750yX.A0G(str, 0);
        A2L a2l = (A2L) C273418w.A0D(c81f.A00);
        if (str2 == null) {
            return a2l.A00(str);
        }
        if (str2.length() == 0) {
            C18960nH.A0E("FbPhoneNumberUtils", "Country code not available");
            return null;
        }
        try {
            return ((PhoneNumberUtil) C273418w.A0D(a2l.A00)).parseAndKeepRawInput(str, str2);
        } catch (NumberParseException unused) {
            return null;
        }
    }

    @NeverInline
    public static final String A01(C81F c81f, String str) {
        String strA0r = AbstractC93744aC.A0r(str);
        Iterator it = c81f.A02.iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (AbstractC18140lj.A0d(strA0r, strA0h, false)) {
                return AbstractC93734aB.A18(strA0h, 1);
            }
        }
        return null;
    }

    public final boolean A02(String str) {
        C09S c09s = new C09S(C09O.A0A(C81G.A00, this.A01.A05(str)));
        while (c09s.hasNext()) {
            String str2 = (String) c09s.next();
            Phonenumber$PhoneNumber phonenumber$PhoneNumberA00 = A00(this, str2, A01(this, new C03L("[\\s\\-\\(\\)]").A01(str2, "")));
            if (phonenumber$PhoneNumberA00 != null && ((A2L) C273418w.A0D(this.A00)).A03(phonenumber$PhoneNumberA00)) {
                return true;
            }
        }
        return false;
    }
}

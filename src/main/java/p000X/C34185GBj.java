package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.GBj */
/* loaded from: classes7.dex */
public final class C34185GBj {
    public final void A00(FbUserSession fbUserSession, Long l, String str, String str2) {
        EnumC56824SXm enumC56824SXm;
        AbstractC93754aD.A1K(fbUserSession, str2);
        if (str.equals("hidden_contacts")) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "msg_setting_privacy_event");
        EnumC56824SXm[] enumC56824SXmArrValues = EnumC56824SXm.values();
        int length = enumC56824SXmArrValues.length;
        int i = 0;
        while (true) {
            if (i < length) {
                enumC56824SXm = enumC56824SXmArrValues[i];
                String str3 = enumC56824SXm.mValue;
                if (str3 != null && str3.equalsIgnoreCase(str)) {
                    break;
                } else {
                    i++;
                }
            } else {
                enumC56824SXm = null;
                break;
            }
        }
        if (!c62112rgA0A.isSampled() || enumC56824SXm == null) {
            return;
        }
        c62112rgA0A.A7f("msg_setting_privacy_session_id", str2);
        AbstractC22352AkD.A1D(c62112rgA0A, "item_click");
        c62112rgA0A.A6X("position", Long.valueOf(AbstractC93754aD.A09(l)));
        c62112rgA0A.A5q(enumC56824SXm, "item");
        c62112rgA0A.Beo();
    }

    public final void A01(FbUserSession fbUserSession, Long l, String str, String str2) {
        EnumC56824SXm enumC56824SXm;
        AbstractC93754aD.A1K(fbUserSession, str2);
        if (str.equals("hidden_contacts")) {
            return;
        }
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "msg_setting_privacy_event");
        EnumC56824SXm[] enumC56824SXmArrValues = EnumC56824SXm.values();
        int length = enumC56824SXmArrValues.length;
        int i = 0;
        while (true) {
            if (i < length) {
                enumC56824SXm = enumC56824SXmArrValues[i];
                String str3 = enumC56824SXm.mValue;
                if (str3 != null && str3.equalsIgnoreCase(str)) {
                    break;
                } else {
                    i++;
                }
            } else {
                enumC56824SXm = null;
                break;
            }
        }
        if (!c62112rgA0A.isSampled() || enumC56824SXm == null) {
            return;
        }
        c62112rgA0A.A7f("msg_setting_privacy_session_id", str2);
        AbstractC22352AkD.A1D(c62112rgA0A, "item_impression");
        c62112rgA0A.A6X("position", Long.valueOf(AbstractC93754aD.A09(l)));
        c62112rgA0A.A5q(enumC56824SXm, "item");
        c62112rgA0A.Beo();
    }
}

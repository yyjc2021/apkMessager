package p000X;

import android.content.Context;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import com.facebook.contacts.model.PhonebookAddress;
import com.facebook.contacts.model.PhonebookContact;
import com.facebook.contacts.model.PhonebookContactField;
import com.facebook.contacts.model.PhonebookContactMetadata;
import com.facebook.contacts.model.PhonebookEmailAddress;
import com.facebook.contacts.model.PhonebookEvent;
import com.facebook.contacts.model.PhonebookInstantMessaging;
import com.facebook.contacts.model.PhonebookNickname;
import com.facebook.contacts.model.PhonebookOrganization;
import com.facebook.contacts.model.PhonebookPhoneNumber;
import com.facebook.contacts.model.PhonebookRelation;
import com.facebook.contacts.model.PhonebookWebsite;
import com.facebook.contacts.model.PhonebookWhatsappProfile;
import com.facebook.contacts.server.UploadBulkContactChange;
import com.facebook.contacts.server.UploadFriendFinderContactsParams;
import com.facebook.contacts.server.UploadFriendFinderContactsResult;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.io.StringWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import org.apache.http.message.BasicNameValuePair;
import redex.C$StoreFenceHelper;

/* renamed from: X.Npp */
/* loaded from: classes9.dex */
public final class C49516Npp implements InterfaceC93664a3 {
    public static final SimpleDateFormat A05;
    public static final SimpleDateFormat A06;
    public static final Calendar A07;
    public static final String __redex_internal_original_name = "UploadFriendFinderContactsMethod";
    public Context A00;
    public TelephonyManager A01;
    public C47709Mmt A02;
    public InterfaceC76673fl A03;
    public C38441lR A04;

    static {
        Locale locale = Locale.US;
        A05 = new SimpleDateFormat("yyyy-MM-dd", locale);
        A06 = new SimpleDateFormat("--MM-dd", locale);
        A07 = Calendar.getInstance();
    }

    public static void A00(C4MK c4mk, String str, String str2) {
        if (AbstractC29281Ij.A0A(str2)) {
            return;
        }
        try {
            c4mk.A16(str);
            c4mk.A1A(str2);
        } catch (IOException e) {
            C18960nH.A09(C49516Npp.class, "Got IOException when adding contact field key %s value %s", e, str, str2);
        }
    }

    public static void A01(C2L6 c2l6, String str, String str2) {
        if (AbstractC29281Ij.A0A(str2)) {
            return;
        }
        c2l6.A0r(str, str2);
    }

    public static void A02(Throwable th, Object... objArr) {
        C18960nH.A09(C49516Npp.class, "Got Exception when %s for contact %s", th, objArr);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        PhonebookContact phonebookContact;
        Calendar calendar;
        String str;
        UploadFriendFinderContactsParams uploadFriendFinderContactsParams = (UploadFriendFinderContactsParams) obj;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new BasicNameValuePair("format", "json"));
        String str2 = uploadFriendFinderContactsParams.A03;
        if (str2 != null) {
            arrayListA0t.add(new BasicNameValuePair("import_id", str2));
        }
        TelephonyManager telephonyManager = this.A01;
        String simCountryIso = telephonyManager.getSimCountryIso();
        String networkCountryIso = telephonyManager.getNetworkCountryIso();
        if (!AbstractC29281Ij.A0A(simCountryIso)) {
            arrayListA0t.add(new BasicNameValuePair("sim_country", simCountryIso));
        }
        if (!AbstractC29281Ij.A0A(networkCountryIso)) {
            arrayListA0t.add(new BasicNameValuePair("network_country", networkCountryIso));
        }
        Integer num = uploadFriendFinderContactsParams.A01;
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "CONTINUOUS_SYNC";
                    break;
                case 2:
                    str = "QUICK_PROMOTION";
                    break;
                default:
                    str = "CONTACT_IMPORTER";
                    break;
            }
            arrayListA0t.add(new BasicNameValuePair("flow", str));
        }
        arrayListA0t.add(new BasicNameValuePair("is_full_upload", String.valueOf(uploadFriendFinderContactsParams.A04)));
        AbstractC36437HSs.A1Q(this.A03);
        ImmutableList immutableList = uploadFriendFinderContactsParams.A00;
        StringWriter stringWriter = new StringWriter();
        C4MK c4mkA04 = this.A04.A04(stringWriter);
        c4mkA04.A0l();
        C4GG it = immutableList.iterator();
        while (it.hasNext()) {
            UploadBulkContactChange uploadBulkContactChange = (UploadBulkContactChange) it.next();
            try {
                c4mkA04.A0m();
                String str3 = uploadBulkContactChange.A02;
                c4mkA04.A16("record_id");
                c4mkA04.A1A(str3);
                int iOrdinal = uploadBulkContactChange.A01.ordinal();
                String str4 = iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? null : "2" : ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT;
                c4mkA04.A16("modifier");
                c4mkA04.A1A(str4);
                String str5 = uploadBulkContactChange.A03;
                c4mkA04.A16("signature");
                c4mkA04.A1A(str5);
                if (uploadBulkContactChange.A01 != EnumC46551MFb.DELETE) {
                    phonebookContact = uploadBulkContactChange.A00;
                } else {
                    C48211Mw0 c48211Mw0 = new C48211Mw0(str3);
                    c48211Mw0.A00 = "None";
                    phonebookContact = new PhonebookContact(c48211Mw0);
                }
                String str6 = phonebookContact.A0C;
                if (str6 != null) {
                    A00(c4mkA04, "name", str6);
                }
                ImmutableList immutableList2 = phonebookContact.A07;
                if (!immutableList2.isEmpty()) {
                    C38941mF c38941mF = C38941mF.A00;
                    C77173i9 c77173i9A0W = AbstractC44810L6p.A0W(c38941mF);
                    C4GG it2 = immutableList2.iterator();
                    while (it2.hasNext()) {
                        PhonebookPhoneNumber phonebookPhoneNumber = (PhonebookPhoneNumber) it2.next();
                        C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                        int i = ((PhonebookContactField) phonebookPhoneNumber).A00;
                        c2l6A0w.A0r("label", i == 1 ? "home" : i == 3 ? "work" : i == 2 ? "mobile" : i == 5 ? "fax_home" : i == 4 ? "fax_work" : i == 13 ? "fax_other" : i == 6 ? "pager" : "other");
                        c2l6A0w.A0r("raw", phonebookPhoneNumber.A00);
                        c77173i9A0W.A0h(c2l6A0w);
                    }
                    try {
                        c4mkA04.A16("phones");
                        c4mkA04.A0X(c77173i9A0W);
                    } catch (IOException e) {
                        A02(e, "appendPhonebookPhoneNumber", phonebookContact.A0B);
                    }
                }
                ImmutableList immutableList3 = phonebookContact.A02;
                if (!immutableList3.isEmpty()) {
                    C38941mF c38941mF2 = C38941mF.A00;
                    C77173i9 c77173i9A0W2 = AbstractC44810L6p.A0W(c38941mF2);
                    C4GG it3 = immutableList3.iterator();
                    while (it3.hasNext()) {
                        PhonebookEmailAddress phonebookEmailAddress = (PhonebookEmailAddress) it3.next();
                        C2L6 c2l6A0w2 = AbstractC93734aB.A0w(c38941mF2);
                        int i2 = ((PhonebookContactField) phonebookEmailAddress).A00;
                        c2l6A0w2.A0r("label", i2 == 1 ? "home" : i2 == 2 ? "work" : "other");
                        c2l6A0w2.A0r("raw", phonebookEmailAddress.A00);
                        c77173i9A0W2.A0h(c2l6A0w2);
                    }
                    try {
                        c4mkA04.A16("emails");
                        c4mkA04.A0X(c77173i9A0W2);
                    } catch (IOException e2) {
                        A02(e2, "appendPhonebookEmailAddress", phonebookContact.A0B);
                    }
                }
                A00(c4mkA04, "photo", phonebookContact.A0M ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
                A00(c4mkA04, "note", phonebookContact.A0L ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
                A00(c4mkA04, "first_name", phonebookContact.A0E);
                A00(c4mkA04, "last_name", phonebookContact.A0D);
                A00(c4mkA04, "prefix", phonebookContact.A0J);
                A00(c4mkA04, ECE.A00(32), phonebookContact.A0F);
                A00(c4mkA04, "suffix", phonebookContact.A0K);
                A00(c4mkA04, "phonetic_first_name", phonebookContact.A0H);
                A00(c4mkA04, "phonetic_last_name", phonebookContact.A0G);
                A00(c4mkA04, "phonetic_middle_name", phonebookContact.A0I);
                ImmutableList immutableList4 = phonebookContact.A04;
                if (!immutableList4.isEmpty()) {
                    C38941mF c38941mF3 = C38941mF.A00;
                    C77173i9 c77173i9A0W3 = AbstractC44810L6p.A0W(c38941mF3);
                    C4GG it4 = immutableList4.iterator();
                    while (it4.hasNext()) {
                        PhonebookInstantMessaging phonebookInstantMessaging = (PhonebookInstantMessaging) it4.next();
                        C2L6 c2l6A0w3 = AbstractC93734aB.A0w(c38941mF3);
                        int i3 = ((PhonebookContactField) phonebookInstantMessaging).A00;
                        c2l6A0w3.A0r("type", i3 == 1 ? "home" : i3 == 2 ? "work" : "other");
                        A01(c2l6A0w3, "data", phonebookInstantMessaging.A01);
                        A01(c2l6A0w3, "label", ((PhonebookContactField) phonebookInstantMessaging).A01);
                        A01(c2l6A0w3, TraceFieldType.Protocol, phonebookInstantMessaging.A02);
                        A01(c2l6A0w3, "custom_protocol", phonebookInstantMessaging.A00);
                        c77173i9A0W3.A0h(c2l6A0w3);
                    }
                    try {
                        c4mkA04.A16("instant_messaging");
                        c4mkA04.A0X(c77173i9A0W3);
                    } catch (IOException e3) {
                        A02(e3, "appendPhonebookInstantMessaging", phonebookContact.A0B);
                    }
                }
                ImmutableList immutableList5 = phonebookContact.A05;
                if (!immutableList5.isEmpty()) {
                    C38941mF c38941mF4 = C38941mF.A00;
                    C77173i9 c77173i9A0W4 = AbstractC44810L6p.A0W(c38941mF4);
                    C4GG it5 = immutableList5.iterator();
                    while (it5.hasNext()) {
                        PhonebookNickname phonebookNickname = (PhonebookNickname) it5.next();
                        C2L6 c2l6A0w4 = AbstractC93734aB.A0w(c38941mF4);
                        int i4 = ((PhonebookContactField) phonebookNickname).A00;
                        c2l6A0w4.A0r("type", i4 == 1 ? "default" : i4 == 3 ? "maiden" : i4 == 5 ? "initials" : i4 == 4 ? "short" : "other");
                        A01(c2l6A0w4, "name", phonebookNickname.A00);
                        A01(c2l6A0w4, "label", phonebookNickname.A01);
                        c77173i9A0W4.A0h(c2l6A0w4);
                    }
                    try {
                        c4mkA04.A16("nick_names");
                        c4mkA04.A0X(c77173i9A0W4);
                    } catch (IOException e4) {
                        A02(e4, "appendPhonebookNickname", phonebookContact.A0B);
                    }
                }
                ImmutableList immutableList6 = phonebookContact.A00;
                if (!immutableList6.isEmpty()) {
                    C38941mF c38941mF5 = C38941mF.A00;
                    C77173i9 c77173i9A0W5 = AbstractC44810L6p.A0W(c38941mF5);
                    C4GG it6 = immutableList6.iterator();
                    while (it6.hasNext()) {
                        PhonebookAddress phonebookAddress = (PhonebookAddress) it6.next();
                        C2L6 c2l6A0w5 = AbstractC93734aB.A0w(c38941mF5);
                        int i5 = ((PhonebookContactField) phonebookAddress).A00;
                        c2l6A0w5.A0r("type", i5 == 1 ? "home" : i5 == 2 ? "work" : "other");
                        A01(c2l6A0w5, "label", ((PhonebookContactField) phonebookAddress).A01);
                        A01(c2l6A0w5, "formatted_address", phonebookAddress.A02);
                        A01(c2l6A0w5, "street", phonebookAddress.A07);
                        A01(c2l6A0w5, "po_box", phonebookAddress.A04);
                        A01(c2l6A0w5, "neighborhood", phonebookAddress.A03);
                        A01(c2l6A0w5, ServerW3CShippingAddressConstants.CITY, phonebookAddress.A00);
                        A01(c2l6A0w5, ServerW3CShippingAddressConstants.REGION, phonebookAddress.A06);
                        A01(c2l6A0w5, "post_code", phonebookAddress.A05);
                        A01(c2l6A0w5, "country", phonebookAddress.A01);
                        c77173i9A0W5.A0h(c2l6A0w5);
                    }
                    try {
                        c4mkA04.A16("address");
                        c4mkA04.A0X(c77173i9A0W5);
                    } catch (IOException e5) {
                        A02(e5, "appendPhonebookAddress", phonebookContact.A0B);
                    }
                }
                ImmutableList immutableList7 = phonebookContact.A09;
                if (!immutableList7.isEmpty()) {
                    C38941mF c38941mF6 = C38941mF.A00;
                    C77173i9 c77173i9A0W6 = AbstractC44810L6p.A0W(c38941mF6);
                    C4GG it7 = immutableList7.iterator();
                    while (it7.hasNext()) {
                        PhonebookWebsite phonebookWebsite = (PhonebookWebsite) it7.next();
                        C2L6 c2l6A0w6 = AbstractC93734aB.A0w(c38941mF6);
                        int i6 = ((PhonebookContactField) phonebookWebsite).A00;
                        c2l6A0w6.A0r("type", i6 == 1 ? "homepage" : i6 == 2 ? "blog" : i6 == 3 ? "profile" : i6 == 4 ? "home" : i6 == 5 ? "work" : i6 == 6 ? "ftp" : "other");
                        A01(c2l6A0w6, "URL", phonebookWebsite.A00);
                        A01(c2l6A0w6, "label", phonebookWebsite.A01);
                        c77173i9A0W6.A0h(c2l6A0w6);
                    }
                    try {
                        c4mkA04.A16("website");
                        c4mkA04.A0X(c77173i9A0W6);
                    } catch (IOException e6) {
                        A02(e6, "appendPhonebookWebsite", phonebookContact.A0B);
                    }
                }
                ImmutableList immutableList8 = phonebookContact.A08;
                if (!immutableList8.isEmpty()) {
                    C38941mF c38941mF7 = C38941mF.A00;
                    C77173i9 c77173i9A0W7 = AbstractC44810L6p.A0W(c38941mF7);
                    C4GG it8 = immutableList8.iterator();
                    while (it8.hasNext()) {
                        PhonebookRelation phonebookRelation = (PhonebookRelation) it8.next();
                        C2L6 c2l6A0w7 = AbstractC93734aB.A0w(c38941mF7);
                        int i7 = ((PhonebookContactField) phonebookRelation).A00;
                        c2l6A0w7.A0r("type", i7 == 1 ? "assistant" : i7 == 2 ? "brother" : i7 == 3 ? "child" : i7 == 4 ? "domestic_partner" : i7 == 5 ? "father" : i7 == 6 ? "friend" : i7 == 7 ? "manager" : i7 == 8 ? "mother" : i7 == 9 ? "parent" : i7 == 10 ? "partner" : i7 == 11 ? "referred_by" : i7 == 12 ? "relative" : i7 == 13 ? "sister" : i7 == 14 ? "spouse" : "other");
                        A01(c2l6A0w7, "name", phonebookRelation.A00);
                        A01(c2l6A0w7, "label", phonebookRelation.A01);
                        c77173i9A0W7.A0h(c2l6A0w7);
                    }
                    try {
                        c4mkA04.A16("relation");
                        c4mkA04.A0X(c77173i9A0W7);
                    } catch (IOException e7) {
                        A02(e7, "appendPhonebookRelation", phonebookContact.A0B);
                    }
                }
                ImmutableList immutableList9 = phonebookContact.A06;
                if (!immutableList9.isEmpty()) {
                    C38941mF c38941mF8 = C38941mF.A00;
                    C77173i9 c77173i9A0W8 = AbstractC44810L6p.A0W(c38941mF8);
                    C4GG it9 = immutableList9.iterator();
                    while (it9.hasNext()) {
                        PhonebookOrganization phonebookOrganization = (PhonebookOrganization) it9.next();
                        C2L6 c2l6A0w8 = AbstractC93734aB.A0w(c38941mF8);
                        c2l6A0w8.A0r("type", ((PhonebookContactField) phonebookOrganization).A00 == 1 ? "work" : "other");
                        A01(c2l6A0w8, "label", ((PhonebookContactField) phonebookOrganization).A01);
                        A01(c2l6A0w8, "company", phonebookOrganization.A00);
                        A01(c2l6A0w8, "department", phonebookOrganization.A01);
                        A01(c2l6A0w8, "job_title", phonebookOrganization.A06);
                        A01(c2l6A0w8, "job_description", phonebookOrganization.A02);
                        A01(c2l6A0w8, "symbol", phonebookOrganization.A05);
                        A01(c2l6A0w8, "phonetic_name", phonebookOrganization.A04);
                        A01(c2l6A0w8, "office_location", phonebookOrganization.A03);
                        c77173i9A0W8.A0h(c2l6A0w8);
                    }
                    try {
                        c4mkA04.A16("organization");
                        c4mkA04.A0X(c77173i9A0W8);
                    } catch (IOException e8) {
                        A02(e8, "appendPhonebookOrganization", phonebookContact.A0B);
                    }
                }
                ImmutableList immutableList10 = phonebookContact.A01;
                if (!immutableList10.isEmpty()) {
                    C38941mF c38941mF9 = C38941mF.A00;
                    C77173i9 c77173i9A0W9 = AbstractC44810L6p.A0W(c38941mF9);
                    C4GG it10 = immutableList10.iterator();
                    while (it10.hasNext()) {
                        PhonebookContactMetadata phonebookContactMetadata = (PhonebookContactMetadata) it10.next();
                        C2L6 c2l6A0w9 = AbstractC93734aB.A0w(c38941mF9);
                        c2l6A0w9.A0r("number_times_contacted", String.valueOf(phonebookContactMetadata.A00));
                        c2l6A0w9.A0r("starred", phonebookContactMetadata.A08 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
                        c2l6A0w9.A0r("last_time_contacted", String.valueOf(phonebookContactMetadata.A01));
                        c2l6A0w9.A0r("custom_ringtone", phonebookContactMetadata.A04 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
                        c2l6A0w9.A0r("in_visible_group", phonebookContactMetadata.A05 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
                        c2l6A0w9.A0r("send_to_voicemail", phonebookContactMetadata.A07 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
                        c2l6A0w9.A0r("is_user_profile", phonebookContactMetadata.A06 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
                        A01(c2l6A0w9, "contact_id", phonebookContactMetadata.A02);
                        A01(c2l6A0w9, "account_type", phonebookContactMetadata.A03);
                        c77173i9A0W9.A0h(c2l6A0w9);
                    }
                    try {
                        c4mkA04.A16("meta_data");
                        c4mkA04.A0X(c77173i9A0W9);
                    } catch (IOException e9) {
                        A02(e9, "appendPhonebookContactMetadata", phonebookContact.A0B);
                    }
                }
                ImmutableList immutableList11 = phonebookContact.A03;
                if (!immutableList11.isEmpty()) {
                    C38941mF c38941mF10 = C38941mF.A00;
                    C77173i9 c77173i9A0W10 = AbstractC44810L6p.A0W(c38941mF10);
                    C4GG it11 = immutableList11.iterator();
                    while (it11.hasNext()) {
                        PhonebookEvent phonebookEvent = (PhonebookEvent) it11.next();
                        C2L6 c2l6A0w10 = AbstractC93734aB.A0w(c38941mF10);
                        int i8 = ((PhonebookContactField) phonebookEvent).A00;
                        c2l6A0w10.A0r("type", i8 == 1 ? "anniversary" : i8 == 3 ? "birthday" : "other");
                        A01(c2l6A0w10, "label", phonebookEvent.A01);
                        try {
                            String str7 = phonebookEvent.A00;
                            AnonymousClass066.A00(str7);
                            if (str7.length() == 7) {
                                calendar = A07;
                                calendar.setTimeInMillis(A06.parse(str7).getTime());
                            } else {
                                calendar = A07;
                                calendar.setTimeInMillis(A05.parse(str7).getTime());
                                PhonebookContactMetadata phonebookContactMetadata2 = (PhonebookContactMetadata) AbstractC53412Zr.A09(phonebookContact.A01, null);
                                if (phonebookContactMetadata2 == null || !phonebookContactMetadata2.A06) {
                                    c2l6A0w10.A0r("date", String.valueOf(AbstractC93734aB.A07(calendar.getTimeInMillis())));
                                    c2l6A0w10.A0r("year", String.valueOf(calendar.get(1)));
                                }
                            }
                            c2l6A0w10.A0r("month", String.valueOf(calendar.get(2) + 1));
                            c2l6A0w10.A0r("day", String.valueOf(calendar.get(5)));
                        } catch (ParseException e10) {
                            A02(e10, "appendPhonebookEvent", phonebookContact.A0B);
                        }
                        c77173i9A0W10.A0h(c2l6A0w10);
                    }
                    try {
                        c4mkA04.A16("event");
                        c4mkA04.A0X(c77173i9A0W10);
                    } catch (IOException e11) {
                        A02(e11, "appendPhonebookEvent", phonebookContact.A0B);
                    }
                }
                ImmutableList immutableList12 = phonebookContact.A0A;
                if (!immutableList12.isEmpty()) {
                    C38941mF c38941mF11 = C38941mF.A00;
                    C77173i9 c77173i9A0W11 = AbstractC44810L6p.A0W(c38941mF11);
                    C4GG it12 = immutableList12.iterator();
                    while (it12.hasNext()) {
                        PhonebookWhatsappProfile phonebookWhatsappProfile = (PhonebookWhatsappProfile) it12.next();
                        C2L6 c2l6A0w11 = AbstractC93734aB.A0w(c38941mF11);
                        c2l6A0w11.A0r("username", phonebookWhatsappProfile.A01);
                        c2l6A0w11.A0r("phone_number", phonebookWhatsappProfile.A00);
                        c77173i9A0W11.A0h(c2l6A0w11);
                    }
                    try {
                        c4mkA04.A16("whatsapp_profile");
                        c4mkA04.A0X(c77173i9A0W11);
                    } catch (IOException e12) {
                        A02(e12, "appendPhonebookWhatsappProfile", phonebookContact.A0B);
                    }
                }
                c4mkA04.A0j();
            } catch (IOException e13) {
                A02(e13, "appendContactChange", uploadBulkContactChange.A02);
            }
        }
        c4mkA04.A0i();
        c4mkA04.flush();
        arrayListA0t.add(new BasicNameValuePair("contacts", stringWriter.toString()));
        arrayListA0t.add(new BasicNameValuePair("android_id", Settings.Secure.getString(this.A00.getContentResolver(), "android_id")));
        arrayListA0t.add(new BasicNameValuePair("phone_id", this.A02.A00.A04(C1QL.A0c)));
        String str8 = uploadFriendFinderContactsParams.A02;
        if (!AbstractC29281Ij.A0A(str8)) {
            arrayListA0t.add(new BasicNameValuePair("contacts_upload_protocol_source", str8));
        }
        return new C864740u(C0RG.A01, "FriendFinderMobileContinuousSync", "POST", "method/friendFinder.mobilecontinuoussync", arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        AbstractC38141kx abstractC38141kxA01 = c867842a.A01();
        String strA0r = AbstractC93754aD.A0r(abstractC38141kxA01, "import_id");
        int iA02 = C0FA.A02(abstractC38141kxA01.A0G("server_status"), 0);
        MHP mhp = MHP.UNKNOWN;
        if (iA02 < MHP.values().length) {
            mhp = MHP.values()[iA02];
        }
        UploadFriendFinderContactsResult uploadFriendFinderContactsResult = new UploadFriendFinderContactsResult();
        uploadFriendFinderContactsResult.A01 = strA0r;
        uploadFriendFinderContactsResult.A00 = mhp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return uploadFriendFinderContactsResult;
    }
}

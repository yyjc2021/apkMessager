package p000X;

import android.database.Cursor;
import com.facebook.contacts.model.PhonebookAddress;
import com.facebook.contacts.model.PhonebookContact;
import com.facebook.contacts.model.PhonebookEmailAddress;
import com.facebook.contacts.model.PhonebookEvent;
import com.facebook.contacts.model.PhonebookInstantMessaging;
import com.facebook.contacts.model.PhonebookNickname;
import com.facebook.contacts.model.PhonebookOrganization;
import com.facebook.contacts.model.PhonebookPhoneNumber;
import com.facebook.contacts.model.PhonebookRelation;
import com.facebook.contacts.model.PhonebookWebsite;
import com.facebook.contacts.model.PhonebookWhatsappProfile;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class ME1 extends C47C {
    public static final String[] A01 = {"_id", "contact_id", "deleted", "mimetype", "is_primary", "is_super_primary", "data1", "data2", "data3", "data4", "data5", "data6", "data7", "data8", "data9", "data10", "data11", "data12", "data13", "data14", "data15"};
    public Cursor A00;

    public static int A00(Cursor cursor) {
        return cursor.getInt(cursor.getColumnIndexOrThrow("data2"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0130  */
    @Override // p000X.C47C
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object A01() {
        Set set;
        C47708Mms c47708Mms;
        String str;
        String str2;
        PhonebookWhatsappProfile phonebookWhatsappProfile;
        Cursor cursor = this.A00;
        if (cursor.isBeforeFirst()) {
            cursor.moveToNext();
        }
        while (true) {
            Cursor cursor2 = this.A00;
            if (cursor2.isAfterLast() || cursor2.getInt(cursor2.getColumnIndexOrThrow("deleted")) == 0) {
                break;
            }
            cursor2.moveToNext();
        }
        if (cursor.isAfterLast()) {
            super.A00 = C0RG.A0C;
            return null;
        }
        Cursor cursor3 = this.A00;
        String strValueOf = String.valueOf(cursor3.getLong(cursor3.getColumnIndexOrThrow("contact_id")));
        C48211Mw0 c48211Mw0 = new C48211Mw0(strValueOf);
        while (true) {
            Cursor cursor4 = this.A00;
            if (!cursor4.isAfterLast() && cursor4.getInt(cursor4.getColumnIndexOrThrow("deleted")) != 0) {
                cursor4.moveToNext();
            } else {
                if (cursor3.isAfterLast() || !String.valueOf(cursor3.getLong(cursor3.getColumnIndexOrThrow("contact_id"))).equals(strValueOf)) {
                    break;
                }
                String strA0m = AbstractC93744aC.A0m(this.A00, "mimetype");
                if ("vnd.android.cursor.item/phone_v2".equals(strA0m)) {
                    LZ6 lz6 = (LZ6) this;
                    Cursor cursor5 = ((ME1) lz6).A00;
                    String strA0m2 = AbstractC93744aC.A0m(cursor5, "data1");
                    if (AbstractC29281Ij.A0A(strA0m2)) {
                        c47708Mms = (C47708Mms) C28231Dh.A01(lz6.A00, 131742);
                        str = c48211Mw0.A0B;
                        str2 = "phone";
                        C2R7 c2r7A0H = ECF.A0H("invalid_contact_field");
                        c2r7A0H.A0E("contact_id", str);
                        c2r7A0H.A0E("contact_field", str2);
                        c2r7A0H.A0E("pigeon_reserved_keyword_module", "contacts_iterator");
                        C35291fi c35291fiA09 = AbstractC44810L6p.A09(c47708Mms.A00);
                        if (LNI.A00 == null) {
                            synchronized (LNI.class) {
                                if (LNI.A00 == null) {
                                    LNI.A00 = new LNI(c35291fiA09);
                                }
                            }
                        }
                        LNI.A00.A03(c2r7A0H);
                    } else {
                        PhonebookPhoneNumber phonebookPhoneNumber = new PhonebookPhoneNumber(A00(cursor5), AbstractC93744aC.A0m(cursor5, "data3"));
                        phonebookPhoneNumber.A00 = strA0m2;
                        phonebookPhoneNumber.A01 = null;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        set = c48211Mw0.A0J;
                        phonebookWhatsappProfile = phonebookPhoneNumber;
                        set.add(phonebookWhatsappProfile);
                    }
                } else {
                    if ("vnd.android.cursor.item/email_v2".equals(strA0m)) {
                        LZ6 lz62 = (LZ6) this;
                        Cursor cursor6 = ((ME1) lz62).A00;
                        String strA0m3 = AbstractC93744aC.A0m(cursor6, "data1");
                        if (AbstractC29281Ij.A0A(strA0m3)) {
                            c47708Mms = (C47708Mms) C28231Dh.A01(lz62.A00, 131742);
                            str = c48211Mw0.A0B;
                            str2 = "email";
                            C2R7 c2r7A0H2 = ECF.A0H("invalid_contact_field");
                            c2r7A0H2.A0E("contact_id", str);
                            c2r7A0H2.A0E("contact_field", str2);
                            c2r7A0H2.A0E("pigeon_reserved_keyword_module", "contacts_iterator");
                            C35291fi c35291fiA092 = AbstractC44810L6p.A09(c47708Mms.A00);
                            if (LNI.A00 == null) {
                            }
                            LNI.A00.A03(c2r7A0H2);
                        } else {
                            PhonebookEmailAddress phonebookEmailAddress = new PhonebookEmailAddress(A00(cursor6), AbstractC93744aC.A0m(cursor6, "data3"));
                            phonebookEmailAddress.A00 = strA0m3;
                            phonebookEmailAddress.A01 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            set = c48211Mw0.A0E;
                            phonebookWhatsappProfile = phonebookEmailAddress;
                        }
                    } else if ("vnd.android.cursor.item/name".equals(strA0m)) {
                        Cursor cursor7 = this.A00;
                        String strA0m4 = AbstractC93744aC.A0m(cursor7, "data1");
                        String strA0m5 = AbstractC93744aC.A0m(cursor7, "data2");
                        String strA0m6 = AbstractC93744aC.A0m(cursor7, "data3");
                        String strA0m7 = AbstractC93744aC.A0m(cursor7, "data4");
                        String strA0m8 = AbstractC93744aC.A0m(cursor7, "data5");
                        String strA0m9 = AbstractC93744aC.A0m(cursor7, "data6");
                        String strA0m10 = AbstractC93744aC.A0m(cursor7, "data7");
                        String strA0m11 = AbstractC93744aC.A0m(cursor7, "data8");
                        String strA0m12 = AbstractC93744aC.A0m(cursor7, "data9");
                        c48211Mw0.A00 = strA0m4;
                        c48211Mw0.A02 = strA0m5;
                        c48211Mw0.A01 = strA0m6;
                        c48211Mw0.A07 = strA0m7;
                        c48211Mw0.A03 = strA0m8;
                        c48211Mw0.A08 = strA0m9;
                        c48211Mw0.A05 = strA0m10;
                        c48211Mw0.A06 = strA0m11;
                        c48211Mw0.A04 = strA0m12;
                    } else if ("vnd.android.cursor.item/photo".equals(strA0m)) {
                        c48211Mw0.A0A = AbstractC44810L6p.A1U(AbstractC93744aC.A0m(this.A00, "data14"));
                    } else if ("vnd.android.cursor.item/note".equals(strA0m)) {
                        c48211Mw0.A09 = AbstractC44810L6p.A1U(AbstractC93744aC.A0m(this.A00, "data1"));
                    } else if ("vnd.android.cursor.item/im".equals(strA0m)) {
                        Cursor cursor8 = this.A00;
                        String strA0m13 = AbstractC93744aC.A0m(cursor8, "data1");
                        if (!AbstractC29281Ij.A0A(strA0m13)) {
                            int iA00 = A00(cursor8);
                            String strA0m14 = AbstractC93744aC.A0m(cursor8, "data3");
                            String strA0m15 = AbstractC93744aC.A0m(cursor8, "data5");
                            String strA0m16 = AbstractC93744aC.A0m(cursor8, "data6");
                            PhonebookInstantMessaging phonebookInstantMessaging = new PhonebookInstantMessaging(iA00, strA0m14);
                            phonebookInstantMessaging.A01 = strA0m13;
                            phonebookInstantMessaging.A02 = strA0m15;
                            phonebookInstantMessaging.A00 = strA0m16;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            set = c48211Mw0.A0G;
                            phonebookWhatsappProfile = phonebookInstantMessaging;
                        }
                    } else if ("vnd.android.cursor.item/nickname".equals(strA0m)) {
                        Cursor cursor9 = this.A00;
                        String strA0m17 = AbstractC93744aC.A0m(cursor9, "data1");
                        if (!AbstractC29281Ij.A0A(strA0m17)) {
                            PhonebookNickname phonebookNickname = new PhonebookNickname(A00(cursor9), AbstractC93744aC.A0m(cursor9, "data3"));
                            phonebookNickname.A00 = strA0m17;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            set = c48211Mw0.A0H;
                            phonebookWhatsappProfile = phonebookNickname;
                        }
                    } else if ("vnd.android.cursor.item/postal-address_v2".equals(strA0m)) {
                        Cursor cursor10 = this.A00;
                        String strA0m18 = AbstractC93744aC.A0m(cursor10, "data1");
                        if (!AbstractC29281Ij.A0A(strA0m18)) {
                            int iA002 = A00(cursor10);
                            String strA0m19 = AbstractC93744aC.A0m(cursor10, "data3");
                            String strA0m20 = AbstractC93744aC.A0m(cursor10, "data4");
                            String strA0m21 = AbstractC93744aC.A0m(cursor10, "data5");
                            String strA0m22 = AbstractC93744aC.A0m(cursor10, "data6");
                            String strA0m23 = AbstractC93744aC.A0m(cursor10, "data7");
                            String strA0m24 = AbstractC93744aC.A0m(cursor10, "data8");
                            String strA0m25 = AbstractC93744aC.A0m(cursor10, "data9");
                            String strA0m26 = AbstractC93744aC.A0m(cursor10, "data10");
                            PhonebookAddress phonebookAddress = new PhonebookAddress(iA002, strA0m19);
                            phonebookAddress.A02 = strA0m18;
                            phonebookAddress.A07 = strA0m20;
                            phonebookAddress.A04 = strA0m21;
                            phonebookAddress.A03 = strA0m22;
                            phonebookAddress.A00 = strA0m23;
                            phonebookAddress.A06 = strA0m24;
                            phonebookAddress.A05 = strA0m25;
                            phonebookAddress.A01 = strA0m26;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            set = c48211Mw0.A0C;
                            phonebookWhatsappProfile = phonebookAddress;
                        }
                    } else if ("vnd.android.cursor.item/website".equals(strA0m)) {
                        Cursor cursor11 = this.A00;
                        String strA0m27 = AbstractC93744aC.A0m(cursor11, "data1");
                        if (!AbstractC29281Ij.A0A(strA0m27)) {
                            PhonebookWebsite phonebookWebsite = new PhonebookWebsite(A00(cursor11), AbstractC93744aC.A0m(cursor11, "data3"));
                            phonebookWebsite.A00 = strA0m27;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            set = c48211Mw0.A0L;
                            phonebookWhatsappProfile = phonebookWebsite;
                        }
                    } else if ("vnd.android.cursor.item/relation".equals(strA0m)) {
                        Cursor cursor12 = this.A00;
                        String strA0m28 = AbstractC93744aC.A0m(cursor12, "data1");
                        if (!AbstractC29281Ij.A0A(strA0m28)) {
                            PhonebookRelation phonebookRelation = new PhonebookRelation(A00(cursor12), AbstractC93744aC.A0m(cursor12, "data3"));
                            phonebookRelation.A00 = strA0m28;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            set = c48211Mw0.A0K;
                            phonebookWhatsappProfile = phonebookRelation;
                        }
                    } else if ("vnd.android.cursor.item/organization".equals(strA0m)) {
                        Cursor cursor13 = this.A00;
                        String strA0m29 = AbstractC93744aC.A0m(cursor13, "data1");
                        String strA0m30 = AbstractC93744aC.A0m(cursor13, "data4");
                        if (!AbstractC29281Ij.A0A(strA0m29) || !AbstractC29281Ij.A0A(strA0m30)) {
                            int iA003 = A00(cursor13);
                            String strA0m31 = AbstractC93744aC.A0m(cursor13, "data3");
                            String strA0m32 = AbstractC93744aC.A0m(cursor13, "data5");
                            String strA0m33 = AbstractC93744aC.A0m(cursor13, "data6");
                            String strA0m34 = AbstractC93744aC.A0m(cursor13, "data7");
                            String strA0m35 = AbstractC93744aC.A0m(cursor13, "data8");
                            String strA0m36 = AbstractC93744aC.A0m(cursor13, "data9");
                            PhonebookOrganization phonebookOrganization = new PhonebookOrganization(iA003, strA0m31);
                            phonebookOrganization.A00 = strA0m29;
                            phonebookOrganization.A06 = strA0m30;
                            phonebookOrganization.A01 = strA0m32;
                            phonebookOrganization.A02 = strA0m33;
                            phonebookOrganization.A05 = strA0m34;
                            phonebookOrganization.A04 = strA0m35;
                            phonebookOrganization.A03 = strA0m36;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            set = c48211Mw0.A0I;
                            phonebookWhatsappProfile = phonebookOrganization;
                        }
                    } else if ("vnd.android.cursor.item/contact_event".equals(strA0m)) {
                        Cursor cursor14 = this.A00;
                        String strA0m37 = AbstractC93744aC.A0m(cursor14, "data1");
                        if (!AbstractC29281Ij.A0A(strA0m37)) {
                            PhonebookEvent phonebookEvent = new PhonebookEvent(A00(cursor14), AbstractC93744aC.A0m(cursor14, "data3"));
                            phonebookEvent.A00 = strA0m37;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            set = c48211Mw0.A0F;
                            phonebookWhatsappProfile = phonebookEvent;
                        }
                    } else if ("vnd.android.cursor.item/vnd.com.whatsapp.profile".equals(strA0m)) {
                        Cursor cursor15 = this.A00;
                        String strA0m38 = AbstractC93744aC.A0m(cursor15, "data1");
                        String strA0m39 = AbstractC93744aC.A0m(cursor15, "data3");
                        if (!AbstractC29281Ij.A0A(strA0m38) && !AbstractC29281Ij.A0A(strA0m39)) {
                            String strTrim = strA0m39.replace("Message", "").trim();
                            PhonebookWhatsappProfile phonebookWhatsappProfile2 = new PhonebookWhatsappProfile();
                            phonebookWhatsappProfile2.A01 = strA0m38;
                            phonebookWhatsappProfile2.A00 = strTrim;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            set = c48211Mw0.A0M;
                            phonebookWhatsappProfile = phonebookWhatsappProfile2;
                        }
                    }
                    set.add(phonebookWhatsappProfile);
                }
                if (!cursor3.moveToNext()) {
                    break;
                }
            }
        }
        return new PhonebookContact(c48211Mw0);
    }
}

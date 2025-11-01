package p000X;

import com.facebook.contacts.graphql.Contact;
import com.facebook.contacts.graphql.ContactPhone;
import com.facebook.phonenumbers.NumberParseException;
import com.facebook.phonenumbers.PhoneNumberUtil;
import com.facebook.phonenumbers.Phonenumber$PhoneNumber;
import com.facebook.user.model.Name;
import java.util.Iterator;

/* renamed from: X.8Mi */
/* loaded from: classes5.dex */
public final class C176568Mi {
    public final C2NL A02 = (C2NL) C272118f.A01(16776);
    public final C176578Mj A01 = (C176578Mj) AbstractC272018e.A05(66401);
    public final PhoneNumberUtil A00 = (PhoneNumberUtil) C272118f.A01(131168);

    public static void A00(Contact contact, InterfaceC22163Agr interfaceC22163Agr) {
        C02M.A05("ContactIndexer#writeNameSearchTokens", -643279713);
        try {
            C02M.A05("ContactIndexer#writeNameSearchTokens:getNameLookupBuilder", -1766931382);
            try {
                C3Mk c3Mk = (C3Mk) AbstractC272018e.A05(66720);
                C02M.A00(-360987033);
                c3Mk.A04(contact.mName);
                c3Mk.A04(contact.mPhoneticName);
                C4GG it = contact.mNameSearchTokens.iterator();
                while (it.hasNext()) {
                    c3Mk.A05.add(c3Mk.A03.A00(AnonymousClass001.A0h(it)));
                }
                Iterator it2 = c3Mk.A05.iterator();
                while (it2.hasNext()) {
                    interfaceC22163Agr.A7g("name", AnonymousClass001.A0h(it2));
                }
                C02M.A00(-150006877);
            } catch (Throwable th) {
                C02M.A00(1999572957);
                throw th;
            }
        } catch (Throwable th2) {
            C02M.A00(344448095);
            throw th2;
        }
    }

    public static void A01(Contact contact, InterfaceC22163Agr interfaceC22163Agr, C176568Mi c176568Mi) {
        String str;
        C02M.A05("ContactIndexer#writeSortName", 1781559706);
        try {
            Name name = contact.mName;
            Name name2 = contact.mPhoneticName;
            String str2 = C2NL.A01;
            if (name != null && (str = name.displayName) != null) {
                String strA00 = name2 != null ? name2.A00() : "";
                if (strA00.length() < 1) {
                    strA00 = str;
                }
                interfaceC22163Agr.A7g("sort_name_key", c176568Mi.A01.A00(strA00));
            }
            C02M.A00(-588286890);
        } catch (Throwable th) {
            C02M.A00(-1518075305);
            throw th;
        }
    }

    public static void A02(InterfaceC22163Agr interfaceC22163Agr) {
        C02M.A05("ContactIndexer#writeContactSearchRank", 469360404);
        try {
            interfaceC22163Agr.A5w("contact_search_rank", 0.0f);
            C02M.A00(-2012851010);
        } catch (Throwable th) {
            C02M.A00(-2059187104);
            throw th;
        }
    }

    public void A03(Contact contact, InterfaceC22163Agr interfaceC22163Agr) {
        int i;
        C02M.A05("ContactIndexer#writeAllIndexesForContact", -1447006810);
        try {
            A01(contact, interfaceC22163Agr, this);
            A00(contact, interfaceC22163Agr);
            C02M.A05("ContactIndexer#writePhoneNumbers", 1132795443);
            try {
                C4GG it = contact.mPhones.iterator();
                while (it.hasNext()) {
                    ContactPhone contactPhone = (ContactPhone) it.next();
                    C02M.A05("ContactIndexer#writePhoneNumbers:innerLoop", 523108514);
                    try {
                        try {
                            PhoneNumberUtil phoneNumberUtil = this.A00;
                            Phonenumber$PhoneNumber phonenumber$PhoneNumber = phoneNumberUtil.parse(contactPhone.mUniversalNumber, null);
                            interfaceC22163Agr.A7g("phone_e164", phoneNumberUtil.format(phonenumber$PhoneNumber, PhoneNumberUtil.PhoneNumberFormat.E164));
                            String nationalSignificantNumber = phoneNumberUtil.getNationalSignificantNumber(phonenumber$PhoneNumber);
                            interfaceC22163Agr.A7g("phone_national", nationalSignificantNumber);
                            int lengthOfGeographicalAreaCode = phoneNumberUtil.getLengthOfGeographicalAreaCode(phonenumber$PhoneNumber);
                            if (lengthOfGeographicalAreaCode > 0) {
                                interfaceC22163Agr.A7g("phone_local", nationalSignificantNumber.substring(lengthOfGeographicalAreaCode));
                            }
                            if (contactPhone.mIsVerified) {
                                interfaceC22163Agr.A7g("phone_verified", contactPhone.mUniversalNumber);
                            }
                            C02M.A00(-2049345740);
                        } finally {
                        }
                    } catch (NumberParseException unused) {
                        C02M.A00(213479640);
                    }
                }
                C02M.A00(-341458475);
                C02M.A05("ContactIndexer#writeSimpleRanks", 2145268461);
                try {
                    interfaceC22163Agr.A5w("communication_rank", contact.mCommunicationRank);
                    interfaceC22163Agr.A5w("with_tagging_rank", contact.mWithTaggingRank);
                    interfaceC22163Agr.A5w("phat_rank", contact.mPhatRank);
                    C02M.A00(311362989);
                    A02(interfaceC22163Agr);
                    C02M.A05("ContactIndexer#writeUsername", 1914672301);
                    try {
                        String str = contact.mUsername;
                        if (str != null) {
                            interfaceC22163Agr.A7g("username", this.A01.A00(str));
                        }
                        C02M.A00(1917291277);
                        C02M.A05("ContactIndexer#writeAddedTime", -1398285124);
                    } catch (Throwable th) {
                        th = th;
                        i = 785563078;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    i = -545890936;
                }
            } catch (Throwable th3) {
                th = th3;
                i = -2144623374;
                C02M.A00(i);
                throw th;
            }
            try {
                interfaceC22163Agr.A6Y(contact.mAddedTimeInMS);
                C02M.A00(1383398673);
                C02M.A00(-1905494238);
            } catch (Throwable th4) {
                th = th4;
                i = 1003409405;
                C02M.A00(i);
                throw th;
            }
        } catch (Throwable th5) {
            C02M.A00(-2012175402);
            throw th5;
        }
    }
}

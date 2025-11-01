package p000X;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.contacts.graphql.Contact;
import com.facebook.contacts.server.FetchContactsParams;
import com.facebook.contacts.server.FetchContactsResult;
import com.facebook.contacts.upload.messenger.MessengerContactUploadHelper;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.phonenumbers.NumberParseException;
import com.facebook.phonenumbers.PhoneNumberUtil;
import com.facebook.phonenumbers.Phonenumber$PhoneNumber;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.ImmutableSet;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A1n {
    public NCE A00;
    public C9D2 A01;
    public MessengerContactUploadHelper A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public InterfaceC76673fl A06;
    public Map A07;
    public InterfaceC12750aj A08;

    public static void A00(FbUserSession fbUserSession, A1n a1n, ImmutableList immutableList, ImmutableMap immutableMap) throws Throwable {
        MessengerContactUploadHelper messengerContactUploadHelper = a1n.A02;
        ImmutableList immutableListA00 = MessengerContactUploadHelper.A00(immutableList);
        C1F6 c1f6 = new C1F6();
        C4GG it = immutableListA00.iterator();
        while (it.hasNext()) {
            String str = ((TDE) it.next()).A04;
            Preconditions.checkNotNull(str);
            c1f6.A08(str);
        }
        ImmutableSet immutableSetBuild = c1f6.build();
        FetchContactsResult fetchContactsResult = null;
        try {
            try {
                if (immutableSetBuild.isEmpty()) {
                    return;
                }
                FetchContactsParams fetchContactsParams = new FetchContactsParams();
                fetchContactsParams.A00 = immutableSetBuild;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                FetchContactsResult fetchContactsResult2 = (FetchContactsResult) ((C1UK) a1n.A04.get()).A08(a1n.A01, fetchContactsParams);
                try {
                    C176588Mk c176588Mk = (C176588Mk) C1C7.A03(a1n.A06, fbUserSession, 66343);
                    ImmutableList immutableList2 = fetchContactsResult2.A01;
                    ImmutableList.Builder builder = ImmutableList.builder();
                    C4GG it2 = immutableList2.iterator();
                    while (it2.hasNext()) {
                        Contact contact = (Contact) it2.next();
                        C176728My c176728My = new C176728My(contact);
                        c176728My.A0I = C8N0.CONTACT;
                        if (contact.mAddedTimeInMS == 0) {
                            c176728My.A0C = messengerContactUploadHelper.A00.now();
                        }
                        builder.add((Object) new Contact(c176728My));
                    }
                    ImmutableList immutableListBuild = builder.build();
                    c176588Mk.A07.get();
                    C176598Ml c176598Ml = c176588Mk.A02;
                    C24750yX.A0G(immutableListBuild, 0);
                    try {
                        c176598Ml.A00(C18N.A0d(immutableListBuild));
                        C4GG it3 = immutableListBuild.iterator();
                        while (it3.hasNext()) {
                            ((C8ND) c176588Mk.A06.get()).A00((Contact) it3.next());
                        }
                        ImmutableList immutableListA002 = MessengerContactUploadHelper.A00(immutableList);
                        C131236Fl c131236Fl = new C131236Fl();
                        C4GG it4 = immutableListA002.iterator();
                        while (it4.hasNext()) {
                            TDE tde = (TDE) it4.next();
                            String str2 = tde.A03;
                            String str3 = tde.A04;
                            ImmutableList immutableList3 = (ImmutableList) immutableMap.get(str2);
                            if (immutableList3 == null) {
                                C18960nH.A0N("com.facebook.contacts.upload.messenger.MessengerContactUploadHelper", "Got change result that did not match a local contact ID, skipping: %s", tde.toString());
                            } else {
                                C4GG it5 = immutableList3.iterator();
                                while (it5.hasNext()) {
                                    try {
                                        c131236Fl.A02(str3, messengerContactUploadHelper.A01.parse(AnonymousClass001.A0h(it5), null));
                                    } catch (NumberParseException unused) {
                                    }
                                }
                            }
                        }
                        ImmutableMultimap immutableMultimapA00 = c131236Fl.A00();
                        immutableMultimapA00.toString();
                        C176548Mg c176548Mg = (C176548Mg) C1C7.A04(fbUserSession, 66339);
                        ImmutableList.Builder builder2 = ImmutableList.builder();
                        C4GG it6 = immutableMultimapA00.AS3().iterator();
                        while (it6.hasNext()) {
                            Map.Entry entryA13 = AnonymousClass001.A13(it6);
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("contact_id", AnonymousClass001.A0j(entryA13));
                            Phonenumber$PhoneNumber phonenumber$PhoneNumber = (Phonenumber$PhoneNumber) entryA13.getValue();
                            ContentValues contentValues2 = new ContentValues();
                            contentValues2.put("type", "phone_e164");
                            contentValues2.putAll(contentValues);
                            PhoneNumberUtil phoneNumberUtil = c176548Mg.A07;
                            contentValues2.put("indexed_data", phoneNumberUtil.format(phonenumber$PhoneNumber, PhoneNumberUtil.PhoneNumberFormat.E164));
                            builder2.add((Object) contentValues2);
                            String nationalSignificantNumber = phoneNumberUtil.getNationalSignificantNumber(phonenumber$PhoneNumber);
                            ContentValues contentValues3 = new ContentValues();
                            contentValues3.put("type", "phone_national");
                            contentValues3.putAll(contentValues);
                            contentValues3.put("indexed_data", nationalSignificantNumber);
                            builder2.add((Object) contentValues3);
                            int lengthOfGeographicalAreaCode = phoneNumberUtil.getLengthOfGeographicalAreaCode(phonenumber$PhoneNumber);
                            if (lengthOfGeographicalAreaCode > 0) {
                                String strSubstring = nationalSignificantNumber.substring(lengthOfGeographicalAreaCode);
                                ContentValues contentValues4 = new ContentValues();
                                contentValues4.put("type", "phone_local");
                                contentValues4.putAll(contentValues);
                                contentValues4.put("indexed_data", strSubstring);
                                builder2.add((Object) contentValues4);
                            }
                        }
                        ((C27951Br) c176548Mg.A05.get()).A00();
                        SQLiteDatabase sQLiteDatabase = c176548Mg.A01.get();
                        AbstractC058503g.A01(sQLiteDatabase, -78278487);
                        try {
                            SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement("insert into contacts_indexed_data(contact_internal_id, type, indexed_data) values ((select internal_id from contacts where contact_id = ?), ?, ?)");
                            try {
                                C4GG it7 = builder2.build().iterator();
                                while (it7.hasNext()) {
                                    ContentValues contentValues5 = (ContentValues) it7.next();
                                    sQLiteStatementCompileStatement.bindString(1, contentValues5.getAsString("contact_id"));
                                    sQLiteStatementCompileStatement.bindString(2, contentValues5.getAsString("type"));
                                    sQLiteStatementCompileStatement.bindString(3, contentValues5.getAsString("indexed_data"));
                                    AbstractC058503g.A00(215167564);
                                    sQLiteStatementCompileStatement.execute();
                                    AbstractC058503g.A00(-285756112);
                                }
                                sQLiteStatementCompileStatement.close();
                                sQLiteDatabase.setTransactionSuccessful();
                                AbstractC058503g.A03(sQLiteDatabase, 2050764912);
                                C4GG it8 = immutableList2.iterator();
                                while (it8.hasNext()) {
                                    A01(a1n, it8);
                                }
                            } catch (Throwable th) {
                                sQLiteStatementCompileStatement.close();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            AbstractC058503g.A03(sQLiteDatabase, -108171150);
                            throw th2;
                        }
                    } catch (C682539g e) {
                    }
                } catch (Exception e2) {
                    e = e2;
                    fetchContactsResult = fetchContactsResult2;
                    C18960nH.A0H("DefaultContinuousContactUploadClient", "Failed to handle contact batch", e);
                    if (fetchContactsResult != null) {
                        C4GG it9 = fetchContactsResult.A01.iterator();
                        while (it9.hasNext()) {
                            A01(a1n, it9);
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    fetchContactsResult = fetchContactsResult2;
                    if (fetchContactsResult != null) {
                        C4GG it10 = fetchContactsResult.A01.iterator();
                        while (it10.hasNext()) {
                            A01(a1n, it10);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public static void A01(A1n a1n, Iterator it) {
        Contact contact = (Contact) it.next();
        if (EnumC121675o9.ARE_FRIENDS.equals(contact.mFriendshipStatus) || Objects.equal(a1n.A08.get(), contact.mProfileFbid) || !contact.mIsMessengerUser) {
            return;
        }
        a1n.A07.put(contact.mContactId, contact);
    }

    public void A02(U9O u9o, String str) {
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        C24750yX.A0G(str, 0);
        graphQlQueryParamSetA0U.A06("phone_id", str);
        FbUserSession fbUserSessionA08 = C1BN.A08(this.A05.get());
        this.A03.get();
        C1OB c1obA02 = C1O9.A02(fbUserSessionA08);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C193889Dg.class, null, "ContinuousContactUploadSettingQuery", null, "fbandroid", null, -1529894549, 0, 288160981L, 288160981L, false, true));
        AbstractC93754aD.A1B(c84793wtA0F, false);
        C1E6.A0D(new C90X(this, u9o, 0), c1obA02.A03(c84793wtA0F));
    }
}

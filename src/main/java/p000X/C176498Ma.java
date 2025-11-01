package p000X;

import android.content.ContentResolver;
import android.content.Intent;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.contacts.graphql.Contact;
import com.facebook.contacts.protocol.push.ContactsMessengerUserMap;
import com.facebook.contacts.server.AddContactParams;
import com.facebook.contacts.server.AddContactResult;
import com.facebook.contacts.server.DeleteContactParams;
import com.facebook.contacts.server.FetchContactsResult;
import com.facebook.contacts.server.FetchMultipleContactsByFbidParams;
import com.facebook.contacts.server.UpdateContactIsMessengerUserParams;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.phonenumbers.NumberParseException;
import com.facebook.phonenumbers.PhoneNumberUtil;
import com.facebook.phonenumbers.Phonenumber$PhoneNumber;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.base.Joiner;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.SingletonImmutableSet;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Ma */
/* loaded from: classes5.dex */
public final class C176498Ma implements C4G0, CallerContextable {
    public static final CallerContext A0E = CallerContext.A06(C176498Ma.class);
    public static final String __redex_internal_original_name = "ContactsServiceHandler";
    public final FbUserSession A00;
    public final C8ND A01;
    public final C176548Mg A02;
    public final C176648Mq A03;
    public final C176628Mo A04;
    public final C176508Mb A05;
    public final C176538Mf A06;
    public final C1UK A07;
    public final C176588Mk A08;
    public final C176608Mm A09;
    public final C103844tP A0A;
    public final C176668Ms A0B;
    public final C0M4 A0C = new C271818c(99369);
    public final C0M4 A0D;

    public C176498Ma(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
        C176508Mb c176508Mb = (C176508Mb) AbstractC272018e.A05(66337);
        C176538Mf c176538Mf = (C176538Mf) AbstractC272018e.A05(66338);
        C176548Mg c176548Mg = (C176548Mg) C1C7.A04(fbUserSession, 66339);
        C1UK c1uk = (C1UK) C272118f.A01(65733);
        C103844tP c103844tP = (C103844tP) C1C7.A04(fbUserSession, 49401);
        C176588Mk c176588Mk = (C176588Mk) C1C7.A04(fbUserSession, 66343);
        C176608Mm c176608Mm = (C176608Mm) C1C7.A04(fbUserSession, 66344);
        C176628Mo c176628Mo = (C176628Mo) C1C7.A04(fbUserSession, 66346);
        C176648Mq c176648Mq = (C176648Mq) C1C7.A04(fbUserSession, 66348);
        C176668Ms c176668Ms = (C176668Ms) C1C7.A04(fbUserSession, 66350);
        C8ND c8nd = (C8ND) C1C7.A04(fbUserSession, 66355);
        this.A0D = new C29931Lm(fbUserSession, 67112);
        this.A01 = c8nd;
        this.A05 = c176508Mb;
        this.A06 = c176538Mf;
        this.A02 = c176548Mg;
        this.A07 = c1uk;
        this.A0B = c176668Ms;
        this.A0A = c103844tP;
        this.A04 = c176628Mo;
        this.A03 = c176648Mq;
        this.A08 = c176588Mk;
        this.A09 = c176608Mm;
    }

    private OperationResult A00(C1NL c1nl) throws Throwable {
        AddContactParams addContactParams = (AddContactParams) c1nl.A00.getParcelable("addContactParams");
        C176588Mk c176588Mk = this.A08;
        C18960nH.A0G("AddContactHandler", "Dead code suspected is actually live!");
        C0M4 c0m4 = c176588Mk.A03;
        C200349e5 c200349e5 = (C200349e5) c0m4.get();
        C84803wu c84803wu = new C84803wu() { // from class: X.9Da
        };
        C176528Md c176528Md = c200349e5.A00;
        c176528Md.A00(c84803wu);
        c176528Md.A01(c84803wu);
        c176528Md.A02(c84803wu);
        AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
        C06T c06tA02 = null;
        String str = addContactParams.A03;
        if (str != null) {
            String strA00 = AbstractC22351AkC.A00(179);
            c06tA02 = anonymousClass067.A02();
            C06T.A00(c06tA02, str, strA00);
        } else {
            String str2 = addContactParams.A01;
            if (str2 != null) {
                C9sI c9sI = c200349e5.A03;
                String str3 = (String) c9sI.A01.get();
                try {
                    PhoneNumberUtil phoneNumberUtil = c9sI.A00;
                    Phonenumber$PhoneNumber phonenumber$PhoneNumber = phoneNumberUtil.parse(str2, str3);
                    if (phoneNumberUtil.isValidNumberForRegion(phonenumber$PhoneNumber, phoneNumberUtil.getRegionCodeForNumber(phonenumber$PhoneNumber))) {
                        str2 = phoneNumberUtil.format(phonenumber$PhoneNumber, PhoneNumberUtil.PhoneNumberFormat.E164);
                        C24750yX.A0C(str2);
                    }
                } catch (NumberParseException unused) {
                }
                c06tA02 = anonymousClass067.A02();
                C06T.A00(c06tA02, str2, "phone");
                C06T.A00(c06tA02, AbstractC272018e.A09(c200349e5.A02, 114745), AbstractC44809L6o.A00(20));
            }
        }
        String str4 = addContactParams.A02;
        if (str4 != null) {
            if (c06tA02 == null) {
                c06tA02 = anonymousClass067.A02();
            }
            C06T.A00(c06tA02, str4, "contact_surface");
        }
        String str5 = addContactParams.A00;
        if (str5 != null) {
            if (c06tA02 == null) {
                c06tA02 = anonymousClass067.A02();
            }
            C06T.A00(c06tA02, str5, "messenger_contact_creation_source");
        }
        if (addContactParams.A04) {
            Boolean boolA0K = AnonymousClass001.A0K();
            if (c06tA02 == null) {
                c06tA02 = anonymousClass067.A02();
            }
            C06T.A00(c06tA02, boolA0K, "send_admin_message");
        }
        C06T c06tA03 = ((C84783ws) c84803wu).A00.A00.A03();
        if (c06tA02 == null) {
            c06tA02 = anonymousClass067.A02();
        }
        c06tA03.A0I(c06tA02, "input");
        C99824lL c99824lL = new C99824lL(c84803wu);
        FbUserSession fbUserSession = c176588Mk.A01;
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c99824lL, 3154899401446273L);
        try {
            AbstractC1519679d abstractC1519679d = (AbstractC1519679d) c1obA02.A04(c99824lL).get();
            C200349e5 c200349e52 = (C200349e5) c0m4.get();
            Contact contact = new Contact(c200349e52.A01.A03(C18N.A0K(C18N.A0J((HT4) abstractC1519679d.A03, C58462jc.class, -1706498498, 1441955882), 951526432, -1588988632).A0x()));
            String str6 = contact.mProfileFbid;
            boolean z = false;
            if (str6 != null) {
                C8N2 c8n2A00 = ((C8NJ) c176588Mk.A05.get()).A00(fbUserSession, ((C472926b) c176588Mk.A04.get()).A01("add conact handler add contact", str6));
                if (c8n2A00.hasNext()) {
                    C8N0 c8n0 = ((Contact) c8n2A00.next()).mContactRelationshipStatus;
                    if (c8n0 != C8N0.CONTACT) {
                        z = false;
                        if (c8n0 == C8N0.SOFT_CONTACT) {
                            z = true;
                        }
                    } else {
                        z = true;
                    }
                }
                c176588Mk.A00(contact);
            }
            AddContactResult addContactResult = new AddContactResult();
            addContactResult.A00 = contact;
            addContactResult.A01 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return OperationResult.A05(addContactResult);
        } catch (ExecutionException e) {
            throw e.getCause();
        }
    }

    private void A01(C1NL c1nl) {
        UpdateContactIsMessengerUserParams updateContactIsMessengerUserParams = (UpdateContactIsMessengerUserParams) c1nl.A00.getParcelable(AbstractC93724aA.A00(1671));
        C176608Mm c176608Mm = this.A09;
        C176628Mo c176628Mo = c176608Mm.A01;
        String str = updateContactIsMessengerUserParams.A00;
        EnumC27841Bf enumC27841Bf = EnumC27841Bf.FACEBOOK;
        FetchContactsResult fetchContactsResultA01 = c176628Mo.A01(new FetchMultipleContactsByFbidParams(EnumC28211Dd.A04, new SingletonImmutableSet(new UserKey(enumC27841Bf, str))));
        ImmutableList immutableList = fetchContactsResultA01.A01;
        Preconditions.checkArgument(!immutableList.isEmpty(), "Tried to update isMessengerUser on user with unavailable Contact data");
        Contact contact = (Contact) C18N.A0p(immutableList);
        boolean z = contact.mIsMessengerUser;
        boolean z2 = updateContactIsMessengerUserParams.A01;
        if (z == z2 || fetchContactsResultA01.freshness == EnumC94414bQ.A06) {
            return;
        }
        C176728My c176728My = new C176728My(contact);
        c176728My.A0t = z2;
        Contact contact2 = new Contact(c176728My);
        C176598Ml c176598Ml = c176608Mm.A02;
        C273418w.A0G(c176598Ml.A00);
        if (C59562n5.A03.contains(EnumC59572n6.A03)) {
            ((C21073A1j) C273418w.A0D(c176598Ml.A01)).A02(contact2);
        }
        c176608Mm.A00.A00(contact2);
        C176618Mn c176618Mn = c176608Mm.A03;
        ArrayList arrayListA03 = AbstractC29301Ir.A03(contact2);
        ContactsMessengerUserMap contactsMessengerUserMap = new ContactsMessengerUserMap();
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator it = arrayListA03.iterator();
        while (it.hasNext()) {
            Contact contact3 = (Contact) it.next();
            if (C26W.A03.contains(contact3.mContactProfileType)) {
                mapA0w.put(new UserKey(enumC27841Bf, contact3.mProfileFbid), Boolean.valueOf(contact3.mIsMessengerUser));
            }
        }
        contactsMessengerUserMap.A00 = ImmutableMap.copyOf((Map) mapA0w);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Intent intentA08 = AnonymousClass001.A08("com.facebook.presence.ACTION_PUSH_STATE_RECEIVED");
        intentA08.putExtra(C18M.A00(1268), contactsMessengerUserMap);
        c176618Mn.A01.Cur(intentA08);
    }

    private boolean A02() {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (!mobileConfigUnsafeContext.Ac4(36324183394768250L)) {
            return false;
        }
        if (mobileConfigUnsafeContext.Ac4(36324183394833787L) || mobileConfigUnsafeContext.Ac4(36324183394899324L)) {
            return ((C48248Mxu) this.A0C.get()).A00();
        }
        return true;
    }

    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) throws IOException, SQLException {
        String strA0h;
        int i;
        Object objA06;
        String str = c1nl.A06;
        if (!"fetch_contacts".equals(str)) {
            if (!C18M.A00(592).equals(str) && !C18M.A00(591).equals(str)) {
                String strA00 = C18M.A00(396);
                if (strA00.equals(str)) {
                    C176648Mq c176648Mq = this.A03;
                    DeleteContactParams deleteContactParams = (DeleteContactParams) c1nl.A00.getParcelable("deleteContactParams");
                    C8ND c8nd = c176648Mq.A01;
                    Contact contact = deleteContactParams.A00;
                    c8nd.A01(C8N3.A00(contact));
                    String str2 = contact.mContactId;
                    C176598Ml c176598Ml = c176648Mq.A02;
                    C24750yX.A0G(str2, 0);
                    C273418w.A0G(c176598Ml.A00);
                    if (C59562n5.A03.contains(EnumC59572n6.A03)) {
                        ((C59722nQ) ((C21073A1j) C273418w.A0D(c176598Ml.A01)).A01.get()).A00(strA00).deleteObject(str2);
                    }
                    c176648Mq.A00.Cur(AnonymousClass001.A08(AbstractC93724aA.A00(134)));
                    ((C1UK) c176648Mq.A04.get()).A08(c176648Mq.A03, deleteContactParams);
                } else {
                    if ("add_contact".equals(str)) {
                        return A00(c1nl);
                    }
                    if (C18M.A00(603).equals(str)) {
                        A01(c1nl);
                    } else if (C18M.A00(1518).equals(str)) {
                        C103984td c103984td = this.A0A.A03;
                        c103984td.A03(AbstractC103994te.A03, -1L);
                        c103984td.A03(AbstractC103994te.A02, -1L);
                    } else if (AbstractC93724aA.A00(99).equals(str)) {
                        C176548Mg c176548Mg = this.A02;
                        C02M.A05("reindexContactsNames", 697757595);
                        try {
                            C473126d c473126dA00 = c176548Mg.A03.A00("reindex contacts names");
                            c473126dA00.A01 = EnumC473326g.A05;
                            C200359e6 c200359e6 = (C200359e6) c176548Mg.A08.get();
                            ImmutableSet immutableSet = ((C26m) C273418w.A0D(c200359e6.A02)).A06;
                            C24750yX.A0B(immutableSet);
                            ArrayList arrayListA03 = AbstractC29301Ir.A03("data", "phonebook_section_key", "_id");
                            String[] strArr = new String[arrayListA03.size()];
                            arrayListA03.toArray(strArr);
                            C101154nt c101154nt = new C101154nt();
                            Collection collection = c473126dA00.A05;
                            if (collection != null) {
                                ArrayList arrayListA1S = AnonymousClass177.A1S(collection);
                                Iterator it = collection.iterator();
                                while (it.hasNext()) {
                                    AnonymousClass001.A1J(arrayListA1S, ((C26W) it.next()).dbValue);
                                }
                                c101154nt.A03(new C6GI("type", arrayListA1S));
                            }
                            Collection collection2 = c473126dA00.A04;
                            if (collection2 != null) {
                                ArrayList arrayListA1S2 = AnonymousClass177.A1S(collection2);
                                Iterator it2 = collection2.iterator();
                                while (it2.hasNext()) {
                                    int iOrdinal = ((EnumC32504FMx) it2.next()).ordinal();
                                    int i2 = 1;
                                    if (iOrdinal != 0) {
                                        i2 = 2;
                                        if (iOrdinal != 1) {
                                            if (iOrdinal != 2) {
                                                i2 = 4;
                                                if (iOrdinal == 4) {
                                                    i2 = 5;
                                                }
                                            } else {
                                                i2 = 3;
                                            }
                                        }
                                    }
                                    AnonymousClass001.A1J(arrayListA1S2, i2);
                                }
                                c101154nt.A03(new C6GI(AnonymousClass000.A00(137), arrayListA1S2));
                            }
                            if (c473126dA00.A07) {
                                c101154nt.A03(new C6GI("fbid", Arrays.asList(c200359e6.A03), true));
                            }
                            String strA002 = AnonymousClass000.A00(73);
                            if (c473126dA00.A08) {
                                c101154nt.A03(new C38171l0(strA002, "true"));
                            }
                            boolean z = c473126dA00.A09;
                            String strA003 = AnonymousClass000.A00(124);
                            if (z) {
                                c101154nt.A03(AbstractC105354x7.A00(new EYR(strA003), AbstractC105354x7.A01(new C38171l0(strA003, "CONTACT"), new C38171l0(strA003, "SOFT_CONTACT"))));
                            }
                            if (c473126dA00.A0B) {
                                c101154nt.A03(new C38171l0(AnonymousClass000.A00(135), ConstantsKt.CAMERA_ID_FRONT));
                            }
                            Collection collection3 = c473126dA00.A06;
                            if (collection3 != null) {
                                c101154nt.A03(new C6GI("fbid", new C36721iF(new C187488rs(9), collection3)));
                            }
                            if (c473126dA00.A0A) {
                                c101154nt.A03(AbstractC105354x7.A00(new EYR(strA003), new EYS(new C38171l0(strA003, "SOFT_CONTACT"))));
                            }
                            if (c473126dA00.A0D) {
                                String strA004 = AnonymousClass000.A00(149);
                                c101154nt.A03(AbstractC105354x7.A00(new EYR(strA004), new C38171l0(strA004, "FOLLOWING")));
                            }
                            if (c473126dA00.A0E) {
                                c101154nt.A03(new C38171l0(AnonymousClass000.A00(193), "23"));
                            }
                            if (c473126dA00.A0F) {
                                c101154nt.A03(AbstractC105354x7.A00(new C38171l0(AnonymousClass000.A00(241), ConstantsKt.CAMERA_ID_BACK), new EYR(AnonymousClass000.A00(206))));
                            }
                            if (!c473126dA00.A0C) {
                                String strA005 = AnonymousClass000.A00(134);
                                c101154nt.A03(new EYS(AbstractC105354x7.A00(new EYR(strA005), new C38171l0(strA005, ConstantsKt.CAMERA_ID_BACK))));
                            }
                            EnumC473326g enumC473326g = c473126dA00.A01;
                            C24750yX.A0C(enumC473326g);
                            if (enumC473326g != EnumC473326g.A07) {
                                if (enumC473326g == EnumC473326g.A08) {
                                    C18960nH.A02(C200359e6.class, "Trying to use PHAT rank to sort a legacy contacts query. Falling back to communication rank");
                                }
                                strA0h = enumC473326g.mLegacyIndexColumnName;
                            } else {
                                strA0h = null;
                            }
                            if (strA0h != null) {
                                c101154nt.A03(new EYR(strA0h));
                                strA0h = AbstractC10760Rg.A0Z(strA0h, c473126dA00.A0I ? " DESC" : "");
                            }
                            int i3 = c473126dA00.A00;
                            if (i3 >= 0) {
                                strA0h = AbstractC10760Rg.A0h(strA0h != null ? strA0h : "_id", " LIMIT ", i3);
                            }
                            String str3 = c473126dA00.A03;
                            Object objA0D = C273418w.A0D(c200359e6.A02);
                            Cursor cursorA01 = C09J.A01((ContentResolver) C273418w.A0D(c200359e6.A01), str3 != null ? Uri.withAppendedPath(Uri.withAppendedPath(((C26m) objA0D).A04.A00, Uri.encode(new Joiner(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).join(immutableSet))), Uri.encode(str3)) : ((C26m) objA0D).A02.A00, c101154nt.A01(), strA0h, strArr, c101154nt.A02(), 1694229974);
                            if (cursorA01 == null) {
                                throw AnonymousClass001.A0P("ContentResolver failed to return cursor for Contact query");
                            }
                            try {
                                int columnIndex = cursorA01.getColumnIndex("data");
                                int columnIndex2 = cursorA01.getColumnIndex("_id");
                                ImmutableList.Builder builder = ImmutableList.builder();
                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                C103974tc c103974tc = c176548Mg.A01;
                                SQLiteDatabase sQLiteDatabase = c103974tc.get();
                                AbstractC058503g.A01(sQLiteDatabase, -1194515175);
                                try {
                                    C6GI c6gi = new C6GI("type", ImmutableList.m412of((Object) "sort_name_key", (Object) "name"));
                                    ((C27951Br) c176548Mg.A05.get()).A00();
                                    c103974tc.get().delete("contacts_indexed_data", c6gi.A01(), c6gi.A02());
                                    loop2: while (true) {
                                        i = 0;
                                        while (cursorA01.moveToNext()) {
                                            String string = cursorA01.getString(columnIndex);
                                            C176558Mh c176558Mh = c176548Mg.A00;
                                            C02M.A05("deserializeContact", -35427979);
                                            try {
                                                Contact contact2 = (Contact) c176558Mh.A00.A0S(string, Contact.class);
                                                C02M.A00(-1646928768);
                                                builder.add((Object) contact2);
                                                builder2.add((Object) Long.valueOf(cursorA01.getLong(columnIndex2)));
                                                i++;
                                                if (i == 20) {
                                                    break;
                                                }
                                            } catch (Throwable th) {
                                                C02M.A00(-2143843114);
                                                throw th;
                                            }
                                        }
                                        C176548Mg.A01(c176548Mg, builder.build(), builder2.build());
                                        builder = ImmutableList.builder();
                                        builder2 = ImmutableList.builder();
                                    }
                                    if (i != 0) {
                                        C176548Mg.A01(c176548Mg, builder.build(), builder2.build());
                                    }
                                    c176548Mg.A04.A00();
                                    sQLiteDatabase.setTransactionSuccessful();
                                    AbstractC058503g.A03(sQLiteDatabase, -1671229269);
                                    cursorA01.close();
                                    C02M.A00(1356513451);
                                    this.A01.A00.BUX();
                                } catch (Throwable th2) {
                                    AbstractC058503g.A03(sQLiteDatabase, 496016655);
                                    throw th2;
                                }
                            } catch (Throwable th3) {
                                try {
                                    cursorA01.close();
                                    throw th3;
                                } catch (Throwable th4) {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                                    throw th3;
                                }
                            }
                        } catch (Throwable th5) {
                            C02M.A00(-280810247);
                            throw th5;
                        }
                    } else if (C18M.A00(604).equals(str)) {
                        if (A02()) {
                            synchronized (this.A0B) {
                                Preconditions.checkState(false, "Trying to download contacts with legacy contacts disabled");
                                throw C0RU.createAndThrow();
                            }
                        }
                    } else if (C18M.A00(1313).equals(str)) {
                        objA06 = this.A07.A06(A0E, this.A05, c1nl.A00.getParcelable("fetchPaymentEligibleContactsParams"));
                    } else {
                        if (!C18M.A00(1319).equals(str)) {
                            if (C18M.A00(559).equals(str)) {
                                try {
                                    ((C59722nQ) ((C21073A1j) ((C199779cN) this.A0D.get()).A01.A00.get()).A01.get()).A00("reindex_collection").reindexAllObjects();
                                    OperationResult operationResult = OperationResult.A00;
                                    C24750yX.A0C(operationResult);
                                    return operationResult;
                                } catch (C682539g e) {
                                    throw new IOException(e);
                                }
                            }
                            if (!C18M.A00(560).equals(str)) {
                                throw AbstractC10760Rg.A04(AbstractC93724aA.A00(25), str);
                            }
                            C21073A1j c21073A1j = (C21073A1j) C273418w.A0D(((C199779cN) this.A0D.get()).A01);
                            ((C59722nQ) c21073A1j.A01.get()).A00("reindex_search_rank").updateIndexFields(new String[]{"contact_search_rank"}, new AFK(c21073A1j));
                            OperationResult operationResult2 = OperationResult.A00;
                            C24750yX.A0C(operationResult2);
                            return operationResult2;
                        }
                        FetchContactsResult fetchContactsResult = (FetchContactsResult) this.A07.A06(A0E, this.A06, Integer.valueOf(c1nl.A00.getInt("fetchTopContactsByCfphatParams")));
                        this.A02.A02(fetchContactsResult.freshness, fetchContactsResult.A01);
                        objA06 = fetchContactsResult;
                    }
                }
            } else if (!A02()) {
                synchronized (this.A0B) {
                    Preconditions.checkState(false, "Trying to download contacts with legacy contacts disabled");
                    throw C0RU.createAndThrow();
                }
            }
            return OperationResult.A00;
        }
        objA06 = this.A04.A01((FetchMultipleContactsByFbidParams) c1nl.A00.getParcelable("fetchMultipleContactsParams"));
        return OperationResult.A05(objA06);
    }
}

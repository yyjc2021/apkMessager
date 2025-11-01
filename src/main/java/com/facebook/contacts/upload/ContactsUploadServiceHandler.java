package com.facebook.contacts.upload;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MergeCursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.provider.ContactsContract;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.util.TriState;
import com.facebook.contacts.ContactSurface;
import com.facebook.contacts.interfaces.model.ContactsUploadState;
import com.facebook.contacts.model.PhonebookContact;
import com.facebook.contacts.server.UploadBulkContactChange;
import com.facebook.contacts.server.UploadContactsResult;
import com.facebook.contacts.server.UploadFriendFinderContactsParams;
import com.facebook.contacts.server.UploadFriendFinderContactsResult;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.base.Charsets;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import p000X.AbstractC058503g;
import p000X.AbstractC10760Rg;
import p000X.AbstractC272018e;
import p000X.AbstractC28041Cc;
import p000X.AbstractC29311Iu;
import p000X.AbstractC36435HSq;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44814L6t;
import p000X.AbstractC44815L6u;
import p000X.AbstractC47633Mlc;
import p000X.AbstractC56223RyW;
import p000X.AbstractC90724Lf;
import p000X.AbstractC93724aA;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C02M;
import p000X.C02P;
import p000X.C02S;
import p000X.C0M4;
import p000X.C0NH;
import p000X.C0RG;
import p000X.C103974tc;
import p000X.C18960nH;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C18Q;
import p000X.C1BN;
import p000X.C1C7;
import p000X.C1J8;
import p000X.C1NL;
import p000X.C1UK;
import p000X.C21117A8z;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C28051Cd;
import p000X.C28061Ce;
import p000X.C29051Hk;
import p000X.C2R7;
import p000X.C30281Mz;
import p000X.C46946MXn;
import p000X.C46971MYq;
import p000X.C47707Mmr;
import p000X.C47880Mpp;
import p000X.C48091MtT;
import p000X.C48403N2z;
import p000X.C48c;
import p000X.C49516Npp;
import p000X.C49Y;
import p000X.C4G0;
import p000X.C51E;
import p000X.C51F;
import p000X.C57218Sj3;
import p000X.C74073aW;
import p000X.ECE;
import p000X.ECF;
import p000X.EnumC46551MFb;
import p000X.EnumC46552MFc;
import p000X.EnumC46615MHx;
import p000X.HTL;
import p000X.InterfaceC50447OTc;
import p000X.LWO;
import p000X.LZ6;
import p000X.ME1;
import p000X.MQF;
import p000X.MS7;
import p000X.MYf;
import p000X.NDX;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class ContactsUploadServiceHandler implements C4G0 {
    public static final ImmutableSet A0K = ImmutableSet.A03(ContactSurface.GROWTH_CONTACT_IMPORTER, ContactSurface.MESSENGER);
    public Context A00;
    public FbUserSession A01;
    public C49Y A02;
    public InterfaceC50447OTc A03;
    public InterfaceC50447OTc A04;
    public C21117A8z A05;
    public C103974tc A06;
    public NDX A07;
    public C49516Npp A08;
    public MessengerNewCcuServiceHandler A09;
    public C46946MXn A0A;
    public C47880Mpp A0B;
    public C51E A0C;
    public C48403N2z A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public Comparator A0I;
    public boolean A0J;

    /* JADX WARN: Removed duplicated region for block: B:30:0x00a4 A[Catch: all -> 0x024d, TryCatch #5 {all -> 0x024d, blocks: (B:9:0x002b, B:11:0x003e, B:13:0x0051, B:15:0x0065, B:17:0x006d, B:18:0x006f, B:20:0x0073, B:32:0x00a9, B:21:0x0083, B:23:0x008b, B:24:0x008e, B:26:0x0096, B:27:0x0099, B:29:0x00a1, B:33:0x00cd, B:34:0x00d1, B:30:0x00a4), top: B:118:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0158 A[Catch: all -> 0x024a, TRY_LEAVE, TryCatch #3 {all -> 0x024a, blocks: (B:38:0x00e0, B:40:0x00f3, B:42:0x0107, B:44:0x010f, B:45:0x0112, B:48:0x011c, B:50:0x0124, B:51:0x0127, B:53:0x012f, B:54:0x0132, B:56:0x013a, B:57:0x013d, B:59:0x0145, B:60:0x0148, B:62:0x0150, B:63:0x0153, B:64:0x0157, B:65:0x0158), top: B:116:0x00e0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private UploadFriendFinderContactsResult A00(ImmutableList immutableList, ImmutableMap immutableMap, String str) {
        Integer num;
        Integer num2;
        String str2 = str;
        C02M.A07("uploadContactBatchForFriendFinder (%d changes)", Integer.valueOf(immutableMap.size()), -149205110);
        if (str == null) {
            str2 = "(new import)";
        }
        int i = 0;
        do {
            try {
                immutableMap.size();
                Object objA04 = C1C7.A04(this.A01, 132563);
                MS7 ms7 = (MS7) objA04;
                synchronized (objA04) {
                    try {
                        C273418w.A0G(ms7.A02);
                        if (((C02S) C273418w.A0D(ms7.A02)).A02 != C02P.A0Q) {
                            C47707Mmr c47707Mmr = (C47707Mmr) C273418w.A0D(ms7.A01);
                            FbUserSession fbUserSession = ms7.A00;
                            C24750yX.A0G(fbUserSession, 0);
                            FbUserSessionImpl fbUserSessionImpl = (FbUserSessionImpl) fbUserSession;
                            boolean z = fbUserSessionImpl.A04;
                            if (!z) {
                                String strBGH = C273418w.A0B(c47707Mmr.A00).BGH(C18O.A0K(AbstractC47633Mlc.A05, fbUserSessionImpl.A00));
                                if (strBGH == null) {
                                    num2 = C0RG.A0N;
                                } else if (strBGH.equals("OLD")) {
                                    num2 = C0RG.A00;
                                } else if (strBGH.equals("NEW")) {
                                    num2 = C0RG.A01;
                                } else if (strBGH.equals("BOTH_OLD_AND_NEW")) {
                                    num2 = C0RG.A0C;
                                } else {
                                    if (!strBGH.equals("UNSET")) {
                                        throw AnonymousClass001.A0L(strBGH);
                                    }
                                    num2 = C0RG.A0N;
                                }
                                if (num2 == C0RG.A0N) {
                                    C47707Mmr c47707Mmr2 = (C47707Mmr) C273418w.A0D(ms7.A01);
                                    Integer num3 = C0RG.A01;
                                    Integer num4 = C0RG.A0u;
                                    C24750yX.A0H(num3, 1, num4);
                                    if (!z) {
                                        String str3 = fbUserSessionImpl.A00;
                                        C28051Cd c28051CdA0K = C18O.A0K(AbstractC47633Mlc.A05, str3);
                                        C28051Cd c28051CdA0K2 = C18O.A0K(AbstractC47633Mlc.A0D, str3);
                                        C48c c48cA0A = C273418w.A0A(c47707Mmr2.A00);
                                        c48cA0A.CkF(c28051CdA0K, "NEW");
                                        c48cA0A.CkF(c28051CdA0K2, A01(num4));
                                        c48cA0A.commit();
                                    }
                                }
                            }
                        }
                    } finally {
                    }
                }
                Integer num5 = C0RG.A01;
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) immutableMap.values());
                boolean z2 = this.A0J;
                synchronized (objA04) {
                    try {
                        C47707Mmr c47707Mmr3 = (C47707Mmr) C273418w.A0D(ms7.A01);
                        FbUserSession fbUserSession2 = ms7.A00;
                        C24750yX.A0G(fbUserSession2, 0);
                        FbUserSessionImpl fbUserSessionImpl2 = (FbUserSessionImpl) fbUserSession2;
                        if (!fbUserSessionImpl2.A04) {
                            String strBGH2 = C273418w.A0B(c47707Mmr3.A00).BGH(C18O.A0K(AbstractC47633Mlc.A0D, fbUserSessionImpl2.A00));
                            if (strBGH2 == null) {
                                num = C0RG.A0u;
                            } else if (strBGH2.equals("PREFERENCE")) {
                                num = C0RG.A00;
                            } else if (strBGH2.equals("QE_CONTACTS_UPLOAD_PROTOCOL")) {
                                num = num5;
                            } else if (strBGH2.equals("GK_ANDROID_NEW_CONTACTS_UPLOAD")) {
                                num = C0RG.A0C;
                            } else if (strBGH2.equals("GK_ANDROID_NEW_CONTACTS_OMNI_UPLOAD")) {
                                num = C0RG.A0N;
                            } else if (strBGH2.equals("GK_ANDROID_OLD_CONTACTS_MESSENGER_UPLOAD")) {
                                num = C0RG.A0Y;
                            } else if (strBGH2.equals("OVERWRITE")) {
                                num = C0RG.A0j;
                            } else {
                                if (!strBGH2.equals("DEFAULT")) {
                                    throw AnonymousClass001.A0L(strBGH2);
                                }
                                num = C0RG.A0u;
                            }
                        }
                    } finally {
                    }
                }
                String strA01 = A01(num);
                UploadFriendFinderContactsParams uploadFriendFinderContactsParams = new UploadFriendFinderContactsParams();
                Preconditions.checkNotNull(num5);
                AbstractC44814L6t.A1P(str2);
                uploadFriendFinderContactsParams.A01 = num5;
                uploadFriendFinderContactsParams.A03 = str2;
                uploadFriendFinderContactsParams.A00 = ImmutableList.copyOf((Collection) immutableListCopyOf);
                uploadFriendFinderContactsParams.A04 = z2;
                uploadFriendFinderContactsParams.A02 = strA01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                UploadFriendFinderContactsResult uploadFriendFinderContactsResult = (UploadFriendFinderContactsResult) ((C1UK) this.A0H.get()).A05(null, this.A08, null, uploadFriendFinderContactsParams);
                C46946MXn c46946MXn = this.A0A;
                if (!immutableList.isEmpty()) {
                    C02M.A07("UpdatePhoneAddressBookSnapshot(%d)", Integer.valueOf(immutableList.size()), -754905604);
                    try {
                        SQLiteDatabase sQLiteDatabase = ((C103974tc) c46946MXn.A03.get()).get();
                        AbstractC058503g.A01(sQLiteDatabase, 1969370378);
                        try {
                            Iterator<E> it = immutableList.iterator();
                            while (it.hasNext()) {
                                C46971MYq c46971MYq = (C46971MYq) it.next();
                                EnumC46552MFc enumC46552MFc = c46971MYq.A02;
                                int iOrdinal = enumC46552MFc.ordinal();
                                if (iOrdinal == 0 || iOrdinal == 1) {
                                    ContentValues contentValues = new ContentValues();
                                    MYf mYf = c46971MYq.A01;
                                    contentValues.put("local_contact_id", Long.valueOf(mYf.A00));
                                    contentValues.put("contact_hash", mYf.A01);
                                    SQLiteDatabase sQLiteDatabase2 = ((AbstractC90724Lf) c46946MXn.A03.get()).get();
                                    AbstractC058503g.A00(788997373);
                                    sQLiteDatabase2.replaceOrThrow("phone_address_book_snapshot", null, contentValues);
                                    AbstractC058503g.A00(1801424542);
                                } else {
                                    if (iOrdinal != 2) {
                                        throw AnonymousClass002.A05(enumC46552MFc, "Unknown change type ", AnonymousClass001.A0k());
                                    }
                                    ((AbstractC90724Lf) c46946MXn.A03.get()).get().delete("phone_address_book_snapshot", "local_contact_id=?", new String[]{String.valueOf(c46971MYq.A00)});
                                }
                            }
                            sQLiteDatabase.setTransactionSuccessful();
                            AbstractC058503g.A03(sQLiteDatabase, 1181219985);
                            C02M.A00(1325547489);
                        } catch (Throwable th) {
                            AbstractC058503g.A03(sQLiteDatabase, 946274813);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        C02M.A00(2125191484);
                        throw th2;
                    }
                }
                Preconditions.checkNotNull(uploadFriendFinderContactsResult);
                C02M.A00(1822034863);
                return uploadFriendFinderContactsResult;
            } catch (IOException e) {
                i++;
                try {
                    C18960nH.A0N("com.facebook.contacts.upload.ContactsUploadServiceHandler", "Failed to upload contact batch, (try %s of %s ), error: %s ", Integer.valueOf(i), 3, e);
                } catch (Throwable th3) {
                    C02M.A00(-1713804322);
                    throw th3;
                }
            }
        } while (i < 3);
        throw e;
    }

    public static String A01(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "PREFERENCE";
            case 1:
                return "QE_CONTACTS_UPLOAD_PROTOCOL";
            case 2:
                return "GK_ANDROID_NEW_CONTACTS_UPLOAD";
            case 3:
                return "GK_ANDROID_NEW_CONTACTS_OMNI_UPLOAD";
            case 4:
                return "GK_ANDROID_OLD_CONTACTS_MESSENGER_UPLOAD";
            case 5:
                return "OVERWRITE";
            default:
                return "DEFAULT";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02b3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0334 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x020c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x020c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0266 A[Catch: all -> 0x0547, TryCatch #1 {all -> 0x0547, blocks: (B:51:0x0171, B:52:0x017e, B:54:0x0184, B:56:0x0190, B:58:0x019e, B:59:0x01a2, B:61:0x01ab, B:62:0x01b8, B:64:0x01c5, B:65:0x01d0, B:66:0x020c, B:68:0x0214, B:70:0x021a, B:71:0x021d, B:73:0x0221, B:75:0x0228, B:78:0x022e, B:136:0x03e6, B:79:0x0233, B:81:0x023e, B:82:0x024d, B:83:0x024f, B:85:0x0261, B:94:0x02ad, B:95:0x02af, B:97:0x02b3, B:99:0x02bf, B:105:0x02cf, B:116:0x0316, B:118:0x0329, B:120:0x0334, B:122:0x0344, B:126:0x0364, B:127:0x037a, B:125:0x0356, B:184:0x053c, B:185:0x0546, B:106:0x02de, B:109:0x02fa, B:115:0x0313, B:110:0x0300, B:114:0x030e, B:113:0x030a, B:88:0x0266, B:90:0x026e, B:92:0x0276, B:134:0x03bc, B:135:0x03cb, B:130:0x0391, B:132:0x039d, B:133:0x03b0, B:172:0x0491, B:174:0x04a1, B:176:0x04b2, B:178:0x04d6, B:177:0x04c9, B:180:0x04da, B:181:0x04e5, B:137:0x03ec, B:139:0x03f3, B:141:0x03ff, B:143:0x0409, B:144:0x040e, B:146:0x0414, B:148:0x0420, B:150:0x042c, B:151:0x0431, B:153:0x0437, B:155:0x043d, B:156:0x044a, B:157:0x044e, B:159:0x0454, B:161:0x045a, B:162:0x0468, B:167:0x0476, B:168:0x047d), top: B:221:0x0171 }] */
    @Override // p000X.C4G0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public OperationResult BQf(C1NL c1nl) throws Exception {
        OperationResult operationResult;
        Long lAT1;
        Long lAT12;
        MQF mqf;
        C48091MtT c48091MtT;
        long j;
        EnumC46615MHx enumC46615MHx;
        PhonebookContact phonebookContact;
        UploadBulkContactChange uploadBulkContactChange;
        String str = c1nl.A06;
        if (C18M.A00(385).equals(str)) {
            Bundle bundle = c1nl.A00;
            boolean z = bundle.getBoolean("forceFullUploadAndTurnOffGlobalKillSwitch", false);
            String string = bundle.getString("messengerCILegalScreenSource", XplatRemoteAsset.UNKNOWN);
            if (z) {
                this.A09.A00.A06.A0A(string, "on");
            }
            MessengerNewCcuServiceHandler messengerNewCcuServiceHandler = this.A09;
            messengerNewCcuServiceHandler.A05 = false;
            messengerNewCcuServiceHandler.A02 = c1nl.A03;
            boolean z2 = bundle.getBoolean("forceFullUploadAndTurnOffGlobalKillSwitch", false);
            C57218Sj3 c57218Sj3 = messengerNewCcuServiceHandler.A00;
            c57218Sj3.A08.A01.add(messengerNewCcuServiceHandler);
            c57218Sj3.A06.A0B(z2 ? "NUX_CI" : "CCU_BACKGROUND_PING", z2);
            synchronized (messengerNewCcuServiceHandler) {
                while (!messengerNewCcuServiceHandler.A05.booleanValue()) {
                    try {
                        messengerNewCcuServiceHandler.wait();
                    } catch (InterruptedException e) {
                        ((C0NH) C272118f.A01(65727)).softReport("com.facebook.contacts.upload.MessengerNewCcuServiceHandler", "CCU Interrupted", e);
                    }
                }
            }
            return messengerNewCcuServiceHandler.A03;
        }
        if (!C18M.A00(1187).equals(str)) {
            if (C18M.A00(1186).equals(str)) {
                TriState triStateA00 = this.A0D.A00();
                String str2 = triStateA00 != TriState.UNSET ? triStateA00.asBoolean(false) ? "on" : "off" : "default";
                C57218Sj3 c57218Sj32 = this.A09.A00;
                if (c57218Sj32.A0A.A02()) {
                    c57218Sj32.A06.A08();
                } else {
                    c57218Sj32.A06.A0A(AbstractC56223RyW.A00(205), str2);
                }
            } else {
                if (!C18M.A00(336).equals(str)) {
                    throw AbstractC10760Rg.A04("Unknown operation type: ", str);
                }
                this.A09.A00.A06.A0A("user_setting", "off");
                this.A06.A00.ANY();
                this.A05.AG0();
                this.A0A.A00();
                this.A0D.A01(false);
                this.A02.Cur(AnonymousClass001.A08(AbstractC93724aA.A00(315)));
            }
            return OperationResult.A00;
        }
        ContactSurface contactSurface = ContactSurface.GROWTH_CONTACT_IMPORTER;
        if (A0K.contains(contactSurface)) {
            C0M4 c0m4 = this.A0G;
            FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m4);
            C0M4 c0m42 = this.A0E;
            C29051Hk c29051HkA0U = AbstractC44815L6u.A0U(c0m42);
            C28061Ce c28061Ce = AbstractC28041Cc.A0B;
            String strBGI = fbSharedPreferencesA0Q.BGI(c29051HkA0U.A03(c28061Ce, "contacts_upload/contacts_upload_import_id"), null);
            NDX ndx = this.A07;
            if (ndx.A04.A08("android.permission.READ_CONTACTS")) {
                Cursor cursorA00 = NDX.A00(ContactsContract.RawContactsEntity.CONTENT_URI, ndx);
                Cursor cursorA002 = NDX.A00(ContactsContract.RawContactsEntity.PROFILE_CONTENT_URI, ndx);
                try {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    if (cursorA00 != null) {
                        arrayListA0t.add(cursorA00);
                    }
                    if (cursorA002 != null) {
                        arrayListA0t.add(cursorA002);
                    }
                    MergeCursor mergeCursor = arrayListA0t.isEmpty() ? null : new MergeCursor((Cursor[]) arrayListA0t.toArray(new Cursor[arrayListA0t.size()]));
                    FbUserSession fbUserSessionA06 = C1BN.A06(C18Q.A09());
                    if (mergeCursor != null) {
                        HTL htl = ndx.A02;
                        Context contextA00 = FbInjector.A00();
                        AbstractC272018e.A0F(htl);
                        try {
                            HTL htlA0s = AbstractC36435HSq.A0s(407);
                            LZ6 lz6 = new LZ6();
                            ((ME1) lz6).A00 = htlA0s.A05(mergeCursor);
                            lz6.A01 = fbUserSessionA06;
                            lz6.A00 = contextA00;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            AbstractC272018e.A0D();
                            Cursor cursorQuery = this.A0B.A00.get().query("phone_address_book_snapshot", C47880Mpp.A01, null, null, null, null, "local_contact_id");
                            LWO lwo = new LWO(cursorQuery);
                            lwo.A01 = cursorQuery.getColumnIndex("local_contact_id");
                            lwo.A00 = cursorQuery.getColumnIndex("contact_hash");
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            try {
                                Cursor cursor = ((ME1) lz6).A00;
                                int position = cursor.getPosition();
                                cursor.moveToPosition(-1);
                                long j2 = -1;
                                int i = 0;
                                while (cursor.moveToNext()) {
                                    if (cursor.getInt(cursor.getColumnIndexOrThrow("deleted")) == 0) {
                                        long j3 = cursor.getLong(cursor.getColumnIndexOrThrow("contact_id"));
                                        if (j3 != j2) {
                                            i++;
                                            j2 = j3;
                                        }
                                    }
                                }
                                cursor.moveToPosition(position);
                                C30281Mz c30281Mz = c1nl.A03;
                                if (c30281Mz != null) {
                                    c30281Mz.A00(OperationResult.A05(ContactsUploadState.A00(0, 0, i)));
                                }
                                int i2 = 0;
                                boolean z3 = c1nl.A00.getBoolean("forceFullUploadAndTurnOffGlobalKillSwitch", false);
                                this.A0J = z3;
                                if (z3) {
                                    this.A0A.A00();
                                    this.A0D.A01(true);
                                }
                                InterfaceC50447OTc interfaceC50447OTc = this.A03;
                                InterfaceC50447OTc interfaceC50447OTc2 = this.A04;
                                Comparator comparator = this.A0I;
                                Long l = null;
                                Long l2 = null;
                                C74073aW c74073aWA02 = AbstractC29311Iu.A02(lz6);
                                C74073aW c74073aWA022 = AbstractC29311Iu.A02(lwo);
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
                                ImmutableList.Builder builder2 = ImmutableList.builder();
                                HashMap mapA0w = AnonymousClass001.A0w();
                                HashSet hashSet = new HashSet(100);
                                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                                int i3 = 0;
                                int i4 = 0;
                                while (true) {
                                    Integer num = C0RG.A0N;
                                    if (c74073aWA02.hasNext() || c74073aWA022.hasNext()) {
                                        Object next = null;
                                        if (c74073aWA02.hasNext()) {
                                            lAT1 = interfaceC50447OTc.AT1(c74073aWA02.A00());
                                            if (l != null) {
                                                Preconditions.checkState(C18O.A1T(comparator.compare(lAT1, l)), "Left iterator keys must be strictly ascending. (%s %s)", l, lAT1);
                                            }
                                        } else {
                                            lAT1 = null;
                                        }
                                        if (c74073aWA022.hasNext()) {
                                            lAT12 = interfaceC50447OTc2.AT1(c74073aWA022.A00());
                                            if (l2 != null) {
                                                Preconditions.checkState(C18O.A1T(comparator.compare(lAT12, l2)), "Right iterator keys must be strictly ascending. (%s %s)", l, lAT12);
                                            }
                                        } else {
                                            lAT12 = null;
                                        }
                                        if (c74073aWA02.hasNext() || !c74073aWA022.hasNext()) {
                                            if (!c74073aWA02.hasNext() || c74073aWA022.hasNext()) {
                                                int iCompare = comparator.compare(lAT1, lAT12);
                                                if (iCompare > 0) {
                                                    l2 = lAT12;
                                                } else {
                                                    l = lAT1;
                                                    if (iCompare >= 0) {
                                                        l2 = lAT12;
                                                        next = c74073aWA02.next();
                                                    } else {
                                                        Object next2 = c74073aWA02.next();
                                                        mqf = new MQF();
                                                        mqf.A00 = next2;
                                                        mqf.A01 = null;
                                                    }
                                                }
                                                Object next3 = c74073aWA022.next();
                                                mqf = new MQF();
                                                mqf.A00 = next;
                                                mqf.A01 = next3;
                                            } else {
                                                Object next4 = c74073aWA02.next();
                                                mqf = new MQF();
                                                mqf.A00 = next4;
                                                mqf.A01 = null;
                                            }
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        } else {
                                            Object next32 = c74073aWA022.next();
                                            mqf = new MQF();
                                            mqf.A00 = next;
                                            mqf.A01 = next32;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        }
                                    } else {
                                        num = C0RG.A0C;
                                        mqf = null;
                                    }
                                    if (num != C0RG.A0C) {
                                        Preconditions.checkNotNull(mqf);
                                        Object obj = mqf.A00;
                                        if (obj != null) {
                                            PhonebookContact phonebookContact2 = (PhonebookContact) obj;
                                            arrayListA0t2.add(phonebookContact2 == null ? "" : AbstractC93744aC.A0s(phonebookContact2));
                                        }
                                        MYf mYf = null;
                                        PhonebookContact phonebookContact3 = (PhonebookContact) mqf.A00;
                                        MYf mYf2 = (MYf) mqf.A01;
                                        if (phonebookContact3 == null) {
                                            c48091MtT = new C48091MtT();
                                            c48091MtT.A02 = EnumC46615MHx.A02;
                                            c48091MtT.A00 = mYf2.A00;
                                            c48091MtT.A01 = null;
                                        } else {
                                            if (mYf2 == null) {
                                                c48091MtT = new C48091MtT();
                                                c48091MtT.A02 = EnumC46615MHx.A01;
                                                j = Long.parseLong(phonebookContact3.A0B);
                                            } else if (AbstractC93744aC.A0s(phonebookContact3).equals(mYf2.A01)) {
                                                c48091MtT = new C48091MtT();
                                                c48091MtT.A02 = EnumC46615MHx.A03;
                                                c48091MtT.A00 = mYf2.A00;
                                                c48091MtT.A01 = phonebookContact3;
                                                c48091MtT.A03 = mYf2;
                                                enumC46615MHx = c48091MtT.A02;
                                                long j4 = c48091MtT.A00;
                                                phonebookContact = c48091MtT.A01;
                                                MYf mYf3 = c48091MtT.A03;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                if (enumC46615MHx == EnumC46615MHx.A01 && enumC46615MHx != EnumC46615MHx.A04) {
                                                    if (phonebookContact != null) {
                                                    }
                                                    if (enumC46615MHx != EnumC46615MHx.A03) {
                                                        String strValueOf = String.valueOf(j4);
                                                        if (hashSet.add(strValueOf)) {
                                                            EnumC46551MFb enumC46551MFb = enumC46615MHx.buckContactChangeType;
                                                            int iOrdinal = enumC46551MFb.ordinal();
                                                            if (iOrdinal == 0) {
                                                                uploadBulkContactChange = new UploadBulkContactChange(phonebookContact, enumC46551MFb, strValueOf, phonebookContact == null ? "" : AbstractC93744aC.A0s(phonebookContact));
                                                            } else if (iOrdinal == 1) {
                                                                builder.put(AbstractC10760Rg.A0Z(strValueOf, "D"), new UploadBulkContactChange(phonebookContact, EnumC46551MFb.DELETE, strValueOf, ((MYf) mqf.A01).A01));
                                                                uploadBulkContactChange = new UploadBulkContactChange(phonebookContact, EnumC46551MFb.ADD, strValueOf, phonebookContact == null ? "" : AbstractC93744aC.A0s(phonebookContact));
                                                            } else {
                                                                if (iOrdinal != 2) {
                                                                    throw AnonymousClass002.A05(enumC46551MFb, "Unsupported action type ", AnonymousClass001.A0k());
                                                                }
                                                                builder.put(strValueOf, new UploadBulkContactChange(phonebookContact, enumC46551MFb, strValueOf, ((MYf) mqf.A01).A01));
                                                                EnumC46552MFc enumC46552MFc = enumC46615MHx.snapshotEntryChangeType;
                                                                C46971MYq c46971MYq = new C46971MYq();
                                                                c46971MYq.A02 = enumC46552MFc;
                                                                c46971MYq.A00 = j4;
                                                                c46971MYq.A01 = mYf3;
                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                builder2.add((Object) c46971MYq);
                                                                i3++;
                                                                if (i3 < 100) {
                                                                    strBGI = A00(builder2.build(), builder.build(), strBGI).A01;
                                                                    if (c30281Mz != null) {
                                                                        c30281Mz.A00(OperationResult.A05(ContactsUploadState.A00(i2, mapA0w.size(), i)));
                                                                    }
                                                                    if (strBGI != null) {
                                                                        C48c c48cA0V = C18P.A0V(c0m4);
                                                                        c48cA0V.CkF(AbstractC44815L6u.A0U(c0m42).A03(c28061Ce, "contacts_upload/contacts_upload_import_id"), strBGI);
                                                                        c48cA0V.commit();
                                                                    } else {
                                                                        C18N.A0I(this.A0F).DBI("com.facebook.contacts.upload.ContactsUploadServiceHandler", "Null Import Id returned by server");
                                                                    }
                                                                    i4 += i3;
                                                                    builder = new ImmutableMap.Builder(4);
                                                                    builder2 = ImmutableList.builder();
                                                                    hashSet = AnonymousClass001.A0x();
                                                                    i3 = 0;
                                                                }
                                                            }
                                                            builder.put(strValueOf, uploadBulkContactChange);
                                                            EnumC46552MFc enumC46552MFc2 = enumC46615MHx.snapshotEntryChangeType;
                                                            C46971MYq c46971MYq2 = new C46971MYq();
                                                            c46971MYq2.A02 = enumC46552MFc2;
                                                            c46971MYq2.A00 = j4;
                                                            c46971MYq2.A01 = mYf3;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            builder2.add((Object) c46971MYq2);
                                                            i3++;
                                                            if (i3 < 100) {
                                                            }
                                                        } else {
                                                            continue;
                                                        }
                                                    }
                                                } else if (phonebookContact.A02.isEmpty() && phonebookContact.A07.isEmpty()) {
                                                    C51E c51e = this.A0C;
                                                    String str3 = phonebookContact.A0B;
                                                    String string2 = enumC46615MHx.toString();
                                                    C2R7 c2r7A0H = ECF.A0H("ccu_no_emails_no_phones_contact");
                                                    c2r7A0H.A0E("contact_id", str3);
                                                    c2r7A0H.A0E(ECE.A00(471), string2);
                                                    c2r7A0H.A0E("pigeon_reserved_keyword_module", "contacts_upload");
                                                    C51F.A00(AbstractC44810L6p.A09(c51e.A00)).A03(c2r7A0H);
                                                }
                                                i2++;
                                                if (enumC46615MHx != EnumC46615MHx.A03) {
                                                }
                                            } else {
                                                c48091MtT = new C48091MtT();
                                                c48091MtT.A02 = EnumC46615MHx.A04;
                                                j = mYf2.A00;
                                            }
                                            c48091MtT.A00 = j;
                                            c48091MtT.A01 = phonebookContact3;
                                            long j5 = Long.parseLong(phonebookContact3.A0B);
                                            String strA0s = AbstractC93744aC.A0s(phonebookContact3);
                                            mYf = new MYf();
                                            mYf.A00 = j5;
                                            mYf.A01 = strA0s;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        }
                                        c48091MtT.A03 = mYf;
                                        enumC46615MHx = c48091MtT.A02;
                                        long j42 = c48091MtT.A00;
                                        phonebookContact = c48091MtT.A01;
                                        MYf mYf32 = c48091MtT.A03;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        if (enumC46615MHx == EnumC46615MHx.A01) {
                                            if (phonebookContact.A02.isEmpty()) {
                                                C51E c51e2 = this.A0C;
                                                String str32 = phonebookContact.A0B;
                                                String string22 = enumC46615MHx.toString();
                                                C2R7 c2r7A0H2 = ECF.A0H("ccu_no_emails_no_phones_contact");
                                                c2r7A0H2.A0E("contact_id", str32);
                                                c2r7A0H2.A0E(ECE.A00(471), string22);
                                                c2r7A0H2.A0E("pigeon_reserved_keyword_module", "contacts_upload");
                                                C51F.A00(AbstractC44810L6p.A09(c51e2.A00)).A03(c2r7A0H2);
                                            }
                                            i2++;
                                        }
                                        if (enumC46615MHx != EnumC46615MHx.A03) {
                                        }
                                    } else {
                                        if (i3 > 0) {
                                            strBGI = A00(builder2.build(), builder.build(), strBGI).A01;
                                            if (c30281Mz != null) {
                                                c30281Mz.A00(OperationResult.A05(ContactsUploadState.A00(i2, mapA0w.size(), i)));
                                            }
                                            if (strBGI != null) {
                                                C48c c48cA0V2 = C18P.A0V(c0m4);
                                                c48cA0V2.CkF(AbstractC44815L6u.A0U(c0m42).A03(c28061Ce, "contacts_upload/contacts_upload_import_id"), strBGI);
                                                c48cA0V2.commit();
                                            } else {
                                                C18N.A0I(this.A0F).DBI("com.facebook.contacts.upload.ContactsUploadServiceHandler", "Null Import Id returned by server");
                                            }
                                            i4 += i3;
                                        }
                                        if (i4 > 0) {
                                            this.A02.Cur(AnonymousClass001.A08("com.facebook.contacts.CONTACTS_UPLOAD_DONE"));
                                        }
                                        C48c c48cA0V3 = C18P.A0V(c0m4);
                                        C28051Cd c28051CdA03 = AbstractC44815L6u.A0U(c0m42).A03(c28061Ce, "contacts_upload/last_upload_client_root_hash");
                                        Collections.sort(arrayListA0t2);
                                        c48cA0V3.CkF(c28051CdA03, C1J8.A00.A01(TextUtils.join(":", arrayListA0t2.toArray()), Charsets.UTF_8).toString());
                                        c48cA0V3.commit();
                                        UploadContactsResult uploadContactsResult = new UploadContactsResult(strBGI, ImmutableList.copyOf(mapA0w.values()));
                                        ((ME1) lz6).A00.close();
                                        lwo.close();
                                        operationResult = OperationResult.A05(uploadContactsResult);
                                    }
                                }
                            } catch (Throwable th) {
                                ((ME1) lz6).A00.close();
                                lwo.close();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            AbstractC272018e.A0D();
                            throw th2;
                        }
                    } else {
                        operationResult = new OperationResult(AnonymousClass001.A0q("Contacts content provider is unsupported"));
                    }
                } catch (Exception e2) {
                    C18960nH.A09(NDX.class, "Got Exception in getFB4AContactsUploadIterator, closing open cursors.", e2, C18N.A1Z());
                    if (cursorA00 != null) {
                        cursorA00.close();
                    }
                    if (cursorA002 == null) {
                        throw e2;
                    }
                    cursorA002.close();
                    throw e2;
                }
            }
        } else {
            operationResult = new OperationResult(AnonymousClass001.A0q(AnonymousClass001.A0Z(contactSurface, "Unsupported ContactSurface: ", AnonymousClass001.A0k())));
        }
        return OperationResult.A05(operationResult);
    }
}

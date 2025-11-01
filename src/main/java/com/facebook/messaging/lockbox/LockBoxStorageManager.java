package com.facebook.messaging.lockbox;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.messaging.lockbox.LockBoxStorageManager;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.google.android.gms.common.GoogleApiAvailability;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import p000X.AbstractC067307s;
import p000X.AbstractC11950Wl;
import p000X.AbstractC12100Xa;
import p000X.AbstractC18180ln;
import p000X.AbstractC33811co;
import p000X.AbstractC68443Aa;
import p000X.AbstractC68933Dq;
import p000X.AnonymousClass001;
import p000X.AnonymousClass062;
import p000X.AnonymousClass340;
import p000X.BT1;
import p000X.C03G;
import p000X.C069008k;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0UP;
import p000X.C0V2;
import p000X.C0V9;
import p000X.C0XT;
import p000X.C11260To;
import p000X.C12180Xi;
import p000X.C12500aA;
import p000X.C13170bP;
import p000X.C18N;
import p000X.C18O;
import p000X.C18Q;
import p000X.C22I;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C33801cn;
import p000X.C34881es;
import p000X.C34891et;
import p000X.C39P;
import p000X.C3E9;
import p000X.C3OQ;
import p000X.C48P;
import p000X.C48Y;
import p000X.C58819TdD;
import p000X.C68533Ay;
import p000X.EnumC33821cp;
import p000X.InterfaceC75803de;
import p000X.InterfaceC877846v;
import p000X.SfL;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class LockBoxStorageManager {
    public static final LockBoxStorageManager INSTANCE = new LockBoxStorageManager();
    public static C33801cn backupManager;
    public static volatile boolean blockStoreAvailable;
    public static InterfaceC877846v keyParser;
    public static C48P lockBoxEntryLogger;
    public static volatile boolean lockBoxInitializeCalled;
    public static InterfaceC75803de logger;
    public static C34881es shareKeyRetrieve;
    public static SharedPreferences sharedPreferences;

    public static final Integer A00(String str) {
        String str2;
        C24750yX.A0G(str, 0);
        for (Integer num : C0RG.A00(5)) {
            switch (num.intValue()) {
                case 1:
                    str2 = "com.facebook.katana";
                    break;
                case 2:
                    str2 = "com.facebook.wakizashi";
                    break;
                case 3:
                    str2 = "com.facebook.orca";
                    break;
                case 4:
                    str2 = "com.facebook.lite";
                    break;
                default:
                    str2 = "";
                    break;
            }
            if (str2.equals(str)) {
                return num;
            }
        }
        return null;
    }

    private final void checkIsRunningOnMainThread(String str) {
    }

    public final C22I getRecoveryCodeFromLegacyLocation(String str) {
        C22I c22iA00 = C22I.A00();
        C33801cn c33801cn = backupManager;
        if (c33801cn == null) {
            C24750yX.A0O("backupManager");
            throw C0RU.createAndThrow();
        }
        C39P c39p = C39P.A03;
        C24750yX.A0G(str, 0);
        c33801cn.A00.A02(c39p, str).A04(new C58819TdD(c22iA00, str));
        return c22iA00;
    }

    private final synchronized String getValueFromSharedPreferences(String str) {
        SharedPreferences sharedPreferences2 = sharedPreferences;
        if (sharedPreferences2 == null) {
            C24750yX.A0O("sharedPreferences");
        } else {
            if (!sharedPreferences2.contains(str)) {
                return null;
            }
            SharedPreferences sharedPreferences3 = sharedPreferences;
            if (sharedPreferences3 != null) {
                return sharedPreferences3.getString(str, "");
            }
            C24750yX.A0O("sharedPreferences");
        }
        throw C0RU.createAndThrow();
    }

    public static final synchronized void initialize(Context context) {
        C24750yX.A0G(context, 0);
        LockBoxStorageManager lockBoxStorageManager = INSTANCE;
        lockBoxInitializeCalled = true;
        if (backupManager == null) {
            GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.A00;
            C24750yX.A0C(googleApiAvailability);
            try {
                if (googleApiAvailability.A05(context, 222116045) == 0) {
                    C33801cn c33801cn = new C33801cn(new C069008k(AbstractC067307s.A00(context)));
                    C34881es c34881es = new C34881es(context, AbstractC33811co.A00);
                    sharedPreferences = context.getSharedPreferences("LockBoxStorageManager", 0);
                    lockBoxStorageManager.initialize(c33801cn, c34881es);
                }
            } catch (RuntimeException unused) {
            }
        }
    }

    public static final boolean lockBoxDeleteDeviceSecret(String str) {
        C24750yX.A0G(str, 0);
        return lockBoxDeleteSecret("DU", str);
    }

    public static final boolean lockBoxDeleteSecret(String str, String str2) throws InterruptedException {
        C24750yX.A0I(str, str2);
        C22I c22iLockBoxDeleteSecretAsync = lockBoxDeleteSecretAsync(str, str2);
        try {
            c22iLockBoxDeleteSecretAsync.A01.await();
        } catch (InterruptedException unused) {
        }
        Object obj = c22iLockBoxDeleteSecretAsync.A00;
        if (obj != null) {
            return AnonymousClass001.A1U(obj);
        }
        throw AnonymousClass001.A0O();
    }

    public static final C22I lockBoxDeleteSecretAsync(String str, String str2) {
        boolean zA0U = C24750yX.A0U(str, str2);
        C22I c22iA00 = C22I.A00();
        C03G c03g = new C03G();
        c03g.element = str2;
        Object obj = AbstractC33811co.A02.get(str2);
        if (obj != null) {
            c03g.element = obj;
        }
        if (backupManager == null) {
            c22iA00.A05(Boolean.valueOf(zA0U));
            return c22iA00;
        }
        InterfaceC75803de interfaceC75803de = logger;
        if (interfaceC75803de != null) {
            interfaceC75803de.AV3("LOCK_BOX_DELETE_SECRET_START");
        }
        INSTANCE.lockBoxGetSecretsJsonForOwnerAsync(str).A04(new C3OQ(c22iA00, str, c03g, zA0U ? 1 : 0));
        return c22iA00;
    }

    public static final String lockBoxGetDeviceSecret(String str) {
        C24750yX.A0G(str, 0);
        return lockBoxGetSecret("DU", str);
    }

    public static final String lockBoxGetLocalSecret(String str, String str2) throws InterruptedException {
        C24750yX.A0I(str, str2);
        C22I c22iLockBoxGetLocalSecretAsync = lockBoxGetLocalSecretAsync(str, str2);
        try {
            c22iLockBoxGetLocalSecretAsync.A01.await();
        } catch (InterruptedException unused) {
        }
        return (String) c22iLockBoxGetLocalSecretAsync.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C22I lockBoxGetLocalSecretAsync(final String str, final String str2) {
        int iOrdinal;
        String valueFromSharedPreferences;
        boolean zA0Q = C24750yX.A0Q(0, str, str2);
        final C22I c22iA00 = C22I.A00();
        final C03G c03g = new C03G();
        c03g.element = str2;
        Object obj = AbstractC33811co.A02.get(str2);
        if (obj != null) {
            c03g.element = obj;
        }
        if (!blockStoreAvailable && lockBoxInitializeCalled) {
            String str3 = (String) c03g.element;
            C24750yX.A0G(str3, 0);
            EnumC33821cp enumC33821cpA00 = C3E9.A00(str3);
            if (enumC33821cpA00 != null && ((iOrdinal = enumC33821cpA00.ordinal()) == zA0Q || iOrdinal == 2)) {
                String strA0c = AnonymousClass001.A0c(C3E9.A00((String) c03g.element), AbstractC33811co.A01);
                if (strA0c != null && (valueFromSharedPreferences = INSTANCE.getValueFromSharedPreferences(strA0c)) != null) {
                    c22iA00.A05(valueFromSharedPreferences);
                    return c22iA00;
                }
            }
        } else {
            if (backupManager != null) {
                INSTANCE.lockBoxGetSecretsJsonForOwnerAsync(str).A04(new C48Y() { // from class: X.3OO
                    @Override // p000X.C48Y
                    public /* bridge */ /* synthetic */ void Ct4(Object obj2) {
                        JSONObject jSONObject;
                        C68533Ay c68533Ay = (C68533Ay) obj2;
                        String strOptString = null;
                        if (c68533Ay == null || c68533Ay.A00 != null || (jSONObject = c68533Ay.A01) == null || !(((strOptString = jSONObject.optString((String) c03g.element)) == null || strOptString.length() == 0) && C24750yX.areEqual(str2, AbstractC68933Dq.A00(C0RG.A00)))) {
                            LockBoxStorageManager.INSTANCE.nullableComplete(c22iA00, strOptString);
                        } else {
                            LockBoxStorageManager.INSTANCE.getRecoveryCodeFromLegacyLocation(str).A04(new C58820TdE(c22iA00, 4));
                        }
                    }
                });
                return c22iA00;
            }
            InterfaceC75803de interfaceC75803de = logger;
            if (interfaceC75803de != null) {
                interfaceC75803de.AV3("LOCK_BOX_BACKUP_MANAGER_NOT_INITIALISED");
            }
        }
        c22iA00.A03();
        return c22iA00;
    }

    public static final String lockBoxGetRemoteSecret(String str, String str2) {
        return INSTANCE.lockBoxGetRemoteSecret(str, str2, C24750yX.A0V(str, str2));
    }

    public static final SfL lockBoxGetRemoteSecretWithSource(String str, String str2) {
        return INSTANCE.lockBoxGetRemoteSecretWithSource(str, str2, C24750yX.A0V(str, str2));
    }

    public static final synchronized Set lockBoxGetRemoteSecretsWithSource(String str, String str2) {
        return INSTANCE.lockBoxGetRemoteSecretsWithSource(str, str2, C24750yX.A0V(str, str2));
    }

    public static final String lockBoxGetSecret(String str, String str2) throws InterruptedException {
        boolean zA0U = C24750yX.A0U(str, str2);
        LockBoxStorageManager lockBoxStorageManager = INSTANCE;
        InterfaceC75803de interfaceC75803de = logger;
        if (interfaceC75803de != null) {
            interfaceC75803de.AV3("LOCK_BOX_GET_SECRET_START");
        }
        String strA0c = AnonymousClass001.A0c(str2, AbstractC33811co.A02);
        if (strA0c != null) {
            str2 = strA0c;
        }
        String strLockBoxGetLocalSecret = lockBoxGetLocalSecret(str, str2);
        if (strLockBoxGetLocalSecret != null && strLockBoxGetLocalSecret.length() > 0) {
            InterfaceC75803de interfaceC75803de2 = logger;
            if (interfaceC75803de2 != null) {
                interfaceC75803de2.AV3("LOCK_BOX_GET_SECRET_END");
            }
            return strLockBoxGetLocalSecret;
        }
        if (C3E9.A00(str2) != null) {
            return lockBoxStorageManager.lockBoxGetRemoteSecret(str, str2, zA0U);
        }
        InterfaceC75803de interfaceC75803de3 = logger;
        if (interfaceC75803de3 == null) {
            return null;
        }
        interfaceC75803de3.AV3("LOCK_BOX_GET_SECRET_END");
        return null;
    }

    public static final SfL lockBoxGetSecretWithSource(String str, String str2) throws InterruptedException {
        C24750yX.A0I(str, str2);
        C22I c22iLockBoxGetSecretWithSourceAsync = lockBoxGetSecretWithSourceAsync(str, str2);
        try {
            c22iLockBoxGetSecretWithSourceAsync.A01.await();
        } catch (InterruptedException unused) {
        }
        return (SfL) c22iLockBoxGetSecretWithSourceAsync.A00;
    }

    public static final C22I lockBoxGetSecretWithSourceAsync(String str, String str2) {
        boolean zA0V = C24750yX.A0V(str, str2);
        C22I c22iA00 = C22I.A00();
        C03G c03g = new C03G();
        c03g.element = str2;
        Object obj = AbstractC33811co.A02.get(str2);
        if (obj != null) {
            c03g.element = obj;
        }
        InterfaceC75803de interfaceC75803de = logger;
        if (interfaceC75803de != null) {
            interfaceC75803de.AV3("LOCK_BOX_GET_SECRET_START");
        }
        lockBoxGetLocalSecretAsync(str, (String) c03g.element).A04(new C3OQ(c22iA00, str, c03g, zA0V ? 1 : 0));
        return c22iA00;
    }

    private final C22I lockBoxGetSecretsJsonForOwnerAsync(String str) {
        final C22I c22iA00 = C22I.A00();
        InterfaceC75803de interfaceC75803de = logger;
        if (interfaceC75803de != null) {
            interfaceC75803de.AV3("LOCK_BOX_GET_JSON_SECRET_START");
        }
        C33801cn c33801cn = backupManager;
        if (c33801cn == null) {
            C24750yX.A0O("backupManager");
            throw C0RU.createAndThrow();
        }
        C39P c39p = C39P.A02;
        C24750yX.A0G(str, 0);
        c33801cn.A00.A02(c39p, str).A04(new C48Y() { // from class: X.3OJ
            @Override // p000X.C48Y
            public /* bridge */ /* synthetic */ void Ct4(Object obj) {
                C68533Ay toJsonResult = LockBoxStorageManager.INSTANCE.parseToJsonResult((AbstractC11950Wl) obj);
                InterfaceC75803de interfaceC75803de2 = LockBoxStorageManager.logger;
                if (interfaceC75803de2 != null) {
                    interfaceC75803de2.AV3("LOCK_BOX_GET_JSON_SECRET_END");
                }
                c22iA00.A05(toJsonResult);
            }
        });
        return c22iA00;
    }

    public static final boolean lockBoxIsAvailable() {
        return blockStoreAvailable;
    }

    public static final int lockBoxSaveDeviceSecret(String str, String str2) {
        C24750yX.A0I(str, str2);
        return lockBoxSaveSecret("DU", str, str2);
    }

    public static final int lockBoxSaveSecret(String str, String str2, String str3) throws InterruptedException {
        C24750yX.A0I(str, str2);
        C24750yX.A0G(str3, 2);
        C22I c22iLockBoxSaveSecretAsync = lockBoxSaveSecretAsync(str, str2, str3);
        try {
            c22iLockBoxSaveSecretAsync.A01.await();
        } catch (InterruptedException unused) {
        }
        Object obj = c22iLockBoxSaveSecretAsync.A00;
        if (obj != null) {
            return AnonymousClass001.A01(obj);
        }
        throw AnonymousClass001.A0O();
    }

    public static final C22I lockBoxSaveSecretAsync(final String str, final String str2, final String str3, AbstractC68443Aa abstractC68443Aa) {
        int iOrdinal;
        C24750yX.A0G(str, 0);
        C18Q.A0W(str2, str3, abstractC68443Aa);
        final C22I c22iA00 = C22I.A00();
        if (backupManager != null) {
            C48P c48p = lockBoxEntryLogger;
            if (c48p != null) {
                C34891et c34891et = (C34891et) c48p;
                C0M4 c0m4 = c34891et.A01.A00;
                UserFlowLogger userFlowLogger = (UserFlowLogger) c0m4.get();
                long j = c34891et.A00;
                C18O.A1I(userFlowLogger, "lockbox", j, false);
                ((UserFlowLogger) c0m4.get()).flowAnnotate(j, "KEY", abstractC68443Aa.A00);
            }
            InterfaceC75803de interfaceC75803de = logger;
            if (interfaceC75803de != null) {
                interfaceC75803de.AV3("LOCK_BOX_SAVE_SECRET_START");
            }
            INSTANCE.lockBoxGetSecretsJsonForOwnerAsync(str).A04(new C48Y() { // from class: X.3OP
                @Override // p000X.C48Y
                public /* bridge */ /* synthetic */ void Ct4(Object obj) throws JSONException {
                    JSONObject jSONObject;
                    C68533Ay c68533Ay = (C68533Ay) obj;
                    if (c68533Ay == null || c68533Ay.A00 != null || (jSONObject = c68533Ay.A01) == null) {
                        LockBoxStorageManager lockBoxStorageManager = LockBoxStorageManager.INSTANCE;
                        lockBoxStorageManager.markEntrySaveFailed("failed to get secrets json");
                        lockBoxStorageManager.nullableComplete(c22iA00, c68533Ay != null ? c68533Ay.A00 : null);
                        return;
                    }
                    try {
                        String str4 = str2;
                        String strA0c = AnonymousClass001.A0c(str4, AbstractC33811co.A02);
                        if (strA0c != null) {
                            str4 = strA0c;
                        }
                        jSONObject.putOpt(str4, str3);
                        String strA03 = C24750yX.A03(jSONObject);
                        C672632x c672632x = new C672632x();
                        c672632x.A00 = strA03;
                        InterfaceC75803de interfaceC75803de2 = LockBoxStorageManager.logger;
                        if (interfaceC75803de2 != null) {
                            interfaceC75803de2.AV3("LOCK_BOX_BACKUP_BLOCK_STORE_START");
                        }
                        C33801cn c33801cn = LockBoxStorageManager.backupManager;
                        if (c33801cn == null) {
                            C24750yX.A0O("backupManager");
                            throw C0RU.createAndThrow();
                        }
                        c33801cn.A00.A01(c672632x, C39P.A02, str).A04(new C58820TdE(c22iA00, 5));
                    } catch (JSONException unused) {
                        LockBoxStorageManager.INSTANCE.markEntrySaveFailed("LockBoxCodeBlockStoreJSONError");
                        c22iA00.A05(7);
                    }
                }
            });
            return c22iA00;
        }
        if (!lockBoxInitializeCalled || blockStoreAvailable) {
            c22iA00.A05(5);
            return c22iA00;
        }
        c22iA00.A05(6);
        EnumC33821cp enumC33821cpA00 = C3E9.A00(str2);
        if (enumC33821cpA00 != null && ((iOrdinal = enumC33821cpA00.ordinal()) == 1 || iOrdinal == 2)) {
            String strA0c = AnonymousClass001.A0c(C3E9.A00(str2), AbstractC33811co.A01);
            if (strA0c != null) {
                INSTANCE.storeEntryIntoSharedPreferences(strA0c, str3);
                return c22iA00;
            }
        }
        return c22iA00;
    }

    public final void markEntrySaveFailed(String str) {
        C48P c48p = lockBoxEntryLogger;
        if (c48p != null) {
            C34891et c34891et = (C34891et) c48p;
            C24750yX.A0G(str, 0);
            ((UserFlowLogger) C273418w.A0D(c34891et.A01)).flowEndFail(c34891et.A00, str, null);
        }
        InterfaceC75803de interfaceC75803de = logger;
        if (interfaceC75803de != null) {
            interfaceC75803de.AV3("LOCK_BOX_SAVE_SECRET_END");
        }
    }

    public final void markEntrySaveSuccess() {
        InterfaceC75803de interfaceC75803de = logger;
        if (interfaceC75803de != null) {
            interfaceC75803de.AV3("LOCK_BOX_SAVE_SECRET_END");
        }
        C48P c48p = lockBoxEntryLogger;
        if (c48p != null) {
            C34891et c34891et = (C34891et) c48p;
            ((UserFlowLogger) C273418w.A0D(c34891et.A01)).flowEndSuccess(c34891et.A00);
        }
    }

    public final void moveRecoveryCodeFromLegacyToLockBox(final String str, String str2) {
        lockBoxSaveSecretAsync(str, AbstractC68933Dq.A00(C0RG.A00), str2).A04(new C48Y() { // from class: X.3OK
            @Override // p000X.C48Y
            public /* bridge */ /* synthetic */ void Ct4(Object obj) {
                Number number = (Number) obj;
                if (number == null || number.intValue() != 1) {
                    return;
                }
                C33801cn c33801cn = LockBoxStorageManager.backupManager;
                if (c33801cn == null) {
                    C24750yX.A0O("backupManager");
                    throw C0RU.createAndThrow();
                }
                c33801cn.A00(C39P.A03, str);
            }
        });
    }

    public final void nullableComplete(C22I c22i, Object obj) {
        if (obj == null) {
            c22i.A03();
        } else {
            c22i.A05(obj);
        }
    }

    public final int parseBackupManagerResultToLockboxResult(C0V2 c0v2) {
        if (c0v2 instanceof C11260To) {
            return 1;
        }
        if (c0v2 instanceof C0UP) {
            return parseBlockStoreError(((C0UP) c0v2).A00);
        }
        return 0;
    }

    private final int parseBlockStoreError(Exception exc) {
        if (exc instanceof C12500aA) {
            return 8;
        }
        if (exc instanceof C13170bP) {
            return 10;
        }
        if (exc instanceof C0XT) {
            return 12;
        }
        return exc instanceof C12180Xi ? 11 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C68533Ay parseToJsonResult(AbstractC11950Wl abstractC11950Wl) {
        C68533Ay c68533Ay;
        if (abstractC11950Wl instanceof C0V9) {
            byte[] bArr = ((C0V9) abstractC11950Wl).A00;
            C24750yX.A0G(bArr, 0);
            List listA0w = C18O.A0w(new String(bArr, AnonymousClass062.A05), ";", 0);
            if (listA0w.size() == 2) {
                String strA0w = C18N.A0w(listA0w, 1);
                C24750yX.A0G(strA0w, 1);
                try {
                    JSONObject jSONObjectA18 = C18N.A18(strA0w);
                    c68533Ay = new C68533Ay();
                    c68533Ay.A01 = jSONObjectA18;
                    c68533Ay.A00 = null;
                } catch (JSONException unused) {
                    C68533Ay c68533Ay2 = new C68533Ay();
                    c68533Ay2.A01 = null;
                    c68533Ay2.A00 = 7;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c68533Ay2;
                }
            } else {
                InterfaceC75803de interfaceC75803de = logger;
                if (interfaceC75803de != null) {
                    interfaceC75803de.AV3("LOCK_BOX_GET_JSON_SECRET_NONE");
                }
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                c68533Ay = new C68533Ay();
                c68533Ay.A01 = jSONObjectA15;
                c68533Ay.A00 = null;
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c68533Ay;
    }

    public final SfL parseToLockBoxResult(String str, String str2, String str3) {
        if (str == null || str.length() <= 0) {
            if (C3E9.A00(str2) != null) {
                return lockBoxGetRemoteSecretWithSource(str3, str2, false);
            }
            InterfaceC75803de interfaceC75803de = logger;
            if (interfaceC75803de == null) {
                return null;
            }
            interfaceC75803de.AV3("LOCK_BOX_GET_SECRET_END");
            return null;
        }
        InterfaceC75803de interfaceC75803de2 = logger;
        if (interfaceC75803de2 != null) {
            interfaceC75803de2.AV3("LOCK_BOX_GET_SECRET_END");
        }
        Integer num = C0RG.A00;
        C24750yX.A0G(num, 2);
        SfL sfL = new SfL();
        sfL.A01 = str;
        sfL.A00 = num;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sfL;
    }

    public static final void setEntryLogger(C48P c48p, InterfaceC877846v interfaceC877846v) {
        C24750yX.A0G(c48p, 0);
        C24750yX.A0G(interfaceC877846v, 1);
        lockBoxEntryLogger = c48p;
        keyParser = interfaceC877846v;
    }

    private final synchronized void storeEntryIntoSharedPreferences(String str, String str2) {
        SharedPreferences sharedPreferences2 = sharedPreferences;
        if (sharedPreferences2 == null) {
            C24750yX.A0O("sharedPreferences");
            throw C0RU.createAndThrow();
        }
        SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
        C24750yX.A0C(editorEdit);
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public final void setLockBoxLogger(InterfaceC75803de interfaceC75803de) {
        logger = interfaceC75803de;
    }

    private final String lockBoxGetRemoteSecret(String str, String str2, boolean z) {
        String strA0c;
        if (z && (strA0c = AnonymousClass001.A0c(str2, AbstractC33811co.A02)) != null) {
            str2 = strA0c;
        }
        String str3 = null;
        if (C3E9.A00(str2) != null) {
            InterfaceC75803de interfaceC75803de = logger;
            if (interfaceC75803de != null) {
                interfaceC75803de.AV3("LOCK_BOX_GET_REMOTE_SECRET_START");
            }
            C34881es c34881es = shareKeyRetrieve;
            if (c34881es == null) {
                C24750yX.A0O("shareKeyRetrieve");
                throw C0RU.createAndThrow();
            }
            BT1 bt1 = (BT1) AbstractC12100Xa.A0O(c34881es.A00(str, str2));
            if (bt1 != null) {
                str3 = bt1.A01;
            }
            InterfaceC75803de interfaceC75803de2 = logger;
            if (interfaceC75803de2 != null) {
                interfaceC75803de2.AV3("LOCK_BOX_GET_REMOTE_SECRET_END");
            }
            InterfaceC75803de interfaceC75803de3 = logger;
            if (interfaceC75803de3 != null) {
                interfaceC75803de3.AV3("LOCK_BOX_GET_SECRET_END");
            }
        }
        return str3;
    }

    private final SfL lockBoxGetRemoteSecretWithSource(String str, String str2, boolean z) {
        Integer numA00;
        String strA0c;
        if (z && (strA0c = AnonymousClass001.A0c(str2, AbstractC33811co.A02)) != null) {
            str2 = strA0c;
        }
        if (backupManager != null && blockStoreAvailable) {
            if (C3E9.A00(str2) != null) {
                InterfaceC75803de interfaceC75803de = logger;
                if (interfaceC75803de != null) {
                    interfaceC75803de.AV3("LOCK_BOX_GET_REMOTE_SECRET_START");
                }
                C34881es c34881es = shareKeyRetrieve;
                if (c34881es == null) {
                    C24750yX.A0O("shareKeyRetrieve");
                    throw C0RU.createAndThrow();
                }
                BT1 bt1 = (BT1) AbstractC12100Xa.A0O(c34881es.A00(str, str2));
                InterfaceC75803de interfaceC75803de2 = logger;
                if (interfaceC75803de2 != null) {
                    interfaceC75803de2.AV3("LOCK_BOX_GET_REMOTE_SECRET_END");
                }
                if (bt1 != null) {
                    String str3 = bt1.A01;
                    if (str3.length() > 0 && (numA00 = A00(bt1.A00)) != null) {
                        InterfaceC75803de interfaceC75803de3 = logger;
                        if (interfaceC75803de3 != null) {
                            interfaceC75803de3.AV3("LOCK_BOX_GET_SECRET_END");
                        }
                        SfL sfL = new SfL();
                        sfL.A01 = str3;
                        sfL.A00 = numA00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return sfL;
                    }
                }
            }
        } else {
            InterfaceC75803de interfaceC75803de4 = logger;
            if (interfaceC75803de4 != null) {
                interfaceC75803de4.AV3("LOCK_BOX_BACKUP_MANAGER_NOT_INITIALISED");
            }
        }
        return null;
    }

    private final Set lockBoxGetRemoteSecretsWithSource(String str, String str2, boolean z) {
        InterfaceC75803de interfaceC75803de;
        String str3;
        Integer numA00;
        String strA0c;
        if (z && (strA0c = AnonymousClass001.A0c(str2, AbstractC33811co.A02)) != null) {
            str2 = strA0c;
        }
        LinkedHashSet linkedHashSet = null;
        if (backupManager != null && blockStoreAvailable) {
            if (C3E9.A00(str2) != null) {
                InterfaceC75803de interfaceC75803de2 = logger;
                if (interfaceC75803de2 != null) {
                    interfaceC75803de2.AV3("LOCK_BOX_GET_REMOTE_SECRET_START");
                }
                linkedHashSet = new LinkedHashSet();
                C34881es c34881es = shareKeyRetrieve;
                if (c34881es == null) {
                    C24750yX.A0O("shareKeyRetrieve");
                    throw C0RU.createAndThrow();
                }
                LinkedHashSet<BT1> linkedHashSetA00 = c34881es.A00(str, str2);
                InterfaceC75803de interfaceC75803de3 = logger;
                if (interfaceC75803de3 != null) {
                    interfaceC75803de3.AV3("LOCK_BOX_GET_REMOTE_SECRET_END");
                }
                for (BT1 bt1 : linkedHashSetA00) {
                    if (bt1 != null) {
                        String str4 = bt1.A01;
                        if (str4.length() > 0 && (numA00 = A00(bt1.A00)) != null) {
                            SfL sfL = new SfL();
                            sfL.A01 = str4;
                            sfL.A00 = numA00;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            linkedHashSet.add(sfL);
                        }
                    }
                }
                interfaceC75803de = logger;
                if (interfaceC75803de != null) {
                    str3 = "LOCK_BOX_GET_SECRET_END";
                    interfaceC75803de.AV3(str3);
                }
            }
        } else {
            interfaceC75803de = logger;
            if (interfaceC75803de != null) {
                str3 = "LOCK_BOX_BACKUP_MANAGER_NOT_INITIALISED";
                interfaceC75803de.AV3(str3);
            }
        }
        return linkedHashSet;
    }

    public static final C22I lockBoxSaveSecretAsync(String str, String str2, String str3) {
        AbstractC68443Aa anonymousClass340;
        C24750yX.A0I(str, str2);
        C24750yX.A0G(str3, 2);
        if (keyParser != null) {
            if (AbstractC18180ln.A0h(str, 10) != null) {
                anonymousClass340 = new AbstractC68443Aa() { // from class: X.344
                    {
                        this.A00 = "UserID";
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                };
            } else if (str.equals("DU")) {
                anonymousClass340 = new AbstractC68443Aa() { // from class: X.341
                    {
                        this.A00 = "DeviceUserId";
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    }
                };
            } else {
                anonymousClass340 = new AnonymousClass340();
                anonymousClass340.A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        } else {
            anonymousClass340 = new AbstractC68443Aa() { // from class: X.342
                {
                    this.A00 = "NotEligible";
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
            };
        }
        return lockBoxSaveSecretAsync(str, str2, str3, anonymousClass340);
    }

    public final void initialize(C33801cn c33801cn, C34881es c34881es) {
        C24750yX.A0G(c33801cn, 0);
        C24750yX.A0G(c34881es, 1);
        backupManager = c33801cn;
        shareKeyRetrieve = c34881es;
        blockStoreAvailable = true;
        lockBoxInitializeCalled = true;
    }
}

package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Process;
import android.util.Base64;
import com.facebook.common.dextricks.DexStore;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* renamed from: X.04y */
/* loaded from: classes.dex */
public final class C061704y {
    public final long A00;
    public final C061504w A01;
    public final C061804z A02;
    public final ArrayList A03;
    public final ArrayList A04;
    public final ArrayList A05;

    public void A03(Context context, C0n7 c0n7) throws C0FX {
        C0H7 c0h7;
        C0H6 c0h6 = C0H6.A03;
        if (c0h6 == null) {
            synchronized (C0H6.class) {
                c0h6 = C0H6.A03;
                if (c0h6 == null) {
                    c0h6 = new C0H6(context);
                    C0H6.A03 = c0h6;
                }
            }
        }
        int i = c0n7.A00;
        if (Process.myUid() == i) {
            AtomicReference atomicReference = c0h6.A02;
            c0h7 = (C0H7) atomicReference.get();
            if (c0h7 == null) {
                c0h7 = new C0H7(C0H5.A01(c0h6.A00, i, false), c0h6.A01.getAndIncrement());
                atomicReference.set(c0h7);
            }
        } else {
            c0h7 = new C0H7(C0H5.A01(c0h6.A00, i, false), c0h6.A01.getAndIncrement());
        }
        A01(context, null, c0h7.A00, this);
    }

    public static void A00(Context context, Intent intent, AnonymousClass119 anonymousClass119, C061704y c061704y) throws C0FX {
        long j = c061704y.A00;
        long j2 = 16 & j;
        int i = DexStore.DAYS_TO_MS_FACTOR;
        if (j2 != 0) {
            i = Integer.MAX_VALUE;
        }
        A01(context, anonymousClass119, C0H4.A01(context, intent, anonymousClass119, i, j), c061704y);
    }

    /* JADX WARN: Removed duplicated region for block: B:189:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(Context context, AnonymousClass119 anonymousClass119, C0H5 c0h5, C061704y c061704y) throws C0FX {
        boolean z;
        C18410mC c18410mCA00;
        if (c0h5 == null) {
            throw new SecurityException("Invalid Caller Identity (null)");
        }
        ArrayList arrayList = c061704y.A04;
        if (!arrayList.isEmpty() && !arrayList.contains(c0h5.A01)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Missing required Caller Domains ");
            sbA0k.append(arrayList);
            throw AnonymousClass001.A0V(AnonymousClass001.A0Z(c0h5, " from caller ", sbA0k));
        }
        if ((1 & c061704y.A00) == 0 || !context.getPackageName().equals(c0h5.A05())) {
            C0H6 c0h6 = C0H6.A03;
            if (c0h6 == null) {
                synchronized (C0H6.class) {
                    c0h6 = C0H6.A03;
                    if (c0h6 == null) {
                        c0h6 = new C0H6(context);
                        C0H6.A03 = c0h6;
                    }
                }
            }
            String packageName = context.getPackageName();
            Context context2 = c0h6.A00;
            context2.getPackageName();
            AtomicReference atomicReference = c0h6.A02;
            C0H7 c0h7 = (C0H7) atomicReference.get();
            if (c0h7 == null) {
                c0h7 = new C0H7(C0H5.A02(context2, packageName, false), c0h6.A01.getAndIncrement());
                atomicReference.set(c0h7);
            }
            C061204t c061204tA04 = c0h7.A00.A04();
            Set set = C0Cj.A0e;
            if (c061204tA04 != null) {
                z = set.contains(c061204tA04);
            }
            if (C260713r.A00().A03) {
                c061704y.A02(c0h5, z);
            } else {
                C061504w c061504w = c061704y.A01;
                if (c061504w != null && !c061504w.A04(c0h5, z)) {
                    if (!C260713r.A00().A01) {
                        StringBuilder sbA0k2 = AnonymousClass001.A0k();
                        sbA0k2.append("Caller Identity '");
                        sbA0k2.append(c0h5);
                        throw AnonymousClass001.A0V(AnonymousClass001.A0e("' is not trusted", sbA0k2));
                    }
                    List list = c0h5.A04;
                    if (list.isEmpty()) {
                        throw AnonymousClass001.A0P("Null signature");
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (new C061804z(c061704y.A02, ((Signature) it.next()).toByteArray()).A01()) {
                        }
                    }
                    StringBuilder sbA0k3 = AnonymousClass001.A0k();
                    sbA0k3.append("Caller Identity '");
                    sbA0k3.append(c0h5);
                    throw AnonymousClass001.A0V(AnonymousClass001.A0e("' is not trusted", sbA0k3));
                }
            }
            ArrayList arrayList2 = c061704y.A05;
            if (!arrayList2.isEmpty()) {
                if (anonymousClass119 != null) {
                    c18410mCA00 = C18410mC.A00(context, anonymousClass119);
                } else {
                    synchronized (C18410mC.class) {
                        c18410mCA00 = C18410mC.A00(context, new AnonymousClass154());
                    }
                }
                if (arrayList2.size() != 1) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it2);
                        try {
                            c18410mCA00.A01(context, c0h5, strA0h);
                        } catch (C0FW e) {
                            c18410mCA00.A00.CqP("FbPermission", AbstractC10760Rg.A12("FBPermission '", strA0h, "' was not granted to package '", c0h5.A05(), "'"), e);
                        }
                    }
                    StringBuilder sbA0k4 = AnonymousClass001.A0k();
                    sbA0k4.append("Missing at least one required FBPermission (of multiple defined) ");
                    sbA0k4.append(arrayList2);
                    throw AnonymousClass001.A0V(AnonymousClass001.A0Z(c0h5, " from caller ", sbA0k4));
                }
                String str = (String) arrayList2.get(0);
                try {
                    c18410mCA00.A01(context, c0h5, str);
                } catch (C0FW e2) {
                    StringBuilder sbA0k5 = AnonymousClass001.A0k();
                    sbA0k5.append("Missing or unable to evaluate FbPermission '");
                    sbA0k5.append(str);
                    throw new SecurityException(AnonymousClass001.A0Z(c0h5, "' from caller ", sbA0k5), e2);
                }
            }
            ArrayList arrayList3 = c061704y.A03;
            if (!arrayList3.isEmpty()) {
                try {
                    String[] strArrA04 = AbstractC08370Ex.A04(context, c0h5.A00);
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    for (String str2 : strArrA04) {
                        try {
                            C24750yX.A0G(str2, 1);
                            PackageInfo packageInfo = AbstractC08370Ex.A02(context, str2, 4096).A01;
                            String[] strArr = packageInfo.requestedPermissions;
                            int[] iArr = packageInfo.requestedPermissionsFlags;
                            if (strArr == null || iArr == null) {
                                throw AnonymousClass001.A0V(AbstractC10760Rg.A0k("Invalid PackageInfo for ", str2, ". Null requestedPermissions or requestedPermissionsFlags returned"));
                            }
                            int length = strArr.length;
                            if (length != iArr.length) {
                                throw AnonymousClass001.A0V(AbstractC10760Rg.A0k("Invalid PackageInfo for ", str2, ". Unequal requestedPermissions and requestedPermissionsFlags lengths."));
                            }
                            for (int i = 0; i < length; i++) {
                                if ((iArr[i] & 2) != 0) {
                                    hashSetA0x.add(strArr[i]);
                                }
                            }
                        } catch (PackageManager.NameNotFoundException e3) {
                            throw new C16850jD(e3);
                        }
                    }
                    Iterator it3 = arrayList3.iterator();
                    while (it3.hasNext()) {
                        if (hashSetA0x.contains(it3.next())) {
                        }
                    }
                    StringBuilder sbA0k6 = AnonymousClass001.A0k();
                    sbA0k6.append("Caller ");
                    sbA0k6.append(c0h5);
                    throw AnonymousClass001.A0V(AnonymousClass001.A0Z(arrayList3, " has none of these permissions granted ", sbA0k6));
                } catch (PackageManager.NameNotFoundException e4) {
                    throw new C16850jD(e4);
                }
            }
            if (arrayList2.isEmpty() && c061704y.A01 == null && arrayList3.isEmpty()) {
                throw AnonymousClass001.A0V("Calling app is not the same package, and no other identity checks were performed.");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x0101 A[Catch: 0FX -> 0x0178, TryCatch #1 {0FX -> 0x0178, blocks: (B:112:0x0098, B:114:0x00b4, B:117:0x00bf, B:120:0x00cb, B:124:0x00d7, B:125:0x00d8, B:127:0x00e0, B:128:0x00ea, B:133:0x00f8, B:159:0x0177, B:134:0x00fb, B:136:0x0101, B:138:0x0105, B:140:0x010b, B:150:0x0135, B:151:0x013e, B:153:0x0144, B:156:0x016a, B:157:0x0171, B:143:0x011a, B:144:0x011e, B:146:0x0124, B:155:0x015c), top: B:166:0x0098 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x015c A[Catch: 0FX -> 0x0178, TryCatch #1 {0FX -> 0x0178, blocks: (B:112:0x0098, B:114:0x00b4, B:117:0x00bf, B:120:0x00cb, B:124:0x00d7, B:125:0x00d8, B:127:0x00e0, B:128:0x00ea, B:133:0x00f8, B:159:0x0177, B:134:0x00fb, B:136:0x0101, B:138:0x0105, B:140:0x010b, B:150:0x0135, B:151:0x013e, B:153:0x0144, B:156:0x016a, B:157:0x0171, B:143:0x011a, B:144:0x011e, B:146:0x0124, B:155:0x015c), top: B:166:0x0098 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A02(C0H5 c0h5, boolean z) throws C0FX {
        Map linkedHashMap;
        C0FX th;
        C15S c15s;
        C061504w c061504w = this.A01;
        if (c061504w != null) {
            ArrayList arrayList = this.A04;
            HashSet hashSetA0x = AnonymousClass001.A0x();
            Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(arrayList));
            Set set = c061504w.A01;
            if (set != null) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    hashSetA0x.add(new C19280no(null, Collections.singletonList(new C19330nt(Base64.decode(((C061204t) it.next()).sha256Hash, 11), true)), setUnmodifiableSet, false));
                }
            }
            Map map = c061504w.A00;
            if (map != null) {
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    C061204t c061204t = (C061204t) entryA13.getKey();
                    Iterator it2 = ((Set) entryA13.getValue()).iterator();
                    while (it2.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it2);
                        if (strA0h.equals("*|all_packages|*")) {
                            strA0h = null;
                        }
                        hashSetA0x.add(new C19280no(strA0h, Collections.singletonList(new C19330nt(Base64.decode(c061204t.sha256Hash, 11), true)), setUnmodifiableSet, false));
                    }
                }
            }
            Set setUnmodifiableSet2 = Collections.unmodifiableSet(hashSetA0x);
            try {
                C0K4 c0k4A00 = AnonymousClass016.A00(C0RG.A0C, C19150na.A00);
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                C19280no[] c19280noArr = (C19280no[]) setUnmodifiableSet2.toArray(new C19280no[0]);
                C24750yX.A0G(c19280noArr, 0);
                for (C19280no c19280no : c19280noArr) {
                    linkedHashSet.add(c19280no);
                }
                boolean z2 = z;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                if (linkedHashSet.isEmpty()) {
                    if (arrayListA0t.isEmpty()) {
                    }
                    th.appIdentity = c0h5;
                    th.trustBoundaryResults = linkedHashMap;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    synchronized (C260813s.class) {
                        try {
                            c15s = C260813s.A00;
                            if (c15s == null) {
                                c15s = new C15S();
                                C260813s.A00 = c15s;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    Set setDI2 = c15s.A00.DI2(linkedHashSet);
                    if (z2) {
                        setDI2 = ((AnonymousClass157) c0k4A00.getValue()).DI2(setDI2);
                    }
                    C19220nh c19220nh = new C19220nh();
                    c19220nh.A00 = setDI2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA0t.add(c19220nh);
                    if (arrayListA0t.isEmpty()) {
                        if (!(arrayListA0t instanceof Collection) || !arrayListA0t.isEmpty()) {
                            Iterator it3 = arrayListA0t.iterator();
                            while (it3.hasNext()) {
                                if (((C19220nh) it3.next()).A00(c0h5).A01) {
                                    return;
                                }
                            }
                        }
                        int iA00 = C03S.A00(AnonymousClass177.A1Q(arrayListA0t, 10));
                        if (iA00 < 16) {
                            iA00 = 16;
                        }
                        linkedHashMap = new LinkedHashMap(iA00);
                        Iterator it4 = arrayListA0t.iterator();
                        while (it4.hasNext()) {
                            C19220nh c19220nh2 = (C19220nh) it4.next();
                            linkedHashMap.put(new C08O(c19220nh2.getClass()), c19220nh2.A00(c0h5));
                        }
                        th = new C0FX("");
                    } else {
                        linkedHashMap = C08540Fu.A00;
                        C24750yX.A0G(linkedHashMap, 3);
                        th = new C0FX("No trust boundaries defined");
                    }
                    th.appIdentity = c0h5;
                    th.trustBoundaryResults = linkedHashMap;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                throw th;
            } catch (C0FX e) {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("[TrustBoundary] Caller Identity '");
                sbA0k.append(c0h5);
                throw new SecurityException(AnonymousClass001.A0e("' is not trusted", sbA0k), e);
            }
        }
    }

    public C061704y(C061604x c061604x) {
        C061504w c061504w = c061604x.A01;
        this.A01 = c061504w;
        this.A04 = c061604x.A03;
        ArrayList arrayList = c061604x.A04;
        this.A05 = arrayList;
        ArrayList arrayList2 = c061604x.A02;
        this.A03 = arrayList2;
        this.A00 = c061604x.A00;
        byte[] bytes = "-----BEGIN CERTIFICATE-----\nMIIHSjCCBTKgAwIBAgIUMqu0GPj0dxaS3wM0PbRvSju84pAwDQYJKoZIhvcNAQEL\nBQAwgYkxMjAwBgNVBAMMKU1ldGEgQW5kcm9pZCBDb2RlIFNpZ25pbmcgUm9vdCBD\nQSAyMDI0LTExMQswCQYDVQQGEwJVUzETMBEGA1UECAwKQ2FsaWZvcm5pYTETMBEG\nA1UEBwwKTWVubG8gUGFyazEcMBoGA1UECgwTTWV0YSBQbGF0Zm9ybXMgSW5jLjAg\nFw0yNDEyMDIxODAxMzNaGA8yMDY0MTIwMjE4MDEzM1owgZExOjA4BgNVBAMMMU1l\ndGEgQW5kcm9pZCBDb2RlIFNpZ25pbmcgSW50ZXJtZWRpYXRlIENBIDIwMjQtMTEx\nCzAJBgNVBAYTAlVTMRMwEQYDVQQIDApDYWxpZm9ybmlhMRMwEQYDVQQHDApNZW5s\nbyBQYXJrMRwwGgYDVQQKDBNNZXRhIFBsYXRmb3JtcyBJbmMuMIICIjANBgkqhkiG\n9w0BAQEFAAOCAg8AMIICCgKCAgEAxDUbQ06fnMfu8zdp7w9jGBVn21iJo7Ijy6IF\nfK5oW6LFcUkpDhwnXarI3aBgmGzpYHyT6EyfPJlGIP3IyHiC5jT2FdqeLobHgvM1\nirnpPZ1QtBZVqDA7kvIIaUKKZI5bjF8mmu+UNRd6Kpf80bK5b9JWo/tOaSjXcYp+\nssvW85dkJOKI3h25wv2UOP8FrjBqaa5uBWEjL4ZPGIK34DLa9wyHar8t6KJtZyyA\n5llzRHhItZtCrSzPt1oSQVyz7vJP3I6/k4h4/jHJYbNgv46X9xXnSrpS3hg6pz2u\nnE7ROHu4YlDPumN8tUANY70KH1iQAeqElMS+FAk10zozPXgWePVNaiiXMlHqtn5R\npxEjG2FKlnmk1Tts3IsOqwjSh3LDrR6UgeK+/ohrJo9syF+DtadiIw3+JitJCULU\nwpzBgvTaZhuHAJQjIHdj7suF2pJb7z+4BRHFQSe1D6V8ASsteA44yRZ7HmluyQrH\nPnFVLqpi6WrKQd0K5QBvzEXAyngK4enrrueJRLTI0iFLmpHlTzZz4PnMj97wk937\nmy9hEE1bpJ23Iq/7X0pd96a5A4ok1v6g+tIq4LOJw4vlnGkyicO0qiG9oCY73RlY\nG6Kqe7Ixrz5VyW1eqzXS+OYziM9/WrxSeX0yChg1Du6CZ7XkZ8f2z36qdyo9FJbe\nr9i/Yo8CAwEAAaOCAZwwggGYMB0GA1UdDgQWBBTXkJNftGsrt70jjbM/ncije5sq\nSTCByQYDVR0jBIHBMIG+gBS9vFtEtoGitdmo9Cr084l+As58QqGBj6SBjDCBiTEy\nMDAGA1UEAwwpTWV0YSBBbmRyb2lkIENvZGUgU2lnbmluZyBSb290IENBIDIwMjQt\nMTExCzAJBgNVBAYTAlVTMRMwEQYDVQQIDApDYWxpZm9ybmlhMRMwEQYDVQQHDApN\nZW5sbyBQYXJrMRwwGgYDVQQKDBNNZXRhIFBsYXRmb3JtcyBJbmMughQMyntiA/pg\nhnto9rUVTt9k4besvzAOBgNVHQ8BAf8EBAMCAYYwEgYDVR0TAQH/BAgwBgEB/wIB\nADBJBgNVHR8EQjBAMD6gPKA6hjhodHRwczovL21ldGEucHVibGlja2V5aW5mcmEu\nY29tL2FybC9hbmRyb2lkX2NvZGVfc2lnbmluZzAgBggrBgEFBQcBAQQUMBIwEAYI\nKwYBBQUHMAGGBE5vbmUwGgYJYIZIAYb4QgENBA0WC09uY2FsbDogcGtpMA0GCSqG\nSIb3DQEBCwUAA4ICAQAEnZoUr6uKpGcKlX+frBA53aCA+GjAEucTTSOFgicekm45\ntLRBbTPlU99zUZ7TDLuYIHv2ntZwsuWcSsYSrtlN1t77Bs5cBvjlwNoICfSC/F9S\nQzm7l7KrOvloBSnU/svT012H3Wn+fd0vVrMZD916KNnZLR0zC68L6gs6OREJdUQW\nDUgX5ZGbTkuB9thqKvC0kGjoJbimh7GE19zZq7ODjaI9bfeM3fnEZMM2fllAG0iA\nJld80Cyfkfj911d8pnxqzIVxJBuPM5jEvuC6dci8brZVhWKNvhvo3xWMyyTb2Uv/\noFbQ53VugsmMdz8i1Dn2HIspm6tQtLp2RYMWu5mdrEsevJ8NbrteCZliVo2BarTk\nn8N1kc9Ntz5J+fkQDWvpa/KQ+Z5SmbLNwIKW0KjJZQoEAwuudLQr8PLEsOw0Q6Xt\n0LDyhShpa6jqn2DaY/0vFpIovf1zmICzpWEu4bfm3IfEAk1Smjr3BAAl8t39YNSa\nN56MKmvE57JzUjvjvwzYRfJlVrRbkTJMihgTQL7yA6WiMyjWPAmf9k91pbf1lBNN\nLsWNCz36o+GHzAeZLcFUYBCx3BJ9Ip1sLLDcjs6dblT5dfAv/PDAMaWKOJv4byBU\ncuxYRJR0qEUppn7J1RU4cKvvr7Gka62yFThiPTnbesFI4LQpZjxQCn8XD0Llfg==\n-----END CERTIFICATE-----\n".getBytes();
        C24750yX.A0G(bytes, 1);
        C061804z c061804z = new C061804z(null, bytes);
        c061804z.A00 = null;
        this.A02 = c061804z;
        if (c061504w == null && arrayList.isEmpty() && arrayList2.isEmpty() && (1 & this.A00) == 0) {
            throw AnonymousClass001.A0L("TrustedCaller needs to be configured with at least 1 security check");
        }
    }

    public boolean A04(Context context, Intent intent, AnonymousClass119 anonymousClass119) throws C0FX {
        try {
            A00(context, intent, anonymousClass119, this);
            return true;
        } catch (SecurityException e) {
            if (anonymousClass119 == null) {
                return false;
            }
            String message = e.getMessage();
            if (message == null) {
                message = "Cannot trust caller";
            }
            anonymousClass119.CqP("TrustedCaller", message, e.getCause());
            return false;
        }
    }
}

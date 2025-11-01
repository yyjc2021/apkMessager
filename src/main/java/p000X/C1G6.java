package p000X;

import android.app.PendingIntent;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.1G6 */
/* loaded from: classes2.dex */
public final class C1G6 {
    public C1G5 A00;
    public final Context A01;
    public final C28711Fx A02;
    public final C28601Fl A03;
    public final C28601Fl A04;
    public final C1G7 A05;
    public final C1Fy A06;

    public C1G6(Context context, C1Fy c1Fy, C28711Fx c28711Fx, C28601Fl c28601Fl, C28601Fl c28601Fl2, C28601Fl c28601Fl3, C1G5 c1g5, C46D c46d) {
        this.A01 = context;
        this.A03 = c28601Fl;
        this.A04 = c28601Fl2;
        this.A02 = c28711Fx;
        this.A06 = c1Fy;
        this.A00 = c1g5;
        this.A05 = new C1G7(c28601Fl, c28601Fl2, c28601Fl3, c46d);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:144|(1:159)(3:147|(1:149)(1:150)|(1:158)(12:157|237|161|(1:178)(2:166|(1:197)(10:187|(1:189)(2:179|(2:181|(1:183))(1:198))|190|191|(1:195)|196|199|222|(1:224)|225))|184|191|(2:193|195)|196|199|222|(0)|225))|160|237|161|(6:178|184|191|(0)|196|199)(0)|222|(0)|225) */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0082, code lost:
    
        if (p000X.C061504w.A01(r7, p000X.C0H5.A00(r7, r8.uid), p000X.C1G0.A00) != false) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x01a3, code lost:
    
        r2 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x01ca, code lost:
    
        r10 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x01ce, code lost:
    
        ((p000X.C3JY) r5).A00 = java.lang.System.currentTimeMillis();
        ((p000X.C3JY) r4).A00 = java.lang.System.currentTimeMillis();
        r1 = r18.A06;
     */
    /* JADX WARN: Code restructure failed: missing block: B:218:0x01dc, code lost:
    
        if (r1 != null) goto L219;
     */
    /* JADX WARN: Code restructure failed: missing block: B:219:0x01de, code lost:
    
        r1.A00("PhoneIdRequester", r2.getMessage(), r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:220:0x01e5, code lost:
    
        if (r10 != null) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:221:0x01e7, code lost:
    
        r10.release();
     */
    /* JADX WARN: Removed duplicated region for block: B:178:0x014a A[Catch: Exception -> 0x01a3, all -> 0x01c5, TryCatch #2 {all -> 0x01c5, blocks: (B:130:0x004a, B:133:0x0056, B:135:0x005e, B:136:0x0060, B:138:0x0076, B:140:0x0084, B:142:0x009c, B:144:0x00a2, B:147:0x00c4, B:149:0x00ce, B:152:0x00d6, B:155:0x00de, B:157:0x00e4, B:161:0x00ff, B:166:0x011f, B:168:0x0131, B:171:0x0139, B:174:0x0141, B:185:0x0164, B:187:0x016a, B:179:0x014d, B:181:0x0157, B:183:0x015f, B:184:0x0161, B:191:0x0186, B:193:0x018c, B:195:0x0190, B:196:0x0195, B:190:0x017f, B:198:0x019c, B:189:0x017d, B:197:0x0199, B:178:0x014a, B:158:0x00f5, B:159:0x00fa, B:202:0x01a5, B:203:0x01ab, B:204:0x01ac, B:205:0x01b2, B:206:0x01b3, B:207:0x01bd, B:208:0x01be, B:209:0x01c4), top: B:235:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x018c A[Catch: Exception -> 0x01a3, all -> 0x01c5, TryCatch #2 {all -> 0x01c5, blocks: (B:130:0x004a, B:133:0x0056, B:135:0x005e, B:136:0x0060, B:138:0x0076, B:140:0x0084, B:142:0x009c, B:144:0x00a2, B:147:0x00c4, B:149:0x00ce, B:152:0x00d6, B:155:0x00de, B:157:0x00e4, B:161:0x00ff, B:166:0x011f, B:168:0x0131, B:171:0x0139, B:174:0x0141, B:185:0x0164, B:187:0x016a, B:179:0x014d, B:181:0x0157, B:183:0x015f, B:184:0x0161, B:191:0x0186, B:193:0x018c, B:195:0x0190, B:196:0x0195, B:190:0x017f, B:198:0x019c, B:189:0x017d, B:197:0x0199, B:178:0x014a, B:158:0x00f5, B:159:0x00fa, B:202:0x01a5, B:203:0x01ab, B:204:0x01ac, B:205:0x01b2, B:206:0x01b3, B:207:0x01bd, B:208:0x01be, B:209:0x01c4), top: B:235:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x01ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1G8 A00(C1G6 c1g6, String str, String str2, boolean z) throws Throwable {
        C1G8 c1g8;
        C28711Fx c28711Fx;
        Integer num;
        ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient;
        ProviderInfo providerInfoResolveContentProvider;
        int columnIndex;
        Integer num2;
        C1Fy c1Fy;
        String strA0Z = z ? AbstractC10760Rg.A0Z(str, "_lite") : str;
        C28601Fl c28601Fl = c1g6.A03;
        C1G8 c1g8A00 = c28601Fl.A00();
        C675834s c675834s = new C675834s(strA0Z);
        c675834s.A01 = c1g8A00;
        c675834s.A02 = "contentproviders";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C65592y4 c65592y4A02 = c28601Fl.A02();
        C675734r c675734r = new C675734r(str);
        c675734r.A00 = c65592y4A02;
        String strA0Z2 = AbstractC10760Rg.A0Z(str, str2);
        Context context = c1g6.A01;
        ContentResolver contentResolver = context.getContentResolver();
        ContentProviderClient contentProviderClient = null;
        try {
            try {
                num = C0RG.A00;
                C09K.A00(num, strA0Z2, 0);
                contentProviderClientAcquireUnstableContentProviderClient = contentResolver.acquireUnstableContentProviderClient(strA0Z2);
            } catch (Throwable th) {
                th = th;
                if (contentProviderClient == null) {
                    throw th;
                }
            }
        } catch (Exception e) {
            e = e;
            c1g8 = null;
        }
        if (contentProviderClientAcquireUnstableContentProviderClient == null) {
            return null;
        }
        try {
            try {
                providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(strA0Z2, 0);
            } catch (Exception e2) {
                e = e2;
                c1g8 = null;
            }
            if (providerInfoResolveContentProvider == null) {
                throw C18O.A0S("content provider package name conflict. Expected:", str, " Found: No provider info.");
            }
            String str3 = ((PackageItemInfo) providerInfoResolveContentProvider).packageName;
            if (!str.equals(str3)) {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0x("content provider package name conflict. Expected:", str, " Found:", str3));
            }
            C061504w c061504w = C1G0.A01;
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 0);
                if (!C061504w.A01(context, C0H5.A00(context, applicationInfo.uid), C1G0.A01)) {
                }
                Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(Uri.parse(AbstractC10760Rg.A0Z("content://", strA0Z2)), null, null, null, null);
                if (cursorQuery == null || !cursorQuery.moveToFirst()) {
                    throw AbstractC10760Rg.A04("empty Cursor object from package ", str);
                }
                ((C3JY) c675834s).A00 = System.currentTimeMillis();
                ((C3JY) c675734r).A00 = System.currentTimeMillis();
                int columnIndex2 = cursorQuery.getColumnIndex("COL_PHONE_ID");
                int columnIndex3 = cursorQuery.getColumnIndex("COL_TIMESTAMP");
                int columnIndex4 = cursorQuery.getColumnIndex("COL_ORIGIN");
                if (columnIndex2 < 0 || columnIndex3 < 0) {
                    ((C3JY) c675834s).A01 = C0RG.A0C;
                } else {
                    String string = cursorQuery.getString(columnIndex2);
                    String string2 = cursorQuery.getString(columnIndex3);
                    String string3 = columnIndex4 >= 0 ? cursorQuery.getString(columnIndex4) : null;
                    if (string != null && string.length() > 0 && string2 != null && string2.length() > 0) {
                        c1g8 = new C1G8(string, Long.parseLong(string2), string3);
                        c675834s.A00 = c1g8;
                        c1g6.A05.A00(c675834s);
                        columnIndex = cursorQuery.getColumnIndex("COL_SFDID");
                        int columnIndex5 = cursorQuery.getColumnIndex("COL_SFDID_CREATION_TS");
                        int columnIndex6 = cursorQuery.getColumnIndex("COL_SFDID_GP");
                        int columnIndex7 = cursorQuery.getColumnIndex("COL_SFDID_GA");
                        if (columnIndex >= 0 || columnIndex5 < 0 || columnIndex6 < 0 || columnIndex7 < 0) {
                            num2 = C0RG.A0C;
                        } else {
                            String string4 = cursorQuery.getString(columnIndex);
                            String string5 = cursorQuery.getString(columnIndex5);
                            String string6 = cursorQuery.getString(columnIndex6);
                            String string7 = cursorQuery.getString(columnIndex7);
                            if (string4 != null && string4.length() != 0 && string5 != null && string5.length() != 0 && string6 != null && string6.length() != 0 && string7 != null && string7.length() != 0) {
                                C65592y4 c65592y4 = new C65592y4(string4, Long.parseLong(string5), string6, string7);
                                c675734r.A01 = c65592y4;
                                C1G7 c1g7 = c1g6.A05;
                                C65592y4 c65592y42 = c675734r.A00;
                                if (c65592y42 == null) {
                                    num = C0RG.A15;
                                } else if (c65592y4.A03.equals(c65592y42.A03)) {
                                    num2 = C0RG.A0j;
                                } else if (c65592y42.A00 <= c65592y4.A00) {
                                    num2 = C0RG.A01;
                                }
                                ((C3JY) c675734r).A01 = num;
                                c1g7.A00.A05(c65592y4);
                                if (cursorQuery.moveToNext() && (c1Fy = c1g6.A06) != null) {
                                    c1Fy.A00("PhoneIdRequester", "Multiple records in cursor", null);
                                }
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                                c28711Fx = c1g6.A02;
                                if (c28711Fx != null) {
                                    c28711Fx.A00(c675834s);
                                    c28711Fx.A00(c675734r);
                                }
                                return c1g8;
                            }
                            num2 = C0RG.A0Y;
                        }
                        ((C3JY) c675734r).A01 = num2;
                        if (cursorQuery.moveToNext()) {
                            c1Fy.A00("PhoneIdRequester", "Multiple records in cursor", null);
                        }
                        cursorQuery.close();
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        c28711Fx = c1g6.A02;
                        if (c28711Fx != null) {
                        }
                        return c1g8;
                    }
                    ((C3JY) c675834s).A01 = C0RG.A0Y;
                }
                c1g8 = null;
                columnIndex = cursorQuery.getColumnIndex("COL_SFDID");
                int columnIndex52 = cursorQuery.getColumnIndex("COL_SFDID_CREATION_TS");
                int columnIndex62 = cursorQuery.getColumnIndex("COL_SFDID_GP");
                int columnIndex72 = cursorQuery.getColumnIndex("COL_SFDID_GA");
                if (columnIndex >= 0) {
                    num2 = C0RG.A0C;
                    ((C3JY) c675734r).A01 = num2;
                    if (cursorQuery.moveToNext()) {
                    }
                    cursorQuery.close();
                    contentProviderClientAcquireUnstableContentProviderClient.release();
                }
                c28711Fx = c1g6.A02;
                if (c28711Fx != null) {
                }
                return c1g8;
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            th = th2;
            contentProviderClient = contentProviderClientAcquireUnstableContentProviderClient;
            contentProviderClient.release();
            throw th;
        }
        throw AnonymousClass001.A0L("app signature mismatch");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ArrayList A01(C1G6 c1g6) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Context context = c1g6.A01;
        List<PackageInfo> installedPackages = context.getPackageManager().getInstalledPackages(0);
        String packageName = context.getPackageName();
        for (PackageInfo packageInfo : installedPackages) {
            String str = packageInfo.packageName;
            if (!str.equals(packageName)) {
                C061504w c061504w = C1G0.A01;
                boolean z = false;
                try {
                    applicationInfo = context.getPackageManager().getApplicationInfo(str, 0);
                } catch (Exception unused) {
                }
                if (!C061504w.A01(context, C0H5.A00(context, applicationInfo.uid), C1G0.A01)) {
                    if (C061504w.A01(context, C0H5.A00(context, applicationInfo.uid), C1G0.A00)) {
                        z = true;
                    }
                    if (z) {
                        arrayListA0t.add(packageInfo.packageName);
                    }
                }
            }
        }
        return arrayListA0t;
    }

    public C1G8 A02() throws Throwable {
        C28601Fl c28601Fl = this.A04;
        if (c28601Fl == null || !c28601Fl.A07()) {
            ArrayList arrayListA01 = A01(this);
            for (Object obj : TKT.A00) {
                int iIndexOf = arrayListA01.indexOf(obj);
                if (iIndexOf != -1) {
                    arrayListA01.remove(iIndexOf);
                    arrayListA01.add(0, obj);
                }
            }
            Iterator it = arrayListA01.iterator();
            while (it.hasNext()) {
                C1G8 c1g8A00 = A00(this, AnonymousClass001.A0h(it), ".provider.phoneid", false);
                if (c1g8A00 != null) {
                    if (c28601Fl == null) {
                        return c1g8A00;
                    }
                    c28601Fl.A06(true);
                    return c1g8A00;
                }
            }
            if (c28601Fl != null) {
                c28601Fl.A06(true);
            }
        }
        return this.A03.A00();
    }

    public void A03() throws PackageManager.NameNotFoundException {
        C28601Fl c28601Fl = this.A03;
        if (c28601Fl.A08() || c28601Fl.A09()) {
            ArrayList arrayListA01 = A01(this);
            C28601Fl c28601Fl2 = this.A04;
            if (c28601Fl2 != null) {
                arrayListA01.size();
            }
            Iterator it = arrayListA01.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                if (A00(this, strA0h, ".provider.phoneid", false) == null) {
                    Intent intent = new Intent();
                    intent.setAction("com.facebook.GET_PHONE_ID");
                    intent.setPackage(strA0h);
                    int i = Build.VERSION.SDK_INT >= 30 ? 201326592 : 134217728;
                    Context context = this.A01;
                    PendingIntent activity = PendingIntent.getActivity(context, 0, new Intent(), i);
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putParcelable("auth", activity);
                    C1G8 c1g8A00 = c28601Fl.A00();
                    C675834s c675834s = new C675834s(strA0h);
                    c675834s.A01 = c1g8A00;
                    c675834s.A02 = "broadcasts";
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C1G7 c1g7 = this.A05;
                    C28711Fx c28711Fx = this.A02;
                    C65842yX c65842yX = new C65842yX();
                    c65842yX.A01 = c1g7;
                    c65842yX.A00 = c28711Fx;
                    c65842yX.A02 = c675834s;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    context.sendOrderedBroadcast(intent, null, c65842yX, null, 1, null, bundleA0G);
                } else if (c28601Fl2 != null) {
                    c28601Fl2.A06(true);
                }
            }
            if (c28601Fl2 != null) {
                c28601Fl2.A06(true);
            }
        }
    }
}

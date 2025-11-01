package p000X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.0OA */
/* loaded from: classes.dex */
public final class C0OA {
    public boolean A00;
    public final Context A01;
    public final C056302e A02;
    public final AnonymousClass027 A03;
    public final InterfaceC252610j A04;

    @NeverInline
    public C0OA(Context context, C056302e c056302e, AnonymousClass027 anonymousClass027, InterfaceC252610j interfaceC252610j) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(c056302e, 2);
        C24750yX.A0G(anonymousClass027, 3);
        C24750yX.A0G(interfaceC252610j, 4);
        this.A01 = context;
        this.A02 = c056302e;
        this.A03 = anonymousClass027;
        this.A04 = interfaceC252610j;
    }

    public final synchronized void A02() {
        int size;
        String strGroup;
        try {
            if (!this.A00) {
                HashSet hashSet = new HashSet();
                C056302e c056302e = this.A02;
                InterfaceC056402f interfaceC056402fA00 = c056302e.A00("AppModules::Uninstall");
                C056902k c056902k = (C056902k) interfaceC056402fA00;
                C056902k.A03(c056902k);
                synchronized (c056902k.A04) {
                    try {
                        size = c056902k.A08.size();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (size > 0) {
                    C02A.A03.A00().A04(this.A01);
                    int i = 0;
                    do {
                        String moduleName = AbstractC066707j.getModuleName(i);
                        if (interfaceC056402fA00.getBoolean(moduleName, false)) {
                            hashSet.add(moduleName);
                        }
                        i++;
                    } while (i < 93);
                }
                Context context = this.A01;
                hashSet.removeAll(A00(context));
                A01(this, hashSet);
                if (!hashSet.isEmpty()) {
                    C06F c06fA01 = C06F.A01(c056302e.A00("AppModules::Uninstall"));
                    C06F c06fA012 = C06F.A01(c056302e.A00("AppModules::UninstallInitialRequestTime"));
                    C06F c06fA013 = C06F.A01(c056302e.A00("AppModules::UninstallLastFinishTime"));
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Iterator it = hashSet.iterator();
                    while (it.hasNext()) {
                        String strA0h = AnonymousClass001.A0h(it);
                        c06fA013.A09(strA0h, jCurrentTimeMillis);
                        c06fA01.A07(strA0h);
                        c06fA012.A07(strA0h);
                    }
                    c06fA013.A0D();
                    c06fA01.A0D();
                    c06fA012.A0D();
                }
                AnonymousClass027 anonymousClass027 = this.A03;
                Pattern patternCompile = Pattern.compile(AbstractC10760Rg.A0b("^(\\w+[\\w\\.]*)", "(\\p{XDigit}*)$", '_'));
                File file = anonymousClass027.A01;
                String[] strArr = {"lib-zstd", "lib-xzs"};
                String[] list = file.list();
                if (list != null) {
                    C09U c09u = new C09U(list);
                    while (c09u.hasNext()) {
                        String str = (String) c09u.next();
                        if (str == null) {
                            C24750yX.A08();
                            throw C0RU.createAndThrow();
                        }
                        Matcher matcher = patternCompile.matcher(str);
                        if (matcher.find() && matcher.groupCount() == 2) {
                            matcher.group(1);
                            strGroup = matcher.group(2);
                        } else {
                            strGroup = null;
                        }
                        if (ConstantsKt.CAMERA_ID_FRONT.equals(strGroup)) {
                            int i2 = 0;
                            do {
                                File file2 = new File(file, AbstractC10760Rg.A0k(str, File.separator, strArr[i2]));
                                if (file2.exists()) {
                                    AnonymousClass027.A02.A00(file2);
                                }
                                i2++;
                            } while (i2 < 2);
                        }
                    }
                }
                Set setKeySet = c056302e.A00("AppModules::ScheduledInstallRequestTimestamp").AYZ().keySet();
                ArrayList arrayList = new ArrayList();
                Iterator it2 = setKeySet.iterator();
                while (it2.hasNext()) {
                    String strA0h2 = AnonymousClass001.A0h(it2);
                    if (C02A.A03.A00().A06(strA0h2) || C0DU.A01(context, strA0h2)) {
                        arrayList.add(strA0h2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    C06F c06fA014 = C06F.A01(c056302e.A00("AppModules::ScheduledInstallRequestTimestamp"));
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        c06fA014.A07(AnonymousClass001.A0h(it3));
                    }
                    c06fA014.A0D();
                }
            }
            this.A00 = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static final HashSet A00(Context context) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            HashSet hashSet = new HashSet();
            if ((packageInfo != null ? packageInfo.splitNames : null) != null) {
                int length = packageInfo.splitNames.length;
                for (int i = 0; i < length; i++) {
                    String str = packageInfo.splitNames[i];
                    C24750yX.A0A(str);
                    hashSet.add(str);
                    String str2 = packageInfo.splitNames[i];
                    C24750yX.A0A(str2);
                    if (C0DU.A01(context, str2)) {
                        String str3 = packageInfo.splitNames[i];
                        C24750yX.A0A(str3);
                        File file = C0DU.A00(context, str3).A01;
                        if (file != null) {
                            file.toString();
                        }
                    } else {
                        C18960nH.A0P("InstalledSplitUtil", "Module %s is marked as installed through package manager but the split file does not exist at the expected location", packageInfo.splitNames[i]);
                    }
                }
            }
            return hashSet;
        } catch (PackageManager.NameNotFoundException e) {
            C18960nH.A0J("InstalledSplitUtil", "our package is not found in the package manager!", e);
            return new HashSet();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x01a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(C0OA c0oa, Set set) throws PackageManager.NameNotFoundException {
        Boolean boolValueOf;
        boolean z;
        String strGroup;
        boolean z2;
        int iA00;
        String strA00;
        String strA002;
        C02A c02aA00 = C02A.A03.A00();
        Context context = c0oa.A01;
        HashSet hashSetA00 = A00(context);
        c02aA00.A04(context);
        BitSet bitSet = new BitSet(93);
        BitSet bitSet2 = new BitSet(93);
        AnonymousClass027 anonymousClass027 = c0oa.A03;
        Pattern patternCompile = Pattern.compile(AbstractC10760Rg.A0b("^(\\w+[\\w\\.]*)", "(\\p{XDigit}*)$", '_'));
        File file = anonymousClass027.A01;
        String[] list = file.list();
        if (list != null) {
            C09U c09u = new C09U(list);
            while (c09u.hasNext()) {
                String str = (String) c09u.next();
                C24750yX.A0F(str);
                C24750yX.A0G(str, 0);
                Matcher matcher = patternCompile.matcher(str);
                if (matcher.find()) {
                    z = matcher.groupCount() == 2;
                }
                String strGroup2 = null;
                if (z) {
                    strGroup = matcher.group(1);
                    strGroup2 = matcher.group(2);
                } else {
                    strGroup = null;
                }
                boolean z3 = str.equals("installed") || str.equals("usage_log");
                if (AbstractC12100Xa.A15(set, strGroup) || (!z3 && (!z || (!ConstantsKt.CAMERA_ID_FRONT.equals(strGroup2) && (strGroup == null || (strA002 = AbstractC08200Ec.A00(strGroup)) == null || !strA002.equals(strGroup2)))))) {
                    z2 = true;
                    AnonymousClass027.A02.A00(AnonymousClass001.A0F(file, str));
                } else {
                    z2 = false;
                }
                if (strGroup == null) {
                    iA00 = -1;
                } else {
                    iA00 = AbstractC066707j.A00(strGroup);
                    if (iA00 >= 0) {
                        bitSet2.set(iA00);
                    } else {
                        iA00 = -3;
                    }
                }
                if (z && strGroup != null && (strA00 = AbstractC08200Ec.A00(strGroup)) != null && strA00.equals(strGroup2)) {
                    C08220Ee c08220EeA00 = AnonymousClass027.A00(anonymousClass027, strGroup);
                    if (AbstractC12100Xa.A15(hashSetA00, strGroup)) {
                        c08220EeA00.delete();
                    }
                    C02C.A06.A00().A01(strGroup, (z2 || !(c08220EeA00.exists() || AbstractC12100Xa.A15(hashSetA00, strGroup))) ? C0RG.A0N : C0RG.A0C);
                    bitSet.set(iA00);
                }
            }
        }
        C056302e c056302e = c0oa.A02;
        InterfaceC056402f interfaceC056402fA00 = c056302e.A00("AppModules::PrevDownload");
        int i = 0;
        boolean z4 = interfaceC056402fA00.getBoolean("key::PrevDownloadInit", false);
        C06F c06fA01 = C06F.A01(interfaceC056402fA00);
        InterfaceC056402f interfaceC056402fA002 = c056302e.A00("AppModules::Uninstall");
        InterfaceC056402f interfaceC056402fA003 = c056302e.A00("AppModules::InitialInstallRequestTs-1");
        C06F c06fA012 = C06F.A01(interfaceC056402fA003);
        InterfaceC056402f interfaceC056402fA004 = c056302e.A00("AppModules::InstallLatency-1");
        C06F c06fA013 = C06F.A01(interfaceC056402fA004);
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        do {
            String moduleName = AbstractC066707j.getModuleName(i);
            Integer num = C0RG.A0N;
            if (!bitSet.get(i)) {
                if (C0DU.A01(context, moduleName)) {
                    num = C0RG.A0C;
                }
                C02C.A06.A00().A01(moduleName, num);
            }
            Boolean boolValueOf2 = interfaceC056402fA00.contains(moduleName) ? Boolean.valueOf(interfaceC056402fA00.getBoolean(moduleName, false)) : null;
            boolean z8 = bitSet2.get(i);
            if (z8 && boolValueOf2 == null && z4) {
                C18960nH.A0O("BackgroundInitializer", "Module %s has download but prev download pref not set (hasPref=%b)", moduleName, false);
            }
            boolean z9 = false;
            if (set.contains(moduleName) || interfaceC056402fA002.getBoolean(moduleName, false)) {
                boolValueOf = Boolean.valueOf(z9);
                if (!boolValueOf.equals(boolValueOf2)) {
                    c06fA01.A0C(moduleName, boolValueOf.booleanValue());
                    z7 = true;
                }
            } else if (z8) {
                z9 = true;
                boolValueOf = Boolean.valueOf(z9);
                if (!boolValueOf.equals(boolValueOf2)) {
                }
            }
            if (set.contains(moduleName) || (!bitSet.get(i) && !hashSetA00.contains(moduleName) && interfaceC056402fA004.contains(moduleName))) {
                c06fA012.A07(moduleName);
                c06fA013.A07(moduleName);
                z5 = true;
                z6 = true;
            }
            if (num == C0RG.A0C && !interfaceC056402fA004.contains(moduleName) && interfaceC056402fA003.contains(moduleName)) {
                c06fA013.A09(moduleName, jCurrentTimeMillis - interfaceC056402fA003.getLong(moduleName, 0L));
                z6 = true;
            }
            i++;
        } while (i < 93);
        if (z5) {
            c06fA012.A05();
        }
        if (z6) {
            c06fA013.A05();
        }
        if (!z4) {
            c06fA01.A0C("key::PrevDownloadInit", true);
        } else if (!z7) {
            return;
        }
        c06fA01.A0D();
    }
}

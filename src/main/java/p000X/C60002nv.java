package p000X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.ComponentInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.2nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60002nv {
    public final C60032ny A00;
    public final C60012nw A01;
    public final C60042nz A02;
    public final C60052o0 A03;
    public final C60022nx A04;

    public C60002nv(Context context, PackageManager packageManager) {
        this.A01 = new C60012nw(packageManager);
        this.A04 = new C60022nx(packageManager);
        this.A00 = new C60032ny(packageManager);
        this.A02 = new C60042nz(context, packageManager);
        this.A03 = new C60052o0(packageManager);
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x0244, code lost:
    
        if (r11.A01 >= 63328846) goto L119;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C60152oA A00() {
        ArrayList arrayList;
        EnumC60122o7 enumC60122o7;
        Set setEmptySet;
        EnumC83293td enumC83293td;
        EnumC60122o7 enumC60122o72;
        int iIntValue;
        int iOrdinal;
        Iterator it;
        Bundle bundle;
        ProviderInfo[] providerInfoArr;
        C60052o0 c60052o0 = this.A03;
        C60112o6 c60112o6A00 = this.A00.A00();
        ArrayList arrayList2 = new ArrayList();
        C60142o9 c60142o9A00 = this.A01.A00();
        if (c60142o9A00 != null) {
            arrayList2.add(c60142o9A00);
        }
        try {
            PackageInfo packageInfo = this.A04.A00.getPackageInfo("com.LogiaGroup.LogiaDeck", 4232);
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if (applicationInfo != null && (bundle = ((PackageItemInfo) applicationInfo).metaData) != null && "Verizon".equals(bundle.getString("CarrierAttribution")) && (providerInfoArr = packageInfo.providers) != null) {
                int length = providerInfoArr.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    ProviderInfo providerInfo = providerInfoArr[i];
                    if (!"com.digitalturbine.ignite.installer".equals(providerInfo.authority)) {
                        i++;
                    } else if (((ComponentInfo) providerInfo).enabled && ((ComponentInfo) providerInfo).exported && packageInfo.applicationInfo != null) {
                        Integer numA00 = AbstractC60072o2.A00(packageInfo);
                        EnumC60122o7 enumC60122o73 = EnumC60122o7.TRITIUM;
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        if (AbstractC60072o2.A01(packageInfo).contains("android.permission.INSTALL_PACKAGES")) {
                            hashSetA0x.add(EnumC60132o8.INSTALL);
                        }
                        arrayList2.add(new C60142o9(enumC60122o73, numA00, hashSetA0x, packageInfo.versionCode, 0, packageInfo.applicationInfo.enabled));
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (c60112o6A00 == null) {
            arrayList = AnonymousClass001.A0t();
            if (arrayList2.isEmpty()) {
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                hashSetA0x2.add(EnumC83293td.APP_MANAGER_NOT_INSTALLED);
                hashSetA0x2.add(EnumC83293td.INSTALLER_NOT_INSTALLED);
                arrayList.add(new C60152oA(null, null, C0RG.A00, AnonymousClass001.A0t(), hashSetA0x2, false, false));
            } else {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    C60142o9 c60142o9 = (C60142o9) it2.next();
                    HashSet hashSetA0x3 = AnonymousClass001.A0x();
                    hashSetA0x3.add(EnumC83293td.APP_MANAGER_NOT_INSTALLED);
                    hashSetA0x3.addAll(C60052o0.A00(c60142o9));
                    int iOrdinal2 = c60142o9.A02.ordinal();
                    arrayList.add(new C60152oA(null, c60142o9, (iOrdinal2 == 0 || iOrdinal2 == 1 || iOrdinal2 == 2) ? C0RG.A01 : iOrdinal2 != 3 ? iOrdinal2 != 6 ? C0RG.A00 : C0RG.A0Y : C0RG.A0N, AnonymousClass001.A0t(), hashSetA0x3, false, false));
                }
                Collections.sort(arrayList, c60052o0.A01);
            }
        } else {
            arrayList = new ArrayList();
            if (arrayList2.isEmpty()) {
                HashSet hashSetA0x4 = AnonymousClass001.A0x();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                hashSetA0x4.add(EnumC83293td.INSTALLER_NOT_INSTALLED);
                HashSet hashSetA0x5 = AnonymousClass001.A0x();
                if (!c60112o6A00.A07) {
                    hashSetA0x5.add(EnumC83293td.APP_MANAGER_DISABLED);
                }
                if (c60112o6A00.A05 == C0RG.A0N) {
                    hashSetA0x5.add(EnumC83293td.APP_MANAGER_BAD_SIGNATURE);
                }
                hashSetA0x4.addAll(hashSetA0x5);
                arrayList.add(new C60152oA(c60112o6A00, null, C0RG.A00, arrayListA0t, hashSetA0x4, false, false));
            } else {
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    C60142o9 c60142o92 = (C60142o9) it3.next();
                    HashSet hashSet = new HashSet();
                    HashSet hashSet2 = new HashSet();
                    if (!c60112o6A00.A07) {
                        hashSet2.add(EnumC83293td.APP_MANAGER_DISABLED);
                    }
                    Integer num = c60112o6A00.A05;
                    Integer num2 = C0RG.A0N;
                    if (num == num2) {
                        hashSet2.add(EnumC83293td.APP_MANAGER_BAD_SIGNATURE);
                    }
                    hashSet.addAll(hashSet2);
                    hashSet.addAll(C60052o0.A00(c60142o92));
                    if (num == num2) {
                        enumC83293td = EnumC83293td.APP_MANAGER_BAD_SIGNATURE;
                    } else {
                        EnumC60122o7 enumC60122o74 = c60142o92.A02;
                        if (enumC60122o74 == EnumC60122o7.FB_INSTALLER_UNKNOWN_SIGN) {
                            enumC83293td = EnumC83293td.INSTALLER_BAD_SIGNATURE;
                        } else {
                            HashSet hashSet3 = new HashSet();
                            int iIntValue2 = num.intValue();
                            if (iIntValue2 != 0) {
                                if (iIntValue2 == 1) {
                                    hashSet3.add(EnumC60122o7.FB_INSTALLER_NEW_SIGN);
                                    hashSet3.add(EnumC60122o7.FB_DEVICE_OWNER);
                                    hashSet3.add(EnumC60122o7.TRITIUM);
                                } else if (iIntValue2 == 2) {
                                    enumC60122o7 = EnumC60122o7.FB_INSTALLER_UPDATE_ONLY_SIGN;
                                    hashSet3.add(enumC60122o7);
                                }
                                if (!hashSet3.isEmpty()) {
                                    enumC83293td = EnumC83293td.UNRECOGNIZED_CONFIGURATION;
                                } else if (hashSet3.contains(enumC60122o74)) {
                                    setEmptySet = Collections.emptySet();
                                    hashSet.addAll(setEmptySet);
                                    enumC60122o72 = c60142o92.A02;
                                    iIntValue = num.intValue();
                                    if (iIntValue != 0 || iIntValue == 1 || iIntValue == 2) {
                                        iOrdinal = enumC60122o72.ordinal();
                                        if (iOrdinal != 0 || iOrdinal == 1 || iOrdinal == 2) {
                                            num2 = C0RG.A01;
                                        } else if (iOrdinal != 3) {
                                            num2 = iOrdinal == 6 ? C0RG.A0Y : C0RG.A00;
                                        }
                                    }
                                    HashSet hashSet4 = new HashSet();
                                    it = hashSet.iterator();
                                    while (it.hasNext()) {
                                        EnumC83293td enumC83293td2 = (EnumC83293td) it.next();
                                        if (enumC83293td2.isPresenceIssue) {
                                            hashSet4.add(enumC83293td2);
                                        }
                                    }
                                    arrayList.add(new C60152oA(c60112o6A00, c60142o92, num2, new ArrayList(), hashSet, hashSet4.isEmpty(), hashSet.isEmpty()));
                                } else {
                                    enumC83293td = EnumC83293td.INCOMPATIBLE;
                                }
                            } else {
                                hashSet3.add(EnumC60122o7.FB_INSTALLER_OLD_SIGN);
                            }
                            enumC60122o7 = EnumC60122o7.FB_INSTALLER_OEM_SIGN;
                            hashSet3.add(enumC60122o7);
                            if (!hashSet3.isEmpty()) {
                            }
                        }
                    }
                    setEmptySet = Collections.singleton(enumC83293td);
                    hashSet.addAll(setEmptySet);
                    enumC60122o72 = c60142o92.A02;
                    iIntValue = num.intValue();
                    if (iIntValue != 0) {
                        iOrdinal = enumC60122o72.ordinal();
                        if (iOrdinal != 0) {
                            num2 = C0RG.A01;
                        }
                    }
                    HashSet hashSet42 = new HashSet();
                    it = hashSet.iterator();
                    while (it.hasNext()) {
                    }
                    arrayList.add(new C60152oA(c60112o6A00, c60142o92, num2, new ArrayList(), hashSet, hashSet42.isEmpty(), hashSet.isEmpty()));
                }
                Collections.sort(arrayList, c60052o0.A01);
            }
        }
        C60152oA c60152oA = (C60152oA) arrayList.get(0);
        arrayList.remove(0);
        return new C60152oA(c60152oA.A00, c60152oA.A01, c60152oA.A02, arrayList, c60152oA.A04, c60152oA.A06, c60152oA.A05);
    }

    public boolean A01(int i) throws PackageManager.NameNotFoundException {
        C60112o6 c60112o6A00 = this.A00.A00();
        return c60112o6A00 != null && c60112o6A00.A07 && c60112o6A00.A01 >= i;
    }
}

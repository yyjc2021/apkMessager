package p000X;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.facebook.proxygen.TraceFieldType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.2p5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60692p5 implements InterfaceC76513fS {
    public final C60652p1 A00;
    public final Handler A01 = new Handler(Looper.getMainLooper());
    public final C60602ow A02;
    public final C60682p4 A03;
    public final C60672p3 A04;

    public C60692p5(C60602ow c60602ow, C60682p4 c60682p4, C60672p3 c60672p3, C60652p1 c60652p1) {
        this.A02 = c60602ow;
        this.A00 = c60652p1;
        this.A04 = c60672p3;
        this.A03 = c60682p4;
    }

    @Override // p000X.InterfaceC76513fS
    public final AnonymousClass416 AE9(int i) {
        C60602ow c60602ow = this.A02;
        C60632oz c60632oz = c60602ow.A00;
        if (c60632oz == null) {
            return C60602ow.A00();
        }
        C60602ow.A02.A03("cancelInstall(%d)", AnonymousClass001.A1Z(i));
        AnonymousClass415 anonymousClass415 = new AnonymousClass415();
        c60632oz.A03(anonymousClass415, new SSN(anonymousClass415, anonymousClass415, c60602ow, i));
        return anonymousClass415.A00;
    }

    @Override // p000X.InterfaceC76513fS
    public final AnonymousClass416 ANR(List list) {
        C60602ow c60602ow = this.A02;
        C60632oz c60632oz = c60602ow.A00;
        if (c60632oz == null) {
            return C60602ow.A00();
        }
        C60602ow.A02.A03("deferredInstall(%s)", list);
        AnonymousClass415 anonymousClass415 = new AnonymousClass415();
        c60632oz.A03(anonymousClass415, new SSM(anonymousClass415, anonymousClass415, c60602ow, list));
        return anonymousClass415.A00;
    }

    @Override // p000X.InterfaceC76513fS
    public final AnonymousClass416 ANS(List list) {
        C60682p4 c60682p4 = this.A03;
        synchronized (C60682p4.class) {
            HashSet hashSetA0y = C18N.A0y(c60682p4.A00());
            Iterator it = list.iterator();
            boolean zAdd = false;
            while (it.hasNext()) {
                zAdd |= hashSetA0y.add(AnonymousClass001.A0h(it));
            }
            if (zAdd) {
                try {
                    c60682p4.A00.getSharedPreferences("playcore_split_install_internal", 0).edit().putStringSet("modules_to_uninstall_if_emulated", hashSetA0y).apply();
                } catch (Exception unused) {
                }
            }
        }
        C60602ow c60602ow = this.A02;
        C60632oz c60632oz = c60602ow.A00;
        if (c60632oz == null) {
            return C60602ow.A00();
        }
        C60602ow.A02.A03("deferredUninstall(%s)", list);
        AnonymousClass415 anonymousClass415 = new AnonymousClass415();
        c60632oz.A03(anonymousClass415, new SSL(anonymousClass415, anonymousClass415, c60602ow, list));
        return anonymousClass415.A00;
    }

    @Override // p000X.InterfaceC76513fS
    public final Set Atn() {
        return this.A04.A03();
    }

    @Override // p000X.InterfaceC76513fS
    public final AnonymousClass416 BDP() {
        C60602ow c60602ow = this.A02;
        C60632oz c60632oz = c60602ow.A00;
        if (c60632oz == null) {
            return C60602ow.A00();
        }
        C60602ow.A02.A03("getSessionStates", C18N.A1Z());
        AnonymousClass415 anonymousClass415 = new AnonymousClass415();
        c60632oz.A03(anonymousClass415, new SSJ(anonymousClass415, anonymousClass415, c60602ow));
        return anonymousClass415.A00;
    }

    @Override // p000X.InterfaceC76513fS
    public final synchronized void CmQ(InterfaceC76733fw interfaceC76733fw) {
        this.A00.A00(interfaceC76733fw);
    }

    @Override // p000X.InterfaceC76513fS
    public final boolean DBx(Activity activity, C3LD c3ld) throws IntentSender.SendIntentException {
        PendingIntent pendingIntent;
        C37H c37h = (C37H) c3ld;
        if (c37h.A01 != 8 || (pendingIntent = c37h.A05) == null) {
            return false;
        }
        activity.startIntentSenderForResult(pendingIntent.getIntentSender(), 100, null, 0, 0, 0);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00ac  */
    @Override // p000X.InterfaceC76513fS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final AnonymousClass416 DCG(final C68643Cd c68643Cd) throws PackageManager.NameNotFoundException {
        PackageInfo packageInfo;
        ApplicationInfo applicationInfo;
        C3CY c3cyA02;
        C3H2 c3h2 = new C3H2();
        List list = c3h2.A00;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SSG ssg = new SSG();
        ssg.A00 = 1;
        ssg.A01 = jCurrentTimeMillis;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(ssg);
        List list2 = c68643Cd.A01;
        list2.isEmpty();
        if (!list2.isEmpty()) {
            C60672p3 c60672p3 = this.A04;
            try {
                packageInfo = c60672p3.A00.getPackageManager().getPackageInfo("com.facebook.orca", 128);
            } catch (PackageManager.NameNotFoundException unused) {
                C60672p3.A01.A02("App is not found in PackageManager", C18N.A1Z());
            }
            if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || (c3cyA02 = c60672p3.A02(((PackageItemInfo) applicationInfo).metaData)) == null) {
                List list3 = c68643Cd.A00;
                if (this.A04.A03().containsAll(list3) && Collections.disjoint(list3, this.A03.A00())) {
                    this.A01.post(new Runnable() { // from class: X.3Yi
                        public static final String __redex_internal_original_name = "zzy";

                        @Override // java.lang.Runnable
                        public final void run() {
                            C60652p1 c60652p1 = this.A00;
                            C68643Cd c68643Cd2 = c68643Cd;
                            List list4 = c68643Cd2.A00;
                            List list5 = c68643Cd2.A01;
                            ArrayList arrayListA0r = C18O.A0r(list5);
                            Iterator it = list5.iterator();
                            while (it.hasNext()) {
                                arrayListA0r.add(((Locale) it.next()).toLanguageTag());
                            }
                            Bundle bundleA0G = C18N.A0G();
                            bundleA0G.putInt("session_id", 0);
                            bundleA0G.putInt("status", 5);
                            bundleA0G.putInt(TraceFieldType.ErrorCode, 0);
                            if (!list4.isEmpty()) {
                                bundleA0G.putStringArrayList("module_names", AnonymousClass001.A0v(list4));
                            }
                            if (!arrayListA0r.isEmpty()) {
                                bundleA0G.putStringArrayList("languages", AnonymousClass001.A0v(arrayListA0r));
                            }
                            bundleA0G.putLong("total_bytes_to_download", 0L);
                            bundleA0G.putLong("bytes_downloaded", 0L);
                            c60652p1.A01(C3LD.A00(bundleA0G));
                        }
                    });
                    AnonymousClass416 anonymousClass416 = new AnonymousClass416();
                    anonymousClass416.A0D(0);
                    return anonymousClass416;
                }
            } else {
                HashSet hashSetA0x = AnonymousClass001.A0x();
                HashSet hashSetA01 = C60672p3.A01(packageInfo);
                hashSetA01.add("");
                HashSet hashSetA00 = C60672p3.A00(packageInfo);
                hashSetA00.add("");
                Iterator itA10 = AnonymousClass001.A10(c3cyA02.A00(hashSetA00));
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    if (hashSetA01.containsAll((Collection) entryA13.getValue())) {
                        hashSetA0x.add(entryA13.getKey());
                    }
                }
                HashSet hashSetA0x2 = AnonymousClass001.A0x();
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    hashSetA0x2.add(((Locale) it.next()).getLanguage());
                }
                if (hashSetA0x.containsAll(hashSetA0x2)) {
                }
            }
        }
        C60682p4 c60682p4 = this.A03;
        List list4 = c68643Cd.A00;
        synchronized (C60682p4.class) {
            Set setA00 = c60682p4.A00();
            HashSet hashSetA0x3 = AnonymousClass001.A0x();
            Iterator it2 = setA00.iterator();
            boolean z = false;
            while (it2.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it2);
                if (list4.contains(strA0h)) {
                    z = true;
                } else {
                    hashSetA0x3.add(strA0h);
                }
            }
            if (z) {
                try {
                    c60682p4.A00.getSharedPreferences("playcore_split_install_internal", 0).edit().putStringSet("modules_to_uninstall_if_emulated", hashSetA0x3).apply();
                } catch (Exception unused2) {
                }
            }
        }
        C60602ow c60602ow = this.A02;
        ArrayList arrayListA0r = C18O.A0r(list2);
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            arrayListA0r.add(((Locale) it3.next()).toLanguageTag());
        }
        C60632oz c60632oz = c60602ow.A00;
        if (c60632oz == null) {
            return C60602ow.A00();
        }
        C60602ow.A02.A03("startInstall(%s,%s)", list4, arrayListA0r);
        AnonymousClass415 anonymousClass415 = new AnonymousClass415();
        c60632oz.A03(anonymousClass415, new SSO(anonymousClass415, anonymousClass415, c3h2, c60602ow, list4, arrayListA0r));
        return anonymousClass415.A00;
    }
}

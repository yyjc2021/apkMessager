package com.facebook.privacypermissionsnapshots.p097fb;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacypermissionsnapshots.core.PrivacyPermissionStatusesFetcher;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import java.util.HashMap;
import java.util.Map;
import p000X.AbstractC187008qz;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C18960nH;
import p000X.C18O;
import p000X.C19p;
import p000X.C272118f;
import p000X.C48c;
import p000X.C52596Pq3;
import p000X.C62112rg;
import p000X.InterfaceC76673fl;
import p000X.QZO;

/* loaded from: classes10.dex */
public final class PrivacyPermissionSnapshotsLoggerController {
    public C0M4 A00;
    public C0M4 A01;
    public InterfaceC76673fl A02;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.facebook.privacypermissionsnapshots.core.PrivacyPermissionStatusesFetcher] */
    /* JADX WARN: Type inference failed for: r5v2, types: [android.content.pm.PackageInfo] */
    public void A00() {
        HashMap map;
        QZO qzo = (QZO) this.A01.get();
        if (qzo.A00() - qzo.A01() >= qzo.A00) {
            ((C19p) C272118f.A01(66011)).A02();
            C52596Pq3 c52596Pq3 = (C52596Pq3) this.A00.get();
            try {
                PrivacyPermissionStatusesFetcher packageInfo = c52596Pq3.A02;
                PackageManager packageManager = packageInfo.A00.getPackageManager();
                try {
                    Preconditions.checkNotNull(packageManager);
                    packageInfo = packageManager.getPackageInfo(packageInfo.A01, 4096);
                } catch (PackageManager.NameNotFoundException e) {
                    C18960nH.A0M("com.facebook.privacypermissionsnapshots.core.PrivacyPermissionStatusesFetcher", "Package name not found %s", e, packageInfo.A01);
                }
                if (packageInfo != 0) {
                    map = PrivacyPermissionStatusesFetcher.A02;
                    map.clear();
                    try {
                        if (((PackageInfo) packageInfo).requestedPermissionsFlags.length == ((PackageInfo) packageInfo).requestedPermissions.length) {
                            int i = 0;
                            while (true) {
                                String[] strArr = ((PackageInfo) packageInfo).requestedPermissions;
                                if (i >= strArr.length) {
                                    break;
                                }
                                map.put(strArr[i], AnonymousClass001.A1N(((PackageInfo) packageInfo).requestedPermissionsFlags[i] & 2) ? "GRANTED" : "DENIED");
                                i++;
                            }
                        }
                    } catch (NullPointerException e2) {
                        C18960nH.A0S("com.facebook.privacypermissionsnapshots.core.PrivacyPermissionStatusesFetcher", e2, "Error while trying to get statuses");
                    }
                } else {
                    map = PrivacyPermissionStatusesFetcher.A02;
                }
                ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf((Map) map);
                C0M4 c0m4 = c52596Pq3.A00;
                int iA01 = ((QZO) c0m4.get()).A01();
                if (iA01 == 0) {
                    iA01 = ((QZO) c0m4.get()).A00();
                }
                Integer numValueOf = Integer.valueOf(iA01);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "pdu_permissions_snapshot");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A69("last_lookup_timestamp", numValueOf);
                    c62112rgA0A.A6Z("permission_statuses", immutableMapCopyOf);
                    c62112rgA0A.Beo();
                    C0M4 c0m42 = c52596Pq3.A00;
                    FBPrivacyPermissionLastLookupStore fBPrivacyPermissionLastLookupStore = (FBPrivacyPermissionLastLookupStore) c0m42.get();
                    int iA00 = ((QZO) c0m42.get()).A00();
                    if (iA00 < 0) {
                        iA00 = 0;
                    }
                    try {
                        C48c c48cEdit = ((FbSharedPreferences) fBPrivacyPermissionLastLookupStore.A01.get()).edit();
                        c48cEdit.Ck8(FBPrivacyPermissionLastLookupStore.A02, iA00);
                        c48cEdit.commit();
                    } catch (ClassCastException e3) {
                        C18960nH.A0Q("com.facebook.privacypermissionsnapshots.fb.FBPrivacyPermissionLastLookupStore", e3, "Error while saving last lookup timestamp");
                    }
                }
            } catch (NullPointerException e4) {
                C18960nH.A0Q(c52596Pq3.A03, e4, "Last lookup stamp might not be available.");
            }
        }
    }
}

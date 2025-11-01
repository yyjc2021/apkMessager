package p000X;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.0Cb */
/* loaded from: classes.dex */
public final class C07740Cb {
    public final ApplicationInfo A00;
    public final PackageInfo A01;
    public final String A02;
    public final String A03;

    public C07740Cb(PackageInfo packageInfo) {
        C24750yX.A0G(packageInfo, 1);
        this.A01 = packageInfo;
        String str = packageInfo.packageName;
        this.A02 = str == null ? "" : str;
        String str2 = packageInfo.versionName;
        this.A03 = str2 == null ? "" : str2;
        this.A00 = packageInfo.applicationInfo;
    }

    public final C0EG A00() {
        PackageInfo packageInfo = this.A01;
        SigningInfo signingInfo = packageInfo.signingInfo;
        if (signingInfo == null) {
            Signature[] signatureArr = packageInfo.signatures;
            if (signatureArr == null) {
                return null;
            }
            List listAsList = Arrays.asList(signatureArr);
            C24750yX.A0C(listAsList);
            ArrayList arrayList = new ArrayList();
            AbstractC12100Xa.A13(listAsList, arrayList);
            if (arrayList.isEmpty()) {
                return null;
            }
            return new C0EG(arrayList, arrayList.size() > 1, false);
        }
        boolean zHasMultipleSigners = signingInfo.hasMultipleSigners();
        boolean zHasPastSigningCertificates = signingInfo.hasPastSigningCertificates();
        Signature[] apkContentsSigners = zHasMultipleSigners ? signingInfo.getApkContentsSigners() : signingInfo.getSigningCertificateHistory();
        if (apkContentsSigners == null) {
            return null;
        }
        List listAsList2 = Arrays.asList(apkContentsSigners);
        C24750yX.A0C(listAsList2);
        ArrayList arrayList2 = new ArrayList();
        AbstractC12100Xa.A13(listAsList2, arrayList2);
        if (arrayList2.isEmpty()) {
            return null;
        }
        return new C0EG(arrayList2, zHasMultipleSigners, zHasPastSigningCertificates);
    }
}

package p000X;

import android.content.res.Resources;
import com.facebook.cameracore.ardelivery.xplat.modelmanager.versionfetcher.ARDRemoteModelVersionFetcher;
import com.facebook.orca.R;

/* renamed from: X.Cvh */
/* loaded from: classes6.dex */
public final class C27473Cvh {
    public final C273418w A00 = C273518x.A00(65574);

    public final String A00(Integer num, int i) throws Resources.NotFoundException {
        Resources resourcesA06;
        int i2;
        String strA0r;
        Resources resourcesA062;
        int i3;
        int iA00 = AbstractC113385To.A00(C0RG.A0C);
        if (num != null && num.intValue() == iA00) {
            resourcesA062 = AbstractC93744aC.A06(this.A00);
            i3 = 2132027055;
        } else {
            if (i >= 1) {
                C21500rl c21500rl = AbstractC26700Ci8.A01;
                long j = c21500rl.A00;
                long j2 = c21500rl.A01;
                long j3 = i;
                if (j > j3 || j3 > j2) {
                    C21500rl c21500rl2 = AbstractC26700Ci8.A00;
                    long j4 = c21500rl2.A00;
                    long j5 = c21500rl2.A01;
                    if (j4 > j3 || j3 > j5) {
                        C21500rl c21500rl3 = AbstractC26700Ci8.A02;
                        long j6 = c21500rl3.A00;
                        long j7 = c21500rl3.A01;
                        if (j6 > j3 || j3 > j7) {
                            i /= 86400;
                            resourcesA06 = AbstractC93744aC.A06(this.A00);
                            i2 = R.plurals._name_removed__res_0x7f120085;
                        } else {
                            i /= ARDRemoteModelVersionFetcher.REQUEST_CACHE_TTL_SECONDS;
                            resourcesA06 = AbstractC93744aC.A06(this.A00);
                            i2 = R.plurals._name_removed__res_0x7f120086;
                        }
                    } else {
                        i /= 60;
                        resourcesA06 = AbstractC93744aC.A06(this.A00);
                        i2 = R.plurals._name_removed__res_0x7f120087;
                    }
                } else {
                    resourcesA06 = AbstractC93744aC.A06(this.A00);
                    i2 = R.plurals._name_removed__res_0x7f120088;
                }
                strA0r = AbstractC22360AkL.A0r(resourcesA06, i, i2);
                C24750yX.A0F(strA0r);
                return strA0r;
            }
            resourcesA062 = AbstractC93744aC.A06(this.A00);
            i3 = 2132027056;
        }
        strA0r = resourcesA062.getString(i3);
        C24750yX.A0F(strA0r);
        return strA0r;
    }
}

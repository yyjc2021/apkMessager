package p000X;

import android.content.pm.PackageInfo;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;

/* renamed from: X.0DN, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0DN {
    public final String A00;
    public volatile PackageInfo A01;
    public volatile Integer A02 = C0RG.A00;

    public C0DN(String str) {
        this.A00 = str;
    }

    public String toString() {
        String str;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FbnsPackageInfo{mPackageName='");
        sbA0k.append(this.A00);
        sbA0k.append('\'');
        sbA0k.append(", mPackageStatus=");
        Integer num = this.A02;
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    str = "NOT_INSTALLED";
                    break;
                case 2:
                    str = "DISABLED";
                    break;
                case 3:
                    str = "UNSUPPORTED";
                    break;
                case 4:
                    str = "INSTALLED";
                    break;
                case 5:
                    str = "INSTALLED_DEEP_SLEEP";
                    break;
                case 6:
                    str = "NOT_TRUSTED";
                    break;
                case 7:
                    str = "TRUSTED";
                    break;
                default:
                    str = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                    break;
            }
        } else {
            str = StrictModeDI.empty;
        }
        sbA0k.append(str);
        sbA0k.append(", mPackageInfo=");
        sbA0k.append(this.A01);
        return AnonymousClass001.A0f(sbA0k);
    }
}

package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import com.facebook.inject.FbInjector;

/* loaded from: classes7.dex */
public final class GCR {
    public final C273418w A01 = AbstractC93734aB.A0X();
    public final String A02 = C18P.A0i();
    public final Context A00 = FbInjector.A00();

    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(FMO fmo, EnumC56834SXw enumC56834SXw, Long l, String str, String str2, String str3) {
        EnumC32509FNd enumC32509FNd;
        C24750yX.A0G(str, 0);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A01), C18M.A00(1023));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("sessionid", this.A02);
            c62112rgA0A.A5q(EnumC32508FNc.CLICK, "action");
            c62112rgA0A.A5q(enumC56834SXw, "entrypoint_source");
            if (fmo == null) {
                enumC32509FNd = null;
            } else {
                int iOrdinal = fmo.ordinal();
                if (iOrdinal == 1) {
                    enumC32509FNd = EnumC32509FNd.QUICKSILVER;
                } else if (iOrdinal == 2) {
                    enumC32509FNd = EnumC32509FNd.TWILIGHT;
                }
            }
            c62112rgA0A.A5q(enumC32509FNd, "player");
            c62112rgA0A.A7f("hz_world_id", str);
            PackageManager packageManager = this.A00.getApplicationContext().getPackageManager();
            c62112rgA0A.A5N("is_twilight_installed", Boolean.valueOf(packageManager == null ? false : C0Nt.A05(packageManager, "com.oculus.twilight", false)));
            c62112rgA0A.A7f("hwsh", str2);
            c62112rgA0A.A7f("hz_session_linking_id", str3);
            c62112rgA0A.A6X("media_id", l);
            c62112rgA0A.Beo();
        }
    }

    public final void A01(FMO fmo, EnumC56834SXw enumC56834SXw, String str, String str2) {
        C24750yX.A0G(str, 0);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A01), C18M.A00(1024));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("sessionid", this.A02);
            c62112rgA0A.A5q(EnumC32508FNc.IMPRESSION, "action");
            c62112rgA0A.A5q(enumC56834SXw, "entrypoint_source");
            c62112rgA0A.A5q(EnumC32509FNd.QUICKSILVER, "player");
            c62112rgA0A.A7f("hz_world_id", str);
            PackageManager packageManager = this.A00.getApplicationContext().getPackageManager();
            c62112rgA0A.A5N("is_twilight_installed", Boolean.valueOf(packageManager == null ? false : C0Nt.A05(packageManager, "com.oculus.twilight", false)));
            c62112rgA0A.A7f("hwsh", null);
            c62112rgA0A.A7f("hz_session_linking_id", str2);
            c62112rgA0A.A7u("media_ids", C24750yX.A07(null));
            c62112rgA0A.Beo();
        }
    }
}

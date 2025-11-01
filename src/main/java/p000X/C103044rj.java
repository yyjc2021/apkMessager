package p000X;

import com.facebook.ppml.enigma.EnigmaSQLite;
import java.io.File;

/* renamed from: X.4rj */
/* loaded from: classes4.dex */
public final class C103044rj {
    public final EnigmaSQLite A00;

    public C103044rj() {
        File fileAZS = ((C46H) C272118f.A01(131136)).AZS(150323946);
        C103054rl c103054rl = EnigmaSQLite.Companion;
        String path = fileAZS.getPath();
        C24750yX.A0C(path);
        this.A00 = new EnigmaSQLite(EnigmaSQLite.initHybrid0(path, 2));
    }

    public static final void A00(String str, String str2, String str3, String str4, long j) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "android_on_device_install_referrer_logging");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("action", str);
            c62112rgA0A.A7f("asset_id", str2);
            c62112rgA0A.A6X("activity_type", Long.valueOf(j));
            c62112rgA0A.A7f("error", str4);
            c62112rgA0A.A6X("ad_id", str3 != null ? C18O.A0c(str3) : null);
            c62112rgA0A.Beo();
        }
    }
}

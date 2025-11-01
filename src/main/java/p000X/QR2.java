package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes10.dex */
public final class QR2 {
    public Pj7 A00;
    public EnumC52241Phl A01;
    public String A04;
    public Set A05 = AnonymousClass001.A0x();
    public String A02 = "";

    @Deprecated
    public String A03 = XplatRemoteAsset.UNKNOWN;

    public void A00(Pj7 pj7) {
        this.A00 = pj7;
        C2N6.A07(pj7, "reasonNameEnum");
        if (this.A05.contains("reasonNameEnum")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A05);
        this.A05 = hashSetA0y;
        hashSetA0y.add("reasonNameEnum");
    }

    public void A01(EnumC52241Phl enumC52241Phl) {
        this.A01 = enumC52241Phl;
        C2N6.A07(enumC52241Phl, "composerSourceScreen");
        if (this.A05.contains("composerSourceScreen")) {
            return;
        }
        HashSet hashSetA0y = C18N.A0y(this.A05);
        this.A05 = hashSetA0y;
        hashSetA0y.add("composerSourceScreen");
    }

    public void A02(String str) {
        this.A02 = str;
        C2N6.A07(str, "composerEntryPointName");
    }
}

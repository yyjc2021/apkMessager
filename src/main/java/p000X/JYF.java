package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class JYF {
    public final ThreadKey A00;
    public final ImmutableList A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;

    public JYF(JU8 ju8) {
        this.A02 = ju8.A02;
        String str = ju8.A03;
        C2N6.A07(str, "destination");
        this.A03 = str;
        String str2 = ju8.A04;
        C2N6.A07(str2, "mechanism");
        this.A04 = str2;
        ImmutableList immutableList = ju8.A01;
        C2N6.A07(immutableList, "newStickersTemplatesIds");
        this.A01 = immutableList;
        String str3 = ju8.A05;
        C2N6.A07(str3, AbstractC44809L6o.A00(148));
        this.A05 = str3;
        String str4 = ju8.A06;
        C2N6.A07(str4, "referrerSurface");
        this.A06 = str4;
        String str5 = ju8.A07;
        C2N6.A07(str5, "surface");
        this.A07 = str5;
        this.A00 = ju8.A00;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JYF) {
                JYF jyf = (JYF) obj;
                if (C24750yX.areEqual(this.A02, jyf.A02) && C24750yX.areEqual(this.A03, jyf.A03)) {
                    "".equals("");
                    if (C24750yX.areEqual(this.A04, jyf.A04) && C24750yX.areEqual(this.A01, jyf.A01) && C24750yX.areEqual(this.A05, jyf.A05)) {
                        XplatRemoteAsset.UNKNOWN.equals(XplatRemoteAsset.UNKNOWN);
                        if (!C24750yX.areEqual(this.A06, jyf.A06) || !C24750yX.areEqual(this.A07, jyf.A07) || !C24750yX.areEqual(this.A00, jyf.A00)) {
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A04(this.A07, C2N6.A04(this.A06, C18N.A07(XplatRemoteAsset.UNKNOWN, ((C2N6.A04(this.A05, C2N6.A04(this.A01, C2N6.A04(this.A04, C18N.A07("", C2N6.A04(this.A03, C2N6.A03(this.A02)) * 31)))) * 31) + ((int) (0 >>> 32))) * 31))));
    }
}

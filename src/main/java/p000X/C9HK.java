package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.9HK */
/* loaded from: classes5.dex */
public final class C9HK extends C0JW {
    public float A00;
    public long A01;
    public PlayerOrigin A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9HK) {
                C9HK c9hk = (C9HK) obj;
                if (!C24750yX.areEqual(this.A05, c9hk.A05) || !C24750yX.areEqual(this.A06, c9hk.A06) || !C24750yX.areEqual(this.A03, c9hk.A03) || Float.compare(this.A00, c9hk.A00) != 0 || this.A01 != c9hk.A01 || !C24750yX.areEqual(this.A04, c9hk.A04) || !C24750yX.areEqual(this.A02, c9hk.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A02, (AnonymousClass002.A01(this.A01, C18N.A01(((((C18P.A05(this.A05) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A03)) * 31, this.A00)) + AbstractC93734aB.A04(this.A04)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoPlaybackInformation(playableUrl=");
        sbA0k.append(this.A05);
        sbA0k.append(", playableUrlHd=");
        sbA0k.append(this.A06);
        sbA0k.append(", dashManifest=");
        sbA0k.append(this.A03);
        sbA0k.append(", aspectRatio=");
        sbA0k.append(this.A00);
        sbA0k.append(AbstractC36434HSp.A00(12));
        sbA0k.append(this.A01);
        sbA0k.append(", firstFrameThumbnail=");
        sbA0k.append(this.A04);
        sbA0k.append(", origin=");
        return AnonymousClass001.A0a(this.A02, sbA0k);
    }
}

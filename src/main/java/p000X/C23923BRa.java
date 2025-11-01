package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.BRa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23923BRa extends C0JW {
    public static final PlayerOrigin A04 = new PlayerOrigin(EnumC131616Hn.A1I, "messenger_reels_player");
    public BRZ A00;
    public C23904BQh A01;
    public C9HK A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23923BRa) {
                C23923BRa c23923BRa = (C23923BRa) obj;
                if (!C24750yX.areEqual(this.A03, c23923BRa.A03) || !C24750yX.areEqual(this.A02, c23923BRa.A02) || !C24750yX.areEqual(this.A01, c23923BRa.A01) || !C24750yX.areEqual(this.A00, c23923BRa.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A01, AnonymousClass002.A03(this.A02, AbstractC93734aB.A03(this.A03))) + AnonymousClass001.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ReelsVideoUnit(videoId=");
        sbA0k.append(this.A03);
        sbA0k.append(", playbackInformation=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC36434HSp.A00(4));
        sbA0k.append(this.A01);
        sbA0k.append(", trackingData=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}

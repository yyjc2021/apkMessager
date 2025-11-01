package p000X;

import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.model.cards.MontageStickerOverlayBounds;
import com.facebook.presence.note.music.musicpicker.model.MusicData;

/* loaded from: classes11.dex */
public final class TLM {
    public int A00;
    public long A01;
    public long A02;
    public MontageStickerOverlayBounds A03;
    public CL0 A04;
    public MusicData A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;

    public TLM(MontageMusicSticker montageMusicSticker) {
        C2N6.A06(montageMusicSticker);
        if (montageMusicSticker == null) {
            throw AnonymousClass001.A0R("mAlbumArtUrl");
        }
        this.A06 = montageMusicSticker.A06;
        this.A07 = montageMusicSticker.A07;
        this.A08 = montageMusicSticker.A08;
        this.A05 = montageMusicSticker.A05;
        this.A00 = montageMusicSticker.A00;
        this.A01 = montageMusicSticker.A01;
        this.A09 = montageMusicSticker.A09;
        this.A0A = montageMusicSticker.A0A;
        this.A02 = montageMusicSticker.A02;
        this.A03 = montageMusicSticker.A03;
        this.A04 = montageMusicSticker.A04;
    }

    public TLM() {
        this.A06 = "";
        this.A07 = "";
        this.A09 = "";
        this.A0A = "";
    }
}

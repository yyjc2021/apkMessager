package p000X;

import com.facebook.inspiration.model.movableoverlay.caption.InspirationCaptionStickerInfo;
import com.facebook.inspiration.model.movableoverlay.music.InspirationMusicStickerInfo;
import com.facebook.inspiration.model.movableoverlay.timedelements.InspirationTimedElementParams;

/* renamed from: X.NGk */
/* loaded from: classes9.dex */
public final class C48675NGk {
    public static volatile C47333MgL A0C;
    public static volatile C47333MgL A0D;
    public static volatile C47333MgL A0E;
    public static volatile C47333MgL A0F;
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public InspirationCaptionStickerInfo A05;
    public InspirationMusicStickerInfo A06;
    public InspirationTimedElementParams A07;
    public String A08;
    public String A09;
    public String A0A;
    public boolean A0B;

    public static void A00(C48675NGk c48675NGk, float f, float f2, float f3, float f4) {
        c48675NGk.A02(f);
        c48675NGk.A03(f2);
        c48675NGk.A04(f3);
        c48675NGk.A01(f4);
    }

    public void A01(float f) {
        if (A0C == null) {
            synchronized (this) {
                if (A0C == null) {
                    A0C = new C47333MgL();
                }
            }
        }
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            f = 0.0f;
        }
        this.A00 = Float.valueOf(f).floatValue();
    }

    public void A02(float f) {
        if (A0D == null) {
            synchronized (this) {
                if (A0D == null) {
                    A0D = new C47333MgL();
                }
            }
        }
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            f = 0.0f;
        }
        this.A01 = Float.valueOf(f).floatValue();
    }

    public void A03(float f) {
        if (A0E == null) {
            synchronized (this) {
                if (A0E == null) {
                    A0E = new C47333MgL();
                }
            }
        }
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            f = 0.0f;
        }
        this.A03 = Float.valueOf(f).floatValue();
    }

    public void A04(float f) {
        if (A0F == null) {
            synchronized (this) {
                if (A0F == null) {
                    A0F = new C47333MgL();
                }
            }
        }
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            f = 0.0f;
        }
        this.A04 = Float.valueOf(f).floatValue();
    }
}

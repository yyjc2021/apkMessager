package com.facebook.musicpicker.player.config;

import com.facebook.location.platform.api.Location;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import p000X.AbstractC36440HSv;
import p000X.AbstractC39461ni;
import p000X.AbstractC39481nm;
import p000X.AbstractC44810L6p;
import p000X.AbstractC53796QbS;
import p000X.AbstractC78133k5;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C2N6;
import p000X.C4MK;
import p000X.C4MV;
import p000X.ECK;
import p000X.EnumC39391nP;

@JsonDeserialize(using = Deserializer.class)
@JsonSerialize(using = Serializer.class)
/* loaded from: classes10.dex */
public final class MusicPickerPlayerConfig {
    public final float A00;
    public final float A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final PlayerOrigin A07;
    public final boolean A08;

    public class Deserializer extends JsonDeserializer {
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
        java.lang.NullPointerException
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0022 A[Catch: Exception -> 0x00ae, TryCatch #0 {Exception -> 0x00ae, blocks: (B:3:0x000f, B:5:0x0017, B:6:0x001f, B:7:0x0022, B:11:0x002e, B:13:0x0036, B:14:0x003f, B:16:0x0047, B:17:0x004c, B:19:0x0054, B:20:0x0059, B:22:0x0061, B:23:0x0066, B:25:0x006e, B:26:0x0073, B:28:0x007b, B:29:0x0080, B:31:0x0088, B:32:0x008d, B:34:0x0095, B:35:0x009a, B:37:0x00a2, B:8:0x0025), top: B:43:0x000f }] */
        @Override // com.fasterxml.jackson.databind.JsonDeserializer
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
            int iA1y = 0;
            int iA1y2 = 0;
            PlayerOrigin playerOrigin = null;
            int iA1y3 = 0;
            int iA1y4 = 90000;
            int iA1y5 = 90000;
            float fA1e = 1.0f;
            boolean zA1S = true;
            float fA1e2 = 1.0f;
            do {
                try {
                    if (abstractC78133k5.A19() == EnumC39391nP.A03) {
                        String strA0q = AbstractC44810L6p.A0q(abstractC78133k5);
                        switch (strA0q.hashCode()) {
                            case -1606794684:
                                if (!strA0q.equals("player_origin")) {
                                    abstractC78133k5.A2B();
                                    break;
                                } else {
                                    playerOrigin = (PlayerOrigin) AbstractC39481nm.A03(abstractC78133k5, c4mv, PlayerOrigin.class);
                                    break;
                                }
                            case -478065615:
                                if (strA0q.equals("duration_ms")) {
                                    iA1y4 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case -447020624:
                                if (strA0q.equals("should_loop")) {
                                    zA1S = abstractC78133k5.A1S();
                                    break;
                                }
                                break;
                            case -73099794:
                                if (strA0q.equals("start_pos_ms")) {
                                    iA1y3 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 54627270:
                                if (strA0q.equals("max_allowed_duration")) {
                                    iA1y5 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 109641799:
                                if (strA0q.equals(Location.SPEED)) {
                                    fA1e2 = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                            case 623867962:
                                if (strA0q.equals("fade_in_duration_ms")) {
                                    iA1y = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 940357826:
                                if (strA0q.equals("fade_out_time_in_ms")) {
                                    iA1y2 = abstractC78133k5.A1y();
                                    break;
                                }
                                break;
                            case 1601148781:
                                if (strA0q.equals("normalized_volume_linear_scale")) {
                                    fA1e = abstractC78133k5.A1e();
                                    break;
                                }
                                break;
                        }
                    }
                } catch (Exception e) {
                    AbstractC53796QbS.A01(abstractC78133k5, MusicPickerPlayerConfig.class, e);
                    throw C0RU.createAndThrow();
                }
            } while (AbstractC39461ni.A00(abstractC78133k5) != EnumC39391nP.A02);
            return new MusicPickerPlayerConfig(playerOrigin, fA1e, fA1e2, iA1y4, iA1y, iA1y2, iA1y5, iA1y3, zA1S);
        }
    }

    public class Serializer extends JsonSerializer {
        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            MusicPickerPlayerConfig musicPickerPlayerConfig = (MusicPickerPlayerConfig) obj;
            c4mk.A0m();
            int i = musicPickerPlayerConfig.A02;
            c4mk.A16("duration_ms");
            c4mk.A0q(i);
            int i2 = musicPickerPlayerConfig.A03;
            c4mk.A16("fade_in_duration_ms");
            c4mk.A0q(i2);
            int i3 = musicPickerPlayerConfig.A04;
            c4mk.A16("fade_out_time_in_ms");
            c4mk.A0q(i3);
            int i4 = musicPickerPlayerConfig.A05;
            c4mk.A16("max_allowed_duration");
            c4mk.A0q(i4);
            float f = musicPickerPlayerConfig.A00;
            c4mk.A16("normalized_volume_linear_scale");
            c4mk.A0p(f);
            AbstractC39481nm.A06(c4mk, abstractC90784Lo, musicPickerPlayerConfig.A07, "player_origin");
            boolean z = musicPickerPlayerConfig.A08;
            c4mk.A16("should_loop");
            c4mk.A1D(z);
            float f2 = musicPickerPlayerConfig.A01;
            c4mk.A16(Location.SPEED);
            c4mk.A0p(f2);
            ECK.A1W(c4mk, "start_pos_ms", musicPickerPlayerConfig.A06);
        }
    }

    public MusicPickerPlayerConfig(PlayerOrigin playerOrigin, float f, float f2, int i, int i2, int i3, int i4, int i5, boolean z) {
        this.A02 = i;
        this.A03 = i2;
        this.A04 = i3;
        this.A05 = i4;
        this.A00 = f;
        this.A07 = playerOrigin;
        this.A08 = z;
        this.A01 = f2;
        this.A06 = i5;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MusicPickerPlayerConfig) {
                MusicPickerPlayerConfig musicPickerPlayerConfig = (MusicPickerPlayerConfig) obj;
                if (this.A02 != musicPickerPlayerConfig.A02 || this.A03 != musicPickerPlayerConfig.A03 || this.A04 != musicPickerPlayerConfig.A04 || this.A05 != musicPickerPlayerConfig.A05 || this.A00 != musicPickerPlayerConfig.A00 || !C24750yX.areEqual(this.A07, musicPickerPlayerConfig.A07) || this.A08 != musicPickerPlayerConfig.A08 || this.A01 != musicPickerPlayerConfig.A01 || this.A06 != musicPickerPlayerConfig.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AbstractC36440HSv.A05(C2N6.A02(C2N6.A04(this.A07, AbstractC36440HSv.A05(((((((this.A02 + 31) * 31) + this.A03) * 31) + this.A04) * 31) + this.A05, this.A00)), this.A08), this.A01) * 31) + this.A06;
    }
}

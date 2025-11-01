package p000X;

import android.graphics.Bitmap;
import android.graphics.RectF;
import com.facebook.videocodec.policy.VideoTranscodeProfileLevelParams;
import com.google.common.base.MoreObjects;
import java.util.List;

/* renamed from: X.OhE, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50932OhE {
    public int A00;
    public VideoTranscodeProfileLevelParams A01;
    public List A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final int A07;
    public final int A08;
    public final int A09;
    public final int A0A;
    public final int A0B;
    public final int A0C;
    public final int A0D;
    public final int A0E;
    public final Bitmap A0F;
    public final RectF A0G;
    public final Op0 A0H;
    public final boolean A0I;
    public final boolean A0J;
    public final boolean A0K;

    public C50932OhE(Bitmap bitmap, RectF rectF, Op0 op0, VideoTranscodeProfileLevelParams videoTranscodeProfileLevelParams, List list, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, boolean z, boolean z2) {
        AbstractC93744aC.A1L(rectF, 9, op0);
        C24750yX.A0G(list, 16);
        this.A0A = i;
        this.A08 = i2;
        this.A09 = i3;
        this.A0D = i4;
        this.A0B = i5;
        this.A0J = z;
        this.A0C = i6;
        this.A07 = i7;
        this.A0G = rectF;
        this.A0H = op0;
        this.A04 = i8;
        this.A00 = i9;
        this.A05 = i10;
        this.A06 = i11;
        this.A01 = videoTranscodeProfileLevelParams;
        this.A02 = list;
        this.A03 = -1;
        this.A0I = false;
        this.A0E = i12;
        this.A0K = z2;
        this.A0F = bitmap;
    }

    public final int A00() {
        VideoTranscodeProfileLevelParams videoTranscodeProfileLevelParams = this.A01;
        return (videoTranscodeProfileLevelParams == null || 1 == videoTranscodeProfileLevelParams.A01) ? this.A04 : this.A00;
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(C50932OhE.class);
        stringHelper.add("sourceWidth", this.A0A);
        stringHelper.add("sourceHeight", this.A08);
        stringHelper.add("sourceRotationDegreesClockwise", this.A09);
        stringHelper.add("targetWidht", this.A0D);
        stringHelper.add("targetHeight", this.A0B);
        stringHelper.add("shouldRetainAspectRatio", this.A0J);
        stringHelper.add("targetRotationDegreesClockwise", this.A0C);
        stringHelper.add("outputRotationDegreesClockwise", this.A07);
        stringHelper.add("cropRectangle", this.A0G);
        stringHelper.add("videoMirroringMode", this.A0H);
        stringHelper.add("baselineBitRate", this.A04);
        stringHelper.add("mainHighBitRate", this.A00);
        stringHelper.add("frameRate", this.A05);
        stringHelper.add("iframeinterval", this.A06);
        stringHelper.add("isAudioTranscodeEnabled", this.A0I);
        stringHelper.add("audioBitrate", this.A03);
        stringHelper.add("videoBitrateMode", this.A0E);
        stringHelper.add("resetAudioVideoTrack", this.A0K);
        stringHelper.add("textureBitmap", this.A0F);
        return C24750yX.A03(stringHelper);
    }
}

package com.facebook.rsys.stream.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165627oS;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C18O;
import p000X.C1RM;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class VideoStreamSendParams {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(39);
    public static long sMcfTypeId;
    public final double bitratePriority;
    public final int maxBitrateBps;
    public final int maxFrameRate;
    public final int minBitrateBps;
    public final double scaleResolutionDownBy;

    public VideoStreamSendParams(int i, int i2, int i3, double d, double d2) {
        AbstractC165627oS.A1Q(Integer.valueOf(i), i2);
        C1RM.A00(Integer.valueOf(i3));
        C1RM.A00(Double.valueOf(d));
        C1RM.A00(Double.valueOf(d2));
        this.maxFrameRate = i;
        this.minBitrateBps = i2;
        this.maxBitrateBps = i3;
        this.bitratePriority = d;
        this.scaleResolutionDownBy = d2;
    }

    public static native VideoStreamSendParams createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof VideoStreamSendParams) {
                VideoStreamSendParams videoStreamSendParams = (VideoStreamSendParams) obj;
                if (this.maxFrameRate != videoStreamSendParams.maxFrameRate || this.minBitrateBps != videoStreamSendParams.minBitrateBps || this.maxBitrateBps != videoStreamSendParams.maxBitrateBps || this.bitratePriority != videoStreamSendParams.bitratePriority || this.scaleResolutionDownBy != videoStreamSendParams.scaleResolutionDownBy) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A02(Double.doubleToLongBits(this.scaleResolutionDownBy), AnonymousClass002.A01(Double.doubleToLongBits(this.bitratePriority), (((((527 + this.maxFrameRate) * 31) + this.minBitrateBps) * 31) + this.maxBitrateBps) * 31));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoStreamSendParams{maxFrameRate=");
        sbA0k.append(this.maxFrameRate);
        sbA0k.append(",minBitrateBps=");
        sbA0k.append(this.minBitrateBps);
        sbA0k.append(",maxBitrateBps=");
        sbA0k.append(this.maxBitrateBps);
        sbA0k.append(",bitratePriority=");
        sbA0k.append(this.bitratePriority);
        sbA0k.append(",scaleResolutionDownBy=");
        sbA0k.append(this.scaleResolutionDownBy);
        return C18O.A0n(sbA0k);
    }
}

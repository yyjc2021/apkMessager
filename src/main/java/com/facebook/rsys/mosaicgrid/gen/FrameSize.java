package com.facebook.rsys.mosaicgrid.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165627oS;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class FrameSize {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(21);
    public static long sMcfTypeId;
    public final int height;
    public final int width;

    public FrameSize(int i, int i2) {
        AbstractC165627oS.A1Q(Integer.valueOf(i), i2);
        this.width = i;
        this.height = i2;
    }

    public static native FrameSize createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof FrameSize) {
                FrameSize frameSize = (FrameSize) obj;
                if (this.width != frameSize.width || this.height != frameSize.height) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((527 + this.width) * 31) + this.height;
    }

    public String toString() {
        return AbstractC10760Rg.A0q("FrameSize{width=", ",height=", "}", this.width, this.height);
    }
}

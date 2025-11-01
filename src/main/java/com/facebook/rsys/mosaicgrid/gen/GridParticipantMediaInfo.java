package com.facebook.rsys.mosaicgrid.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C1RM;
import p000X.C51284OpR;
import p000X.InterfaceC881448s;

/* loaded from: classes10.dex */
public class GridParticipantMediaInfo {
    public static InterfaceC881448s CONVERTER = C51284OpR.A00(22);
    public static long sMcfTypeId;
    public final boolean isMosaicGridCapable;
    public final FrameSize videoSize;

    public GridParticipantMediaInfo(boolean z, FrameSize frameSize) {
        AbstractC165607oQ.A1W(z);
        C1RM.A00(frameSize);
        this.isMosaicGridCapable = z;
        this.videoSize = frameSize;
    }

    public static native GridParticipantMediaInfo createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof GridParticipantMediaInfo) {
                GridParticipantMediaInfo gridParticipantMediaInfo = (GridParticipantMediaInfo) obj;
                if (this.isMosaicGridCapable != gridParticipantMediaInfo.isMosaicGridCapable || !this.videoSize.equals(gridParticipantMediaInfo.videoSize)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.videoSize, (527 + (this.isMosaicGridCapable ? 1 : 0)) * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("GridParticipantMediaInfo{isMosaicGridCapable=");
        sbA0k.append(this.isMosaicGridCapable);
        sbA0k.append(",videoSize=");
        return AbstractC165637oT.A0v(this.videoSize, sbA0k);
    }
}

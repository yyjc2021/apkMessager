package com.facebook.rsys.mosaicgrid.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.Map;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.C187028r1;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class MosaicGridModel {
    public static InterfaceC881448s CONVERTER = new C187028r1(59);
    public static long sMcfTypeId;
    public final Map gridParticipants;

    public MosaicGridModel(Map map) {
        this.gridParticipants = map;
    }

    public static native MosaicGridModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MosaicGridModel) {
                Map map = this.gridParticipants;
                Map map2 = ((MosaicGridModel) obj).gridParticipants;
                if (map != null ? !map.equals(map2) : map2 != null) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        Map map = this.gridParticipants;
        return 527 + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MosaicGridModel{gridParticipants=");
        return AbstractC165637oT.A0v(this.gridParticipants, sbA0k);
    }
}

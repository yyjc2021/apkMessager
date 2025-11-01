package com.facebook.rsys.screenshare.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.HashSet;
import java.util.Map;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C187158rI;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class PeerScreenShareStates {
    public static InterfaceC881448s CONVERTER = C187158rI.A00(56);
    public static long sMcfTypeId;
    public final HashSet screenSharingPeers;
    public final Map screenSharingSourcePerUserId;

    public PeerScreenShareStates(HashSet hashSet, Map map) {
        C1RM.A00(hashSet);
        this.screenSharingPeers = hashSet;
        this.screenSharingSourcePerUserId = map;
    }

    public static native PeerScreenShareStates createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof PeerScreenShareStates) {
                PeerScreenShareStates peerScreenShareStates = (PeerScreenShareStates) obj;
                if (this.screenSharingPeers.equals(peerScreenShareStates.screenSharingPeers)) {
                    Map map = this.screenSharingSourcePerUserId;
                    Map map2 = peerScreenShareStates.screenSharingSourcePerUserId;
                    if (map != null ? !map.equals(map2) : map2 != null) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA03 = AnonymousClass002.A03(this.screenSharingPeers, 527);
        Map map = this.screenSharingSourcePerUserId;
        return iA03 + (map == null ? 0 : map.hashCode());
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PeerScreenShareStates{screenSharingPeers=");
        sbA0k.append(this.screenSharingPeers);
        sbA0k.append(",screenSharingSourcePerUserId=");
        return AbstractC165637oT.A0v(this.screenSharingSourcePerUserId, sbA0k);
    }
}

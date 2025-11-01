package com.facebook.rsys.call.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C18N;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class ParticipantMediaState {
    public static InterfaceC881448s CONVERTER = new C187028r1(17);
    public static long sMcfTypeId;
    public final ArrayList audioStreams;
    public final ArrayList videoStreams;

    public ParticipantMediaState(ArrayList arrayList, ArrayList arrayList2) {
        if (arrayList == null) {
            C1RM.A00(arrayList);
        } else {
            if (arrayList2 != null) {
                this.videoStreams = arrayList;
                this.audioStreams = arrayList2;
                return;
            }
            C1RM.A00(arrayList2);
        }
        throw C0RU.createAndThrow();
    }

    public static native ParticipantMediaState createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ParticipantMediaState) {
                ParticipantMediaState participantMediaState = (ParticipantMediaState) obj;
                if (!this.videoStreams.equals(participantMediaState.videoStreams) || !this.audioStreams.equals(participantMediaState.audioStreams)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.audioStreams, AnonymousClass002.A03(this.videoStreams, 527));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ParticipantMediaState{videoStreams=");
        sbA0k.append(this.videoStreams);
        sbA0k.append(",audioStreams=");
        return AbstractC165637oT.A0v(this.audioStreams, sbA0k);
    }
}

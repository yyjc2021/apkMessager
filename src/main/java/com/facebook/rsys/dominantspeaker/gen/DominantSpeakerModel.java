package com.facebook.rsys.dominantspeaker.gen;

import com.facebook.djinni.msys.infra.McfReference;
import java.util.ArrayList;
import p000X.AbstractC165637oT;
import p000X.AnonymousClass001;
import p000X.C187028r1;
import p000X.C18N;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class DominantSpeakerModel {
    public static InterfaceC881448s CONVERTER = new C187028r1(40);
    public static long sMcfTypeId;
    public final String dominantSpeakerUserId;
    public final ArrayList recentDominantSpeakerUserIds;

    public DominantSpeakerModel(String str, ArrayList arrayList) {
        C1RM.A00(str);
        C1RM.A00(arrayList);
        this.dominantSpeakerUserId = str;
        this.recentDominantSpeakerUserIds = arrayList;
    }

    public static native DominantSpeakerModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DominantSpeakerModel) {
                DominantSpeakerModel dominantSpeakerModel = (DominantSpeakerModel) obj;
                if (!this.dominantSpeakerUserId.equals(dominantSpeakerModel.dominantSpeakerUserId) || !this.recentDominantSpeakerUserIds.equals(dominantSpeakerModel.recentDominantSpeakerUserIds)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.recentDominantSpeakerUserIds, AnonymousClass001.A04(this.dominantSpeakerUserId, 527));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DominantSpeakerModel{dominantSpeakerUserId=");
        sbA0k.append(this.dominantSpeakerUserId);
        sbA0k.append(",recentDominantSpeakerUserIds=");
        return AbstractC165637oT.A0v(this.recentDominantSpeakerUserIds, sbA0k);
    }
}

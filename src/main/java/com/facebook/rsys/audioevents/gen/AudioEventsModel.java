package com.facebook.rsys.audioevents.gen;

import com.facebook.djinni.msys.infra.McfReference;
import p000X.AbstractC165647oU;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C187028r1;
import p000X.C1RM;
import p000X.InterfaceC881448s;

/* loaded from: classes5.dex */
public class AudioEventsModel {
    public static InterfaceC881448s CONVERTER = C187028r1.A00(12);
    public static long sMcfTypeId;
    public final boolean hasAudioPlayed;
    public final int latestAudioEvent;

    public AudioEventsModel(int i, boolean z) {
        Object objValueOf = Integer.valueOf(i);
        if (objValueOf == null || (objValueOf = Boolean.valueOf(z)) == null) {
            C1RM.A00(objValueOf);
            throw C0RU.createAndThrow();
        }
        this.latestAudioEvent = i;
        this.hasAudioPlayed = z;
    }

    public static native AudioEventsModel createFromMcfType(McfReference mcfReference);

    public static native long nativeGetMcfTypeId();

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AudioEventsModel) {
                AudioEventsModel audioEventsModel = (AudioEventsModel) obj;
                if (this.latestAudioEvent != audioEventsModel.latestAudioEvent || this.hasAudioPlayed != audioEventsModel.hasAudioPlayed) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((527 + this.latestAudioEvent) * 31) + (this.hasAudioPlayed ? 1 : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AudioEventsModel{latestAudioEvent=");
        sbA0k.append(this.latestAudioEvent);
        sbA0k.append(",hasAudioPlayed=");
        return AbstractC165647oU.A0c(sbA0k, this.hasAudioPlayed);
    }
}

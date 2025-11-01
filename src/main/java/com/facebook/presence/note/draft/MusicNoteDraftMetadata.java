package com.facebook.presence.note.draft;

import com.facebook.presence.note.music.lyrics.LyricsEntry;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import kotlinx.serialization.Serializable;
import p000X.AbstractC22364AkP;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C36163HHc;
import p000X.C47R;

@Serializable
/* loaded from: classes7.dex */
public final class MusicNoteDraftMetadata extends C0JW {
    public static final Companion Companion = new Companion();
    public long A00;
    public LyricsEntry A01;
    public MusicData A02;

    public final class Companion {
        public final C47R serializer() {
            return C36163HHc.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MusicNoteDraftMetadata) {
                MusicNoteDraftMetadata musicNoteDraftMetadata = (MusicNoteDraftMetadata) obj;
                if (!C24750yX.areEqual(this.A02, musicNoteDraftMetadata.A02) || this.A00 != musicNoteDraftMetadata.A00 || !C24750yX.areEqual(this.A01, musicNoteDraftMetadata.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC22364AkP.A00(this.A00, C18N.A06(this.A02)) + AnonymousClass001.A00(this.A01);
    }
}

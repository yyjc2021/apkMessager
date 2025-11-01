package com.facebook.presence.note.draft;

import com.facebook.presence.api.model.GIFMetadata;
import java.util.List;
import kotlinx.serialization.Serializable;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C0JW;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C2WP;
import p000X.C36164HHd;
import p000X.C47R;
import p000X.HH3;

@Serializable
/* loaded from: classes7.dex */
public final class NotesSavedDraft extends C0JW {
    public long A00;
    public GIFMetadata A01;
    public MusicNoteDraftMetadata A02;
    public String A03;
    public List A04;
    public static final Companion Companion = new Companion();
    public static final C47R[] A05 = {null, null, null, null, new C2WP(HH3.A00)};

    public final class Companion {
        public final C47R serializer() {
            return C36164HHd.A00;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof NotesSavedDraft) {
                NotesSavedDraft notesSavedDraft = (NotesSavedDraft) obj;
                if (this.A00 != notesSavedDraft.A00 || !C24750yX.areEqual(this.A03, notesSavedDraft.A03) || !C24750yX.areEqual(this.A01, notesSavedDraft.A01) || !C24750yX.areEqual(this.A02, notesSavedDraft.A02) || !C24750yX.areEqual(this.A04, notesSavedDraft.A04)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AbstractC22358AkJ.A03(this.A00) + C18P.A05(this.A03)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A04);
    }
}

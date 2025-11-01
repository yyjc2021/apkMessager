package p000X;

import com.facebook.presence.note.settings.model.NotesAudienceControlType;

/* renamed from: X.Cfl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26562Cfl {
    public static final String A00(NotesAudienceControlType notesAudienceControlType) {
        C24750yX.A0G(notesAudienceControlType, 0);
        int iOrdinal = notesAudienceControlType.ordinal();
        if (iOrdinal == 0) {
            return "FRIENDS";
        }
        if (iOrdinal == 1) {
            return "CONTACTS";
        }
        if (iOrdinal == 2) {
            return "CUSTOM";
        }
        if (iOrdinal == 3) {
            return "META_INTERNAL";
        }
        if (iOrdinal == 4) {
            return "PUBLIC";
        }
        throw C18N.A16();
    }
}

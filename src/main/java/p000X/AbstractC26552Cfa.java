package p000X;

import com.facebook.presence.note.settings.model.NotesAudienceControlType;

/* renamed from: X.Cfa, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26552Cfa {
    public static final EnumC26005CNf A00(NotesAudienceControlType notesAudienceControlType) {
        C24750yX.A0G(notesAudienceControlType, 0);
        int iOrdinal = notesAudienceControlType.ordinal();
        if (iOrdinal == 0) {
            return EnumC26005CNf.FRIENDS;
        }
        if (iOrdinal == 1) {
            return EnumC26005CNf.FRIENDS_AND_CONNECTIONS;
        }
        if (iOrdinal == 2 || iOrdinal == 3) {
            return EnumC26005CNf.CUSTOM;
        }
        if (iOrdinal == 4) {
            return EnumC26005CNf.PUBLIC;
        }
        throw C18N.A16();
    }
}

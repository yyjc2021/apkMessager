package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.google.common.collect.ImmutableList;

/* loaded from: classes6.dex */
public interface EB7 {
    void ANa(long j);

    Object ANc(FbUserSession fbUserSession, Note note, InterfaceC09350Kg interfaceC09350Kg);

    Object ATX(NotesAudienceListType notesAudienceListType, InterfaceC09350Kg interfaceC09350Kg);

    Object ATj(InterfaceC09350Kg interfaceC09350Kg, long j);

    Object ATk(InterfaceC09350Kg interfaceC09350Kg, long j);

    Object ATl(InterfaceC09350Kg interfaceC09350Kg);

    Object ATm(InterfaceC09350Kg interfaceC09350Kg);

    Note B2P(Long l);

    void CmL(HOJ hoj);

    Object D1o(EnumC81683qh enumC81683qh, C31740Erf c31740Erf, NotesAudienceControlType notesAudienceControlType, String str, InterfaceC09350Kg interfaceC09350Kg);

    Object D1p(EnumC25957CLd enumC25957CLd, String str, InterfaceC09350Kg interfaceC09350Kg, long j);

    void DGu(HOJ hoj);

    Object DHr(NotesAudienceListType notesAudienceListType, ImmutableList immutableList, InterfaceC09350Kg interfaceC09350Kg);
}

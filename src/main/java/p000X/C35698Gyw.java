package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gyw */
/* loaded from: classes7.dex */
public final class C35698Gyw implements EB7 {
    @Override // p000X.EB7
    public void ANa(long j) {
    }

    @Override // p000X.EB7
    public Object ANc(FbUserSession fbUserSession, Note note, InterfaceC09350Kg interfaceC09350Kg) {
        long j = note.A05;
        C32308FAk c32308FAk = new C32308FAk();
        c32308FAk.A00 = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32308FAk;
    }

    @Override // p000X.EB7
    public Object ATX(NotesAudienceListType notesAudienceListType, InterfaceC09350Kg interfaceC09350Kg) {
        return null;
    }

    @Override // p000X.EB7
    public Object ATj(InterfaceC09350Kg interfaceC09350Kg, long j) {
        return null;
    }

    @Override // p000X.EB7
    public Object ATk(InterfaceC09350Kg interfaceC09350Kg, long j) {
        return null;
    }

    @Override // p000X.EB7
    public Object ATl(InterfaceC09350Kg interfaceC09350Kg) {
        return C17700kr.A00;
    }

    @Override // p000X.EB7
    public Object ATm(InterfaceC09350Kg interfaceC09350Kg) {
        return C0Es.A00;
    }

    @Override // p000X.EB7
    public Note B2P(Long l) {
        return null;
    }

    @Override // p000X.EB7
    public void CmL(HOJ hoj) {
    }

    @Override // p000X.EB7
    public Object D1o(EnumC81683qh enumC81683qh, C31740Erf c31740Erf, NotesAudienceControlType notesAudienceControlType, String str, InterfaceC09350Kg interfaceC09350Kg) {
        C32310FAm c32310FAm = new C32310FAm();
        c32310FAm.A00 = c31740Erf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c32310FAm;
    }

    @Override // p000X.EB7
    public Object D1p(EnumC25957CLd enumC25957CLd, String str, InterfaceC09350Kg interfaceC09350Kg, long j) {
        return C0Es.A00;
    }

    @Override // p000X.EB7
    public void DGu(HOJ hoj) {
    }

    @Override // p000X.EB7
    public Object DHr(NotesAudienceListType notesAudienceListType, ImmutableList immutableList, InterfaceC09350Kg interfaceC09350Kg) {
        return C18N.A0g();
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.presence.note.settings.model.NotesAudienceControlType;
import com.facebook.presence.note.settings.model.NotesAudienceListType;

/* renamed from: X.5yE */
/* loaded from: classes4.dex */
public final class C126815yE {
    public static final C28061Ce A02;
    public static final C28061Ce A03;
    public static final C28061Ce A04;
    public static final C28061Ce A05;
    public static final C28061Ce A06;
    public static final C28061Ce A07;
    public FbUserSession A00;
    public C273418w A01;

    static {
        C28061Ce c28061Ce = AbstractC28041Cc.A0C;
        A04 = c28061Ce.A06("notes_selected_audience");
        A03 = c28061Ce.A06("notes_custom_audience_count");
        A02 = c28061Ce.A06("notes_blocked_audience_count");
        A06 = c28061Ce.A06("notes_expiration_hours");
        A07 = c28061Ce.A06("notes_tray_reaction_last_seen_timestamp");
        A05 = c28061Ce.A06("notes_draft");
    }

    public final int A00() {
        return C273418w.A0B(this.A01).Atr(C28061Ce.A01.A03(A06, ((FbUserSessionImpl) this.A00).A00), 24);
    }

    public final NotesAudienceControlType A01() {
        NotesAudienceControlType notesAudienceControlType;
        C271918d c271918dA00 = C271918d.A00(68418);
        FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(this.A01);
        C28081Cg c28081Cg = C28061Ce.A01;
        C28061Ce c28061Ce = A04;
        FbUserSession fbUserSession = this.A00;
        C28061Ce c28061CeA03 = c28081Cg.A03(c28061Ce, ((FbUserSessionImpl) fbUserSession).A00);
        NotesAudienceControlType notesAudienceControlType2 = NotesAudienceControlType.A04;
        Integer numValueOf = Integer.valueOf(fbSharedPreferencesA0B.Atr(c28061CeA03, notesAudienceControlType2.value));
        NotesAudienceControlType[] notesAudienceControlTypeArrValues = NotesAudienceControlType.values();
        int length = notesAudienceControlTypeArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                notesAudienceControlType = null;
                break;
            }
            notesAudienceControlType = notesAudienceControlTypeArrValues[i];
            int i2 = notesAudienceControlType.value;
            if (numValueOf != null && i2 == numValueOf.intValue()) {
                break;
            }
            i++;
        }
        if (notesAudienceControlType == NotesAudienceControlType.A06) {
            c271918dA00.get();
            if (!C18N.A1X(C1CO.A05(fbUserSession), 72340576553145875L)) {
                return notesAudienceControlType2;
            }
        } else if (notesAudienceControlType == null) {
            return notesAudienceControlType2;
        }
        return notesAudienceControlType;
    }

    public final void A02(NotesAudienceControlType notesAudienceControlType) {
        C48c c48cEdit = C273418w.A0B(this.A01).edit();
        c48cEdit.Ck8(C28061Ce.A01.A03(A04, ((FbUserSessionImpl) this.A00).A00), notesAudienceControlType.value);
        c48cEdit.commit();
    }

    public final void A03(NotesAudienceListType notesAudienceListType, int i) {
        C24750yX.A0G(notesAudienceListType, 1);
        C48c c48cEdit = C273418w.A0B(this.A01).edit();
        c48cEdit.Ck8(C28061Ce.A01.A03(notesAudienceListType == NotesAudienceListType.A02 ? A03 : A02, ((FbUserSessionImpl) this.A00).A00), i);
        c48cEdit.commit();
    }

    public final void A04(String str) {
        C48c c48cEdit = C273418w.A0B(this.A01).edit();
        c48cEdit.CkF(C28061Ce.A01.A03(A05, ((FbUserSessionImpl) this.A00).A00), str);
        c48cEdit.commitImmediately();
    }
}

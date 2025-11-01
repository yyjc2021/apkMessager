package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.note.draft.NotesSavedDraft;
import java.util.List;

/* renamed from: X.3qJ */
/* loaded from: classes3.dex */
public final class C81453qJ {
    public NotesSavedDraft A00;
    public boolean A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;

    public C81453qJ(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 83208);
        this.A04 = C273318u.A00(68418);
        this.A06 = C273318u.A00(83299);
        this.A03 = C273518x.A00(131160);
    }

    public static final void A00(C81453qJ c81453qJ) {
        c81453qJ.A00 = null;
        ((C126815yE) C273418w.A0D(c81453qJ.A05)).A04(null);
    }

    public final void A01(Context context, NotesSavedDraft notesSavedDraft, boolean z) {
        C24750yX.A0G(notesSavedDraft, 0);
        if (C24750yX.areEqual(this.A00, notesSavedDraft)) {
            return;
        }
        try {
            C5I5 c5i5 = C5I4.A03;
            C47R[] c47rArr = NotesSavedDraft.A05;
            ((C126815yE) C273418w.A0D(this.A05)).A04(c5i5.A01(notesSavedDraft, C36164HHd.A00));
            this.A00 = notesSavedDraft;
            if (context == null || !z) {
                return;
            }
            C273418w.A0G(this.A06);
            D16.A00(context, C18N.A0t(context, 2132021823));
        } catch (C79363mS e) {
            e.getMessage();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A02(NotesSavedDraft notesSavedDraft, boolean z) {
        List list;
        if (z && notesSavedDraft.A02 == null && notesSavedDraft.A01 == null) {
            String str = notesSavedDraft.A03;
            if (str != null) {
                int length = str.length();
                C273418w.A0G(this.A04);
                if (length >= ((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxU(C1DO.A0A, 72622051533194173L))) {
                }
            }
            A00(this);
        } else {
            String str2 = notesSavedDraft.A03;
            if ((str2 == null || str2.length() == 0) && notesSavedDraft.A01 == null && notesSavedDraft.A02 == null && ((list = notesSavedDraft.A04) == null || list.isEmpty())) {
                A00(this);
            } else {
                NotesSavedDraft notesSavedDraft2 = this.A00;
                if (!C24750yX.areEqual(notesSavedDraft2 != null ? notesSavedDraft2.A03 : null, notesSavedDraft.A03)) {
                    return true;
                }
                NotesSavedDraft notesSavedDraft3 = this.A00;
                if (!C24750yX.areEqual(notesSavedDraft3 != null ? notesSavedDraft3.A01 : null, notesSavedDraft.A01)) {
                    return true;
                }
                NotesSavedDraft notesSavedDraft4 = this.A00;
                if (!C24750yX.areEqual(notesSavedDraft4 != null ? notesSavedDraft4.A02 : null, notesSavedDraft.A02)) {
                    return true;
                }
                NotesSavedDraft notesSavedDraft5 = this.A00;
                if (!C24750yX.areEqual(notesSavedDraft5 != null ? notesSavedDraft5.A04 : null, notesSavedDraft.A04)) {
                    return true;
                }
            }
        }
        return false;
    }
}

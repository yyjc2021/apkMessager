package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.note.draft.NotesSavedDraft;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DaE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28422DaE implements InterfaceC30531Og {
    public final C81453qJ A00;
    public final FbUserSession A01;

    @NeverInline
    public C28422DaE(FbUserSession fbUserSession) {
        this.A01 = fbUserSession;
        this.A00 = (C81453qJ) C1C7.A05(fbUserSession, 83222);
    }

    @Override // p000X.InterfaceC30531Og
    public void BUn(InterfaceC872644c interfaceC872644c, String str) {
        C24750yX.A0G(str, 1);
        if (!str.equals("com.facebook.xapp.messaging.events.common.lifecycle.OnCreate")) {
            throw C18P.A0c(str);
        }
        C81453qJ c81453qJ = this.A00;
        C273418w.A0G(c81453qJ.A04);
        if (C35791gc.A00(false) != AbstractC26549CfX.A00(C0RG.A00)) {
            C126815yE c126815yE = (C126815yE) C273418w.A0D(c81453qJ.A05);
            C28061Ce c28061Ce = C126815yE.A05;
            String strBGH = C273418w.A0B(c126815yE.A01).BGH(AbstractC22356AkH.A0a(C28061Ce.A01, C126815yE.A05, c126815yE.A00));
            if (strBGH == null || strBGH.length() == 0) {
                c81453qJ.A00 = null;
                return;
            }
            try {
                C5I5 c5i5 = C5I4.A03;
                C47R[] c47rArr = NotesSavedDraft.A05;
                Object objA00 = c5i5.A00(strBGH, C36164HHd.A00);
                C24750yX.A0K(objA00, "null cannot be cast to non-null type com.facebook.presence.note.draft.NotesSavedDraft");
                c81453qJ.A00 = (NotesSavedDraft) objA00;
            } catch (C79363mS e) {
                C81453qJ.A00(c81453qJ);
                e.getMessage();
            }
        }
    }
}

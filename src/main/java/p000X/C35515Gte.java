package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.api.model.Note;

/* renamed from: X.Gte, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35515Gte implements InterfaceC36322HNx {
    public final /* synthetic */ int A00;
    public final /* synthetic */ Context A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ BT1 A03;
    public final /* synthetic */ Note A04;
    public final /* synthetic */ BS3 A05;
    public final /* synthetic */ C27753D2o A06;

    public C35515Gte(Context context, FbUserSession fbUserSession, BT1 bt1, Note note, BS3 bs3, C27753D2o c27753D2o, int i) {
        this.A06 = c27753D2o;
        this.A01 = context;
        this.A02 = fbUserSession;
        this.A04 = note;
        this.A05 = bs3;
        this.A03 = bt1;
        this.A00 = i;
    }

    @Override // p000X.InterfaceC36322HNx
    public final void CIh(InterfaceC36411HRl interfaceC36411HRl) {
        String str;
        C24750yX.A0G(interfaceC36411HRl, 0);
        C27753D2o c27753D2o = this.A06;
        Context context = this.A01;
        FbUserSession fbUserSession = this.A02;
        int iAs9 = interfaceC36411HRl.As9();
        Note note = this.A04;
        BS3 bs3 = this.A05;
        BT1 bt1 = this.A03;
        int i = this.A00;
        if (iAs9 == 76) {
            C27753D2o.A00(fbUserSession, note, bs3, i, true);
            str = "POSITIVE";
        } else {
            if (iAs9 != 77) {
                return;
            }
            C27753D2o.A00(fbUserSession, note, bs3, i, false);
            str = "NEGATIVE";
        }
        LEO leo = new LEO("com.bloks.www.fb.ai_comments.feedback.frx.controller", AbstractC165637oT.A10("feedback_type", str, C18N.A17("suggestion_id", bt1.A00), C18N.A17(AbstractC22351AkC.A00(15), bt1.A01), C18N.A17("location", "messenger_note")));
        LEM.A00(context, fbUserSession, new C45153LTt(context, 0), (LEM) C272118f.A01(131715), leo, C05A.A0E());
        D5Q d5q = c27753D2o.A00;
        if (d5q != null) {
            d5q.A01();
        }
        c27753D2o.A00 = null;
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.google.common.collect.ImmutableList;

/* renamed from: X.CvX */
/* loaded from: classes6.dex */
public final class C27463CvX {
    public final /* synthetic */ C23365B5l A00;

    public C27463CvX(C23365B5l c23365B5l) {
        this.A00 = c23365B5l;
    }

    public void A00(ImmutableList immutableList) {
        C23365B5l c23365B5l = this.A00;
        LithoView lithoView = c23365B5l.A02;
        String str = "lithoView";
        if (lithoView != null) {
            C41681s6 c41681s6A0O = AbstractC22352AkD.A0O(lithoView);
            C26u c26uA00 = C26D.A00(c41681s6A0O);
            c26uA00.A0K();
            C31881Euy c31881EuyA05 = C32014Exa.A05(c41681s6A0O);
            FbUserSession fbUserSession = c23365B5l.A01;
            if (fbUserSession != null) {
                c31881EuyA05.A2R(fbUserSession);
                c31881EuyA05.A01.A02 = c23365B5l.A00;
                c31881EuyA05.A0K();
                c31881EuyA05.A2S(immutableList);
                c26uA00.A2O(c31881EuyA05);
                lithoView.A11(c26uA00.A00);
                return;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}

package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.p116ui.emoji.model.Emoji;
import com.google.common.collect.ImmutableList;

/* renamed from: X.7w7 */
/* loaded from: classes5.dex */
public final class C169537w7 {
    public static final CallerContext A04 = CallerContext.A0B("MessengerRecentEmojisManager");
    public C47g A00;
    public AbstractC45222La6 A01;
    public final C273418w A02 = C273318u.A00(65947);
    public final C273418w A03 = AbstractC165607oQ.A0K();

    public void A00(FbUserSession fbUserSession, Emoji emoji) {
        boolean zA0V = C24750yX.A0V(fbUserSession, emoji);
        BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) C273418w.A0D(this.A02);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("emoji", emoji);
        C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, A04, blueServiceOperationFactory, C18M.A00(16), 563396202), zA0V);
    }

    public void A01(FbUserSession fbUserSession, InterfaceC22055Aer interfaceC22055Aer) {
        C24750yX.A0G(fbUserSession, 0);
        ImmutableList immutableListSubList = ((C7z8) C1C7.A05(fbUserSession, 68482)).A00;
        if (immutableListSubList != null) {
            if (immutableListSubList.size() > 18) {
                immutableListSubList = immutableListSubList.subList(0, 18);
                C24750yX.A0C(immutableListSubList);
            }
            interfaceC22055Aer.C5J(immutableListSubList);
            return;
        }
        C1EZ c1ezA00 = C1ER.A00(C1EO.A00(C18N.A0G(), fbUserSession, A04, (BlueServiceOperationFactory) C273418w.A0D(this.A02), "fetch_recent_emoji", -1624200477), true);
        C24750yX.A0C(c1ezA00);
        C9Cs c9Cs = new C9Cs(interfaceC22055Aer, this);
        this.A00 = c1ezA00;
        this.A01 = c9Cs;
        C273418w.A0J(this.A03, c9Cs, c1ezA00);
    }
}

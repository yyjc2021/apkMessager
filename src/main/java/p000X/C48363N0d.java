package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.highlightstab.model.HighlightsReactionContent;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.N0d, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48363N0d {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public HighlightsFeedContent A05;

    public static final void A00(C48363N0d c48363N0d, ThreadKey threadKey, Integer num, String str, String str2, long j) {
        threadKey.A0x();
        C48521N8o c48521N8o = C48521N8o.A00;
        C46268LvK c46268LvK = (C46268LvK) AbstractC29061Hl.A04(c48363N0d.A00, c48363N0d.A01, 99767);
        C18P.A1K(num, c46268LvK);
        MY7 my7 = (MY7) C273418w.A0D(c48363N0d.A03);
        FbUserSession fbUserSession = c48363N0d.A01;
        Context context = c48363N0d.A00;
        C24750yX.A0I(fbUserSession, context);
        C179048bI c179048bI = (C179048bI) AbstractC93754aD.A0m(my7.A01, fbUserSession, 115224);
        c46268LvK.A00(new NsY(c48521N8o, c48363N0d, threadKey, new NsR(context, fbUserSession, c48521N8o, my7, c179048bI.A01(str, str2), c179048bI, str2, str), c46268LvK, num, str, str2, j), str);
    }

    public final void A01(ThreadKey threadKey, String str, String str2, long j) {
        AbstractC93764aE.A13(str, threadKey, str2);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (HighlightsReactionContent highlightsReactionContent : this.A05.A0m) {
            if (highlightsReactionContent.A04) {
                arrayListA0t.add(highlightsReactionContent.A03);
            }
        }
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            String str3 = (String) it.next();
            if (C24750yX.areEqual(str3, str)) {
                ((C22711AqC) C273418w.A0D(this.A02)).A00(this.A00).A0H(this.A05, null);
                C24750yX.A0G(str3, 0);
                A00(this, threadKey, C0RG.A01, str3, str2, j);
                return;
            }
        }
        ((C22711AqC) C273418w.A0D(this.A02)).A00(this.A00).A0H(this.A05, str);
        A00(this, threadKey, C0RG.A00, str, str2, j);
    }
}

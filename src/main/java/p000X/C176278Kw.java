package p000X;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Collections;
import java.util.HashSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Kw */
/* loaded from: classes5.dex */
public final class C176278Kw extends C8r3 {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public AbstractC190188xX A03;
    public AbstractC201249gl A04;
    public AbstractC190198xY A05;
    public C4JB A06;
    public AbstractC200829fv A07;

    public static final void A00(C176278Kw c176278Kw) {
        C208039uB c208039uB;
        Point point = AbstractC165617oR.A0O(c176278Kw.A02).A01;
        if (point.x == 0 || point.y == 0) {
            return;
        }
        boolean z = true;
        if (C8r3.A0S(c176278Kw) && ((View) ((InterfaceC22308AjV) C8r3.A0N(c176278Kw))).getResources().getConfiguration().orientation != 1) {
            z = false;
        }
        FbUserSession fbUserSession = c176278Kw.A01;
        Context context = c176278Kw.A00;
        AbstractC198729aC abstractC198729aC = ((C8HR) AbstractC29061Hl.A04(context, fbUserSession, 66483)).A00;
        Rect rectAcO = ((abstractC198729aC instanceof C8HS) && z) ? ((C8HS) abstractC198729aC).A00.AcO() : null;
        C8J7 c8j7 = (C8J7) AbstractC29061Hl.A04(context, fbUserSession, 66071);
        C40601pw c40601pw = (C40601pw) AbstractC29061Hl.A04(context, fbUserSession, 68132);
        C8QA c8qa = (C8QA) AbstractC29061Hl.A04(context, fbUserSession, 67469);
        if (C8r3.A0T(c176278Kw)) {
            C21228ADj c21228ADj = (C21228ADj) C8r3.A0O(c176278Kw);
            c208039uB = new C208039uB();
            c208039uB.A04 = AnonymousClass001.A0x();
            C2N6.A06(c21228ADj);
            c208039uB.A02 = c21228ADj.A02;
            c208039uB.A05 = c21228ADj.A05;
            c208039uB.A06 = c21228ADj.A06;
            c208039uB.A01 = c21228ADj.A01;
            c208039uB.A00 = c21228ADj.A00;
            c208039uB.A03 = c21228ADj.A03;
            c208039uB.A04 = C18N.A0y(c21228ADj.A04);
        } else {
            c208039uB = new C208039uB();
        }
        Rect rect = c8j7.A06;
        c208039uB.A03 = rect;
        C2N6.A07(rect, "windowInsetsPadding");
        if (!c208039uB.A04.contains("windowInsetsPadding")) {
            HashSet hashSetA0y = C18N.A0y(c208039uB.A04);
            c208039uB.A04 = hashSetA0y;
            hashSetA0y.add("windowInsetsPadding");
        }
        c208039uB.A06 = c40601pw.A05();
        c208039uB.A05 = c8qa.A08;
        c208039uB.A00 = ((C8HQ) ((InterfaceC22287Aj7) AbstractC29061Hl.A04(c176278Kw.A00, c176278Kw.A01, 66477))).A07;
        c208039uB.A01 = point;
        if (!c208039uB.A04.contains("mediaGridSize")) {
            HashSet hashSetA0y2 = C18N.A0y(c208039uB.A04);
            c208039uB.A04 = hashSetA0y2;
            hashSetA0y2.add("mediaGridSize");
        }
        c208039uB.A02 = rectAcO;
        C21228ADj c21228ADj2 = new C21228ADj();
        c21228ADj2.A02 = rectAcO;
        c21228ADj2.A05 = c208039uB.A05;
        c21228ADj2.A06 = c208039uB.A06;
        c21228ADj2.A07 = z;
        c21228ADj2.A01 = c208039uB.A01;
        c21228ADj2.A00 = c208039uB.A00;
        c21228ADj2.A03 = c208039uB.A03;
        c21228ADj2.A04 = Collections.unmodifiableSet(c208039uB.A04);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c176278Kw.A0a(c21228ADj2);
    }
}

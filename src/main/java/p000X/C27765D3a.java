package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* renamed from: X.D3a */
/* loaded from: classes6.dex */
public final class C27765D3a {
    public static final C27794D4n A0A = new C27794D4n();
    public Context A00;
    public FbUserSession A01;
    public InterfaceC17960lN A02;
    public C0Js A03;
    public C2DT A04;
    public C273418w A05;
    public C273418w A06;
    public C37781kC A07;
    public ExecutorService A08;
    public C0K4 A09;

    static {
        Map map = C08O.A03;
        C24750yX.A0K(AbstractC069208n.A01(C27765D3a.class), "null cannot be cast to non-null type kotlin.String");
    }

    public static final int A00(HighlightsFeedContent highlightsFeedContent) {
        DB4 db4 = DB4.A00;
        CLU cluA00 = AbstractC27691D0a.A00(highlightsFeedContent);
        return (cluA00 == null || !cluA00.equals(CLU.A05)) ? 3005 : 3004;
    }
}

package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes10.dex */
public final class RYX implements InterfaceC12750aj {
    public static R7L A03;
    public Context A00;
    public FbUserSession A01;
    public String A02;

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        R7L r7l = A03;
        if (r7l != null) {
            return r7l;
        }
        Context context = this.A00;
        String str = this.A02;
        C24750yX.A0H(context, 1, str);
        QMV qmv = new QMV(str);
        qmv.A00(InterfaceC56061Rv9.A01, true);
        R7L r7l2 = new R7L(QY0.A00.A00(context, new QWL(qmv), new R7I(), new R7J(0)));
        ((C51678OxX) R7L.A00(r7l2)).A0R = true;
        r7l2.A0D(true);
        A03 = r7l2;
        return r7l2;
    }
}

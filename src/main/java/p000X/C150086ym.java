package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6ym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C150086ym implements InterfaceC30102E8o {
    public final FbUserSession A00;
    public final C273418w A01 = C273518x.A00(68224);
    public final C273418w A02 = C273318u.A00(69377);
    public final C150006ye A03;

    public C150086ym(FbUserSession fbUserSession, Context context) {
        this.A00 = fbUserSession;
        this.A03 = (C150006ye) AbstractC272018e.A07(context, 67170);
    }

    @Override // p000X.InterfaceC30102E8o
    public Message A4r(ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX) {
        boolean zA0V = C24750yX.A0V(interfaceC164647mX, threadKey);
        if (!(interfaceC164647mX instanceof C6EA)) {
            return null;
        }
        C6EA c6ea = (C6EA) interfaceC164647mX;
        String strA00 = c6ea.A0A;
        if (strA00 == null) {
            strA00 = C51X.A00(this.A01);
        }
        C5VS c5vsA00 = C5VS.A00();
        C150016yf c150016yf = (C150016yf) C273418w.A0D(this.A02);
        FbUserSession fbUserSession = this.A00;
        c5vsA00.A08(c150016yf.A00(fbUserSession, c6ea.A00, zA0V));
        c5vsA00.A07(C5VO.A03);
        c5vsA00.A0K = threadKey;
        c5vsA00.A0z = strA00;
        return this.A03.A00(fbUserSession, threadKey, AbstractC93734aB.A0p(c5vsA00), AbstractC156447Ve.A00(interfaceC164647mX), strA00);
    }
}

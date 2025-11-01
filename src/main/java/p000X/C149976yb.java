package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.6yb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C149976yb implements InterfaceC30102E8o {
    public final C273418w A00;
    public final C273418w A01;
    public final FbUserSession A02;

    public C149976yb(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A02 = fbUserSession;
        this.A01 = C27791Ba.A00(context, 69572);
        this.A00 = C273518x.A00(68224);
    }

    @Override // p000X.InterfaceC30102E8o
    public Message A4r(ThreadKey threadKey, InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0I(interfaceC164647mX, threadKey);
        if (!(interfaceC164647mX instanceof C113935Wc)) {
            return null;
        }
        C113935Wc c113935Wc = (C113935Wc) interfaceC164647mX;
        c113935Wc.B09(C159587e3.A00);
        String strA00 = c113935Wc.A0A;
        if (strA00 == null) {
            strA00 = C51X.A00(this.A00);
        }
        A6P a6p = (A6P) C273418w.A0D(this.A01);
        FbUserSession fbUserSession = this.A02;
        String str = c113935Wc.A03;
        C5QF c5qfA05 = A6P.A05(fbUserSession, threadKey, a6p, strA00, 0L);
        c5qfA05.A1w = str;
        return AbstractC93734aB.A0g(c5qfA05);
    }
}

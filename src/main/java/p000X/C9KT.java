package p000X;

import android.content.res.Resources;
import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.send.SendError;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9KT, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9KT extends C1H4 {
    public FbUserSession A00;
    public InterfaceC187048r6 A01;
    public C181488gO A02;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0060  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) throws Resources.NotFoundException {
        String strA0k;
        Resources resources;
        int i;
        String str;
        C24750yX.A0G(c479229a, 0);
        C207449sx c207449sx = (C207449sx) C272118f.A01(69151);
        Message message = this.A02.A03;
        C24750yX.A0B(message);
        SendError sendErrorA08 = message.A08();
        C5QL c5ql = sendErrorA08.A02;
        C5QL c5ql2 = C5QL.TINCAN_THREAD_PARTICIPANTS_CHANGED;
        C29V c29v = c5ql == c5ql2 ? C29V.A0B : C29V.A06;
        C2HE c2heA05 = C2H9.A05(c479229a.AgU(), 0);
        c2heA05.A2W();
        c2heA05.A2O(Layout.Alignment.ALIGN_OPPOSITE);
        c2heA05.A0H();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.LEFT;
        c2heA05.A1s(anonymousClass277, 0.0f);
        c2heA05.A1z(AnonymousClass277.RIGHT, C01882._name_removed__res_0x7f190040);
        c2heA05.A1t(anonymousClass277, 1.0f);
        FbUserSession fbUserSession = this.A00;
        if (c5ql != c5ql2) {
            C0M4 c0m4A0I = AbstractC165607oQ.A0I(c207449sx.A01);
            ThreadKey threadKey = message.A0V;
            boolean zA1W = C18O.A1W(c5ql, C5QL.PERMANENT_FAILURE);
            if (ThreadKey.A0a(threadKey) && zA1W) {
                strA0k = sendErrorA08.A06;
                if (strA0k == null) {
                    strA0k = "";
                }
            } else {
                c0m4A0I.get();
                if (sendErrorA08.A00 != 3370026 || (str = sendErrorA08.A06) == null || str.length() == 0) {
                    if (c5ql == C5QL.VULNERABLE_MESSAGE_FAILURE) {
                        resources = c207449sx.A00.getResources();
                        i = 2132027098;
                    } else if (c5ql.shouldNotBeRetried) {
                        strA0k = sendErrorA08.A05;
                        C273418w.A0G(c207449sx.A02);
                        if (strA0k == null || strA0k.length() == 0) {
                            resources = c207449sx.A00.getResources();
                            i = 2132027554;
                        }
                    } else if (c5ql == C5QL.HTTP_4XX_ERROR) {
                        resources = c207449sx.A00.getResources();
                        i = 2132027412;
                    } else {
                        strA0k = sendErrorA08.A05;
                        if (strA0k == null) {
                            strA0k = "";
                        }
                        if (strA0k.length() == 0) {
                            strA0k = AbstractC93744aC.A0k(c207449sx.A00.getResources(), 2132027097);
                        }
                    }
                    strA0k = AbstractC93744aC.A0k(resources, i);
                } else {
                    c0m4A0I.get();
                    strA0k = AbstractC93744aC.A0l(c207449sx.A00.getResources(), str, 2132021478);
                    C24750yX.A0C(strA0k);
                }
            }
        }
        c2heA05.A2q(strA0k);
        InterfaceC187048r6.A00(this.A01, c2heA05);
        c2heA05.A2n(c29v);
        C2H9 c2h9A2N = c2heA05.A2N();
        C24750yX.A0G(fbUserSession, 0);
        if (!((C208339un) C273418w.A0D(c207449sx.A01)).A00(message)) {
            C273418w.A0G(c207449sx.A02);
        }
        return c2h9A2N;
    }
}

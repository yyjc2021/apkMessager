package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.8jO */
/* loaded from: classes5.dex */
public final class C183018jO implements InterfaceC187018r0 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ Message A01;
    public final /* synthetic */ InterfaceC21993Adq A02;
    public final /* synthetic */ C183008jN A03;
    public final /* synthetic */ C6TL A04;

    public C183018jO(FbUserSession fbUserSession, Message message, InterfaceC21993Adq interfaceC21993Adq, C183008jN c183008jN, C6TL c6tl) {
        this.A02 = interfaceC21993Adq;
        this.A01 = message;
        this.A04 = c6tl;
        this.A00 = fbUserSession;
        this.A03 = c183008jN;
    }

    @Override // p000X.InterfaceC187018r0
    public void CfV(View view, AbstractC48312Ay abstractC48312Ay) {
        InterfaceC21993Adq interfaceC21993Adq = this.A02;
        if (interfaceC21993Adq != null) {
            interfaceC21993Adq.CIJ(abstractC48312Ay);
        }
    }

    @Override // p000X.InterfaceC187018r0
    public boolean Ch1(View view, C209359xQ c209359xQ) {
        Set set;
        boolean z;
        String string;
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        C118285hP c118285hPA0y;
        C118285hP c118285hPA0z;
        C118285hP c118285hPA10;
        C118285hP c118285hPA11;
        C24750yX.A0G(c209359xQ, 0);
        Message message = this.A01;
        if (message != null) {
            FbUserSession fbUserSession = this.A00;
            C183008jN c183008jN = this.A03;
            if (C18N.A1X(C1CO.A08(), 36318230570677884L)) {
                C5w7 c5w7 = (C5w7) C273418w.A0D(c183008jN.A00);
                InterfaceC22304AjR interfaceC22304AjR = message.A09;
                if (interfaceC22304AjR == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y = c118265hNBG0.A0y()) == null || (((c118285hPA0y = c118275hOA0y.A0y()) == null || (string = AbstractC165607oQ.A16(c118285hPA0y)) == null) && (((c118285hPA0z = c118275hOA0y.A0z()) == null || (string = AbstractC165607oQ.A16(c118285hPA0z)) == null) && (((c118285hPA10 = c118275hOA0y.A10()) == null || (string = AbstractC165607oQ.A16(c118285hPA10)) == null) && ((c118285hPA11 = c118275hOA0y.A11()) == null || (string = AbstractC165607oQ.A16(c118285hPA11)) == null))))) {
                    string = EnumC125845w6.A0A.toString();
                }
                c5w7.A0K(view != null ? view.getContext() : null, fbUserSession, message, string);
            }
        }
        C6TL c6tl = this.A04;
        if (c6tl == null || message == null || (set = (Set) c6tl.A00.get(c209359xQ.A02)) == null) {
            return false;
        }
        Iterator it = set.iterator();
        loop0: while (true) {
            while (it.hasNext()) {
                z = z || ((InterfaceC22006Ae3) it.next()).Ch0(view, c209359xQ, message);
            }
        }
        return z;
    }
}

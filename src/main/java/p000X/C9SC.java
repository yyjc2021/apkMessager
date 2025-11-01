package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9SC */
/* loaded from: classes5.dex */
public final class C9SC extends C94B implements InterfaceC21979Adc, InterfaceC184578mD {
    public C1Ae A00;
    public C273418w A01;
    public C201109gP A02;
    public C0X0 A03;
    public Message A04;
    public ThreadKey A05;

    @Override // p000X.C94B
    public String A03(InterfaceC22305AjS interfaceC22305AjS, Message message) {
        I8U i8u;
        String strA0t;
        C58462jc c58462jcA00 = AbstractC202759jX.A00(interfaceC22305AjS);
        return (c58462jcA00 == null || (i8u = (I8U) c58462jcA00.A0L(-801074910, I8U.class, -1682063580)) == null || i8u.B1Z().isEmpty() || (strA0t = i8u.A0t(-538310583)) == null) ? super.A03(interfaceC22305AjS, message) : strA0t;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0096  */
    @Override // p000X.C94B
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A04(FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC22305AjS interfaceC22305AjS, C181488gO c181488gO, InterfaceC187018r0 interfaceC187018r0) {
        ThreadViewColorScheme threadViewColorSchemeA01;
        boolean z;
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, c181488gO);
        int iA0A = AbstractC165627oS.A0A(interfaceC22305AjS, c41681s6, 2);
        Message message = c181488gO.A03;
        this.A05 = message.A0V;
        this.A04 = message;
        if (interfaceC187048r6 == null || (threadViewColorSchemeA01 = interfaceC187048r6.Af5()) == null) {
            threadViewColorSchemeA01 = ((C84443wC) C273418w.A0D(this.A01)).A01();
        }
        C9PJ c9pj = new C9PJ();
        C195119Ik c195119Ik = new C195119Ik(c9pj, c41681s6, 0, 0);
        c195119Ik.A03 = new String[]{"actionHandler", "colorScheme", "fbUserSession", "isM4Style", "message", "storyAttachment", "xmaCallback"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(7);
        c195119Ik.A02 = bitSetA1D;
        c195119Ik.A01 = c9pj;
        c195119Ik.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c9pj.A00 = fbUserSession;
        bitSetA1D.set(2);
        c9pj.A02 = message;
        bitSetA1D.set(4);
        c9pj.A01 = interfaceC22305AjS;
        bitSetA1D.set(5);
        c9pj.A04 = threadViewColorSchemeA01;
        bitSetA1D.set(zA0Q ? 1 : 0);
        if (interfaceC187018r0 == null) {
            throw AnonymousClass001.A0O();
        }
        c9pj.A05 = interfaceC187018r0;
        bitSetA1D.set(6);
        c9pj.A03 = this;
        bitSetA1D.set(0);
        c195119Ik.A29(AbstractC10760Rg.A0Z(message.A1f, threadViewColorSchemeA01.A0F));
        C58462jc c58462jcA00 = AbstractC202759jX.A00(interfaceC22305AjS);
        if (c58462jcA00 != null) {
            z = c58462jcA00.getBooleanValue(100490396);
        }
        c195119Ik.A01.A06 = z;
        BitSet bitSet = c195119Ik.A02;
        bitSet.set(iA0A);
        AbstractC88894Cm.A05(bitSet, c195119Ik.A03, 7);
        c195119Ik.A0D();
        C9PJ c9pj2 = c195119Ik.A01;
        C24750yX.A0C(c9pj2);
        return c9pj2;
    }

    @Override // p000X.InterfaceC21979Adc
    public void BQx(View view, FbUserSession fbUserSession, InterfaceC22305AjS interfaceC22305AjS, Message message) {
        AbstractC93764aE.A13(fbUserSession, interfaceC22305AjS, view);
        this.A02.A00(view, this.A03, fbUserSession, interfaceC22305AjS, this.A04, this.A05);
    }

    @Override // p000X.InterfaceC184578mD
    public void CzK(C0X0 c0x0) {
        this.A03 = c0x0;
    }
}

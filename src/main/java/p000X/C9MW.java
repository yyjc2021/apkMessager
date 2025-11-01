package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.9MW, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9MW extends C1H4 {
    public int A00;
    public int A01;
    public FbUserSession A02;
    public C1GB A03;
    public C44101wk A04;
    public C6BA A05;
    public InterfaceC164647mX A06;
    public InterfaceC21908AcS A07;
    public InterfaceC22290AjA A08;
    public InterfaceC165467o1 A09;
    public C169337vm A0A;
    public CharSequence A0B;
    public List A0C;
    public List A0D;
    public List A0E;
    public boolean A0F;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        CharSequence charSequence = this.A0B;
        AbstractC187088rA abstractC187088rA = (AbstractC187088rA) this.A06;
        C5W2 c5w2 = (C5W2) C187728sQ.A00(c479229a, this, new Object[]{charSequence, abstractC187088rA.A08, abstractC187088rA.A0A, abstractC187088rA.A05, Boolean.valueOf(abstractC187088rA.A0F), Long.valueOf(abstractC187088rA.A02), Long.valueOf(abstractC187088rA.A01), abstractC187088rA.A04, abstractC187088rA.A03, abstractC187088rA.A0C, Integer.valueOf(abstractC187088rA.A00), abstractC187088rA.A09}, 8);
        List list = (List) C187728sQ.A00(c479229a, this, new Object[]{this.A0D, this.A09, this.A0E}, 7);
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A0C, 1.0f, 1));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A02;
        Capabilities capabilities = ((C131016Ek) this.A07).A01.A00;
        C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C169337vm c169337vm = this.A0A;
        C41681s6 c41681s63 = c2h4A0V2.A00;
        String str = c5w2.A08;
        C6BA c6ba = this.A05;
        int iBIY = this.A08.BIY(C41681s6.A00(this.A04), c5w2);
        int i = this.A01;
        boolean z = this.A0F;
        c2h4A0V2.A00(C169337vm.A00(fbUserSession, c41681s63, c6ba, null, capabilities, c5w2, c169337vm, null, AnonymousClass277.VERTICAL, null, null, Integer.valueOf(i), 2132344837, null, str, Integer.MAX_VALUE, iBIY, false, z, true, false, false, false, false, false, false));
        C1GB c1gbA0d = C2H5.A0d(c41681s62, c2h4A0V2, c29xA00);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c1gbA0d = ((InterfaceC165467o1) it.next()).ANG(c1gbA0d, this.A04, this.A05, this.A07, this.A0C, this.A00);
        }
        c2h4A0V.A00(c1gbA0d);
        C2GO c2goA00 = C2GL.A00(c41681s62);
        c2goA00.A2P(this.A03);
        c2goA00.A2F(true);
        return AbstractC165607oQ.A0Y(c2goA00.A2N(), c41681s6, c2h4A0V, c29xA0d);
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Dcl */
/* loaded from: classes6.dex */
public final class C28557Dcl implements InterfaceC44493Kxa {
    public final /* synthetic */ C188138tl A00;
    public final /* synthetic */ CHF A01;
    public final /* synthetic */ C40977Ja7 A02;

    public C28557Dcl(C188138tl c188138tl, CHF chf, C40977Ja7 c40977Ja7) {
        this.A01 = chf;
        this.A00 = c188138tl;
        this.A02 = c40977Ja7;
    }

    @Override // p000X.InterfaceC44493Kxa
    public C1GB Aqc(List list) {
        CHF chf = this.A01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C23907BQk c23907BQkA00 = CHF.A00((C42864KOm) it.next());
            if (c23907BQkA00 != null) {
                arrayListA0t.add(c23907BQkA00);
            }
        }
        EnumC45451zD enumC45451zD = CHF.A0I;
        return new IP5(chf.A01, chf.A04, chf.A0D, arrayListA0t);
    }

    @Override // p000X.InterfaceC44493Kxa
    public C9OO BIZ(Integer num, String str, List list, int i) {
        CHF chf = this.A01;
        EnumC45451zD enumC45451zD = CHF.A0I;
        FbUserSession fbUserSession = chf.A00;
        MigColorScheme migColorScheme = chf.A04;
        InterfaceC22290AjA interfaceC22290AjA = chf.A0A;
        AbstractC187958sr abstractC187958sr = chf.A0B;
        C188138tl c188138tl = this.A00;
        InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) c188138tl.A02;
        Capabilities capabilities = (Capabilities) c188138tl.A00;
        List list2 = this.A02.A01;
        C24750yX.A0G(list2, 0);
        return new C9OO(fbUserSession, migColorScheme, capabilities, interfaceC164647mX, interfaceC22290AjA, abstractC187958sr, num, str, list, 512, AnonymousClass001.A1P(i, AnonymousClass001.A05(list2)));
    }
}

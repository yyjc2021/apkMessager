package p000X;

import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.ILm */
/* loaded from: classes8.dex */
public final class C38441ILm extends C1H4 {
    public C29X A00;
    public C39512IqF A01;
    public Function1 A02;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        boolean z;
        IMN imn;
        C39512IqF c39512IqF = this.A01;
        InterfaceC44171KsF interfaceC44171KsF = c39512IqF.A00;
        if (C24750yX.areEqual(interfaceC44171KsF, C42812KMj.A00)) {
            z = false;
        } else {
            if (!C24750yX.areEqual(interfaceC44171KsF, C42813KMk.A00)) {
                if (!(interfaceC44171KsF instanceof C42811KMi)) {
                    throw C18N.A16();
                }
                C40318J9n c40318J9n = ((C42811KMi) interfaceC44171KsF).A00;
                String str = c39512IqF.A01;
                Function1 function1 = this.A02;
                C29X c29x = this.A00;
                AbstractC22361AkM.A0y(1, c40318J9n, function1, c29x);
                IMN imn2 = new IMN();
                imn2.A01 = c40318J9n;
                imn2.A02 = str;
                imn2.A03 = function1;
                imn2.A00 = c29x;
                imn = imn2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return imn;
            }
            z = true;
        }
        C29X c29x2 = this.A00;
        C24750yX.A0G(c29x2, 2);
        C38425IKw c38425IKw = new C38425IKw();
        c38425IKw.A01 = z;
        c38425IKw.A00 = c29x2;
        imn = c38425IKw;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return imn;
    }
}

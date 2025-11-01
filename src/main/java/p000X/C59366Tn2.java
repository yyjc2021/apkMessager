package p000X;

import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tn2, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59366Tn2 implements InterfaceC60109U8k {
    public AbstractC57228SjF A00;
    public U70 A01;
    public Set A02;

    @Override // p000X.InterfaceC60109U8k
    public C59365Tn1 BKx(TGQ tgq, InterfaceC60108U8i interfaceC60108U8i, String str) {
        Set set = this.A02;
        if (!set.contains(tgq)) {
            throw AnonymousClass001.A0L(String.format("%s is not supported byt this factory. Supported encodings are: %s.", tgq, set));
        }
        AbstractC57228SjF abstractC57228SjF = this.A00;
        U70 u70 = this.A01;
        C59365Tn1 c59365Tn1 = new C59365Tn1();
        c59365Tn1.A02 = abstractC57228SjF;
        c59365Tn1.A04 = str;
        c59365Tn1.A00 = tgq;
        c59365Tn1.A01 = interfaceC60108U8i;
        c59365Tn1.A03 = u70;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59365Tn1;
    }
}

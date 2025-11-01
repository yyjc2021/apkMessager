package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* renamed from: X.BeM, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24349BeM extends C1H4 {
    public int A00;
    public C29X A01;
    public ImmutableList A02;
    public Function2 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AbstractC22353AkE.A1U(c479229a);
        C29X c29xA00 = AbstractC93754aD.A0S(C0RG.A01, 1.0f, 1).A00(this.A01);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Iterator<E> it = this.A02.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            Function2 function2 = this.A03;
            C24750yX.A0F(next);
            c2h4A0V.A00((C1GB) function2.invoke(next, Boolean.valueOf(AnonymousClass001.A1P(i, this.A00))));
            i = i2;
        }
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA00);
    }
}

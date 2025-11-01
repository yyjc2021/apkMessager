package androidx.compose.foundation.lazy.layout;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC165627oS;
import p000X.AbstractC22360AkL;
import p000X.AbstractC57382SmM;
import p000X.AnonymousClass001;
import p000X.C03G;
import p000X.C07260Aa;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C22460Am0;
import p000X.C42811uK;
import p000X.InterfaceC09350Kg;
import p000X.UC4;
import p000X.UCC;

/* loaded from: classes11.dex */
public final class AwaitFirstLayoutModifier implements UC4 {
    public boolean A00;
    public final List A01 = AnonymousClass001.A0t();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.03G] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        C03G c03g = 6;
        if (C22460Am0.A02(6, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(this, interfaceC09350Kg, 6);
            }
        }
        Object obj = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(obj);
                if (!this.A00) {
                    C03G c03g2 = new C03G();
                    c22460Am0.A01 = c03g2;
                    c22460Am0.A00 = 1;
                    C42811uK c42811uKA0w = AbstractC22360AkL.A0w(c22460Am0);
                    c03g2.element = c42811uKA0w;
                    this.A01.add(c42811uKA0w);
                    c03g = c03g2;
                    if (c42811uKA0w.A0F() == c0ay) {
                        return c0ay;
                    }
                }
                return C0Es.A00;
            }
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C03G c03g3 = (C03G) c22460Am0.A01;
            C0AX.A01(obj);
            c03g = c03g3;
            return C0Es.A00;
        } finally {
            List list = this.A01;
            C07260Aa.A00(list).remove(c03g.element);
        }
    }

    @Override // p000X.UCC
    public /* synthetic */ boolean A8A(Function1 function1) {
        return AbstractC165627oS.A1Z(this, function1);
    }

    @Override // p000X.UCC
    public /* synthetic */ Object AVB(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    @Override // p000X.UCC
    public /* synthetic */ UCC DEr(UCC ucc) {
        return AbstractC57382SmM.A00(this, ucc);
    }
}

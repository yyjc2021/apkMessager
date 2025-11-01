package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import kotlin.jvm.functions.Function1;

/* renamed from: X.86P, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C86P extends C0RQ implements Function1 {
    public static final C86P A00 = new C86P();

    public C86P() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C186848qi c186848qi = (C186848qi) obj;
        C24750yX.A0G(c186848qi, 0);
        c186848qi.A0C(new C187238rR(c186848qi, 28));
        c186848qi.A0B(new C22409Al9(23, c186848qi, true));
        C86Q.A00(c186848qi);
        C86T.A00(c186848qi);
        c186848qi.A0C(new C187238rR(c186848qi, 7));
        c186848qi.A0B(new C22409Al9(21, c186848qi, true));
        c186848qi.A0C(new C187238rR(c186848qi, 4));
        final ThreadKey threadKey = ((C86F) c186848qi.A07).A04;
        c186848qi.A0B(new C22393Akt(33, new C86S(new C86R(threadKey)), c186848qi));
        c186848qi.A0C(new C187238rR(c186848qi, 20));
        c186848qi.A0B(new C187238rR(new C86S(new InterfaceC22181AhA(threadKey) { // from class: X.86U
            public final ThreadKey A00;

            {
                this.A00 = threadKey;
            }

            @Override // p000X.InterfaceC22181AhA
            public int AX0(InterfaceC21908AcS interfaceC21908AcS) {
                return 0;
            }

            @Override // p000X.InterfaceC22181AhA
            public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                AbstractC187088rA abstractC187088rA;
                InterfaceC164647mX interfaceC164647mXA0f = AbstractC165617oR.A0f(interfaceC21908AcS, 0);
                return (!(interfaceC164647mXA0f instanceof C113955Wf) || (abstractC187088rA = (AbstractC187088rA) interfaceC164647mXA0f) == null || abstractC187088rA.A0F || abstractC187088rA.B09(C69X.A00) == null) ? false : true;
            }

            @Override // p000X.InterfaceC22181AhA
            public void Bud(Context context, View view, InterfaceC21908AcS interfaceC21908AcS) {
                String str;
                C24750yX.A0H(context, 0, interfaceC21908AcS);
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                C24750yX.A0K(interfaceC164647mX, "null cannot be cast to non-null type com.facebook.xapp.messaging.threadview.model.xma.XmaMessage");
                C9IO c9io = (C9IO) ((AbstractC187088rA) interfaceC164647mX).B09(C69X.A00);
                if (c9io == null || (str = c9io.A00) == null || str.length() <= 0) {
                    return;
                }
                context.startActivity(AbstractC26482CeH.A00(context, str, "", false));
            }
        }), 21));
        C86V.A00(c186848qi);
        c186848qi.A0C(new C187238rR(c186848qi, 24));
        c186848qi.A0B(new C187238rR(c186848qi, 25));
        c186848qi.A0C(new C187238rR(c186848qi, 32));
        c186848qi.A0B(new C187238rR(c186848qi, 33));
        c186848qi.A0C(new C187238rR(new InterfaceC22181AhA(threadKey) { // from class: X.86W
            public final ThreadKey A00;

            {
                this.A00 = threadKey;
            }

            @Override // p000X.InterfaceC22181AhA
            public int AX0(InterfaceC21908AcS interfaceC21908AcS) {
                return 0;
            }

            @Override // p000X.InterfaceC22181AhA
            public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                return true;
            }

            @Override // p000X.InterfaceC22181AhA
            public void Bud(Context context, View view, InterfaceC21908AcS interfaceC21908AcS) {
                AbstractC93754aD.A1K(context, interfaceC21908AcS);
                Long lA0g = AbstractC18180ln.A0g(((C198049Wx) ((C131016Ek) interfaceC21908AcS).A00).A02);
                if (lA0g != null) {
                    UserKey userKeyA00 = UserKey.A00(lA0g);
                    ThreadKey threadKey2 = this.A00;
                    C24750yX.A0F(userKeyA00);
                    AbstractC26282Car.A00(context, threadKey2, userKeyA00, C0RG.A0N);
                }
            }
        }, 3));
        C86X.A00(c186848qi);
        c186848qi.A0C(new C187238rR(c186848qi, 14));
        c186848qi.A02 = new C187248rS(c186848qi, 26);
        c186848qi.A0B(new C22409Al9(20, c186848qi, true));
        c186848qi.A01 = new C186578qG(c186848qi, 21);
        c186848qi.A04 = new InterfaceC21901AcL[]{EnumC149266xR.A0K, EnumC149266xR.A0H};
        return C0Es.A00;
    }
}

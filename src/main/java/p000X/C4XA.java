package p000X;

import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.composer.OneLineComposerView;
import com.google.common.base.Function;
import com.google.common.base.Preconditions;
import java.util.Set;

/* renamed from: X.4XA, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4XA implements Function {

    /* renamed from: $t */
    public final int f376$t;
    public final Object A00;
    public final Object A01;

    public C4XA(Object obj, Object obj2, int i) {
        this.f376$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // com.google.common.base.Function
    public final Object apply(Object obj) {
        if (this.f376$t != 0) {
            return ((OperationResult) obj).A0B((Class) this.A01);
        }
        final OneLineComposerView oneLineComposerView = (OneLineComposerView) this.A00;
        Number number = (Number) this.A01;
        final C180058dK c180058dK = (C180058dK) obj;
        String str = c180058dK.A05;
        C0M4 c0m4 = oneLineComposerView.A0L;
        Preconditions.checkNotNull(c0m4);
        return new C27318CsY(((C45761zk) c0m4.get()).A09(c180058dK.A01), new InterfaceC30134E9u() { // from class: X.4X3
            @Override // p000X.InterfaceC30134E9u
            public void Buc() {
                OneLineComposerView oneLineComposerView2 = oneLineComposerView;
                Set set = OneLineComposerView.A1Z;
                AbstractC90674Kz abstractC90674Kz = oneLineComposerView2.A0C;
                Preconditions.checkNotNull(abstractC90674Kz);
                C24750yX.A0G(abstractC90674Kz, 1);
                ((C137006bS) abstractC90674Kz.A00(67875)).A02(c180058dK);
            }

            @Override // p000X.InterfaceC30134E9u
            public void C95() {
            }
        }, str, oneLineComposerView.A00, number.intValue());
    }
}

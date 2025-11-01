package p000X;

import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8qP */
/* loaded from: classes5.dex */
public final class C186658qP extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f449$t;
    public final Object A00;
    public final boolean A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186658qP(int i, Object obj, boolean z) {
        super(1);
        this.f449$t = i;
        this.A01 = z;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ListenableFuture c1fj;
        boolean z;
        Function0 function0;
        switch (this.f449$t) {
            case 0:
                if (this.A01) {
                    C22369AkV.A06(AbstractC165607oQ.A12(((C1512972b) this.A00).A01), 362, 182, 3);
                }
                return C0Es.A00;
            case 1:
                C146986tT c146986tT = (C146986tT) obj;
                boolean z2 = this.A01;
                Boolean boolValueOf = Boolean.valueOf(z2);
                Boolean bool = boolValueOf;
                if (boolValueOf != null) {
                    c146986tT.A01 = z2;
                    InterfaceC36410HRk interfaceC36410HRkA0X = ((AbstractC22421AlL) this.A00).A0X();
                    bool = interfaceC36410HRkA0X;
                    if (interfaceC36410HRkA0X != 0) {
                        c146986tT.A00 = interfaceC36410HRkA0X;
                        return new C146996tU(c146986tT);
                    }
                }
                Preconditions.checkNotNull(bool);
                throw C0RU.createAndThrow();
            case 2:
                if (this.A01) {
                    C5Q4 c5q4 = (C5Q4) ((C124105sr) this.A00).A04.get();
                    c1fj = new SettableFuture();
                    C5Q4.A01(c5q4).A00().addResultCallback(C1E5.A01, new C187208rO(c1fj, 10));
                } else {
                    c1fj = new C1FJ(AbstractC93734aB.A10());
                }
                return C2AA.A02(new ECW((Function1) new ECa(obj, 29), 66), c1fj, (Executor) ((C124105sr) this.A00).A05.A00.get());
            default:
                if (!this.A01 || (function0 = ((C7v1) this.A00).A01) == null) {
                    z = false;
                } else {
                    function0.invoke();
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }
}

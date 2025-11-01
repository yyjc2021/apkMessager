package p000X;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function0;

/* renamed from: X.L9n, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44873L9n extends C0L1 implements Function0 {

    /* renamed from: $t */
    public final int f2668$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C44873L9n(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        String str2;
        this.f2668$t = i;
        switch (i) {
            case 0:
                cls = NNF.class;
                str = "hasAuthenticationResults()Z";
                i2 = 0;
                str2 = "hasAuthenticationResults";
                break;
            case 1:
                cls = NNF.class;
                str = "hasRemoteResults()Z";
                i2 = 0;
                str2 = "hasRemoteResults";
                break;
            case 2:
                cls = C45045LLn.class;
                str = "isLastTab()Z";
                i2 = 0;
                str2 = "isLastTab";
                break;
            default:
                cls = AtomicReference.class;
                str = "get()Ljava/lang/Object;";
                i2 = 0;
                str2 = "get";
                break;
        }
        super(i2, obj, cls, str2, str, i2);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        boolean zA1R;
        switch (this.f2668$t) {
            case 0:
                zA1R = NNF.A00((NNF) this.receiver);
                break;
            case 1:
                zA1R = NNF.A01((NNF) this.receiver);
                break;
            case 2:
                zA1R = AbstractC93754aD.A1R(((C45045LLn) this.receiver).A01.A04.BHk().size());
                break;
            default:
                return ((AtomicReference) this.receiver).get();
        }
        return Boolean.valueOf(zA1R);
    }
}

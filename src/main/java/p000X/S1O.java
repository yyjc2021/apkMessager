package p000X;

import androidx.compose.p002ui.text.font.FontFamilyResolverImpl;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Future;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S1O implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3304$t;
    public final Object A00;

    @NeverInline
    public S1O(Object obj, int i) {
        this.f3304$t = i;
        this.A00 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f3304$t) {
            case 0:
                FontFamilyResolverImpl fontFamilyResolverImpl = (FontFamilyResolverImpl) this.A00;
                C57320SlJ c57320SlJ = (C57320SlJ) obj;
                C59566TsV c59566TsV = c57320SlJ.A03;
                int i = c57320SlJ.A00;
                int i2 = c57320SlJ.A01;
                Object obj2 = c57320SlJ.A04;
                C57320SlJ c57320SlJ2 = new C57320SlJ();
                c57320SlJ2.A02 = null;
                c57320SlJ2.A03 = c59566TsV;
                c57320SlJ2.A00 = i;
                c57320SlJ2.A01 = i2;
                c57320SlJ2.A04 = obj2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return FontFamilyResolverImpl.A00(fontFamilyResolverImpl, c57320SlJ2).getValue();
            case 1:
                C4q7 c4q7 = (C4q7) this.A00;
                InterfaceC165557oC interfaceC165557oC = (InterfaceC165557oC) obj;
                C24750yX.A0G(interfaceC165557oC, 1);
                c4q7.A00 = interfaceC165557oC;
                break;
            case 2:
                C24750yX.A0G(obj, 1);
                throw new C25040zi(AnonymousClass000.A00(16));
            case 3:
            case 4:
            default:
                return Integer.valueOf(C06B.A00(Double.valueOf(((C116165dE) obj).A01), (Comparable) this.A00));
            case 5:
                CompletableFuture completableFuture = (CompletableFuture) this.A00;
                Throwable th = (Throwable) obj;
                if (th != null) {
                    completableFuture.completeExceptionally(th);
                    break;
                } else {
                    completableFuture.complete(C0Es.A00);
                    break;
                }
            case 6:
                ((Future) this.A00).cancel(false);
                break;
        }
        return C0Es.A00;
    }
}

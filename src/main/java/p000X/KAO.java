package p000X;

import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function2;

/* loaded from: classes8.dex */
public final class KAO implements C44Y {
    public final /* synthetic */ InterfaceC44258Ktf A00;
    public final /* synthetic */ JXF A01;
    public final /* synthetic */ Function2 A02;
    public final /* synthetic */ C08R A03;

    @NeverInline
    public KAO(InterfaceC44258Ktf interfaceC44258Ktf, JXF jxf, Function2 function2, C08R c08r) {
        this.A01 = jxf;
        this.A02 = function2;
        this.A03 = c08r;
        this.A00 = interfaceC44258Ktf;
    }

    @Override // p000X.C44Y
    public final void DKS(int i, int i2, int i3, int i4, int i5) {
        int size = this.A01.A08.size();
        Function2 function2 = this.A02;
        Integer numValueOf = Integer.valueOf(size);
        Integer numValueOf2 = Integer.valueOf(i2);
        function2.invoke(numValueOf, numValueOf2);
        this.A03.invoke(Integer.valueOf(i), numValueOf2, numValueOf, Integer.valueOf(i3), Integer.valueOf(i4));
        if (AnonymousClass050.enableCollectionLayoutHandlerProvider) {
            InterfaceC44258Ktf interfaceC44258Ktf = this.A00;
            if ((interfaceC44258Ktf instanceof KA7) && AnonymousClass050.enableDynamicPoolSize) {
                int i6 = (i2 - i) / 2;
                KA7 ka7 = (KA7) interfaceC44258Ktf;
                int i7 = ka7.A01;
                if (i6 > i7) {
                    i6 = i7;
                }
                ka7.A00(Math.max(1, i6));
            }
        }
    }
}

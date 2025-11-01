package p000X;

import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.jsi.module.JsiHeapInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* renamed from: X.NqQ */
/* loaded from: classes9.dex */
public final class C49549NqQ implements InterfaceC24060wq {
    public final C0M4 A00 = C271818c.A00(99134);

    public C49549NqQ() {
        C272118f.A01(114749);
        AbstractC93764aE.A0i();
        AbstractC44810L6p.A1K(C1CO.A08(), 36310413732938033L);
    }

    public static final C49549NqQ A00() {
        return new C49549NqQ();
    }

    @Override // p000X.InterfaceC24060wq
    public /* bridge */ /* synthetic */ Collection getDataPoints() throws InterruptedException {
        ArrayList arrayListA0u = AnonymousClass001.A0u(3);
        JsiHeapInfo jsiHeapInfoA01 = ((C48649NEl) this.A00.get()).A01();
        long stat = jsiHeapInfoA01.getStat(AbstractC93724aA.A00(939), "*");
        if (stat > 0) {
            AbstractC76803hP.A0W(C0G0.A0T, arrayListA0u, stat / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED);
        }
        long stat2 = jsiHeapInfoA01.getStat("heapSize", "*") + jsiHeapInfoA01.getStat("blockBytes", "*");
        if (stat2 > 0) {
            AbstractC76803hP.A0W(C0G0.A0U, arrayListA0u, stat2 / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED);
        }
        long stat3 = jsiHeapInfoA01.getStat(AbstractC93724aA.A00(1305), "*") + jsiHeapInfoA01.getStat("mallocBytes", "*");
        if (stat3 > 0) {
            AbstractC76803hP.A0W(C0G0.A0V, arrayListA0u, stat3 / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED);
        }
        long stat4 = jsiHeapInfoA01.getStat("va", "*");
        if (stat4 > 0) {
            AbstractC76803hP.A0W(C0G0.A0S, arrayListA0u, stat4 / OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED);
        }
        return arrayListA0u;
    }

    @Override // p000X.InterfaceC24060wq
    public /* synthetic */ Map getIndexedDataPoints() {
        return null;
    }

    @Override // p000X.InterfaceC24060wq
    public boolean shouldCollectMetrics(int i) {
        return (i & Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED) != 0;
    }

    @Override // p000X.InterfaceC24060wq
    public /* synthetic */ boolean supportsIndexedDataPoints() {
        return false;
    }

    @Override // p000X.InterfaceC24060wq
    public /* synthetic */ boolean shouldCollectMetrics(int i, EnumC10440Pr enumC10440Pr) {
        return AbstractC10450Ps.A00(enumC10440Pr, this, i);
    }
}

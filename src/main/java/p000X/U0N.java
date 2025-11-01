package p000X;

import com.facebook.quickpromotion.sdk.fetcher.ondemand.OnDemandSurfaceTriggerCache;
import com.instagram.direct.modularsync.orchestrator.MDCoreDeltaProcessor;

/* loaded from: classes11.dex */
public final class U0N extends C0M7 {

    /* renamed from: $t */
    public final int f3461$t;
    public int A00;
    public long A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public final Object A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U0N(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f3461$t = i;
        this.A06 = obj;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f3461$t;
        this.A05 = obj;
        this.A00 |= Integer.MIN_VALUE;
        Object obj2 = this.A06;
        switch (i) {
            case 0:
                return OnDemandSurfaceTriggerCache.A01((OnDemandSurfaceTriggerCache) obj2, null, this);
            case 1:
                return ((MDCoreDeltaProcessor) obj2).A02(null, this);
            default:
                return MDCoreDeltaProcessor.A01(null, null, (MDCoreDeltaProcessor) obj2, this);
        }
    }
}

package p000X;

import com.facebook.messaging.avatar.coinflip.repository.AvatarCoinFlipRepository;
import com.facebook.quickpromotion.sdk.fetcher.ondemand.OnDemandSurfaceTriggerCache;

/* renamed from: X.Dkf */
/* loaded from: classes6.dex */
public final class C28989Dkf extends C0M7 {

    /* renamed from: $t */
    public final int f1413$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public Object A05;
    public boolean A06;
    public final Object A07;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28989Dkf(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f1413$t = i;
        this.A07 = obj;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        int i = this.f1413$t;
        this.A05 = obj;
        this.A00 |= Integer.MIN_VALUE;
        return i != 0 ? OnDemandSurfaceTriggerCache.A00(null, (OnDemandSurfaceTriggerCache) this.A07, null, null, this, false) : ((AvatarCoinFlipRepository) this.A07).A00(null, null, this, false);
    }
}

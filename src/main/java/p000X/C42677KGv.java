package p000X;

import androidx.lifecycle.LifecycleOwner;

/* renamed from: X.KGv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42677KGv implements InterfaceC30094E8g {
    public final /* synthetic */ C39196Iiu A00;

    public C42677KGv(C39196Iiu c39196Iiu) {
        this.A00 = c39196Iiu;
    }

    @Override // p000X.InterfaceC30094E8g
    public final void C39() {
        LifecycleOwner lifecycleOwner;
        C39196Iiu c39196Iiu = this.A00;
        C0X0 c0x0 = c39196Iiu.A02;
        if (c0x0 == null || (lifecycleOwner = c39196Iiu.A03) == null) {
            return;
        }
        C273418w.A0G(c39196Iiu.A07);
        C41112JcL.A00(c0x0, lifecycleOwner, c39196Iiu.A0F, new C42671KGp(c39196Iiu, 3), "SearchTabView", null);
    }
}

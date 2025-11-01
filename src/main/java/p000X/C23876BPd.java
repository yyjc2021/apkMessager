package p000X;

import android.content.Context;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.google.common.collect.ImmutableList;

/* renamed from: X.BPd */
/* loaded from: classes6.dex */
public final class C23876BPd extends K9D implements InterfaceC162227iO {
    public static final InterstitialTrigger A01 = new InterstitialTrigger(673, (String) null);
    public final ImmutableList A00 = AbstractC93734aB.A0y(A01);

    @Override // p000X.InterfaceC58382jU, p000X.InterfaceC164617mU
    public String AuD() {
        return "8026";
    }

    @Override // p000X.K9D, p000X.InterfaceC58382jU
    public long B0Y() {
        return 0L;
    }

    @Override // p000X.InterfaceC58382jU
    public EnumC1288965i BFM(InterstitialTrigger interstitialTrigger) {
        return EnumC1288965i.A02;
    }

    @Override // p000X.InterfaceC58382jU
    public ImmutableList BLB() {
        return this.A00;
    }

    @Override // p000X.InterfaceC162227iO
    public void Cgx(Context context, InterstitialTrigger interstitialTrigger, Object obj) {
    }
}

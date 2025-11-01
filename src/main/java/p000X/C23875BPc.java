package p000X;

import android.content.Context;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.google.common.collect.ImmutableList;

/* renamed from: X.BPc */
/* loaded from: classes6.dex */
public final class C23875BPc extends K9D implements InterfaceC162227iO {
    public static final InterstitialTrigger A00 = new InterstitialTrigger(681, (String) null);

    @Override // p000X.InterfaceC58382jU, p000X.InterfaceC164617mU
    public String AuD() {
        return "8214";
    }

    @Override // p000X.InterfaceC58382jU
    public EnumC1288965i BFM(InterstitialTrigger interstitialTrigger) {
        return EnumC1288965i.A02;
    }

    @Override // p000X.InterfaceC58382jU
    public ImmutableList BLB() {
        return ImmutableList.m411of((Object) A00);
    }

    @Override // p000X.InterfaceC162227iO
    public void Cgx(Context context, InterstitialTrigger interstitialTrigger, Object obj) {
    }
}

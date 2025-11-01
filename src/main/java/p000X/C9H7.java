package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9H7 */
/* loaded from: classes5.dex */
public final class C9H7 extends K9D {
    public static final InterstitialTrigger A02 = new InterstitialTrigger(822, (String) null);
    public ImmutableList A00;
    public final C273418w A01 = C273518x.A00(131098);

    @Override // p000X.InterfaceC58382jU, p000X.InterfaceC164617mU
    public String AuD() {
        return "9956";
    }

    @Override // p000X.InterfaceC58382jU
    public EnumC1288965i BFM(InterstitialTrigger interstitialTrigger) {
        return EnumC1288965i.A02;
    }

    @Override // p000X.InterfaceC58382jU
    public ImmutableList BLB() {
        ImmutableList immutableListM411of = this.A00;
        if (immutableListM411of == null) {
            immutableListM411of = ImmutableList.m411of((Object) A02);
            this.A00 = immutableListM411of;
            if (immutableListM411of == null) {
                throw AnonymousClass001.A0O();
            }
        }
        return immutableListM411of;
    }
}

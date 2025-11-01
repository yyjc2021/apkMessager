package p000X;

import com.facebook.video.plugins.LoadingSpinnerPlugin;

/* renamed from: X.6Is, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C131896Is extends AbstractC1521779z {
    public final /* synthetic */ LoadingSpinnerPlugin A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C131896Is(LoadingSpinnerPlugin loadingSpinnerPlugin) {
        super(false);
        this.A00 = loadingSpinnerPlugin;
    }

    @Override // p000X.HVH
    public Class A05() {
        return C6IN.class;
    }

    @Override // p000X.HVH
    /* renamed from: A07, reason: merged with bridge method [inline-methods] */
    public void A06(C6IN c6in) {
        C24750yX.A0G(c6in, 0);
        C02M.A05("LoadingSpinnerPlugin.handlePlayerStateChangedEvent", 6104763);
        try {
            LoadingSpinnerPlugin.A01(this.A00, c6in.A01 == C6IX.A03);
            C02M.A00(1191926524);
        } catch (Throwable th) {
            C02M.A00(883452640);
            throw th;
        }
    }
}

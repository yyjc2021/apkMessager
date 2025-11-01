package p000X;

import com.facebook.wearable.mediastream.model.SUPToggleState;

/* loaded from: classes10.dex */
public final class P7G extends SUPToggleState {
    public final BTG A00;
    public final boolean A01;

    public P7G(BTG btg, boolean z) {
        this.A01 = z;
        this.A00 = btg;
    }

    @Override // com.facebook.wearable.mediastream.model.SUPToggleState
    public AbstractC52479Po3 getCurrentStatusIndicatorState() {
        return (AbstractC52479Po3) this.A00.A00;
    }

    @Override // com.facebook.wearable.mediastream.model.SUPToggleState
    public SUPToggleState getUpdatedStatusIndicatorAttributes(Boolean bool, AbstractC52479Po3 abstractC52479Po3, Boolean bool2, Boolean bool3, Boolean bool4) {
        return new P7G(this.A00.A01(abstractC52479Po3, bool, bool2, bool3, bool4), this.A01);
    }

    @Override // com.facebook.wearable.mediastream.model.SUPToggleState
    public SUPToggleState toConnected(boolean z) {
        BTG btg = this.A00;
        C24750yX.A0G(btg, 1);
        return new P7G(btg, z);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Connected(isSelected=");
        sbA0k.append(this.A01);
        sbA0k.append(", statusIndicatorAttributes=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}

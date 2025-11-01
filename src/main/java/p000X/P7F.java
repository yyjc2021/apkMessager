package p000X;

import com.facebook.wearable.mediastream.model.SUPToggleState;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class P7F extends SUPToggleState {
    public BTG A00;
    public boolean A01;

    public P7F() {
        BTG btg = new BTG(null, 15, false);
        this.A01 = false;
        this.A00 = btg;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // com.facebook.wearable.mediastream.model.SUPToggleState
    public SUPToggleState getUpdatedStatusIndicatorAttributes(Boolean bool, AbstractC52479Po3 abstractC52479Po3, Boolean bool2, Boolean bool3, Boolean bool4) {
        BTG btgA01 = this.A00.A01(abstractC52479Po3, bool, bool2, bool3, bool4);
        boolean z = this.A01;
        P7F p7f = new P7F();
        p7f.A01 = z;
        p7f.A00 = btgA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return p7f;
    }

    @Override // com.facebook.wearable.mediastream.model.SUPToggleState
    public SUPToggleState toConnected(boolean z) {
        return new P7G(new BTG(null, 15, this.A00.A04), z);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Connecting(isStreamingOverWifi=");
        sbA0k.append(this.A01);
        sbA0k.append(", statusIndicatorAttributes=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}

package p000X;

import com.facebook.wearable.mediastream.model.SUPToggleState;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class P7E extends SUPToggleState {
    public boolean A00 = false;

    public P7E() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public String toString() {
        return AbstractC10760Rg.A0T("Available(isUseGlassesTooltipVisible=", ')', this.A00);
    }
}

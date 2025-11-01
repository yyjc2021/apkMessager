package p000X;

import android.view.Window;
import com.facebook.common.dextricks.Constants;

/* renamed from: X.0Vc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C11640Vc extends AbstractC11630Vb {
    @Override // p000X.AbstractC11620Va
    public void A03(boolean z) {
        if (!z) {
            A06(16);
            return;
        }
        Window window = this.A00;
        window.clearFlags(134217728);
        window.addFlags(Integer.MIN_VALUE);
        A05(16);
    }

    @Override // p000X.AbstractC11620Va
    public void A04(boolean z) {
        if (!z) {
            A06(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
            return;
        }
        Window window = this.A00;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        A05(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
    }
}

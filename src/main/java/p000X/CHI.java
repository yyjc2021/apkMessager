package p000X;

import android.view.View;
import com.facebook.messaging.highlightstab.xsharelibraries.composer.common.BaseHTBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;

/* loaded from: classes6.dex */
public final class CHI extends AbstractC40277J7w {

    /* renamed from: $t */
    public final int f1139$t;
    public final Object A00;
    public final boolean A01;

    public CHI(int i, Object obj, boolean z) {
        this.f1139$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    @Override // p000X.AbstractC40277J7w
    public void A01(View view, float f) {
    }

    @Override // p000X.AbstractC40277J7w
    public void A02(View view, int i) {
        if (this.f1139$t != 0) {
            if (i == 5) {
                BaseMigBottomSheetDialogFragment.A0A((BaseMigBottomSheetDialogFragment) this.A00, this.A01);
            }
        } else if (i == 5) {
            BaseHTBottomSheetDialogFragment.A06((BaseHTBottomSheetDialogFragment) this.A00, this.A01);
        }
    }
}

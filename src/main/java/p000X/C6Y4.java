package p000X;

import android.os.Bundle;
import com.facebook.mig.deprecated.bottomsheet.LegacyMigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6Y4, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6Y4 {
    public LegacyMigBottomSheetDialogFragment A00;
    public MigColorScheme A01;
    public final C0X0 A02;

    public C6Y4(C0X0 c0x0, MigColorScheme migColorScheme) {
        this.A02 = c0x0;
        this.A01 = migColorScheme;
    }

    @NeverInline
    public final void A00() {
        LegacyMigBottomSheetDialogFragment legacyMigBottomSheetDialogFragment = this.A00;
        if (legacyMigBottomSheetDialogFragment != null) {
            legacyMigBottomSheetDialogFragment.A0z();
        }
    }

    public final void A01(C1GB c1gb) {
        C24750yX.A0G(c1gb, 0);
        LegacyMigBottomSheetDialogFragment legacyMigBottomSheetDialogFragment = this.A00;
        if (legacyMigBottomSheetDialogFragment != null) {
            legacyMigBottomSheetDialogFragment.A1R(c1gb);
            return;
        }
        MigColorScheme migColorScheme = this.A01;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable(AbstractC36434HSp.A00(186), migColorScheme);
        bundleA0G.putBoolean(AbstractC36434HSp.A00(243), false);
        LegacyMigBottomSheetDialogFragment legacyMigBottomSheetDialogFragment2 = new LegacyMigBottomSheetDialogFragment();
        legacyMigBottomSheetDialogFragment2.setArguments(bundleA0G);
        this.A00 = legacyMigBottomSheetDialogFragment2;
        legacyMigBottomSheetDialogFragment2.A00 = new DialogInterfaceOnDismissListenerC42102JvV(this, 1);
        C0X0 c0x0 = this.A02;
        C24750yX.A0G(c0x0, 0);
        legacyMigBottomSheetDialogFragment2.A02 = c1gb;
        legacyMigBottomSheetDialogFragment2.A0x(c0x0, "ThreadViewBannerBottomSheet");
    }
}

package p000X;

import android.content.Context;
import com.facebook.messaging.composer.tabbedextensions.TabbedExtensionsSegmentedControlLithoView;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;

/* renamed from: X.41U, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C41U {
    public final C43961wV A00;

    public C41U(C43961wV c43961wV) {
        this.A00 = c43961wV;
    }

    public final void A00(ThreadViewColorScheme threadViewColorScheme) {
        C43961wV c43961wV = this.A00;
        if (c43961wV.A05()) {
            TabbedExtensionsSegmentedControlLithoView tabbedExtensionsSegmentedControlLithoView = (TabbedExtensionsSegmentedControlLithoView) c43961wV.A01();
            if (C24750yX.areEqual(tabbedExtensionsSegmentedControlLithoView.A02, threadViewColorScheme)) {
                return;
            }
            tabbedExtensionsSegmentedControlLithoView.A02 = threadViewColorScheme;
            Context context = tabbedExtensionsSegmentedControlLithoView.getContext();
            C24750yX.A0C(context);
            C1BN.A0G(AbstractC272018e.A07(context, 65552));
            TabbedExtensionsSegmentedControlLithoView.A05(tabbedExtensionsSegmentedControlLithoView);
        }
    }

    public final void A01(String str) {
        C24750yX.A0G(str, 1);
        TabbedExtensionsSegmentedControlLithoView tabbedExtensionsSegmentedControlLithoView = (TabbedExtensionsSegmentedControlLithoView) this.A00.A01();
        int iIndexOf = tabbedExtensionsSegmentedControlLithoView.A04.indexOf(str);
        if (iIndexOf >= 0) {
            tabbedExtensionsSegmentedControlLithoView.A03 = str;
            tabbedExtensionsSegmentedControlLithoView.A00 = iIndexOf;
            Context context = tabbedExtensionsSegmentedControlLithoView.getContext();
            C24750yX.A0C(context);
            C1BN.A0G(AbstractC272018e.A07(context, 65552));
            TabbedExtensionsSegmentedControlLithoView.A05(tabbedExtensionsSegmentedControlLithoView);
        }
    }
}

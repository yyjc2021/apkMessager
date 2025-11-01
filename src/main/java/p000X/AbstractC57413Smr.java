package p000X;

import android.R;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;

/* renamed from: X.Smr */
/* loaded from: classes11.dex */
public abstract class AbstractC57413Smr {
    public static final void A00(C58572TUr c58572TUr, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        C59567Tsa c59567Tsa = c58572TUr.A05;
        TGG tgg = (TGG) AbstractC58467THl.A01(c59567Tsa, T9h.A0R);
        if (TSW.A02(c58572TUr)) {
            if (tgg == null || tgg.A00 != 8) {
                TGV tgvA00 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A0G);
                if (tgvA00 != null) {
                    AbstractC56225RyY.A1B(accessibilityNodeInfoCompat, tgvA00.A00, R.id.accessibilityActionPageUp);
                }
                TGV tgvA002 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A0D);
                if (tgvA002 != null) {
                    AbstractC56225RyY.A1B(accessibilityNodeInfoCompat, tgvA002.A00, R.id.accessibilityActionPageDown);
                }
                TGV tgvA003 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A0E);
                if (tgvA003 != null) {
                    AbstractC56225RyY.A1B(accessibilityNodeInfoCompat, tgvA003.A00, R.id.accessibilityActionPageLeft);
                }
                TGV tgvA004 = AbstractC58467THl.A00(c59567Tsa, AbstractC58316T9g.A0F);
                if (tgvA004 != null) {
                    AbstractC56225RyY.A1B(accessibilityNodeInfoCompat, tgvA004.A00, R.id.accessibilityActionPageRight);
                }
            }
        }
    }
}

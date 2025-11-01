package p000X;

import android.content.res.Resources;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapCenterLayoutManager;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import kotlin.jvm.functions.Function2;

/* renamed from: X.DeD, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28628DeD implements Runnable {
    public static final String __redex_internal_original_name = "MsgrQuicksnapComposerFragment$setupCaptureButtons$1";
    public final /* synthetic */ MsgrQuicksnapComposerFragment A00;

    public RunnableC28628DeD(MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment) {
        this.A00 = msgrQuicksnapComposerFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LinearLayoutManager linearLayoutManager;
        MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment = this.A00;
        int i = 0;
        int iAtr = C273418w.A0B(msgrQuicksnapComposerFragment.A0D).Atr(((C29071Hm) C273418w.A0D(msgrQuicksnapComposerFragment.A0K)).A00("quicksnap_capture_selection"), 0);
        C23180AyY c23180AyY = msgrQuicksnapComposerFragment.A04;
        if (c23180AyY != null) {
            if (iAtr < c23180AyY.getItemCount() && iAtr >= 0) {
                i = iAtr;
            }
            C23180AyY c23180AyY2 = msgrQuicksnapComposerFragment.A04;
            if (c23180AyY2 != null) {
                if (i < c23180AyY2.getItemCount()) {
                    c23180AyY2.A00 = i;
                    Function2 function2 = c23180AyY2.A04;
                    if (function2 != null) {
                        function2.invoke(Integer.valueOf(i), AbstractC93744aC.A0g(((AbstractC56454S8e) c23180AyY2).A00.A02, i));
                    }
                }
                RecyclerView recyclerView = msgrQuicksnapComposerFragment.A02;
                AbstractC882949k abstractC882949k = recyclerView != null ? recyclerView.A0K : null;
                if (!(abstractC882949k instanceof MsgrQuicksnapCenterLayoutManager) || (linearLayoutManager = (LinearLayoutManager) abstractC882949k) == null) {
                    return;
                }
                Resources resourcesA05 = AbstractC93744aC.A05(msgrQuicksnapComposerFragment);
                C24750yX.A0C(resourcesA05);
                linearLayoutManager.CuE(i, (-AbstractC81593qX.A04(resourcesA05, 76.0f)) / 2);
                return;
            }
        }
        C24750yX.A0O("audienceAdapter");
        throw C0RU.createAndThrow();
    }
}

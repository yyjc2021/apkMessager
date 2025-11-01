package p000X;

import com.facebook.orca.R;
import com.facebook.orca.threadview.ThreadViewActivity;

/* loaded from: classes7.dex */
public final class HBT implements Runnable {
    public static final String __redex_internal_original_name = "ThreadViewActivity$3";
    public final /* synthetic */ ThreadViewActivity A00;

    public HBT(ThreadViewActivity threadViewActivity) {
        this.A00 = threadViewActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            ThreadViewActivity threadViewActivity = this.A00;
            if (threadViewActivity.A04) {
                super/*com.facebook.base.activity.FbFragmentActivity*/.onBackPressed();
                threadViewActivity.overridePendingTransition(R.anim._name_removed__res_0x7f010068, R.anim._name_removed__res_0x7f010069);
            }
        } catch (Exception e) {
            C18960nH.A0H(C18M.A00(855), "Error while processing queued back button operation", e);
        }
    }
}

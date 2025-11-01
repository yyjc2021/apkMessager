package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.common.safetyinterventions.bottomsheet.SafetyInterventionBottomSheetLauncher$showDelayedBottomSheet$1;

/* loaded from: classes7.dex */
public final class GkA implements InterfaceC36287HMn {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ Fragment A01;
    public final /* synthetic */ C0X0 A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ ThreadKey A04;
    public final /* synthetic */ InterfaceC22212Ahp A05;
    public final /* synthetic */ C34396GPh A06;
    public final /* synthetic */ C142566lf A07;
    public final /* synthetic */ String A08;

    public GkA(Context context, Fragment fragment, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC22212Ahp interfaceC22212Ahp, C34396GPh c34396GPh, C142566lf c142566lf, String str) {
        this.A06 = c34396GPh;
        this.A03 = fbUserSession;
        this.A00 = context;
        this.A01 = fragment;
        this.A04 = threadKey;
        this.A07 = c142566lf;
        this.A05 = interfaceC22212Ahp;
        this.A02 = c0x0;
        this.A08 = str;
    }

    @Override // p000X.InterfaceC36287HMn
    public final void CQJ(ThreadSummary threadSummary) {
        C34396GPh c34396GPh = this.A06;
        C273418w.A0G(c34396GPh.A02);
        FbUserSession fbUserSession = this.A03;
        long jA0A = C18N.A0A(C1DO.A0A, C1CO.A08(), 36605731386105583L) * 1000;
        if (jA0A <= 0) {
            C142566lf c142566lf = this.A07;
            C34396GPh.A01(this.A02, fbUserSession, threadSummary, this.A05, c142566lf, this.A08);
            return;
        }
        Fragment fragment = this.A01;
        ThreadKey threadKey = this.A04;
        C142566lf c142566lf2 = this.A07;
        InterfaceC22212Ahp interfaceC22212Ahp = this.A05;
        C0X0 c0x0 = this.A02;
        c34396GPh.A01 = AbstractC42681u7.A02(null, AbstractC43031uk.A02(C0RG.A00), new SafetyInterventionBottomSheetLauncher$showDelayedBottomSheet$1(fragment, c0x0, fbUserSession, threadKey, threadSummary, interfaceC22212Ahp, c34396GPh, c142566lf2, null, jA0A), LifecycleOwnerKt.getLifecycleScope(fragment), 2);
    }
}

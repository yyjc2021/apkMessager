package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.fragment.MsysThreadViewActivity;
import com.facebook.orca.threadview.ThreadViewActivity;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.base.Preconditions;

/* renamed from: X.6Wt */
/* loaded from: classes4.dex */
public final class C135486Wt {
    public final C0M4 A01 = new C271918d(100098);
    public final C0M4 A00 = new C271918d(81946);

    public Intent A00(Context context, ThreadKey threadKey) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        C0M4 c0m4 = this.A00;
        c0m4.get();
        C126565xc c126565xc = (C126565xc) this.A01.get();
        C24750yX.A0G(fbUserSessionA06, 0);
        if (!C126565xc.A00(threadKey, c126565xc)) {
            return ThreadViewActivity.A1A(context, threadKey);
        }
        Preconditions.checkNotNull(threadKey, "ThreadKey must not be null for MsysThreadViewFragment");
        c0m4.get();
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        HeterogeneousMap heterogeneousMapA02 = C35811gf.A02();
        C24750yX.A0G(context, 0);
        AbstractC93764aE.A0j(1, threadKey, fbUserSessionA06, heterogeneousMapA02);
        return MsysThreadViewActivity.A00.A01(context, fbUserSessionA06, threadKey, heterogeneousMapA02);
    }
}

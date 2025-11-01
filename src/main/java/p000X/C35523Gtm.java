package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.threadsettings2.params.ThreadSettingsParams;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.Gtm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35523Gtm implements InterfaceC30127E9n {
    public final /* synthetic */ C30446ENl A00;

    public C35523Gtm(C30446ENl c30446ENl) {
        this.A00 = c30446ENl;
    }

    @Override // p000X.InterfaceC30127E9n
    public void Cfy(int i) {
        Cfz(null, null, null, i, -1L, false);
    }

    @Override // p000X.InterfaceC30127E9n
    public void Cfz(ThreadSummary threadSummary, UserKey userKey, Capabilities capabilities, int i, long j, boolean z) {
        int i2 = C56481S9t.A0I;
        C30446ENl c30446ENl = this.A00;
        int i3 = C30446ENl.A0E;
        C0K4 c0k4 = c30446ENl.A09;
        ThreadKey threadKey = ((ThreadSettingsParams) c0k4.getValue()).A01;
        String str = ((ThreadSettingsParams) c0k4.getValue()).A03;
        C24750yX.A0G(threadKey, 0);
        C56481S9t c56481S9t = new C56481S9t();
        Bundle bundleA0A = AbstractC22359AkK.A0A(threadKey);
        bundleA0A.putParcelable(AbstractC22351AkC.A00(528), userKey);
        bundleA0A.putInt(C18M.A00(435), i);
        bundleA0A.putBoolean(AbstractC22351AkC.A00(672), z);
        bundleA0A.putParcelable("thread_summary", threadSummary);
        bundleA0A.putString(AbstractC22351AkC.A00(30), str);
        bundleA0A.putParcelable("thread_capabilities", capabilities);
        bundleA0A.putLong(AbstractC22351AkC.A00(142), j);
        c56481S9t.setArguments(bundleA0A);
        C0A7 c0a7A0L = AbstractC22358AkJ.A0L(c30446ENl);
        c0a7A0L.A0O(c56481S9t, C30446ENl.A0E);
        c0a7A0L.A0X(null);
        c0a7A0L.A07();
    }
}

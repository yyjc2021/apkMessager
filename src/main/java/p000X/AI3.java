package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public final class AI3 implements InterfaceC22127AgD {
    public Fragment A00;
    public ThreadKey A01;
    public InterfaceC90084Ig A02;
    public Function1 A03;

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        Fragment fragment;
        Context context;
        C0X0 c0x0BjJ = this.A02.BjJ();
        if (c0x0BjJ == null || (fragment = this.A00) == null || (context = fragment.getContext()) == null) {
            return;
        }
        AbstractC272018e.A05(83302);
        D1E.A00(context, c0x0BjJ, fragment.getViewLifecycleOwner(), AbstractC93764aE.A08(context), this.A01, null, this.A03, true);
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}

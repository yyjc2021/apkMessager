package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes5.dex */
public final class AI7 implements InterfaceC22127AgD {
    public View A00;
    public FbUserSession A01;
    public ThreadKey A02;
    public MigColorScheme A03;
    public InterfaceC90084Ig A04;
    public String A05;
    public String A06;

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        C24750yX.A0G(c41681s6, 0);
        C27834D8r c27834D8r = (C27834D8r) C272118f.A01(69309);
        ThreadKey threadKey = this.A02;
        C27834D8r.A01(EnumC26019CNt.LONG_PRESS_MENU, threadKey, c27834D8r, null, null);
        C0X0 c0x0BjJ = this.A04.BjJ();
        if (c0x0BjJ == null || c0x0BjJ.A0B) {
            return;
        }
        Activity activity = c0x0BjJ.A05.A00;
        if (activity == null || !activity.isFinishing()) {
            Activity activity2 = c0x0BjJ.A05.A00;
            if ((activity2 == null || !activity2.isDestroyed()) && (c0x0BjJ.A05.A00 instanceof FragmentActivity)) {
                Context context = c41681s6.A0C;
                ((C143036mS) AbstractC165607oQ.A13(context, 82658)).A0M(context, c0x0BjJ, C2ON.A0s, threadKey, new L8D(30, c41681s6, c0x0BjJ, this), AXU.A00);
            }
        }
    }

    @Override // p000X.InterfaceC22127AgD
    public void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        ((C27834D8r) C272118f.A01(69309)).A02(null, EnumC26019CNt.LONG_PRESS_MENU, this.A02, null, null, AbstractC10760Rg.A0Z(this.A05, "_context_menu"));
    }
}

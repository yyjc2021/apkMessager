package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.dialog.MenuDialogFragment;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$color.C01872;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;

/* renamed from: X.848, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass848 implements InterfaceC22350AkB {
    public static final Set A05;
    public final Context A00;
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final InterfaceC21959AdI A03;
    public final InterfaceC90084Ig A04;

    static {
        Set setSingleton = Collections.singleton("xma_poll_details_planning_actions_button");
        C24750yX.A0C(setSingleton);
        A05 = setSingleton;
    }

    @NeverInline
    public AnonymousClass848(Context context, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC21959AdI interfaceC21959AdI, InterfaceC90084Ig interfaceC90084Ig) {
        C18Q.A0W(context, interfaceC90084Ig, fbUserSession);
        C24750yX.A0G(interfaceC21959AdI, 5);
        this.A00 = context;
        this.A04 = interfaceC90084Ig;
        this.A01 = fbUserSession;
        this.A02 = threadKey;
        this.A03 = interfaceC21959AdI;
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) throws NumberFormatException {
        BTI bti;
        C9HV c9hv;
        String str;
        C24750yX.A0H(c113955Wf, 1, c130906Du);
        if (A05.contains(c130906Du.A06) && (bti = c113955Wf.A03) != null && (c9hv = (C9HV) bti.A01) != null && (str = c9hv.A01) != null) {
            long j = Long.parseLong(str);
            C0X0 c0x0BjJ = this.A04.BjJ();
            if (c0x0BjJ != null) {
                C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                GSX gsx = new GSX();
                gsx.A02 = 1;
                gsx.A03 = 2132030598;
                gsx.A01 = c45761zkA0O.A01();
                gsx.A00 = C01872._name_removed__res_0x7f1802b7;
                ArrayList arrayListA1E = AbstractC16250gj.A1E(new MenuDialogItem(gsx));
                C1518378o c1518378o = new C1518378o();
                c1518378o.A00 = 2132030568;
                c1518378o.A03 = arrayListA1E;
                MenuDialogFragment menuDialogFragmentA06 = MenuDialogFragment.A06(new MenuDialogParams(c1518378o));
                menuDialogFragmentA06.A02 = new AC8(this, j);
                menuDialogFragmentA06.A0x(c0x0BjJ, "PollXmaPlanningActionsCtaHandler");
                return true;
            }
        }
        return false;
    }
}

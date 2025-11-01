package p000X;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import com.facebook.messaging.aibot.aiplugins.subscriptions.dialog.AiSingleSubscriptionBottomSheetDialogFragment;
import com.facebook.messaging.aibot.aiplugins.subscriptions.dialog.AiSubscriptionsBottomSheetDialogFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* renamed from: X.84D, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C84D implements InterfaceC22350AkB {
    public static final Set A02 = AbstractC23750vr.A07("xma_meta_ai_subscriptions", "xma_meta_ai_reminders", "xma_meta_ai_single_subscription");
    public final ThreadKey A00;
    public final InterfaceC90084Ig A01;

    @NeverInline
    public C84D(ThreadKey threadKey, InterfaceC90084Ig interfaceC90084Ig) {
        C18P.A1I(interfaceC90084Ig, threadKey);
        this.A01 = interfaceC90084Ig;
        this.A00 = threadKey;
    }

    @Override // p000X.InterfaceC22078AfE
    public /* synthetic */ boolean Buz(View view, InterfaceC1519178w interfaceC1519178w, C113955Wf c113955Wf) {
        return AbstractC204309mp.A00(view, interfaceC1519178w, c113955Wf, this);
    }

    @Override // p000X.InterfaceC22350AkB
    public boolean Bv0(View view, C130906Du c130906Du, C113955Wf c113955Wf) {
        C0X0 c0x0BjJ;
        long jA0w;
        Integer num;
        Long l;
        C24750yX.A0G(c130906Du, 2);
        Set set = A02;
        String str = c130906Du.A06;
        if (!set.contains(str) || (c0x0BjJ = this.A01.BjJ()) == null) {
            return false;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 1111357990) {
            if (iHashCode == 1261010660) {
                if (!str.equals("xma_meta_ai_single_subscription") || (l = c130906Du.A05) == null) {
                    return false;
                }
                AiSingleSubscriptionBottomSheetDialogFragment.A03.A00(c0x0BjJ, this.A00.A0w(), l.longValue());
                return true;
            }
            if (iHashCode != 1918997873 || !str.equals("xma_meta_ai_reminders")) {
                return false;
            }
            C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
            jA0w = this.A00.A0w();
            num = C0RG.A01;
        } else {
            if (!str.equals("xma_meta_ai_subscriptions")) {
                return false;
            }
            C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
            jA0w = this.A00.A0w();
            num = C0RG.A00;
        }
        C24750yX.A0G(num, 2);
        C09Z aiSubscriptionsBottomSheetDialogFragment = (C09Z) c0x0BjJ.A0a("AiBotManageSubscriptionActionDrawerListener");
        if (aiSubscriptionsBottomSheetDialogFragment == null) {
            aiSubscriptionsBottomSheetDialogFragment = new AiSubscriptionsBottomSheetDialogFragment();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putLong(AbstractC22351AkC.A00(760), jA0w);
            bundleA0G.putString(AbstractC76793hO.A00(85), AbstractC22351AkC.A00(num.intValue() != 0 ? 317 : 318));
            aiSubscriptionsBottomSheetDialogFragment.setArguments(bundleA0G);
        }
        Dialog dialog = aiSubscriptionsBottomSheetDialogFragment.mDialog;
        if (dialog == null || !dialog.isShowing()) {
            aiSubscriptionsBottomSheetDialogFragment.A0x(c0x0BjJ, "AiBotManageSubscriptionActionDrawerListener");
        }
        return true;
    }
}

package p000X;

import android.content.Intent;
import com.facebook.messaging.aibot.aiplugins.search.activity.AISearchSourceBottomSheetActivity;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.DfH, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28694DfH implements Runnable {
    public static final String __redex_internal_original_name = "AiBotEmbodimentFragment$onViewCreated$1$1$2$1$1";
    public final /* synthetic */ C23925BRc A00;
    public final /* synthetic */ C23330B3z A01;

    @NeverInline
    public RunnableC28694DfH(C23925BRc c23925BRc, C23330B3z c23330B3z) {
        this.A01 = c23330B3z;
        this.A00 = c23925BRc;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C23330B3z c23330B3z = this.A01;
        C23925BRc c23925BRc = this.A00;
        if (c23925BRc != null) {
            int i = c23925BRc.f1059$t;
            if (i == 0) {
                C0LZ c0lz = (ECD) c23925BRc.A00;
                C51q c51qA00 = ((C51p) C273418w.A0D(c23330B3z.A0C)).A00(c23330B3z.getActivity());
                if (!c51qA00.BRh("android.permission.RECORD_AUDIO")) {
                    c51qA00.AHd(new M0l(c0lz, 0), "android.permission.RECORD_AUDIO");
                    return;
                } else {
                    ((AbstractC879847y) c0lz).A0U(AnonymousClass001.A0K());
                    return;
                }
            }
            if (i == 1) {
                InterfaceC44165Ks9 interfaceC44165Ks9 = (InterfaceC44165Ks9) c23925BRc.A00;
                if (interfaceC44165Ks9 instanceof C28549Dcd) {
                    Intent data = C18N.A0E(c23330B3z.requireContext(), AISearchSourceBottomSheetActivity.class).setData(C0C4.A04(((C28549Dcd) interfaceC44165Ks9).A00));
                    C24750yX.A0C(data);
                    AbstractC22353AkE.A18(data, c23330B3z, C18O.A0M());
                    return;
                }
                return;
            }
        }
        throw C18N.A16();
    }
}

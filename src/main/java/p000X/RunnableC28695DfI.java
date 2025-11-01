package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.facebook.xapp.messaging.threadview.surface.key.SurfaceKey;

/* renamed from: X.DfI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28695DfI implements Runnable {
    public static final String __redex_internal_original_name = "AiBotImmersiveActiveFragment$observeUiState$1$1$2$1$1";
    public final /* synthetic */ B6C A00;
    public final /* synthetic */ E6B A01;

    public RunnableC28695DfI(B6C b6c, E6B e6b) {
        this.A00 = b6c;
        this.A01 = e6b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        View view;
        C03R c03r;
        B6C b6c = this.A00;
        E6B e6b = this.A01;
        if (!(e6b instanceof COC) && b6c.composerView == null && (frameLayout = b6c.composerContainer) != null && (view = b6c.mView) != null) {
            Context contextRequireContext = b6c.requireContext();
            C137236bs c137236bs = (C137236bs) b6c.composerContext$delegate.getValue();
            ThreadKey threadKey = C23156Ay8.A00(b6c).A03;
            SurfaceKey surfaceKey = AbstractC22355AkG.A0Q(b6c).A0A;
            FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(b6c.fbUserSession$delegate);
            int id = view.getId();
            C34921ew c34921ew = new C34921ew(b6c, B6C.__redex_internal_original_name);
            EnumC28021Bz enumC28021Bz = (EnumC28021Bz) b6c.threadViewSource$delegate.getValue();
            boolean z = C23156Ay8.A00(b6c).A07;
            Bundle bundle = b6c.savedInstanceState;
            boolean zA1W = C18O.A1W(C23156Ay8.A00(b6c).A00, COB.A03);
            boolean z2 = C23156Ay8.A00(b6c).A04.A0U;
            C143526nJ c143526nJ = (C143526nJ) b6c.composerEventQueue$delegate.getValue();
            InterfaceC144396ol interfaceC144396ol = b6c.composerVoiceHandler;
            C23924BRb c23924BRb = C23156Ay8.A00(b6c).A01;
            C03R c03r2 = c23924BRb != null ? c23924BRb.A0W : null;
            C23924BRb c23924BRb2 = C23156Ay8.A00(b6c).A01;
            C03R c03r3 = c23924BRb2 != null ? c23924BRb2.A0V : null;
            C23924BRb c23924BRb3 = C23156Ay8.A00(b6c).A01;
            Integer num = (c23924BRb3 == null || (c03r = c23924BRb3.A0W) == null) ? null : (Integer) c03r.first;
            C23156Ay8 c23156Ay8A0Q = AbstractC22355AkG.A0Q(b6c);
            C23924BRb c23924BRb4 = C23156Ay8.A00(b6c).A01;
            String str = c23924BRb4 != null ? c23924BRb4.A0H : null;
            boolean zAreEqual = C24750yX.areEqual(C23156Ay8.A00(b6c).A04.A08, C25867CHn.A00);
            C23924BRb c23924BRb5 = C23156Ay8.A00(b6c).A01;
            String str2 = c23924BRb5 != null ? c23924BRb5.A0I : null;
            InterfaceC30097E8j interfaceC30097E8j = b6c.inThreadEditingAiBotOptionsLauncher;
            C273418w.A0G(b6c.aiBotGating$delegate);
            boolean zA1X = C18N.A1X(AbstractC93734aB.A0o(b6c.fbUserSession$delegate.getValue(), 0), 72340211487543857L);
            AbstractC93764aE.A0k(1, c137236bs, threadKey, surfaceKey);
            C18O.A1Q(fbUserSessionA0C, 5, enumC28021Bz);
            C24750yX.A0G(c23156Ay8A0Q, 17);
            AbstractC22357AkI.A1S(c143526nJ, 21, interfaceC144396ol);
            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
            C35821gg c35821ggA00 = C35811gf.A00();
            c35821ggA00.A01(ThreadViewAiBotParamsMetadata.A10, AbstractC27699D0j.A00(contextRequireContext, enumC28021Bz, num, str, str2, c03r2, c03r3, zA1W, z, true, z2, false, false, zAreEqual, zA1X));
            C146176s7 c146176s7 = (C146176s7) AbstractC272018e.A05(82617);
            C6BA c6ba = C6BA.A00;
            C24750yX.A0D(c6ba);
            LithoView lithoViewA00 = c146176s7.A00(contextRequireContext, bundle, frameLayout, b6c, fbUserSessionA0C, c34921ew, new C28164DOo(), c6ba, c23156Ay8A0Q, interfaceC144396ol, interfaceC30097E8j, null, new C146196s9(), c137236bs, c143526nJ, c35821ggA00.A00(), new MailboxThreadSourceKey(threadKey, surfaceKey), new C159817eQ(), enumC28021Bz.toString(), id);
            AbstractC145966rZ.A00(lithoViewA00, -2);
            b6c.composerView = lithoViewA00;
            frameLayout.addView(lithoViewA00);
        }
        if (b6c.isAdded()) {
            View view2 = b6c.loadingSpinner;
            if (view2 != null) {
                view2.setVisibility(e6b != COC.A03 ? 8 : 0);
            }
            C0X0 childFragmentManager = b6c.getChildFragmentManager();
            COB cob = COB.A02;
            Fragment fragmentA0a = childFragmentManager.A0a(e6b == cob ? C34231dc.__redex_internal_original_name : e6b == COB.A03 ? "EmbodimentFragment" : null);
            if (fragmentA0a == null || !fragmentA0a.isVisible()) {
                if (e6b == cob) {
                    B6C.A04(b6c);
                    return;
                }
                if (e6b == COB.A03) {
                    Fragment fragmentA0a2 = b6c.getChildFragmentManager().A0a(C34231dc.__redex_internal_original_name);
                    if (fragmentA0a2 != null) {
                        C0A7 c0a7A0H = AbstractC22360AkL.A0H(b6c);
                        c0a7A0H.A0K(fragmentA0a2);
                        c0a7A0H.A07();
                    }
                    Cx0 cx0 = b6c.keyboardInsetManager;
                    if (cx0 == null) {
                        B6C.A03(b6c);
                    } else {
                        cx0.A00(C29684Dwd.A01(b6c, 7));
                    }
                }
            }
        }
    }
}

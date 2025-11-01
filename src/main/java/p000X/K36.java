package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.pagerindicator.TabbedViewPagerIndicator;
import com.facebook.messaging.aibot.digest.p023ui.MetaAiDigestFragment;
import com.facebook.messaging.montage.viewer.MontageViewerFragment;
import com.facebook.payments.p2p.messenger.core.prefs.transactions.MessengerPayHistoryActivity;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class K36 implements InterfaceC12370Yv {

    /* renamed from: $t */
    public final int f2349$t;
    public final Object A00;

    @NeverInline
    public K36(Object obj, int i) {
        this.f2349$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ4(int i) {
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ5(int i, float f, int i2) {
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ6(int i) {
        View childAt;
        switch (this.f2349$t) {
            case 0:
                ((C23127Axe) ((MetaAiDigestFragment) this.A00).A08.getValue()).A03.D60(Integer.valueOf(i));
                break;
            case 1:
                C41707JmA c41707JmA = (C41707JmA) this.A00;
                int i2 = c41707JmA.A0L.A01;
                for (int i3 = 0; i3 < i2; i3++) {
                    TabbedViewPagerIndicator tabbedViewPagerIndicator = c41707JmA.A0C;
                    if (i3 >= 0 && i3 < tabbedViewPagerIndicator.A04().getChildCount() && (childAt = tabbedViewPagerIndicator.A04().getChildAt(i3)) != null) {
                        childAt.setSelected(AnonymousClass001.A1P(i, i3));
                    }
                }
                break;
            case 2:
                MontageViewerFragment montageViewerFragment = (MontageViewerFragment) this.A00;
                FGB fgb = montageViewerFragment.A0I;
                if (fgb != null) {
                    int iA0D = fgb.A0D() - i;
                    FbUserSession fbUserSession = montageViewerFragment.A06;
                    Preconditions.checkNotNull(fbUserSession);
                    if (iA0D == C18N.A08(C1CO.A05(fbUserSession), 72623168217941273L)) {
                        montageViewerFragment.A1V.BeH();
                        break;
                    }
                }
                break;
            case 3:
                MessengerPayHistoryActivity messengerPayHistoryActivity = (MessengerPayHistoryActivity) this.A00;
                MJ0 mj0A1A = MessengerPayHistoryActivity.A1A(i);
                C37654HuT c37654HuTA00 = C37654HuT.A00((C35291fi) messengerPayHistoryActivity.A01.get());
                C45075LNs c45075LNs = new C45075LNs("p2p_history_visible_tab");
                c45075LNs.A0E("pigeon_reserved_keyword_module", "p2p_settings");
                c45075LNs.A0E("tab_name", mj0A1A.toString());
                c37654HuTA00.A03(c45075LNs);
                break;
            default:
                SIQ siq = (SIQ) this.A00;
                SIQ.A0C(AbstractC22358AkJ.A0N(siq.getContext()), siq, i, true, false);
                break;
        }
    }
}

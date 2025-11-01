package p000X;

import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.glyph.GlyphButton;
import com.facebook.litho.LithoView;
import com.facebook.messaging.reactions.MessageReactionsOverlayView;
import com.facebook.messaging.reactions.plugins.reactionsactionsdrawer.themed.ThemedReactionsActionDrawerPresenter;
import com.facebook.messaging.threadview.notificationbanner.view.ThreadViewAggregatedNotificationView;
import com.facebook.messaging.threadview.notificationbanner.view.ThreadViewMultiLineNotificationView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Tfc */
/* loaded from: classes11.dex */
public final class C58953Tfc implements InterfaceC162357ib {

    /* renamed from: $t */
    public final int f3367$t;
    public final Object A00;

    public C58953Tfc(Object obj, int i) {
        this.f3367$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC162357ib
    public void CZz() {
        MigColorScheme migColorSchemeA02;
        ThreadThemeInfo threadThemeInfoBIk;
        C84583wT c84583wT;
        ThreadViewAggregatedNotificationView threadViewAggregatedNotificationView;
        switch (this.f3367$t) {
            case 0:
                MessageReactionsOverlayView messageReactionsOverlayView = (MessageReactionsOverlayView) this.A00;
                C57238SjP c57238SjP = messageReactionsOverlayView.A08;
                if (c57238SjP != null) {
                    InterfaceC187048r6 interfaceC187048r6 = messageReactionsOverlayView.A05.A00;
                    TLP tlp = c57238SjP.A00.A00;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = tlp.A06;
                    c1ye.A05(AbstractC93724aA.A00(407), "handleThemeChange");
                    try {
                        if (!TLP.A01(tlp)) {
                            if (TLP.A00(tlp)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.reactions.reactionsactionsdrawer.contextmenu.ReactionsContextMenuPresenter", "handleThemeChange");
                            }
                            return;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.reactions.reactionsactionsdrawer.themed.ThemedReactionsActionDrawerPresenter", "handleThemeChange");
                        try {
                            try {
                                ThemedReactionsActionDrawerPresenter themedReactionsActionDrawerPresenter = tlp.A09;
                                LithoView lithoView = themedReactionsActionDrawerPresenter.A02;
                                if (lithoView != null) {
                                    FbUserSession fbUserSession = themedReactionsActionDrawerPresenter.A01;
                                    new C41681s6(themedReactionsActionDrawerPresenter.A00);
                                    lithoView.A11(ThemedReactionsActionDrawerPresenter.A00(fbUserSession, interfaceC187048r6, themedReactionsActionDrawerPresenter));
                                }
                            } finally {
                                C18P.A18(c1ye);
                            }
                        } catch (Exception e) {
                            throw e;
                        }
                        return;
                    } finally {
                        c1ye.A00();
                    }
                }
                return;
            case 1:
                ThreadViewAggregatedNotificationView threadViewAggregatedNotificationView2 = (ThreadViewAggregatedNotificationView) this.A00;
                C135306Wa c135306Wa = threadViewAggregatedNotificationView2.A0D;
                C6T7 c6t7 = threadViewAggregatedNotificationView2.A0B;
                migColorSchemeA02 = c135306Wa.A02(c6t7.A00);
                InterfaceC187048r6 interfaceC187048r62 = c6t7.A00;
                threadThemeInfoBIk = interfaceC187048r62 != null ? interfaceC187048r62.BIk() : null;
                TextView textView = threadViewAggregatedNotificationView2.A02;
                if (textView != null) {
                    ECG.A1B(textView, migColorSchemeA02);
                    TextView textView2 = threadViewAggregatedNotificationView2.A03;
                    if (textView2 != null) {
                        textView2.setTextColor(migColorSchemeA02.B7S());
                        GlyphButton glyphButton = threadViewAggregatedNotificationView2.A04;
                        if (glyphButton != null) {
                            glyphButton.A02(migColorSchemeA02.BCP());
                            c84583wT = threadViewAggregatedNotificationView2.A0C;
                            threadViewAggregatedNotificationView = threadViewAggregatedNotificationView2;
                            break;
                        } else {
                            C24750yX.A0O("dismissButton");
                        }
                    } else {
                        C24750yX.A0O("secondaryTextView");
                    }
                } else {
                    C24750yX.A0O("primaryTextView");
                }
                throw C0RU.createAndThrow();
            default:
                ThreadViewMultiLineNotificationView threadViewMultiLineNotificationView = (ThreadViewMultiLineNotificationView) this.A00;
                C135306Wa c135306Wa2 = threadViewMultiLineNotificationView.A0D;
                C6T7 c6t72 = threadViewMultiLineNotificationView.A0B;
                migColorSchemeA02 = c135306Wa2.A02(c6t72.A00);
                InterfaceC187048r6 interfaceC187048r63 = c6t72.A00;
                threadThemeInfoBIk = interfaceC187048r63 != null ? interfaceC187048r63.BIk() : null;
                ECG.A1B(threadViewMultiLineNotificationView.A01, migColorSchemeA02);
                threadViewMultiLineNotificationView.A02.setTextColor(migColorSchemeA02.B7S());
                threadViewMultiLineNotificationView.A03.A02(migColorSchemeA02.BCP());
                c84583wT = threadViewMultiLineNotificationView.A0C;
                threadViewAggregatedNotificationView = threadViewMultiLineNotificationView;
                break;
        }
        AbstractC210069z9.A01(threadViewAggregatedNotificationView, c84583wT, migColorSchemeA02, threadThemeInfoBIk);
    }
}

package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GD5 {
    public Context A00;
    public EnumC32520FNw A01;
    public FbUserSession A02;
    public C30299EHe A03;
    public FeedbackReportFragment A04;
    public ThreadKey A05;
    public ThreadSummary A06;
    public C34447GSv A07;
    public C33417FpI A08;
    public GR6 A09;
    public String A0A;

    public GD5() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public void A00() {
        FeedbackReportFragment feedbackReportFragment = this.A04;
        if (feedbackReportFragment == null) {
            throw AnonymousClass001.A0O();
        }
        User user = feedbackReportFragment.A0P;
        if (user != null) {
            GQZ gqz = feedbackReportFragment.A0L;
            if (gqz == null) {
                C24750yX.A0O("blockDialogManager");
                throw C0RU.createAndThrow();
            }
            Context contextRequireContext = feedbackReportFragment.requireContext();
            String strA03 = user.A0a.A03();
            GUR gur = new GUR(user, feedbackReportFragment, 7);
            C273418w.A0G(gqz.A01);
            MigColorScheme migColorScheme = gqz.A04;
            C24750yX.A0I(contextRequireContext, migColorScheme);
            C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorScheme);
            HT1 ht1 = (HT1) C273418w.A0D(gqz.A03);
            String str = gqz.A05;
            c23061AwO.A0P(AbstractC165617oR.A0t(ht1, strA03, str, 2132026185));
            c23061AwO.A0J(((HT1) C273418w.A0D(gqz.A03)).getString(2132026184, strA03, gqz.A06, str));
            c23061AwO.A0K(true);
            c23061AwO.A08(null);
            c23061AwO.A0D(gur, 2132026183);
            gqz.A00 = c23061AwO.A03();
        }
    }

    public void A01() {
        FeedbackReportFragment feedbackReportFragment = this.A04;
        if (feedbackReportFragment == null) {
            throw AnonymousClass001.A0O();
        }
        User user = feedbackReportFragment.A0P;
        if (user != null) {
            C272118f.A01(99183);
            GUR gur = new GUR(user, feedbackReportFragment, 8);
            GTO gto = new GTO(6);
            FbUserSession fbUserSession = feedbackReportFragment.A00;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (!C182508iO.A00(fbUserSession)) {
                User user2 = feedbackReportFragment.A0Q;
                boolean zA1Y = AbstractC93754aD.A1Y(feedbackReportFragment.A0l);
                if (user2 != null) {
                    if (!zA1Y) {
                        zA1Y = user2.A05;
                    }
                }
                if (!zA1Y) {
                    GQZ gqz = feedbackReportFragment.A0L;
                    if (gqz != null) {
                        if (feedbackReportFragment.A00 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Context contextRequireContext = feedbackReportFragment.requireContext();
                        Name name = user.A0a;
                        String strA03 = name.A03();
                        C24750yX.A0C(strA03);
                        String strA00 = name.A00();
                        C24750yX.A0C(strA00);
                        boolean zA0D = user.A0D();
                        InterfaceC12750aj interfaceC12750aj = feedbackReportFragment.A0X;
                        if (interfaceC12750aj == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        Object obj = interfaceC12750aj.get();
                        C24750yX.A0C(obj);
                        gqz.A03(contextRequireContext, gur, gto, strA03, strA00, zA0D, AnonymousClass001.A1U(obj));
                    }
                    C24750yX.A0O("blockDialogManager");
                    throw C0RU.createAndThrow();
                }
            }
            GQZ gqz2 = feedbackReportFragment.A0L;
            if (gqz2 != null) {
                if (feedbackReportFragment.A00 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                gqz2.A02(feedbackReportFragment.requireContext(), gur, gto, feedbackReportFragment.A0Q);
            }
            C24750yX.A0O("blockDialogManager");
            throw C0RU.createAndThrow();
        }
        C34447GSv c34447GSv = this.A07;
        ThreadKey threadKey = this.A05;
        String str = this.A0A;
        if (str == null) {
            str = "";
        }
        FNA fna = FNA.A0C;
        EnumC32520FNw enumC32520FNw = this.A01;
        ThreadSummary threadSummary = this.A06;
        c34447GSv.A0B(enumC32520FNw, threadKey, fna, null, threadSummary != null ? threadSummary.A1Y : null, str);
    }
}

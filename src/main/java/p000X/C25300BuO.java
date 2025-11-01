package p000X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.polling.PollingInputParams;
import com.facebook.messaging.polling.datamodels.PollingPublishedOption;
import com.facebook.messaging.polling.plugins.interfaces.pollvoterslistdata.PollVotersListDataProviderInterfaceSpec$DataSourceOverride;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;

/* renamed from: X.BuO, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25300BuO extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C58W A01;

    public C25300BuO() {
        super("PollVotingPublishedOptionComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        EnumC28011By enumC28011By;
        String str;
        switch (c89744Gn.A01) {
            case -1850725627:
                C4AQ c4aq = c89744Gn.A00.A01;
                View view = ((C4b5) obj).A00;
                C58W c58w = ((C25300BuO) c4aq).A01;
                C24750yX.A0H(c58w, 1, view);
                view.performHapticFeedback(1);
                c58w.A01.Cec(c58w.A00, !c58w.A02.A06);
                return null;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                return null;
            case 466811311:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                int iA01 = AnonymousClass001.A01(c89744Gn.A03[0]);
                View view2 = c27632Cyy.A00;
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompat = c27632Cyy.A02;
                C0U5 c0u5 = c27632Cyy.A01;
                C18Q.A0J(0, c41681s6, view2, accessibilityNodeInfoCompat, c0u5);
                c0u5.A0Z(view2, accessibilityNodeInfoCompat);
                C0QJ c0qj = C0QJ.A08;
                AbstractC165627oS.A1D(accessibilityNodeInfoCompat, AbstractC165607oQ.A09(c41681s6).getString(iA01));
                return null;
            case 704409024:
                C25300BuO c25300BuO = (C25300BuO) c89744Gn.A00.A01;
                FbUserSession fbUserSession = c25300BuO.A00;
                C58W c58w2 = c25300BuO.A01;
                C18P.A1I(fbUserSession, c58w2);
                AbstractC272018e.A05(163932);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "show_voters");
                if (c62112rgA0A.isSampled()) {
                    B2E b2e = new B2E();
                    b2e.A01(EnumC56823SXl.TEXT_POLL, "poll_type");
                    c62112rgA0A.A7h(b2e, "poll");
                    c62112rgA0A.Beo();
                }
                C58345TAt c58345TAt = c58w2.A03;
                PollingPublishedOption pollingPublishedOption = c58w2.A02;
                C24750yX.A0G(pollingPublishedOption, 0);
                C26966CmU c26966CmU = c58345TAt.A00.A03;
                if (c26966CmU != null) {
                    C23362B5i c23362B5i = c26966CmU.A00;
                    PollingInputParams pollingInputParams = c23362B5i.A02;
                    ThreadKey threadKey = null;
                    if (pollingInputParams == null) {
                        str = "pollingInputParams";
                    } else {
                        String str2 = pollingInputParams.A04;
                        C27439Cv8 c27439Cv8 = (C27439Cv8) C273418w.A0D(c23362B5i.A07);
                        FbUserSession fbUserSession2 = c23362B5i.A00;
                        if (fbUserSession2 != null) {
                            boolean zA00 = c27439Cv8.A00(c23362B5i.requireContext(), fbUserSession2, c23362B5i.A01);
                            ThreadSummary threadSummary = c23362B5i.A01;
                            if (threadSummary != null) {
                                enumC28011By = threadSummary.A0c;
                                threadKey = threadSummary.A0i;
                            } else {
                                enumC28011By = null;
                            }
                            C23365B5l c23365B5l = new C23365B5l();
                            Bundle bundleA0G = C18N.A0G();
                            bundleA0G.putString("poll_id", str2);
                            bundleA0G.putParcelable("poll_published_option", pollingPublishedOption);
                            bundleA0G.putParcelable("data_source_override", zA00 ? PollVotersListDataProviderInterfaceSpec$DataSourceOverride.A03 : PollVotersListDataProviderInterfaceSpec$DataSourceOverride.A02);
                            bundleA0G.putSerializable("folder_name", enumC28011By);
                            bundleA0G.putParcelable("thread_key", threadKey);
                            c23365B5l.setArguments(bundleA0G);
                            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(c23362B5i);
                            c0a7A0L.A0F(R.anim._name_removed__res_0x7f010067, R.anim._name_removed__res_0x7f01006d, R.anim._name_removed__res_0x7f010066, R.anim._name_removed__res_0x7f01006e);
                            c0a7A0L.A0T(c23365B5l, "voters", R.id._name_removed__res_0x7f0b11cf);
                            c0a7A0L.A0X(null);
                            c0a7A0L.A06();
                            return null;
                        }
                        str = "fbUserSession";
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        String quantityString;
        FbUserSession fbUserSession = this.A00;
        C58W c58w = this.A01;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C24750yX.A0G(c58w, 2);
        C2NL c2nl = (C2NL) C272118f.A01(16776);
        C48332Ba c48332Ba = (C48332Ba) C1C7.A02(null, fbUserSession, 65744);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0T();
        AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
        C18O.A13(anonymousClass273A01, enumC45451zD, anonymousClass277);
        anonymousClass273A01.A2U();
        PollingPublishedOption pollingPublishedOption = c58w.A02;
        boolean z = pollingPublishedOption.A06;
        boolean z2 = c58w.A06;
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        CharSequence charSequence = pollingPublishedOption.A05;
        anonymousClass273A012.A2L(charSequence);
        anonymousClass273A012.A28("android.widget.CompoundButton");
        boolean z3 = !z2;
        anonymousClass273A012.A2E(z3);
        anonymousClass273A012.A1B(8);
        anonymousClass273A012.A2J(z);
        anonymousClass273A012.A1h(c41681s6.A0G(C25300BuO.class, "PollVotingPublishedOptionComponent", AnonymousClass001.A1Z(z ? 2132030617 : 2132030619), 466811311));
        AbstractC22354AkF.A1H(anonymousClass273A012, c41681s6, C25300BuO.class, "PollVotingPublishedOptionComponent", -1850725627);
        anonymousClass273A012.A0K();
        MigColorScheme migColorScheme = c58w.A04;
        BZV bzvA05 = C25398Bvy.A05(c41681s6);
        bzvA05.A2P(fbUserSession);
        bzvA05.A01.A05 = z;
        bzvA05.A2Q(migColorScheme);
        bzvA05.A2M(z3);
        AbstractC22354AkF.A1H(bzvA05, c41681s6, C25300BuO.class, "PollVotingPublishedOptionComponent", -1850725627);
        bzvA05.A0L();
        anonymousClass273A012.A2O(bzvA05);
        C24750yX.A0C(charSequence);
        boolean z4 = !pollingPublishedOption.A01.isEmpty();
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2c();
        c2heA05.A2U();
        c2heA05.A2q(charSequence);
        c2heA05.A2p(migColorScheme);
        c2heA05.A0v(18.0f);
        AbstractC165617oR.A1I(c2heA05, enumC45451zD);
        if (!z4) {
            AbstractC165617oR.A1E(c2heA05, EnumC45451zD.A03);
        }
        c2heA05.A0K();
        anonymousClass273A012.A2O(c2heA05);
        anonymousClass273A01.A2O(anonymousClass273A012);
        PollingPublishedOption pollingPublishedOption2 = c58w.A02;
        MigColorScheme migColorScheme2 = c58w.A04;
        ImmutableList immutableList = pollingPublishedOption2.A01;
        C24750yX.A0C(immutableList);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            builderA0x.add((Object) C18N.A0a(AnonymousClass001.A0h(c4ggA0e)));
        }
        ImmutableList immutableListA01 = C1C4.A01(builderA0x);
        int size = pollingPublishedOption2.A00;
        if (size <= immutableListA01.size()) {
            size = immutableListA01.size();
        }
        C56842ge c56842geA05 = C56832gd.A05(c41681s6);
        c56842geA05.A2T(fbUserSession);
        C56832gd c56832gd = c56842geA05.A01;
        c56832gd.A00 = size;
        AbstractC22356AkH.A1M(c56842geA05, null, immutableListA01);
        if (immutableListA01.isEmpty()) {
            quantityString = "";
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            boolean zA1W = AbstractC165627oS.A1W(size, 3);
            int size2 = immutableListA01.size();
            int iMin = zA1W ? Math.min(2, size2) : Math.min(size2, 3);
            int iMax = Math.max(size - iMin, zA0Q ? 1 : 0);
            for (int i = 0; i < iMin; i++) {
                AbstractC49542Gf.A08(c2nl.A02(c48332Ba.A00((UserKey) immutableListA01.get(i)), false), sbA0k, C18O.A1T(i));
            }
            quantityString = AbstractC165607oQ.A09(c41681s6).getQuantityString(R.plurals._name_removed__res_0x7f1200e9, iMax, AnonymousClass001.A1a(sbA0k, iMax));
            C24750yX.A0C(quantityString);
        }
        c56842geA05.A2L(quantityString);
        c56842geA05.A1h(c41681s6.A0G(C25300BuO.class, "PollVotingPublishedOptionComponent", AnonymousClass001.A1Z(2132030612), 466811311));
        c56842geA05.A2R(22.0f);
        c56842geA05.A2Q(6.0f);
        c56842geA05.A2P(3.0f);
        c56842geA05.A2S(3);
        c56842geA05.A2W(zA0Q);
        c56832gd.A0B = zA0Q;
        c56832gd.A01 = migColorScheme2.AlR();
        c56842geA05.A2U(migColorScheme2);
        EnumC45451zD enumC45451zD2 = EnumC45451zD.A05;
        AbstractC165617oR.A1C(c56842geA05, enumC45451zD2);
        C18O.A13(c56842geA05, enumC45451zD2, AnonymousClass277.LEFT);
        C18O.A13(c56842geA05, EnumC45451zD.A03, AnonymousClass277.RIGHT);
        AbstractC22354AkF.A1H(c56842geA05, c41681s6, C25300BuO.class, "PollVotingPublishedOptionComponent", 704409024);
        c56842geA05.A0L();
        anonymousClass273A01.A2O(c56842geA05);
        return anonymousClass273A01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}

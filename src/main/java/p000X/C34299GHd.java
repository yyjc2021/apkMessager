package p000X;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.integrity.frx.model.EvidenceSearchPage;
import com.facebook.messaging.integrity.frx.model.FRXPage;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.integrity.frx.p050ui.nav.FRXNavState;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.GHd */
/* loaded from: classes7.dex */
public final class C34299GHd {
    public C33787Fvi A00;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x02b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(FRXPage fRXPage, C34299GHd c34299GHd, boolean z) {
        C41681s6 c41681s6;
        C1GB c1gb;
        FbUserSession fbUserSession;
        Context context;
        String str;
        F3P f3p;
        GLC glc;
        ImmutableList.Builder builder;
        C4GG c4ggA0e;
        C35319Gq1 c35319Gq1;
        C33787Fvi c33787Fvi = c34299GHd.A00;
        if (c33787Fvi != null) {
            FeedbackReportFragment feedbackReportFragment = c33787Fvi.A00;
            if (fRXPage.A03 != null) {
                FeedbackReportFragment.A0F(feedbackReportFragment);
            } else if (fRXPage.A04 != null && !z && (c41681s6 = feedbackReportFragment.A03) != null) {
                Object systemService = c41681s6.A0C.getSystemService("input_method");
                if (systemService == null) {
                    throw AnonymousClass001.A0O();
                }
                ((InputMethodManager) systemService).toggleSoftInput(2, 0);
            }
            EvidenceSearchPage evidenceSearchPage = fRXPage.A04;
            if (evidenceSearchPage == null) {
                FRXNavState fRXNavState = feedbackReportFragment.A0H;
                C41681s6 c41681s62 = feedbackReportFragment.A03;
                GSA gsa = feedbackReportFragment.A0B;
                GD5 gd5 = feedbackReportFragment.A08;
                C34445GSt c34445GSt = feedbackReportFragment.A07;
                GQK gqk = feedbackReportFragment.A09;
                C32827Fcu c32827Fcu = feedbackReportFragment.A0C;
                MigColorScheme migColorScheme = feedbackReportFragment.A0O;
                FRXParams fRXParams = feedbackReportFragment.A0F;
                if (fRXNavState == null || c41681s62 == null || gsa == null || gd5 == null || c34445GSt == null || gqk == null || c32827Fcu == null || migColorScheme == null || fRXParams == null) {
                    c1gb = null;
                } else {
                    AbstractC272018e.A05(147813);
                    boolean z2 = fRXNavState.A00.size() > 1 || (fRXNavState.A00.size() == 1 && fRXParams.A0F);
                    ThreadSummary threadSummary = feedbackReportFragment.A0N;
                    boolean z3 = threadSummary != null && ECF.A1b(threadSummary);
                    C34121G7x c34121G7x = feedbackReportFragment.A0s;
                    boolean z4 = fRXParams.A0F;
                    C24750yX.A0G(c34121G7x, 2);
                    C35165Glf c35165Glf = new C35165Glf();
                    c35165Glf.A00 = c41681s62;
                    c35165Glf.A06 = c34121G7x;
                    c35165Glf.A0A = z2;
                    c35165Glf.A09 = z4;
                    c35165Glf.A04 = gsa;
                    c35165Glf.A02 = gd5;
                    c35165Glf.A01 = c34445GSt;
                    c35165Glf.A03 = gqk;
                    c35165Glf.A05 = c32827Fcu;
                    c35165Glf.A08 = migColorScheme;
                    c35165Glf.A0B = z3;
                    c35165Glf.A07 = feedbackReportFragment;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    FbUserSession fbUserSession2 = feedbackReportFragment.A00;
                    if (fbUserSession2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c1gb = (C1GB) fRXPage.A00(fbUserSession2, c35165Glf);
                }
                LithoView lithoView = feedbackReportFragment.A04;
                if (c1gb == null || lithoView == null) {
                    return;
                }
                lithoView.A10(c1gb);
                return;
            }
            C34180GBd c34180GBd = feedbackReportFragment.A0A;
            if (c34180GBd != null) {
                InterfaceC36293HMu interfaceC36293HMu = feedbackReportFragment.A0v;
                ImmutableList immutableList = evidenceSearchPage.A00;
                C24750yX.A0C(immutableList);
                String str2 = evidenceSearchPage.A03;
                C24750yX.A0G(interfaceC36293HMu, 0);
                String str3 = c34180GBd.A0G;
                if (str3 != null) {
                    c34180GBd.A08 = interfaceC36293HMu;
                    EnumC32448FKq enumC32448FKq = EnumC32448FKq.A03;
                    if (immutableList.contains(enumC32448FKq)) {
                        if (str2 != null) {
                            fbUserSession = c34180GBd.A01;
                            context = c34180GBd.A00;
                            FN5 fn5 = FN5.A0F;
                            glc = new GLC(new C35347GqU(context, null, fbUserSession, C30236EEi.A00(c34180GBd.A0D, fn5.loggingName).A00, fn5, null, null, c34180GBd.A0C, null, null, null), "feedback_report_fragment");
                            glc.A01(c34180GBd.A0B);
                            F3L f3l = F3L.A01;
                            ImmutableList.Builder builder2 = glc.A08;
                            builder2.add((Object) f3l);
                            C35330GqC c35330GqC = new C35330GqC();
                            c35330GqC.A00 = fbUserSession;
                            c35330GqC.A01 = str3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            builder2.add((Object) c35330GqC);
                            FUn fUn = c34180GBd.A03;
                            builder = ImmutableList.builder();
                            if (immutableList.contains(enumC32448FKq)) {
                                C34147G9h c34147G9h = (C34147G9h) C272118f.A01(99200);
                                GCG gcg = (GCG) C273318u.A05(fUn.A00, 99171);
                                FbUserSession fbUserSession3 = fUn.A01;
                                C2B8 c2b8 = C2B8.A0F;
                                GDU gduA01 = gcg.A01(fbUserSession3, c2b8);
                                new F3T(fbUserSession3, ClientDataSourceIdentifier.A0q);
                                builder.addAll(c34147G9h.A00(fbUserSession3, c2b8, gduA01).keySet());
                            }
                            glc.A02(C1C4.A01(builder));
                            C34259GFd.A00(context, fbUserSession, glc).A0E(str2);
                        }
                        if (!immutableList.contains(EnumC32448FKq.A02) || immutableList.contains(EnumC32448FKq.A04)) {
                            C34180GBd.A00(c34180GBd, null, C18N.A0c(), ImmutableList.m410of());
                            return;
                        } else {
                            c34180GBd.A01(new C35169Glj(c34180GBd));
                            return;
                        }
                    }
                    if (!immutableList.contains(EnumC32448FKq.A02)) {
                        if (immutableList.contains(EnumC32448FKq.A04)) {
                            if (str2 != null) {
                                fbUserSession = c34180GBd.A01;
                                context = c34180GBd.A00;
                                str = c34180GBd.A0G;
                                String strValueOf = String.valueOf(str);
                                MigColorScheme migColorScheme2 = c34180GBd.A0F;
                                InterfaceC36293HMu interfaceC36293HMu2 = c34180GBd.A08;
                                AbstractC22363AkO.A1U(context, fbUserSession, strValueOf, migColorScheme2);
                                F3P f3p2 = new F3P();
                                f3p2.A00 = fbUserSession;
                                f3p2.A06 = strValueOf;
                                f3p2.A05 = migColorScheme2;
                                f3p2.A02 = interfaceC36293HMu2;
                                f3p2.A04 = (EJL) C272118f.A01(99552);
                                f3p2.A01 = (C56862gg) C272118f.A01(65554);
                                f3p2.A03 = (GCt) AbstractC272018e.A07(context, 99574);
                                f3p = f3p2;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                glc = new GLC(f3p, "feedback_report_fragment");
                                glc.A01(c34180GBd.A0B);
                                FUn fUn2 = c34180GBd.A03;
                                String strValueOf2 = String.valueOf(str);
                                C24750yX.A0G(strValueOf2, 1);
                                builder = ImmutableList.builder();
                                c4ggA0e = C18N.A0e(immutableList);
                                while (c4ggA0e.hasNext()) {
                                }
                            }
                            if (immutableList.contains(EnumC32448FKq.A02)) {
                            }
                            C34180GBd.A00(c34180GBd, null, C18N.A0c(), ImmutableList.m410of());
                            return;
                        }
                        return;
                    }
                    if (str2 != null) {
                        fbUserSession = c34180GBd.A01;
                        context = c34180GBd.A00;
                        str = c34180GBd.A0G;
                        String strValueOf3 = String.valueOf(str);
                        InterfaceC36293HMu interfaceC36293HMu3 = c34180GBd.A08;
                        C18Q.A0W(context, strValueOf3, fbUserSession);
                        C35342GqO c35342GqO = new C35342GqO();
                        c35342GqO.A00 = context;
                        c35342GqO.A06 = strValueOf3;
                        c35342GqO.A02 = interfaceC36293HMu3;
                        c35342GqO.A05 = (HT1) ECG.A0p();
                        c35342GqO.A03 = (GCt) AbstractC272018e.A07(context, 99574);
                        c35342GqO.A04 = AbstractC93754aD.A0Y(context);
                        c35342GqO.A01 = fbUserSession;
                        f3p = c35342GqO;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        glc = new GLC(f3p, "feedback_report_fragment");
                        glc.A01(c34180GBd.A0B);
                        FUn fUn22 = c34180GBd.A03;
                        String strValueOf22 = String.valueOf(str);
                        C24750yX.A0G(strValueOf22, 1);
                        builder = ImmutableList.builder();
                        c4ggA0e = C18N.A0e(immutableList);
                        while (c4ggA0e.hasNext()) {
                            EnumC32448FKq enumC32448FKq2 = (EnumC32448FKq) c4ggA0e.next();
                            if (enumC32448FKq2 != null) {
                                int iOrdinal = enumC32448FKq2.ordinal();
                                if (iOrdinal == 1) {
                                    EY6 ey6A0M = ((HTL) C273318u.A05(fUn22.A00, 438)).A0M(fUn22.A01);
                                    ey6A0M.BTM(null);
                                    ey6A0M.D4E(new C34797GfU(fUn22, (C32867Fdf) C273318u.A05(fUn22.A00, 98760)));
                                    c35319Gq1 = new C35319Gq1(ey6A0M, new F3Q());
                                } else if (iOrdinal == 2 || iOrdinal == 3) {
                                    C273318u.A05(context, 100056);
                                    FbUserSession fbUserSession4 = fUn22.A01;
                                    String str4 = enumC32448FKq2 == EnumC32448FKq.A04 ? "PAGE" : "CELEB";
                                    C24750yX.A0G(fbUserSession4, 1);
                                    C35317Gpz c35317Gpz = new C35317Gpz();
                                    c35317Gpz.A01 = fbUserSession4;
                                    c35317Gpz.A06 = str4;
                                    c35317Gpz.A05 = strValueOf22;
                                    c35317Gpz.A00 = context;
                                    c35317Gpz.A02 = C273318u.A01(context, 16419);
                                    c35317Gpz.A03 = (GHt) AbstractC272018e.A07(context, 99292);
                                    c35317Gpz.A04 = new C30239EEm();
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c35319Gq1 = c35317Gpz;
                                }
                                builder.add((Object) c35319Gq1);
                            }
                        }
                    }
                    if (immutableList.contains(EnumC32448FKq.A02)) {
                    }
                    C34180GBd.A00(c34180GBd, null, C18N.A0c(), ImmutableList.m410of());
                    return;
                    glc.A02(C1C4.A01(builder));
                    C34259GFd.A00(context, fbUserSession, glc).A0E(str2);
                }
            }
        }
    }
}

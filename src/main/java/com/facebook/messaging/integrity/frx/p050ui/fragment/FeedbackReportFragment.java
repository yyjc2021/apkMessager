package com.facebook.messaging.integrity.frx.p050ui.fragment;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.ignore.IgnoreMessagesDialogFragment;
import com.facebook.messaging.integrity.frx.model.AdditionalAction;
import com.facebook.messaging.integrity.frx.model.AdditionalActionsPage;
import com.facebook.messaging.integrity.frx.model.BlockPage;
import com.facebook.messaging.integrity.frx.model.EvidencePage;
import com.facebook.messaging.integrity.frx.model.FRXEvidencePrompt;
import com.facebook.messaging.integrity.frx.model.FRXPage;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.model.FeedbackPage;
import com.facebook.messaging.integrity.frx.model.FeedbackSubmissionResult;
import com.facebook.messaging.integrity.frx.model.GroupMembersPage;
import com.facebook.messaging.integrity.frx.model.MarketplaceFeedbackPage;
import com.facebook.messaging.integrity.frx.model.ProactiveWarningAdditionalActionsPageConfig;
import com.facebook.messaging.integrity.frx.model.ProactiveWarningParams;
import com.facebook.messaging.integrity.frx.p050ui.nav.FRXNavState;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.MarketplaceThreadData;
import com.facebook.messaging.model.threads.MarketplaceThreadUserData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.blocking.HideMontageDialogFragment;
import com.facebook.messaging.wellbeing.selfremediation.block.user.BlockUserFragment;
import com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.notify.mute.MuteNotificationsDialogFragment;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC18140lj;
import p000X.AbstractC187008qz;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22359AkK;
import p000X.AbstractC22362AkN;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC31971Xk;
import p000X.AbstractC34432GRn;
import p000X.AbstractC47202MeB;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass209;
import p000X.C0C4;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C113345Tk;
import p000X.C113355Tl;
import p000X.C118595iC;
import p000X.C135286Vy;
import p000X.C135296Vz;
import p000X.C140926iV;
import p000X.C186188pa;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C21L;
import p000X.C22554AnZ;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2MA;
import p000X.C2N6;
import p000X.C30236EEi;
import p000X.C30299EHe;
import p000X.C32741Fad;
import p000X.C32827Fcu;
import p000X.C32843FdA;
import p000X.C32883Fdx;
import p000X.C32927FfI;
import p000X.C32981Fge;
import p000X.C32986Fgj;
import p000X.C33115FkE;
import p000X.C33118FkH;
import p000X.C33125FkO;
import p000X.C33126FkP;
import p000X.C33127FkQ;
import p000X.C33323Fnd;
import p000X.C33417FpI;
import p000X.C33781Fvc;
import p000X.C33785Fvg;
import p000X.C33786Fvh;
import p000X.C33787Fvi;
import p000X.C33788Fvj;
import p000X.C34099G5e;
import p000X.C34121G7x;
import p000X.C34122G7y;
import p000X.C34153G9q;
import p000X.C34180GBd;
import p000X.C34203GCg;
import p000X.C34259GFd;
import p000X.C34298GHc;
import p000X.C34299GHd;
import p000X.C34424GQq;
import p000X.C34445GSt;
import p000X.C34447GSv;
import p000X.C34570Gbh;
import p000X.C34697Gdp;
import p000X.C35151GlQ;
import p000X.C35168Gli;
import p000X.C35170Glk;
import p000X.C35174Glo;
import p000X.C35351GqY;
import p000X.C35384Gr6;
import p000X.C35600Gvb;
import p000X.C36143HGh;
import p000X.C39531nt;
import p000X.C40321pS;
import p000X.C41681s6;
import p000X.C4GG;
import p000X.C4HN;
import p000X.C57772iK;
import p000X.C62112rg;
import p000X.C93774aF;
import p000X.DialogC39082Ift;
import p000X.ECF;
import p000X.ECG;
import p000X.ECH;
import p000X.ECI;
import p000X.ECJ;
import p000X.EnumC113315Th;
import p000X.EnumC113335Tj;
import p000X.EnumC27841Bf;
import p000X.FLF;
import p000X.FLV;
import p000X.FNA;
import p000X.FUn;
import p000X.Fh6;
import p000X.G9W;
import p000X.GA6;
import p000X.GBl;
import p000X.GD5;
import p000X.GDJ;
import p000X.GE3;
import p000X.GQ8;
import p000X.GQK;
import p000X.GQZ;
import p000X.GR6;
import p000X.GRW;
import p000X.GSA;
import p000X.GSC;
import p000X.GUR;
import p000X.GUS;
import p000X.Go8;
import p000X.HO9;
import p000X.HP1;
import p000X.HRJ;
import p000X.HT1;
import p000X.HTL;
import p000X.InterfaceC12750aj;
import p000X.InterfaceC36265HLr;
import p000X.InterfaceC36290HMq;
import p000X.InterfaceC36291HMr;
import p000X.InterfaceC36293HMu;
import p000X.InterfaceC90164Io;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public class FeedbackReportFragment extends SlidingSheetFullScreenDialogFragment {
    public FbUserSession A00;
    public InterfaceC36265HLr A01;
    public DialogC39082Ift A02;
    public C41681s6 A03;
    public LithoView A04;
    public C32843FdA A05;
    public C135286Vy A06;
    public C34445GSt A07;
    public GD5 A08;
    public GQK A09;
    public C34180GBd A0A;
    public GSA A0B;
    public C32827Fcu A0C;
    public InterfaceC36290HMq A0D;
    public GSC A0E;
    public FRXParams A0F;
    public FeedbackSubmissionResult A0G;
    public FRXNavState A0H;
    public C34299GHd A0I;
    public C32741Fad A0J;
    public C32883Fdx A0K;
    public GQZ A0L;
    public ThreadKey A0M;
    public ThreadSummary A0N;
    public MigColorScheme A0O;
    public User A0P;
    public User A0Q;
    public ImmutableList A0R;
    public ImmutableList A0S;
    public String A0T;
    public String A0U;
    public String A0V;
    public InterfaceC12750aj A0X;
    public boolean A0Y;
    public boolean A0Z;
    public C30299EHe A0a;
    public HRJ A0b;
    public C33125FkO A0c;
    public Boolean A0d;
    public final C34122G7y A0t = new C34122G7y(this);
    public final InterfaceC36293HMu A0v = new C35174Glo(this);
    public final C33788Fvj A0u = new C33788Fvj(this);
    public final C33787Fvi A0x = new C33787Fvi(this);
    public final C33785Fvg A0q = new C33785Fvg(this);
    public final C34121G7x A0s = new C34121G7x(this);
    public final HP1 A0p = new C35151GlQ(this);
    public final C33786Fvh A0r = new C33786Fvh(this);
    public final HO9 A0y = new C35600Gvb(this, 1);
    public final C273418w A0k = AbstractC165607oQ.A0Q();
    public final C273418w A0f = C273318u.A00(147810);
    public final C273418w A0n = C273518x.A00(67132);
    public final C273418w A0e = C273518x.A00(68360);
    public final C273418w A0o = C273318u.A02(this, 99631);
    public final C273418w A0g = C273318u.A00(83190);
    public final C273418w A0h = C273318u.A00(132343);
    public final C273418w A0j = C273518x.A00(99686);
    public final C273418w A0i = C273518x.A00(100139);
    public final C273418w A0m = C273518x.A00(99626);
    public final C273418w A0l = ECG.A0J();
    public final Set A0w = AnonymousClass001.A0x();
    public ArrayList A0W = AnonymousClass001.A0t();

    public static final FRXPage A06(FeedbackReportFragment feedbackReportFragment) {
        FRXNavState fRXNavState = feedbackReportFragment.A0H;
        if (fRXNavState == null) {
            return null;
        }
        ArrayList arrayList = fRXNavState.A00;
        if (arrayList.isEmpty()) {
            return null;
        }
        return (FRXPage) arrayList.get(ECF.A06(arrayList));
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0097, code lost:
    
        if (r1 != false) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A08(FRXEvidencePrompt fRXEvidencePrompt, FeedbackReportFragment feedbackReportFragment, User user, ImmutableList immutableList, ImmutableList immutableList2, boolean z) {
        InterfaceC90164Io interfaceC90164IoA08;
        long j;
        GSC gsc = feedbackReportFragment.A0E;
        if (gsc == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (feedbackReportFragment.A00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        boolean z2 = feedbackReportFragment.A0Y;
        Integer numValueOf = null;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ImmutableList.m410of();
        String str = fRXEvidencePrompt.A03;
        String str2 = fRXEvidencePrompt.A02;
        C2N6.A07(immutableList, "topContactsList");
        FLV flvA00 = fRXEvidencePrompt.A00();
        HashSet hashSetA0m = ECJ.A0m(flvA00, "evidenceType", hashSetA0x, hashSetA0x);
        if (user != null) {
            C273418w.A0G(gsc.A04);
            boolean zA0C = user.A0C();
            boolean zA1W = C18O.A1W(flvA00, FLV.A02);
            if (z2) {
                if (zA0C && !zA1W) {
                    interfaceC90164IoA08 = C1CO.A08();
                    j = 36314876201477037L;
                }
                int i = C18N.A1X(interfaceC90164IoA08, j) ? 2132026219 : 2132026218;
                numValueOf = Integer.valueOf(i);
                hashSetA0m = AbstractC22362AkN.A13("pageTitleResId", hashSetA0m);
            }
            interfaceC90164IoA08 = C1CO.A08();
            j = 2342157885415105452L;
            if (C18N.A1X(interfaceC90164IoA08, j)) {
            }
            numValueOf = Integer.valueOf(i);
            hashSetA0m = AbstractC22362AkN.A13("pageTitleResId", hashSetA0m);
        }
        EvidencePage evidencePage = new EvidencePage();
        evidencePage.A05 = null;
        evidencePage.A00 = flvA00;
        evidencePage.A06 = str2;
        evidencePage.A07 = str;
        evidencePage.A02 = immutableList2;
        evidencePage.A09 = z2;
        evidencePage.A0A = false;
        evidencePage.A04 = numValueOf;
        evidencePage.A01 = user;
        C2N6.A07(immutableList, "topContactsList");
        evidencePage.A03 = immutableList;
        evidencePage.A08 = Collections.unmodifiableSet(hashSetA0m);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FRXPage fRXPage = new FRXPage(evidencePage.A00(), evidencePage.A05);
        fRXPage.A03 = evidencePage;
        if (z) {
            A0B(fRXPage, feedbackReportFragment);
        } else {
            A0A(fRXPage, feedbackReportFragment);
        }
    }

    public static final void A09(FRXEvidencePrompt fRXEvidencePrompt, FeedbackReportFragment feedbackReportFragment, User user, boolean z) {
        C34180GBd c34180GBd = feedbackReportFragment.A0A;
        if (c34180GBd != null) {
            FLV flvA00 = fRXEvidencePrompt.A00();
            if (flvA00 == FLV.A02 || flvA00 == FLV.A04) {
                A08(fRXEvidencePrompt, feedbackReportFragment, user, C18N.A0c(), ImmutableList.m410of(), z);
            } else {
                c34180GBd.A01(new C35170Glk(fRXEvidencePrompt, feedbackReportFragment, user, z));
            }
        }
    }

    public static final void A0A(FRXPage fRXPage, FeedbackReportFragment feedbackReportFragment) {
        C34299GHd c34299GHd = feedbackReportFragment.A0I;
        if (c34299GHd == null) {
            throw AnonymousClass001.A0O();
        }
        FRXNavState fRXNavState = feedbackReportFragment.A0H;
        if (fRXNavState != null) {
            fRXNavState.A00.add(fRXPage);
            C34299GHd.A00(fRXPage, c34299GHd, false);
        }
    }

    public static final void A0B(FRXPage fRXPage, FeedbackReportFragment feedbackReportFragment) {
        C34299GHd c34299GHd = feedbackReportFragment.A0I;
        if (c34299GHd == null) {
            throw AnonymousClass001.A0O();
        }
        FRXNavState fRXNavState = feedbackReportFragment.A0H;
        if (fRXNavState != null) {
            ArrayList arrayList = fRXNavState.A00;
            FRXPage fRXPage2 = arrayList.isEmpty() ? null : (FRXPage) arrayList.get(ECF.A06(arrayList));
            boolean z = false;
            if (fRXPage2 != null && ((fRXPage2.A05 != null && fRXPage.A05 != null) || ((fRXPage2.A07 != null && fRXPage.A07 != null) || ((fRXPage2.A01 != null && fRXPage.A01 != null) || ((fRXPage2.A02 != null && fRXPage.A02 != null) || ((fRXPage2.A06 != null && fRXPage.A06 != null) || ((fRXPage2.A03 != null && fRXPage.A03 != null) || (fRXPage2.A04 != null && fRXPage.A04 != null)))))))) {
                z = true;
            }
            ArrayList arrayList2 = fRXNavState.A00;
            if (!arrayList2.isEmpty()) {
                arrayList2.remove(ECF.A06(arrayList2));
            }
            fRXNavState.A00.add(fRXPage);
            C34299GHd.A00(fRXPage, c34299GHd, z);
        }
    }

    public static final void A0C(FRXPage fRXPage, FeedbackReportFragment feedbackReportFragment) {
        if (fRXPage != null) {
            C34299GHd c34299GHd = feedbackReportFragment.A0I;
            if (c34299GHd == null) {
                throw AnonymousClass001.A0O();
            }
            C34299GHd.A00(fRXPage, c34299GHd, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x01ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0D(FeedbackSubmissionResult feedbackSubmissionResult, FeedbackReportFragment feedbackReportFragment, User user, User user2, String str) {
        boolean z;
        GRW grwA00;
        FbUserSession fbUserSession;
        ProactiveWarningParams proactiveWarningParams;
        User user3 = null;
        User user4 = null;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        FRXParams fRXParams = feedbackReportFragment.A0F;
        ProactiveWarningParams proactiveWarningParams2 = fRXParams != null ? fRXParams.A02 : null;
        if (proactiveWarningParams2 != null) {
            AbstractC272018e.A05(68887);
            z5 = true;
            if (feedbackReportFragment.A00 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36317659339436803L)) {
                z3 = true;
                fbUserSession = feedbackReportFragment.A00;
                if (fbUserSession != null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                FRXParams fRXParams2 = feedbackReportFragment.A0F;
                if (AbstractC18140lj.A0c(AbstractC47202MeB.A00(C0RG.A00), (fRXParams2 == null || (proactiveWarningParams = fRXParams2.A02) == null) ? null : proactiveWarningParams.A01, true)) {
                    C273418w.A0G(feedbackReportFragment.A0e);
                    z4 = C118595iC.A00(fbUserSession);
                    String str2 = proactiveWarningParams2.A00;
                    if (str2 != null && str2.length() != 0) {
                        z2 = true;
                        user3 = user;
                        user4 = user2;
                    }
                }
            } else {
                FbUserSession fbUserSession2 = feedbackReportFragment.A00;
                if (fbUserSession2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                FRXParams fRXParams3 = feedbackReportFragment.A0F;
                if (fRXParams3 != null) {
                    ProactiveWarningParams proactiveWarningParams3 = fRXParams3.A02;
                    String str3 = proactiveWarningParams3 != null ? proactiveWarningParams3.A01 : null;
                    Set setA18 = ECG.A18(new String[]{AbstractC47202MeB.A00(C0RG.A00), AbstractC47202MeB.A00(C0RG.A01)});
                    Set setA182 = ECG.A18(new String[]{AbstractC47202MeB.A00(C0RG.A0N), AbstractC47202MeB.A00(C0RG.A0C), AbstractC47202MeB.A00(C0RG.A0Y)});
                    if (str3 != null) {
                        Locale locale = Locale.ROOT;
                        if (setA18.contains(AbstractC93734aB.A1B(locale, str3))) {
                            C273418w.A0G(feedbackReportFragment.A0e);
                            if (!C118595iC.A00(fbUserSession2)) {
                                if (setA182.contains(AbstractC93734aB.A1B(locale, str3))) {
                                }
                                fbUserSession = feedbackReportFragment.A00;
                                if (fbUserSession != null) {
                                }
                            }
                            z3 = true;
                            fbUserSession = feedbackReportFragment.A00;
                            if (fbUserSession != null) {
                            }
                        }
                    }
                }
                z3 = false;
                fbUserSession = feedbackReportFragment.A00;
                if (fbUserSession != null) {
                }
            }
        }
        if (feedbackReportFragment.A0E == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (feedbackReportFragment.A00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ProactiveWarningAdditionalActionsPageConfig proactiveWarningAdditionalActionsPageConfig = new ProactiveWarningAdditionalActionsPageConfig();
        proactiveWarningAdditionalActionsPageConfig.A00 = user3;
        proactiveWarningAdditionalActionsPageConfig.A01 = user4;
        proactiveWarningAdditionalActionsPageConfig.A02 = z2;
        proactiveWarningAdditionalActionsPageConfig.A03 = z3;
        proactiveWarningAdditionalActionsPageConfig.A04 = z4;
        proactiveWarningAdditionalActionsPageConfig.A05 = z5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ImmutableList immutableList = feedbackSubmissionResult.A02;
        boolean z6 = false;
        if (!AbstractC165607oQ.A1a(immutableList) && (!(immutableList instanceof Collection) || !immutableList.isEmpty())) {
            Iterator<E> it = immutableList.iterator();
            while (it.hasNext()) {
                FLF flfA01 = ((AdditionalAction) it.next()).A01();
                if (flfA01 == FLF.A0J || flfA01 == FLF.A0L || flfA01 == FLF.A0K || flfA01 == FLF.A0G || flfA01 == FLF.A07) {
                    z6 = true;
                    break;
                }
            }
        }
        ImmutableList immutableList2 = feedbackSubmissionResult.A04;
        if (immutableList2 != null) {
            z = immutableList2.isEmpty();
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ImmutableList.m410of();
        ImmutableList.m410of();
        String str4 = feedbackSubmissionResult.A0A;
        String str5 = feedbackSubmissionResult.A08;
        String str6 = feedbackSubmissionResult.A05;
        String str7 = feedbackSubmissionResult.A09;
        ImmutableList immutableList3 = feedbackSubmissionResult.A03;
        C2N6.A07(immutableList3, "customButtons");
        AdditionalActionsPage additionalActionsPage = new AdditionalActionsPage(proactiveWarningAdditionalActionsPageConfig, immutableList, immutableList3, immutableList2, null, str, str6, null, str5, str7, str4, C18P.A0s("proactiveWarningPageConfig", hashSetA0x, hashSetA0x), !z, z6);
        FRXPage fRXPage = new FRXPage(additionalActionsPage.A00(), additionalActionsPage.A07);
        fRXPage.A01 = additionalActionsPage;
        A0B(fRXPage, feedbackReportFragment);
        G9W g9w = (G9W) C273418w.A0D(feedbackReportFragment.A0i);
        if (feedbackReportFragment.A00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (C18N.A1X(C273418w.A09(g9w.A01), 36314876201935793L)) {
            C273418w.A0C(g9w.A00).markerEnd(948444305, (short) 2);
        }
        ThreadKey threadKey = feedbackReportFragment.A0M;
        if (threadKey == null || (grwA00 = ((C34153G9q) C273418w.A0D(feedbackReportFragment.A0m)).A00(threadKey.A04)) == null) {
            return;
        }
        synchronized (grwA00) {
            if (GRW.A02(grwA00)) {
                GRW.A00(grwA00, C0RG.A01);
                GRW.A01(grwA00, (short) 2);
            }
        }
    }

    public static final void A0E(FeedbackReportFragment feedbackReportFragment) {
        FRXPage fRXPageA06 = A06(feedbackReportFragment);
        ThreadKey threadKey = feedbackReportFragment.A0M;
        if (threadKey != null && fRXPageA06 != null) {
            if (feedbackReportFragment.A00 == null) {
                throw AnonymousClass001.A0O();
            }
            FeedbackPage feedbackPage = fRXPageA06.A05;
            if (feedbackPage != null) {
                GE3 ge3 = (GE3) C273418w.A0D(feedbackReportFragment.A0j);
                if (feedbackReportFragment.A00 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ge3.A01();
                FRXParams fRXParams = feedbackReportFragment.A0F;
                if (fRXParams != null) {
                    ImmutableList immutableList = feedbackPage.A00;
                    C24750yX.A0C(immutableList);
                    GDJ gdj = new GDJ(immutableList);
                    C135286Vy c135286Vy = feedbackReportFragment.A06;
                    if (c135286Vy == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    FbUserSession fbUserSession = feedbackReportFragment.A00;
                    if (fbUserSession == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ArrayList arrayListA01 = gdj.A01();
                    EnumC113335Tj enumC113335Tj = fRXParams.A00;
                    C24750yX.A0C(enumC113335Tj);
                    c135286Vy.A0C(fbUserSession, enumC113335Tj, threadKey, feedbackReportFragment.A0T, arrayListA01);
                }
            } else {
                MarketplaceFeedbackPage marketplaceFeedbackPage = fRXPageA06.A07;
                if (marketplaceFeedbackPage != null) {
                    FRXParams fRXParams2 = feedbackReportFragment.A0F;
                    if (fRXParams2 != null) {
                        ImmutableList immutableList2 = marketplaceFeedbackPage.A00;
                        C24750yX.A0C(immutableList2);
                        GDJ gdj2 = new GDJ(immutableList2);
                        C135286Vy c135286Vy2 = feedbackReportFragment.A06;
                        if (c135286Vy2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        FbUserSession fbUserSession2 = feedbackReportFragment.A00;
                        if (fbUserSession2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        ArrayList arrayListA012 = gdj2.A01();
                        EnumC113335Tj enumC113335Tj2 = fRXParams2.A00;
                        C24750yX.A0C(enumC113335Tj2);
                        c135286Vy2.A0C(fbUserSession2, enumC113335Tj2, threadKey, feedbackReportFragment.A0T, arrayListA012);
                    }
                } else {
                    AdditionalActionsPage additionalActionsPage = fRXPageA06.A01;
                    if (additionalActionsPage != null) {
                        GE3 ge32 = (GE3) C273418w.A0D(feedbackReportFragment.A0j);
                        if (feedbackReportFragment.A00 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        ge32.A00();
                        FLF flf = FLF.A08;
                        ImmutableList immutableList3 = additionalActionsPage.A01;
                        C24750yX.A0C(immutableList3);
                        if (A0H(flf, immutableList3)) {
                            A0G(C0RG.A01, feedbackReportFragment.A0w);
                        }
                        if (A0H(FLF.A0B, immutableList3)) {
                            A0G(C0RG.A0C, feedbackReportFragment.A0w);
                        }
                        if (A0H(FLF.A0D, immutableList3)) {
                            A0G(C0RG.A00, feedbackReportFragment.A0w);
                        }
                        if (A0H(FLF.A0A, immutableList3)) {
                            A0G(C0RG.A0C, feedbackReportFragment.A0w);
                        }
                    } else if (fRXPageA06.A02 == null && fRXPageA06.A06 == null) {
                        EvidencePage evidencePage = fRXPageA06.A03;
                        if (evidencePage != null) {
                            User user = evidencePage.A01;
                            GE3 ge33 = (GE3) C273418w.A0D(feedbackReportFragment.A0j);
                            if (feedbackReportFragment.A00 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            ge33.A01();
                            FRXParams fRXParams3 = feedbackReportFragment.A0F;
                            if (user != null && fRXParams3 != null) {
                                C135286Vy c135286Vy3 = feedbackReportFragment.A06;
                                if (c135286Vy3 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                FbUserSession fbUserSession3 = feedbackReportFragment.A00;
                                if (fbUserSession3 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                String str = user.A17;
                                EnumC113335Tj enumC113335Tj3 = fRXParams3.A00;
                                C24750yX.A0C(enumC113335Tj3);
                                String str2 = feedbackReportFragment.A0T;
                                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "frx_messenger_feedback_impersonation_evidence_closed");
                                if (c62112rgA0A.isSampled()) {
                                    c62112rgA0A.A7f("thread_id", String.valueOf(AbstractC34432GRn.A00(threadKey)));
                                    c62112rgA0A.A7f("thread_type", C135296Vz.A00(fbUserSession3, enumC113335Tj3, threadKey));
                                    c62112rgA0A.A7f("impersonated_user_id", str);
                                    C135286Vy.A01(c62112rgA0A, fbUserSession3, c135286Vy3);
                                    c62112rgA0A.A7f("other_user_id", String.valueOf(AbstractC34432GRn.A01(threadKey, str2)));
                                    c62112rgA0A.A5N("is_other_user_mo", C135286Vy.A00(fbUserSession3, threadKey, str2));
                                    c62112rgA0A.Beo();
                                }
                            }
                        } else if (fRXPageA06.A04 == null) {
                            throw AnonymousClass001.A0P("No valid page to visit!");
                        }
                    }
                }
            }
            if (ThreadKey.A0q(feedbackReportFragment.A0M)) {
                ((C21L) C272118f.A01(65995)).A04(feedbackReportFragment.A1J(), "713973163322179");
            }
        }
        ImmutableList immutableList4 = feedbackReportFragment.A0S;
        if (immutableList4 != null && !immutableList4.isEmpty()) {
            A0G(C0RG.A0Y, feedbackReportFragment.A0w);
        }
        A0G(C0RG.A0j, feedbackReportFragment.A0w);
        feedbackReportFragment.A0d = AnonymousClass001.A0K();
    }

    public static final void A0F(FeedbackReportFragment feedbackReportFragment) {
        C41681s6 c41681s6 = feedbackReportFragment.A03;
        LithoView lithoView = feedbackReportFragment.A04;
        if (c41681s6 == null || lithoView == null) {
            return;
        }
        Object systemService = c41681s6.A0C.getSystemService("input_method");
        if (systemService == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC22359AkK.A1A(lithoView, (InputMethodManager) systemService);
    }

    public static final void A0G(Integer num, Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((InterfaceC36291HMr) it.next()).C4C(num);
        }
    }

    public static final boolean A0H(FLF flf, ImmutableList immutableList) {
        C4GG c4ggA0e = C18N.A0e(immutableList);
        AdditionalAction additionalAction = null;
        while (c4ggA0e.hasNext()) {
            AdditionalAction additionalAction2 = (AdditionalAction) c4ggA0e.next();
            if (additionalAction2.A01() == flf) {
                additionalAction = additionalAction2;
            }
        }
        return (additionalAction == null || additionalAction.A09) ? false : true;
    }

    @Override // p000X.C09Z
    public void A0x(C0X0 c0x0, String str) {
        C24750yX.A0G(c0x0, 0);
        if (c0x0.A0B) {
            return;
        }
        super.A1H(c0x0, str, true);
        this.A0Z = true;
    }

    @Override // p000X.C09Z
    public void A0z() {
        super.A10();
        this.A0Z = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x0028, code lost:
    
        if (r0 == null) goto L57;
     */
    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A1R() {
        C34121G7x c34121G7x;
        FRXPage fRXPageA06 = A06(this);
        if (fRXPageA06 == null) {
            return false;
        }
        if (this.A00 == null) {
            throw AnonymousClass001.A0O();
        }
        if (fRXPageA06.A05 == null && fRXPageA06.A07 == null && fRXPageA06.A01 == null) {
            if (fRXPageA06.A02 == null && fRXPageA06.A06 == null) {
                EvidencePage evidencePage = fRXPageA06.A03;
                if (evidencePage != null) {
                    User user = evidencePage.A01;
                    c34121G7x = this.A0s;
                } else {
                    if (fRXPageA06.A04 == null) {
                        throw AnonymousClass001.A0P("No valid page to visit!");
                    }
                    c34121G7x = this.A0s;
                }
            } else {
                c34121G7x = this.A0s;
            }
            c34121G7x.A00();
            return true;
        }
        c34121G7x = this.A0s;
        FeedbackReportFragment feedbackReportFragment = c34121G7x.A00;
        A0E(feedbackReportFragment);
        feedbackReportFragment.A0z();
        return true;
    }

    public void A1S() {
        GE3 ge3 = (GE3) C273418w.A0D(this.A0j);
        if (this.A00 == null) {
            throw AnonymousClass001.A0O();
        }
        ge3.A00();
        A0G(C0RG.A0N, this.A0w);
        A0z();
    }

    public void A1T() {
        MarketplaceThreadData marketplaceThreadData;
        MarketplaceThreadUserData marketplaceThreadUserData;
        String str;
        super.A0z();
        this.A0Z = false;
        ThreadSummary threadSummary = this.A0N;
        if (threadSummary == null || (marketplaceThreadData = threadSummary.A0l) == null || (marketplaceThreadUserData = marketplaceThreadData.A00) == null || (str = marketplaceThreadUserData.A08) == null || this.mFragmentManager == null) {
            return;
        }
        HRJ hrj = this.A0b;
        FbUserSession fbUserSession = this.A00;
        if (hrj != null && fbUserSession != null) {
            hrj.D9v(getParentFragmentManager(), fbUserSession, EnumC113335Tj.A0U, threadSummary, EnumC113315Th.A0E, str);
        }
        Set<InterfaceC36291HMr> set = this.A0w;
        for (InterfaceC36291HMr interfaceC36291HMr : set) {
            HRJ hrj2 = this.A0b;
            if (hrj2 == null) {
                throw AnonymousClass001.A0O();
            }
            hrj2.A5R(interfaceC36291HMr);
        }
        set.clear();
    }

    public void A1U() {
        GroupMembersPage groupMembersPage;
        FRXPage fRXPageA06 = A06(this);
        if (fRXPageA06 == null || (groupMembersPage = fRXPageA06.A06) == null) {
            return;
        }
        if (this.A0E == null) {
            throw AnonymousClass001.A0O();
        }
        A0B(GSC.A02(groupMembersPage, this.A0W), this);
    }

    public void A1V(DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, String str, boolean z) {
        C24750yX.A0G(str, 0);
        ((GE3) C273418w.A0D(this.A0j)).A03("report_confirmation_shown");
        C34203GCg c34203GCg = (C34203GCg) AbstractC165617oR.A0l(this, 100133);
        if (this.A00 == null) {
            throw AnonymousClass001.A0O();
        }
        Context contextRequireContext = requireContext();
        int i = z ? 2132031654 : 2132031653;
        MigColorScheme migColorScheme = c34203GCg.A03;
        C24750yX.A0I(contextRequireContext, migColorScheme);
        C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorScheme);
        c23061AwO.A0P(C18O.A0f(contextRequireContext, str, 2132031655));
        c23061AwO.A05(i);
        c23061AwO.A0D(onClickListener2, R.string.cancel);
        c23061AwO.A0B(onClickListener, 2132031652);
        c23061AwO.A03();
    }

    public void A1W(FbUserSession fbUserSession) {
        C34203GCg.A00(getContext(), new GUR(fbUserSession, this, 9), GUS.A00(this, 44), (C34203GCg) AbstractC165617oR.A0l(this, 100133), 2132023213);
    }

    public void A1X(FLF flf) {
        AdditionalActionsPage additionalActionsPage;
        FRXPage fRXPageA06 = A06(this);
        if (fRXPageA06 == null || (additionalActionsPage = fRXPageA06.A01) == null) {
            return;
        }
        GSC gsc = this.A0E;
        if (gsc == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (this.A00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        FLF[] flfArr = {FLF.A0G, flf};
        C273418w.A0G(gsc.A03);
        ImmutableList immutableList = additionalActionsPage.A01;
        C24750yX.A0C(immutableList);
        FLF[] flfArr2 = (FLF[]) Arrays.copyOf(flfArr, 2);
        C24750yX.A0G(flfArr2, 1);
        A0B(GSC.A00(additionalActionsPage, C34298GHc.A00(immutableList, (FLF[]) Arrays.copyOf(flfArr2, flfArr2.length), true)), this);
    }

    public void A1Y(FLF flf) {
        AdditionalActionsPage additionalActionsPage;
        FRXPage fRXPageA06 = A06(this);
        if (fRXPageA06 == null || (additionalActionsPage = fRXPageA06.A01) == null) {
            return;
        }
        GSC gsc = this.A0E;
        if (gsc == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (this.A00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        A0B(gsc.A06(additionalActionsPage, FLF.A0G, flf), this);
    }

    public void A1Z(FLF flf) {
        C34203GCg c34203GCg = (C34203GCg) AbstractC165617oR.A0l(this, 100133);
        if (this.A00 == null) {
            throw AnonymousClass001.A0O();
        }
        C34203GCg.A00(getContext(), new GUR(flf, this, 10), null, c34203GCg, 2132026241);
    }

    public void A1a(FeedbackSubmissionResult feedbackSubmissionResult, String str) {
        ProactiveWarningParams proactiveWarningParams;
        String str2;
        String str3;
        C24750yX.A0G(str, 1);
        FRXParams fRXParams = this.A0F;
        if (fRXParams == null || (proactiveWarningParams = fRXParams.A02) == null || (str2 = proactiveWarningParams.A00) == null || str2.length() == 0 || (str3 = this.A0T) == null || str3.length() == 0) {
            A0D(feedbackSubmissionResult, this, null, null, str);
            return;
        }
        C32927FfI c32927FfI = (C32927FfI) C273418w.A0D(this.A0o);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        C35168Gli c35168Gli = new C35168Gli(feedbackSubmissionResult, this, str, str2);
        EnumC27841Bf enumC27841Bf = EnumC27841Bf.FACEBOOK;
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) new UserKey(enumC27841Bf, str2), (Object) new UserKey(enumC27841Bf, this.A0T));
        C24750yX.A0C(immutableListM412of);
        c32927FfI.A00(fbUserSession, c35168Gli, immutableListM412of, R.attr.enableTextStylingShortcuts);
    }

    public void A1b(C32981Fge c32981Fge, String str, String str2, String str3, String str4) {
        C32981Fge c32981Fge2 = c32981Fge;
        FRXParams fRXParams = this.A0F;
        if (fRXParams == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ThreadKey threadKey = fRXParams.A04;
        C41681s6 c41681s6 = this.A03;
        if (threadKey != null && c41681s6 != null && fRXParams.A0G && threadKey.A11() && this.A01 == null) {
            if (this.A00 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (C18N.A1X(C1CO.A08(), 2342162502504430945L)) {
                String str5 = c32981Fge2.A01;
                ImmutableList immutableList = c32981Fge2.A00;
                String str6 = c32981Fge2.A02;
                String str7 = c32981Fge2.A03;
                String str8 = c32981Fge2.A04;
                String str9 = c32981Fge2.A05;
                String strA0b = AbstractC10760Rg.A0b(str8, c41681s6.A0P(2132031633), '\n');
                c32981Fge2 = new C32981Fge();
                c32981Fge2.A01 = str5;
                C2N6.A07(immutableList, "feedbackTags");
                c32981Fge2.A00 = immutableList;
                C2N6.A07(str6, "promptTokenId");
                c32981Fge2.A02 = str6;
                c32981Fge2.A03 = str7;
                c32981Fge2.A04 = strA0b;
                c32981Fge2.A05 = str9;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            }
        }
        if (this.A0E == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        HashSet hashSetA12 = ECH.A12();
        String str10 = c32981Fge2.A05;
        String str11 = c32981Fge2.A04;
        ImmutableList immutableList2 = c32981Fge2.A00;
        C2N6.A07(immutableList2, "feedbackTags");
        FeedbackPage feedbackPage = new FeedbackPage(immutableList2, null, str2, str, str4, str3, str11, str10, hashSetA12, false, false);
        FRXPage fRXPage = new FRXPage(feedbackPage.A00(), feedbackPage.A03);
        fRXPage.A05 = feedbackPage;
        A0A(fRXPage, this);
        G9W g9w = (G9W) C273418w.A0D(this.A0i);
        if (this.A00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (C18N.A1X(C273418w.A09(g9w.A01), 36314876201935793L)) {
            C273418w.A0C(g9w.A00).markerEnd(948451198, (short) 2);
        }
    }

    public void A1c(User user) throws NumberFormatException {
        C34424GQq c34424GQq = (C34424GQq) AbstractC165617oR.A0l(this, 99573);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        c34424GQq.A06(AbstractC22355AkG.A0C(this), fbUserSession, this.A0N, FNA.A0C, this.A0O, user, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1d(User user, boolean z) {
        C34099G5e c34099G5e;
        this.A0P = user;
        ThreadSummary threadSummary = this.A0N;
        MarketplaceThreadData marketplaceThreadData = threadSummary != null ? threadSummary.A0l : null;
        GSC gsc = this.A0E;
        if (marketplaceThreadData != null) {
            if (gsc == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (this.A00 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c34099G5e = new C34099G5e();
            c34099G5e.A00 = user;
            c34099G5e.A06 = C18O.A1W(user.A02(), C2MA.FULLY_BLOCKED);
            String strA03 = user.A0a.A03();
            c34099G5e.A03 = strA03;
            C2N6.A07(strA03, "userName");
            c34099G5e.A05 = true;
            c34099G5e.A09 = user.A0D();
            c34099G5e.A08 = true;
        } else {
            if (gsc == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            boolean zA00 = ((Fh6) AbstractC93744aC.A0f(gsc.A00, 100127)).A00(fbUserSession, user);
            c34099G5e = new C34099G5e();
            c34099G5e.A00 = user;
            if (!z) {
                boolean z2 = user.A02() == C2MA.BLOCKED_ON_MESSENGER;
                c34099G5e.A07 = z2;
                c34099G5e.A06 = C18O.A1W(user.A02(), C2MA.FULLY_BLOCKED);
                String strA032 = user.A0a.A03();
                c34099G5e.A03 = strA032;
                C2N6.A07(strA032, "userName");
                c34099G5e.A05 = zA00;
                c34099G5e.A09 = user.A0D();
            }
        }
        BlockPage blockPage = new BlockPage(c34099G5e);
        String strA11 = AbstractC22359AkK.A11(AbstractC93744aC.A06(gsc.A02), blockPage.A03, blockPage.A00());
        C34099G5e c34099G5e2 = new C34099G5e();
        c34099G5e2.A04 = AnonymousClass001.A0x();
        c34099G5e2.A02 = blockPage.A02;
        c34099G5e2.A05 = blockPage.A05;
        c34099G5e2.A06 = blockPage.A06;
        c34099G5e2.A07 = blockPage.A07;
        c34099G5e2.A08 = blockPage.A08;
        c34099G5e2.A09 = blockPage.A09;
        c34099G5e2.A00 = blockPage.A00;
        c34099G5e2.A01 = blockPage.A01;
        c34099G5e2.A03 = blockPage.A03;
        c34099G5e2.A04 = C18N.A0y(blockPage.A04);
        c34099G5e2.A02 = strA11;
        BlockPage blockPage2 = new BlockPage(c34099G5e2);
        FRXPage fRXPage = new FRXPage(blockPage2.A00(), blockPage2.A02);
        fRXPage.A02 = blockPage2;
        A0B(fRXPage, this);
    }

    public void A1e(String str) throws NumberFormatException {
        C24750yX.A0G(str, 0);
        try {
            Uri uriA04 = C0C4.A04(str);
            if (uriA04 != null) {
                C140926iV c140926iVA0K = ECH.A0K(this.A0k);
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0O();
                }
                c140926iVA0K.A0M(requireContext(), uriA04, fbUserSession, "FeedbackReportFragment.redirectToExternalUrl");
            }
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
    }

    public void A1f(String str, boolean z) {
        FRXEvidencePrompt fRXEvidencePrompt;
        FeedbackSubmissionResult feedbackSubmissionResult = this.A0G;
        if (feedbackSubmissionResult == null) {
            FRXParams fRXParams = this.A0F;
            Boolean boolValueOf = null;
            if (fRXParams != null) {
                boolValueOf = Boolean.valueOf(fRXParams.A0I);
                fRXEvidencePrompt = fRXParams.A01;
            } else {
                fRXEvidencePrompt = null;
            }
            if (!AbstractC22359AkK.A1Y(boolValueOf) || fRXEvidencePrompt == null) {
                return;
            }
        } else {
            fRXEvidencePrompt = feedbackSubmissionResult.A00;
            if (fRXEvidencePrompt == null) {
                return;
            }
        }
        if (this.A0E == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (this.A00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableList immutableList = fRXEvidencePrompt.A01;
        C24750yX.A0C(immutableList);
        FRXPage fRXPageA03 = GSC.A03(immutableList, str);
        if (z) {
            A0B(fRXPageA03, this);
        } else {
            A0A(fRXPageA03, this);
        }
    }

    public void A1g(boolean z) {
        EvidencePage evidencePage;
        FRXPage fRXPageA06 = A06(this);
        if (fRXPageA06 == null || (evidencePage = fRXPageA06.A03) == null) {
            return;
        }
        if (this.A0E == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (this.A00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        A0C(GSC.A01(evidencePage, z), this);
    }

    public void A1h(boolean z) {
        FeedbackPage feedbackPage;
        FRXPage fRXPageA06 = A06(this);
        if (fRXPageA06 == null || (feedbackPage = fRXPageA06.A05) == null) {
            return;
        }
        if (this.A0E == null) {
            throw AnonymousClass001.A0O();
        }
        String str = feedbackPage.A02;
        String str2 = feedbackPage.A03;
        FeedbackPage feedbackPage2 = new FeedbackPage(feedbackPage.A00, feedbackPage.A01, str, str2, feedbackPage.A04, feedbackPage.A05, feedbackPage.A06, feedbackPage.A07, C18N.A0y(feedbackPage.A08), feedbackPage.A09, z);
        FRXPage fRXPage = new FRXPage(feedbackPage2.A00(), feedbackPage2.A03);
        fRXPage.A05 = feedbackPage2;
        A0C(fRXPage, this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        if (fragment instanceof IgnoreMessagesDialogFragment) {
            ((IgnoreMessagesDialogFragment) fragment).A01 = this.A0p;
            return;
        }
        if (fragment instanceof HideMontageDialogFragment) {
            ((HideMontageDialogFragment) fragment).A00 = this.A0r;
        } else if (fragment instanceof MuteNotificationsDialogFragment) {
            ((MuteNotificationsDialogFragment) fragment).A06 = new Go8(this, 0);
        } else if (fragment instanceof BlockUserFragment) {
            ((BlockUserFragment) fragment).A09 = this.A0y;
        }
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        A0E(this);
        this.A0w.clear();
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment, com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        ProactiveWarningParams proactiveWarningParams;
        IllegalStateException illegalStateExceptionA0P;
        int i;
        int iA02 = C0DX.A02(1155943464);
        super.onCreate(bundle);
        this.A0K = (C32883Fdx) AbstractC165617oR.A0l(this, 100132);
        this.A0E = (GSC) AbstractC165617oR.A0l(this, 100061);
        this.A06 = (C135286Vy) AbstractC165617oR.A0l(this, 83189);
        this.A05 = (C32843FdA) AbstractC165617oR.A0l(this, 100156);
        this.A0c = (C33125FkO) AbstractC272018e.A05(100135);
        this.A0I = (C34299GHd) AbstractC272018e.A05(99579);
        this.A0b = (HRJ) AbstractC165617oR.A0l(this, 65696);
        this.A0X = C36143HGh.A00;
        C273418w.A0G(this.A0n);
        if (bundle != null) {
            this.A0F = (FRXParams) bundle.getParcelable("frx_params_key");
            this.A0U = bundle.getString("prompt_token_id_key");
            this.A0H = (FRXNavState) bundle.getParcelable("nav_state_key");
            ArrayList<String> stringArrayList = bundle.getStringArrayList("reported_user_ids");
            if (stringArrayList == null) {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = 437285213;
                C0DX.A08(i, iA02);
                throw illegalStateExceptionA0P;
            }
            this.A0W = stringArrayList;
            this.A0G = (FeedbackSubmissionResult) bundle.getParcelable("feedback_submission_result");
            this.A0V = bundle.getString("evidence_source");
            this.A0Z = bundle.getBoolean("is_showing");
            this.A0P = (User) bundle.getParcelable("block_page_blockee");
            ArrayList<String> stringArrayList2 = bundle.getStringArrayList("frx_reported_tags");
            if (stringArrayList2 != null && !stringArrayList2.isEmpty()) {
                this.A0S = ImmutableList.copyOf((Collection) stringArrayList2);
            }
        } else {
            FRXParams fRXParams = (FRXParams) requireArguments().getParcelable("frx_params_key");
            this.A0F = fRXParams;
            if (fRXParams != null && (proactiveWarningParams = fRXParams.A02) != null) {
                this.A0U = proactiveWarningParams.A02;
            }
        }
        FRXParams fRXParams2 = this.A0F;
        if (fRXParams2 != null) {
            this.A0N = fRXParams2.A05;
            this.A0M = fRXParams2.A04;
            UserKey userKey = fRXParams2.A08;
            if (userKey != null) {
                this.A0T = userKey.f3830id;
            }
            this.A0Q = fRXParams2.A07;
            this.A0R = fRXParams2.A0A;
            this.A0O = fRXParams2.A06;
        }
        C34299GHd c34299GHd = this.A0I;
        if (c34299GHd != null) {
            c34299GHd.A00 = this.A0x;
        }
        if (this.A0H == null) {
            this.A0H = new FRXNavState();
        }
        C273418w.A0G(this.A0f);
        MigColorScheme migColorScheme = this.A0O;
        if (migColorScheme == null) {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -938082221;
            C0DX.A08(i, iA02);
            throw illegalStateExceptionA0P;
        }
        this.A0L = new GQZ(migColorScheme);
        this.A0a = (C30299EHe) AbstractC165617oR.A0l(this, 66697);
        this.A00 = C18P.A0L(this);
        this.A0d = C18N.A0g();
        C0DX.A08(1037455471, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1743840448);
        FrameLayout frameLayoutA0K = AbstractC22358AkJ.A0K(this);
        LithoView lithoViewA0E = ECH.A0E(this);
        this.A04 = lithoViewA0E;
        frameLayoutA0K.addView(lithoViewA0E);
        C41681s6 c41681s6 = lithoViewA0E.A0A;
        this.A03 = c41681s6;
        AbstractC165627oS.A1J(new AnonymousClass209(c41681s6), lithoViewA0E, false);
        MigColorScheme migColorScheme = this.A0O;
        if (migColorScheme != null && A1J() != null && this.A00 != null) {
            C18P.A11(frameLayoutA0K, migColorScheme);
            FRXParams fRXParams = this.A0F;
            if (fRXParams == null || !fRXParams.A0H) {
                C93774aF c93774aF = (C93774aF) AbstractC272018e.A05(49152);
                Window window = A1J().getWindow();
                if (window == null) {
                    IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                    C0DX.A08(346615109, iA02);
                    throw illegalStateExceptionA0O;
                }
                c93774aF.A02(window, migColorScheme);
            }
        }
        User user = this.A0Q;
        if (user != null) {
            UserKey userKey = user.A0n;
            C30299EHe c30299EHe = this.A0a;
            if (c30299EHe == null) {
                C24750yX.A0O("userRepository");
                throw C0RU.createAndThrow();
            }
            c30299EHe.A00(userKey).observe(getViewLifecycleOwner(), new C34570Gbh(this, 4));
        }
        C0DX.A08(-2134420507, iA02);
        return frameLayoutA0K;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-976268242);
        super.onDestroy();
        if (C18O.A1Y(this.A0d, false)) {
            A0E(this);
        }
        this.A0w.clear();
        C0DX.A08(-131127785, iA02);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-274432677);
        super.onDestroyView();
        this.A04 = null;
        C32741Fad c32741Fad = this.A0J;
        if (c32741Fad == null) {
            C24750yX.A0O("frxOrientationManager");
            throw C0RU.createAndThrow();
        }
        if (!c32741Fad.A03) {
            c32741Fad.A01.A05(-1);
        }
        GSA gsa = this.A0B;
        if (gsa != null) {
            gsa.A09 = null;
            this.A0B = null;
        }
        GD5 gd5 = this.A08;
        if (gd5 != null) {
            gd5.A04 = null;
        }
        C34445GSt c34445GSt = this.A07;
        if (c34445GSt != null) {
            c34445GSt.A0E = null;
        }
        GQK gqk = this.A09;
        if (gqk != null) {
            gqk.A07 = null;
        }
        C32827Fcu c32827Fcu = this.A0C;
        if (c32827Fcu != null) {
            c32827Fcu.A08 = null;
        }
        C34180GBd c34180GBd = this.A0A;
        if (c34180GBd != null) {
            c34180GBd.A05 = null;
        }
        C0DX.A08(-1519912560, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(448986661);
        super.onPause();
        A0F(this);
        DialogC39082Ift dialogC39082Ift = this.A02;
        if (dialogC39082Ift != null && dialogC39082Ift.isShowing()) {
            dialogC39082Ift.dismiss();
        }
        C0DX.A08(2076806814, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(64558389);
        super.onResume();
        FRXPage fRXPageA06 = A06(this);
        if (fRXPageA06 != null && fRXPageA06.A02 != null && this.A0P != null) {
            GD5 gd5 = this.A08;
            if (gd5 == null) {
                IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                C0DX.A08(1236248682, iA02);
                throw illegalStateExceptionA0O;
            }
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            User user = this.A0P;
            FeedbackReportFragment feedbackReportFragment = gd5.A04;
            if (feedbackReportFragment == null) {
                throw AnonymousClass001.A0O();
            }
            if (user != null) {
                C30299EHe c30299EHe = gd5.A03;
                UserKey userKey = user.A0n;
                C24750yX.A0C(userKey);
                ECG.A1C(viewLifecycleOwner, c30299EHe.A00(userKey), new C22554AnZ(feedbackReportFragment, 0), 17);
            }
        }
        C0DX.A08(-1565292444, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("frx_params_key", this.A0F);
        bundle.putParcelable("nav_state_key", this.A0H);
        bundle.putString("prompt_token_id_key", this.A0U);
        bundle.putStringArrayList("reported_user_ids", this.A0W);
        bundle.putParcelable("feedback_submission_result", this.A0G);
        bundle.putString("evidence_source", this.A0V);
        bundle.putBoolean("is_showing", this.A0Z);
        bundle.putParcelable("block_page_blockee", this.A0P);
        ImmutableList immutableList = this.A0S;
        if (immutableList != null) {
            bundle.putStringArrayList("frx_reported_tags", AnonymousClass001.A0v(immutableList));
        }
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        FRXParams fRXParams = this.A0F;
        if (fRXParams == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C41681s6 c41681s6 = this.A03;
        if (c41681s6 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (this.A0c == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Context contextRequireContext = requireContext();
        String str = fRXParams.A00.serverLocation;
        boolean zA00 = AbstractC31971Xk.A00(c41681s6.A0C);
        boolean zA1a = AbstractC22357AkI.A1a(str);
        C32741Fad c32741Fad = new C32741Fad();
        c32741Fad.A00 = fbUserSession;
        C186188pa c186188pa = (C186188pa) AbstractC272018e.A07(contextRequireContext, 65538);
        c32741Fad.A02 = c186188pa;
        if (C24750yX.areEqual(EnumC113335Tj.A13.serverLocation, str)) {
            c32741Fad.A03 = zA1a;
        }
        c32741Fad.A04 = zA00;
        c32741Fad.A01 = c186188pa.A00(contextRequireContext);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0J = c32741Fad;
        FRXParams fRXParams2 = this.A0F;
        if (fRXParams2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ThreadKey threadKey = this.A0M;
        if (threadKey == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        MigColorScheme migColorScheme = this.A0O;
        if (migColorScheme == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        FbUserSession fbUserSession2 = this.A00;
        if (fbUserSession2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Context contextA02 = AbstractC22354AkF.A02(this, 164212);
        C32741Fad c32741Fad2 = this.A0J;
        if (c32741Fad2 == null) {
            C24750yX.A0O("frxOrientationManager");
            throw C0RU.createAndThrow();
        }
        String str2 = this.A0U;
        GSA gsa = new GSA();
        gsa.A0A = c32741Fad2;
        gsa.A03 = fRXParams2;
        gsa.A0H = str2;
        gsa.A08 = (GE3) C272118f.A01(99686);
        gsa.A05 = (C32986Fgj) AbstractC272018e.A07(contextA02, 99629);
        gsa.A01 = (C135286Vy) AbstractC272018e.A07(contextA02, 83189);
        gsa.A0B = (C32883Fdx) AbstractC272018e.A07(contextA02, 100132);
        gsa.A06 = (C34697Gdp) AbstractC272018e.A07(contextA02, 99630);
        gsa.A0F = (HT1) ECG.A0p();
        gsa.A0C = (C113345Tk) C272118f.A01(67132);
        gsa.A04 = (C33781Fvc) AbstractC272018e.A07(contextA02, 100060);
        gsa.A0D = (C39531nt) AbstractC272018e.A07(contextA02, 67134);
        gsa.A00 = C273518x.A00(99827);
        gsa.A07 = (G9W) C272118f.A01(100139);
        ThreadKey threadKey2 = fRXParams2.A04;
        if (threadKey2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        gsa.A0E = threadKey2;
        EnumC113335Tj enumC113335Tj = fRXParams2.A00;
        C24750yX.A0C(enumC113335Tj);
        gsa.A02 = enumC113335Tj;
        UserKey userKey = fRXParams2.A08;
        gsa.A0G = userKey != null ? userKey.f3830id : null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = gsa;
        Context contextA022 = AbstractC22354AkF.A02(this, 164208);
        C34445GSt c34445GSt = new C34445GSt();
        c34445GSt.A00 = contextA022;
        c34445GSt.A0A = fRXParams2;
        c34445GSt.A01 = fbUserSession2;
        c34445GSt.A0K = (C40321pS) AbstractC272018e.A07(contextA022, 16689);
        c34445GSt.A0J = (C4HN) AbstractC272018e.A07(contextA022, 66318);
        c34445GSt.A03 = C273318u.A01(contextA022, 66265);
        c34445GSt.A06 = (C113355Tl) AbstractC272018e.A07(contextA022, 100163);
        c34445GSt.A0I = (C57772iK) C1C7.A02(contextA022, fbUserSession2, 99682);
        c34445GSt.A07 = (C135286Vy) AbstractC272018e.A07(contextA022, 83189);
        c34445GSt.A0M = (C33417FpI) AbstractC272018e.A07(contextA022, 100607);
        c34445GSt.A0L = new C34447GSv(fbUserSession2, contextA022);
        c34445GSt.A0F = (C32883Fdx) AbstractC272018e.A07(contextA022, 100132);
        c34445GSt.A0B = (GQ8) AbstractC272018e.A07(contextA022, 100149);
        c34445GSt.A0N = (GR6) AbstractC272018e.A07(contextA022, 100608);
        c34445GSt.A0O = (GBl) AbstractC272018e.A07(contextA022, 100604);
        c34445GSt.A02 = (HTL) AbstractC272018e.A07(contextA022, 592);
        c34445GSt.A08 = (C33115FkE) AbstractC272018e.A07(contextA022, 164207);
        c34445GSt.A04 = C273518x.A00(67132);
        c34445GSt.A0D = (GE3) C272118f.A01(99686);
        c34445GSt.A0C = (G9W) C272118f.A01(100139);
        c34445GSt.A05 = (C30299EHe) AbstractC272018e.A07(contextA022, 66697);
        c34445GSt.A0H = fRXParams2.A05;
        UserKey userKey2 = fRXParams2.A08;
        c34445GSt.A0P = userKey2;
        c34445GSt.A0Q = userKey2 != null ? userKey2.f3830id : null;
        c34445GSt.A09 = fRXParams2.A00;
        ThreadKey threadKey3 = fRXParams2.A04;
        if (threadKey3 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        c34445GSt.A0G = threadKey3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A07 = c34445GSt;
        Context contextA023 = AbstractC22354AkF.A02(this, 164209);
        ThreadSummary threadSummary = this.A0N;
        String str3 = this.A0T;
        GD5 gd5 = new GD5();
        gd5.A00 = contextA023;
        gd5.A06 = threadSummary;
        gd5.A0A = str3;
        gd5.A02 = fbUserSession2;
        gd5.A08 = (C33417FpI) AbstractC272018e.A07(contextA023, 100607);
        gd5.A07 = new C34447GSv(fbUserSession2, contextA023);
        gd5.A05 = ECI.A0O(threadSummary);
        gd5.A09 = (GR6) AbstractC272018e.A07(contextA023, 100608);
        gd5.A01 = GR6.A01(threadSummary);
        gd5.A03 = (C30299EHe) AbstractC272018e.A07(contextA023, 66697);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A08 = gd5;
        Context contextA024 = AbstractC22354AkF.A02(this, 164210);
        GQK gqk = new GQK();
        gqk.A00 = contextA024;
        gqk.A03 = fRXParams2;
        gqk.A01 = (C135286Vy) AbstractC272018e.A07(contextA024, 83189);
        gqk.A06 = (GE3) C272118f.A01(99686);
        gqk.A05 = (GQ8) AbstractC272018e.A07(contextA024, 100149);
        gqk.A04 = (C34298GHc) AbstractC272018e.A07(contextA024, 100057);
        gqk.A08 = (C32883Fdx) AbstractC272018e.A07(contextA024, 100132);
        gqk.A02 = (C33115FkE) AbstractC272018e.A07(contextA024, 164207);
        gqk.A0A = fRXParams2.A08;
        ThreadKey threadKey4 = fRXParams2.A04;
        if (threadKey4 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        gqk.A09 = threadKey4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A09 = gqk;
        Context contextA025 = AbstractC22354AkF.A02(this, 164213);
        C32827Fcu c32827Fcu = new C32827Fcu();
        c32827Fcu.A00 = contextA025;
        c32827Fcu.A0D = (C33417FpI) AbstractC272018e.A07(contextA025, 100607);
        c32827Fcu.A0C = new C34447GSv(fbUserSession2, contextA025);
        c32827Fcu.A03 = (C135286Vy) AbstractC272018e.A07(contextA025, 83189);
        c32827Fcu.A06 = (GQ8) AbstractC272018e.A07(contextA025, 100149);
        c32827Fcu.A09 = (C113345Tk) C272118f.A01(67132);
        c32827Fcu.A04 = (C33115FkE) AbstractC272018e.A07(contextA025, 164207);
        c32827Fcu.A0E = (GR6) AbstractC272018e.A07(contextA025, 100608);
        c32827Fcu.A0F = (GBl) AbstractC272018e.A07(contextA025, 100604);
        c32827Fcu.A07 = (GE3) C272118f.A01(99686);
        c32827Fcu.A01 = fbUserSession2;
        c32827Fcu.A0B = fRXParams2.A05;
        c32827Fcu.A0A = threadKey;
        c32827Fcu.A05 = fRXParams2;
        c32827Fcu.A02 = (C30299EHe) AbstractC272018e.A07(contextA025, 66697);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0C = c32827Fcu;
        Context contextA026 = AbstractC22354AkF.A02(this, 164211);
        String str4 = this.A0T;
        C34180GBd c34180GBd = new C34180GBd();
        c34180GBd.A00 = contextA026;
        c34180GBd.A0G = str4;
        c34180GBd.A0F = migColorScheme;
        c34180GBd.A01 = fbUserSession2;
        c34180GBd.A0B = new C35351GqY(c34180GBd);
        c34180GBd.A04 = (C33118FkH) AbstractC272018e.A07(contextA026, 100059);
        FUn fUn = new FUn();
        fUn.A00 = contextA026;
        fUn.A01 = fbUserSession2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c34180GBd.A03 = fUn;
        c34180GBd.A0A = (C34259GFd) AbstractC272018e.A07(contextA026, 99232);
        c34180GBd.A06 = (C33126FkP) AbstractC272018e.A07(contextA026, 99575);
        c34180GBd.A0D = (C30236EEi) AbstractC272018e.A07(contextA026, 98638);
        c34180GBd.A0E = (C33323Fnd) AbstractC272018e.A07(contextA026, 98582);
        c34180GBd.A02 = AbstractC29061Hl.A02(fbUserSession2, 99580);
        c34180GBd.A07 = (C33127FkQ) AbstractC272018e.A07(contextA026, 99576);
        c34180GBd.A09 = (GA6) AbstractC272018e.A07(contextA026, 99577);
        c34180GBd.A0C = new C35384Gr6(c34180GBd);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0A = c34180GBd;
        GSA gsa2 = this.A0B;
        if (gsa2 != null) {
            gsa2.A09 = this;
        }
        GD5 gd52 = this.A08;
        if (gd52 != null) {
            gd52.A04 = this;
        }
        C34445GSt c34445GSt2 = this.A07;
        if (c34445GSt2 != null) {
            c34445GSt2.A0E = this;
        }
        GQK gqk2 = this.A09;
        if (gqk2 != null) {
            gqk2.A07 = this;
        }
        C32827Fcu c32827Fcu2 = this.A0C;
        if (c32827Fcu2 != null) {
            c32827Fcu2.A08 = this;
        }
        c34180GBd.A05 = this;
        FRXEvidencePrompt fRXEvidencePrompt = fRXParams.A01;
        if (!fRXParams.A0I || fRXEvidencePrompt == null) {
            A0C(A06(this), this);
            GSA gsa3 = this.A0B;
            if (gsa3 != null) {
                FbUserSession fbUserSession3 = this.A00;
                if (fbUserSession3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                gsa3.A05(fbUserSession3, AnonymousClass001.A1T(this.A0U), A06(this) != null);
            }
        } else {
            ((GE3) C273418w.A0D(this.A0j)).A03("impersonation_flow_started");
            A09(fRXEvidencePrompt, this, null, zA1a);
        }
        if (c32741Fad.A04) {
            c32741Fad.A01.A02();
        }
    }
}

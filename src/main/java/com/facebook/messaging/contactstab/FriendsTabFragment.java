package com.facebook.messaging.contactstab;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.contactstab.intf.FriendsSubTabTag;
import com.facebook.messaging.highlightstab.loader.HighlightsTabFeedLoaderState;
import com.facebook.messaging.highlightstab.logging.HTSessionManager;
import com.facebook.messaging.highlightstab.xsharelibraries.composer.HighlightsTabComposerBottomSheetFragment;
import com.facebook.messaging.highlightstab.xsharelibraries.composer.HighlightsTabStickersGifsBottomSheetFragment;
import com.facebook.messaging.inbox2.activenow.model.Entity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.sharing.contentdiscovery.bottomsheet.LifeEventsBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.perf.startupstatemachine.StartupStateMachine;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import p000X.AbstractC07540Bh;
import p000X.AbstractC10760Rg;
import p000X.AbstractC272018e;
import p000X.AbstractC30342EIz;
import p000X.AbstractC31971Xk;
import p000X.AbstractC33053FjA;
import p000X.AbstractC35081fI;
import p000X.AbstractC40711qG;
import p000X.AbstractC44921yC;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass643;
import p000X.AnonymousClass644;
import p000X.BRW;
import p000X.C09Z;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0SJ;
import p000X.C0X0;
import p000X.C124045sj;
import p000X.C131276Fw;
import p000X.C145666r4;
import p000X.C156927Xb;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C19p;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C1DM;
import p000X.C1Y5;
import p000X.C22459Alz;
import p000X.C22482AmM;
import p000X.C22483AmN;
import p000X.C22485AmP;
import p000X.C22487AmR;
import p000X.C22489AmT;
import p000X.C22647Ap9;
import p000X.C22710AqA;
import p000X.C22711AqC;
import p000X.C23916BQt;
import p000X.C24750yX;
import p000X.C26816Ck1;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C27496Cw8;
import p000X.C27693D0c;
import p000X.C27801Bb;
import p000X.C28045DJq;
import p000X.C28346DVp;
import p000X.C29931Lm;
import p000X.C30208EDc;
import p000X.C30209EDd;
import p000X.C30210EDf;
import p000X.C30212EDh;
import p000X.C30213EDi;
import p000X.C30214EDj;
import p000X.C30215EDk;
import p000X.C30216EDl;
import p000X.C30218EDo;
import p000X.C30223EDu;
import p000X.C31351Sk;
import p000X.C31766EsG;
import p000X.C32789Fbq;
import p000X.C32858FdV;
import p000X.C34129G8g;
import p000X.C34274GFx;
import p000X.C34365GKb;
import p000X.C34973GiR;
import p000X.C35497GtM;
import p000X.C35498GtN;
import p000X.C40461pg;
import p000X.C43961wV;
import p000X.C44811xz;
import p000X.C45U;
import p000X.C48c;
import p000X.C4GZ;
import p000X.C4M3;
import p000X.C4MP;
import p000X.C50932Nd;
import p000X.C51432Pj;
import p000X.C61632qs;
import p000X.C62082rd;
import p000X.C62112rg;
import p000X.C7XR;
import p000X.C7XW;
import p000X.C7Y4;
import p000X.CVR;
import p000X.E7F;
import p000X.EA8;
import p000X.EAE;
import p000X.EAG;
import p000X.EBY;
import p000X.ECE;
import p000X.EDS;
import p000X.EDT;
import p000X.EDU;
import p000X.EDV;
import p000X.EDW;
import p000X.EDb;
import p000X.EDp;
import p000X.EE0;
import p000X.EE1;
import p000X.EE5;
import p000X.EE7;
import p000X.EEB;
import p000X.EJ2;
import p000X.EJ3;
import p000X.ELL;
import p000X.ELN;
import p000X.EW2;
import p000X.EWK;
import p000X.EnumC143056mU;
import p000X.EnumC32435FKc;
import p000X.EnumC40731qI;
import p000X.EnumC82923sw;
import p000X.GL5;
import p000X.GLS;
import p000X.Gz9;
import p000X.HMX;
import p000X.HOG;
import p000X.HRL;
import p000X.HTD;
import p000X.InterfaceC12370Yv;
import p000X.InterfaceC36281HMh;
import p000X.InterfaceC36282HMi;
import p000X.InterfaceC36283HMj;
import p000X.InterfaceC36406HRg;
import p000X.InterfaceC76673fl;
import p000X.InterfaceC875145m;
import p000X.InterfaceC89534Fq;
import p000X.InterfaceC90084Ig;

/* loaded from: classes4.dex */
public final class FriendsTabFragment extends C62082rd implements InterfaceC90084Ig, InterfaceC89534Fq, HRL, CallerContextable {
    public ViewPager A02;
    public FbUserSession A03;
    public InterfaceC875145m A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public InterfaceC76673fl A0F;
    public C44811xz A0H;
    public C26816Ck1 A0I;
    public EDp A0J;
    public FriendsSubTabTag A0L;
    public InterfaceC36282HMi A0M;
    public EBY A0N;
    public C22710AqA A0Q;
    public CVR A0R;
    public AbstractC30342EIz A0S;
    public EE7 A0T;
    public C32789Fbq A0U;
    public ELL A0V;
    public EnumC40731qI A0W;
    public ImmutableList A0X;
    public C0M4 A0b;
    public EEB A0c;
    public C32858FdV A0d;
    public final C0M4 A0f;
    public final C0M4 A0g;
    public final C0M4 A0j;
    public final C0M4 A0k;
    public final C0M4 A0s;
    public final C0M4 A0t;
    public final C0M4 A0u;
    public final C0M4 A0v;
    public final C0M4 A10;
    public final C0M4 A11;
    public final C0M4 A15;
    public final C0M4 A16;
    public final C0M4 A1A;
    public final C0M4 A1B;
    public final C0M4 A1N;
    public final C0M4 A1O;
    public final C0M4 A1Q;
    public EA8 mListener;
    public final C0M4 A1L = new C271818c(67327);
    public final C0M4 A0x = new C271818c(83031);
    public final C0M4 A17 = new C27801Bb(this, 65901);
    public final C0M4 A0r = new C271818c(98589);
    public final C0M4 A0y = new C271818c(99981);
    public final C0M4 A0w = new C271818c(98437);
    public final C0M4 A1P = new C271818c(98439);
    public final C0M4 A0n = new C271818c(82974);
    public final C0M4 A1M = new C271818c(67301);
    public final C0M4 A0i = new C271818c(16691);
    public final C0M4 A1I = new C271818c(131160);
    public final C0M4 A0z = new C271918d(this, 99188);
    public final C0M4 A19 = new C271818c(16426);
    public final C0M4 A1K = new C271818c(65663);
    public C124045sj A0K = null;
    public final C0M4 A13 = new C271818c(65608);
    public final C0M4 A14 = new C271818c(83206);
    public final C0M4 A0h = new C271918d(this, 82777);
    public final C0M4 A18 = new C271818c(16421);
    public final C0M4 A1J = new C271818c(65727);
    public final C0M4 A0q = new C271818c(99828);
    public final C0M4 A0p = new C271818c(99825);
    public final C0M4 A0m = new C271818c(83094);
    public final C0M4 A0l = new C271818c(83089);
    public final C31351Sk A1E = (C31351Sk) C272118f.A01(68201);
    public final C0M4 A0o = new C271818c(99827);
    public final C0M4 A12 = new C271818c(16437);
    public final C0M4 A0e = new C271818c(16424);
    public final C30212EDh A1U = new C30212EDh(this);
    public final InterfaceC12370Yv A1H = new C30216EDl(this);
    public final InterfaceC36282HMi A1X = new C30215EDk(this);
    public final HOG A1b = new EDb(this);
    public final C30209EDd A1V = new C30209EDd(this);
    public final EAE A1D = new C30214EDj(this);
    public final C30213EDi A1C = new C30213EDi(this);
    public final InterfaceC36406HRg A1a = new C30210EDf(this);
    public final Map A1G = new HashMap();
    public final Map A1F = new HashMap();
    public GL5 A0P = null;
    public int A01 = 0;
    public C61632qs A0G = new C61632qs(this);
    public EDU A0O = new EDU(new EDV());
    public boolean A0a = false;
    public ArrayList A0Z = new ArrayList();
    public int A00 = -1;
    public final InterfaceC36281HMh A1W = new C22482AmM(this);
    public final InterfaceC36283HMj A1Y = new C30208EDc(this);
    public final C4GZ A1c = new C4GZ() { // from class: X.AmO
        @Override // p000X.C4GZ
        public final void Cpo() {
            FriendsTabFragment friendsTabFragment = this.A00;
            friendsTabFragment.A05 = new C271918d(friendsTabFragment.A0F, 66203);
            FriendsTabFragment.A06(friendsTabFragment);
        }
    };
    public final E7F A1R = new E7F() { // from class: X.EDe
        @Override // p000X.E7F
        public final void CAR(C31737Erc c31737Erc, ThreadKey threadKey, int i) {
            FriendsTabFragment friendsTabFragment = this.A00;
            C24750yX.A0G(c31737Erc, 0);
            Integer num = c31737Erc.A0C ? C0RG.A15 : c31737Erc.A0B ? C0RG.A1G : C0RG.A0u;
            Context context = friendsTabFragment.getContext();
            C0X0 c0x0 = friendsTabFragment.mFragmentManager;
            FbUserSession fbUserSession = friendsTabFragment.A03;
            Preconditions.checkNotNull(fbUserSession);
            GEf.A00(context, c0x0, fbUserSession, c31737Erc, threadKey, num, i);
        }
    };
    public final C22485AmP A1T = new C22485AmP(this);
    public final HMX A1S = new HMX() { // from class: X.EDg
        @Override // p000X.HMX
        public final void CAN(C31734ErZ c31734ErZ, int i) {
            FriendsTabFragment friendsTabFragment = this.A00;
            Context context = friendsTabFragment.getContext();
            if (context != null) {
                FbUserSession fbUserSession = friendsTabFragment.A03;
                Integer num = C0RG.A01;
                AbstractC33052Fj9.A00(context, friendsTabFragment.A02, friendsTabFragment.mFragmentManager, fbUserSession, c31734ErZ, num, i);
            }
        }
    };
    public final EAG A1Z = new C22483AmN(this);
    public Integer A0Y = null;

    public FriendsTabFragment(C45U c45u) {
        this.A1O = new C271918d(this.A0F, 208);
        this.A0u = new C271918d(this.A0F, 100811);
        this.A0v = new C271918d(this.A0F, 83179);
        this.A11 = new C271918d(this.A0F, 100785);
        this.A0j = new C271918d(this.A0F, 81982);
        this.A0f = new C271918d(this.A0F, 83101);
        this.A0t = new C271918d(this.A0F, 697);
        this.A1B = new C271918d(this.A0F, 115075);
        this.A1A = new C271918d(this.A0F, 65780);
        this.A1N = new C271918d(this.A0F, 696);
        this.A0s = new C271918d(this.A0F, 68485);
        this.A16 = new C271918d(this.A0F, 82912);
        this.A10 = new C271918d(this.A0F, 82787);
        this.A0k = new C271918d(this.A0F, 98814);
        this.A0g = new C271918d(this.A0F, 82801);
        this.A15 = new C271918d(this.A0F, 68991);
        this.A05 = new C271918d(this.A0F, 66203);
        this.A1Q = new C271918d(this.A0F, 99088);
        this.A0F = c45u.BBz();
    }

    public static int A01(FriendsTabFragment friendsTabFragment) {
        ViewPager viewPager = friendsTabFragment.A02;
        return viewPager != null ? viewPager.getWidth() : ((HTD) friendsTabFragment.A1M.get()).A07();
    }

    private void A02() {
        if (this.A0L == FriendsSubTabTag.A04) {
            ((C131276Fw) C272118f.A01(66885)).A0E();
            Fragment fragment = this.mParentFragment;
            if (fragment != null) {
                Fragment fragmentA0a = fragment.getParentFragmentManager().A0a("HighlightsTabComposerBottomSheetFragment");
                if (fragmentA0a instanceof HighlightsTabComposerBottomSheetFragment) {
                    ((C09Z) fragmentA0a).A0z();
                }
                Fragment fragmentA0a2 = fragment.getParentFragmentManager().A0a("HighlightsTabComposerBottomSheetRenderer");
                if (fragmentA0a2 instanceof HighlightsTabStickersGifsBottomSheetFragment) {
                    ((C09Z) fragmentA0a2).A0z();
                }
            }
        }
    }

    public static void A03(FriendsTabFragment friendsTabFragment) {
        Integer num = friendsTabFragment.A0Y;
        if (num == C0RG.A01 || (num == C0RG.A0C && ((C51432Pj) friendsTabFragment.A0w.get()).A00())) {
            C124045sj c124045sj = friendsTabFragment.A0K;
            if (c124045sj == null) {
                c124045sj = new C124045sj(friendsTabFragment.A03, friendsTabFragment.requireContext());
                friendsTabFragment.A0K = c124045sj;
            }
            c124045sj.A01(friendsTabFragment.A1W);
        }
    }

    public static void A04(FriendsTabFragment friendsTabFragment) {
        C124045sj c124045sj;
        EBY eby = friendsTabFragment.A0N;
        if (eby != null) {
            eby.stop();
        } else {
            GL5 gl5 = friendsTabFragment.A0P;
            if (gl5 != null) {
                GL5.A00(gl5).A00.A00.stop();
            }
        }
        Integer num = friendsTabFragment.A0Y;
        if ((num == C0RG.A01 || (num == C0RG.A0C && ((C51432Pj) friendsTabFragment.A0w.get()).A00())) && (c124045sj = friendsTabFragment.A0K) != null) {
            c124045sj.A00();
            friendsTabFragment.A0K = null;
        }
        friendsTabFragment.A0H.A05(false);
    }

    public static void A05(FriendsTabFragment friendsTabFragment) {
        ((AnonymousClass643) friendsTabFragment.A0C.get()).A05(friendsTabFragment.A1Q(), friendsTabFragment.A0Y == C0RG.A01 ? "stories_tab" : "friends_tab", ((C22489AmT) friendsTabFragment.A0x.get()).A02(friendsTabFragment.requireContext(), A01(friendsTabFragment)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:76:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A06(FriendsTabFragment friendsTabFragment) {
        boolean z;
        final int iA01 = A01(friendsTabFragment);
        EWK ewk = (EWK) friendsTabFragment.A1G.get(friendsTabFragment.A0L);
        friendsTabFragment.A1P.get();
        FbUserSession fbUserSession = friendsTabFragment.A03;
        Preconditions.checkNotNull(fbUserSession);
        C24750yX.A0G(fbUserSession, 0);
        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72340842839283696L)) {
            final HashMap map = new HashMap(friendsTabFragment.A1F);
            final C7Y4 c7y4 = (C7Y4) friendsTabFragment.A1Q.get();
            final EDU edu = friendsTabFragment.A0O;
            final FbUserSession fbUserSession2 = friendsTabFragment.A03;
            Preconditions.checkNotNull(fbUserSession2);
            EDp eDp = friendsTabFragment.A0J;
            if (eDp == null) {
                eDp = new EDp(friendsTabFragment);
                friendsTabFragment.A0J = eDp;
            }
            final C44811xz c44811xz = friendsTabFragment.A0H;
            final MigColorScheme migColorScheme = (MigColorScheme) friendsTabFragment.A05.get();
            final Integer num = friendsTabFragment.A0Y;
            final EAE eae = friendsTabFragment.A1D;
            final AnonymousClass643 anonymousClass643 = (AnonymousClass643) friendsTabFragment.A0C.get();
            final InterfaceC36406HRg interfaceC36406HRg = friendsTabFragment.A1a;
            final C61632qs c61632qs = friendsTabFragment.A0G;
            final int i = friendsTabFragment.A00;
            final E7F e7f = friendsTabFragment.A1R;
            final HMX hmx = friendsTabFragment.A1S;
            final C22485AmP c22485AmP = friendsTabFragment.A1T;
            final CVR cvr = friendsTabFragment.A0R;
            final C32789Fbq c32789Fbq = friendsTabFragment.A0U;
            final EAG eag = friendsTabFragment.A1Z;
            final C50932Nd c50932Nd = (C50932Nd) friendsTabFragment.A1L.get();
            final C32858FdV c32858FdV = friendsTabFragment.A0d;
            final ImmutableList immutableList = friendsTabFragment.A0X;
            final FriendsSubTabTag friendsSubTabTag = friendsTabFragment.A0L;
            final C0X0 c0x0 = friendsTabFragment.mFragmentManager;
            Future future = c7y4.A00;
            if (future != null && !future.isDone()) {
                c7y4.A00.cancel(false);
            }
            final WeakReference weakReference = new WeakReference(ewk);
            final EDp eDp2 = eDp;
            c7y4.A00 = c7y4.A01.submit(new Runnable() { // from class: X.EJG
                public static final String __redex_internal_original_name = "FriendsTabFragment$UpdateContentHelper$$ExternalSyntheticLambda0";

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:6:0x0076  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    boolean z2;
                    EDU edu2 = edu;
                    FbUserSession fbUserSession3 = fbUserSession2;
                    EDp eDp3 = eDp2;
                    C44811xz c44811xz2 = c44811xz;
                    Integer num2 = num;
                    MigColorScheme migColorScheme2 = migColorScheme;
                    EAE eae2 = eae;
                    AnonymousClass643 anonymousClass6432 = anonymousClass643;
                    WeakReference weakReference2 = weakReference;
                    int i2 = iA01;
                    InterfaceC36406HRg interfaceC36406HRg2 = interfaceC36406HRg;
                    C61632qs c61632qs2 = c61632qs;
                    int i3 = i;
                    Map map2 = map;
                    E7F e7f2 = e7f;
                    HMX hmx2 = hmx;
                    C22485AmP c22485AmP2 = c22485AmP;
                    CVR cvr2 = cvr;
                    C32789Fbq c32789Fbq2 = c32789Fbq;
                    EAG eag2 = eag;
                    C0X0 c0x02 = c0x0;
                    C50932Nd c50932Nd2 = c50932Nd;
                    C32858FdV c32858FdV2 = c32858FdV;
                    ImmutableList immutableList2 = immutableList;
                    FriendsSubTabTag friendsSubTabTag2 = friendsSubTabTag;
                    EE1 ee1 = (EE1) C272118f.A01(99563);
                    Preconditions.checkNotNull(fbUserSession3);
                    EDS edsAiC = edu2.AiC();
                    List listB2R = edu2.B2R();
                    AnonymousClass644 anonymousClass644B13 = edu2.B13();
                    if (num2 != null) {
                        z2 = num2 == C0RG.A0Y;
                    }
                    ImmutableList immutableListA01 = ee1.A01(fbUserSession3, c44811xz2, eDp3, edsAiC, anonymousClass644B13, migColorScheme2, listB2R, z2);
                    Preconditions.checkNotNull(anonymousClass644B13);
                    C36171hI c36171hI = anonymousClass644B13.A00;
                    ImmutableList immutableList3 = c36171hI.A00;
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    if (edsAiC != null) {
                        ImmutableList immutableList4 = edsAiC.A00;
                        int size = immutableList4.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            Entity entity = (Entity) immutableList4.get(i4);
                            if (entity.A00 == EnumC82923sw.USER) {
                                User user = entity.A02;
                                Preconditions.checkNotNull(user);
                                builderA0x.add((Object) user.A0n);
                            }
                        }
                    }
                    C22487AmR c22487AmR = new C22487AmR(eae2, immutableList3, builderA0x.build(), c36171hI.A02);
                    EDW edwB14 = edu2.B14();
                    anonymousClass6432.A08(AbstractC93744aC.A1X(edwB14, EDW.A04));
                    EWK ewk2 = (EWK) weakReference2.get();
                    if (ewk2 != null && i2 != 0) {
                        C31766EsG c31766EsGAw3 = edu2.Aw3();
                        EE0 ee0Aw2 = edu2.Aw2();
                        EnumC32435FKc enumC32435FKcAXO = edu2.AXO();
                        HighlightsTabFeedLoaderState highlightsTabFeedLoaderStateArj = edu2.Arj();
                        EJ3 ej3 = new EJ3(e7f2, hmx2, edu2.BL4(), edu2.BL5());
                        BRW brwArk = edu2.Ark();
                        C28346DVp c28346DVp = cvr2 != null ? cvr2.A04 : null;
                        Gz9 gz9 = c32789Fbq2 != null ? c32789Fbq2.A03 : null;
                        C23916BQt c23916BQtB92 = edu2.B92();
                        Preconditions.checkNotNull(fbUserSession3);
                        ewk2.A1a(c0x02, fbUserSession3, c61632qs2, ej3, c50932Nd2, c44811xz2, c22485AmP2, eDp3, enumC32435FKcAXO, edwB14, brwArk, highlightsTabFeedLoaderStateArj, c22487AmR, eae2, eag2, c23916BQtB92, interfaceC36406HRg2, ee0Aw2, c31766EsGAw3, migColorScheme2, c28346DVp, gz9, immutableListA01, edu2.Ari(), map2, i2, i3);
                    }
                    if (c32858FdV2 != null) {
                        Preconditions.checkNotNull(fbUserSession3);
                        c32858FdV2.A00(fbUserSession3, c22487AmR, migColorScheme2, immutableListA01, immutableList2, immutableList2.indexOf(friendsSubTabTag2));
                    }
                }
            });
            return;
        }
        MigColorScheme migColorScheme2 = (MigColorScheme) friendsTabFragment.A05.get();
        EE1 ee1 = (EE1) C272118f.A01(99563);
        FbUserSession fbUserSession3 = friendsTabFragment.A03;
        Preconditions.checkNotNull(fbUserSession3);
        EDU edu2 = friendsTabFragment.A0O;
        EDS edsAiC = edu2.AiC();
        List listB2R = edu2.B2R();
        AnonymousClass644 anonymousClass644B13 = edu2.B13();
        EDp eDp3 = friendsTabFragment.A0J;
        if (eDp3 == null) {
            eDp3 = new EDp(friendsTabFragment);
            friendsTabFragment.A0J = eDp3;
        }
        C44811xz c44811xz2 = friendsTabFragment.A0H;
        Integer num2 = friendsTabFragment.A0Y;
        if (num2 != null) {
            z = num2 == C0RG.A0Y;
        }
        ImmutableList immutableListA01 = ee1.A01(fbUserSession3, c44811xz2, eDp3, edsAiC, anonymousClass644B13, migColorScheme2, listB2R, z);
        AnonymousClass644 anonymousClass644B132 = friendsTabFragment.A0O.B13();
        Preconditions.checkNotNull(anonymousClass644B132);
        ImmutableList immutableList2 = anonymousClass644B132.A00.A00;
        ImmutableList.Builder builder = new ImmutableList.Builder();
        EDS edsAiC2 = friendsTabFragment.A0O.AiC();
        if (edsAiC2 != null) {
            ImmutableList immutableList3 = edsAiC2.A00;
            int size = immutableList3.size();
            for (int i2 = 0; i2 < size; i2++) {
                Entity entity = (Entity) immutableList3.get(i2);
                if (entity.A00 == EnumC82923sw.USER) {
                    User user = entity.A02;
                    Preconditions.checkNotNull(user);
                    builder.add((Object) user.A0n);
                }
            }
        }
        AnonymousClass644 anonymousClass644B133 = friendsTabFragment.A0O.B13();
        Preconditions.checkNotNull(anonymousClass644B133);
        String str = anonymousClass644B133.A00.A02;
        ImmutableList immutableListBuild = builder.build();
        EAE eae2 = friendsTabFragment.A1D;
        C22487AmR c22487AmR = new C22487AmR(eae2, immutableList2, immutableListBuild, str);
        ((AnonymousClass643) friendsTabFragment.A0C.get()).A08(friendsTabFragment.A0O.B14() != EDW.A04);
        if (ewk != null && iA01 != 0) {
            EDU edu3 = friendsTabFragment.A0O;
            C31766EsG c31766EsGAw3 = edu3.Aw3();
            InterfaceC36406HRg interfaceC36406HRg2 = friendsTabFragment.A1a;
            EE0 ee0Aw2 = edu3.Aw2();
            EnumC32435FKc enumC32435FKcAXO = edu3.AXO();
            EDW edwB14 = edu3.B14();
            HighlightsTabFeedLoaderState highlightsTabFeedLoaderStateArj = edu3.Arj();
            C61632qs c61632qs2 = friendsTabFragment.A0G;
            EDp eDp4 = friendsTabFragment.A0J;
            if (eDp4 == null) {
                eDp4 = new EDp(friendsTabFragment);
                friendsTabFragment.A0J = eDp4;
            }
            C44811xz c44811xz3 = friendsTabFragment.A0H;
            MigColorScheme migColorScheme3 = (MigColorScheme) friendsTabFragment.A05.get();
            int i3 = friendsTabFragment.A00;
            Map map2 = friendsTabFragment.A1F;
            EDU edu4 = friendsTabFragment.A0O;
            EJ3 ej3 = new EJ3(friendsTabFragment.A1R, friendsTabFragment.A1S, edu4.BL4(), edu4.BL5());
            EDU edu5 = friendsTabFragment.A0O;
            BRW brwArk = edu5.Ark();
            C22485AmP c22485AmP2 = friendsTabFragment.A1T;
            CVR cvr2 = friendsTabFragment.A0R;
            C28346DVp c28346DVp = cvr2 != null ? cvr2.A04 : null;
            C32789Fbq c32789Fbq2 = friendsTabFragment.A0U;
            Gz9 gz9 = c32789Fbq2 != null ? c32789Fbq2.A03 : null;
            C23916BQt c23916BQtB92 = edu5.B92();
            EAG eag2 = friendsTabFragment.A1Z;
            FbUserSession fbUserSession4 = friendsTabFragment.A03;
            Preconditions.checkNotNull(fbUserSession4);
            ewk.A1a(friendsTabFragment.mFragmentManager, fbUserSession4, c61632qs2, ej3, (C50932Nd) friendsTabFragment.A1L.get(), c44811xz3, c22485AmP2, eDp4, enumC32435FKcAXO, edwB14, brwArk, highlightsTabFeedLoaderStateArj, c22487AmR, eae2, eag2, c23916BQtB92, interfaceC36406HRg2, ee0Aw2, c31766EsGAw3, migColorScheme3, c28346DVp, gz9, immutableListA01, friendsTabFragment.A0O.Ari(), map2, iA01, i3);
        }
        C32858FdV c32858FdV2 = friendsTabFragment.A0d;
        if (c32858FdV2 != null) {
            FbUserSession fbUserSession5 = friendsTabFragment.A03;
            Preconditions.checkNotNull(fbUserSession5);
            ImmutableList immutableList4 = friendsTabFragment.A0X;
            c32858FdV2.A00(fbUserSession5, c22487AmR, (MigColorScheme) friendsTabFragment.A05.get(), immutableListA01, immutableList4, immutableList4.indexOf(friendsTabFragment.A0L));
        }
    }

    public static void A07(FriendsTabFragment friendsTabFragment, int i) {
        if (i < 0 || friendsTabFragment.A0X.size() <= i) {
            return;
        }
        ViewPager viewPager = friendsTabFragment.A02;
        if (viewPager != null) {
            viewPager.A0S(i, false);
        } else {
            Preconditions.checkNotNull(viewPager);
            throw C0RU.createAndThrow();
        }
    }

    public static void A08(FriendsTabFragment friendsTabFragment, EJ2 ej2, ThreadKey threadKey) {
        if (friendsTabFragment.mListener == null || friendsTabFragment.getContext() == null) {
            return;
        }
        friendsTabFragment.mListener.CIR(threadKey, NavigationTrigger.A06(ej2.A00 != null ? "friends_tab_recently_active_trigger" : "friends_tab_active_thread", AbstractC33053FjA.A00(ej2)));
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1F() {
        super.A1F();
        HTSessionManager hTSessionManager = (HTSessionManager) this.A0b.get();
        FbUserSession fbUserSession = this.A03;
        Preconditions.checkNotNull(fbUserSession);
        Context context = getContext();
        C24750yX.A0G(fbUserSession, 0);
        ((C22711AqC) hTSessionManager.A00.A00.get()).A00(context).A0F(0L);
        A02();
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1P(boolean z, boolean z2) {
        FriendsTabFragment friendsTabFragment;
        C32789Fbq c32789Fbq;
        boolean zA1T;
        super.A1P(z, z2);
        if (this.A0L == FriendsSubTabTag.A04) {
            if (z) {
                HTSessionManager hTSessionManager = (HTSessionManager) this.A0b.get();
                Context context = getContext();
                C26816Ck1 c26816Ck1 = this.A0I;
                if (c26816Ck1 == null) {
                    c26816Ck1 = new C26816Ck1(this);
                }
                C22710AqA c22710AqAA00 = ((C22711AqC) C273418w.A0D(hTSessionManager.A00)).A00(context);
                synchronized (c22710AqAA00) {
                    zA1T = AnonymousClass001.A1T(c22710AqAA00.A00);
                }
                if (zA1T) {
                    synchronized (c22710AqAA00) {
                        c22710AqAA00.A00 = AbstractC93734aB.A1C(c26816Ck1);
                    }
                }
                c22710AqAA00.A0E();
            } else {
                A02();
            }
        }
        ELL ell = this.A0V;
        if (ell == null || this.A0L != FriendsSubTabTag.A02) {
            return;
        }
        boolean zA1S = AnonymousClass001.A1S(ell.A01);
        if (!z) {
            if (zA1S) {
                ell.A05(C0RG.A00);
                return;
            }
            return;
        }
        if (zA1S) {
            return;
        }
        Preconditions.checkNotNull(this.A03);
        boolean zA00 = C31351Sk.A00();
        synchronized (ell) {
            if (ell.A01 != null) {
                ell.A05(C0RG.A0N);
            }
            ell.A02 = zA00;
            ell.A01 = C18O.A0e();
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(ell.A03), "content_discovery_start");
            if (c62112rgA0A.isSampled()) {
                String str = ell.A01;
                if (str == null) {
                    throw AnonymousClass001.A0O();
                }
                AbstractC93734aB.A1L(c62112rgA0A, str);
                c62112rgA0A.A0H("entry_point");
                c62112rgA0A.Beo();
            }
            C7XR c7xr = ell.A00;
            if (c7xr != null && (c32789Fbq = (friendsTabFragment = c7xr.A00).A0U) != null) {
                c32789Fbq.A04.A01();
                friendsTabFragment.A0U.A02.A02();
                ((ELN) friendsTabFragment.A0o.get()).A00 = friendsTabFragment.A0V;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:289:0x0289 A[PHI: r0
      0x0289: PHI (r0v1 java.lang.Object) = (r0v89 java.lang.Object), (r0v90 java.lang.Object), (r0v91 java.lang.Object), (r0v92 java.lang.Object) binds: [B:159:0x0002, B:215:0x00d6, B:234:0x0141, B:236:0x0159] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        StartupStateMachine startupStateMachineA00;
        Integer num;
        GLS gls;
        GLS gls2;
        Integer num2 = this.A0Y;
        Object obj = num2;
        if (num2 == null) {
            Preconditions.checkNotNull(obj);
        } else {
            int iIntValue = num2.intValue();
            this.A0L = iIntValue != 1 ? iIntValue != 3 ? iIntValue != 4 ? (iIntValue == 0 || bundle == null || !bundle.containsKey("friends_selected_tab")) ? FriendsSubTabTag.A02 : (FriendsSubTabTag) bundle.get("friends_selected_tab") : FriendsSubTabTag.A05 : FriendsSubTabTag.A04 : FriendsSubTabTag.A06;
            InterfaceC76673fl interfaceC76673fl = this.A0F;
            AbstractC272018e.A09(interfaceC76673fl, 115473);
            this.A0H = new C44811xz(null, (C4M3) this.A07.get());
            AnonymousClass643 anonymousClass643 = (AnonymousClass643) this.A0C.get();
            Activity activityA1Q = A1Q();
            synchronized (anonymousClass643) {
                boolean zA1U = false;
                if (activityA1Q != null) {
                    Map map = AnonymousClass643.A07;
                    if (map.get("from_app") != null) {
                        Object obj2 = map.get("from_app");
                        C24750yX.A0F(obj2);
                        zA1U = AnonymousClass001.A1U(obj2);
                    }
                    map.put("from_app", true);
                } else {
                    Map map2 = AnonymousClass643.A07;
                    if (map2.get("chat_heads") != null) {
                        Object obj3 = map2.get("chat_heads");
                        C24750yX.A0F(obj3);
                        zA1U = AnonymousClass001.A1U(obj3);
                    }
                    C18N.A1O("chat_heads", true, map2);
                }
                if (zA1U) {
                    StartupStateMachine startupStateMachineA002 = AnonymousClass643.A00(anonymousClass643);
                    synchronized (startupStateMachineA002) {
                        try {
                            startupStateMachineA002.A03 = 3;
                        } finally {
                        }
                    }
                    AnonymousClass643.A00(anonymousClass643).A01();
                    startupStateMachineA00 = AnonymousClass643.A00(anonymousClass643);
                    synchronized (startupStateMachineA00) {
                        try {
                            startupStateMachineA00.A01 = 1;
                        } finally {
                        }
                    }
                } else {
                    StartupStateMachine startupStateMachineA003 = AnonymousClass643.A00(anonymousClass643);
                    synchronized (startupStateMachineA003) {
                        try {
                            startupStateMachineA003.A00 = 3;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    AnonymousClass643.A00(anonymousClass643).A02();
                    startupStateMachineA00 = AnonymousClass643.A00(anonymousClass643);
                    synchronized (startupStateMachineA00) {
                        try {
                            startupStateMachineA00.A01 = 1;
                        } finally {
                        }
                    }
                }
            }
            C30218EDo c30218EDo = new C30218EDo(this);
            Integer num3 = this.A0Y;
            obj = num3;
            if (num3 != null) {
                int iIntValue2 = num3.intValue();
                if (iIntValue2 == 1 || !(iIntValue2 == 3 || iIntValue2 == 4)) {
                    AbstractC272018e.A09(interfaceC76673fl, 164143);
                    Context contextRequireContext = requireContext();
                    FbUserSession fbUserSession = this.A03;
                    if (fbUserSession != null) {
                        this.A0N = new C30223EDu(contextRequireContext, fbUserSession, c30218EDo);
                    } else {
                        Preconditions.checkNotNull(fbUserSession);
                    }
                } else {
                    AbstractC272018e.A09(interfaceC76673fl, 164144);
                    this.A0P = new GL5(requireContext(), this.A0G);
                }
                EBY eby = this.A0N;
                if (eby != null) {
                    eby.init();
                } else {
                    GL5 gl5 = this.A0P;
                    if (gl5 != null && (num = this.A0Y) != null) {
                        InterfaceC36283HMj interfaceC36283HMj = this.A1Y;
                        String strA00 = EDT.A00(num);
                        FbUserSession fbUserSession2 = this.A03;
                        Preconditions.checkNotNull(fbUserSession2);
                        gl5.A02(fbUserSession2, interfaceC36283HMj, strA00);
                    }
                }
                if (this.A0Y == C0RG.A0N) {
                    C27496Cw8 c27496Cw8 = (C27496Cw8) this.A08.get();
                    if (!c27496Cw8.A01.getAndSet(true)) {
                        C273418w.A0C(c27496Cw8.A00).markerStart(91363813);
                    }
                }
                AbstractC35081fI.A00(this, new C22459Alz(this, 0));
                ((C40461pg) C272118f.A01(65982)).A00(this, this.A1c);
                Context contextRequireContext2 = requireContext();
                Object obj4 = this.A03;
                obj = obj4;
                if (obj4 != null) {
                    this.A0T = new EE7((EE5) C1Y5.A00("com_facebook_messaging_montage_viewer_plugins_interfaces_launcher_MontageViewerLauncherSpec", "All", new Object[]{contextRequireContext2, obj4}));
                    FbUserSession fbUserSession3 = this.A03;
                    obj = fbUserSession3;
                    if (fbUserSession3 != null) {
                        if (C31351Sk.A03(fbUserSession3) || C31351Sk.A00()) {
                            ELL ellA00 = ((C34129G8g) this.A0q.get()).A00(requireContext());
                            this.A0V = ellA00;
                            ellA00.A00 = new C7XR(this);
                            C34973GiR c34973GiR = new C34973GiR(this.A03);
                            C156927Xb c156927Xb = (C156927Xb) this.A0p.get();
                            Context contextRequireContext3 = requireContext();
                            FbUserSession fbUserSession4 = this.A03;
                            Preconditions.checkNotNull(fbUserSession4);
                            synchronized (c156927Xb) {
                                C24750yX.A0G(fbUserSession4, 1);
                                boolean zA00 = AbstractC31971Xk.A00(contextRequireContext3);
                                C0SJ c0sj = c156927Xb.A00;
                                Integer numValueOf = Integer.valueOf(zA00 ? 1 : 0);
                                gls = (GLS) c0sj.get(numValueOf);
                                if (gls == null) {
                                    gls = new GLS();
                                    c0sj.put(numValueOf, gls);
                                }
                            }
                            AbstractC272018e.A09(interfaceC76673fl, 99824);
                            FbUserSession fbUserSession5 = this.A03;
                            Preconditions.checkNotNull(fbUserSession5);
                            requireContext();
                            this.A0U = C34274GFx.A00(fbUserSession5, this, gls, c34973GiR);
                        }
                        if (this.A0L == FriendsSubTabTag.A04) {
                            C28045DJq c28045DJq = (C28045DJq) C1C7.A03(interfaceC76673fl, this.A03, 83088);
                            C7XW c7xw = (C7XW) this.A0l.get();
                            FbUserSession fbUserSession6 = this.A03;
                            Preconditions.checkNotNull(fbUserSession6);
                            Context contextRequireContext4 = requireContext();
                            synchronized (c7xw) {
                                C24750yX.A0G(fbUserSession6, 0);
                                boolean zA002 = AbstractC31971Xk.A00(contextRequireContext4);
                                C0SJ c0sj2 = c7xw.A00;
                                Integer numValueOf2 = Integer.valueOf(zA002 ? 1 : 0);
                                gls2 = (GLS) c0sj2.get(numValueOf2);
                                if (gls2 == null) {
                                    gls2 = new GLS();
                                    c0sj2.put(numValueOf2, gls2);
                                }
                            }
                            AbstractC272018e.A09(interfaceC76673fl, 83090);
                            FbUserSession fbUserSession7 = this.A03;
                            Preconditions.checkNotNull(fbUserSession7);
                            this.A0R = C27693D0c.A00(requireContext(), fbUserSession7, this, gls2, c28045DJq);
                            C22710AqA c22710AqAA00 = ((C22711AqC) this.A0m.get()).A00(requireContext());
                            this.A0Q = c22710AqAA00;
                            C26816Ck1 c26816Ck1 = this.A0I;
                            if (c26816Ck1 == null) {
                                c26816Ck1 = new C26816Ck1(this);
                            }
                            this.A0I = c26816Ck1;
                            synchronized (c22710AqAA00) {
                                c22710AqAA00.A00 = AbstractC93734aB.A1C(c26816Ck1);
                            }
                            return;
                        }
                        return;
                    }
                }
                Preconditions.checkNotNull(obj);
            }
        }
        throw C0RU.createAndThrow();
    }

    public EnumC143056mU A1X() {
        Integer num = this.A0Y;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue == 1) {
                return EnumC143056mU.A0Q;
            }
            if (iIntValue == 3) {
                return EnumC143056mU.A0A;
            }
        }
        return EnumC143056mU.A09;
    }

    public void A1Y(EnumC143056mU enumC143056mU, long j) {
        this.A0a = true;
        C145666r4 c145666r4 = (C145666r4) this.A10.get();
        FbUserSession fbUserSession = this.A03;
        Preconditions.checkNotNull(fbUserSession);
        C34365GKb c34365GKbA02 = c145666r4.A02(fbUserSession, enumC143056mU);
        c34365GKbA02.A0K = ImmutableList.m411of((Object) String.valueOf(j));
        AbstractC30342EIz c22647Ap9 = this.A0S;
        if (c22647Ap9 == null) {
            c22647Ap9 = new C22647Ap9(this);
            this.A0S = c22647Ap9;
        }
        c34365GKbA02.A09 = c22647Ap9;
        c34365GKbA02.A02(getChildFragmentManager());
    }

    @NeverInline
    public boolean A1Z() {
        EWK ewk = (EWK) this.A1G.get(this.A0L);
        if (ewk == null) {
            return false;
        }
        return ewk.A1e();
    }

    @Override // p000X.InterfaceC89534Fq
    public boolean Baz() {
        EWK ewk = (EWK) this.A1G.get(this.A0L);
        if (ewk == null) {
            return true;
        }
        return ewk.Baz();
    }

    @Override // p000X.InterfaceC90084Ig
    public C0X0 BjJ() {
        if (isAdded()) {
            return getChildFragmentManager();
        }
        return null;
    }

    @Override // p000X.InterfaceC89534Fq
    public void CuF() {
        EWK ewk = (EWK) this.A1G.get(this.A0L);
        if (ewk != null) {
            ewk.CuF();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0170 A[PHI: r1
      0x0170: PHI (r1v17 java.lang.Integer) = (r1v16 java.lang.Integer), (r1v18 java.lang.Integer), (r1v19 java.lang.Integer), (r1v20 java.lang.Integer) binds: [B:80:0x014a, B:82:0x0156, B:84:0x0162, B:86:0x016e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onAttach(Context context) {
        Integer num;
        FriendsSubTabTag friendsSubTabTag;
        this.A03 = ((C19p) C272118f.A01(66011)).A05(this);
        super.onAttach(context);
        FbUserSession fbUserSession = this.A03;
        InterfaceC76673fl interfaceC76673fl = this.A0F;
        Integer num2 = C1C7.A00;
        this.A07 = new C29931Lm(interfaceC76673fl, fbUserSession, 99565);
        this.A0C = new C29931Lm(interfaceC76673fl, this.A03, 100809);
        this.A06 = new C29931Lm(interfaceC76673fl, this.A03, 100810);
        this.A08 = new C29931Lm(interfaceC76673fl, this.A03, 83098);
        new C29931Lm(interfaceC76673fl, this.A03, 83097);
        this.A0A = new C29931Lm(interfaceC76673fl, this.A03, 99682);
        this.A0D = new C29931Lm(interfaceC76673fl, this.A03, 101048);
        this.A0B = new C29931Lm(interfaceC76673fl, this.A03, 67154);
        this.A0E = new C29931Lm(interfaceC76673fl, this.A03, 83100);
        this.A0b = new C271918d(interfaceC76673fl, 83099);
        this.A09 = new C29931Lm(interfaceC76673fl, this.A03, 68617);
        this.A0W = AbstractC40711qG.A00(context);
        Bundle bundle = this.mArguments;
        if (bundle == null || bundle.getString("tab_display_mode") == null) {
            C18N.A0I(this.A1J).DBI("friends_tab", AbstractC10760Rg.A1A("onAttach [arguments null]=", " [arguments missing display mode]=", AnonymousClass001.A1T(bundle), bundle != null && bundle.getString("tab_display_mode") == null));
            if (bundle == null) {
                num = C0RG.A0C;
            } else {
                String string = bundle.getString("tab_display_mode");
                num = C0RG.A00;
                if (!C24750yX.areEqual(string, EDT.A00(num))) {
                    Integer num3 = C0RG.A01;
                    if (!C24750yX.areEqual(string, EDT.A00(num3))) {
                        num3 = C0RG.A0C;
                        if (!C24750yX.areEqual(string, EDT.A00(num3))) {
                            num3 = C0RG.A0N;
                            if (!C24750yX.areEqual(string, EDT.A00(num3))) {
                                num3 = C0RG.A0Y;
                                if (C24750yX.areEqual(string, EDT.A00(num3))) {
                                    num = num3;
                                }
                            }
                        }
                    }
                }
            }
        }
        this.A0Y = num;
        ImmutableList.Builder builder = new ImmutableList.Builder();
        int iIntValue = this.A0Y.intValue();
        if (iIntValue == 1) {
            friendsSubTabTag = FriendsSubTabTag.A06;
        } else if (iIntValue == 3) {
            friendsSubTabTag = FriendsSubTabTag.A04;
        } else if (iIntValue != 4) {
            friendsSubTabTag = FriendsSubTabTag.A02;
            if (iIntValue != 0) {
                builder.add((Object) friendsSubTabTag);
                friendsSubTabTag = FriendsSubTabTag.A06;
            }
        } else {
            friendsSubTabTag = FriendsSubTabTag.A05;
        }
        builder.add((Object) friendsSubTabTag);
        ImmutableList immutableListBuild = builder.build();
        this.A0X = immutableListBuild;
        if (FriendsSubTabTag.A02.equals(immutableListBuild.get(0))) {
            C0M4 c0m4 = this.A1K;
            if (C18N.A0Q(c0m4).Ac7(C1DM.A40, false)) {
                C48c c48cA0V = C18P.A0V(c0m4);
                c48cA0V.CkB(C1DM.A3z, C18P.A0D(this.A1I));
                c48cA0V.commit();
            }
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        super.onAttachFragment(fragment);
        if (fragment instanceof LifeEventsBottomSheetDialogFragment) {
            LifeEventsBottomSheetDialogFragment lifeEventsBottomSheetDialogFragment = (LifeEventsBottomSheetDialogFragment) fragment;
            boolean zA00 = C31351Sk.A00();
            Context contextRequireContext = requireContext();
            FbUserSession fbUserSession = this.A03;
            lifeEventsBottomSheetDialogFragment.A01 = zA00 ? new C35497GtM(fbUserSession, contextRequireContext) : new C35498GtN(fbUserSession, contextRequireContext);
        }
        if (fragment instanceof EWK) {
            EWK ewk = (EWK) fragment;
            FriendsSubTabTag friendsSubTabTagA1X = ewk.A1X();
            ewk.A1c(this.A1X);
            ewk.A1b(this.A1V);
            this.A1G.put(friendsSubTabTagA1X, ewk);
            ImmutableList immutableList = this.A0X;
            ewk.A1d(immutableList);
            ewk.A1Z(immutableList.indexOf(friendsSubTabTagA1X));
            A06(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(342042281);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0245, viewGroup, false);
        this.A02 = (ViewPager) AbstractC07540Bh.A02(viewInflate, R.id._name_removed__res_0x7f0b058b);
        EBY eby = this.A0N;
        if (eby != null) {
            eby.Bym();
        } else {
            GL5 gl5 = this.A0P;
            if (gl5 != null) {
                GL5.A00(gl5).A00.A00.Bym();
            }
        }
        if (this.A0X.size() > 1) {
            C43961wV c43961wVA0e = AbstractC93754aD.A0e(viewInflate, R.id._name_removed__res_0x7f0b1419);
            C4MP c4mp = (C4MP) this.A1N.get();
            HOG hog = this.A1b;
            AbstractC272018e.A0F(c4mp);
            try {
                C32858FdV c32858FdV = new C32858FdV();
                c32858FdV.A01 = c43961wVA0e;
                c32858FdV.A00 = hog;
                AbstractC272018e.A0D();
                this.A0d = c32858FdV;
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
        C0DX.A08(500432654, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1734480857);
        super.onDestroy();
        if (this.A0V != null) {
            Activity activityA1Q = A1Q();
            if (activityA1Q != null && !activityA1Q.isChangingConfigurations()) {
                this.A0V.A05(C0RG.A0C);
                ((ELN) this.A0o.get()).A00 = null;
            }
            this.A0V.A00 = null;
        }
        ((FbSharedPreferences) this.A1K.get()).edit().putBoolean(C1DM.A40, FriendsSubTabTag.A06.equals(this.A0X.get(0))).commit();
        this.mListener = null;
        this.A0M = null;
        GL5 gl5 = this.A0P;
        if (gl5 != null) {
            GL5.A00(gl5).A00.A00.onDestroy();
        }
        C7Y4 c7y4 = (C7Y4) this.A1Q.get();
        Future future = c7y4.A00;
        if (future != null) {
            future.cancel(false);
            c7y4.A00 = null;
        }
        C0DX.A08(1832653861, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onDetach() {
        int iA02 = C0DX.A02(1442433072);
        super.onDetach();
        this.A0W = null;
        C0DX.A08(383483341, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1047491004);
        super.onPause();
        this.A0H.A04(false);
        A02();
        C0DX.A08(1108472434, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1145812311);
        super.onResume();
        this.A0H.A04(true);
        C0DX.A08(-1065413230, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        FriendsSubTabTag friendsSubTabTag = this.A0L;
        if (friendsSubTabTag != null) {
            bundle.putParcelable("friends_selected_tab", friendsSubTabTag);
        }
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        C4MP c4mp = (C4MP) this.A1O.get();
        FbUserSession fbUserSession = this.A03;
        Preconditions.checkNotNull(fbUserSession);
        C0X0 childFragmentManager = this.mHost != null ? this.mChildFragmentManager : getChildFragmentManager();
        ImmutableList immutableList = this.A0X;
        C30212EDh c30212EDh = this.A1U;
        AbstractC272018e.A0F(c4mp);
        try {
            EEB eeb = new EEB(childFragmentManager, fbUserSession, c30212EDh, immutableList);
            AbstractC272018e.A0D();
            this.A0c = eeb;
            Preconditions.checkNotNull(this.A02);
            this.A02.A0T(this.A0c);
            this.A02.A0N(2);
            this.A02.A0U(this.A1H);
            this.A04 = AbstractC44921yC.A00(view);
            C32789Fbq c32789Fbq = this.A0U;
            if (c32789Fbq != null) {
                C24750yX.A0G(view, 0);
                c32789Fbq.A05.A05(view, c32789Fbq.A04);
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    C0X0 c0x0BH4 = activity.BH4();
                    String strA00 = ECE.A00(321);
                    if (c0x0BH4.A0a(strA00) != null) {
                        EW2 ew2 = (EW2) getActivity().BH4().A0a(strA00);
                        C32789Fbq c32789Fbq2 = this.A0U;
                        C24750yX.A0G(c32789Fbq2, 0);
                        ew2.A02 = c32789Fbq2;
                    }
                }
            }
            CVR cvr = this.A0R;
            if (cvr != null) {
                C24750yX.A0G(view, 0);
                cvr.A06.A05(view, cvr.A05);
            }
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle bundle) {
        int iA02 = C0DX.A02(-1616223115);
        super.onViewStateRestored(bundle);
        int iIndexOf = this.A0X.indexOf(this.A0L);
        this.A0c.A02[iIndexOf] = true;
        A07(this, iIndexOf);
        C0DX.A08(-1987168525, iA02);
    }
}

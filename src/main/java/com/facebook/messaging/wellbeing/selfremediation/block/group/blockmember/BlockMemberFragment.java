package com.facebook.messaging.wellbeing.selfremediation.block.group.blockmember;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.block.plugins.core.graphqlthreadmemberdata.CommunityBlockThreadMemberGraphQLDataSource;
import com.facebook.messaging.communitymessaging.block.plugins.core.groupmemberdata.CommunityGroupMemberDataProviderImplementation;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.core.groupmemberdata.ThreadSummaryGroupMemberDataProviderImplementation;
import com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.concurrent.atomic.AtomicInteger;
import p000X.AbstractC22351AkC;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22361AkM;
import p000X.AbstractC26594CgJ;
import p000X.AbstractC56223RyW;
import p000X.AbstractC89334Eq;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.BTQ;
import p000X.C0CT;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C1Dq;
import p000X.C1Y5;
import p000X.C1YE;
import p000X.C22732Aqe;
import p000X.C23116AxS;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29105DnE;
import p000X.C29961E3c;
import p000X.C29971E3m;
import p000X.C2BR;
import p000X.C2M9;
import p000X.C30379EKm;
import p000X.C32851FdL;
import p000X.C33690Fts;
import p000X.C34138G8p;
import p000X.C34149G9k;
import p000X.C34404GPt;
import p000X.C34424GQq;
import p000X.C35088GkO;
import p000X.C37556Hsp;
import p000X.C43993Koo;
import p000X.C4EB;
import p000X.C93774aF;
import p000X.CL8;
import p000X.CVF;
import p000X.DGL;
import p000X.E9N;
import p000X.ECG;
import p000X.ECH;
import p000X.ECX;
import p000X.ECa;
import p000X.EGR;
import p000X.FNA;
import p000X.Fz0;
import p000X.GLG;
import p000X.HKN;
import p000X.HL9;
import p000X.HPU;
import p000X.HTL;
import p000X.HUD;
import p000X.InterfaceC30151EAl;
import p000X.InterfaceC36323HNy;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class BlockMemberFragment extends SlidingSheetFullScreenDialogFragment implements InterfaceC36323HNy {
    public AbstractC89334Eq A00;
    public FbUserSession A01;
    public LithoView A02;
    public ThreadKey A03;
    public HPU A04;
    public Fz0 A05;
    public C32851FdL A06;
    public MigColorScheme A07;
    public InterfaceC30151EAl A08;
    public FNA A09 = FNA.A0h;
    public final C273418w A0A = C273318u.A02(this, 99573);
    public final C273418w A0B = C273518x.A00(101072);

    public static final int A06(BlockMemberFragment blockMemberFragment) {
        if (blockMemberFragment.A09 == FNA.A0H && ((GLG) C273418w.A0D(blockMemberFragment.A0B)).A03()) {
            return 2132023276;
        }
        ThreadKey threadKey = blockMemberFragment.A03;
        return (threadKey == null || !threadKey.A17()) ? 2132023277 : 2132023275;
    }

    public static final void A08(BlockMemberFragment blockMemberFragment, User user) {
        String str;
        C0X0 c0x0 = blockMemberFragment.mFragmentManager;
        if (c0x0 == null) {
            throw AnonymousClass001.A0O();
        }
        if (blockMemberFragment.A03 == null) {
            throw AnonymousClass001.A0O();
        }
        C34424GQq c34424GQq = (C34424GQq) C273418w.A0D(blockMemberFragment.A0A);
        FbUserSession fbUserSession = blockMemberFragment.A01;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            C32851FdL c32851FdL = blockMemberFragment.A06;
            if (c32851FdL != null) {
                ThreadSummary threadSummaryA00 = c32851FdL.A00();
                FNA fna = FNA.A0E;
                HPU hpu = blockMemberFragment.A04;
                C2BR c2br = (C2BR) AbstractC93744aC.A0f(c34424GQq.A01, 66826);
                Context context = c34424GQq.A00;
                UserKey userKey = user.A0n;
                C24750yX.A0C(userKey);
                c2br.A00(context, fbUserSession, userKey).A02(new C35088GkO(c0x0, fbUserSession, threadSummaryA00, hpu, fna, c34424GQq, user));
                return;
            }
            str = "membersDataProvider";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment
    public boolean A1R() {
        Fz0 fz0 = this.A05;
        if (fz0 == null) {
            return false;
        }
        fz0.A00.A0A.A00();
        return false;
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        C24750yX.A0G(interfaceC30151EAl, 0);
        this.A08 = interfaceC30151EAl;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x02a1 A[Catch: all -> 0x0309, TryCatch #2 {all -> 0x0309, blocks: (B:25:0x00ca, B:27:0x00d0, B:54:0x0267, B:66:0x029b, B:68:0x02a1, B:70:0x02b2, B:71:0x02b9, B:73:0x02bf, B:76:0x02d1, B:78:0x02d7, B:63:0x0282, B:64:0x0285, B:29:0x014c, B:31:0x0152, B:32:0x015b, B:34:0x0161, B:28:0x00d8, B:46:0x0200, B:61:0x0280, B:36:0x0192, B:38:0x01b6, B:40:0x01bc, B:42:0x01c2, B:44:0x01c8, B:45:0x01f2, B:55:0x026b, B:59:0x027e, B:47:0x0204, B:49:0x0240, B:51:0x024e, B:53:0x0263, B:56:0x0272, B:58:0x027a, B:35:0x0169), top: B:100:0x00ca, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02b9 A[Catch: all -> 0x0309, TryCatch #2 {all -> 0x0309, blocks: (B:25:0x00ca, B:27:0x00d0, B:54:0x0267, B:66:0x029b, B:68:0x02a1, B:70:0x02b2, B:71:0x02b9, B:73:0x02bf, B:76:0x02d1, B:78:0x02d7, B:63:0x0282, B:64:0x0285, B:29:0x014c, B:31:0x0152, B:32:0x015b, B:34:0x0161, B:28:0x00d8, B:46:0x0200, B:61:0x0280, B:36:0x0192, B:38:0x01b6, B:40:0x01bc, B:42:0x01c2, B:44:0x01c8, B:45:0x01f2, B:55:0x026b, B:59:0x027e, B:47:0x0204, B:49:0x0240, B:51:0x024e, B:53:0x0263, B:56:0x0272, B:58:0x027a, B:35:0x0169), top: B:100:0x00ca, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x02f2  */
    @Override // com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment, com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        Integer num;
        HUD hud;
        LiveData liveDataDistinctUntilChanged;
        C34404GPt c34404GPt;
        boolean z;
        long j;
        LiveData liveData;
        int iA02 = C0DX.A02(-1709450283);
        super.onCreate(bundle);
        this.A01 = C18P.A0L(this);
        this.A07 = AbstractC22361AkM.A0V(this);
        Parcelable parcelable = requireArguments().getParcelable("group_thread_key");
        if (parcelable != null) {
            this.A03 = (ThreadKey) parcelable;
            String string = requireArguments().getString("select_user_action");
            if (string != null) {
                if (string.equals("BLOCK_ONLY")) {
                    num = C0RG.A00;
                } else {
                    if (!string.equals(AbstractC56223RyW.A00(54))) {
                        throw AnonymousClass001.A0L(string);
                    }
                    num = C0RG.A01;
                }
                String string2 = requireArguments().getString("entrypoint");
                this.A09 = string2 != null ? FNA.valueOf(string2) : this.A09;
                Context contextRequireContext = requireContext();
                ThreadKey threadKey = this.A03;
                if (threadKey == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C34138G8p c34138G8p = new C34138G8p(this);
                C34149G9k c34149G9k = new C34149G9k(this, num);
                FNA fna = this.A09;
                Parcelable parcelable2 = requireArguments().getParcelable("block_member_data_override");
                if (parcelable2 != null) {
                    FbUserSession fbUserSession = this.A01;
                    C37556Hsp c37556Hsp = null;
                    if (fbUserSession == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    C33690Fts c33690Fts = (C33690Fts) C1Y5.A00("com_facebook_messaging_wellbeing_selfremediation_block_plugins_interfaces_blockmemberlistdata_BlockGroupMembersDataProviderInterfaceSpec", "All", new Object[]{contextRequireContext, threadKey, c34138G8p, c34149G9k, fna, parcelable2, fbUserSession});
                    C32851FdL c32851FdL = new C32851FdL();
                    c32851FdL.A00 = c33690Fts;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A06 = c32851FdL;
                    C34404GPt c34404GPt2 = c33690Fts.A00;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = c34404GPt2.A06;
                    c1ye.A05("messaging.wellbeing.selfremediation.block.blockmemberlistdata.BlockGroupMembersDataProviderInterfaceSpec", "observe");
                    try {
                        try {
                            try {
                                if (C34404GPt.A00(c34404GPt2)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.communitymessaging.block.core.graphqlthreadmemberdata.CommunityBlockThreadMemberGraphQLDataSource", "observe");
                                    CommunityBlockThreadMemberGraphQLDataSource communityBlockThreadMemberGraphQLDataSource = c34404GPt2.A03;
                                    LiveData liveDataA00 = AbstractC26594CgJ.A00(communityBlockThreadMemberGraphQLDataSource.A00, communityBlockThreadMemberGraphQLDataSource.A01, ECH.A0p(communityBlockThreadMemberGraphQLDataSource.A07), new C29105DnE(communityBlockThreadMemberGraphQLDataSource, C18N.A0B(C1CO.A08(), 36603450758404941L), 7), HKN.A00);
                                    ECX ecx = new ECX(1);
                                    MediatorLiveData mediatorLiveData = new MediatorLiveData();
                                    mediatorLiveData.addSource(liveDataA00, new DGL(new C43993Koo(12, mediatorLiveData, ecx), 0));
                                    ECG.A1C(this, Transformations.distinctUntilChanged(Transformations.map(mediatorLiveData, new C29961E3c(communityBlockThreadMemberGraphQLDataSource, 8))), new C29961E3c(communityBlockThreadMemberGraphQLDataSource, 9), 6);
                                    LiveData liveDataAU7 = ((E9N) C273418w.A0D(communityBlockThreadMemberGraphQLDataSource.A08)).AU7(communityBlockThreadMemberGraphQLDataSource.A09);
                                    hud = new HUD(new C29961E3c(communityBlockThreadMemberGraphQLDataSource, 10), 6);
                                    liveData = liveDataAU7;
                                } else {
                                    if (!C34404GPt.A01(c34404GPt2)) {
                                        if (C34404GPt.A02(c34404GPt2)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.wellbeing.selfremediation.block.core.groupmemberdata.ThreadSummaryGroupMemberDataProviderImplementation", "observe");
                                            ThreadSummaryGroupMemberDataProviderImplementation threadSummaryGroupMemberDataProviderImplementation = c34404GPt2.A0A;
                                            LiveData liveDataDistinctUntilChanged2 = Transformations.distinctUntilChanged(Transformations.map(((E9N) C273418w.A0D(threadSummaryGroupMemberDataProviderImplementation.A06)).AU7(threadSummaryGroupMemberDataProviderImplementation.A07), HL9.A00));
                                            hud = new HUD(new ECa(threadSummaryGroupMemberDataProviderImplementation, 19), 29);
                                            liveData = liveDataDistinctUntilChanged2;
                                        }
                                        c1ye.A00();
                                        c34404GPt = c32851FdL.A00.A00;
                                        atomicIntegerA15.getAndIncrement();
                                        C1YE c1ye2 = c34404GPt.A06;
                                        String strA00 = AbstractC22351AkC.A00(572);
                                        c1ye2.A05("messaging.wellbeing.selfremediation.block.blockmemberlistdata.BlockGroupMembersDataProviderInterfaceSpec", strA00);
                                        if (!C34404GPt.A00(c34404GPt)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye2.A04("messaging.communitymessaging.block.core.graphqlthreadmemberdata.CommunityBlockThreadMemberGraphQLDataSource", strA00);
                                            z = true;
                                            j = c1ye2.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                            c1ye2.A00();
                                            if (z) {
                                                c37556Hsp = new C37556Hsp(new C30379EKm(c32851FdL, 32));
                                            }
                                        } else if (C34404GPt.A01(c34404GPt)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye2.A04("messaging.communitymessaging.block.core.groupmemberdata.CommunityGroupMemberDataProviderImplementation", strA00);
                                            z = true;
                                            j = c1ye2.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                            c1ye2.A00();
                                            if (z) {
                                            }
                                        } else if (C34404GPt.A02(c34404GPt)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye2.A04("messaging.wellbeing.selfremediation.block.core.groupmemberdata.ThreadSummaryGroupMemberDataProviderImplementation", strA00);
                                            z = false;
                                            j = c1ye2.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, 820237276);
                                            }
                                            c1ye2.A00();
                                            if (z) {
                                            }
                                        }
                                        this.A00 = c37556Hsp;
                                        C0DX.A08(1652248347, iA02);
                                        return;
                                    }
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.communitymessaging.block.core.groupmemberdata.CommunityGroupMemberDataProviderImplementation", "observe");
                                    CommunityGroupMemberDataProviderImplementation communityGroupMemberDataProviderImplementation = c34404GPt2.A04;
                                    CVF cvf = (CVF) C273418w.A0D(communityGroupMemberDataProviderImplementation.A02);
                                    BTQ btq = new BTQ(communityGroupMemberDataProviderImplementation.A06, C24750yX.A07(CL8.A03), 4);
                                    FbUserSession fbUserSession2 = communityGroupMemberDataProviderImplementation.A01;
                                    C24750yX.A0G(fbUserSession2, 1);
                                    ThreadKey threadKey2 = (ThreadKey) btq.A01;
                                    if (threadKey2 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    if (threadKey2.A1L() || threadKey2.A06 == C2M9.A0S) {
                                        MediatorLiveData mediatorLiveData2 = new MediatorLiveData();
                                        cvf.A05 = ((HTL) C273418w.A0D(cvf.A03)).A0N((Context) AbstractC93744aC.A0f(cvf.A01, 66026), fbUserSession2, 0L);
                                        ECG.A1D(((E9N) C273418w.A0D(cvf.A04)).AU7(threadKey2), mediatorLiveData2, new C29961E3c(cvf, 12), 7);
                                        C23116AxS c23116AxS = cvf.A05;
                                        if (c23116AxS != null) {
                                            ECG.A1D(c23116AxS, mediatorLiveData2, new C29971E3m(21, mediatorLiveData2, cvf), 7);
                                            C23116AxS c23116AxS2 = cvf.A05;
                                            if (c23116AxS2 != null) {
                                                c23116AxS2.A03(btq, null, null, CommunityMemberListSource.A0M.value, false);
                                                C23116AxS c23116AxS3 = cvf.A05;
                                                if (c23116AxS3 != null) {
                                                    c23116AxS3.A02();
                                                    liveDataDistinctUntilChanged = mediatorLiveData2;
                                                }
                                            }
                                        }
                                        C24750yX.A0O("memberListResource");
                                        throw C0RU.createAndThrow();
                                    }
                                    if (!threadKey2.A17()) {
                                        throw AnonymousClass001.A0L("Only community channels should reach this point");
                                    }
                                    liveDataDistinctUntilChanged = Transformations.distinctUntilChanged(Transformations.switchMap(Transformations.distinctUntilChanged(Transformations.switchMap(((E9N) C273418w.A0D(cvf.A04)).AU7(threadKey2), new C29961E3c(cvf, 11))), new C22732Aqe(15, btq, cvf, fbUserSession2)));
                                    hud = new HUD(new C29961E3c(communityGroupMemberDataProviderImplementation, 13), 8);
                                    liveData = liveDataDistinctUntilChanged;
                                }
                                liveData.observe(this, hud);
                                C18P.A18(c1ye);
                                c1ye.A00();
                                c34404GPt = c32851FdL.A00.A00;
                                atomicIntegerA15.getAndIncrement();
                                C1YE c1ye22 = c34404GPt.A06;
                                String strA002 = AbstractC22351AkC.A00(572);
                                c1ye22.A05("messaging.wellbeing.selfremediation.block.blockmemberlistdata.BlockGroupMembersDataProviderInterfaceSpec", strA002);
                                if (!C34404GPt.A00(c34404GPt)) {
                                }
                                this.A00 = c37556Hsp;
                                C0DX.A08(1652248347, iA02);
                                return;
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A18(c1ye);
                            throw th;
                        }
                    } finally {
                        c1ye.A00();
                    }
                }
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = 137673770;
            } else {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = 1943391198;
            }
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 1093431083;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Window window;
        int iA02 = C0DX.A02(-194598832);
        LithoView lithoViewA0E = ECH.A0E(this);
        this.A02 = lithoViewA0E;
        MigColorScheme migColorScheme = this.A07;
        if (migColorScheme != null) {
            C18P.A11(lithoViewA0E, migColorScheme);
            lithoViewA0E.setId(R.id._name_removed__res_0x7f0b0264);
            C271918d c271918dA00 = C271918d.A00(49152);
            Dialog dialog = this.mDialog;
            if (dialog == null) {
                if (A1N()) {
                    window = A1J().getWindow();
                }
                C0DX.A08(1727147682, iA02);
                return lithoViewA0E;
            }
            window = dialog.getWindow();
            if (window != null) {
                C93774aF c93774aF = (C93774aF) c271918dA00.get();
                MigColorScheme migColorScheme2 = this.A07;
                if (migColorScheme2 != null) {
                    c93774aF.A02(window, migColorScheme2);
                }
            }
            C0DX.A08(1727147682, iA02);
            return lithoViewA0E;
        }
        AbstractC22352AkD.A15();
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(394401405);
        super.onDestroyView();
        this.A02 = null;
        C32851FdL c32851FdL = this.A06;
        if (c32851FdL == null) {
            C24750yX.A0O("membersDataProvider");
            throw C0RU.createAndThrow();
        }
        C34404GPt c34404GPt = c32851FdL.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c34404GPt.A06;
        c1ye.A05("messaging.wellbeing.selfremediation.block.blockmemberlistdata.BlockGroupMembersDataProviderInterfaceSpec", "onViewDestroyed");
        try {
            if (C34404GPt.A00(c34404GPt)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.block.core.graphqlthreadmemberdata.CommunityBlockThreadMemberGraphQLDataSource", "onViewDestroyed");
            } else {
                if (!C34404GPt.A01(c34404GPt)) {
                    if (C34404GPt.A02(c34404GPt)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.wellbeing.selfremediation.block.core.groupmemberdata.ThreadSummaryGroupMemberDataProviderImplementation", "onViewDestroyed");
                        try {
                            try {
                                C4EB c4eb = c34404GPt.A0A.A02;
                                if (c4eb != null) {
                                    c4eb.DGl();
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A18(c1ye);
                            throw th;
                        }
                    }
                    c1ye.A00();
                    C0DX.A08(-2080212027, iA02);
                }
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.block.core.groupmemberdata.CommunityGroupMemberDataProviderImplementation", "onViewDestroyed");
            }
            C18P.A18(c1ye);
            c1ye.A00();
            C0DX.A08(-2080212027, iA02);
        } catch (Throwable th2) {
            c1ye.A00();
            throw th2;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(877333926);
        super.onResume();
        C32851FdL c32851FdL = this.A06;
        if (c32851FdL == null) {
            C24750yX.A0O("membersDataProvider");
            throw C0RU.createAndThrow();
        }
        C34404GPt c34404GPt = c32851FdL.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c34404GPt.A06;
        c1ye.A05("messaging.wellbeing.selfremediation.block.blockmemberlistdata.BlockGroupMembersDataProviderInterfaceSpec", "onResume");
        try {
            if (C34404GPt.A00(c34404GPt)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.block.core.graphqlthreadmemberdata.CommunityBlockThreadMemberGraphQLDataSource", "onResume");
            } else {
                if (!C34404GPt.A01(c34404GPt)) {
                    if (C34404GPt.A02(c34404GPt)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.wellbeing.selfremediation.block.core.groupmemberdata.ThreadSummaryGroupMemberDataProviderImplementation", "onResume");
                        try {
                            try {
                                ThreadSummaryGroupMemberDataProviderImplementation threadSummaryGroupMemberDataProviderImplementation = c34404GPt.A0A;
                                ThreadSummaryGroupMemberDataProviderImplementation.A00(threadSummaryGroupMemberDataProviderImplementation);
                                C4EB c4ebA0N = threadSummaryGroupMemberDataProviderImplementation.A02;
                                if (c4ebA0N == null) {
                                    c4ebA0N = AbstractC93734aB.A0N(C1Dq.A00(C273418w.A0D(threadSummaryGroupMemberDataProviderImplementation.A05)), new EGR(threadSummaryGroupMemberDataProviderImplementation, 16), "com.facebook.orca.users.ACTION_USERS_UPDATED");
                                    threadSummaryGroupMemberDataProviderImplementation.A02 = c4ebA0N;
                                }
                                c4ebA0N.Cm1();
                            } catch (Exception e) {
                                throw e;
                            }
                        } catch (Throwable th) {
                            C18P.A18(c1ye);
                            throw th;
                        }
                    }
                    c1ye.A00();
                    C0DX.A08(-1362938709, iA02);
                }
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.block.core.groupmemberdata.CommunityGroupMemberDataProviderImplementation", "onResume");
            }
            C18P.A18(c1ye);
            c1ye.A00();
            C0DX.A08(-1362938709, iA02);
        } catch (Throwable th2) {
            c1ye.A00();
            throw th2;
        }
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        InterfaceC30151EAl interfaceC30151EAl = this.A08;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.Cr9(A06(this));
            interfaceC30151EAl.D4c(false);
        }
    }
}

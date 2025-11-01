package com.facebook.messaging.wellbeing.selfremediation.block.user.bottomsheet;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.integrity.frx.upsellafterblock.UpsellAfterBlockBottomSheetFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.wellbeing.selfremediation.block.user.bottomsheet.data.BlockBottomSheetFragmentParams;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22356AkH;
import p000X.AbstractC26051CPu;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC34394GLv;
import p000X.AbstractC45281yp;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.BT9;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C135286Vy;
import p000X.C186188pa;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C1GB;
import p000X.C22951AuO;
import p000X.C22961AuY;
import p000X.C24435Bfk;
import p000X.C24436Bfl;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C2MA;
import p000X.C2TH;
import p000X.C32718Fa3;
import p000X.C34152G9p;
import p000X.C34217GDa;
import p000X.C34408GPy;
import p000X.C35177Glr;
import p000X.C36251HLb;
import p000X.C41681s6;
import p000X.C5S5;
import p000X.C93814aK;
import p000X.E9X;
import p000X.ECG;
import p000X.EnumC32502FMu;
import p000X.EnumC32520FNw;
import p000X.F7Z;
import p000X.F7h;
import p000X.FNA;
import p000X.FOX;
import p000X.G1N;
import p000X.GvQ;
import p000X.GvU;
import p000X.InterfaceC36385HQk;
import p000X.ViewOnClickListenerC34509Gah;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class BlockUserBottomSheetFragment extends MigBottomSheetDialogFragment {
    public InterfaceC36385HQk A00;
    public boolean A01;
    public C93814aK A02;
    public C34408GPy A03;
    public BlockBottomSheetFragmentParams A04;
    public boolean A05;
    public final C273418w A06 = C273318u.A00(148070);
    public final C273418w A07 = C273318u.A00(65538);

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z
    public void A0z() {
        super.A0z();
        InterfaceC36385HQk interfaceC36385HQk = this.A00;
        if (interfaceC36385HQk != null) {
            interfaceC36385HQk.onDismiss();
        }
        this.A05 = true;
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment
    public AbstractC26051CPu A1S() {
        C34408GPy c34408GPy = this.A03;
        if (c34408GPy != null) {
            return c34408GPy.A0V ? new C22961AuY(90) : new C22951AuO(100);
        }
        AbstractC165607oQ.A1C();
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment
    public C1GB A1c(C41681s6 c41681s6) {
        ThreadKey threadKey;
        C24435Bfk c24435Bfk;
        C34408GPy c34408GPy = this.A03;
        if (c34408GPy == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        MigColorScheme migColorSchemeA1U = A1U();
        C24750yX.A0G(migColorSchemeA1U, 0);
        boolean z = c34408GPy.A0V;
        FbUserSession fbUserSession = c34408GPy.A03;
        User user = c34408GPy.A0S;
        boolean zA1W = C18O.A1W(user.A02(), C2MA.NOT_BLOCKED);
        BlockUserBottomSheetFragment blockUserBottomSheetFragment = c34408GPy.A0M;
        boolean z2 = blockUserBottomSheetFragment != null ? blockUserBottomSheetFragment.A01 : false;
        ViewOnClickListenerC34509Gah viewOnClickListenerC34509GahA00 = ViewOnClickListenerC34509Gah.A00(c34408GPy, 16);
        ViewOnClickListenerC34509Gah viewOnClickListenerC34509GahA002 = ViewOnClickListenerC34509Gah.A00(c34408GPy, 17);
        ViewOnClickListenerC34509Gah viewOnClickListenerC34509GahA003 = ViewOnClickListenerC34509Gah.A00(c34408GPy, 18);
        ThreadSummary threadSummary = c34408GPy.A0I;
        BT9 bt9 = new BT9(viewOnClickListenerC34509GahA00, viewOnClickListenerC34509GahA002, viewOnClickListenerC34509GahA003, threadSummary, user, zA1W, z2);
        if (z) {
            if (((C34152G9p) C273418w.A0D(c34408GPy.A0D)).A00(c34408GPy.A0I, c34408GPy.A0S) && !C5S5.A00(c34408GPy.A0S)) {
                z = true;
            }
            C24750yX.A0G(fbUserSession, 1);
            C24436Bfl c24436Bfl = new C24436Bfl();
            c24436Bfl.A00 = fbUserSession;
            c24436Bfl.A02 = migColorSchemeA1U;
            c24436Bfl.A01 = bt9;
            c24436Bfl.A03 = z;
            c24435Bfk = c24436Bfl;
        } else {
            Boolean boolValueOf = Boolean.valueOf(((threadSummary == null || (threadKey = threadSummary.A0i) == null || !threadKey.A1O()) && user.A1R == null) ? false : true);
            C24750yX.A0G(fbUserSession, 1);
            C24435Bfk c24435Bfk2 = new C24435Bfk();
            c24435Bfk2.A00 = fbUserSession;
            c24435Bfk2.A02 = migColorSchemeA1U;
            c24435Bfk2.A01 = bt9;
            c24435Bfk2.A03 = boolValueOf;
            c24435Bfk = c24435Bfk2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24435Bfk;
    }

    @NeverInline
    public void A1e() {
        LithoView lithoViewA1d = A1d();
        C41681s6 c41681s6 = A1d().A0A;
        C24750yX.A0C(c41681s6);
        lithoViewA1d.A11(A1c(c41681s6));
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        if (fragment instanceof UpsellAfterBlockBottomSheetFragment) {
            UpsellAfterBlockBottomSheetFragment upsellAfterBlockBottomSheetFragment = (UpsellAfterBlockBottomSheetFragment) fragment;
            C34408GPy c34408GPy = this.A03;
            if (c34408GPy == null) {
                AbstractC165607oQ.A1C();
                throw C0RU.createAndThrow();
            }
            E9X e9x = c34408GPy.A0H;
            C24750yX.A0G(e9x, 0);
            upsellAfterBlockBottomSheetFragment.A00 = e9x;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x004a  */
    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        Parcelable parcelable;
        IllegalStateException illegalStateExceptionA0P;
        int i;
        BlockBottomSheetFragmentParams blockBottomSheetFragmentParams;
        C36251HLb c36251HLb;
        String str;
        String str2;
        ThreadKey threadKey;
        int iA02 = C0DX.A02(-401694270);
        super.onCreate(bundle);
        if (bundle == null) {
            parcelable = requireArguments().getParcelable("BLOCK_USER_PARAMS");
            if (parcelable == null) {
                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                i = -159186856;
                C0DX.A08(i, iA02);
                throw illegalStateExceptionA0P;
            }
            this.A04 = (BlockBottomSheetFragmentParams) parcelable;
            C273418w.A0G(this.A06);
            Context contextRequireContext = requireContext();
            blockBottomSheetFragmentParams = this.A04;
            if (blockBottomSheetFragmentParams == null) {
            }
            throw C0RU.createAndThrow();
        }
        parcelable = bundle.getParcelable("BLOCK_USER_PARAMS");
        if (parcelable == null) {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 2037778545;
            C0DX.A08(i, iA02);
            throw illegalStateExceptionA0P;
        }
        this.A04 = (BlockBottomSheetFragmentParams) parcelable;
        C273418w.A0G(this.A06);
        Context contextRequireContext2 = requireContext();
        blockBottomSheetFragmentParams = this.A04;
        if (blockBottomSheetFragmentParams == null) {
            FNA fna = blockBottomSheetFragmentParams.A02;
            User user = blockBottomSheetFragmentParams.A04;
            C0X0 parentFragmentManager = getParentFragmentManager();
            BlockBottomSheetFragmentParams blockBottomSheetFragmentParams2 = this.A04;
            if (blockBottomSheetFragmentParams2 != null) {
                ThreadSummary threadSummary = blockBottomSheetFragmentParams2.A01;
                EnumC32502FMu enumC32502FMu = blockBottomSheetFragmentParams2.A03;
                EnumC32520FNw enumC32520FNw = blockBottomSheetFragmentParams2.A00;
                InterfaceC36385HQk interfaceC36385HQk = this.A00;
                FbUserSession fbUserSession = this.fbUserSession;
                C24750yX.A0J(fna, user);
                C24750yX.A0G(fbUserSession, 9);
                C34408GPy c34408GPy = new C34408GPy();
                c34408GPy.A00 = contextRequireContext2;
                c34408GPy.A0J = fna;
                c34408GPy.A0S = user;
                c34408GPy.A01 = parentFragmentManager;
                c34408GPy.A0I = threadSummary;
                c34408GPy.A0K = enumC32502FMu;
                c34408GPy.A02 = enumC32520FNw;
                c34408GPy.A0P = interfaceC36385HQk;
                c34408GPy.A03 = fbUserSession;
                c34408GPy.A0T = C0RG.A0Y;
                c34408GPy.A0R = new F7Z(c34408GPy);
                c34408GPy.A07 = AbstractC29061Hl.A00(contextRequireContext2, fbUserSession, 98581);
                c34408GPy.A0A = AbstractC29061Hl.A00(contextRequireContext2, fbUserSession, 82105);
                c34408GPy.A06 = C273318u.A01(contextRequireContext2, 99151);
                c34408GPy.A0B = AbstractC29061Hl.A00(contextRequireContext2, fbUserSession, 16751);
                c34408GPy.A09 = AbstractC29061Hl.A00(contextRequireContext2, fbUserSession, 16585);
                c34408GPy.A0F = ECG.A0O(contextRequireContext2);
                c34408GPy.A04 = AbstractC93734aB.A0W();
                c34408GPy.A0C = C273318u.A01(contextRequireContext2, 100041);
                c34408GPy.A05 = C273318u.A01(contextRequireContext2, 100606);
                c34408GPy.A0D = C273318u.A01(contextRequireContext2, 98352);
                C273418w.A0G(C273318u.A01(contextRequireContext2, 147812));
                C34217GDa c34217GDa = new C34217GDa();
                c34217GDa.A00 = contextRequireContext2;
                c34217GDa.A01 = parentFragmentManager;
                c34217GDa.A05 = null;
                c34217GDa.A02 = (C135286Vy) AbstractC272018e.A07(contextRequireContext2, 83189);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c34408GPy.A0G = c34217GDa;
                c34408GPy.A08 = C273318u.A01(contextRequireContext2, 66261);
                c34408GPy.A0E = C273318u.A01(contextRequireContext2, 100608);
                c34408GPy.A0N = new GvQ();
                c34408GPy.A0O = new GvU();
                c34408GPy.A0H = new C35177Glr(c34408GPy);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A03 = c34408GPy;
                String str3 = "presenter";
                ThreadSummary threadSummary2 = c34408GPy.A0I;
                if (threadSummary2 != null) {
                    c34408GPy.A0G.A04 = threadSummary2;
                }
                C273418w.A0G(c34408GPy.A06);
                Context context = c34408GPy.A00;
                FbUserSession fbUserSession2 = c34408GPy.A03;
                int iA04 = AbstractC93754aD.A04(context, fbUserSession2, 1);
                C32718Fa3 c32718Fa3 = new C32718Fa3();
                c32718Fa3.A00 = context;
                c32718Fa3.A01 = fbUserSession2;
                C273418w c273418wA00 = AbstractC29061Hl.A00(context, fbUserSession2, 16585);
                MailboxFeature mailboxFeature = MailboxFeature.$redex_init_class;
                c32718Fa3.A02 = new F7h(AbstractC22356AkH.A0Z(c273418wA00));
                c32718Fa3.A03 = AbstractC22354AkF.A0J();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c34408GPy.A0L = c32718Fa3;
                c34408GPy.A0U = C18O.A0e();
                User user2 = c34408GPy.A0S;
                int iOrdinal = user2.A02().ordinal();
                int i2 = 2;
                if (iOrdinal != iA04) {
                    if (iOrdinal != 1) {
                        c36251HLb = new C36251HLb(c34408GPy, AbstractC34394GLv.A01(user2) ? 3 : 4);
                    }
                    str = c34408GPy.A0U;
                    if (str != null) {
                        str2 = "requestId";
                    } else {
                        ThreadSummary threadSummary3 = c34408GPy.A0I;
                        ThreadKey threadKeyA02 = null;
                        if (ThreadKey.A0Y(threadSummary3 != null ? threadSummary3.A0i : null)) {
                            threadKeyA02 = ThreadKey.A02(1L);
                        } else if (threadSummary3 != null) {
                            threadKeyA02 = threadSummary3.A0i;
                        }
                        Long lA0c = C18O.A0c(C34408GPy.A00(c34408GPy));
                        FOX foxA01 = c34408GPy.A0J.A01();
                        EnumC32502FMu enumC32502FMu2 = c34408GPy.A0K;
                        c36251HLb.invoke(str, threadKeyA02, lA0c, foxA01, enumC32502FMu2 != null ? enumC32502FMu2.A00() : null, c34408GPy.A02, C2TH.A01(c34408GPy.A0I));
                        C273418w.A0G(c34408GPy.A0C);
                        G1N g1n = new G1N();
                        g1n.A00 = fbUserSession2;
                        g1n.A01 = C18N.A0L();
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c34408GPy.A0Q = g1n;
                        str2 = "nuxEligibilityChecker";
                        User user3 = c34408GPy.A0S;
                        C24750yX.A0G(user3, 0);
                        boolean z = false;
                        int iAtr = C273418w.A0B(g1n.A01).Atr(G1N.A00(g1n), 0);
                        if (user3.A02() != C2MA.FULLY_BLOCKED && !AbstractC34394GLv.A01(user3) && ((threadSummary2 == null || (threadKey = threadSummary2.A0i) == null || !threadKey.A1O()) && user3.A1R == null && iAtr < 3)) {
                            if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36317470360941120L)) {
                                z = true;
                            }
                        }
                        c34408GPy.A0V = z;
                        if (z) {
                            G1N g1n2 = c34408GPy.A0Q;
                            if (g1n2 != null) {
                                C18O.A1H(C273418w.A0A(g1n2.A01), G1N.A00(g1n2), C273418w.A0B(g1n2.A01).Atr(G1N.A00(g1n2), 0));
                                C34408GPy.A01(c34408GPy, 4);
                            }
                        }
                        C34408GPy c34408GPy2 = this.A03;
                        if (c34408GPy2 != null) {
                            c34408GPy2.A0M = this;
                            C93814aK c93814aKA00 = ((C186188pa) C273418w.A0D(this.A07)).A00(getActivity());
                            this.A02 = c93814aKA00;
                            str3 = "viewOrientationLockHelper";
                            c93814aKA00.A05(1);
                            C93814aK c93814aK = this.A02;
                            if (c93814aK != null) {
                                c93814aK.A02();
                                C0DX.A08(-33905272, iA02);
                                return;
                            }
                        }
                        C24750yX.A0O(str3);
                    }
                    C24750yX.A0O(str2);
                } else {
                    i2 = 1;
                }
                c36251HLb = new C36251HLb(c34408GPy, i2);
                str = c34408GPy.A0U;
                if (str != null) {
                }
                C24750yX.A0O(str2);
            } else {
                C24750yX.A0O("blockBottomSheetFragmentParams");
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        String str;
        int iA02 = C0DX.A02(1700335098);
        super.onDestroyView();
        C34408GPy c34408GPy = this.A03;
        if (c34408GPy == null) {
            str = "presenter";
        } else {
            c34408GPy.A0M = null;
            C93814aK c93814aK = this.A02;
            if (c93814aK != null) {
                c93814aK.A05(-1);
                if (!this.A05) {
                    A0z();
                }
                C0DX.A08(619809837, iA02);
                return;
            }
            str = "viewOrientationLockHelper";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1977043280);
        super.onPause();
        C34408GPy c34408GPy = this.A03;
        if (c34408GPy == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        AbstractC45281yp.A01(c34408GPy.A0R, AbstractC22356AkH.A0Z(c34408GPy.A09));
        C0DX.A08(1273395715, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-846961949);
        super.onResume();
        C34408GPy c34408GPy = this.A03;
        if (c34408GPy == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        AbstractC45281yp.A00(c34408GPy.A0R, AbstractC22356AkH.A0Z(c34408GPy.A09));
        C0DX.A08(1995075563, iA02);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        BlockBottomSheetFragmentParams blockBottomSheetFragmentParams = this.A04;
        if (blockBottomSheetFragmentParams == null) {
            C24750yX.A0O("blockBottomSheetFragmentParams");
            throw C0RU.createAndThrow();
        }
        bundle.putParcelable("BLOCK_USER_PARAMS", blockBottomSheetFragmentParams);
    }
}

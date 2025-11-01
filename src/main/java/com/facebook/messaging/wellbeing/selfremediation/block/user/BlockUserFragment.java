package com.facebook.messaging.wellbeing.selfremediation.block.user;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.integrity.frx.upsellafterblock.UpsellAfterBlockBottomSheetFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.quicklog.reliability.UserFlowConfig;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C135286Vy;
import p000X.C18M;
import p000X.C18N;
import p000X.C18P;
import p000X.C1Dq;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27760D2v;
import p000X.C29706Dwz;
import p000X.C30379EKm;
import p000X.C32232F6l;
import p000X.C32233F6m;
import p000X.C34217GDa;
import p000X.C34447GSv;
import p000X.C34853GgU;
import p000X.C35176Glq;
import p000X.C37741k8;
import p000X.C476427v;
import p000X.C49Y;
import p000X.C4DX;
import p000X.C4EB;
import p000X.C93774aF;
import p000X.DialogInterfaceC37358Hog;
import p000X.E9X;
import p000X.ECG;
import p000X.ECH;
import p000X.ECN;
import p000X.EGR;
import p000X.EnumC32502FMu;
import p000X.EnumC32520FNw;
import p000X.FNA;
import p000X.FOX;
import p000X.Fz3;
import p000X.Fz4;
import p000X.GDP;
import p000X.GLE;
import p000X.GQZ;
import p000X.GR6;
import p000X.GTD;
import p000X.HO9;
import p000X.HPU;
import p000X.InterfaceC30151EAl;
import p000X.InterfaceC36323HNy;
import p000X.InterfaceC36351HPc;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class BlockUserFragment extends SlidingSheetFullScreenDialogFragment implements InterfaceC36323HNy {
    public FbUserSession A00;
    public LithoView A01;
    public C34217GDa A02;
    public GQZ A03;
    public ThreadSummary A04;
    public InterfaceC30151EAl A05;
    public HPU A06;
    public InterfaceC36351HPc A08;
    public HO9 A09;
    public GTD A0A;
    public MigColorScheme A0B;
    public final C273418w A0D = C273318u.A00(99572);
    public final C273418w A0C = C273318u.A00(147810);
    public final C273418w A0G = AbstractC22354AkF.A0B();
    public final C273418w A0F = C273318u.A00(147812);
    public final C273418w A0E = ECG.A0J();
    public FNA A07 = FNA.A0h;
    public final E9X A0H = new C35176Glq(this);

    @Override // p000X.C09Z
    public void A10() {
        DialogInterfaceC37358Hog dialogInterfaceC37358Hog;
        super.A10();
        GQZ gqz = this.A03;
        if (gqz == null || (dialogInterfaceC37358Hog = gqz.A00) == null) {
            return;
        }
        dialogInterfaceC37358Hog.dismiss();
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A05 = interfaceC30151EAl;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        if (fragment instanceof UpsellAfterBlockBottomSheetFragment) {
            E9X e9x = this.A0H;
            C24750yX.A0G(e9x, 0);
            ((UpsellAfterBlockBottomSheetFragment) fragment).A00 = e9x;
        }
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetFullScreenDialogFragment, com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(54183436);
        super.onCreate(bundle);
        BlockUserPersistingState blockUserPersistingState = (bundle == null && (bundle = this.mArguments) == null) ? null : (BlockUserPersistingState) bundle.getParcelable("saved_presenter_state");
        this.A00 = C18P.A0L(this);
        MigColorScheme migColorSchemeA0V = (MigColorScheme) requireArguments().getParcelable("color_scheme");
        if (migColorSchemeA0V == null) {
            migColorSchemeA0V = AbstractC22361AkM.A0V(this);
        }
        this.A0B = migColorSchemeA0V;
        C273418w.A0G(this.A0D);
        MigColorScheme migColorScheme = this.A0B;
        if (migColorScheme != null) {
            FbUserSession fbUserSession = this.A00;
            String str = "fbUserSession";
            if (fbUserSession != null) {
                Context contextRequireContext = requireContext();
                GTD gtd = new GTD();
                gtd.A0P = migColorScheme;
                gtd.A02 = fbUserSession;
                gtd.A00 = contextRequireContext;
                gtd.A0F = AbstractC165607oQ.A0N();
                gtd.A0E = AbstractC165607oQ.A0L();
                gtd.A0B = C273518x.A00(99183);
                gtd.A0L = AbstractC22354AkF.A0B();
                gtd.A06 = C273518x.A00(83156);
                gtd.A0G = ECG.A0J();
                gtd.A05 = (C476427v) C272118f.A01(67668);
                gtd.A0H = C273318u.A01(contextRequireContext, 100607);
                gtd.A0Q = C30379EKm.A00(gtd, 36);
                gtd.A0A = ECG.A0N();
                gtd.A0C = C273318u.A00(98344);
                gtd.A09 = C273318u.A01(contextRequireContext, 67131);
                gtd.A0I = C273318u.A01(contextRequireContext, 101073);
                gtd.A07 = C273318u.A01(contextRequireContext, 100599);
                gtd.A0D = AbstractC29061Hl.A00(contextRequireContext, fbUserSession, 82105);
                gtd.A08 = AbstractC29061Hl.A00(contextRequireContext, fbUserSession, 98581);
                gtd.A0K = AbstractC29061Hl.A00(contextRequireContext, fbUserSession, 65744);
                AbstractC29061Hl.A00(contextRequireContext, fbUserSession, 49244);
                gtd.A0J = ECG.A0O(contextRequireContext);
                gtd.A04 = (C49Y) AbstractC93734aB.A12(contextRequireContext);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A0A = gtd;
                C273418w.A0G(this.A0C);
                MigColorScheme migColorScheme2 = this.A0B;
                if (migColorScheme2 != null) {
                    this.A03 = new GQZ(migColorScheme2);
                    GTD gtd2 = this.A0A;
                    if (gtd2 == null) {
                        str = "blockUserPresenter";
                    } else {
                        if (blockUserPersistingState == null) {
                            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                            C0DX.A08(-565649197, iA02);
                            throw illegalStateExceptionA0O;
                        }
                        gtd2.A0N = blockUserPersistingState;
                        AbstractC272018e.A05(100608);
                        EnumC32520FNw enumC32520FNwA01 = blockUserPersistingState.A00;
                        if (enumC32520FNwA01 == null) {
                            enumC32520FNwA01 = GR6.A01(blockUserPersistingState.A01);
                        }
                        gtd2.A01 = enumC32520FNwA01;
                        C273418w.A0G(this.A0F);
                        Context contextRequireContext2 = requireContext();
                        C0X0 childFragmentManager = getChildFragmentManager();
                        HPU hpu = this.A06;
                        C24750yX.A0G(childFragmentManager, 2);
                        C34217GDa c34217GDa = new C34217GDa();
                        c34217GDa.A00 = contextRequireContext2;
                        c34217GDa.A01 = childFragmentManager;
                        c34217GDa.A05 = hpu;
                        c34217GDa.A02 = (C135286Vy) AbstractC272018e.A07(contextRequireContext2, 83189);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A02 = c34217GDa;
                        this.A07 = blockUserPersistingState.A00();
                        ThreadSummary threadSummary = blockUserPersistingState.A01;
                        this.A04 = threadSummary;
                        if (threadSummary != null) {
                            c34217GDa.A04 = threadSummary;
                        }
                        Context contextA02 = AbstractC22354AkF.A02(this, 67379);
                        FbUserSession fbUserSession2 = this.A00;
                        if (fbUserSession2 != null) {
                            C37741k8 c37741k8 = new C37741k8(fbUserSession2, contextA02);
                            c37741k8.A01.A00(null, "BLOCK_USER").observe(this, new ECN(new C29706Dwz(34, new Fz3(this), c37741k8), 1));
                            C0DX.A08(1376455988, iA02);
                            return;
                        }
                    }
                }
                C24750yX.A0O("colorScheme");
            }
            C24750yX.A0O(str);
        } else {
            C24750yX.A0O("colorScheme");
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        int iA02 = C0DX.A02(-1684593380);
        LithoView lithoViewA0E = ECH.A0E(this);
        this.A01 = lithoViewA0E;
        MigColorScheme migColorScheme = this.A0B;
        if (migColorScheme == null) {
            str = "colorScheme";
        } else {
            C18P.A11(lithoViewA0E, migColorScheme);
            C271918d c271918dA00 = C271918d.A00(49152);
            Dialog dialog = this.mDialog;
            Window window = dialog != null ? dialog.getWindow() : null;
            str = "colorScheme";
            if (dialog == null || window == null) {
                if (A1N()) {
                    C93774aF c93774aF = (C93774aF) c271918dA00.get();
                    Window window2 = A1J().getWindow();
                    MigColorScheme migColorScheme2 = this.A0B;
                    if (migColorScheme2 != null) {
                        c93774aF.A02(window2, migColorScheme2);
                    }
                }
                LithoView lithoView = this.A01;
                C0DX.A08(949120356, iA02);
                return lithoView;
            }
            C93774aF c93774aF2 = (C93774aF) c271918dA00.get();
            MigColorScheme migColorScheme3 = this.A0B;
            if (migColorScheme3 != null) {
                c93774aF2.A02(window, migColorScheme3);
                LithoView lithoView2 = this.A01;
                C0DX.A08(949120356, iA02);
                return lithoView2;
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-378965523);
        super.onDestroyView();
        this.A01 = null;
        C0DX.A08(480353171, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        super.onDismiss(dialogInterface);
        HO9 ho9 = this.A09;
        if (ho9 != null) {
            ho9.C1G();
        }
        GDP gdp = (GDP) C272118f.A01(100600);
        if (this.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        gdp.A00();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        String str;
        int iA02 = C0DX.A02(-479788962);
        super.onResume();
        Fragment fragment = this.mParentFragment;
        if (fragment != null && fragment.isHidden()) {
            A10();
        }
        GTD gtd = this.A0A;
        if (gtd == null) {
            str = "blockUserPresenter";
        } else {
            boolean z = this.mShowsDialog;
            BlockUserPersistingState blockUserPersistingState = gtd.A0N;
            str = "state";
            if (blockUserPersistingState != null) {
                FNA fna = blockUserPersistingState.A02;
                ImmutableList immutableList = blockUserPersistingState.A05;
                boolean z2 = blockUserPersistingState.A09;
                boolean z3 = blockUserPersistingState.A0B;
                EnumC32502FMu enumC32502FMu = blockUserPersistingState.A03;
                EnumC32520FNw enumC32520FNw = blockUserPersistingState.A00;
                ThreadSummary threadSummary = blockUserPersistingState.A01;
                String str2 = blockUserPersistingState.A06;
                UserKey userKey = blockUserPersistingState.A04;
                String str3 = blockUserPersistingState.A07;
                HashSet hashSetA0y = C18N.A0y(blockUserPersistingState.A08);
                BlockUserPersistingState blockUserPersistingState2 = gtd.A0N;
                if (blockUserPersistingState2 != null) {
                    if (blockUserPersistingState2.A09) {
                        z2 = false;
                        new BlockUserPersistingState(enumC32520FNw, threadSummary, fna, enumC32502FMu, userKey, immutableList, str2, str3, hashSetA0y, false, z, z3);
                        C34447GSv c34447GSv = (C34447GSv) gtd.A0Q.getValue();
                        ThreadKey threadKeyA00 = GTD.A00(gtd);
                        BlockUserPersistingState blockUserPersistingState3 = gtd.A0N;
                        if (blockUserPersistingState3 != null) {
                            String str4 = blockUserPersistingState3.A04.f3830id;
                            C24750yX.A0C(str4);
                            BlockUserPersistingState blockUserPersistingState4 = gtd.A0N;
                            if (blockUserPersistingState4 != null) {
                                FNA fnaA00 = blockUserPersistingState4.A00();
                                C24750yX.A0C(fnaA00);
                                EnumC32520FNw enumC32520FNw2 = gtd.A01;
                                if (enumC32520FNw2 == null) {
                                    str = "sourceType";
                                } else {
                                    BlockUserPersistingState blockUserPersistingState5 = gtd.A0N;
                                    if (blockUserPersistingState5 != null) {
                                        c34447GSv.A0C(enumC32520FNw2, threadKeyA00, fnaA00, blockUserPersistingState5.A01(), GTD.A05(gtd), str4);
                                    }
                                }
                            }
                        }
                    }
                    gtd.A0N = new BlockUserPersistingState(enumC32520FNw, threadSummary, fna, enumC32502FMu, userKey, immutableList, str2, str3, hashSetA0y, z2, z, z3);
                    GTD.A08(gtd, null);
                    C0DX.A08(1863804613, iA02);
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        String str;
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        GTD gtd = this.A0A;
        if (gtd == null) {
            str = "blockUserPresenter";
        } else {
            BlockUserPersistingState blockUserPersistingState = gtd.A0N;
            if (blockUserPersistingState != null) {
                bundle.putParcelable("saved_presenter_state", blockUserPersistingState);
                return;
            }
            str = "state";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStart() {
        String str;
        String str2;
        int iA02 = C0DX.A02(687025141);
        super.onStart();
        GTD gtd = this.A0A;
        if (gtd == null) {
            str2 = "blockUserPresenter";
        } else {
            gtd.A0M = this;
            C27760D2v c27760D2v = (C27760D2v) C273418w.A0D(gtd.A06);
            FbUserSession fbUserSession = gtd.A02;
            BlockUserPersistingState blockUserPersistingState = gtd.A0N;
            if (blockUserPersistingState != null) {
                FOX foxA01 = blockUserPersistingState.A00().A01();
                ThreadKey threadKeyA00 = GTD.A00(gtd);
                boolean zA0Q = C24750yX.A0Q(0, fbUserSession, foxA01);
                if (c27760D2v.A00 != 0) {
                    AbstractC93744aC.A0O(c27760D2v.A01).flowEndCancel(c27760D2v.A00, C18M.A00(246));
                }
                C0M4 c0m4 = c27760D2v.A01.A00;
                c27760D2v.A00 = AbstractC22355AkG.A0b(c0m4).generateNewFlowId(759436107);
                AbstractC22355AkG.A0b(c0m4).flowStartIfNotOngoing(c27760D2v.A00, new UserFlowConfig(foxA01.toString(), false));
                if (threadKeyA00 != null) {
                    if (threadKeyA00.A19() != zA0Q) {
                        str = threadKeyA00.A1T() == zA0Q ? "OPEN" : "ENCRYPTED";
                    }
                    AbstractC22355AkG.A0b(c0m4).flowAnnotate(c27760D2v.A00, "thread_type", str);
                }
                GLE gle = (GLE) C273418w.A0D(gtd.A0D);
                Fz4 fz4 = new Fz4(gtd);
                if (!(gle instanceof C32233F6m)) {
                    ((C34853GgU) C273418w.A0D(((C32232F6l) gle).A06)).A00 = fz4;
                }
                C273418w.A0G(gtd.A08);
                C4EB c4ebA0N = gtd.A03;
                if (c4ebA0N == null) {
                    c4ebA0N = AbstractC93734aB.A0N(new C1Dq((C4DX) gtd.A04), new EGR(gtd, 17), "com.facebook.orca.users.ACTION_USERS_UPDATED");
                    gtd.A03 = c4ebA0N;
                }
                c4ebA0N.Cm1();
                C0DX.A08(-41328076, iA02);
                return;
            }
            str2 = "state";
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStop() {
        String str;
        int iA02 = C0DX.A02(-1262242704);
        super.onStop();
        GTD gtd = this.A0A;
        if (gtd == null) {
            str = "blockUserPresenter";
        } else {
            gtd.A0M = null;
            C27760D2v c27760D2v = (C27760D2v) C273418w.A0D(gtd.A06);
            C24750yX.A0G(gtd.A02, 0);
            AbstractC93744aC.A0O(c27760D2v.A01).flowEndCancel(c27760D2v.A00, CancelReason.USER_CANCELLED);
            GLE gle = (GLE) C273418w.A0D(gtd.A0D);
            if (!(gle instanceof C32233F6m)) {
                ((C34853GgU) C273418w.A0D(((C32232F6l) gle).A06)).A00 = null;
            }
            C273418w.A0G(gtd.A08);
            C4EB c4eb = gtd.A03;
            if (c4eb != null) {
                c4eb.DGl();
            }
            GQZ gqz = this.A03;
            if (gqz != null) {
                DialogInterfaceC37358Hog dialogInterfaceC37358Hog = gqz.A00;
                if (dialogInterfaceC37358Hog != null) {
                    dialogInterfaceC37358Hog.dismiss();
                }
                C0DX.A08(1624046633, iA02);
                return;
            }
            str = "blockDialogManager";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}

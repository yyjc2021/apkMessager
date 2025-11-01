package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomViewPager;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B68 extends C62082rd implements InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "SharedMessageContentTabHostFragment";
    public FbUserSession A00;
    public C41681s6 A01;
    public LithoView A02;
    public LithoView A03;
    public C23120AxW A04;
    public CKB A05;
    public CZT A06;
    public CRW A07;
    public InterfaceC30151EAl A08;
    public InterfaceC30126E9m A09;
    public MigColorScheme A0A;
    public CustomViewPager A0B;
    public ThreadKey A0D;
    public final E8T A0J = new DST(this, 9);
    public final AbstractC89334Eq A0E = new C22862Asu(this, 16);
    public ImmutableList A0C = C18N.A0c();
    public final C45441zC A0H = new C45441zC(AbstractC22355AkG.A0o());
    public final C273418w A0G = AbstractC165607oQ.A0K();
    public final C273418w A0F = C273318u.A00(147485);
    public final C26513Cem A0I = (C26513Cem) C272118f.A01(83103);

    public static final C26157CUn A01(B68 b68) {
        ImmutableList immutableList = b68.A0C;
        C23120AxW c23120AxW = b68.A04;
        if (c23120AxW != null) {
            return (C26157CUn) AbstractC12100Xa.A0a(immutableList, c23120AxW.A00);
        }
        AbstractC22352AkD.A14();
        throw C0RU.createAndThrow();
    }

    public static final void A02(C1GB c1gb, B68 b68) {
        C26157CUn c26157CUnA01 = A01(b68);
        if (c26157CUnA01 != null) {
            C41681s6 c41681s6 = b68.A01;
            if (c41681s6 == null) {
                C24750yX.A0O("componentContext");
                throw C0RU.createAndThrow();
            }
            LithoView lithoView = c26157CUnA01.A02;
            if (lithoView == null) {
                lithoView = new LithoView(c41681s6);
                C18P.A11(lithoView, c26157CUnA01.A04);
                c26157CUnA01.A02 = lithoView;
            }
            lithoView.A11(c1gb);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A03(B68 b68) {
        int iA0I;
        LithoView lithoView;
        BuB buB;
        if (b68.isAdded()) {
            if (b68.A00 != null) {
                if (C18N.A1X(C1CO.A03(), 72342998909724052L)) {
                    LithoView lithoView2 = b68.A03;
                    if (lithoView2 != null) {
                        lithoView2.setVisibility(8);
                    }
                    LithoView lithoView3 = b68.A02;
                    if (lithoView3 == null) {
                        return;
                    }
                    long j = C24979BoW.A07;
                    ImmutableList immutableList = b68.A0C;
                    CustomViewPager customViewPager = b68.A0B;
                    iA0I = customViewPager != null ? customViewPager.A0I() : 0;
                    MigColorScheme migColorScheme = b68.A0A;
                    if (migColorScheme != null) {
                        C27002CnE c27002CnE = new C27002CnE(b68);
                        C24750yX.A0G(immutableList, 1);
                        C24979BoW c24979BoW = new C24979BoW();
                        c24979BoW.A03 = immutableList;
                        c24979BoW.A00 = iA0I;
                        c24979BoW.A02 = migColorScheme;
                        c24979BoW.A01 = c27002CnE;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        buB = c24979BoW;
                        lithoView = lithoView3;
                        lithoView.A11(buB);
                        return;
                    }
                    C24750yX.A0O("colorScheme");
                } else {
                    LithoView lithoView4 = b68.A02;
                    if (lithoView4 != null) {
                        lithoView4.setVisibility(8);
                    }
                    LithoView lithoView5 = b68.A03;
                    if (lithoView5 == null) {
                        return;
                    }
                    C41681s6 c41681s6 = lithoView5.A0A;
                    BuB buB2 = new BuB();
                    BY0 by0 = new BY0(buB2, c41681s6, 0, 0);
                    by0.A03 = new String[]{"colorScheme", "currentViewPagerPosition", "fbUserSession", "pageViewItems", "tabSelectedListener"};
                    BitSet bitSetA1D = AbstractC93734aB.A1D(5);
                    by0.A02 = bitSetA1D;
                    by0.A01 = buB2;
                    by0.A00 = c41681s6;
                    bitSetA1D.clear();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    FbUserSession fbUserSession = b68.A00;
                    if (fbUserSession != null) {
                        buB2.A01 = fbUserSession;
                        bitSetA1D.set(2);
                        buB2.A04 = b68.A0C;
                        bitSetA1D.set(3);
                        MigColorScheme migColorScheme2 = b68.A0A;
                        if (migColorScheme2 != null) {
                            buB2.A02 = migColorScheme2;
                            bitSetA1D.set(0);
                            CustomViewPager customViewPager2 = b68.A0B;
                            iA0I = customViewPager2 != null ? customViewPager2.A0I() : 0;
                            BuB buB3 = by0.A01;
                            buB3.A00 = iA0I;
                            BitSet bitSet = by0.A02;
                            bitSet.set(1);
                            buB3.A03 = b68.A0J;
                            bitSet.set(4);
                            ((AbstractC88894Cm) by0).A00.A0I().put(7, b68.A0H);
                            AbstractC88894Cm.A04(bitSet, by0.A03);
                            by0.A0D();
                            buB = by0.A01;
                            lithoView = lithoView5;
                            lithoView.A11(buB);
                            return;
                        }
                        C24750yX.A0O("colorScheme");
                    }
                    C24750yX.A0O("fbUserSession");
                }
            } else {
                C24750yX.A0O("fbUserSession");
            }
            throw C0RU.createAndThrow();
        }
    }

    public static final void A04(B68 b68) {
        boolean zBb1;
        EnumC25958CLe enumC25958CLe;
        String str;
        C26157CUn c26157CUnA01 = A01(b68);
        if (c26157CUnA01 == null || (enumC25958CLe = c26157CUnA01.A03) == null || (str = enumC25958CLe.finderKey) == null) {
            zBb1 = false;
        } else {
            CRW crw = b68.A07;
            if (crw == null) {
                C24750yX.A0O("tabContentInterface");
                throw C0RU.createAndThrow();
            }
            zBb1 = crw.A00.A00.Bb1(str);
        }
        A08(b68, zBb1);
    }

    public static final void A05(B68 b68) {
        EnumC25958CLe enumC25958CLe;
        if (b68.isAdded()) {
            CustomViewPager customViewPager = b68.A0B;
            if (customViewPager != null) {
                C23120AxW c23120AxW = b68.A04;
                if (c23120AxW == null) {
                    AbstractC22352AkD.A14();
                    throw C0RU.createAndThrow();
                }
                customViewPager.A0S(c23120AxW.A00, false);
            }
            C26157CUn c26157CUnA01 = A01(b68);
            if (c26157CUnA01 == null || (enumC25958CLe = c26157CUnA01.A03) == null) {
                return;
            }
            String str = enumC25958CLe.finderKey;
            C273418w c273418wA00 = C273518x.A00(16413);
            SettableFuture settableFutureA0f = C18N.A0f();
            C273418w.A0E(c273418wA00).execute(new RunnableC28824DhN(b68, settableFutureA0f, str));
            C273418w.A0J(b68.A0G, new C28533DcN(enumC25958CLe, b68, 24), settableFutureA0f);
        }
    }

    public static final void A06(B68 b68) {
        if (b68.requireArguments().getBoolean("is_cutover_thread")) {
            return;
        }
        ImmutableList immutableList = b68.A0C;
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((C26157CUn) it.next()).A03);
        }
        A07(b68, arrayListA1R);
    }

    public static final void A07(B68 b68, List list) {
        int i;
        if (b68.A00 == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        boolean zA1X = C18N.A1X(C1CO.A03(), 72342998910510495L);
        InterfaceC30151EAl interfaceC30151EAl = b68.A08;
        if (zA1X) {
            if (interfaceC30151EAl != null) {
                interfaceC30151EAl.Cr9(2132033063);
            }
            InterfaceC30151EAl interfaceC30151EAl2 = b68.A08;
            if (interfaceC30151EAl2 != null) {
                interfaceC30151EAl2.CrP(new C28220DQs(b68, 2));
                return;
            }
            return;
        }
        if (interfaceC30151EAl != null) {
            int iIntValue = AbstractC26515Ceo.A00(list).intValue();
            if (iIntValue == 0) {
                i = 2132033058;
            } else if (iIntValue == 1) {
                i = 2132033060;
            } else if (iIntValue != 4) {
                i = 2132033061;
                if (iIntValue != 2) {
                    i = 2132033062;
                }
            } else {
                i = 2132033059;
            }
            interfaceC30151EAl.Cr9(i);
        }
        InterfaceC30151EAl interfaceC30151EAl3 = b68.A08;
        if (interfaceC30151EAl3 != null) {
            interfaceC30151EAl3.CrP(null);
        }
    }

    public static final void A08(B68 b68, boolean z) {
        if (b68.A0C.size() > 1) {
            C24750yX.A0C(AbstractC93744aC.A05(b68));
            AbstractC22354AkF.A1M(b68.A0H, z ^ true ? r2.getDimensionPixelSize(2132344832) : 0.0f);
            return;
        }
        InterfaceC30151EAl interfaceC30151EAl = b68.A08;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.D4c(!z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        Parcelable parcelableA0B = AbstractC22359AkK.A0B(this);
        if (parcelableA0B == null) {
            throw AnonymousClass001.A0O();
        }
        ThreadKey threadKey = (ThreadKey) parcelableA0B;
        ThreadKey threadKeyA0N = threadKey;
        C24750yX.A0G(threadKey, 0);
        if (ThreadKey.A0q(threadKey)) {
            if (threadKeyA0N != null) {
                threadKey = threadKeyA0N;
            }
        } else if (ThreadKey.A0k(threadKey)) {
            threadKeyA0N = ThreadKey.A0N(threadKey.A02, threadKey.A05);
            if (threadKeyA0N != null) {
            }
        }
        this.A0D = threadKey;
        this.A01 = AbstractC22357AkI.A0I(this);
        this.A0A = AbstractC22361AkM.A0V(this);
        Context contextA02 = AbstractC22354AkF.A02(this, 83203);
        ThreadKey threadKey2 = this.A0D;
        if (threadKey2 == null) {
            AbstractC22352AkD.A13();
            throw C0RU.createAndThrow();
        }
        this.A06 = C27712D0x.A00(contextA02, threadKey2, requireArguments().getBoolean("is_cutover_thread"));
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A08 = interfaceC30151EAl;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001e  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onActivityCreated(Bundle bundle) {
        CustomViewPager customViewPager;
        int iA02 = C0DX.A02(-1105634218);
        super.onActivityCreated(bundle);
        if (bundle == null) {
            customViewPager = this.A0B;
            if (customViewPager != null) {
                C23120AxW c23120AxW = this.A04;
                if (c23120AxW != null) {
                    customViewPager.A0M(c23120AxW.A00);
                }
            }
            A05(this);
            C0DX.A08(1822461329, iA02);
            return;
        }
        C23120AxW c23120AxW2 = this.A04;
        if (c23120AxW2 != null) {
            c23120AxW2.A00 = bundle.getInt("selected_tab");
            customViewPager = this.A0B;
            if (customViewPager != null) {
            }
            A05(this);
            C0DX.A08(1822461329, iA02);
            return;
        }
        C24750yX.A0O("viewModel");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        MediaViewFragment mediaViewFragment;
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        if (!(fragment instanceof MediaViewFragment) || (mediaViewFragment = (MediaViewFragment) fragment) == null) {
            return;
        }
        mediaViewFragment.A0O = new DO7(this, 1);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1930662594);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e071a, viewGroup, false);
        C0DX.A08(-1721553881, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1601346477);
        CRW crw = this.A07;
        if (crw != null) {
            crw.A00.A00.DHE();
        }
        super.onDestroy();
        C0DX.A08(246178008, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1534459116);
        super.onResume();
        View view = this.mView;
        if (view != null) {
            view.performAccessibilityAction(64, null);
        }
        C0DX.A08(-1460033720, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        C23120AxW c23120AxW = this.A04;
        if (c23120AxW == null) {
            AbstractC22352AkD.A14();
            throw C0RU.createAndThrow();
        }
        bundle.putInt("selected_tab", c23120AxW.A00);
        super.onSaveInstanceState(bundle);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        Context contextRequireContext = requireContext();
        ThreadKey threadKey = this.A0D;
        if (threadKey == null) {
            str = "threadKey";
        } else {
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession == null) {
                str = "fbUserSession";
            } else {
                boolean z = requireArguments().getBoolean("is_cutover_thread");
                C27957DGf c27957DGf = new C27957DGf();
                c27957DGf.A00 = contextRequireContext;
                c27957DGf.A02 = threadKey;
                c27957DGf.A01 = fbUserSession;
                c27957DGf.A03 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A04 = (C23120AxW) new ViewModelProvider(this, c27957DGf).get(C23120AxW.class);
                String string = requireArguments().getString("entry_point");
                if (string == null) {
                    throw C18N.A0j();
                }
                this.A05 = CKB.valueOf(string);
                C23120AxW c23120AxW = this.A04;
                if (c23120AxW != null) {
                    LiveData liveData = c23120AxW.A01;
                    liveData.observe(getViewLifecycleOwner(), new DGE(liveData, new DGJ(this, 32), 6));
                    return;
                }
                str = "viewModel";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}

package p000X;

import android.animation.Animator;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LFR extends C62082rd implements InterfaceC83863v3, InterfaceC48512Bs, C4AH, EBX, InterfaceC50499OVq {
    public static final String __redex_internal_original_name = "MSGBloksScreenQueryFragment";
    public LER A00;
    public LD7 A01;
    public LithoView A02;
    public MigColorScheme A03;
    public FbUserSession A05;
    public LFO A06;
    public boolean A07;
    public final C0K4 A09 = AnonymousClass016.A01(C50330OMo.A00);
    public final LDL A0A = new LDL();
    public final C273418w A08 = C273518x.A00(16710);
    public int A04 = 16;

    /* JADX WARN: Code restructure failed: missing block: B:169:0x00f2, code lost:
    
        if (0 < r11) goto L172;
     */
    @Override // p000X.EBX
    /* renamed from: A01 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BxE(LFO lfo) {
        C36809Hdd c36809Hdd;
        BTE bte;
        C93914aV c93914aVA2N;
        Object objA09;
        String str;
        LFO lfo2 = lfo;
        C24750yX.A0G(lfo2, 0);
        LFO lfo3 = this.A06;
        if (lfo3 != null) {
            BTE bte2 = lfo3.A00;
            if (bte2 != null) {
                BTE bte3 = lfo2.A00;
                if (bte3 != null) {
                    String str2 = bte3.A03;
                    if (str2 == null) {
                        str2 = bte2.A03;
                    }
                    String str3 = bte3.A02;
                    if (str3 == null) {
                        str3 = bte2.A02;
                    }
                    bte2 = new BTE((BT6) bte3.A00, str2, str3, (List) bte3.A01, bte3.A04);
                }
            } else {
                bte2 = lfo2.A00;
            }
            MigColorScheme migColorScheme = lfo2.A01;
            if (migColorScheme == null) {
                migColorScheme = lfo3.A01;
            }
            Integer num = lfo2.A04;
            if (num == null) {
                num = lfo3.A04;
            }
            Boolean bool = lfo2.A03;
            if (bool == null) {
                bool = lfo3.A03;
            }
            Boolean bool2 = lfo2.A02;
            if (bool2 == null) {
                bool2 = lfo3.A02;
            }
            lfo2 = new LFO(bte2, migColorScheme, bool, bool2, num, lfo2.A05);
        }
        this.A06 = lfo2;
        LER ler = this.A00;
        C118825ig c118825igAbs = ler != null ? ler.Abs() : null;
        LithoView lithoView = this.A02;
        if (c118825igAbs != null && (bte = lfo2.A00) != null && lithoView != null) {
            if (this.A05 == null) {
                str = "fbUserSession";
            } else {
                C41681s6 c41681s6 = lithoView.A0A;
                C24750yX.A0C(c41681s6);
                MigColorScheme migColorScheme2 = this.A03;
                if (migColorScheme2 == null) {
                    str = "migColorScheme";
                } else {
                    C45761zk c45761zk = (C45761zk) C273418w.A0D(this.A08);
                    LFS lfs = new LFS(this, 0);
                    C24750yX.A0G(c45761zk, 5);
                    if (bte.A04) {
                        c93914aVA2N = null;
                    } else {
                        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
                        c93934aXA05.A2T(migColorScheme2);
                        c93934aXA05.A2P();
                        c93934aXA05.A2V(lfs);
                        c93934aXA05.A2Z(true);
                        c93934aXA05.A2a(true);
                        c93934aXA05.A2X(bte.A03);
                        c93934aXA05.A01.A09 = bte.A02;
                        BT6 bt6 = (BT6) bte.A00;
                        if (bt6 != null) {
                            c93934aXA05.A2U((EnumC34121dP) bt6.A00);
                            c93934aXA05.A2V(new DSZ(bt6, c118825igAbs, 1));
                        }
                        List list = (List) bte.A01;
                        if (list != null) {
                            ImmutableList.Builder builder = ImmutableList.builder();
                            int i = 0;
                            int i2 = new int[]{list.size(), 3}[0];
                            if (3 < i2) {
                                i2 = 3;
                                do {
                                    LFl lFl = (LFl) list.get(i);
                                    DS3 ds3 = new DS3(c118825igAbs, lFl, 1);
                                    Object obj = lFl.A01;
                                    int i3 = AbstractC93944aY.A00;
                                    String str4 = lFl.A04;
                                    if (obj != null) {
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        C141436jZ c141436jZ = new C141436jZ(str4);
                                        c141436jZ.A00 = c45761zk.A03((EnumC34141dR) lFl.A01, C2JK.SIZE_32);
                                        c141436jZ.A09 = lFl.A06;
                                        c141436jZ.A06 = migColorScheme2;
                                        c141436jZ.A04 = ds3;
                                        int i4 = lFl.A00;
                                        c141436jZ.A03 = i4 > 0 ? new C42271tO(i4, C18M.A00(24)) : null;
                                        objA09 = new C114015Wm(c141436jZ);
                                    } else {
                                        DBA dba = new DBA(str4);
                                        String str5 = lFl.A05;
                                        if (str5 == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        dba.A03 = str5;
                                        dba.A05 = lFl.A06;
                                        dba.A02 = migColorScheme2;
                                        dba.A0A(ds3);
                                        objA09 = dba.A09();
                                    }
                                    builder.add(objA09);
                                    i++;
                                } while (i < i2);
                                c93934aXA05.A2Y(C1C4.A01(builder));
                            }
                        }
                        c93914aVA2N = c93934aXA05.A2N();
                    }
                    lithoView.A10(c93914aVA2N);
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        View view = this.mView;
        if (!(view instanceof C36809Hdd) || (c36809Hdd = (C36809Hdd) view) == null) {
            return;
        }
        A04(c36809Hdd);
    }

    public static final void A02(LFR lfr) {
        C36809Hdd c36809Hdd;
        FragmentActivity activity = lfr.getActivity();
        if (activity != null) {
            AbstractC41551rr.A03(activity, true);
            MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(AbstractC22353AkE.A08(activity), 66203);
            LED.A00.A01(AbstractC44810L6p.A07(activity), false, false, Integer.valueOf(migColorScheme.BHB()), Integer.valueOf(migColorScheme.BHB()), false);
            AbstractC44932LDa.A00(AbstractC44810L6p.A07(activity), AbstractC47455MiP.A00(lfr.A04));
            View view = lfr.mView;
            if (!(view instanceof C36809Hdd) || (c36809Hdd = (C36809Hdd) view) == null) {
                return;
            }
            c36809Hdd.A01();
        }
    }

    public static final void A03(LFR lfr, C36809Hdd c36809Hdd) {
        Integer numValueOf;
        Integer numValueOf2;
        View viewA0B;
        Runnable o7b;
        LFO lfo;
        Integer num;
        FragmentActivity fragmentActivityRequireActivity = lfr.requireActivity();
        LFO lfo2 = lfr.A06;
        boolean zAreEqual = lfo2 != null ? C24750yX.areEqual(lfo2.A03, true) : false;
        LFO lfo3 = lfr.A06;
        boolean zAreEqual2 = lfo3 != null ? C24750yX.areEqual(lfo3.A02, true) : false;
        if (!zAreEqual && !zAreEqual2) {
            Window windowA07 = AbstractC44810L6p.A07(fragmentActivityRequireActivity);
            LER ler = lfr.A00;
            Boolean boolValueOf = ler != null ? Boolean.valueOf(ler.Abs().A05) : null;
            MigColorScheme migColorScheme = lfr.A03;
            if (migColorScheme != null) {
                int iBHB = migColorScheme.BHB();
                MigColorScheme migColorScheme2 = lfr.A03;
                if (migColorScheme2 != null) {
                    LED.A00.A01(windowA07, boolValueOf, false, Integer.valueOf(iBHB), Integer.valueOf(migColorScheme2.BHB()), false);
                    viewA0B = AbstractC22355AkG.A0B(fragmentActivityRequireActivity);
                    o7b = new LG7(fragmentActivityRequireActivity);
                    viewA0B.post(o7b);
                }
            }
            C24750yX.A0O("migColorScheme");
            throw C0RU.createAndThrow();
        }
        Window windowA072 = AbstractC44810L6p.A07(fragmentActivityRequireActivity);
        LER ler2 = lfr.A00;
        Boolean boolValueOf2 = ler2 != null ? Boolean.valueOf(ler2.Abs().A05) : null;
        if (!zAreEqual) {
            MigColorScheme migColorScheme3 = lfr.A03;
            if (migColorScheme3 != null) {
                numValueOf = Integer.valueOf(migColorScheme3.BHB());
            }
            C24750yX.A0O("migColorScheme");
            throw C0RU.createAndThrow();
        }
        numValueOf = null;
        if (!zAreEqual2) {
            MigColorScheme migColorScheme4 = lfr.A03;
            numValueOf2 = migColorScheme4 != null ? Integer.valueOf(migColorScheme4.BHB()) : null;
            C24750yX.A0O("migColorScheme");
            throw C0RU.createAndThrow();
        }
        LED.A00.A01(windowA072, boolValueOf2, false, numValueOf, numValueOf2, true);
        if (zAreEqual) {
            AbstractC22355AkG.A0B(fragmentActivityRequireActivity).post(new O7A(fragmentActivityRequireActivity));
        }
        if (zAreEqual2) {
            viewA0B = AbstractC22355AkG.A0B(fragmentActivityRequireActivity);
            o7b = new O7B(fragmentActivityRequireActivity);
            viewA0B.post(o7b);
        }
        AbstractC41551rr.A04(fragmentActivityRequireActivity, !zAreEqual, !zAreEqual2);
        FragmentActivity activity = lfr.getActivity();
        if (activity != null && (lfo = lfr.A06) != null && (num = lfo.A04) != null) {
            AbstractC44932LDa.A00(AbstractC44810L6p.A07(activity), AbstractC47455MiP.A00(num.intValue()));
        }
        lfr.A04(c36809Hdd);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void A04(C36809Hdd c36809Hdd) {
        boolean z;
        boolean z2;
        Integer num;
        LFO lfo = this.A06;
        boolean zAreEqual = lfo != null ? C24750yX.areEqual(lfo.A03, true) : false;
        LFO lfo2 = this.A06;
        boolean zAreEqual2 = lfo2 != null ? C24750yX.areEqual(lfo2.A02, true) : false;
        int i = Build.VERSION.SDK_INT;
        if (i >= 35 || zAreEqual) {
            z = false;
        } else {
            z = true;
            if (!zAreEqual2) {
            }
        }
        c36809Hdd.A05(z);
        if (i >= 35 || !zAreEqual) {
            z2 = false;
        } else {
            z2 = true;
            if (zAreEqual2) {
            }
        }
        c36809Hdd.A04(z2);
        c36809Hdd.A06((i >= 35 || zAreEqual || zAreEqual2) ? false : true);
        LFO lfo3 = this.A06;
        c36809Hdd.A03((lfo3 == null || (num = lfo3.A04) == null) ? C0RG.A0N : AbstractC47455MiP.A00(num.intValue()));
        c36809Hdd.A02();
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0054, code lost:
    
        if (r0 == null) goto L75;
     */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        int i;
        MigColorScheme migColorScheme;
        Bundle bundle2;
        String string;
        LBY lbyA01;
        this.A05 = C18P.A0L(this);
        Context contextRequireContext = requireContext();
        C271918d c271918dA00 = C271918d.A00(66311);
        Bundle bundleRequireArguments = bundle == null ? requireArguments() : bundle;
        try {
            InterfaceC50500OVr interfaceC50500OVr = C48951Ndv.A0B.A01(bundleRequireArguments).A02;
            LFO lfo = interfaceC50500OVr instanceof LFO ? (LFO) interfaceC50500OVr : null;
            this.A06 = lfo;
            if (lfo == null) {
                i = 66203;
                migColorScheme = (MigColorScheme) AbstractC272018e.A07(contextRequireContext, i);
            } else if (lfo.A05) {
                i = 66204;
                migColorScheme = (MigColorScheme) AbstractC272018e.A07(contextRequireContext, i);
            } else {
                migColorScheme = lfo.A01;
            }
            this.A03 = migColorScheme;
            C47653Mly c47653Mly = (C47653Mly) c271918dA00.get();
            MigColorScheme migColorScheme2 = this.A03;
            if (migColorScheme2 == null) {
                C24750yX.A0O("migColorScheme");
                throw C0RU.createAndThrow();
            }
            C1071251k c1071251k = (C1071251k) this.A09.getValue();
            LBU lbu = (LBU) ((C36727HcF) C272118f.A01(115659)).A00.getValue();
            Bundle bundle3 = this.mArguments;
            if (bundle3 == null || (bundle2 = bundle3.getBundle("key_screen_container_props_bundle")) == null || (string = bundle2.getString("key_app_id")) == null) {
                throw AnonymousClass001.A0P("App Id in screen props bundle can't be null");
            }
            Set setA13 = ((lbu == null || (lbyA01 = lbu.A01(string)) == null) ? null : lbyA01.A00) == C0RG.A01 ? C18N.A13(Integer.valueOf(R.id._name_removed__res_0x7f0b0258)) : C18170lm.A00;
            MZB mzb = new MZB();
            mzb.A00 = setA13;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            LD7 ld7A00 = LGQ.A00(this, c47653Mly, migColorScheme2, mzb, c1071251k, 16);
            this.A01 = ld7A00;
            this.A00 = LER.A07.A01(contextRequireContext, bundleRequireArguments, this, ld7A00);
            new LDJ(bundle, this, this);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                this.A04 = activity.getWindow().getAttributes().softInputMode;
            }
        } catch (MLO e) {
            AbstractC36971HgL.A03(__redex_internal_original_name, e);
            this.A07 = true;
        }
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        Bundle bundle;
        String string;
        C48951Ndv c48951Ndv;
        String str;
        LER ler = this.A00;
        Bundle bundle2 = this.mArguments;
        return (ler == null || (c48951Ndv = ler.A01) == null || (str = c48951Ndv.A05) == null) ? (bundle2 == null || (bundle = bundle2.getBundle("key_screen_container_props_bundle")) == null || (string = bundle.getString("key_analytics_module")) == null) ? "bloks_unknown" : string : str;
    }

    @Override // p000X.InterfaceC48512Bs
    public String B0w() {
        LER ler = this.A00;
        String str = ler != null ? ler.A01.A06 : null;
        if (TextUtils.isEmpty(str)) {
            str = "bloks_unknown_class";
        }
        C24750yX.A0C(str);
        return str;
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        BTE bte;
        BT6 bt6;
        LFO lfo = this.A06;
        if (lfo != null && (bte = lfo.A00) != null && (bt6 = (BT6) bte.A00) != null && bt6.A02 != null && bt6.A03) {
            LER ler = this.A00;
            if (ler != null) {
                C118825ig c118825igAbs = ler.Abs();
                HTZ htz = HYL.A04(c118825igAbs).A06;
                if (htz != null) {
                    AbstractC36766Hcw.A01(htz, c118825igAbs, AbstractC44812L6r.A0w(c118825igAbs), (InterfaceC44543KyP) bt6.A02);
                    return true;
                }
            }
        } else if (this.mFragmentManager.A0T() == 1 && C41871Jqr.A00(this, this.A00)) {
            return true;
        }
        return false;
    }

    @Override // p000X.InterfaceC50499OVq
    public void C33() {
        LER ler = this.A00;
        if (ler != null) {
            ler.A00();
        }
    }

    @Override // p000X.InterfaceC50499OVq
    public void C3y(Integer num) {
        Integer num2;
        int iA0E = AbstractC36436HSr.A0E(num, 0);
        LER ler = this.A00;
        if (iA0E != 1) {
            if (ler == null) {
                return;
            } else {
                num2 = C0RG.A0C;
            }
        } else if (ler == null) {
            return;
        } else {
            num2 = C0RG.A01;
        }
        ler.A02(num2);
    }

    @Override // p000X.EBX
    public void D1i(N04 n04) {
        LER ler = this.A00;
        if (ler != null) {
            ler.A01(n04);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public Animator onCreateAnimator(int i, boolean z, int i2) {
        C37006Hgv c37006HgvA01 = C41871Jqr.A00.A01(this, this.A00, z, !z);
        if (c37006HgvA01 == null) {
            return null;
        }
        return c37006HgvA01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4, types: [android.view.View] */
    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        C36809Hdd view;
        int iA02 = C0DX.A02(1597008108);
        C24750yX.A0G(layoutInflater, 0);
        if (!this.A07) {
            View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e00a9, viewGroup, false);
            ViewGroup viewGroup2 = (ViewGroup) AbstractC22353AkE.A0G(viewInflate, R.id._name_removed__res_0x7f0b0528);
            LER ler = this.A00;
            if (ler == null) {
                IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                C0DX.A08(-1734570152, iA02);
                throw illegalStateExceptionA0O;
            }
            Context context = ler.A00;
            C36768Hcy c36768Hcy = ler.A02;
            C24750yX.A0I(context, c36768Hcy);
            C36783HdD c36783HdD = new C36783HdD(context);
            AbstractC22359AkK.A19(c36783HdD);
            c36768Hcy.A04(c36783HdD);
            viewGroup2.addView(c36783HdD);
            this.A02 = ECI.A0J(this);
            ((ViewGroup) viewInflate.findViewById(R.id._name_removed__res_0x7f0b0f4d)).addView(this.A02);
            LFS lfs = new LFS(this, 0);
            LithoView lithoView = this.A02;
            if (lithoView != null) {
                C41681s6 c41681s6 = lithoView.A0A;
                C24750yX.A0C(c41681s6);
                MigColorScheme migColorScheme = this.A03;
                if (migColorScheme != null) {
                    C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
                    c93934aXA05.A2T(migColorScheme);
                    c93934aXA05.A2P();
                    c93934aXA05.A2V(lfs);
                    c93934aXA05.A2Z(true);
                    c93934aXA05.A2a(true);
                    AbstractC22355AkG.A1M(lithoView, c93934aXA05);
                }
                C24750yX.A0O("migColorScheme");
                throw C0RU.createAndThrow();
            }
            C36809Hdd c36809Hdd = new C36809Hdd(requireContext());
            MigColorScheme migColorScheme2 = this.A03;
            if (migColorScheme2 != null) {
                C18P.A11(c36809Hdd, migColorScheme2);
                c36809Hdd.addView(viewInflate, new FrameLayout.LayoutParams(-1, -1));
                if (getActivity() != null) {
                    A03(this, c36809Hdd);
                    C0X0 c0x0 = this.mFragmentManager;
                    C24750yX.A0C(c0x0);
                    c0x0.A1J(new C48876NcX(c0x0, this, c36809Hdd));
                    c0x0.A1I(new LLW(c0x0, this), false);
                }
                LER ler2 = this.A00;
                if (ler2 != null) {
                    Object objA00 = ler2.Abs().A00(R.id._name_removed__res_0x7f0b0242);
                    c36809Hdd.A05.A00.add(objA00);
                    c36809Hdd.A06.A00.add(objA00);
                }
                i = -1362470633;
                view = c36809Hdd;
            }
            C24750yX.A0O("migColorScheme");
            throw C0RU.createAndThrow();
        }
        C0X0 c0x02 = this.mFragmentManager;
        if (c0x02.A0T() > 0 && !c0x02.A0B) {
            c0x02.A0v();
        } else {
            if (getActivity() == null) {
                throw AnonymousClass001.A0P("Tried to exit screen but could not find an activity or fragment manager");
            }
            AbstractC22353AkE.A1B(this);
        }
        i = -8358245;
        view = new View(requireContext());
        C0DX.A08(i, iA02);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        C36809Hdd c36809Hdd;
        int iA02 = C0DX.A02(-1057063060);
        super.onDestroyView();
        LER ler = this.A00;
        if (ler != null) {
            C36768Hcy.A00(ler.A02);
        }
        this.A02 = null;
        LER ler2 = this.A00;
        if (ler2 != null) {
            Object objA00 = ler2.Abs().A00(R.id._name_removed__res_0x7f0b0242);
            View view = this.mView;
            if ((view instanceof C36809Hdd) && (c36809Hdd = (C36809Hdd) view) != null) {
                c36809Hdd.A05.A00.remove(objA00);
                c36809Hdd.A06.A00.remove(objA00);
            }
        }
        C0DX.A08(-1271654628, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        LER ler = this.A00;
        if (ler == null) {
            throw AnonymousClass001.A0O();
        }
        ler.A01.A01(bundle, true);
        bundle.putInt("bloks_screen_navigation_state", MaE.A00(ler.A03));
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Lifecycle lifecycle = getLifecycle();
        LDL ldl = this.A0A;
        lifecycle.addObserver(ldl);
        ((C1071251k) this.A09.getValue()).A05(view.getRootView(), ldl);
        LFO lfo = this.A06;
        if (lfo != null) {
            BxE(lfo);
        }
    }
}

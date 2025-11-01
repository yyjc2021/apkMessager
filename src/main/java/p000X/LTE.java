package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.payments.receipt.components.ReceiptListView;
import com.facebook.payments.receipt.model.ReceiptComponentControllerParams;
import com.facebook.widget.loadingindicator.LoadingIndicatorView;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class LTE extends C62082rd implements InterfaceC876245z {
    public static final String __redex_internal_original_name = "ReceiptComponentController";
    public C47819Mom A00;
    public OUV A01;
    public OUW A02;
    public InterfaceC50840OfA A03;
    public LJI A04;
    public MPI A05;
    public ReceiptComponentControllerParams A06;
    public ExecutorService A07;
    public FbUserSession A08;
    public C48689NKq A09;
    public FW2 A0A;
    public C5LB A0B;
    public final AbstractC48678NGv A0D = new Lz9(this, 6);
    public final C0M4 A0C = AbstractC36439HSu.A0Q();

    /* JADX WARN: Removed duplicated region for block: B:45:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A01() {
        FbUserSession fbUserSession;
        C84793wt c84793wtA00;
        OUV ouv = this.A01;
        if (ouv != null) {
            ReceiptListView receiptListView = (ReceiptListView) ouv;
            receiptListView.A01.setAlpha(0.2f);
            receiptListView.A03.A0U();
        }
        LWn lWnA00 = LWn.A00(this, 19);
        MG5 mg5A01 = this.A06.A01();
        MG5 mg5 = MG5.SUBSCRIPTION;
        C5LB c5lb = this.A0B;
        if (mg5A01 == mg5) {
            fbUserSession = this.A08;
            AnonymousClass066.A00(fbUserSession);
            String str = this.A06.A05;
            C24750yX.A0I(fbUserSession, str);
            C64352vo c64352voA00 = C64352vo.A00(111);
            c64352voA00.A08("id", str);
            c84793wtA00 = AbstractC36438HSt.A0e(c64352voA00);
            c84793wtA00.A00 = C1CL.A02(fbUserSession);
        } else {
            fbUserSession = this.A08;
            AnonymousClass066.A00(fbUserSession);
            ReceiptComponentControllerParams receiptComponentControllerParams = this.A06;
            String str2 = receiptComponentControllerParams.A05;
            EnumC28211Dd enumC28211DdA00 = receiptComponentControllerParams.A00();
            long j = receiptComponentControllerParams.A00;
            boolean zA0Q = C24750yX.A0Q(0, fbUserSession, str2);
            C64352vo c64352voA002 = C64352vo.A00(110);
            c64352voA002.A08("id", str2);
            c84793wtA00 = C84793wt.A00(c64352voA002);
            c84793wtA00.A00 = C1CL.A02(fbUserSession);
            if (enumC28211DdA00 == null) {
                AbstractC93754aD.A1B(c84793wtA00, false);
            } else {
                int iOrdinal = enumC28211DdA00.ordinal();
                if (iOrdinal == 0 || iOrdinal == 3) {
                    c84793wtA00.A0C(j);
                    c84793wtA00.A0B(j);
                } else if (iOrdinal == 2) {
                    c84793wtA00.A0C(j);
                    c84793wtA00.A0B(j);
                    c84793wtA00.A0A(0);
                } else if (iOrdinal == zA0Q) {
                    c84793wtA00.A0C(j);
                }
            }
        }
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        AbstractC93734aB.A1N(c84793wtA00, 515262072463507L);
        c5lb.A03(lWnA00, c1obA02.A06(c84793wtA00), "fetch_receipt_details_key");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(C58462jc c58462jc, LTE lte, String str) {
        C47819Mom c47819Mom;
        LithoView lithoViewA0J;
        C58462jc c58462jcA0K;
        ImmutableList immutableListBuild;
        ReceiptListView receiptListView;
        NxY nxY;
        Nxb nxb;
        MG5 mg5A01 = lte.A06.A01();
        OUV ouv = lte.A01;
        if (ouv != null) {
            ouv.BSX();
            C48689NKq c48689NKq = lte.A09;
            ReceiptComponentControllerParams receiptComponentControllerParams = lte.A06;
            ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
            ImmutableList immutableListA1K = c58462jc.A1K(947936814, 1325792274);
            HT4 ht4A0J = C18N.A0J(c58462jc, C58462jc.class, 208057476, 91535990);
            if (ht4A0J != null) {
                String strA0q = ht4A0J.A0q();
                String strA0i = ht4A0J.A0i();
                String strA0t = ht4A0J.A0t(-877823861);
                NxZ nxZ = new NxZ();
                nxZ.A02 = strA0q;
                nxZ.A01 = strA0i;
                nxZ.A00 = strA0t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builderA0x.add((Object) nxZ);
                builderA0x.add((Object) new Nxb(MJV.SPACED_DOUBLE_DIVIDER));
            }
            int i = 0;
            while (i < immutableListA1K.size()) {
                C58462jc c58462jc2 = (C58462jc) immutableListA1K.get(i);
                AbstractC36437HSs.A1Q(c48689NKq.A02);
                C48689NKq.A01(c48689NKq, receiptComponentControllerParams, builderA0x, c58462jc2.A1K(-447446250, 96187451), str);
                if (c58462jc2.A0L(1846034550, Lf3.class, 1342072150) != null) {
                    MJV mjv = MJV.SINGLE_DIVIDER;
                    builderA0x.add((Object) new Nxb(mjv));
                    Lf3 lf3 = (Lf3) c58462jc2.A0L(1846034550, Lf3.class, 1342072150);
                    if (lf3 != null) {
                        NxX nxX = new NxX();
                        nxX.A00 = lf3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        builderA0x.add((Object) nxX);
                    }
                    if (i != ECF.A06(immutableListA1K)) {
                        nxb = new Nxb(mjv);
                    } else {
                        i++;
                    }
                } else {
                    nxb = new Nxb(i != ECF.A06(immutableListA1K) ? MJV.SPACED_DOUBLE_DIVIDER : MJV.SINGLE_DIVIDER);
                }
                builderA0x.add((Object) nxb);
                i++;
            }
            ImmutableList immutableListA0c = c58462jc.A0c(489238669, C58462jc.class, -1685640443);
            boolean zIsEmpty = immutableListA0c.isEmpty();
            Lf3 lf32 = (Lf3) c58462jc.A0L(1846034550, Lf3.class, 1342072150);
            if (zIsEmpty) {
                if (lf32 != null) {
                    NxX nxX2 = new NxX();
                    nxX2.A00 = lf32;
                    nxY = nxX2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x.add((Object) nxY);
                }
                ImmutableList immutableListBuild2 = builderA0x.build();
                C48689NKq c48689NKq2 = lte.A09;
                ReceiptComponentControllerParams receiptComponentControllerParams2 = lte.A06;
                ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                c58462jcA0K = C18N.A0K(c58462jc, 1189201836, 149701293);
                if (c58462jcA0K != null) {
                    AbstractC36437HSs.A1Q(c48689NKq2.A02);
                    C48689NKq.A01(c48689NKq2, receiptComponentControllerParams2, builderA0x2, c58462jcA0K.A1K(-447446250, 96187451), str);
                }
                immutableListBuild = builderA0x2.build();
                receiptListView = (ReceiptListView) lte.A01;
                LJI lji = receiptListView.A02.A04;
                if (receiptListView.A01.getAdapter() == null) {
                    receiptListView.A01.setAdapter((ListAdapter) lji);
                }
                lji.setNotifyOnChange(false);
                lji.clear();
                lji.addAll(immutableListBuild2);
                AbstractC17590kg.A00(lji, -795273248);
                if (!immutableListBuild.isEmpty()) {
                    OUV ouv2 = lte.A01;
                    InterfaceC50520OWo interfaceC50520OWo = (InterfaceC50520OWo) ((AbstractC46871MTv) lte.A05.A00.get(mg5A01)).A02.get();
                    FbUserSession fbUserSession = lte.A08;
                    AnonymousClass066.A00(fbUserSession);
                    ImmutableList immutableListApA = interfaceC50520OWo.ApA(fbUserSession, (InterfaceC50840OfA) ((AbstractC46871MTv) lte.A05.A00.get(mg5A01)).A01.get(), immutableListBuild);
                    ReceiptListView receiptListView2 = (ReceiptListView) ouv2;
                    receiptListView2.A00.removeAllViews();
                    C4GG it = immutableListApA.iterator();
                    while (it.hasNext()) {
                        receiptListView2.A00.addView((View) it.next());
                    }
                }
            } else {
                if (lf32 != null) {
                    NxY nxY2 = new NxY();
                    nxY2.A00 = lf32;
                    nxY2.A01 = immutableListA0c;
                    nxY = nxY2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    builderA0x.add((Object) nxY);
                }
                ImmutableList immutableListBuild22 = builderA0x.build();
                C48689NKq c48689NKq22 = lte.A09;
                ReceiptComponentControllerParams receiptComponentControllerParams22 = lte.A06;
                ImmutableList.Builder builderA0x22 = AbstractC93734aB.A0x();
                c58462jcA0K = C18N.A0K(c58462jc, 1189201836, 149701293);
                if (c58462jcA0K != null) {
                }
                immutableListBuild = builderA0x22.build();
                receiptListView = (ReceiptListView) lte.A01;
                LJI lji2 = receiptListView.A02.A04;
                if (receiptListView.A01.getAdapter() == null) {
                }
                lji2.setNotifyOnChange(false);
                lji2.clear();
                lji2.addAll(immutableListBuild22);
                AbstractC17590kg.A00(lji2, -795273248);
                if (!immutableListBuild.isEmpty()) {
                }
            }
        }
        String strA0t2 = c58462jc.A0t(2031529524);
        if (strA0t2 == null || (c47819Mom = lte.A00) == null) {
            return;
        }
        LTN ltn = c47819Mom.A00;
        CallerContext callerContext = LTN.A09;
        if (!C18N.A1X(AbstractC36439HSu.A0X(ltn.A06), 36312651410249078L) || (lithoViewA0J = AbstractC22357AkI.A0J(ltn, R.id._name_removed__res_0x7f0b10ef)) == null) {
            return;
        }
        lithoViewA0J.setVisibility(0);
        C41681s6 c41681s6 = lithoViewA0J.A0A;
        C32729FaE c32729FaE = (C32729FaE) AbstractC165617oR.A0l(ltn, 101163);
        JYK jyk = c32729FaE.A04;
        jyk.A03 = "p2p_birthday_gifting";
        jyk.A01 = "receipt_animation_name";
        jyk.A02 = strA0t2;
        ((AbstractC41776JnM) c32729FaE.A01).A01 = LTN.A09;
        c32729FaE.A03 = new C23878BPf(ltn, 3);
        FbUserSession fbUserSession2 = ltn.A00;
        AnonymousClass066.A00(fbUserSession2);
        Context context = c41681s6.A0C;
        InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        C55J c55jA00 = c32729FaE.A04.A00();
        C53E c53eA06 = C53C.A06(c41681s6A0L);
        c53eA06.A2P(c55jA00.A06(fbUserSession2).A05);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        c53gA0E.A01(interfaceC84623wX);
        c53eA06.A2R(new C53F(c53gA0E));
        InterfaceC44586Kz6 interfaceC44586Kz6 = c32729FaE.A00;
        c53eA06.A2Q(interfaceC44586Kz6 != null ? new AnonymousClass547(interfaceC44586Kz6) : null);
        c53eA06.A2T(((AbstractC41776JnM) c32729FaE.A01).A01);
        c53eA06.A0R();
        c53eA06.A0q(100.0f);
        c53eA06.A0b(100.0f);
        c53eA06.A0a(800.0f);
        c53eA06.A0p(400.0f);
        c53eA06.A0D();
        ECI.A1N(c53eA06.A00, c41681s6, lithoViewA0J);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A08 = ECJ.A09(this);
    }

    public void A1X() {
        OUV ouv = this.A01;
        if (ouv != null) {
            ouv.BSX();
            ReceiptListView receiptListView = (ReceiptListView) this.A01;
            LoadingIndicatorView loadingIndicatorView = receiptListView.A03;
            String string = receiptListView.getContext().getString(2132023194);
            C49842O0u c49842O0u = new C49842O0u(receiptListView, 3);
            loadingIndicatorView.A0D = string;
            LoadingIndicatorView.A00(c49842O0u, loadingIndicatorView);
        }
    }

    public void A1Y(C47959MrA c47959MrA) {
        Activity activityA1Q;
        int iIntValue = c47959MrA.A01.intValue();
        if (iIntValue == 4) {
            A01();
        } else {
            if (iIntValue != 0 || (activityA1Q = A1Q()) == null) {
                return;
            }
            activityA1Q.setResult(-1);
            activityA1Q.finish();
        }
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        InterfaceC50840OfA interfaceC50840OfA = this.A03;
        AnonymousClass066.A00(this.A08);
        interfaceC50840OfA.Bqu();
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        int iA02 = C0DX.A02(-2052145321);
        super.onActivityCreated(bundle);
        this.A07 = (ExecutorService) C272118f.A01(16421);
        this.A05 = (MPI) AbstractC22356AkH.A0l(this, 132161);
        this.A04 = (LJI) AbstractC165617oR.A0l(this, 132157);
        this.A0A = (FW2) AbstractC165617oR.A0l(this, 98752);
        this.A09 = (C48689NKq) AbstractC165617oR.A0l(this, 132155);
        this.A0B = AbstractC44814L6t.A0d();
        ReceiptComponentControllerParams receiptComponentControllerParams = (ReceiptComponentControllerParams) requireArguments().getParcelable("extra_controller_params");
        this.A06 = receiptComponentControllerParams;
        MG5 mg5A01 = receiptComponentControllerParams.A01();
        InterfaceC50840OfA interfaceC50840OfA = (InterfaceC50840OfA) ((AbstractC46871MTv) this.A05.A00.get(mg5A01)).A01.get();
        this.A03 = interfaceC50840OfA;
        interfaceC50840OfA.D2e(this.A0D);
        this.A02 = (OUW) ((AbstractC46871MTv) this.A05.A00.get(mg5A01)).A00.get();
        LJI lji = this.A04;
        InterfaceC50520OWo interfaceC50520OWo = (InterfaceC50520OWo) ((AbstractC46871MTv) this.A05.A00.get(mg5A01)).A02.get();
        InterfaceC50840OfA interfaceC50840OfA2 = this.A03;
        lji.A00 = this;
        lji.A02 = interfaceC50520OWo;
        lji.A01 = interfaceC50840OfA2;
        ReceiptComponentControllerParams receiptComponentControllerParams2 = this.A06;
        C58462jc c58462jc = receiptComponentControllerParams2.A02;
        if (c58462jc != null) {
            A02(c58462jc, this, receiptComponentControllerParams2.A05);
        } else {
            A01();
        }
        C0DX.A08(2077012974, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        OUW ouw = this.A02;
        AnonymousClass066.A00(this.A08);
        ouw.Bo5(i, i2, intent);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-670338853);
        super.onDestroy();
        this.A0B.A02();
        C0DX.A08(1609583482, iA02);
    }
}

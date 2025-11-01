package com.facebook.bugreporter.imagepicker;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bugreporter.activity.bugreport.BugReportFragment;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fresco.vito.view.ImageViewWithAspectRatio;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.ListenableFuture;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaSource;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaType;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import p000X.AbstractC10740Re;
import p000X.AbstractC1286864n;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.AbstractC35491g3;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC47095McD;
import p000X.AbstractC76803hP;
import p000X.AnonymousClass001;
import p000X.AnonymousClass066;
import p000X.AnonymousClass469;
import p000X.C069708t;
import p000X.C06I;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C10E;
import p000X.C133746Pz;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C18O;
import p000X.C1CO;
import p000X.C1E6;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C27801Bb;
import p000X.C37311HnE;
import p000X.C37947I1r;
import p000X.C42282K1n;
import p000X.C48677NGu;
import p000X.C4GG;
import p000X.C53F;
import p000X.C53G;
import p000X.C5LL;
import p000X.C62082rd;
import p000X.C78303kQ;
import p000X.ECF;
import p000X.ECH;
import p000X.EnumC46610MHs;
import p000X.HTF;
import p000X.INI;
import p000X.InterfaceC162197iL;
import p000X.InterfaceC90234Iy;
import p000X.K09;
import p000X.K0A;
import p000X.KJI;
import p000X.KJX;
import p000X.N0R;
import p000X.ViewOnClickListenerC48818NbV;
import p000X.ViewOnTouchListenerC42255K0m;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class BugReporterImagePickerFragment extends C62082rd {
    public LinearLayout A00;
    public FbUserSession A01;
    public BugReporterImagePickerDoodleFragment A03;
    public N0R A04;
    public final AbstractC10740Re A06;
    public LithoView A05 = null;
    public BugReportFragment A02 = null;
    public final C0M4 A07 = new C27801Bb(this, 49494);

    public BugReporterImagePickerFragment() {
        this.A06 = ((C10E) ((C06I) C272118f.A01(3)).A01.get()).A08(new C42282K1n(this, 0), this, new C069708t());
    }

    private C37311HnE A01(Uri uri, View.OnClickListener onClickListener, View.OnClickListener onClickListener2, boolean z) throws Resources.NotFoundException {
        if (A1Q() == null) {
            ECH.A1T((C133746Pz) this.A07.get(), 2132019456);
            return null;
        }
        CallerContext callerContext = C37311HnE.A04;
        Context context = getContext();
        AnonymousClass066.A00(context);
        C37311HnE c37311HnE = new C37311HnE(context, null, 0);
        c37311HnE.A03 = false;
        View.inflate(c37311HnE.getContext(), C01932._name_removed__res_0x7f1e0298, c37311HnE);
        c37311HnE.A02 = (ImageViewWithAspectRatio) c37311HnE.requireViewById(R.id._name_removed__res_0x7f0b0a32);
        c37311HnE.A01 = AbstractC36436HSr.A0Q(c37311HnE, R.id._name_removed__res_0x7f0b0a31);
        ImageView imageViewA0Q = AbstractC36436HSr.A0Q(c37311HnE, R.id._name_removed__res_0x7f0b0a30);
        c37311HnE.A00 = imageViewA0Q;
        imageViewA0Q.setVisibility(4);
        ViewOnTouchListenerC42255K0m.A00(c37311HnE.A01, c37311HnE, 1);
        Resources resources = c37311HnE.getResources();
        int iA07 = AbstractC36436HSr.A07(resources);
        FrameLayout.LayoutParams layoutParamsA0a = AbstractC36437HSs.A0a();
        layoutParamsA0a.gravity = 48;
        layoutParamsA0a.setMargins(iA07, 0, iA07, 0);
        c37311HnE.setLayoutParams(layoutParamsA0a);
        AnonymousClass066.A00(this.A01);
        int dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190042);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190042);
        InterfaceC162197iL interfaceC162197iLA01 = C5LL.A01(uri, null);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        ((HTF) c53gA0E).A07 = new C78303kQ(dimensionPixelSize, dimensionPixelSize2);
        C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0E);
        CallerContext callerContext2 = C37311HnE.A04;
        AbstractC1286864n.A03(c37311HnE.A02, new C37947I1r(c37311HnE, 1), c53fA0G, interfaceC162197iLA01, callerContext2);
        c37311HnE.A01.setOnClickListener(onClickListener);
        c37311HnE.setOnClickListener(onClickListener2);
        if (!z) {
            return c37311HnE;
        }
        c37311HnE.A00.setVisibility(0);
        return c37311HnE;
    }

    public static void A02(final Uri uri, BugReporterImagePickerFragment bugReporterImagePickerFragment, final boolean z) {
        final BugReportAttachmentMediaType bugReportAttachmentMediaType;
        KJI kji;
        final String str;
        A04(bugReporterImagePickerFragment);
        final N0R n0r = bugReporterImagePickerFragment.A04;
        AnonymousClass066.A00(bugReporterImagePickerFragment.A01);
        final Context contextRequireContext = bugReporterImagePickerFragment.requireContext();
        BugReportFragment bugReportFragment = bugReporterImagePickerFragment.A02;
        C48677NGu c48677NGu = bugReportFragment != null ? bugReportFragment.A03 : new C48677NGu();
        KJX kjxA01 = KJX.A01(bugReporterImagePickerFragment, 3);
        final BugReportAttachmentMediaSource bugReportAttachmentMediaSource = BugReportAttachmentMediaSource.A07;
        if (n0r.A00(contextRequireContext, uri)) {
            z = false;
            c48677NGu.A0H.A00.add(bugReportAttachmentMediaSource);
            bugReportAttachmentMediaType = BugReportAttachmentMediaType.A05;
            kji = new KJI(c48677NGu, n0r, 1);
            str = ".mp4";
        } else {
            c48677NGu.A0F.A00.add(bugReportAttachmentMediaSource);
            bugReportAttachmentMediaType = BugReportAttachmentMediaType.A04;
            kji = new KJI(c48677NGu, n0r, 0);
            str = "";
        }
        n0r.A00.A03(EnumC46610MHs.A08);
        ListenableFuture listenableFutureSubmit = ((AnonymousClass469) n0r.A02.get()).submit(new Callable() { // from class: X.OHG
            @Override // java.util.concurrent.Callable
            public final Object call() throws IOException {
                N0R n0r2 = n0r;
                String str2 = str;
                boolean z2 = z;
                Context context = contextRequireContext;
                Uri uriFromFile = uri;
                String strA00 = AbstractC36434HSp.A00(185);
                BugReportAttachmentMediaType bugReportAttachmentMediaType2 = bugReportAttachmentMediaType;
                BugReportAttachmentMediaSource bugReportAttachmentMediaSource2 = bugReportAttachmentMediaSource;
                MQA mqa = null;
                try {
                    MQA mqaA00 = NNX.A00(AbstractC47095McD.A00().A08, AbstractC10760Rg.A0X("bug_report_image_", C18P.A0D(n0r2.A01), str2));
                    if (!z2) {
                        C0MD c0md = new C0MD();
                        C24750yX.A0I(context, uriFromFile);
                        C0MD.A05(context, uriFromFile, c0md, null, null);
                        uriFromFile = Uri.fromFile(c0md.A0A());
                    }
                    InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uriFromFile);
                    if (inputStreamOpenInputStream == null) {
                        throw AnonymousClass001.A0R("Input stream is null");
                    }
                    AbstractC112445Ot.A00(inputStreamOpenInputStream, mqaA00.A01);
                    Uri uri2 = mqaA00.A00;
                    C47R[] c47rArr = BugReportAttachment.A05;
                    BugReportAttachment bugReportAttachmentA00 = BugReportAttachment.Companion.A00(uri2, bugReportAttachmentMediaSource2, bugReportAttachmentMediaType2, strA00);
                    mqaA00.A01.close();
                    return bugReportAttachmentA00;
                } catch (Throwable th) {
                    if (0 != 0) {
                        mqa.A01.close();
                    }
                    throw th;
                }
            }
        });
        C0M4 c0m4 = n0r.A03;
        C1E6.A0C(c0m4, kji, listenableFutureSubmit);
        C1E6.A0C(c0m4, kjxA01, listenableFutureSubmit);
    }

    public static void A03(View view, BugReporterImagePickerFragment bugReporterImagePickerFragment, BugReportAttachment bugReportAttachment) {
        BugReportFragment bugReportFragment = bugReporterImagePickerFragment.A02;
        if (bugReportFragment != null) {
            C48677NGu c48677NGu = bugReportFragment.A03;
            List list = c48677NGu.A0w;
            if (list != null && !list.isEmpty()) {
                List list2 = c48677NGu.A0w;
                C24750yX.A0F(list2);
                if (bugReportAttachment == list2.get(0)) {
                    C48677NGu.A00(c48677NGu);
                }
                List list3 = c48677NGu.A0w;
                C24750yX.A0F(list3);
                list3.remove(bugReportAttachment);
            }
            C48677NGu c48677NGu2 = bugReporterImagePickerFragment.A02.A03;
            BugReportAttachmentMediaSource bugReportAttachmentMediaSource = bugReportAttachment.A00;
            C24750yX.A0G(bugReportAttachmentMediaSource, 0);
            c48677NGu2.A0G.A00.add(bugReportAttachmentMediaSource);
        }
        bugReporterImagePickerFragment.A00.removeView(view);
        A04(bugReporterImagePickerFragment);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A04(BugReporterImagePickerFragment bugReporterImagePickerFragment) {
        boolean z;
        LithoView lithoView = bugReporterImagePickerFragment.A05;
        if (lithoView != null) {
            LinearLayout linearLayout = bugReporterImagePickerFragment.A00;
            boolean z2 = false;
            boolean zA1U = C18O.A1U(linearLayout != null ? linearLayout.getChildCount() : 0, 3);
            if (bugReporterImagePickerFragment.A02 == null) {
                z = false;
            } else {
                ImmutableMap immutableMap = AbstractC47095McD.A00().A03;
                if (immutableMap == null) {
                    immutableMap = RegularImmutableMap.A03;
                    C24750yX.A0C(immutableMap);
                }
                if (!immutableMap.containsKey("effectId")) {
                    AnonymousClass066.A00(bugReporterImagePickerFragment.A01);
                    z = true;
                    if (!C18N.A1X(C1CO.A08(), 36314021502197782L)) {
                    }
                }
            }
            if (bugReporterImagePickerFragment.A02 != null) {
                ImmutableMap immutableMap2 = AbstractC47095McD.A00().A03;
                if (immutableMap2 == null) {
                    immutableMap2 = RegularImmutableMap.A03;
                    C24750yX.A0C(immutableMap2);
                }
                if (immutableMap2.containsKey("effectId")) {
                    z2 = true;
                }
            }
            AnonymousClass066.A00(bugReporterImagePickerFragment.A01);
            boolean zA1N = AnonymousClass001.A1N(C18N.A1X(C1CO.A08(), 36319553420082567L) ? 1 : 0);
            ViewOnClickListenerC48818NbV viewOnClickListenerC48818NbV = new ViewOnClickListenerC48818NbV(bugReporterImagePickerFragment, 42);
            ViewOnClickListenerC48818NbV viewOnClickListenerC48818NbV2 = new ViewOnClickListenerC48818NbV(bugReporterImagePickerFragment, 43);
            K09 k09A00 = K09.A00(bugReporterImagePickerFragment, 9);
            INI ini = new INI();
            ini.A03 = zA1U;
            ini.A06 = z;
            ini.A05 = z2;
            ini.A04 = zA1N;
            ini.A02 = viewOnClickListenerC48818NbV;
            ini.A01 = viewOnClickListenerC48818NbV2;
            ini.A00 = k09A00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(ini);
        }
    }

    public static void A05(BugReporterImagePickerFragment bugReporterImagePickerFragment, BugReportAttachment bugReportAttachment) {
        C37311HnE c37311HnEA01 = bugReporterImagePickerFragment.A01(bugReportAttachment.A00(), new K0A(bugReportAttachment, bugReporterImagePickerFragment, 5), new K0A(bugReportAttachment, bugReporterImagePickerFragment, 6), false);
        if (c37311HnEA01 != null) {
            bugReporterImagePickerFragment.A00.addView(c37311HnEA01);
            A04(bugReporterImagePickerFragment);
        }
    }

    public static void A06(BugReporterImagePickerFragment bugReporterImagePickerFragment, BugReportAttachment bugReportAttachment) {
        C37311HnE c37311HnEA01 = bugReporterImagePickerFragment.A01(bugReportAttachment.A00(), new K0A(bugReportAttachment, bugReporterImagePickerFragment, 7), null, true);
        if (c37311HnEA01 != null) {
            bugReporterImagePickerFragment.A00.addView(c37311HnEA01);
            A04(bugReporterImagePickerFragment);
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        BugReportFragment bugReportFragment;
        this.A01 = AbstractC35491g3.A00(this, (InterfaceC90234Iy) AbstractC76803hP.A0G(requireContext()));
        this.A04 = (N0R) AbstractC272018e.A05(132443);
        Fragment fragment = this.mParentFragment;
        Object context = getContext();
        if (fragment instanceof BugReportFragment) {
            bugReportFragment = (BugReportFragment) fragment;
        } else {
            if (!(context instanceof BugReportFragment)) {
                C18960nH.A0O("BugReporterImagePickerFragment", "BugReporterImagePickerFragment should be embedded in contexts that implement the ImagePickerContainer interface. Currently `%s`.", context != null ? context.toString() : StrictModeDI.empty);
                return;
            }
            bugReportFragment = (BugReportFragment) context;
        }
        this.A02 = bugReportFragment;
    }

    public /* synthetic */ void A1X(ActivityResult activityResult) {
        Intent intent = activityResult.A01;
        int i = activityResult.A00;
        super.onActivityResult(1, i, intent);
        if (i != -1 || intent == null || intent.getData() == null) {
            return;
        }
        A02(intent.getData(), this, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) throws Resources.NotFoundException {
        BugReportAttachment bugReportAttachment;
        int iA02 = C0DX.A02(-1351628395);
        super.onActivityCreated(bundle);
        BugReportFragment bugReportFragment = this.A02;
        ImmutableList immutableListA01 = bugReportFragment != null ? bugReportFragment.A03.A01() : ImmutableList.m410of();
        BugReportFragment bugReportFragment2 = this.A02;
        ImmutableList immutableListM410of = (bugReportFragment2 == null || (bugReportAttachment = bugReportFragment2.A03.A0J) == null) ? ImmutableList.m410of() : ImmutableList.m411of((Object) bugReportAttachment);
        BugReportFragment bugReportFragment3 = this.A02;
        ImmutableList immutableListA02 = bugReportFragment3 != null ? bugReportFragment3.A03.A02() : ImmutableList.m410of();
        if (!immutableListA01.isEmpty()) {
            C4GG it = immutableListA01.iterator();
            while (it.hasNext()) {
                A05(this, (BugReportAttachment) it.next());
            }
        }
        if (immutableListM410of != null && !immutableListM410of.isEmpty()) {
            Iterator<E> it2 = immutableListM410of.iterator();
            while (it2.hasNext()) {
                C37311HnE c37311HnEA01 = A01(((BugReportAttachment) it2.next()).A00(), K09.A00(this, 10), null, true);
                if (c37311HnEA01 != null) {
                    this.A00.addView(c37311HnEA01);
                    A04(this);
                }
            }
        }
        if (!immutableListA02.isEmpty()) {
            Iterator<E> it3 = immutableListA02.iterator();
            while (it3.hasNext()) {
                A06(this, (BugReportAttachment) it3.next());
            }
        }
        C0DX.A08(-257764313, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-147374977);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0297);
        this.A00 = (LinearLayout) viewA0C.requireViewById(R.id._name_removed__res_0x7f0b0a2e);
        this.A05 = AbstractC22352AkD.A0R(viewA0C, R.id._name_removed__res_0x7f0b0a2d);
        A04(this);
        C0DX.A08(344402365, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(708031823);
        BugReporterImagePickerDoodleFragment bugReporterImagePickerDoodleFragment = this.A03;
        if (bugReporterImagePickerDoodleFragment != null) {
            bugReporterImagePickerDoodleFragment.A01 = null;
        }
        super.onDestroy();
        C0DX.A08(-2062356905, iA02);
    }
}

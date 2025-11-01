package com.facebook.messaging.neue.nux.profilepic;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.animation.Animation;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.media.mediapicker.dialog.PickMediaDialogFragment;
import com.facebook.messaging.neue.nux.NuxFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import java.util.BitSet;
import p000X.AbstractC165617oR;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22357AkI;
import p000X.AbstractC272018e;
import p000X.AbstractC36437HSs;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC44814L6t;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass066;
import p000X.AnonymousClass469;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C113465Tw;
import p000X.C113475Ty;
import p000X.C186188pa;
import p000X.C24006BXf;
import p000X.C25462Bx0;
import p000X.C272118f;
import p000X.C27801Bb;
import p000X.C28146DNw;
import p000X.C46886MUs;
import p000X.C47706Mmq;
import p000X.C47772Mnw;
import p000X.C48017MsA;
import p000X.C93814aK;
import p000X.ECF;
import p000X.HTL;
import p000X.InterfaceC165107nL;
import p000X.InterfaceC83863v3;
import p000X.L9S;
import p000X.M0l;
import p000X.N3U;
import p000X.NMC;
import p000X.NON;
import p000X.QPG;
import p000X.TextureViewSurfaceTextureListenerC48793Nb6;
import p000X.ViewOnClickListenerC48818NbV;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class PartialNuxCameraFragment extends NuxFragment implements InterfaceC83863v3 {
    public Bitmap A00;
    public Bitmap A01;
    public View A02;
    public View A03;
    public View A04;
    public View A05;
    public View A06;
    public View A07;
    public View A08;
    public View A09;
    public Animation A0A;
    public FbUserSession A0B;
    public NON A0C;
    public QPG A0D;
    public C46886MUs A0E;
    public C93814aK A0F;
    public C186188pa A0G;
    public HTL A0H;
    public C0M4 A0I;
    public LithoView A0J;
    public N3U A0K;
    public InterfaceC165107nL A0L;
    public C113475Ty A0M;
    public C113465Tw A0N;
    public AnonymousClass469 A0O;
    public View A0P;
    public View A0Q;
    public ViewStub A0R;
    public final C0M4 A0W = AbstractC93744aC.A0G();
    public final C0M4 A0V = AbstractC44811L6q.A0C();
    public final NMC A0Z = (NMC) C272118f.A01(132367);
    public final C0M4 A0X = AbstractC44814L6t.A0J(this);
    public final L9S A0U = (L9S) C272118f.A01(131280);
    public final C0M4 A0Y = new C27801Bb(this, 49494);
    public final View.OnClickListener A0S = ViewOnClickListenerC48818NbV.A00(this, 91);
    public final View.OnClickListener A0T = ViewOnClickListenerC48818NbV.A00(this, 92);

    public static void A01(PartialNuxCameraFragment partialNuxCameraFragment) {
        InterfaceC165107nL interfaceC165107nL = partialNuxCameraFragment.A0L;
        AnonymousClass066.A00(interfaceC165107nL);
        interfaceC165107nL.AHd(new M0l(partialNuxCameraFragment, 4), "android.permission.CAMERA");
    }

    public static void A02(PartialNuxCameraFragment partialNuxCameraFragment) {
        partialNuxCameraFragment.A03.setVisibility(4);
        partialNuxCameraFragment.A0J.setVisibility(0);
        LithoView lithoView = partialNuxCameraFragment.A0J;
        C24006BXf c24006BXfA05 = C25462Bx0.A05(lithoView.A0A);
        FbUserSession fbUserSession = partialNuxCameraFragment.A0B;
        AnonymousClass066.A00(fbUserSession);
        c24006BXfA05.A01.A03 = fbUserSession;
        c24006BXfA05.A02.set(1);
        MigColorScheme migColorSchemeA0v = ECF.A0v(partialNuxCameraFragment.A0X);
        C25462Bx0 c25462Bx0 = c24006BXfA05.A01;
        c25462Bx0.A04 = migColorSchemeA0v;
        BitSet bitSet = c24006BXfA05.A02;
        bitSet.set(0);
        c25462Bx0.A02 = partialNuxCameraFragment.A0S;
        bitSet.set(3);
        c25462Bx0.A01 = partialNuxCameraFragment.A0T;
        bitSet.set(2);
        AbstractC88894Cm.A05(bitSet, c24006BXfA05.A03, 4);
        c24006BXfA05.A0D();
        lithoView.A10(c24006BXfA05.A01);
    }

    public static void A03(PartialNuxCameraFragment partialNuxCameraFragment, int i) {
        C46886MUs c46886MUs = partialNuxCameraFragment.A0E;
        AnonymousClass066.A00(c46886MUs);
        TextureView textureView = c46886MUs.A03.A01;
        if (textureView instanceof SurfaceView) {
            AbstractC165617oR.A11(textureView, AbstractC36437HSs.A0S(textureView).getColor(i, null));
        }
    }

    public static void A04(PartialNuxCameraFragment partialNuxCameraFragment, int i, int i2) {
        int iMin = Math.min(i, i2);
        AnonymousClass066.A00(partialNuxCameraFragment.A0D);
        Bitmap bitmapCreateBitmap = partialNuxCameraFragment.A01;
        if (bitmapCreateBitmap == null) {
            bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        } else if (bitmapCreateBitmap.getWidth() != i || bitmapCreateBitmap.getHeight() != i2) {
            bitmapCreateBitmap.recycle();
            bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        }
        partialNuxCameraFragment.A01 = bitmapCreateBitmap;
        AnonymousClass066.A00(partialNuxCameraFragment.A0D);
        Bitmap bitmapCreateBitmap2 = partialNuxCameraFragment.A00;
        if (bitmapCreateBitmap2 == null) {
            bitmapCreateBitmap2 = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        } else if (bitmapCreateBitmap2.getWidth() != iMin || bitmapCreateBitmap2.getHeight() != iMin) {
            bitmapCreateBitmap2.recycle();
            bitmapCreateBitmap2 = Bitmap.createBitmap(iMin, iMin, Bitmap.Config.ARGB_8888);
        }
        partialNuxCameraFragment.A00 = bitmapCreateBitmap2;
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        return "orca_nux_camera";
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        if (fragment instanceof PickMediaDialogFragment) {
            ((PickMediaDialogFragment) fragment).A08 = new C28146DNw(this, 5);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(2088035038);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, R.layout._name_removed__res_0x7f0e000f);
        C0DX.A08(892434599, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1882847125);
        super.onDestroy();
        Bitmap bitmap = this.A01;
        if (bitmap != null) {
            bitmap.recycle();
            this.A01 = null;
        }
        Bitmap bitmap2 = this.A00;
        if (bitmap2 != null) {
            bitmap2.recycle();
            this.A00 = null;
        }
        C0DX.A08(-59666843, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(877524875);
        super.onPause();
        NON non = this.A0C;
        AnonymousClass066.A00(non);
        non.A06();
        NON non2 = this.A0C;
        AnonymousClass066.A00(non2);
        non2.A05();
        C93814aK c93814aK = this.A0F;
        AnonymousClass066.A00(c93814aK);
        c93814aK.A05(-1);
        C0DX.A08(-1911264648, iA02);
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        C186188pa c186188pa = this.A0G;
        this.A0F = c186188pa.A00(AbstractC44810L6p.A04(this, c186188pa));
        this.A09 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0591);
        this.A02 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b03b1);
        this.A04 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b03c8);
        this.A06 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b03ca);
        this.A05 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b03c9);
        this.A0R = (ViewStub) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b03cf);
        this.A0P = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0921);
        this.A07 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b03bb);
        this.A0Q = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b164f);
        this.A08 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b08b8);
        this.A0J = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b00d5);
        this.A03 = AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b03b3);
        ViewOnClickListenerC48818NbV.A01(this.A0P, this, 93);
        ViewOnClickListenerC48818NbV.A01(this.A0Q, this, 94);
        ViewOnClickListenerC48818NbV.A01(this.A08, this, 95);
        HTL htl = this.A0H;
        AnonymousClass066.A00(htl);
        FbUserSession fbUserSession = this.A0B;
        AnonymousClass066.A00(fbUserSession);
        NON non = this.A0C;
        AnonymousClass066.A00(non);
        View view2 = this.A02;
        AbstractC272018e.A0F(htl);
        try {
            C46886MUs c46886MUs = new C46886MUs();
            c46886MUs.A01 = fbUserSession;
            c46886MUs.A05 = true;
            Preconditions.checkNotNull(non);
            c46886MUs.A02 = non;
            C48017MsA c48017MsA = new C48017MsA();
            c46886MUs.A03 = c48017MsA;
            Preconditions.checkNotNull(view2);
            c46886MUs.A00 = view2;
            c48017MsA.A02 = new C47706Mmq(c46886MUs);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            this.A0E = c46886MUs;
            ViewStub viewStub = this.A0R;
            C48017MsA c48017MsA2 = c46886MUs.A03;
            TextureView textureView = (TextureView) AbstractC44811L6q.A04(viewStub, C01932._name_removed__res_0x7f1e0699);
            c48017MsA2.A01 = textureView;
            textureView.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC48793Nb6(c48017MsA2));
            this.A0E.A04 = new C47772Mnw(this);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}

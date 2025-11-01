package p000X;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.avatar.avatarprofile.camera.view.ShutterButtonView;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.LinkedList;

/* renamed from: X.2By, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C48562By extends C62082rd {
    public static final String __redex_internal_original_name = "TakeCommunityProfilePictureFragment";
    public FrameLayout A00;
    public EnumC39923Ix6 A01;
    public Community A02;
    public View A03;
    public ImageView A04;
    public ImageView A05;
    public static final C865641e A0G = C865641e.A00();
    public static final EnumC45771zl A0F = EnumC45771zl.SIZE_32;
    public final C34921ew A06 = new C34921ew(this, __redex_internal_original_name);
    public final C0K4 A0E = AnonymousClass016.A01(new C22592AoB(this, 3));
    public final C0K4 A0D = AnonymousClass016.A01(C3c7.A00);
    public final C0K4 A0C = AnonymousClass016.A01(new C22592AoB(this, 2));
    public final C0K4 A0A = AnonymousClass016.A01(new C22592AoB(this, 1));
    public final C0K4 A0B = AnonymousClass016.A01(C3c6.A00);
    public final C0K4 A09 = AnonymousClass016.A01(new C22592AoB(this, 0));
    public final C273418w A07 = C273518x.A00(66041);
    public final C25826CEu A08 = new C25826CEu();

    public static final void A01(C48562By c48562By) {
        C0K4 c0k4 = c48562By.A0E;
        ((C93814aK) c0k4.getValue()).A05(1);
        if (((C93814aK) c0k4.getValue()).A01() == 1) {
            ((C93814aK) c0k4.getValue()).A02();
        }
    }

    public static final void A02(C48562By c48562By) {
        Drawable drawableA0T;
        int i;
        C0K4 c0k4 = c48562By.A09;
        int iIntValue = C41799Jnm.A0A[C18Q.A0B(c0k4).A00].intValue();
        boolean z = C18Q.A0B(c0k4).A04;
        ImageView imageView = c48562By.A05;
        if (imageView != null) {
            if (z) {
                i = 2132033870;
            } else if (iIntValue == 1) {
                i = 2132033872;
            } else {
                i = 2132033871;
                if (iIntValue == 2) {
                    i = 2132033869;
                }
            }
            imageView.setContentDescription(c48562By.getString(i));
        }
        ImageView imageView2 = c48562By.A05;
        if (imageView2 != null) {
            if (z) {
                drawableA0T = ((C45761zk) c48562By.A0B.getValue()).A0B(EnumC34131dQ.A3S, A0F, ((MigColorScheme) c48562By.A0A.getValue()).Ask());
            } else {
                drawableA0T = C62082rd.A0T(iIntValue != 1 ? iIntValue != 2 ? EnumC34131dQ.A3S : EnumC34131dQ.A3R : EnumC34131dQ.A3T, A0F, (C45761zk) c48562By.A0B.getValue(), c48562By.A0A);
            }
            imageView2.setImageDrawable(drawableA0T);
        }
    }

    public static final void A03(C48562By c48562By) {
        boolean z = C18Q.A0B(c48562By.A09).A05;
        int i = z ? 2132033874 : 2132033875;
        ImageView imageView = c48562By.A04;
        if (imageView != null) {
            imageView.setContentDescription(c48562By.getString(i));
        }
        ImageView imageView2 = c48562By.A04;
        if (imageView2 != null) {
            imageView2.setImageDrawable(C62082rd.A0T(z ? EnumC34131dQ.A5B : EnumC34131dQ.A5C, A0F, (C45761zk) c48562By.A0B.getValue(), c48562By.A0A));
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = AbstractC41092Jc1.A00(((C93814aK) this.A0E.getValue()).A01());
        ((C48552Bx) C273418w.A0D(this.A07)).A00 = new C29968E3j(this, 11);
        C18Q.A0B(this.A09).A02 = new C29968E3j(this, 12);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-415895615);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0794, viewGroup, false);
        C24750yX.A0C(viewInflate);
        C0DX.A08(1903249058, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1324673383);
        R7L r7l = C18Q.A0B(this.A09).A01;
        if (r7l == null) {
            C24750yX.A0O("liteCameraController");
            throw C0RU.createAndThrow();
        }
        r7l.destroy();
        ((C48552Bx) C273418w.A0D(this.A07)).A00 = null;
        this.A08.A00.clear();
        super.onDestroy();
        C0DX.A08(-714342088, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(117347518);
        super.onDestroyView();
        this.A03 = null;
        this.A00 = null;
        C0DX.A08(-1698994854, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1345670811);
        super.onPause();
        ((C93814aK) this.A0E.getValue()).A05(-1);
        C0DX.A08(390378922, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-364385774);
        super.onResume();
        if (((C48552Bx) C273418w.A0D(this.A07)).A01) {
            A01(this);
        }
        C0DX.A08(-2123286881, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        Parcelable parcelable = requireArguments().getParcelable("community");
        if (parcelable == null) {
            throw AnonymousClass001.A0O();
        }
        this.A02 = (Community) parcelable;
        View viewA0U = C62082rd.A0U(this, R.id._name_removed__res_0x7f0b03c8);
        ShutterButtonView shutterButtonView = (ShutterButtonView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b1492);
        final FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C0K4 c0k4 = this.A0B;
        C45761zk c45761zk = (C45761zk) c0k4.getValue();
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A2J;
        EnumC45771zl enumC45771zl = A0F;
        C0K4 c0k42 = this.A0A;
        Drawable drawableA0T = C62082rd.A0T(enumC34131dQ, enumC45771zl, c45761zk, c0k42);
        ImageView imageView = (ImageView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b0480);
        imageView.setImageDrawable(drawableA0T);
        imageView.setOnClickListener(new C3N6(view, 1));
        LinkedList linkedList = this.A08.A00;
        linkedList.add(imageView);
        Drawable drawableA0T2 = C62082rd.A0T(EnumC34131dQ.A1e, enumC45771zl, (C45761zk) c0k4.getValue(), c0k42);
        ImageView imageView2 = (ImageView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b08b7);
        imageView2.setImageDrawable(drawableA0T2);
        C62082rd.A0W(imageView2, this, 3);
        linkedList.add(imageView2);
        ImageView imageView3 = (ImageView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b08ac);
        this.A05 = imageView3;
        if (imageView3 != null) {
            linkedList.add(imageView3);
            C62082rd.A0W(imageView3, this, 4);
        }
        ImageView imageView4 = (ImageView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b07eb);
        this.A04 = imageView4;
        if (imageView4 != null) {
            linkedList.add(imageView4);
            C62082rd.A0W(imageView4, this, 5);
        }
        this.A00 = (FrameLayout) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b11f4);
        View viewA0U2 = C62082rd.A0U(this, R.id._name_removed__res_0x7f0b03b2);
        this.A03 = viewA0U2;
        C18P.A11(viewA0U2, (MigColorScheme) c0k42.getValue());
        viewA0U.setAlpha(0.8f);
        shutterButtonView.setOnClickListener(new C3N8(fbUserSessionA0L, this, 1));
        shutterButtonView.A00((MigColorScheme) c0k42.getValue());
        C0K4 c0k43 = this.A09;
        C18Q.A0B(c0k43).A03 = new C29968E3j(this, 13);
        FrameLayout frameLayout = this.A00;
        if (frameLayout != null) {
            C18Q.A0B(c0k43).A04(requireContext(), frameLayout);
        }
        A02(this);
        A03(this);
        view.post(new Runnable() { // from class: X.3Yx
            public static final String __redex_internal_original_name = "TakeCommunityProfilePictureFragment$onViewCreated$7";

            @Override // java.lang.Runnable
            public final void run() {
                C41799Jnm c41799JnmA0B = C18Q.A0B(this.A09);
                View view2 = view;
                int measuredWidth = view2.getMeasuredWidth();
                int measuredHeight = view2.getMeasuredHeight();
                R7L r7l = c41799JnmA0B.A01;
                if (r7l == null) {
                    C24750yX.A0O("liteCameraController");
                    throw C0RU.createAndThrow();
                }
                R7L.A00(r7l).D3N(measuredWidth, measuredHeight);
            }
        });
    }
}

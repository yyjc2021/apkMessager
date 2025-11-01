package p000X;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.fragment.app.FragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.smartcapture.capture.SelfieEvidence;
import com.facebook.smartcapture.p109ui.DefaultSelfieCaptureUi;
import com.facebook.smartcapture.p109ui.view.FaceCaptureProgressView;
import com.facebook.smartcapture.view.BaseSelfieCaptureActivity;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.List;

/* renamed from: X.FDq */
/* loaded from: classes7.dex */
public final class C32380FDq extends AbstractC32375FDl {
    public static final String __redex_internal_original_name = "DefaultSelfieReviewFragment";
    public Button A00;
    public FrameLayout A01;
    public ImageButton A02;
    public ImageView A03;
    public ImageView A04;
    public ImageView A05;
    public VideoView A06;
    public EnumC52172Pec A07 = EnumC52172Pec.A05;
    public C37103Hia A08;
    public FaceCaptureProgressView A09;
    public String A0A;
    public String A0B;
    public List A0C;
    public View A0D;
    public Button A0E;
    public DefaultSelfieCaptureUi A0F;
    public C32382FDs A0G;
    public boolean A0H;
    public EnumC39886IwV[] A0I;

    public static final void A01(View.OnClickListener onClickListener, C32380FDq c32380FDq) {
        FragmentActivity activity = c32380FDq.getActivity();
        if (activity != null) {
            View view = c32380FDq.A0D;
            if (view instanceof ViewGroup) {
                C24750yX.A0K(view, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup = (ViewGroup) view;
                List list = c32380FDq.A0C;
                C24750yX.A0F(list);
                list.clear();
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        childAt.setVisibility(8);
                        List list2 = c32380FDq.A0C;
                        C24750yX.A0F(list2);
                        list2.add(childAt);
                    }
                }
                if (c32380FDq.A0G == null) {
                    C32382FDs c32382FDs = new C32382FDs(activity);
                    Context context = c32382FDs.getContext();
                    LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e070c, (ViewGroup) c32382FDs, true);
                    C24750yX.A0C(context);
                    ECL.A0E(context, c32382FDs, R.id._name_removed__res_0x7f0b1390);
                    c32380FDq.A0G = c32382FDs;
                    ECI.A0C(c32382FDs, R.id._name_removed__res_0x7f0b1392).setText(AbstractC22354AkF.A0x(c32380FDq, 2132032599));
                    C32382FDs c32382FDs2 = c32380FDq.A0G;
                    C24750yX.A0F(c32382FDs2);
                    ECI.A0C(c32382FDs2, R.id._name_removed__res_0x7f0b1391).setText(AbstractC22354AkF.A0x(c32380FDq, 2132032598));
                    C32382FDs c32382FDs3 = c32380FDq.A0G;
                    C24750yX.A0F(c32382FDs3);
                    String strA0x = AbstractC22354AkF.A0x(c32380FDq, 2132032597);
                    TextView textViewA0C = ECI.A0C(c32382FDs3, R.id._name_removed__res_0x7f0b138f);
                    textViewA0C.setText(strA0x);
                    textViewA0C.setOnClickListener(onClickListener);
                }
                C32382FDs c32382FDs4 = c32380FDq.A0G;
                C24750yX.A0F(c32382FDs4);
                C37302Hmr c37302Hmr = new C37302Hmr(activity, c32382FDs4, AbstractC41984JtF.A01(activity, R.attr._name_removed__res_0x7f040b8f), false);
                C32382FDs c32382FDs5 = c32380FDq.A0G;
                C24750yX.A0F(c32382FDs5);
                String strA0x2 = AbstractC22354AkF.A0x(c32380FDq, 2132032596);
                ViewOnClickListenerC34509Gah viewOnClickListenerC34509GahA00 = ViewOnClickListenerC34509Gah.A00(c37302Hmr, 47);
                TextView textViewA0C2 = ECI.A0C(c32382FDs5, R.id._name_removed__res_0x7f0b138d);
                textViewA0C2.setText(strA0x2);
                textViewA0C2.setOnClickListener(viewOnClickListenerC34509GahA00);
                FrameLayout frameLayout = c32380FDq.A01;
                C24750yX.A0F(frameLayout);
                frameLayout.addView(c37302Hmr);
                c37302Hmr.A00 = ViewOnClickListenerC34509Gah.A00(c32380FDq, 48);
                FrameLayout frameLayout2 = c32380FDq.A01;
                C24750yX.A0F(frameLayout2);
                frameLayout2.setVisibility(0);
                c37302Hmr.A01();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1567128494);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0191, viewGroup, false);
        C0DX.A08(-639521729, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-1192833102);
        this.A09 = null;
        this.A05 = null;
        this.A06 = null;
        this.A02 = null;
        this.A04 = null;
        this.A0E = null;
        this.A00 = null;
        this.A03 = null;
        this.A08 = null;
        this.A01 = null;
        this.A0D = null;
        this.A0C = null;
        this.A0G = null;
        super.onDestroyView();
        C0DX.A08(1307752225, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-385098980);
        super.onResume();
        EnumC52172Pec enumC52172Pec = this.A07;
        if (enumC52172Pec == EnumC52172Pec.A02) {
            FaceCaptureProgressView faceCaptureProgressView = this.A09;
            C24750yX.A0F(faceCaptureProgressView);
            faceCaptureProgressView.setVisibility(8);
            ImageView imageView = this.A03;
            C24750yX.A0F(imageView);
            imageView.setVisibility(8);
            ImageView imageView2 = this.A04;
            C24750yX.A0F(imageView2);
            imageView2.setVisibility(0);
            Button button = this.A00;
            C24750yX.A0F(button);
            button.setVisibility(8);
            C41788JnZ c41788JnZ = ((AbstractC39022Ieu) this).A00;
            if (c41788JnZ != null) {
                Context contextRequireContext = requireContext();
                Drawable drawableA05 = c41788JnZ.A04().A05(contextRequireContext, SY2.A5E, EnumC40079Izt.SIZE_48, EnumC40081Izv.FILLED);
                C24750yX.A0C(drawableA05);
                drawableA05.setColorFilter(new PorterDuffColorFilter(AbstractC41984JtF.A01(contextRequireContext, R.attr._name_removed__res_0x7f040b90), PorterDuff.Mode.SRC_IN));
                ImageView imageView3 = this.A04;
                C24750yX.A0F(imageView3);
                imageView3.setImageDrawable(drawableA05);
            }
        } else if (enumC52172Pec == EnumC52172Pec.A03) {
            ImageView imageView4 = this.A03;
            C24750yX.A0F(imageView4);
            imageView4.setVisibility(8);
            VideoView videoView = this.A06;
            C24750yX.A0F(videoView);
            videoView.setVisibility(8);
            if (this.A0A == null && this.A0B != null) {
                VideoView videoView2 = this.A06;
                C24750yX.A0F(videoView2);
                videoView2.setVisibility(0);
                VideoView videoView3 = this.A06;
                C24750yX.A0F(videoView3);
                String str = this.A0B;
                C24750yX.A0F(str);
                videoView3.setVideoURI(Uri.fromFile(AnonymousClass001.A0G(str)));
                VideoView videoView4 = this.A06;
                C24750yX.A0F(videoView4);
                videoView4.seekTo(1);
            }
            ImageButton imageButton = this.A02;
            C24750yX.A0F(imageButton);
            imageButton.setVisibility(8);
            ImageView imageView5 = this.A05;
            C24750yX.A0F(imageView5);
            imageView5.setVisibility(0);
            ImageView imageView6 = this.A05;
            C24750yX.A0F(imageView6);
            imageView6.setAlpha(0.0f);
            ImageView imageView7 = this.A04;
            C24750yX.A0F(imageView7);
            imageView7.setVisibility(8);
        } else {
            VideoView videoView5 = this.A06;
            C24750yX.A0F(videoView5);
            videoView5.setVisibility(0);
            ImageView imageView8 = this.A05;
            C24750yX.A0F(imageView8);
            imageView8.setVisibility(0);
            ImageView imageView9 = this.A05;
            C24750yX.A0F(imageView9);
            imageView9.setAlpha(0.0f);
            ImageButton imageButton2 = this.A02;
            C24750yX.A0F(imageButton2);
            imageButton2.setVisibility(0);
            ECH.A1C(this.A04);
            C37103Hia c37103Hia = this.A08;
            if (c37103Hia != null) {
                c37103Hia.stop();
            }
            if (this.A0B != null) {
                VideoView videoView6 = this.A06;
                C24750yX.A0F(videoView6);
                String str2 = this.A0B;
                C24750yX.A0F(str2);
                videoView6.setVideoURI(Uri.fromFile(AnonymousClass001.A0G(str2)));
                VideoView videoView7 = this.A06;
                C24750yX.A0F(videoView7);
                videoView7.setOnPreparedListener(new C42114Jvh(this, 0));
                VideoView videoView8 = this.A06;
                C24750yX.A0F(videoView8);
                videoView8.seekTo(1);
                C41788JnZ c41788JnZ2 = ((AbstractC39022Ieu) this).A00;
                if (c41788JnZ2 != null) {
                    Drawable drawableA03 = c41788JnZ2.A04().A03(requireContext(), SY2.AFT);
                    if (drawableA03 != null) {
                        ImageButton imageButton3 = this.A02;
                        C24750yX.A0F(imageButton3);
                        imageButton3.setImageDrawable(drawableA03);
                    }
                }
                ImageButton imageButton4 = this.A02;
                C24750yX.A0F(imageButton4);
                ViewOnClickListenerC34509Gah.A02(imageButton4, this, 39);
                VideoView videoView9 = this.A06;
                C24750yX.A0F(videoView9);
                videoView9.setOnCompletionListener(new C42112Jvf(this, 1));
                if (this.A07 == EnumC52172Pec.A06) {
                    ImageButton imageButton5 = this.A02;
                    C24750yX.A0F(imageButton5);
                    imageButton5.callOnClick();
                }
            }
        }
        C0DX.A08(577527938, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        DefaultSelfieCaptureUi defaultSelfieCaptureUi;
        C24750yX.A0G(view, 0);
        Object activity = getActivity();
        C24750yX.A0F(activity);
        C24750yX.A0G(activity, 0);
        while (true) {
            defaultSelfieCaptureUi = null;
            if (activity == null) {
                break;
            }
            if (activity instanceof HMC) {
                defaultSelfieCaptureUi = ((BaseSelfieCaptureActivity) ((HMC) activity)).A06;
                break;
            }
            activity = activity instanceof ContextWrapper ? ((ContextWrapper) activity).getBaseContext() : null;
        }
        this.A0F = defaultSelfieCaptureUi;
        FaceCaptureProgressView faceCaptureProgressView = (FaceCaptureProgressView) view.requireViewById(R.id._name_removed__res_0x7f0b07fe);
        this.A09 = faceCaptureProgressView;
        C24750yX.A0F(faceCaptureProgressView);
        faceCaptureProgressView.A02 = true;
        faceCaptureProgressView.invalidate();
        this.A06 = (VideoView) view.requireViewById(R.id._name_removed__res_0x7f0b188e);
        this.A05 = (ImageView) view.requireViewById(R.id._name_removed__res_0x7f0b0c0d);
        this.A02 = (ImageButton) view.requireViewById(R.id._name_removed__res_0x7f0b0325);
        this.A03 = (ImageView) view.requireViewById(R.id._name_removed__res_0x7f0b0c0e);
        this.A04 = (ImageView) view.requireViewById(R.id._name_removed__res_0x7f0b0bf8);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            Parcelable parcelable = bundle2.getParcelable(AbstractC50862Ofx.A00(287));
            if (parcelable instanceof SelfieEvidence) {
                SelfieEvidence selfieEvidence = (SelfieEvidence) parcelable;
                this.A0A = selfieEvidence.A06;
                this.A0B = selfieEvidence.A07;
            }
            Serializable serializable = bundle2.getSerializable("review_type");
            if (serializable instanceof EnumC52172Pec) {
                this.A07 = (EnumC52172Pec) serializable;
            }
            String[] stringArray = bundle2.getStringArray("challenge");
            if (stringArray != null) {
                try {
                    int length = stringArray.length;
                    EnumC39886IwV[] enumC39886IwVArr = new EnumC39886IwV[length];
                    for (int i = 0; i < length; i++) {
                        String str = stringArray[i];
                        C24750yX.A0A(str);
                        enumC39886IwVArr[i] = EnumC39886IwV.valueOf(str);
                    }
                    this.A0I = enumC39886IwVArr;
                } catch (IllegalArgumentException unused) {
                    this.A0I = null;
                }
            }
            this.A0H = bundle2.getBoolean(AbstractC50862Ofx.A00(91));
        }
        ImageView imageView = (ImageView) AbstractC165617oR.A0B(view, R.id._name_removed__res_0x7f0b0bf4);
        C41788JnZ c41788JnZ = ((AbstractC39022Ieu) this).A00;
        imageView.setImageDrawable(c41788JnZ != null ? c41788JnZ.A02(requireContext()) : null);
        ViewOnClickListenerC34509Gah.A02(imageView, this, 40);
        if (this.A0I == null) {
            ECH.A1C(this.A03);
        } else {
            Property property = C37103Hia.A0C;
            Context contextRequireContext = requireContext();
            EnumC39886IwV[] enumC39886IwVArr2 = this.A0I;
            C24750yX.A0F(enumC39886IwVArr2);
            this.A08 = new C37103Hia(contextRequireContext, C0RG.A01, enumC39886IwVArr2);
            ImageView imageView2 = this.A03;
            C24750yX.A0F(imageView2);
            imageView2.setImageDrawable(this.A08);
        }
        ImageView imageView3 = this.A05;
        String str2 = this.A0A;
        HBV hbv = new HBV(this);
        if (imageView3 != null && str2 != null) {
            WeakReference weakReferenceA1C = AbstractC93734aB.A1C(imageView3);
            if (imageView3.getMeasuredWidth() == 0 || imageView3.getMeasuredHeight() == 0) {
                imageView3.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC34523Gav(hbv, str2, weakReferenceA1C));
            } else {
                Q7Y.A00(hbv, str2, weakReferenceA1C);
            }
        }
        Button button = (Button) view.requireViewById(R.id._name_removed__res_0x7f0b032b);
        this.A0E = button;
        C24750yX.A0F(button);
        ViewOnClickListenerC34509Gah.A02(button, this, 41);
        Button button2 = (Button) view.requireViewById(R.id._name_removed__res_0x7f0b0327);
        this.A00 = button2;
        C24750yX.A0F(button2);
        ViewOnClickListenerC34509Gah.A02(button2, this, 42);
        JFI.A00(ECI.A0C(view, R.id._name_removed__res_0x7f0b17be), ECI.A0C(view, R.id._name_removed__res_0x7f0b17b8));
        requireContext();
        View viewRequireViewById = view.requireViewById(R.id._name_removed__res_0x7f0b08a6);
        C24750yX.A0C(viewRequireViewById);
        ViewParent parent = viewRequireViewById.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(viewRequireViewById);
        }
        if (this.A0H) {
            this.A0D = view;
            this.A01 = (FrameLayout) view.requireViewById(R.id._name_removed__res_0x7f0b138e);
            this.A0C = AnonymousClass001.A0t();
            View viewRequireViewById2 = view.requireViewById(R.id._name_removed__res_0x7f0b0bf6);
            C24750yX.A0C(viewRequireViewById2);
            viewRequireViewById2.setVisibility(0);
            ViewOnClickListenerC34509Gah.A02(viewRequireViewById2, this, 44);
            ViewOnClickListenerC34509Gah.A02(imageView, this, 46);
        }
    }
}

package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Html;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.smartcapture.p109ui.ResourcesButton;
import com.facebook.smartcapture.p109ui.ResourcesTextView;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes10.dex */
public class P4f extends AbstractC51818P4g {
    public static final String __redex_internal_original_name = "DefaultPhotoReviewFragment";
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04 = 1.0f;
    public int A05 = -1;
    public Bitmap A06;
    public ScaleGestureDetector A07;
    public View A08;
    public ViewGroup A09;
    public FrameLayout A0A;
    public FrameLayout A0B;
    public FrameLayout A0C;
    public ImageView A0D;
    public ImageView A0E;
    public ImageView A0F;
    public ImageView A0G;
    public ImageView A0H;
    public ImageView A0I;
    public LinearLayout A0J;
    public ProgressBar A0K;
    public RelativeLayout A0L;
    public ResourcesButton A0M;
    public ResourcesButton A0N;
    public ResourcesTextView A0O;
    public ResourcesTextView A0P;
    public ResourcesTextView A0Q;
    public ResourcesTextView A0R;
    public ResourcesTextView A0S;
    public EOS A0T;
    public C37302Hmr A0U;
    public String A0V;
    public String A0W;
    public ArrayList A0X;
    public boolean A0Y;
    public boolean A0Z;
    public Point[] A0a;
    public PeF A0b;
    public EnumC52163Pdr A0c;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-631015450);
        C24750yX.A0G(layoutInflater, 0);
        ViewGroup viewGroup2 = (ViewGroup) layoutInflater.inflate(C01932._name_removed__res_0x7f1e018e, viewGroup, false);
        this.A0B = (FrameLayout) layoutInflater.inflate(C01932._name_removed__res_0x7f1e0645, viewGroup2, false);
        C0DX.A08(386002183, iA02);
        return viewGroup2;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(869798615);
        super.onDestroyView();
        this.A0A = null;
        this.A0T = null;
        this.A0X = null;
        this.A08 = null;
        C0DX.A08(289513727, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(373062709);
        super.onStart();
        if (this.A06 == null) {
            C53032Yd c53032YdA03 = C53032Yd.A03(new RYD(this, 26), C53032Yd.A0C);
            C36496HVp c36496HVp = new C36496HVp(this, 2);
            C53032Yd.A00(null, new C3NR(c36496HVp, c53032YdA03, 0), c53032YdA03, C53032Yd.A0B);
        }
        C0DX.A08(-769808181, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        View.OnClickListener viewOnClickListenerC54169QxZ;
        Drawable drawableA03;
        Drawable drawableA02;
        ImageView imageView;
        ImageView imageView2;
        EnumC52163Pdr enumC52163Pdr;
        ResourcesButton resourcesButton;
        int i;
        C24750yX.A0G(view, 0);
        this.A09 = (ViewGroup) view;
        this.A0D = (ImageView) view.requireViewById(R.id._name_removed__res_0x7f0b0c09);
        this.A0F = (ImageView) view.requireViewById(R.id._name_removed__res_0x7f0b0c0a);
        this.A0K = (ProgressBar) view.requireViewById(R.id._name_removed__res_0x7f0b10fb);
        FrameLayout frameLayout = this.A0B;
        C24750yX.A0F(frameLayout);
        this.A0G = (ImageView) frameLayout.requireViewById(R.id._name_removed__res_0x7f0b0c0b);
        this.A0E = (ImageView) view.requireViewById(R.id._name_removed__res_0x7f0b0bf4);
        FrameLayout frameLayout2 = this.A0B;
        C24750yX.A0F(frameLayout2);
        this.A0H = (ImageView) frameLayout2.requireViewById(R.id._name_removed__res_0x7f0b0c0c);
        this.A0J = (LinearLayout) view.requireViewById(R.id._name_removed__res_0x7f0b0caf);
        this.A0Q = (ResourcesTextView) view.findViewById(R.id._name_removed__res_0x7f0b17b6);
        this.A0R = (ResourcesTextView) view.requireViewById(R.id._name_removed__res_0x7f0b17b7);
        this.A0O = (ResourcesTextView) view.requireViewById(R.id._name_removed__res_0x7f0b17b4);
        this.A0P = (ResourcesTextView) view.requireViewById(R.id._name_removed__res_0x7f0b17b5);
        this.A0C = (FrameLayout) view.requireViewById(R.id._name_removed__res_0x7f0b08aa);
        this.A0M = (ResourcesButton) view.requireViewById(R.id._name_removed__res_0x7f0b0326);
        this.A0N = (ResourcesButton) view.requireViewById(R.id._name_removed__res_0x7f0b0328);
        this.A0L = (RelativeLayout) view.requireViewById(R.id._name_removed__res_0x7f0b1340);
        this.A0I = (ImageView) view.requireViewById(R.id._name_removed__res_0x7f0b0c0f);
        this.A0S = (ResourcesTextView) view.requireViewById(R.id._name_removed__res_0x7f0b17b9);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A0Y = bundle2.getBoolean("is_cancel_confirmation_action_sheet_enabled");
            this.A0b = (PeF) bundle2.getSerializable("capture_mode");
            this.A0c = (EnumC52163Pdr) bundle2.getSerializable("capture_stage");
            this.A0W = bundle2.getString("sync_feedback_error");
            this.A0V = bundle2.getString("photo_file_path");
            Parcelable[] parcelableArray = bundle2.getParcelableArray("skewed_crop_points");
            if (parcelableArray != null) {
                this.A0a = (Point[]) Arrays.copyOf(parcelableArray, parcelableArray.length, Point[].class);
            }
        }
        PeF peF = this.A0b;
        if (peF != null && (enumC52163Pdr = this.A0c) != null) {
            if (peF == PeF.A04 && enumC52163Pdr == EnumC52163Pdr.A03) {
                resourcesButton = this.A0M;
                C24750yX.A0F(resourcesButton);
                i = R.string._name_removed__res_0x7f140185;
            } else {
                ECH.A1C(this.A0P);
                resourcesButton = this.A0M;
                C24750yX.A0F(resourcesButton);
                i = R.string._name_removed__res_0x7f1400f5;
            }
            resourcesButton.setText(i);
        }
        Context contextRequireContext = requireContext();
        C41788JnZ c41788JnZ = ((AbstractC39022Ieu) this).A00;
        if (c41788JnZ != null) {
            Drawable drawableA022 = c41788JnZ.A02(requireContext());
            if (drawableA022 != null && (imageView2 = this.A0E) != null) {
                imageView2.setImageDrawable(drawableA022);
            }
            C41788JnZ c41788JnZ2 = ((AbstractC39022Ieu) this).A00;
            if (c41788JnZ2 != null && (drawableA02 = c41788JnZ2.A02(requireContext())) != null && (imageView = this.A0H) != null) {
                imageView.setImageDrawable(drawableA02);
            }
            Drawable drawableA05 = c41788JnZ.A04().A05(contextRequireContext, SY2.AGq, EnumC40079Izt.SIZE_20, EnumC40081Izv.FILLED);
            ImageView imageView3 = this.A0F;
            if (drawableA05 != null) {
                C24750yX.A0F(imageView3);
                imageView3.setImageDrawable(drawableA05);
            } else {
                ECH.A1C(imageView3);
            }
            if (this.A0W != null && (drawableA03 = c41788JnZ.A04().A03(contextRequireContext, SY2.A56)) != null) {
                ImageView imageView4 = this.A0I;
                C24750yX.A0F(imageView4);
                imageView4.setImageDrawable(drawableA03);
            }
        }
        ViewOnClickListenerC54169QxZ viewOnClickListenerC54169QxZ2 = new ViewOnClickListenerC54169QxZ(this, 16);
        ResourcesButton resourcesButton2 = this.A0N;
        C24750yX.A0F(resourcesButton2);
        resourcesButton2.setOnClickListener(viewOnClickListenerC54169QxZ2);
        boolean z = this.A0Y;
        ImageView imageView5 = this.A0E;
        if (z) {
            C24750yX.A0F(imageView5);
            viewOnClickListenerC54169QxZ = new ViewOnClickListenerC34509Gah(this, 36);
        } else {
            C24750yX.A0F(imageView5);
            viewOnClickListenerC54169QxZ = new ViewOnClickListenerC54169QxZ(this, 12);
        }
        imageView5.setOnClickListener(viewOnClickListenerC54169QxZ);
        ImageView imageView6 = this.A0D;
        C24750yX.A0F(imageView6);
        ViewOnClickListenerC54169QxZ.A00(imageView6, this, 13);
        FrameLayout frameLayout3 = this.A0B;
        C24750yX.A0F(frameLayout3);
        ViewOnClickListenerC54169QxZ.A00(frameLayout3.requireViewById(R.id._name_removed__res_0x7f0b0c0c), this, 14);
        ResourcesButton resourcesButton3 = this.A0M;
        C24750yX.A0F(resourcesButton3);
        ViewOnClickListenerC54169QxZ.A00(resourcesButton3, this, 15);
        String str = this.A0W;
        if (str != null) {
            ResourcesTextView resourcesTextView = this.A0R;
            C24750yX.A0F(resourcesTextView);
            resourcesTextView.setVisibility(8);
            ResourcesTextView resourcesTextView2 = this.A0O;
            C24750yX.A0F(resourcesTextView2);
            resourcesTextView2.setVisibility(8);
            ResourcesTextView resourcesTextView3 = this.A0P;
            C24750yX.A0F(resourcesTextView3);
            resourcesTextView3.setVisibility(8);
            ResourcesButton resourcesButton4 = this.A0N;
            C24750yX.A0F(resourcesButton4);
            resourcesButton4.setVisibility(8);
            RelativeLayout relativeLayout = this.A0L;
            C24750yX.A0F(relativeLayout);
            relativeLayout.setVisibility(0);
            ResourcesTextView resourcesTextView4 = this.A0S;
            C24750yX.A0F(resourcesTextView4);
            resourcesTextView4.setText(Html.fromHtml(str, 0));
            ResourcesButton resourcesButton5 = this.A0M;
            C24750yX.A0F(resourcesButton5);
            resourcesButton5.setText(R.string._name_removed__res_0x7f14012e);
        }
        LinearLayout linearLayout = this.A0J;
        C24750yX.A0F(linearLayout);
        linearLayout.post(new RNN(this));
        Context contextRequireContext2 = requireContext();
        ProgressBar progressBar = this.A0K;
        C24750yX.A0F(progressBar);
        AbstractC41984JtF.A03(contextRequireContext2, progressBar, R.attr._name_removed__res_0x7f040b74);
        Context contextRequireContext3 = requireContext();
        TypedValue typedValue = new TypedValue();
        contextRequireContext3.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f0407d4, typedValue, false);
        if (typedValue.data != 0) {
            ECH.A1C(this.A0Q);
        }
        TypedValue typedValue2 = new TypedValue();
        contextRequireContext3.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f0407d3, typedValue2, false);
        if (typedValue2.data != 0) {
            ResourcesTextView resourcesTextView5 = this.A0R;
            C24750yX.A0F(resourcesTextView5);
            resourcesTextView5.setGravity(49);
            ResourcesTextView resourcesTextView6 = this.A0O;
            C24750yX.A0F(resourcesTextView6);
            resourcesTextView6.setGravity(49);
            ResourcesTextView resourcesTextView7 = this.A0P;
            C24750yX.A0F(resourcesTextView7);
            resourcesTextView7.setGravity(49);
        }
        TypedValue typedValue3 = new TypedValue();
        contextRequireContext3.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f0407d5, typedValue3, true);
        CharSequence charSequence = typedValue3.string;
        if (charSequence != null && charSequence.length() != 0) {
            ResourcesTextView resourcesTextView8 = this.A0R;
            C24750yX.A0F(resourcesTextView8);
            resourcesTextView8.setText(charSequence);
        }
        TypedValue typedValue4 = new TypedValue();
        contextRequireContext3.getTheme().resolveAttribute(R.attr._name_removed__res_0x7f0407d2, typedValue4, true);
        CharSequence charSequence2 = typedValue4.string;
        if (charSequence2 != null && charSequence2.length() != 0) {
            ResourcesTextView resourcesTextView9 = this.A0O;
            C24750yX.A0F(resourcesTextView9);
            resourcesTextView9.setText(charSequence2);
        }
        if (super.A03 != null) {
            ViewGroup viewGroup = this.A09;
            C24750yX.A0F(viewGroup);
            viewGroup.removeView(this.A0C);
        }
        this.A0X = AnonymousClass001.A0t();
        this.A08 = view;
        this.A0A = (FrameLayout) view.findViewById(R.id._name_removed__res_0x7f0b138e);
    }
}

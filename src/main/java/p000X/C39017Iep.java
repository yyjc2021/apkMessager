package p000X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.smartcapture.components.ContourView;
import com.facebook.smartcapture.components.DottedAlignmentView;
import com.facebook.smartcapture.components.RectDetectionVisualizerView;
import com.facebook.smartcapture.docauth.CaptureState;
import com.facebook.smartcapture.logging.IdCaptureLogger;
import com.facebook.smartcapture.p109ui.PhotoRequirementsView;
import com.facebook.smartcapture.p109ui.TextTipView;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.Iep, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public class C39017Iep extends P4d {
    public static final String __redex_internal_original_name = "DefaultCaptureOverlayFragment";
    public ObjectAnimator A00;
    public View A01;
    public Button A02;
    public ImageButton A03;
    public ImageView A04;
    public LinearLayout A05;
    public ProgressBar A06;
    public ProgressBar A07;
    public ProgressBar A08;
    public TextView A09;
    public ContourView A0A;
    public RectDetectionVisualizerView A0B;
    public PhotoRequirementsView A0C;
    public TextTipView A0D;
    public final View.OnClickListener A0F = new K07(this, 45);
    public final Animator.AnimatorListener A0E = new HUM(this, 15);

    public static void A01(Drawable drawable, Object obj, Map map) {
        J2L j2l = new J2L();
        j2l.A00 = drawable;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        map.put(obj, j2l);
    }

    public void A02(CharSequence charSequence) {
        if (!(this instanceof ViewOnLayoutChangeListenerC39016Ieo)) {
            ContourView contourView = this.A0A;
            if (contourView != null) {
                contourView.post(new KVC(this, charSequence));
                return;
            }
            return;
        }
        LithoView lithoView = ((ViewOnLayoutChangeListenerC39016Ieo) this).A00;
        if (lithoView != null) {
            C187868si c187868si = new C187868si(charSequence, 26);
            EnumC36988Hgc enumC36988Hgc = EnumC36988Hgc.A05;
            C38407IKe c38407IKe = new C38407IKe();
            c38407IKe.A00 = enumC36988Hgc;
            c38407IKe.A01 = c187868si;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A10(c38407IKe);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(753185334);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0188, false);
        PhotoRequirementsView photoRequirementsView = new PhotoRequirementsView(requireContext(), null);
        photoRequirementsView.setId(R.id._name_removed__res_0x7f0b1139);
        ((ViewGroup) viewA0F).addView(photoRequirementsView, new C125605vf(-1, -1));
        C0DX.A08(36369608, iA02);
        return viewA0F;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1078982505);
        super.onPause();
        ContourView contourView = this.A0A;
        C24750yX.A0F(contourView);
        DottedAlignmentView dottedAlignmentView = contourView.A0C;
        dottedAlignmentView.post(new RunnableC42964KSq(dottedAlignmentView));
        C0DX.A08(-282832122, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-2052897385);
        super.onResume();
        RectDetectionVisualizerView rectDetectionVisualizerView = this.A0B;
        C24750yX.A0F(rectDetectionVisualizerView);
        rectDetectionVisualizerView.postInvalidate();
        C0DX.A08(-2008896361, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        PhotoRequirementsView photoRequirementsView;
        C24750yX.A0G(view, 0);
        this.A04 = AbstractC36436HSr.A0Q(view, R.id._name_removed__res_0x7f0b0bf4);
        this.A0A = (ContourView) view.requireViewById(R.id._name_removed__res_0x7f0b05ac);
        this.A0D = (TextTipView) view.requireViewById(R.id._name_removed__res_0x7f0b16aa);
        this.A0B = (RectDetectionVisualizerView) view.requireViewById(R.id._name_removed__res_0x7f0b12c4);
        this.A03 = (ImageButton) view.requireViewById(R.id._name_removed__res_0x7f0b0329);
        this.A06 = (ProgressBar) view.requireViewById(R.id._name_removed__res_0x7f0b10f9);
        this.A07 = (ProgressBar) view.requireViewById(R.id._name_removed__res_0x7f0b10fc);
        this.A08 = (ProgressBar) view.requireViewById(R.id._name_removed__res_0x7f0b10fd);
        this.A01 = view.requireViewById(R.id._name_removed__res_0x7f0b09d1);
        this.A05 = (LinearLayout) view.requireViewById(R.id._name_removed__res_0x7f0b0cac);
        this.A02 = (Button) view.requireViewById(R.id._name_removed__res_0x7f0b031e);
        this.A09 = AbstractC165607oQ.A0B(view, R.id._name_removed__res_0x7f0b17a4);
        if (this instanceof ViewOnLayoutChangeListenerC39016Ieo) {
            C41788JnZ c41788JnZ = ((AbstractC39022Ieu) this).A00;
            if (c41788JnZ != null && (photoRequirementsView = this.A0C) != null) {
                photoRequirementsView.A00(c41788JnZ, C01932._name_removed__res_0x7f1e010c, C01932._name_removed__res_0x7f1e010b, super.A05, false);
            }
        } else {
            PhotoRequirementsView photoRequirementsView2 = (PhotoRequirementsView) view.requireViewById(R.id._name_removed__res_0x7f0b1139);
            this.A0C = photoRequirementsView2;
            C41788JnZ c41788JnZ2 = ((AbstractC39022Ieu) this).A00;
            if (c41788JnZ2 != null && photoRequirementsView2 != null) {
                photoRequirementsView2.A00(c41788JnZ2, C01932._name_removed__res_0x7f1e0643, C01932._name_removed__res_0x7f1e0642, super.A05, super.A04);
            }
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) AbstractC165617oR.A0B(view, R.id._name_removed__res_0x7f0b046a);
        C4Np c4Np = new C4Np();
        c4Np.A0A(constraintLayout);
        if (AbstractC36438HSt.A05(requireContext()) < 2.0f) {
            C4Np.A04(c4Np, R.id._name_removed__res_0x7f0b09d1).A03.A0u = AbstractC36435HSq.A0J(AbstractC93744aC.A05(this), 2132344937);
        }
        c4Np.A08(constraintLayout);
        ImageView imageView = this.A04;
        C24750yX.A0F(imageView);
        K07.A01(imageView, this, 46);
        View view2 = this.A01;
        if (view2 == null) {
            C24750yX.A0O("helpButton");
            throw C0RU.createAndThrow();
        }
        view2.setOnClickListener(this.A0F);
        ImageButton imageButton = this.A03;
        C24750yX.A0F(imageButton);
        K07.A01(imageButton, this, 47);
        Button button = this.A02;
        C24750yX.A0F(button);
        button.setOnClickListener(new ViewOnClickListenerC54169QxZ(this, 11));
        ProgressBar progressBar = this.A08;
        C24750yX.A0F(progressBar);
        progressBar.setProgress(0);
        ProgressBar progressBar2 = this.A08;
        C24750yX.A0F(progressBar2);
        progressBar2.setMax(100);
        ProgressBar progressBar3 = this.A08;
        C24750yX.A0K(progressBar3, "null cannot be cast to non-null type android.widget.ProgressBar");
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        // fill-array-data instruction
        iArrA1Z[0] = 0;
        iArrA1Z[1] = 100;
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(progressBar3, "progress", iArrA1Z);
        this.A00 = objectAnimatorOfInt;
        C24750yX.A0F(objectAnimatorOfInt);
        objectAnimatorOfInt.setStartDelay(500L);
        ObjectAnimator objectAnimator = this.A00;
        C24750yX.A0F(objectAnimator);
        objectAnimator.setDuration(2000L);
        InterfaceC55939Rsq interfaceC55939Rsq = super.A01;
        if (interfaceC55939Rsq != null) {
            interfaceC55939Rsq.BXv();
        }
        RectDetectionVisualizerView rectDetectionVisualizerView = this.A0B;
        C24750yX.A0F(rectDetectionVisualizerView);
        rectDetectionVisualizerView.setVisibility(8);
        TextTipView textTipView = this.A0D;
        C24750yX.A0F(textTipView);
        textTipView.setVisibility(8);
        if (super.A05 || super.A04) {
            ImageButton imageButton2 = this.A03;
            C24750yX.A0F(imageButton2);
            imageButton2.setVisibility(8);
            ProgressBar progressBar4 = this.A07;
            C24750yX.A0F(progressBar4);
            progressBar4.setVisibility(8);
            ProgressBar progressBar5 = this.A08;
            C24750yX.A0F(progressBar5);
            progressBar5.setVisibility(8);
        }
        TextTipView textTipView2 = this.A0D;
        if (textTipView2 != null) {
            C41788JnZ c41788JnZ3 = ((AbstractC39022Ieu) this).A00;
            C24750yX.A0F(c41788JnZ3);
            IdCaptureLogger idCaptureLogger = super.A02;
            C24750yX.A0G(c41788JnZ3, 0);
            textTipView2.A00 = idCaptureLogger;
            ImageView imageView2 = textTipView2.A01;
            Context contextA0B = AbstractC93734aB.A0B(textTipView2);
            K4Z k4zA04 = c41788JnZ3.A04();
            SY2 sy2 = SY2.A4M;
            EnumC40081Izv enumC40081Izv = EnumC40081Izv.FILLED;
            imageView2.setImageDrawable(k4zA04.A03(contextA0B, sy2));
            AbstractC41984JtF.A01(contextA0B, R.attr._name_removed__res_0x7f040b74);
            K4Z k4zA042 = c41788JnZ3.A04();
            SY2 sy22 = SY2.AIM;
            EnumC40079Izt enumC40079Izt = EnumC40079Izt.SIZE_20;
            Drawable drawableA05 = k4zA042.A05(contextA0B, sy22, enumC40079Izt, enumC40081Izv);
            Map map = textTipView2.A05;
            A01(drawableA05, Integer.valueOf(CaptureState.MANUAL_CAPTURE.ordinal()), map);
            A01(drawableA05, Integer.valueOf(CaptureState.ID_TYPE_DETECTION.ordinal()), map);
            AbstractC41984JtF.A01(contextA0B, R.attr._name_removed__res_0x7f040ba4);
            A01(c41788JnZ3.A04().A05(contextA0B, SY2.A59, enumC40079Izt, enumC40081Izv), Integer.valueOf(CaptureState.ID_FOUND.ordinal()), map);
            AbstractC41984JtF.A01(contextA0B, R.attr._name_removed__res_0x7f040b90);
            A01(c41788JnZ3.A04().A05(contextA0B, SY2.ALG, enumC40079Izt, enumC40081Izv), Integer.valueOf(CaptureState.HOLDING_STEADY.ordinal()), map);
            A01(null, Integer.valueOf(CaptureState.CAPTURING_AUTOMATIC.ordinal()), map);
            map.put(Integer.valueOf(CaptureState.CAPTURING_MANUAL.ordinal()), AbstractC93744aC.A0h(map, CaptureState.CAPTURING_AUTOMATIC.ordinal()));
        }
        Context contextRequireContext = requireContext();
        ProgressBar progressBar6 = this.A06;
        C24750yX.A0F(progressBar6);
        AbstractC41984JtF.A03(contextRequireContext, progressBar6, R.attr._name_removed__res_0x7f040b77);
        Context contextRequireContext2 = requireContext();
        ProgressBar progressBar7 = this.A07;
        C24750yX.A0F(progressBar7);
        AbstractC41984JtF.A03(contextRequireContext2, progressBar7, R.attr._name_removed__res_0x7f040b74);
    }
}

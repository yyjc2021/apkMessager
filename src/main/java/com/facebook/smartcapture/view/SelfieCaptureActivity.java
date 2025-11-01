package com.facebook.smartcapture.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import android.util.Property;
import android.view.InflateException;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$layout.C01932;
import com.facebook.smartcapture.capture.DefaultEvidenceRecorderProvider;
import com.facebook.smartcapture.capture.SelfieEvidence;
import com.facebook.smartcapture.config.ChallengeProvider;
import com.facebook.smartcapture.facetracker.FaceTrackerModelsProvider;
import com.facebook.smartcapture.facetracker.FbTrackerProvider;
import com.facebook.smartcapture.flow.SelfieCaptureConfig;
import com.facebook.smartcapture.logging.InMemoryLogger;
import com.facebook.smartcapture.logging.SelfieCaptureLogger;
import com.facebook.smartcapture.logging.SelfieCaptureStep;
import com.facebook.smartcapture.p109ui.ResourcesProgressBar;
import com.facebook.smartcapture.p109ui.view.ArrowHintView;
import com.facebook.smartcapture.p109ui.view.FaceCaptureProgressView;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC08940Hq;
import p000X.AbstractC165597oP;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22359AkK;
import p000X.AbstractC36434HSp;
import p000X.AbstractC36437HSs;
import p000X.AbstractC39018Ieq;
import p000X.AbstractC44815L6u;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0ID;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1DO;
import p000X.C24750yX;
import p000X.C36896Hf6;
import p000X.C37236Hl2;
import p000X.C37437Hqd;
import p000X.C39024Iew;
import p000X.C39319Imt;
import p000X.C3EW;
import p000X.C42669KGn;
import p000X.C51407Osf;
import p000X.C52457Pnh;
import p000X.C52597Pq4;
import p000X.C52767Pt3;
import p000X.C52801Ptc;
import p000X.C53473QIx;
import p000X.C53481QJg;
import p000X.C54507R8q;
import p000X.C54508R8r;
import p000X.C55367Rgg;
import p000X.CountDownTimerC37144HjO;
import p000X.DialogInterfaceOnClickListenerC48749NQv;
import p000X.EnumC39886IwV;
import p000X.EnumC52172Pec;
import p000X.HandlerC51359Orf;
import p000X.Hh4;
import p000X.InterfaceC55915RsI;
import p000X.KVD;
import p000X.O03;
import p000X.QPL;
import p000X.QQD;
import p000X.R2L;
import p000X.RX9;
import p000X.S2M;
import p000X.ViewOnClickListenerC54169QxZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class SelfieCaptureActivity extends BaseSelfieCaptureActivity implements InterfaceC55915RsI, View.OnLayoutChangeListener {
    public FrameLayout A00;
    public C51407Osf A01;
    public C52801Ptc A02;
    public R2L A03;
    public C37437Hqd A04;
    public AbstractC39018Ieq A05;
    public FrameLayout A06;

    public static final void A03(Context context, RectF rectF, int i, int i2) {
        C24750yX.A0G(rectF, 1);
        float dimension = context.getResources().getDimension(C01882._name_removed__res_0x7f190004) + context.getResources().getDimension(2132344832);
        float dimension2 = context.getResources().getDimension(C01882._name_removed__res_0x7f190063) + dimension;
        float dimension3 = context.getResources().getDimension(C01882._name_removed__res_0x7f190063) + dimension;
        float f = i;
        float fMin = Math.min(f - (dimension2 * 2.0f), i2 - dimension3) / 2.0f;
        float f2 = f / 2.0f;
        rectF.set(f2 - fMin, dimension3, f2 + fMin, dimension3 + fMin + fMin);
    }

    public static final void A0A(SelfieEvidence selfieEvidence, SelfieCaptureActivity selfieCaptureActivity) {
        if (selfieCaptureActivity.A2e().A07 == EnumC52172Pec.A04) {
            selfieCaptureActivity.A2i(selfieEvidence);
            return;
        }
        SelfieCaptureConfig selfieCaptureConfigA2e = selfieCaptureActivity.A2e();
        SelfieCaptureStep selfieCaptureStep = SelfieCaptureStep.CAPTURE;
        Intent intent = new Intent(selfieCaptureActivity, (Class<?>) SelfieReviewActivity.class);
        intent.putExtra("selfie_capture_config", selfieCaptureConfigA2e);
        intent.putExtra("selfie_evidence", selfieEvidence);
        SelfieCaptureLogger.Companion.setIntentPreviousStep(intent, selfieCaptureStep);
        selfieCaptureActivity.A2h(intent, SelfieCaptureStep.CONFIRMATION);
    }

    public static final boolean A0C(Fragment fragment) {
        return fragment.mRemoving || fragment.mDetached || fragment.getActivity() == null || fragment.mView == null || !fragment.isAdded();
    }

    @Override // p000X.InterfaceC55915RsI
    public C52767Pt3 B25() {
        AbstractC39018Ieq abstractC39018Ieq = this.A05;
        if (abstractC39018Ieq != null) {
            return ((C39024Iew) abstractC39018Ieq).A0J;
        }
        C24750yX.A0O("cameraOverlayFragment");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC55915RsI
    public void CFf(Integer num) {
        C24750yX.A0G(num, 0);
        AbstractC39018Ieq abstractC39018Ieq = this.A05;
        String str = "cameraOverlayFragment";
        if (abstractC39018Ieq == null) {
            C24750yX.A0O(str);
        } else {
            if (A0C(abstractC39018Ieq)) {
                return;
            }
            C39024Iew c39024Iew = (C39024Iew) abstractC39018Ieq;
            Context context = c39024Iew.getContext();
            if (context != null) {
                int iIntValue = num.intValue();
                if (iIntValue != 1) {
                    ResourcesProgressBar resourcesProgressBar = c39024Iew.A08;
                    if (iIntValue != 2) {
                        if (resourcesProgressBar != null) {
                            resourcesProgressBar.setVisibility(8);
                        }
                        C24750yX.A0O("loadingView");
                    } else {
                        if (resourcesProgressBar != null) {
                            resourcesProgressBar.setVisibility(8);
                            new AlertDialog.Builder(context).setTitle(R.string._name_removed__res_0x7f140169).setMessage(R.string._name_removed__res_0x7f140167).setNegativeButton(R.string._name_removed__res_0x7f140141, new DialogInterfaceOnClickListenerC48749NQv(c39024Iew.getActivity(), 68)).show();
                        }
                        C24750yX.A0O("loadingView");
                    }
                } else {
                    ResourcesProgressBar resourcesProgressBar2 = c39024Iew.A08;
                    if (resourcesProgressBar2 != null) {
                        resourcesProgressBar2.setVisibility(0);
                    }
                    C24750yX.A0O("loadingView");
                }
            }
            if (num == C0RG.A0N) {
                R2L r2l = this.A03;
                if (r2l != null) {
                    WeakReference weakReferenceA1C = AbstractC93734aB.A1C(r2l);
                    View view = new View(this);
                    view.setId(R.id._name_removed__res_0x7f0b032a);
                    view.setFocusable(false);
                    view.setFocusableInTouchMode(false);
                    ViewOnClickListenerC54169QxZ.A00(view, weakReferenceA1C, 17);
                    view.setScaleX(0.001f);
                    view.setScaleY(0.001f);
                    FrameLayout frameLayout = this.A00;
                    if (frameLayout != null) {
                        frameLayout.addView(view, new ViewGroup.LayoutParams(1, 1));
                        return;
                    }
                    str = "parentContainer";
                }
                C24750yX.A0O(str);
            } else {
                if (num != C0RG.A0C) {
                    return;
                }
                R2L r2l2 = this.A03;
                if (r2l2 != null) {
                    r2l2.A05();
                    return;
                }
            }
            str = "presenter";
            C24750yX.A0O(str);
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC55915RsI
    public void CWK(EnumC39886IwV enumC39886IwV) throws Resources.NotFoundException {
        C24750yX.A0G(enumC39886IwV, 0);
        AbstractC39018Ieq abstractC39018Ieq = this.A05;
        String str = "cameraOverlayFragment";
        if (abstractC39018Ieq != null) {
            if (A0C(abstractC39018Ieq)) {
                return;
            }
            C39024Iew c39024Iew = (C39024Iew) abstractC39018Ieq;
            ArrowHintView arrowHintView = c39024Iew.A09;
            if (arrowHintView == null) {
                str = "arrowHintView";
            } else {
                arrowHintView.A01(enumC39886IwV);
                c39024Iew.A07 = enumC39886IwV;
                C39024Iew.A01(enumC39886IwV, c39024Iew);
                C39024Iew.A02(enumC39886IwV, c39024Iew, c39024Iew.A0D);
                HelpButton helpButton = c39024Iew.A0C;
                if (helpButton != null) {
                    helpButton.A04.removeCallbacks(helpButton.A05);
                    return;
                }
                str = "helpButton";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC55915RsI
    public void CWL(EnumC39886IwV enumC39886IwV, EnumC39886IwV enumC39886IwV2, Runnable runnable) throws Resources.NotFoundException {
        String str;
        Animator animator;
        AnimatorSet animatorSet;
        C24750yX.A0G(enumC39886IwV, 0);
        AbstractC39018Ieq abstractC39018Ieq = this.A05;
        String str2 = "cameraOverlayFragment";
        if (abstractC39018Ieq != null) {
            if (A0C(abstractC39018Ieq)) {
                return;
            }
            C39024Iew c39024Iew = (C39024Iew) abstractC39018Ieq;
            if (c39024Iew.A0J.A02) {
                C37236Hl2 c37236Hl2 = c39024Iew.A0B;
                if (c37236Hl2 != null) {
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c37236Hl2, (Property<C37236Hl2, Float>) C37236Hl2.A0D, 0.0f, 1.0f);
                    objectAnimatorOfFloat.addListener(new Hh4(runnable, c37236Hl2, 3));
                    objectAnimatorOfFloat.setDuration(250L);
                    AbstractC36437HSs.A1A(objectAnimatorOfFloat);
                    animatorSet = objectAnimatorOfFloat;
                    C0ID.A00(animatorSet);
                    return;
                }
                runnable.run();
                return;
            }
            C39024Iew.A02(null, c39024Iew, c39024Iew.A0D);
            if (enumC39886IwV2 != null) {
                ArrowHintView arrowHintView = c39024Iew.A09;
                if (arrowHintView != null) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.setDuration(212L);
                    ImageView imageView = arrowHintView.A01;
                    if (imageView == null) {
                        str = "arrow";
                    } else {
                        Property property = View.ALPHA;
                        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) property, 0.0f);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        str = "checkView";
                        ImageView imageView2 = arrowHintView.A02;
                        if (imageView2 != null) {
                            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) View.SCALE_X, 0.3f, 1.0f);
                            C24750yX.A0C(objectAnimatorOfFloat3);
                            arrayListA0t.add(objectAnimatorOfFloat3);
                            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) View.SCALE_Y, 0.3f, 1.0f);
                            C24750yX.A0C(objectAnimatorOfFloat4);
                            arrayListA0t.add(objectAnimatorOfFloat4);
                            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageView2, (Property<ImageView, Float>) property, 0.0f, 1.0f);
                            C24750yX.A0C(objectAnimatorOfFloat5);
                            arrayListA0t.add(objectAnimatorOfFloat5);
                            AnimatorSet animatorSet3 = new AnimatorSet();
                            animatorSet3.playTogether(arrayListA0t);
                            animatorSet2.playTogether(objectAnimatorOfFloat2, animatorSet3);
                            animatorSet2.addListener(new C36896Hf6((Object) arrowHintView, 22));
                            ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(125L);
                            FaceCaptureProgressView faceCaptureProgressView = c39024Iew.A0A;
                            str2 = "captureProgressView";
                            if (faceCaptureProgressView != null) {
                                Property property2 = FaceCaptureProgressView.A0J;
                                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(faceCaptureProgressView, (Property<FaceCaptureProgressView, Float>) property2, 0.0f);
                                AbstractC36437HSs.A1A(objectAnimatorOfFloat6);
                                FaceCaptureProgressView faceCaptureProgressView2 = c39024Iew.A0A;
                                if (faceCaptureProgressView2 != null) {
                                    ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(faceCaptureProgressView2, (Property<FaceCaptureProgressView, Float>) property2, 1.0f);
                                    objectAnimatorOfFloat7.setInterpolator(new AccelerateInterpolator());
                                    AnimatorSet animatorSet4 = new AnimatorSet();
                                    animatorSet4.playSequentially((Animator[]) Arrays.copyOf(new Animator[]{objectAnimatorOfFloat6, objectAnimatorOfFloat7}, 2));
                                    AnimatorSet duration2 = animatorSet4.setDuration(250L);
                                    ArrowHintView arrowHintView2 = c39024Iew.A09;
                                    if (arrowHintView2 != null) {
                                        KVD kvd = new KVD(runnable, AbstractC93734aB.A1C(arrowHintView2));
                                        ArrowHintView arrowHintView3 = c39024Iew.A09;
                                        if (arrowHintView3 != null) {
                                            if (arrowHintView3.getVisibility() != 0) {
                                                C39024Iew.A01(enumC39886IwV2, c39024Iew);
                                                arrowHintView3.A01(enumC39886IwV2);
                                                Animator animatorOfFloat = ValueAnimator.ofFloat(0.0f);
                                                C24750yX.A0C(animatorOfFloat);
                                                animator = animatorOfFloat;
                                            } else {
                                                ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(arrowHintView3, (Property<ArrowHintView, Float>) property, 0.0f);
                                                objectAnimatorOfFloat8.addListener(new S2M(5, enumC39886IwV2, arrowHintView3, c39024Iew, kvd));
                                                ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(arrowHintView3, (Property<ArrowHintView, Float>) property, 1.0f);
                                                AnimatorSet animatorSet5 = new AnimatorSet();
                                                animatorSet5.playSequentially(objectAnimatorOfFloat8, objectAnimatorOfFloat9);
                                                animatorSet5.setDuration(250L);
                                                animator = animatorSet5;
                                            }
                                            AnimatorSet animatorSet6 = new AnimatorSet();
                                            animatorSet6.playTogether((Animator[]) Arrays.copyOf(new Animator[]{animator, duration2}, 2));
                                            Animator[] animatorArr = {animatorSet2, duration, animatorSet6};
                                            AnimatorSet animatorSet7 = new AnimatorSet();
                                            animatorSet7.playSequentially((Animator[]) Arrays.copyOf(animatorArr, 3));
                                            animatorSet = animatorSet7;
                                            C0ID.A00(animatorSet);
                                            return;
                                        }
                                    }
                                    C24750yX.A0O("arrowHintView");
                                }
                            }
                            C24750yX.A0O(str2);
                        }
                    }
                    C24750yX.A0O(str);
                } else {
                    C24750yX.A0O("arrowHintView");
                }
            }
            runnable.run();
            return;
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }

    @Override // com.facebook.smartcapture.view.BaseSelfieCaptureActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i == 1) {
            if (i2 == -1) {
                setResult(i2, intent);
                finish();
            } else if (i2 == 1003) {
                onBackPressed();
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            window.addFlags(128);
        }
    }

    @Override // com.facebook.smartcapture.view.BaseSelfieCaptureActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        String str;
        AbstractC08940Hq.A00(this);
        R2L r2l = this.A03;
        if (r2l == null) {
            str = "presenter";
        } else {
            r2l.A05();
            if (this.A05 != null) {
                super.onBackPressed();
                return;
            }
            str = "cameraOverlayFragment";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00f7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01f7  */
    @Override // com.facebook.smartcapture.view.BaseSelfieCaptureActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        AbstractC39018Ieq abstractC39018Ieq;
        String string;
        String string2;
        String string3;
        String str;
        O03 o03;
        R2L r2l;
        FbTrackerProvider fbTrackerProvider;
        FaceTrackerModelsProvider faceTrackerModelsProvider;
        AbstractC39018Ieq abstractC39018Ieq2;
        String str2;
        AbstractC39018Ieq abstractC39018Ieq3;
        int i;
        O03 o032;
        O03 o033;
        C53481QJg c53481QJg;
        int iA00 = C0DX.A00(1021090856);
        if (AbstractC44815L6u.A1T(this)) {
            super.onCreate(bundle);
            setContentView(C01932._name_removed__res_0x7f1e070b);
            this.A06 = (FrameLayout) findViewById(android.R.id.content).requireViewById(R.id._name_removed__res_0x7f0b03c3);
            FrameLayout frameLayout = (FrameLayout) findViewById(android.R.id.content).requireViewById(R.id._name_removed__res_0x7f0b08a9);
            this.A00 = frameLayout;
            if (frameLayout == null) {
                str2 = "parentContainer";
            } else {
                frameLayout.addOnLayoutChangeListener(this);
                String string4 = null;
                if (super.A06 == null) {
                    str = "SmartCaptureUi is null";
                } else {
                    if (A2e().A05 != null) {
                        try {
                            abstractC39018Ieq = (AbstractC39018Ieq) C39024Iew.class.newInstance();
                            this.A05 = abstractC39018Ieq;
                        } catch (IllegalAccessException | InstantiationException e) {
                            A2j(e.getMessage(), e);
                        }
                        if (abstractC39018Ieq != null) {
                            C52767Pt3 c52767Pt3 = ((C39024Iew) abstractC39018Ieq).A0J;
                            O03 o034 = super.A01;
                            boolean zA1V = false;
                            if (o034 != null) {
                                String str3 = A2e().A0S;
                                C24750yX.A0C(str3);
                                zA1V = AbstractC165627oS.A1V(o034.A01(str3, false) ? 1 : 0);
                            }
                            c52767Pt3.A02 = zA1V;
                            ChallengeProvider challengeProvider = A2e().A05;
                            if (challengeProvider != null) {
                                AbstractC39018Ieq abstractC39018Ieq4 = this.A05;
                                if (abstractC39018Ieq4 != null) {
                                    C52767Pt3 c52767Pt32 = ((C39024Iew) abstractC39018Ieq4).A0J;
                                    List listUnmodifiableList = Collections.unmodifiableList(challengeProvider.A03);
                                    C24750yX.A0C(listUnmodifiableList);
                                    List list = c52767Pt32.A01;
                                    list.clear();
                                    list.addAll(listUnmodifiableList);
                                }
                            }
                            Bundle bundle2 = A2e().A03;
                            AbstractC39018Ieq abstractC39018Ieq5 = this.A05;
                            if (abstractC39018Ieq5 != null) {
                                String str4 = A2e().A0T;
                                if (bundle2 != null) {
                                    string = bundle2.getString("challenge_use_case");
                                    string2 = bundle2.getString("av_session_id");
                                    string3 = bundle2.getString("flow_id");
                                    string4 = bundle2.getString("product_surface");
                                } else {
                                    string = null;
                                    string2 = null;
                                    string3 = null;
                                }
                                boolean z = A2e().A0a;
                                Bundle bundleA0G = C18N.A0G();
                                if (str4 != null) {
                                    bundleA0G.putString("IgSessionManager.SESSION_TOKEN_KEY", str4);
                                }
                                if (string != null) {
                                    bundleA0G.putString("challenge_use_case", string);
                                }
                                if (string2 != null) {
                                    bundleA0G.putString("av_session_id", string2);
                                }
                                if (string3 != null) {
                                    bundleA0G.putString("flow_id", string3);
                                }
                                if (string4 != null) {
                                    bundleA0G.putString("product_surface", string4);
                                }
                                bundleA0G.putBoolean(AbstractC36434HSp.A00(400), z);
                                abstractC39018Ieq5.setArguments(bundleA0G);
                                C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
                                AbstractC39018Ieq abstractC39018Ieq6 = this.A05;
                                if (abstractC39018Ieq6 != null) {
                                    c0a7A0F.A0P(abstractC39018Ieq6, R.id._name_removed__res_0x7f0b03cb);
                                    c0a7A0F.A06();
                                    this.A04 = (C37437Hqd) C37437Hqd.class.newInstance();
                                    ChallengeProvider challengeProvider2 = A2e().A05;
                                    C24750yX.A0F(challengeProvider2);
                                    C52801Ptc c52801Ptc = this.A02;
                                    SelfieCaptureConfig selfieCaptureConfigA2e = A2e();
                                    o03 = super.A01;
                                    SelfieCaptureLogger selfieCaptureLoggerA00 = BaseSelfieCaptureActivity.A00(this);
                                    C18O.A1P(challengeProvider2, 2, selfieCaptureLoggerA00);
                                    r2l = new R2L();
                                    r2l.A0A = challengeProvider2;
                                    r2l.A0D = selfieCaptureConfigA2e;
                                    r2l.A0C = o03;
                                    r2l.A0F = selfieCaptureLoggerA00;
                                    WeakReference weakReferenceA1C = AbstractC93734aB.A1C(this);
                                    r2l.A0P = weakReferenceA1C;
                                    r2l.A0E = new InMemoryLogger(selfieCaptureLoggerA00);
                                    WeakReference weakReferenceA1C2 = AbstractC93734aB.A1C(this);
                                    r2l.A0Q = weakReferenceA1C2;
                                    r2l.A0R = AbstractC93734aB.A1C(c52801Ptc);
                                    r2l.A0M = C0RG.A00;
                                    r2l.A06 = -1;
                                    C52597Pq4 c52597Pq4 = null;
                                    r2l.A0O = AbstractC93734aB.A1C(null);
                                    fbTrackerProvider = selfieCaptureConfigA2e.A0C;
                                    if (o03 != null) {
                                        String str5 = selfieCaptureConfigA2e.A0S;
                                        C24750yX.A0C(str5);
                                        String strBGV = O03.A00(o03).BGV(C1DO.A0A, "", 18863642393707378L);
                                        C24750yX.A0C(strBGV);
                                        if ((strBGV.length() == 0 || C18O.A0w(strBGV, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0).contains(str5)) && O03.A00(o03).Ac4(18300692440229299L)) {
                                            faceTrackerModelsProvider = selfieCaptureConfigA2e.A0B;
                                        }
                                        if (fbTrackerProvider != null || faceTrackerModelsProvider == null) {
                                            r2l.A0H = null;
                                            r2l.A0I = null;
                                        } else {
                                            QQD qqd = new QQD();
                                            qqd.A08 = weakReferenceA1C2;
                                            qqd.A07 = weakReferenceA1C;
                                            qqd.A04 = fbTrackerProvider;
                                            qqd.A03 = faceTrackerModelsProvider;
                                            qqd.A02 = o03;
                                            qqd.A05 = selfieCaptureLoggerA00;
                                            qqd.A01 = AnonymousClass001.A09();
                                            qqd.A06 = fbTrackerProvider.A00;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            r2l.A0H = qqd;
                                            HandlerC51359Orf handlerC51359Orf = new HandlerC51359Orf(Looper.getMainLooper());
                                            handlerC51359Orf.A02 = AbstractC93734aB.A1C(r2l);
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            r2l.A0I = handlerC51359Orf;
                                        }
                                        r2l.A0K = new C53473QIx();
                                        r2l.A08 = 300L;
                                        r2l.A0G = selfieCaptureConfigA2e.A0Y ? new C54508R8r() : new C54507R8q();
                                        if (o03 != null) {
                                            String str6 = selfieCaptureConfigA2e.A0S;
                                            C24750yX.A0C(str6);
                                            if (o03.A01(str6, true)) {
                                                c53481QJg = new C53481QJg();
                                                c53481QJg.A00 = this;
                                                c53481QJg.A02 = r2l;
                                                c53481QJg.A03 = this;
                                                c53481QJg.A01 = AnonymousClass001.A09();
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            } else {
                                                c53481QJg = null;
                                            }
                                            r2l.A0J = c53481QJg;
                                        } else {
                                            r2l.A0J = null;
                                        }
                                        boolean z2 = true;
                                        if (C18O.A1Y(r2l.A0D.A0I, true) || ((o033 = r2l.A0C) != null && O03.A00(o033).Ac4(18297887828611793L))) {
                                            abstractC39018Ieq2 = this.A05;
                                            if (abstractC39018Ieq2 != null) {
                                                C42669KGn c42669KGn = ((C39024Iew) abstractC39018Ieq2).A0K;
                                                C24750yX.A0G(c42669KGn, 1);
                                                c52597Pq4 = new C52597Pq4();
                                                c52597Pq4.A03 = c42669KGn;
                                                c52597Pq4.A02 = r2l;
                                                c52597Pq4.A01 = new CountDownTimerC37144HjO(c52597Pq4);
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                r2l.A0L = c52597Pq4;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                this.A03 = r2l;
                                                abstractC39018Ieq3 = this.A05;
                                                if (abstractC39018Ieq3 != null) {
                                                    C42669KGn c42669KGn2 = ((C39024Iew) abstractC39018Ieq3).A0K;
                                                    if (!C18O.A1Y(r2l.A0D.A0I, true) && ((o032 = r2l.A0C) == null || !O03.A00(o032).Ac4(18297887828611793L))) {
                                                        z2 = false;
                                                    }
                                                    c42669KGn2.A01 = z2;
                                                    Resources resources = super.A00;
                                                    if (this.A05 != null) {
                                                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                        AnonymousClass001.A1J(arrayListA0t, R.string._name_removed__res_0x7f140183);
                                                        AnonymousClass001.A1J(arrayListA0t, R.string._name_removed__res_0x7f14016c);
                                                        AnonymousClass001.A1J(arrayListA0t, R.string._name_removed__res_0x7f140158);
                                                        if (resources != null) {
                                                            try {
                                                                if (C3EW.A00(resources)) {
                                                                    Configuration configuration = new Configuration(AbstractC165617oR.A0A(this));
                                                                    configuration.setLocale(Locale.ENGLISH);
                                                                    Resources resourcesA0F = C18N.A0F(createConfigurationContext(configuration));
                                                                    Iterator it = arrayListA0t.iterator();
                                                                    while (it.hasNext()) {
                                                                        int iA08 = C18P.A08(it);
                                                                        String strA0k = AbstractC93744aC.A0k(resources, iA08);
                                                                        String strA0k2 = AbstractC93744aC.A0k(resourcesA0F, iA08);
                                                                        if (strA0k.equals(strA0k2)) {
                                                                            String language = resources.getConfiguration().locale.getLanguage();
                                                                            C24750yX.A0C(language);
                                                                            HashMap mapA0w = AnonymousClass001.A0w();
                                                                            mapA0w.put("str", strA0k2);
                                                                            mapA0w.put("lang", language);
                                                                            BaseSelfieCaptureActivity.A00(this).logEvent("locale_mismatch", mapA0w);
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable th) {
                                                                Log.e("SCPUtil", th.toString());
                                                            }
                                                        }
                                                        A2g();
                                                        i = 14517043;
                                                    }
                                                }
                                            }
                                            str2 = "cameraOverlayFragment";
                                        } else {
                                            r2l.A0L = c52597Pq4;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A03 = r2l;
                                            abstractC39018Ieq3 = this.A05;
                                            if (abstractC39018Ieq3 != null) {
                                            }
                                            str2 = "cameraOverlayFragment";
                                        }
                                    }
                                    faceTrackerModelsProvider = selfieCaptureConfigA2e.A0A;
                                    if (fbTrackerProvider != null) {
                                    }
                                    r2l.A0H = null;
                                    r2l.A0I = null;
                                    r2l.A0K = new C53473QIx();
                                    r2l.A08 = 300L;
                                    r2l.A0G = selfieCaptureConfigA2e.A0Y ? new C54508R8r() : new C54507R8q();
                                    if (o03 != null) {
                                    }
                                    boolean z22 = true;
                                    if (C18O.A1Y(r2l.A0D.A0I, true)) {
                                        abstractC39018Ieq2 = this.A05;
                                        if (abstractC39018Ieq2 != null) {
                                        }
                                        str2 = "cameraOverlayFragment";
                                    }
                                }
                            }
                        }
                        C24750yX.A0O("cameraOverlayFragment");
                        throw C0RU.createAndThrow();
                    }
                    str = "ChallengeProvider is null";
                }
                A2j(str, null);
                ChallengeProvider challengeProvider22 = A2e().A05;
                C24750yX.A0F(challengeProvider22);
                C52801Ptc c52801Ptc2 = this.A02;
                SelfieCaptureConfig selfieCaptureConfigA2e2 = A2e();
                o03 = super.A01;
                SelfieCaptureLogger selfieCaptureLoggerA002 = BaseSelfieCaptureActivity.A00(this);
                C18O.A1P(challengeProvider22, 2, selfieCaptureLoggerA002);
                r2l = new R2L();
                r2l.A0A = challengeProvider22;
                r2l.A0D = selfieCaptureConfigA2e2;
                r2l.A0C = o03;
                r2l.A0F = selfieCaptureLoggerA002;
                WeakReference weakReferenceA1C3 = AbstractC93734aB.A1C(this);
                r2l.A0P = weakReferenceA1C3;
                r2l.A0E = new InMemoryLogger(selfieCaptureLoggerA002);
                WeakReference weakReferenceA1C22 = AbstractC93734aB.A1C(this);
                r2l.A0Q = weakReferenceA1C22;
                r2l.A0R = AbstractC93734aB.A1C(c52801Ptc2);
                r2l.A0M = C0RG.A00;
                r2l.A06 = -1;
                C52597Pq4 c52597Pq42 = null;
                r2l.A0O = AbstractC93734aB.A1C(null);
                fbTrackerProvider = selfieCaptureConfigA2e2.A0C;
                if (o03 != null) {
                }
                faceTrackerModelsProvider = selfieCaptureConfigA2e2.A0A;
                if (fbTrackerProvider != null) {
                }
                r2l.A0H = null;
                r2l.A0I = null;
                r2l.A0K = new C53473QIx();
                r2l.A08 = 300L;
                r2l.A0G = selfieCaptureConfigA2e2.A0Y ? new C54508R8r() : new C54507R8q();
                if (o03 != null) {
                }
                boolean z222 = true;
                if (C18O.A1Y(r2l.A0D.A0I, true)) {
                }
            }
            C24750yX.A0O(str2);
            throw C0RU.createAndThrow();
        }
        finish();
        i = -1323214790;
        C0DX.A07(i, iA00);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        String str;
        int iA00 = C0DX.A00(566402632);
        FrameLayout frameLayout = this.A00;
        if (frameLayout == null) {
            str = "parentContainer";
        } else {
            frameLayout.removeOnLayoutChangeListener(this);
            R2L r2l = this.A03;
            if (r2l != null) {
                r2l.A0M = C0RG.A00;
                QQD qqd = r2l.A0H;
                if (qqd != null) {
                    qqd.A01();
                }
                super.onDestroy();
                C0DX.A07(526286750, iA00);
                return;
            }
            str = "presenter";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        C37437Hqd c37437Hqd;
        if (i == i5 && i2 == i6 && i3 == i7 && i4 == i8) {
            return;
        }
        AbstractC39018Ieq abstractC39018Ieq = this.A05;
        if (abstractC39018Ieq == null) {
            C24750yX.A0O("cameraOverlayFragment");
        } else if (A0C(abstractC39018Ieq)) {
            c37437Hqd = this.A04;
            if (c37437Hqd != null || A0C(c37437Hqd)) {
                return;
            }
            FrameLayout frameLayout = this.A06;
            if (frameLayout != null) {
                int i9 = i3 - i;
                int i10 = i4 - i2;
                FragmentActivity activity = c37437Hqd.getActivity();
                if (activity != null) {
                    RectF rectF = c37437Hqd.A02;
                    A03(activity, rectF, i9, i10);
                    ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                    C24750yX.A0K(layoutParams, AbstractC165597oP.A00(0));
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    ((ViewGroup.LayoutParams) marginLayoutParams).width = (int) rectF.width();
                    ((ViewGroup.LayoutParams) marginLayoutParams).height = (int) rectF.height();
                    marginLayoutParams.topMargin = (int) rectF.top;
                    frameLayout.requestLayout();
                    return;
                }
                return;
            }
            C24750yX.A0O("cameraFragmentContainer");
        } else {
            FrameLayout frameLayout2 = this.A06;
            if (frameLayout2 != null) {
                int i11 = i3 - i;
                int i12 = i4 - i2;
                C39024Iew c39024Iew = (C39024Iew) abstractC39018Ieq;
                FragmentActivity activity2 = c39024Iew.getActivity();
                if (activity2 != null) {
                    RectF rectF2 = c39024Iew.A0H;
                    A03(activity2, rectF2, i11, i12);
                    ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
                    String strA00 = AbstractC165597oP.A00(0);
                    C24750yX.A0K(layoutParams2, strA00);
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    ((ViewGroup.LayoutParams) marginLayoutParams2).width = (int) rectF2.width();
                    ((ViewGroup.LayoutParams) marginLayoutParams2).height = (int) rectF2.height();
                    marginLayoutParams2.topMargin = (int) rectF2.top;
                    frameLayout2.requestLayout();
                    LinearLayout linearLayout = c39024Iew.A03;
                    String str = "messageContainer";
                    if (linearLayout != null) {
                        AbstractC36437HSs.A0Z(linearLayout, strA00).topMargin = (int) (rectF2.bottom + ((int) activity2.getResources().getDimension(C01882._name_removed__res_0x7f19000e)));
                        LinearLayout linearLayout2 = c39024Iew.A03;
                        if (linearLayout2 != null) {
                            linearLayout2.requestLayout();
                            ResourcesProgressBar resourcesProgressBar = c39024Iew.A08;
                            str = "loadingView";
                            if (resourcesProgressBar != null) {
                                ViewGroup.MarginLayoutParams marginLayoutParamsA0Z = AbstractC36437HSs.A0Z(resourcesProgressBar, strA00);
                                float f = rectF2.top;
                                float f2 = f + ((rectF2.bottom - f) / 2.0f);
                                if (c39024Iew.A08 != null) {
                                    marginLayoutParamsA0Z.topMargin = (int) (f2 - (r0.getMeasuredHeight() / 2.0f));
                                    ResourcesProgressBar resourcesProgressBar2 = c39024Iew.A08;
                                    if (resourcesProgressBar2 != null) {
                                        resourcesProgressBar2.requestLayout();
                                        TextView textView = c39024Iew.A04;
                                        if (textView != null) {
                                            ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
                                            C24750yX.A0K(layoutParams3, strA00);
                                            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
                                            int iWidth = (int) rectF2.width();
                                            ((ViewGroup.LayoutParams) layoutParams4).width = iWidth;
                                            ((ViewGroup.LayoutParams) layoutParams4).height = iWidth;
                                            ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = (int) rectF2.top;
                                            layoutParams4.gravity = 1;
                                            textView.requestLayout();
                                        }
                                        EnumC39886IwV enumC39886IwV = c39024Iew.A07;
                                        if (enumC39886IwV != null) {
                                            C39024Iew.A01(enumC39886IwV, c39024Iew);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str);
                }
                c37437Hqd = this.A04;
                if (c37437Hqd != null) {
                    return;
                } else {
                    return;
                }
            }
            C24750yX.A0O("cameraFragmentContainer");
        }
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        boolean zAc4;
        Window window;
        int iA00 = C0DX.A00(2118624218);
        R2L r2l = this.A03;
        if (r2l == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        r2l.A0F.logCaptureSessionEnd(r2l.A0E.toString());
        if (r2l.A0M == C0RG.A01) {
            r2l.A0M = C0RG.A0C;
            C53481QJg c53481QJg = r2l.A0J;
            if (c53481QJg != null) {
                c53481QJg.A01.removeCallbacksAndMessages(null);
            }
            C52597Pq4 c52597Pq4 = r2l.A0L;
            if (c52597Pq4 != null) {
                c52597Pq4.A01.cancel();
            }
            HandlerC51359Orf handlerC51359Orf = r2l.A0I;
            if (handlerC51359Orf != null) {
                handlerC51359Orf.A03 = false;
            }
            R2L.A02(r2l);
        }
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
        C51407Osf c51407Osf = this.A01;
        C24750yX.A0F(c51407Osf);
        c0a7A0F.A0L(c51407Osf);
        c0a7A0F.A08();
        Boolean bool = A2e().A0M;
        if (bool == null) {
            O03 o03 = super.A01;
            if (o03 != null) {
                zAc4 = O03.A00(o03).Ac4(18297887828742866L);
            }
            super.onPause();
            C0DX.A07(478531428, iA00);
        }
        zAc4 = bool.booleanValue();
        if (zAc4 && (window = getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.screenBrightness = -1.0f;
            window.setAttributes(attributes);
        }
        super.onPause();
        C0DX.A07(478531428, iA00);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01f3  */
    @Override // com.facebook.smartcapture.view.BaseSelfieCaptureActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResume() {
        Integer numValueOf;
        Integer numValueOf2;
        ArrayList arrayList;
        C37437Hqd c37437Hqd;
        boolean zAc4;
        R2L r2l;
        int iA00 = C0DX.A00(750965260);
        super.onResume();
        ChallengeProvider challengeProvider = A2e().A05;
        if (challengeProvider == null) {
            A2j("ChallengeProvider is null", null);
        } else {
            O03 o03 = super.A01;
            if (o03 != null) {
                long jAxI = O03.A00(o03).AxI(18579362803943181L);
                numValueOf2 = jAxI <= 0 ? null : Integer.valueOf((int) jAxI);
                O03 o032 = super.A01;
                C24750yX.A0F(o032);
                long jAxI2 = O03.A00(o032).AxI(18579362804074255L);
                numValueOf = jAxI2 > 0 ? Integer.valueOf((int) jAxI2) : null;
                O03 o033 = super.A01;
                C24750yX.A0F(o033);
                long jAxI3 = O03.A00(o033).AxI(18579362804008718L);
                numValueOf = jAxI3 <= 0 ? null : Integer.valueOf((int) jAxI3);
                if (numValueOf2 == null) {
                }
                if (numValueOf == null) {
                    numValueOf = challengeProvider.A02;
                }
                if (numValueOf == null) {
                    numValueOf = challengeProvider.A01;
                }
                C51407Osf c51407Osf = new C51407Osf();
                this.A01 = c51407Osf;
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putInt("initial_camera_facing", 1);
                if (numValueOf2 != null) {
                    bundleA0G.putInt("photo_quality", numValueOf2.intValue());
                }
                if (numValueOf != null) {
                    bundleA0G.putInt("video_quality", numValueOf.intValue());
                }
                if (numValueOf != null) {
                    bundleA0G.putInt("video_bitrate", numValueOf.intValue());
                }
                bundleA0G.putBoolean("use_camera2", false);
                c51407Osf.setArguments(bundleA0G);
                DefaultEvidenceRecorderProvider defaultEvidenceRecorderProvider = A2e().A04;
                String str = defaultEvidenceRecorderProvider.A04;
                long j = defaultEvidenceRecorderProvider.A01;
                String str2 = defaultEvidenceRecorderProvider.A05;
                arrayList = defaultEvidenceRecorderProvider.A06;
                int i = defaultEvidenceRecorderProvider.A00;
                Integer num = defaultEvidenceRecorderProvider.A03;
                RectF rectF = defaultEvidenceRecorderProvider.A02;
                C18O.A1P(arrayList, 5, num);
                C52801Ptc c52801Ptc = new C52801Ptc();
                c52801Ptc.A04 = c51407Osf;
                c52801Ptc.A0B = str;
                c52801Ptc.A02 = j;
                c52801Ptc.A0C = str2;
                c52801Ptc.A09 = C0RG.A00;
                if (!arrayList.isEmpty()) {
                    c52801Ptc.A08 = ImmutableList.copyOf((Collection) arrayList);
                }
                C52457Pnh c52457Pnh = new C52457Pnh();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                arrayListA0t.addAll(arrayList);
                c52457Pnh.A00 = arrayListA0t;
                c52457Pnh.A01 = new PriorityQueue(!arrayList.isEmpty() ? 1 : arrayList.size(), new RX9((Function2) C55367Rgg.A00, 4));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c52801Ptc.A06 = c52457Pnh;
                c52801Ptc.A00 = i;
                c52801Ptc.A0A = num;
                c52801Ptc.A03 = rectF;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A02 = c52801Ptc;
                C0A7 c0a7A0F = AbstractC22357AkI.A0F(this);
                c0a7A0F.A0P(c51407Osf, R.id._name_removed__res_0x7f0b03c3);
                c37437Hqd = this.A04;
                if (c37437Hqd != null) {
                    c0a7A0F.A0P(c37437Hqd, R.id._name_removed__res_0x7f0b0bd0);
                    C37437Hqd c37437Hqd2 = this.A04;
                    C24750yX.A0F(c37437Hqd2);
                    c0a7A0F.A0J(c37437Hqd2);
                }
                c0a7A0F.A08();
            } else {
                numValueOf = null;
            }
            numValueOf2 = challengeProvider.A00;
            if (numValueOf == null) {
            }
            if (numValueOf == null) {
            }
            C51407Osf c51407Osf2 = new C51407Osf();
            this.A01 = c51407Osf2;
            Bundle bundleA0G2 = C18N.A0G();
            bundleA0G2.putInt("initial_camera_facing", 1);
            if (numValueOf2 != null) {
            }
            if (numValueOf != null) {
            }
            if (numValueOf != null) {
            }
            bundleA0G2.putBoolean("use_camera2", false);
            c51407Osf2.setArguments(bundleA0G2);
            DefaultEvidenceRecorderProvider defaultEvidenceRecorderProvider2 = A2e().A04;
            String str3 = defaultEvidenceRecorderProvider2.A04;
            long j2 = defaultEvidenceRecorderProvider2.A01;
            String str22 = defaultEvidenceRecorderProvider2.A05;
            arrayList = defaultEvidenceRecorderProvider2.A06;
            int i2 = defaultEvidenceRecorderProvider2.A00;
            Integer num2 = defaultEvidenceRecorderProvider2.A03;
            RectF rectF2 = defaultEvidenceRecorderProvider2.A02;
            C18O.A1P(arrayList, 5, num2);
            C52801Ptc c52801Ptc2 = new C52801Ptc();
            c52801Ptc2.A04 = c51407Osf2;
            c52801Ptc2.A0B = str3;
            c52801Ptc2.A02 = j2;
            c52801Ptc2.A0C = str22;
            c52801Ptc2.A09 = C0RG.A00;
            if (!arrayList.isEmpty()) {
            }
            C52457Pnh c52457Pnh2 = new C52457Pnh();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            arrayListA0t2.addAll(arrayList);
            c52457Pnh2.A00 = arrayListA0t2;
            c52457Pnh2.A01 = new PriorityQueue(!arrayList.isEmpty() ? 1 : arrayList.size(), new RX9((Function2) C55367Rgg.A00, 4));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c52801Ptc2.A06 = c52457Pnh2;
            c52801Ptc2.A00 = i2;
            c52801Ptc2.A0A = num2;
            c52801Ptc2.A03 = rectF2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A02 = c52801Ptc2;
            C0A7 c0a7A0F2 = AbstractC22357AkI.A0F(this);
            c0a7A0F2.A0P(c51407Osf2, R.id._name_removed__res_0x7f0b03c3);
            c37437Hqd = this.A04;
            if (c37437Hqd != null) {
            }
            c0a7A0F2.A08();
        }
        C51407Osf c51407Osf3 = this.A01;
        C24750yX.A0F(c51407Osf3);
        R2L r2l2 = this.A03;
        if (r2l2 != null) {
            c51407Osf3.A06 = AbstractC93734aB.A1C(r2l2);
            C51407Osf c51407Osf4 = this.A01;
            C24750yX.A0F(c51407Osf4);
            R2L r2l3 = this.A03;
            if (r2l3 != null) {
                c51407Osf4.A07 = AbstractC93734aB.A1C(r2l3);
                C51407Osf c51407Osf5 = this.A01;
                C24750yX.A0F(c51407Osf5);
                R2L r2l4 = this.A03;
                if (r2l4 != null) {
                    c51407Osf5.A05 = AbstractC93734aB.A1C(r2l4);
                    R2L r2l5 = this.A03;
                    if (r2l5 != null) {
                        C51407Osf c51407Osf6 = this.A01;
                        C24750yX.A0F(c51407Osf6);
                        r2l5.A0O = AbstractC93734aB.A1C(c51407Osf6.A00());
                        Boolean bool = A2e().A0M;
                        if (bool != null) {
                            zAc4 = bool.booleanValue();
                        } else {
                            O03 o034 = super.A01;
                            if (o034 != null) {
                                zAc4 = O03.A00(o034).Ac4(18297887828742866L);
                            }
                            r2l = this.A03;
                            if (r2l != null) {
                                C52801Ptc c52801Ptc3 = this.A02;
                                C24750yX.A0F(c52801Ptc3);
                                C24750yX.A0G(c52801Ptc3, 0);
                                r2l.A0E.clear();
                                R2L.A03(r2l, C0RG.A00);
                                c52801Ptc3.A07 = new QPL(c52801Ptc3, r2l);
                                r2l.A0R = AbstractC93734aB.A1C(c52801Ptc3);
                                r2l.A03 = 0;
                                InterfaceC55915RsI interfaceC55915RsIA00 = R2L.A00(r2l);
                                if (interfaceC55915RsIA00 != null) {
                                    interfaceC55915RsIA00.CWK(r2l.A04());
                                }
                                r2l.A0M = C0RG.A01;
                                HandlerC51359Orf handlerC51359Orf = r2l.A0I;
                                if (handlerC51359Orf != null) {
                                    handlerC51359Orf.A03 = true;
                                }
                                C52597Pq4 c52597Pq4 = r2l.A0L;
                                if (c52597Pq4 != null) {
                                    CountDownTimerC37144HjO countDownTimerC37144HjO = c52597Pq4.A01;
                                    countDownTimerC37144HjO.cancel();
                                    c52597Pq4.A00 = SystemClock.elapsedRealtime();
                                    countDownTimerC37144HjO.start();
                                }
                                r2l.A09 = 0L;
                                r2l.A0U = false;
                                C0DX.A07(165296091, iA00);
                                return;
                            }
                        }
                        if (zAc4) {
                            Window window = getWindow();
                            if (window != null) {
                                WindowManager.LayoutParams attributes = window.getAttributes();
                                attributes.screenBrightness = 1.0f;
                                window.setAttributes(attributes);
                            }
                            if (AbstractC22359AkK.A1Y(A2e().A0L)) {
                                try {
                                    FrameLayout frameLayout = this.A00;
                                    if (frameLayout == null) {
                                        C24750yX.A0O("parentContainer");
                                        throw C0RU.createAndThrow();
                                    }
                                    C39319Imt c39319ImtA01 = C39319Imt.A01(frameLayout, 2132032600);
                                    c39319ImtA01.A0C(-1);
                                    c39319ImtA01.A06();
                                } catch (InflateException e) {
                                    A2j("Exception thrown in rendering Snackbar!", e);
                                }
                            }
                        }
                        r2l = this.A03;
                        if (r2l != null) {
                        }
                    }
                }
            }
        }
        C24750yX.A0O("presenter");
        throw C0RU.createAndThrow();
    }
}

package p000X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import com.facebook.messaging.quicksnap.creation.p062ui.ClippedQuicksnapFrameLayout;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.facebook.orca.R;
import java.io.File;
import java.io.FileOutputStream;

/* loaded from: classes6.dex */
public final class DHQ implements InterfaceC56117RwH {
    public final /* synthetic */ C51641Owo A00;

    public DHQ(C51641Owo c51641Owo) {
        this.A00 = c51641Owo;
    }

    /* JADX WARN: Code restructure failed: missing block: B:143:0x0379, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x037d, code lost:
    
        throw r0;
     */
    @Override // p000X.InterfaceC56117RwH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Brx(Bitmap bitmap) {
        Bitmap bitmapCreateBitmap;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        View viewFindViewById;
        C24750yX.A0G(bitmap, 0);
        C2D2 c2d2A00 = C2D2.A00(C2D2.A05, DI3.A00, bitmap);
        C24750yX.A0C(c2d2A00);
        try {
            C26985Cmn c26985Cmn = this.A00.A02;
            if (c26985Cmn != null) {
                MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment = c26985Cmn.A00;
                Bitmap bitmapA0C = AbstractC22357AkI.A0C(c2d2A00);
                View view = msgrQuicksnapComposerFragment.mView;
                if (!(view instanceof ViewGroup) || view == null || (viewFindViewById = view.findViewById(R.id._name_removed__res_0x7f0b0ef5)) == null) {
                    bitmapCreateBitmap = bitmapA0C;
                } else {
                    int height = viewFindViewById.getHeight();
                    bitmapCreateBitmap = Bitmap.createBitmap(height, height, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(bitmapCreateBitmap);
                    canvas.clipPath(JFU.A00(height));
                    bitmapA0C.getHeight();
                    bitmapA0C.getWidth();
                    bitmapCreateBitmap.getHeight();
                    bitmapCreateBitmap.getWidth();
                    int width = bitmapA0C.getWidth() > bitmapCreateBitmap.getWidth() ? (bitmapA0C.getWidth() - bitmapCreateBitmap.getWidth()) / 2 : 0;
                    int height2 = bitmapA0C.getHeight() > bitmapCreateBitmap.getHeight() ? (bitmapA0C.getHeight() - bitmapCreateBitmap.getHeight()) / 2 : 0;
                    canvas.drawBitmap(bitmapA0C, new Rect(width, height2, width + height, height + height2), AbstractC93754aD.A0G(bitmapCreateBitmap, 0), (Paint) null);
                }
                AnimatorSet animatorSet = new AnimatorSet();
                AnimatorSet animatorSet2 = new AnimatorSet();
                AnimatorSet animatorSet3 = new AnimatorSet();
                Context contextRequireContext = msgrQuicksnapComposerFragment.requireContext();
                View view2 = msgrQuicksnapComposerFragment.mView;
                if ((view2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view2) != null) {
                    FrameLayout frameLayout = (FrameLayout) viewGroup2.findViewById(R.id._name_removed__res_0x7f0b0ef5);
                    int width2 = frameLayout.getWidth();
                    int height3 = frameLayout.getHeight();
                    if (width2 > height3) {
                        width2 = height3;
                    }
                    ImageView imageView = new ImageView(contextRequireContext);
                    imageView.setLayoutParams(new FrameLayout.LayoutParams(width2, width2, 49));
                    imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    imageView.setImageDrawable(new BitmapDrawable(imageView.getResources(), bitmapCreateBitmap));
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(width2, width2);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(width2, width2, 49);
                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 200;
                    ClippedQuicksnapFrameLayout clippedQuicksnapFrameLayout = new ClippedQuicksnapFrameLayout(contextRequireContext);
                    clippedQuicksnapFrameLayout.addView(imageView, layoutParams);
                    viewGroup2.addView(clippedQuicksnapFrameLayout, layoutParams2);
                    int i = msgrQuicksnapComposerFragment.A00;
                    msgrQuicksnapComposerFragment.A00 = -i;
                    boolean zA1P = AnonymousClass001.A1P(i, -1);
                    ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(clippedQuicksnapFrameLayout, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 0.85f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 0.85f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, 100.0f));
                    C24750yX.A0C(objectAnimatorOfPropertyValuesHolder);
                    objectAnimatorOfPropertyValuesHolder.setDuration(200L);
                    float width3 = bitmapCreateBitmap.getWidth() / 2.0f;
                    float width4 = frameLayout.getWidth();
                    Property property = View.TRANSLATION_X;
                    float[] fArr = new float[1];
                    fArr[0] = zA1P ? -width3 : width4 - width3;
                    ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(clippedQuicksnapFrameLayout, PropertyValuesHolder.ofFloat((Property<?, Float>) View.ROTATION, i * 30.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) property, fArr), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, (-frameLayout.getTop()) - frameLayout.getHeight()));
                    C24750yX.A0C(objectAnimatorOfPropertyValuesHolder2);
                    objectAnimatorOfPropertyValuesHolder2.setDuration(400L);
                    animatorSet3.addListener(new S2M(2, viewGroup2, frameLayout, msgrQuicksnapComposerFragment, clippedQuicksnapFrameLayout));
                    animatorSet3.playSequentially(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder2);
                }
                AnimatorSet animatorSet4 = new AnimatorSet();
                Context contextRequireContext2 = msgrQuicksnapComposerFragment.requireContext();
                View view3 = msgrQuicksnapComposerFragment.mView;
                if ((view3 instanceof ViewGroup) && (viewGroup = (ViewGroup) view3) != null) {
                    ImageView imageView2 = (ImageView) viewGroup.findViewById(R.id._name_removed__res_0x7f0b0eef);
                    FrameLayout frameLayout2 = (FrameLayout) viewGroup.findViewById(R.id._name_removed__res_0x7f0b0eee);
                    int width5 = imageView2.getWidth();
                    int height4 = imageView2.getHeight();
                    if (width5 > height4) {
                        width5 = height4;
                    }
                    ImageView imageView3 = new ImageView(contextRequireContext2);
                    imageView3.setLayoutParams(new FrameLayout.LayoutParams(width5, width5, 49));
                    imageView3.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    imageView3.setImageDrawable(new BitmapDrawable(imageView3.getResources(), bitmapCreateBitmap));
                    FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(width5, width5);
                    FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(width5, width5);
                    ClippedQuicksnapFrameLayout clippedQuicksnapFrameLayout2 = new ClippedQuicksnapFrameLayout(contextRequireContext2);
                    clippedQuicksnapFrameLayout2.addView(imageView3, layoutParams3);
                    imageView2.getLocationInWindow(new int[2]);
                    frameLayout2.getLocationInWindow(new int[2]);
                    float f = r3[0] - r15[0];
                    clippedQuicksnapFrameLayout2.setTranslationX(f);
                    clippedQuicksnapFrameLayout2.setTranslationY(frameLayout2.getHeight() + imageView2.getHeight());
                    frameLayout2.addView(clippedQuicksnapFrameLayout2, layoutParams4);
                    ObjectAnimator objectAnimatorOfPropertyValuesHolder3 = ObjectAnimator.ofPropertyValuesHolder(clippedQuicksnapFrameLayout2, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 0.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 0.0f));
                    C24750yX.A0C(objectAnimatorOfPropertyValuesHolder3);
                    objectAnimatorOfPropertyValuesHolder3.setDuration(200L);
                    ObjectAnimator objectAnimatorOfPropertyValuesHolder4 = ObjectAnimator.ofPropertyValuesHolder(clippedQuicksnapFrameLayout2, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, r3[0] - r15[0]), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, 0.0f));
                    C24750yX.A0C(objectAnimatorOfPropertyValuesHolder4);
                    objectAnimatorOfPropertyValuesHolder4.setDuration(300L);
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat.setDuration(750L);
                    ObjectAnimator objectAnimatorOfPropertyValuesHolder5 = ObjectAnimator.ofPropertyValuesHolder(imageView2, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 0.7f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 0.7f, 1.0f));
                    C24750yX.A0C(objectAnimatorOfPropertyValuesHolder5);
                    objectAnimatorOfPropertyValuesHolder5.setDuration(300L);
                    animatorSet4.addListener(new C23009AvN(contextRequireContext2, viewGroup, frameLayout2, imageView2, msgrQuicksnapComposerFragment, clippedQuicksnapFrameLayout2));
                    objectAnimatorOfPropertyValuesHolder3.addListener(new C23006AvK(imageView2, 1));
                    animatorSet4.playSequentially(objectAnimatorOfPropertyValuesHolder4, valueAnimatorOfFloat, objectAnimatorOfPropertyValuesHolder3, objectAnimatorOfPropertyValuesHolder5);
                }
                animatorSet2.playSequentially(animatorSet3, animatorSet4);
                animatorSet.playSequentially(animatorSet2);
                C0ID.A00(animatorSet);
                C0K4 c0k4 = msgrQuicksnapComposerFragment.A0O;
                if (!((C23087Awt) c0k4.getValue()).A07) {
                    L9S l9s = (L9S) C273418w.A0D(msgrQuicksnapComposerFragment.A0J);
                    Integer num = C0RG.A00;
                    File fileA08 = l9s.A08(num, "quicksnap_photo", ".jpg");
                    if (fileA08 != null) {
                        FileOutputStream fileOutputStream = new FileOutputStream(fileA08);
                        try {
                            bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                            fileOutputStream.close();
                        } finally {
                        }
                    }
                    MsgrQuicksnapAudienceList msgrQuicksnapAudienceList = msgrQuicksnapComposerFragment.A06;
                    if (fileA08 != null && msgrQuicksnapAudienceList != null) {
                        C23087Awt c23087Awt = (C23087Awt) c0k4.getValue();
                        Uri uriFromFile = Uri.fromFile(fileA08);
                        C24750yX.A0C(uriFromFile);
                        QP3 qp3 = (QP3) C273418w.A0D(c23087Awt.A03);
                        Application application = c23087Awt.application;
                        C24750yX.A0K(application, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
                        qp3.A00(application.getApplicationContext());
                        AbstractC63382tr abstractC63382trA02 = AbstractC43031uk.A02(num);
                        AbstractC42681u7.A02(null, null, new C22684Apk(uriFromFile, msgrQuicksnapAudienceList, (InterfaceC09350Kg) null), AbstractC42831uN.A03(abstractC63382trA02, AbstractC22353AkE.A15(c23087Awt, abstractC63382trA02, 1)), 3);
                    }
                }
                c2d2A00.close();
            }
        } finally {
        }
    }

    @Override // p000X.InterfaceC55791Rph
    public void BtS() {
    }

    @Override // p000X.InterfaceC55791Rph
    public void BtV(Exception exc) {
    }
}

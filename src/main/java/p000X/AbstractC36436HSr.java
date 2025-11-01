package p000X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewTreeObserver;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.drawee.fbpipeline.FbDraweeView;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.montage.composer.p054ui.EditorToolsIcon;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.systrace.Systrace;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* renamed from: X.HSr */
/* loaded from: classes8.dex */
public abstract class AbstractC36436HSr {
    public static float A00(float f, float f2) {
        return (f - f2) / 2.0f;
    }

    public static float A01(Resources resources) {
        return resources.getDimension(2132344832);
    }

    public static float A02(View view) {
        return view.getHeight() / 2.0f;
    }

    public static float A03(View view, float f) {
        return f / view.getWidth();
    }

    public static float A04(View view, float f) {
        return f / view.getHeight();
    }

    public static int A05(float f, float f2) {
        return (int) ((f * f2) + 0.5f);
    }

    @NeverInline
    public static int A06(int i) {
        return View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE);
    }

    public static int A07(Resources resources) {
        return resources.getDimensionPixelSize(2132344832);
    }

    public static int A08(Resources resources) {
        return resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190002);
    }

    @NeverInline
    public static int A09(Resources resources) {
        return resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190008);
    }

    public static int A0A(Resources resources) {
        return resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001b);
    }

    public static int A0B(View view, int i) {
        return i - view.getPaddingBottom();
    }

    public static int A0C(C2IM c2im, C41731sB c41731sB, long j) {
        c2im.A32(null);
        return C2H6.A00(c41731sB, j);
    }

    public static int A0D(Enum r0, int i) {
        C24750yX.A0G(r0, i);
        return r0.ordinal();
    }

    public static int A0E(Number number, int i) {
        C24750yX.A0G(number, i);
        return number.intValue();
    }

    public static long A0F(Object obj) {
        C24750yX.A0F(obj);
        return System.currentTimeMillis();
    }

    public static Intent A0G(Context context, Intent intent, C0V8 c0v8) {
        return c0v8.A0B(context, intent, null);
    }

    @NeverInline
    public static TypedArray A0H(Context context, AttributeSet attributeSet, int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        return typedArrayObtainStyledAttributes;
    }

    public static TypedArray A0I(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, i2);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        return typedArrayObtainStyledAttributes;
    }

    public static Rect A0J(Drawable drawable) {
        Rect bounds = drawable.getBounds();
        C24750yX.A0C(bounds);
        return bounds;
    }

    public static Drawable A0K(Runnable runnable, String str, C03G c03g) {
        Systrace.A07(runnable, str);
        return (Drawable) c03g.element;
    }

    @NeverInline
    public static View A0L(int i, ViewGroup viewGroup) {
        View childAt = viewGroup.getChildAt(i);
        C24750yX.A0C(childAt);
        return childAt;
    }

    public static View A0M(View view, int i) {
        View viewRequireViewById = view.requireViewById(i);
        C24750yX.A0C(viewRequireViewById);
        return viewRequireViewById;
    }

    public static View A0N(ViewGroup viewGroup) {
        return viewGroup.getChildAt(0);
    }

    public static ViewGroup A0O(View view, int i) {
        return (ViewGroup) AbstractC07540Bh.A02(view, i);
    }

    public static ImageView A0P(View view, int i) {
        return (ImageView) AbstractC07540Bh.A02(view, i);
    }

    public static ImageView A0Q(View view, int i) {
        return (ImageView) view.requireViewById(i);
    }

    public static Lifecycle A0R(Fragment fragment) {
        Lifecycle lifecycle = fragment.getLifecycle();
        C24750yX.A0C(lifecycle);
        return lifecycle;
    }

    public static FbDraweeView A0S(View view, int i) {
        return (FbDraweeView) AbstractC07540Bh.A02(view, i);
    }

    public static InterfaceC162197iL A0T(Uri uri) {
        return C5LL.A01(uri, null);
    }

    public static C58472je A0U() {
        return new C58472je(178);
    }

    public static C84793wt A0V(GraphQlQueryParamSet graphQlQueryParamSet, C84783ws c84783ws) {
        c84783ws.A03(graphQlQueryParamSet);
        return C84793wt.A00(c84783ws);
    }

    public static C4MP A0W(C0M4 c0m4) {
        return (C4MP) c0m4.get();
    }

    public static C271818c A0X() {
        return new C271818c(16494);
    }

    public static C271818c A0Y() {
        return new C271818c(16518);
    }

    public static C271818c A0Z() {
        return new C271818c(16691);
    }

    public static C271818c A0a() {
        return new C271818c(16710);
    }

    public static C271818c A0b() {
        return new C271818c(49602);
    }

    public static C271818c A0c() {
        return new C271818c(67699);
    }

    public static C271818c A0d() {
        return new C271818c(98397);
    }

    public static C273418w A0e() {
        return C273318u.A00(83179);
    }

    public static C273418w A0f(Context context) {
        return C273318u.A01(context, 65552);
    }

    public static C26u A0g(C41681s6 c41681s6, int i) {
        return C26D.A01(c41681s6, null, i);
    }

    public static C26u A0h(C41681s6 c41681s6, String str, int i) {
        C26u c26uA01 = C26D.A01(c41681s6, str, i);
        c26uA01.A0K();
        return c26uA01;
    }

    public static AbstractC88894Cm A0i(Runnable runnable, String str, C03G c03g) {
        Systrace.A07(runnable, str);
        return (AbstractC88894Cm) c03g.element;
    }

    public static FbTextView A0j(View view, int i) {
        return (FbTextView) AbstractC07540Bh.A02(view, i);
    }

    public static C6J8 A0k(FbUserSession fbUserSession, VideoPlayerParams videoPlayerParams) {
        C6J8 c6j8 = new C6J8(fbUserSession);
        c6j8.A02 = videoPlayerParams;
        return c6j8;
    }

    public static HT5 A0l(C0WC c0wc) {
        return (HT5) c0wc.getValue();
    }

    public static Integer A0m() {
        return 1;
    }

    public static Integer A0n() {
        return 4;
    }

    public static NullPointerException A0o() {
        return new NullPointerException("viewModel");
    }

    public static Object A0p() {
        return C272118f.A01(32821);
    }

    public static String A0q(HT4 ht4) {
        return ht4.A0t(642643451);
    }

    public static Pattern A0r(String str) {
        Pattern patternCompile = Pattern.compile(str);
        C24750yX.A0C(patternCompile);
        return patternCompile;
    }

    public static Pattern A0s(String str, int i) {
        Pattern patternCompile = Pattern.compile(str, i);
        C24750yX.A0C(patternCompile);
        return patternCompile;
    }

    public static void A0t(int i, int i2, int i3, int i4, View view) {
        view.layout(i2, i4, i + i2, i3 + i4);
    }

    public static void A0u(Animator.AnimatorListener animatorListener, ViewPropertyAnimator viewPropertyAnimator) {
        viewPropertyAnimator.setListener(animatorListener).start();
    }

    public static void A0v(Animator animator, Animator animator2, AnimatorSet animatorSet) {
        animatorSet.playTogether(animator, animator2);
    }

    @NeverInline
    public static void A0w(Context context, Paint paint, int i) {
        paint.setColor(context.getColor(i));
    }

    public static void A0x(Context context, GradientDrawable gradientDrawable, EnumC41571rt enumC41571rt, C41611rx c41611rx) {
        gradientDrawable.setColor(c41611rx.A03(context, enumC41571rt));
    }

    public static void A0y(Context context, ImageView imageView, int i) {
        imageView.setImageDrawable(context.getDrawable(i));
    }

    public static void A0z(Context context, TextView textView, int i) {
        textView.setText(context.getString(i));
    }

    public static void A10(Context context, TextView textView, EnumC41571rt enumC41571rt, C41611rx c41611rx) {
        textView.setTextColor(c41611rx.A03(context, enumC41571rt));
    }

    public static void A11(Intent intent, View view, C10E c10e) {
        c10e.A0B(view.getContext(), intent);
    }

    public static void A12(Intent intent, String str) {
        intent.setData(C0C4.A04(str));
    }

    public static void A13(Resources resources, View view, int i) {
        view.setContentDescription(resources.getString(i));
    }

    public static void A14(Resources resources, TextView textView, int i) {
        textView.setText(resources.getString(i));
    }

    @NeverInline
    public static void A15(RectF rectF, Drawable drawable) {
        rectF.set(drawable.getBounds());
    }

    @NeverInline
    public static void A16(Drawable drawable, View view) {
        drawable.setState(view.getDrawableState());
    }

    public static void A17(View view) {
        view.setId(View.generateViewId());
    }

    public static void A18(View view) {
        view.animate().cancel();
    }

    @NeverInline
    public static void A19(View view, int i, int i2, int i3) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i, i2), i3);
    }

    public static void A1A(View view, int i, int i2, int i3) {
        view.measure(i3, View.MeasureSpec.makeMeasureSpec(i, i2));
    }

    public static void A1B(View view, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        view.getViewTreeObserver().removeOnGlobalLayoutListener(onGlobalLayoutListener);
    }

    public static void A1C(View view, ViewTreeObserver.OnPreDrawListener onPreDrawListener) {
        view.getViewTreeObserver().removeOnPreDrawListener(onPreDrawListener);
    }

    public static void A1D(View view, boolean z) {
        view.getParent().requestDisallowInterceptTouchEvent(z);
    }

    public static void A1E(Interpolator interpolator, C49U c49u, int i) {
        c49u.A02 = new C2S0(interpolator, i);
    }

    public static void A1F(ImageView imageView, EnumC34131dQ enumC34131dQ, C45761zk c45761zk) {
        imageView.setImageResource(c45761zk.A04(enumC34131dQ));
    }

    public static void A1G(ImageView imageView, EnumC34131dQ enumC34131dQ, C45761zk c45761zk) {
        imageView.setImageDrawable(c45761zk.A09(enumC34131dQ));
    }

    public static void A1H(ImageView imageView, EnumC34131dQ enumC34131dQ, C45761zk c45761zk, int i) {
        imageView.setImageDrawable(c45761zk.A0A(enumC34131dQ, i));
    }

    public static void A1I(C62112rg c62112rg) {
        c62112rg.A7f("event_location", "biim");
    }

    public static void A1J(C06T c06t, GraphQlCallInput graphQlCallInput, String str) {
        c06t.A0I(graphQlCallInput.A03(), str);
    }

    public static void A1K(EnumC34131dQ enumC34131dQ, C45761zk c45761zk, EditorToolsIcon editorToolsIcon) {
        editorToolsIcon.A0I(c45761zk.A04(enumC34131dQ));
    }

    public static void A1L(C41797Jnk c41797Jnk, Object obj, String str) {
        c41797Jnk.A05(str, obj.toString());
    }

    public static void A1M(C41797Jnk c41797Jnk, String str, int i) {
        c41797Jnk.A05(str, String.valueOf(i));
    }

    public static void A1N(InterfaceC76673fl interfaceC76673fl, ImmutableList.Builder builder, int i) {
        builder.add(AbstractC272018e.A09(interfaceC76673fl, i));
    }

    public static void A1O(AbstractC88894Cm abstractC88894Cm, C41681s6 c41681s6, Class cls, String str) {
        abstractC88894Cm.A1h(c41681s6.A08(cls, str));
    }

    public static void A1P(AbstractC88894Cm abstractC88894Cm, C41681s6 c41681s6, Class cls, String str, Object[] objArr) {
        abstractC88894Cm.A1a(c41681s6.A0F(cls, str, objArr));
    }

    public static void A1Q(AnonymousClass273 anonymousClass273, C2IM c2im) {
        anonymousClass273.A2P(c2im.A2N());
    }

    public static void A1R(AbstractC1521779z abstractC1521779z, AbstractC36482HUz abstractC36482HUz) {
        abstractC36482HUz.A0g(abstractC1521779z);
    }

    public static void A1S(ImmutableMap.Builder builder, Object obj, Object obj2) {
        builder.put(obj2, ImmutableList.m411of(obj));
    }

    public static void A1T(C118825ig c118825ig) {
        AbstractC42032JuC.A01(c118825ig).A02.A01.get();
    }

    public static void A1U(Object obj, Object obj2, Map map) {
        map.put(obj2, String.valueOf(obj));
    }

    public static void A1V(Object obj, Object obj2, Object[] objArr, int i) {
        objArr[i] = new C03R(obj, obj2);
    }

    public static void A1W(String str, String str2) {
        AbstractC40851qU.A01(AbstractC10760Rg.A0b(str, str2, ':'));
    }

    public static void A1X(float[] fArr, float f, float f2) {
        fArr[0] = f;
        fArr[1] = f2;
    }

    public static boolean A1Y(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, String str, String str2) {
        abstractC09640Lv.A07(str, str2);
        return c62112rg.isSampled();
    }

    @NeverInline
    public static boolean A1Z(Object obj, Object obj2, C0WC c0wc) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c0wc.AH4(obj, obj2);
    }

    public static float[] A1a(float f, int i) {
        float[] fArr = new float[i];
        fArr[0] = f;
        return fArr;
    }

    public static Object[] A1b(Object obj, boolean z) {
        return new Object[]{obj, Boolean.valueOf(z)};
    }
}

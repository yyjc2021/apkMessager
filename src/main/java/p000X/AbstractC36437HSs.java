package p000X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Pair;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.dialtone.switcher.DialtoneManualSwitcher;
import com.facebook.fbui.widget.text.ImageWithTextView;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.zero.cms.ZeroCmsUtil;
import com.google.common.collect.ImmutableList;
import com.meta.common.monad.railway.Result;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.HSs */
/* loaded from: classes8.dex */
public abstract class AbstractC36437HSs {
    public static double A00(long j) {
        return j / 1000.0d;
    }

    public static float A01(float f, float f2, float f3) {
        return Math.min(Math.max(f, f2), f3);
    }

    @NeverInline
    public static int A02(int i) {
        return i != 0 ? 2 : 0;
    }

    @NeverInline
    public static int A03(int i) {
        return i != 0 ? 4 : 0;
    }

    public static int A04(int i) {
        return i != 0 ? 8 : 0;
    }

    public static int A05(int i) {
        return i != 0 ? 0 : 4;
    }

    public static int A06(int i, int i2, int i3, int i4) {
        return (((i - i2) - i3) - i4) / 2;
    }

    public static int A07(long j) {
        return (int) (j & KeyPairVersion.UINT32MAX);
    }

    public static int A08(Context context) {
        return ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public static int A09(Context context, int i) {
        return context.getResources().getDimensionPixelSize(i);
    }

    public static int A0A(Context context, TypedArray typedArray, int i, int i2) {
        return typedArray.getColor(i2, context.getColor(i));
    }

    public static int A0B(ColorStateList colorStateList, int[] iArr) {
        return colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
    }

    public static int A0C(Drawable drawable) {
        return drawable.getBounds().height();
    }

    public static int A0D(View view) {
        if (view != null) {
            view.setVisibility(8);
        }
        return 8;
    }

    public static int A0E(View view, int i) {
        return View.combineMeasuredStates(i, view.getMeasuredState());
    }

    public static int A0F(View view, int i) {
        return Gravity.getAbsoluteGravity(i, view.getLayoutDirection());
    }

    public static int A0G(ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        return i + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public static int A0H(ViewGroup.MarginLayoutParams marginLayoutParams, int i) {
        return i + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
    }

    public static int A0I(ViewGroup viewGroup, int i) {
        return viewGroup.getChildAt(i).getVisibility();
    }

    @NeverInline
    public static int A0J(EditText editText) {
        return editText.getText().length();
    }

    public static int A0K(EnumC39923Ix6 enumC39923Ix6) {
        int i = enumC39923Ix6.degrees;
        return i % 180 != 0 ? i - 180 : i;
    }

    public static int A0L(C42022Jty c42022Jty) {
        return ((LinearLayoutManager) c42022Jty.A06.A0K).A01;
    }

    public static int A0M(Object obj, Object obj2, Object obj3) {
        return Arrays.hashCode(new Object[]{obj, obj2, obj3});
    }

    public static int A0N(Object[] objArr, int i) {
        return ((Number) objArr[i]).intValue();
    }

    public static long A0O() {
        return Double.doubleToRawLongBits(52.0d);
    }

    public static long A0P() {
        return Double.doubleToRawLongBits(-1.0d);
    }

    public static long A0Q(C41922Jrn c41922Jrn, EnumC40031Iyv enumC40031Iyv) {
        return Double.doubleToRawLongBits(c41922Jrn.A02(enumC40031Iyv));
    }

    public static ValueAnimator A0R(int i, int i2) {
        return ValueAnimator.ofInt(i, i2);
    }

    public static Resources A0S(View view) {
        return view.getContext().getResources();
    }

    public static Paint A0T() {
        return new Paint(1);
    }

    public static Drawable A0U(Context context, int i) {
        return C1072551z.A01().A05(context, i);
    }

    public static MediaPlayer A0V(ImmersiveVideoPlayerView immersiveVideoPlayerView) {
        return (MediaPlayer) immersiveVideoPlayerView.A0H.getValue();
    }

    @NeverInline
    public static Handler A0W(HandlerThread handlerThread) {
        return new Handler(handlerThread.getLooper());
    }

    public static DisplayMetrics A0X(View view) {
        return view.getResources().getDisplayMetrics();
    }

    public static ViewGroup.LayoutParams A0Y(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        return layoutParams;
    }

    public static ViewGroup.MarginLayoutParams A0Z(View view, String str) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C24750yX.A0K(layoutParams, str);
        return (ViewGroup.MarginLayoutParams) layoutParams;
    }

    public static FrameLayout.LayoutParams A0a() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    public static C1072451y A0b(Context context, AttributeSet attributeSet, int[] iArr, int i, int i2) {
        return new C1072451y(context, context.obtainStyledAttributes(attributeSet, iArr, i, i2));
    }

    public static Fragment A0c(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        return fragment.mParentFragment;
    }

    public static AnonymousClass539 A0d(DialtoneManualSwitcher dialtoneManualSwitcher) {
        return (AnonymousClass539) dialtoneManualSwitcher.A0B.get();
    }

    public static C41601rw A0e(Context context) {
        return new C41601rw(context, null);
    }

    public static C99824lL A0f(GraphQlQueryParamSet graphQlQueryParamSet, C84803wu c84803wu) {
        c84803wu.A03(graphQlQueryParamSet);
        return new C99824lL(c84803wu);
    }

    public static C271918d A0g() {
        return new C271918d(65997);
    }

    public static C271918d A0h() {
        return new C271918d(83179);
    }

    public static C271918d A0i(Context context) {
        return new C271918d(context, 66203);
    }

    public static C41681s6 A0j(Fragment fragment) {
        return new C41681s6(fragment.getContext());
    }

    public static LithoView A0k(View view) {
        return new LithoView(view.getContext());
    }

    public static C41951JsL A0l(C42349K4c c42349K4c) {
        return (C41951JsL) c42349K4c.A0F.get();
    }

    @NeverInline
    public static C61682qx A0m(Integer num, long j) {
        return new C61682qx(num, 0, j);
    }

    public static C2H6 A0n(double d) {
        return new C2H6(Double.doubleToRawLongBits(d));
    }

    @NeverInline
    public static AbstractC36482HUz A0o(Object obj) {
        AbstractC36482HUz abstractC36482HUz = (AbstractC36482HUz) obj;
        C24750yX.A0G(abstractC36482HUz, 1);
        return abstractC36482HUz;
    }

    public static C4GG A0p(Collection collection) {
        return ImmutableList.copyOf(collection).iterator();
    }

    @NeverInline
    public static Result A0q(Object obj) {
        Result result = (Result) obj;
        C24750yX.A0G(result, 0);
        return result;
    }

    public static AnonymousClass473 A0r(AbstractC37436Hqc abstractC37436Hqc) {
        return (AnonymousClass473) abstractC37436Hqc.A03.getValue();
    }

    public static JWN A0s(Object obj) {
        JWN jwn = (JWN) obj;
        C24750yX.A0G(jwn, 0);
        return jwn;
    }

    public static ImagineVideoViewModel A0t(C39632IsM c39632IsM) {
        return (ImagineVideoViewModel) c39632IsM.A02.getValue();
    }

    public static C42023Ju0 A0u(AbstractC37436Hqc abstractC37436Hqc) {
        return (C42023Ju0) abstractC37436Hqc.A01.getValue();
    }

    @NeverInline
    public static TaskViewModel A0v(C39423Ion c39423Ion) {
        return (TaskViewModel) c39423Ion.A01.getValue();
    }

    public static CharSequence A0w(View view, int i) {
        return view.getContext().getText(i);
    }

    public static CharSequence A0x(CharSequence charSequence, CharSequence charSequence2) {
        return TextUtils.concat(charSequence, charSequence2);
    }

    public static Integer A0y(List list) {
        return Integer.valueOf(list.size());
    }

    public static Object A0z(View view, int i) {
        return AbstractC272018e.A07(view.getContext(), i);
    }

    public static Object A10(AbstractC56454S8e abstractC56454S8e, int i) {
        return abstractC56454S8e.A00.A02.get(i);
    }

    public static String A11(Resources resources, FbUserSession fbUserSession, ZeroCmsUtil zeroCmsUtil, String str, int i) {
        return zeroCmsUtil.A04(fbUserSession, str, resources.getString(i));
    }

    public static String A12(HT4 ht4, int i) {
        String strA0t = ht4.A0t(i);
        return strA0t == null ? "" : strA0t;
    }

    public static String A13(HT4 ht4, int i) {
        return String.valueOf(ht4.A0t(i));
    }

    public static String A14(HT4 ht4, Enum r1, int i) {
        return String.valueOf(ht4.A0h(r1, i));
    }

    public static Thread A15() {
        return Looper.getMainLooper().getThread();
    }

    public static AtomicInteger A16() {
        return new AtomicInteger(0);
    }

    public static void A17(int i, Paint paint) {
        paint.setColor(i);
        paint.setStyle(Paint.Style.STROKE);
    }

    public static void A18(int i, Paint paint) {
        paint.setColor(i);
        paint.setStyle(Paint.Style.FILL);
    }

    public static void A19(Animator animator) {
        animator.setInterpolator(new AccelerateDecelerateInterpolator());
    }

    public static void A1A(Animator animator) {
        animator.setInterpolator(new DecelerateInterpolator());
    }

    public static void A1B(Animator animator) {
        animator.setInterpolator(new LinearInterpolator());
    }

    public static void A1C(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        canvas.save();
    }

    public static void A1D(Paint paint) {
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
    }

    public static void A1E(Paint paint, PorterDuff.Mode mode) {
        paint.setXfermode(new PorterDuffXfermode(mode));
    }

    public static void A1F(Paint paint, PorterDuff.Mode mode, int i) {
        paint.setColorFilter(new PorterDuffColorFilter(i, mode));
    }

    public static void A1G(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    public static void A1H(Drawable drawable, ImageWithTextView imageWithTextView) {
        ImageWithTextView.A02(drawable, imageWithTextView);
        imageWithTextView.requestLayout();
        imageWithTextView.invalidate();
    }

    public static void A1I(View view, int i) {
        C0AH.A0B(view, new C37401Hpt(i));
    }

    public static void A1J(View view, int i, int i2) {
        view.setLayoutParams(new LinearLayout.LayoutParams(i, i2));
    }

    public static void A1K(View view, Object obj, int i) {
        C0AH.A0B(view, new C37407Hpz(obj, i));
    }

    public static void A1L(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        accessibilityNodeInfoCompat.A0L(false);
        accessibilityNodeInfoCompat.A0B(C0QJ.A08);
    }

    public static void A1M(AbstractC09640Lv abstractC09640Lv, boolean z) {
        abstractC09640Lv.A03("from_avatar_tab", Boolean.valueOf(z));
    }

    public static void A1N(AbstractC09640Lv abstractC09640Lv, boolean z) {
        abstractC09640Lv.A03("is_unlockable_sticker", Boolean.valueOf(z));
    }

    public static void A1O(C62112rg c62112rg, String str) {
        c62112rg.A7f("creation_session_id", str);
        c62112rg.Beo();
    }

    public static void A1P(GraphQlQueryParamSet graphQlQueryParamSet, C84883x4 c84883x4) {
        graphQlQueryParamSet.A01(c84883x4.A00(), "nt_context");
    }

    public static void A1Q(InterfaceC76673fl interfaceC76673fl) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A09(interfaceC76673fl, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
    }

    public static void A1R(C45111yW c45111yW, long j) {
        c45111yW.A03(C53582a8.class, new C53582a8(j));
    }

    public static void A1S(JY7 jy7, String str) {
        jy7.A03.markerPoint(jy7.A01, jy7.A00, str);
    }

    public static void A1T(Enum r1, int[] iArr) {
        iArr[r1.ordinal()] = 1;
    }

    public static void A1U(Enum r1, int[] iArr) {
        iArr[r1.ordinal()] = 2;
    }

    public static void A1V(Object obj, int i, Object obj2) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 20);
    }

    public static void A1W(Object obj, Object obj2, Object obj3, Map map) {
        map.put(obj, obj2);
        map.put("content_id", obj3);
    }

    public static void A1X(Object obj, Object obj2, AbstractCollection abstractCollection) {
        abstractCollection.add(new Pair(obj, obj2));
    }

    public static void A1Y(StringBuilder sb, String str) {
        sb.append(str);
        sb.append(true);
    }

    public static boolean A1Z(int i, int i2) {
        return i <= i2;
    }

    public static boolean A1a(CharSequence charSequence, int i) {
        return Character.isWhitespace(charSequence.charAt(i));
    }

    public static boolean A1b(boolean z) {
        return Boolean.valueOf(z).booleanValue();
    }
}

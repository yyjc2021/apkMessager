package p000X;

import android.animation.AnimatorSet;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.util.Pair;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.systrace.Systrace;
import com.facebook.zero.cms.ZeroCmsUtil;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.wearable.acdc.sdk.auth.ConstellationAuthentication;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.Reference;
import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* renamed from: X.HSq */
/* loaded from: classes8.dex */
public abstract class AbstractC36435HSq {
    public static float A00(float f, float f2, float f3) {
        return f2 + ((f - f2) * f3);
    }

    @NeverInline
    public static float A01(int i) {
        return i / 2.0f;
    }

    public static float A02(Context context, float f) {
        return C0CS.A00(context, f);
    }

    public static float A03(Rect rect) {
        return rect.width();
    }

    @NeverInline
    public static float A04(View view) {
        return view.getWidth();
    }

    @NeverInline
    public static float A05(View view) {
        return view.getHeight();
    }

    public static float A06(MobileConfigUnsafeContext mobileConfigUnsafeContext, long j) {
        return (float) mobileConfigUnsafeContext.AkJ(j);
    }

    public static int A07(double d) {
        return (int) Math.ceil(d);
    }

    public static int A08(double d, int i) {
        return (int) Math.min(d, i);
    }

    public static int A09(float f) {
        return Float.floatToIntBits(f) * 31;
    }

    @NeverInline
    public static int A0A(float f, float f2) {
        return Math.round(f * f2);
    }

    public static int A0B(int i, float f) {
        return i + Float.floatToIntBits(f);
    }

    public static int A0C(int i, int i2) {
        return (i + i2) * 31 * 31;
    }

    public static int A0D(int i, int i2) {
        return Math.abs(i - i2);
    }

    public static int A0E(int i, int i2, int i3) {
        return Math.max(i3, i + i2);
    }

    public static int A0F(int i, int i2, int i3) {
        return Math.max(i3, i - i2);
    }

    @NeverInline
    public static int A0G(int i, int i2, int i3) {
        return i3 + ((i - i2) / 2);
    }

    public static int A0H(Context context) {
        return C41601rw.A02.A00(context);
    }

    public static int A0I(Resources resources) {
        return resources.getConfiguration().orientation;
    }

    public static int A0J(Resources resources, int i) {
        return (int) resources.getDimension(i);
    }

    public static int A0K(MotionEvent motionEvent) {
        return (int) motionEvent.getX();
    }

    public static int A0L(MotionEvent motionEvent) {
        return (int) motionEvent.getY();
    }

    public static int A0M(View view) {
        return view.getWidth() / 2;
    }

    public static int A0N(View view, int i) {
        return i - view.getTop();
    }

    public static int A0O(View view, int i) {
        return view.getMeasuredHeight() + i;
    }

    public static int A0P(List list, int i) {
        return i % list.size();
    }

    public static AnimatorSet A0Q() {
        return new AnimatorSet();
    }

    @NeverInline
    public static Context A0R(Object obj) {
        return ((ContextWrapper) obj).getBaseContext();
    }

    public static Canvas A0S(Bitmap bitmap) {
        return new Canvas(bitmap);
    }

    public static Matrix A0T() {
        return new Matrix();
    }

    public static Paint A0U() {
        return new Paint();
    }

    public static Paint A0V(int i) {
        return new Paint(i);
    }

    public static Path A0W() {
        return new Path();
    }

    public static PointF A0X(float f, float f2) {
        return new PointF(f, f2);
    }

    public static Rect A0Y() {
        return new Rect();
    }

    public static Rect A0Z(int i, int i2, int i3, int i4) {
        return new Rect(i, i2, i3, i4);
    }

    public static RectF A0a() {
        return new RectF();
    }

    public static RectF A0b(float f, float f2, float f3, float f4) {
        return new RectF(f, f2, f3, f4);
    }

    public static GradientDrawable A0c() {
        return new GradientDrawable();
    }

    public static SpannableString A0d(CharSequence charSequence) {
        return new SpannableString(charSequence);
    }

    public static Pair A0e(Object obj, Object obj2) {
        return new Pair(obj, obj2);
    }

    public static SparseArray A0f() {
        return new SparseArray();
    }

    public static TypedValue A0g() {
        return new TypedValue();
    }

    @NeverInline
    public static View A0h(Reference reference) {
        return (View) reference.get();
    }

    public static ViewGroup.MarginLayoutParams A0i(View view) {
        return (ViewGroup.MarginLayoutParams) view.getLayoutParams();
    }

    public static ViewGroup A0j(View view) {
        return (ViewGroup) view.getParent();
    }

    public static ImageView A0k(View view, int i) {
        return (ImageView) view.findViewById(i);
    }

    public static TextView A0l(View view, int i) {
        return (TextView) AbstractC07540Bh.A02(view, i);
    }

    public static TextView A0m(FbFragmentActivity fbFragmentActivity, int i) {
        return (TextView) fbFragmentActivity.A2e(i);
    }

    public static K2Q A0n(AbstractList abstractList, int i) {
        return (K2Q) abstractList.get(i);
    }

    public static C0PO A0o(C0A1 c0a1, int i) {
        return c0a1.A00.A0C(i);
    }

    public static C2D2 A0p(C4AG c4ag) {
        return (C2D2) c4ag.BAr();
    }

    public static C45761zk A0q(C0M4 c0m4) {
        return (C45761zk) c0m4.get();
    }

    public static C124755u4 A0r(HT4 ht4, int i) {
        return (C124755u4) ht4.A0L(i, C124755u4.class, 369377121);
    }

    public static HTL A0s(int i) {
        return (HTL) AbstractC272018e.A05(i);
    }

    public static C4MP A0t(C0M4 c0m4) {
        return (C4MP) c0m4.get();
    }

    public static AbstractC41979JtA A0u(Iterator it) {
        return (AbstractC41979JtA) it.next();
    }

    public static C81463qK A0v(C0M4 c0m4) {
        return (C81463qK) c0m4.get();
    }

    public static Layer A0w(Iterator it) {
        return (Layer) it.next();
    }

    public static AbstractC36708Hbw A0x(C118825ig c118825ig) {
        return AbstractC42032JuC.A01(c118825ig).A01;
    }

    public static QuickPerformanceLogger A0y(C0K4 c0k4) {
        return (QuickPerformanceLogger) c0k4.getValue();
    }

    public static FbTextView A0z(View view, int i) {
        return (FbTextView) view.findViewById(i);
    }

    public static C06I A10(C0M4 c0m4) {
        return (C06I) c0m4.get();
    }

    public static JS4 A11(Iterator it) {
        return (JS4) it.next();
    }

    public static ZeroCmsUtil A12(C0M4 c0m4) {
        return (ZeroCmsUtil) c0m4.get();
    }

    public static C50e A13(C0M4 c0m4) {
        return (C50e) c0m4.get();
    }

    public static L02 A14(Iterator it) {
        return (L02) it.next();
    }

    public static L02 A15(List list, int i) {
        return (L02) list.get(i);
    }

    public static C38575IQr A16(C1GB c1gb, C29X c29x, InterfaceC44797L6b interfaceC44797L6b, Function0 function0, Function0 function02) {
        return new C38575IQr(c1gb, c29x, interfaceC44797L6b, function0, function02);
    }

    public static InterfaceC30062E6z A17(Object obj) {
        return ((AbstractC37438Hqe) obj).A07();
    }

    public static C25860CHg A18(Object obj) {
        return new C25860CHg(obj);
    }

    public static ImagineCanvasParams A19(C0K4 c0k4) {
        return (ImagineCanvasParams) c0k4.getValue();
    }

    public static ImagineCreateParams A1A(C0K4 c0k4) {
        return (ImagineCreateParams) c0k4.getValue();
    }

    public static AbstractC37452Hqt A1B(C0K4 c0k4) {
        return (AbstractC37452Hqt) c0k4.getValue();
    }

    public static ImagineEditParams A1C(C0K4 c0k4) {
        return (ImagineEditParams) c0k4.getValue();
    }

    public static C42034JuE A1D(C0WF c0wf) {
        return (C42034JuE) c0wf.getValue();
    }

    @NeverInline
    public static C42023Ju0 A1E(C0K4 c0k4) {
        return (C42023Ju0) c0k4.getValue();
    }

    public static C40959JZo A1F(C0WC c0wc) {
        return (C40959JZo) c0wc.getValue();
    }

    public static EnumC52261PjT A1G(BTQ btq) {
        return ((QR6) btq.A00).A03;
    }

    public static Object A1H(Runnable runnable, String str, C03G c03g) {
        Systrace.A07(runnable, str);
        return c03g.element;
    }

    public static Object A1I(Object[] objArr) {
        return objArr[0];
    }

    public static String A1J(Object obj) {
        return ((HT4) obj).A0m();
    }

    public static AtomicBoolean A1K(boolean z) {
        return new AtomicBoolean(z);
    }

    public static C43345Kdp A1L(Object obj, int i) {
        return new C43345Kdp(obj, i);
    }

    public static C43344Kdo A1M(Object obj, int i) {
        return new C43344Kdo(obj, i);
    }

    public static C29101DnA A1N(Object obj, int i) {
        return new C29101DnA(obj, i);
    }

    public static C4D0 A1O(ViewModel viewModel) {
        C4D0 viewModelScope = ViewModelKt.getViewModelScope(viewModel);
        AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
        return viewModelScope;
    }

    public static void A1P(float f, float f2, Paint paint) {
        paint.setAlpha((int) (f * f2));
    }

    public static void A1Q(Paint paint) {
        paint.setStyle(Paint.Style.STROKE);
    }

    public static void A1R(Paint paint) {
        paint.setStyle(Paint.Style.FILL);
    }

    public static void A1S(View view) {
        C2KC.A01(view, C0RG.A01);
    }

    public static void A1T(C62112rg c62112rg, String str) {
        c62112rg.A7f("creation_session_id", str);
    }

    public static void A1U(C41797Jnk c41797Jnk) {
        c41797Jnk.A01(c41797Jnk.A00);
    }

    public static void A1V(ConstellationAuthentication constellationAuthentication, StringBuilder sb) {
        sb.append(constellationAuthentication.session);
    }

    @NeverInline
    public static void A1W(ConstellationAuthentication constellationAuthentication, StringBuilder sb) {
        int i = ConstellationAuthentication.KEY_TAG_PREFIX_SIZE;
        sb.append(constellationAuthentication.session);
    }

    @NeverInline
    public static void A1X(Object obj, int i) {
        AbstractC41189Jdd.A00()[i] = obj;
    }

    public static float[] A1Y() {
        return new float[2];
    }

    public static int[] A1Z() {
        return new int[2];
    }

    public static int[] A1a(int i) {
        return new int[]{i};
    }

    public static String[] A1b(String str) {
        return new String[]{str, "template"};
    }
}

package p000X;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Parcel;
import android.text.Layout;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.businessintegrity.gdpr.consents.GDPRConsentsActivity;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.business.inboxads.postclick.fragment.InboxAdsPostClickFragment;
import com.facebook.messaging.livelocation.bindings.LiveLocationForegroundService;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.systrace.Systrace;
import com.facebook.wearable.datax.TypedBuffer;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.Reference;
import java.nio.ByteBuffer;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.HSt */
/* loaded from: classes8.dex */
public abstract class AbstractC36438HSt {
    public static double A00(int i) {
        return i != 0 ? 1.0d : 0.0d;
    }

    public static double A01(C113475Ty c113475Ty) {
        C24750yX.A0G(c113475Ty, 0);
        return c113475Ty.A09.A00;
    }

    public static float A02(float f, float f2, float f3, int i) {
        return i != 0 ? (f * f2) / 100.0f : f3;
    }

    public static float A03(int i) {
        return i != 0 ? 1.0f : 0.0f;
    }

    public static float A04(ValueAnimator valueAnimator) {
        return ((Number) valueAnimator.getAnimatedValue()).floatValue();
    }

    public static float A05(Context context) {
        return context.getResources().getDisplayMetrics().density;
    }

    @NeverInline
    public static float A06(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) / 2.0f;
    }

    public static int A07(int i, int i2) {
        return View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i) - i2, View.MeasureSpec.getMode(i));
    }

    public static int A08(int i, int i2, int i3, int i4) {
        return Math.max(i4, Math.max(i3, Math.max(i, i2)));
    }

    public static int A09(Context context) {
        return context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19002f);
    }

    public static int A0A(Context context, float f, int i) {
        return (int) TypedValue.applyDimension(i, f, context.getResources().getDisplayMetrics());
    }

    public static int A0B(Layout layout) {
        if (layout == null) {
            return 0;
        }
        return layout.getHeight();
    }

    public static int A0C(View view) {
        return Math.min(view.getWidth(), view.getHeight());
    }

    public static int A0D(View view) {
        return view.getPaddingLeft() + view.getPaddingRight();
    }

    public static int A0E(View view) {
        return view.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000e);
    }

    public static int A0F(View view) {
        return view.getHeight() - view.getPaddingBottom();
    }

    public static int A0G(View view) {
        return view.getWidth() - view.getPaddingRight();
    }

    @NeverInline
    public static int A0H(View view) {
        return view.getPaddingTop() + view.getPaddingBottom();
    }

    public static int A0I(View view, int i) {
        return (i - view.getPaddingTop()) - view.getPaddingBottom();
    }

    @NeverInline
    public static int A0J(View view, int i) {
        return (i - view.getPaddingLeft()) - view.getPaddingRight();
    }

    public static int A0K(HZS hzs, Object obj, int i) {
        C41791Jne c41791Jne = (C41791Jne) hzs.A04.get(obj);
        return c41791Jne != null ? c41791Jne.A05 : i;
    }

    public static int A0L(C0M4 c0m4) {
        return ((C50e) c0m4.get()).A06();
    }

    public static int A0M(Object obj) {
        return AbstractC41182JdW.A00(((Number) obj).floatValue());
    }

    public static Application A0N(Fragment fragment) {
        Application application = fragment.requireActivity().getApplication();
        C24750yX.A0C(application);
        return application;
    }

    public static ColorStateList A0O(int[][] iArr, int i, int i2) {
        return new ColorStateList(iArr, new int[]{i, i2});
    }

    public static PointF A0P(MotionEvent motionEvent) {
        return new PointF(motionEvent.getX(), motionEvent.getY());
    }

    public static GradientDrawable A0Q() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        return gradientDrawable;
    }

    public static Uri A0R(Parcel parcel, ClassLoader classLoader) {
        if (parcel.readInt() != 0) {
            return (Uri) parcel.readParcelable(classLoader);
        }
        return null;
    }

    public static View A0S(View view) {
        Object parent = view.getParent();
        C24750yX.A0K(parent, "null cannot be cast to non-null type android.view.View");
        return (View) parent;
    }

    public static ViewGroup.LayoutParams A0T() {
        return new ViewGroup.LayoutParams(-1, -2);
    }

    public static ViewGroup.LayoutParams A0U(View view) {
        if (view != null) {
            return view.getLayoutParams();
        }
        return null;
    }

    public static ViewGroup.MarginLayoutParams A0V(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        return (ViewGroup.MarginLayoutParams) layoutParams;
    }

    public static ViewPropertyAnimator A0W(View view) {
        return view.animate().alpha(1.0f);
    }

    public static LinearLayout.LayoutParams A0X() {
        return new LinearLayout.LayoutParams(-1, -2);
    }

    public static AnonymousClass524 A0Y(View view) {
        AnonymousClass523.A03(view.getContext(), view);
        return new AnonymousClass524(view);
    }

    public static FbUserSession A0Z(Activity activity) {
        return ((C19p) C272118f.A01(66011)).A03(activity);
    }

    @NeverInline
    public static C49946O5f A0a(LG4 lg4) {
        C48198Mvn c48198Mvn = new C48198Mvn();
        c48198Mvn.A07 = lg4;
        return new C49946O5f(c48198Mvn);
    }

    public static K4Z A0b() {
        return (K4Z) C272118f.A01(115091);
    }

    public static InterfaceC44605KzP A0c(Iterator it) {
        return C41829JpK.A00((EnumC84963xC) it.next());
    }

    public static C41797Jnk A0d(Object obj) {
        C24750yX.A0G(obj, 0);
        return new C41797Jnk();
    }

    public static C84793wt A0e(C84783ws c84783ws) {
        C84793wt c84793wtA00 = C84793wt.A00(c84783ws);
        c84793wtA00.A04 = 0L;
        return c84793wtA00;
    }

    public static C1OB A0f(AnonymousClass473 anonymousClass473) {
        return (C1OB) C1C7.A02(null, anonymousClass473, 16586);
    }

    public static C124755u4 A0g(HT4 ht4) {
        TreeJNI treeJNIA0I = ht4.A0I();
        C24750yX.A0C(treeJNIA0I);
        return (C124755u4) treeJNIA0I;
    }

    public static LithoView A0h(C1GB c1gb, C41681s6 c41681s6) {
        return LithoView.A04(c41681s6, ComponentTree.A01(c1gb, c41681s6).A00());
    }

    public static C29X A0i(C29X c29x, int i, long j) {
        return new C29X(c29x, new C61682qx(C0RG.A0C, i, j));
    }

    public static C62O A0j() {
        return new C62O(GradientDrawable.Orientation.TOP_BOTTOM, null);
    }

    public static JWU A0k(InboxAdsPostClickFragment inboxAdsPostClickFragment) {
        JWU jwu = (JWU) inboxAdsPostClickFragment.A01.get();
        AnonymousClass066.A00(inboxAdsPostClickFragment.A00);
        return jwu;
    }

    public static InterfaceC90164Io A0l(C0M4 c0m4) {
        return C81463qK.A00((C81463qK) c0m4.get());
    }

    public static InterfaceC90164Io A0m(C273418w c273418w) {
        return C177168Rh.A00((C177168Rh) c273418w.A00.get());
    }

    public static C2H6 A0n(float f) {
        return new C2H6(Double.doubleToRawLongBits(f));
    }

    public static C40691qE A0o() {
        return (C40691qE) C272118f.A01(16691);
    }

    public static C37453Hqx A0p(Object obj) {
        return (C37453Hqx) ((C39631IsL) obj).A03.getValue();
    }

    public static Object A0q(View view) {
        return view.getContext().getSystemService("input_method");
    }

    public static Object A0r(HT4 ht4, Class cls, int i, int i2) {
        ImmutableList immutableListA0c = ht4.A0c(i, cls, i2);
        C24750yX.A0C(immutableListA0c);
        return AbstractC12100Xa.A0V(immutableListA0c);
    }

    public static Object A0s(Class cls) {
        return cls.getMethod("create", null).invoke(null, null);
    }

    public static Object A0t(Iterator it) {
        return ((Reference) it.next()).get();
    }

    public static String A0u(HT4 ht4, int i) {
        String strA0t = ht4.A0t(i);
        return strA0t == null ? "" : strA0t;
    }

    public static String A0v(C0M4 c0m4) {
        return ((C57422hk) c0m4.get()).A02();
    }

    @NeverInline
    public static StringBuilder A0w() {
        StringBuilder sb = new StringBuilder();
        sb.append("[session=");
        return sb;
    }

    public static StringBuilder A0x() {
        StringBuilder sb = new StringBuilder();
        sb.append("LOW: [session=");
        return sb;
    }

    public static StringBuilder A0y(Object obj, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(obj);
        return sb;
    }

    public static ArrayList A0z(C0WC c0wc) {
        return AbstractC12100Xa.A0g((Collection) c0wc.getValue());
    }

    public static LinkedHashMap A10(Map map) {
        return new LinkedHashMap(C03S.A00(map.size()));
    }

    public static void A11() {
        if (AbstractC40851qU.A01.Bc3()) {
            AbstractC40851qU.A00();
        }
    }

    public static void A12() {
        if (Systrace.A0F(1L)) {
            AbstractC19600oL.A00();
        }
    }

    public static void A13(Context context, TextView textView, Object obj, int i) {
        textView.setText(context.getString(i, obj));
    }

    public static void A14(Canvas canvas, Rect rect) {
        canvas.translate(rect.left, rect.top);
    }

    public static void A15(RectF rectF, float f, float f2, float f3) {
        rectF.set(f - f2, f3 - f2, f + f2, f3 + f2);
    }

    @NeverInline
    public static void A16(Drawable drawable, View view) {
        if (drawable.isStateful()) {
            drawable.setState(view.getDrawableState());
        }
    }

    public static void A17(Parcel parcel, AbstractCollection abstractCollection) {
        abstractCollection.add(Float.valueOf(parcel.readFloat()));
    }

    public static void A18(MotionEvent motionEvent, MotionEvent motionEvent2) {
        motionEvent2.setLocation(motionEvent.getRawX(), motionEvent.getRawY());
    }

    public static void A19(View view) {
        view.setAlpha(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
    }

    public static void A1A(View view) {
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public static void A1B(View view, int i) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
    }

    public static void A1C(View view, int i, int i2) {
        view.setPadding(i, i2, view.getPaddingRight(), view.getPaddingBottom());
    }

    public static void A1D(View view, boolean z) {
        ViewParent parent = view.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public static void A1E(EditText editText) {
        editText.setSelection(editText.getText().length());
    }

    public static void A1F(C0A7 c0a7, Class cls, boolean z) {
        c0a7.A0G = z;
        Map map = C08O.A03;
        c0a7.A0X(AbstractC069208n.A01(cls));
        c0a7.A06();
    }

    public static void A1G(AbstractC09640Lv abstractC09640Lv, int i) {
        abstractC09640Lv.A06("result_size", Long.valueOf(i));
    }

    public static void A1H(AbstractC09640Lv abstractC09640Lv, String str, String str2, int i) {
        if (i != 0) {
            abstractC09640Lv.A07("avatar_style_id", str);
            abstractC09640Lv.A07("avatar_revision_id", str2);
        }
    }

    public static void A1I(C62112rg c62112rg, boolean z) {
        c62112rg.A5N("is_e2ee", Boolean.valueOf(z));
    }

    public static void A1J(GDPRConsentsActivity gDPRConsentsActivity) {
        C0M4 c0m4 = gDPRConsentsActivity.A04;
        C06D.A02(c0m4);
        c0m4.get();
        AnonymousClass066.A00(gDPRConsentsActivity.A01);
    }

    public static void A1K(C41797Jnk c41797Jnk, Object obj, String str, C03G c03g) {
        c03g.element = obj;
        c41797Jnk.A04(AbstractC10760Rg.A0Z(str, "_end"));
    }

    public static void A1L(C41797Jnk c41797Jnk, String str) {
        c41797Jnk.A04(AbstractC10760Rg.A0Z(str, "_fail"));
    }

    public static void A1M(C41797Jnk c41797Jnk, String str) {
        c41797Jnk.A04(AbstractC10760Rg.A0Z(str, "_start"));
    }

    public static void A1N(AbstractC91064Mx abstractC91064Mx) {
        abstractC91064Mx.A07 = new C53582a8(216762292783668L);
    }

    public static void A1O(AbstractC88894Cm abstractC88894Cm) {
        abstractC88894Cm.A0Y(0.0f);
        abstractC88894Cm.A0Z(0.0f);
    }

    public static void A1P(C41681s6 c41681s6, C2HE c2he, Class cls, Object obj, String str) {
        c2he.A1a(c41681s6.A0F(cls, str, new Object[]{obj}));
    }

    public static void A1Q(C44101wk c44101wk) {
        if (c44101wk.A0V() != null) {
            c44101wk.A0V();
        }
    }

    public static void A1R(JVD jvd, Object obj, int i) {
        if (i == 0) {
            jvd.A00.A05.add(obj.toString());
        }
    }

    public static void A1S(LiveLocationForegroundService liveLocationForegroundService) {
        C0HT.A01(((C48031MsQ) liveLocationForegroundService.A05.get()).A00);
    }

    public static void A1T(EnumC46592MHa enumC46592MHa, MZp mZp) {
        mZp.A07(enumC46592MHa.mModeString);
        mZp.A01(MLA.A0H);
    }

    public static void A1U(C53763Qaa c53763Qaa, C53936QjG c53936QjG, C52891PvD c52891PvD) {
        c53936QjG.A03(c52891PvD);
        c53763Qaa.A04(new C53778Qax(c53936QjG));
    }

    public static void A1V(String str) {
        if (AbstractC40851qU.A01.Bc3()) {
            AbstractC40851qU.A01(str);
        }
    }

    public static void A1W(String str, StringBuilder sb, Throwable th) {
        sb.append(str);
        sb.append(th.getMessage());
    }

    public static void A1X(String str, StringBuilder sb, List list) {
        sb.append(str);
        sb.append(list.size());
    }

    public static boolean A1Y(C4AG c4ag) {
        C24750yX.A0G(c4ag, 0);
        return c4ag.BXc();
    }

    public static boolean A1Z(C0M4 c0m4) {
        return ((AbstractC90794Lp) c0m4.get()).A0R();
    }

    public static boolean A1a(String str) {
        return str.trim().equals("");
    }

    @NeverInline
    public static byte[] A1b(TypedBuffer typedBuffer) {
        byte[] bArr = new byte[typedBuffer.getSize()];
        ByteBuffer byteBuffer = typedBuffer.bytes;
        if (byteBuffer != null) {
            byteBuffer.get(bArr);
        }
        return bArr;
    }
}

package p000X;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.text.Layout;
import android.text.SpannableString;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.pagerindicator.TabbedViewPagerIndicator;
import com.facebook.gif.AnimatedImagePlayButtonView;
import com.facebook.inspiration.capture.view.InspirationClipsProgressBarView;
import com.facebook.litho.ComponentTree;
import com.facebook.messaging.xma.p073ui.XMALinearLayout;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.stickers.generatedstickers.search.GeneratedStickerSearchFragment;
import com.facebook.wearable.datax.LocalChannel;
import com.facebook.wearable.datax.TypedBuffer;
import com.facebook.zero.cms.ZeroCmsUtil;
import com.google.android.material.datepicker.Month;
import com.google.android.material.datepicker.SingleDateSelector;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import redex.C$StoreFenceHelper;

/* renamed from: X.HSv */
/* loaded from: classes8.dex */
public abstract class AbstractC36440HSv {
    public static float A00(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static float A01(RectF rectF, View view) {
        return (view.getHeight() - rectF.height()) / 2.0f;
    }

    public static float A02(View view, AbstractC42001JtZ abstractC42001JtZ) {
        return view.getWidth() * abstractC42001JtZ.A09();
    }

    public static float A03(View view, AbstractC42001JtZ abstractC42001JtZ) {
        return view.getHeight() * abstractC42001JtZ.A0A();
    }

    public static float A04(InspirationClipsProgressBarView inspirationClipsProgressBarView, int i) {
        return (i / inspirationClipsProgressBarView.A00) * inspirationClipsProgressBarView.getMeasuredWidth();
    }

    public static int A05(int i, float f) {
        return (i * 31) + Float.floatToIntBits(f);
    }

    public static int A06(Context context) {
        return context.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19000d);
    }

    public static int A07(View view, int i) {
        return (i - view.getPaddingStart()) - view.getPaddingEnd();
    }

    public static int A08(C0M4 c0m4) {
        return ((C50e) c0m4.get()).A07();
    }

    public static int A09(C37280HmL c37280HmL) {
        Month month = c37280HmL.A03;
        return (month.A01() + month.A01) - 1;
    }

    public static int A0A(Number number, String str, int i) {
        return (i + str.hashCode() + number.intValue()) * 31;
    }

    public static int A0B(Object obj, int i) {
        int iA03 = C0DX.A03(i);
        C24750yX.A0G(obj, 0);
        return iA03;
    }

    public static long A0C() {
        return Double.doubleToRawLongBits(28.0d);
    }

    public static long A0D(long j) {
        Calendar calendarA02 = AbstractC41945JsE.A02(null);
        calendarA02.setTimeInMillis(j);
        return AbstractC41945JsE.A01(calendarA02).getTimeInMillis();
    }

    public static Bundle A0E() {
        Bundle bundle = new Bundle();
        bundle.putString("ref", "dialtone_optin_screen");
        return bundle;
    }

    public static View A0F(AdapterView adapterView, int i) {
        return adapterView.getChildAt(i - adapterView.getFirstVisiblePosition());
    }

    public static View A0G(TabbedViewPagerIndicator tabbedViewPagerIndicator, int i) {
        View childAt = tabbedViewPagerIndicator.A04().getChildAt(i);
        C24750yX.A0C(childAt);
        return childAt;
    }

    public static ViewGroup A0H(HZ0 hz0) {
        HZ0.A08(hz0);
        return (ViewGroup) hz0.A09.findViewById(R.id.content);
    }

    public static ParcelableSnapshotMutableState A0I(Object obj) {
        return new ParcelableSnapshotMutableState(AbstractC57375SmF.A00(), obj);
    }

    public static C1D3 A0J() {
        return (C1D3) C272118f.A01(16469);
    }

    public static HQV A0K() {
        return (HQV) C272118f.A01(101306);
    }

    public static C58472je A0L(ImagineCanvasNetworkService imagineCanvasNetworkService) {
        C58472je c58472je = new C58472je(178);
        c58472je.A0A("surface_session_id", imagineCanvasNetworkService.A06);
        return c58472je;
    }

    public static C2CD A0M(Uri uri) {
        C2F8 c2f8A01 = C2F8.A01(uri);
        c2f8A01.A07 = C49272Fd.A04;
        return c2f8A01.A04();
    }

    public static C26u A0N(C41681s6 c41681s6) {
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2V();
        c26uA01.A0K();
        c26uA01.A0L();
        return c26uA01;
    }

    public static ComponentTree A0O(C1GB c1gb, C41681s6 c41681s6) {
        AnonymousClass209 anonymousClass209A01 = ComponentTree.A01(c1gb, c41681s6);
        anonymousClass209A01.A01(false);
        return anonymousClass209A01.A00();
    }

    public static C2SY A0P(C2SX c2sx, C44261x0 c44261x0) {
        c44261x0.A01(EnumC44251wz.A03);
        c2sx.A00 = c44261x0.A00();
        return c2sx.A00();
    }

    public static C6UO A0Q() {
        return (C6UO) C272118f.A01(49324);
    }

    public static FbTextView A0R(Context context, ViewGroup.LayoutParams layoutParams, CharSequence charSequence) {
        C24750yX.A0K(context, "null cannot be cast to non-null type android.content.Context");
        FbTextView fbTextView = new FbTextView(context);
        fbTextView.setText(charSequence);
        fbTextView.setLayoutParams(layoutParams);
        return fbTextView;
    }

    public static JXW A0S(AnimatedImagePlayButtonView animatedImagePlayButtonView) {
        return (JXW) animatedImagePlayButtonView.A07.get();
    }

    public static C4GG A0T(HT4 ht4, Class cls, int i, int i2) {
        return ht4.A0c(i, cls, i2).iterator();
    }

    public static C25860CHg A0U(boolean z) {
        return new C25860CHg(Boolean.valueOf(z));
    }

    public static L65 A0V(Object obj) {
        return (L65) ((HT4) obj).A0G();
    }

    public static L66 A0W(Object obj) {
        return (L66) ((HT4) obj).A0F();
    }

    public static C38527IOu A0X(Object obj) {
        C29X c29x = (C29X) obj;
        C24750yX.A0G(c29x, 0);
        return new C38527IOu(c29x, KP6.A00, false);
    }

    public static Float A0Y(TypedArray typedArray, int i) {
        return Float.valueOf(typedArray.getFloat(i, 0.0f));
    }

    public static Integer A0Z(TypedArray typedArray, int i, int i2) {
        return Integer.valueOf(typedArray.getInteger(i, i2));
    }

    public static Integer A0a(TypedArray typedArray, int i, int i2) {
        return Integer.valueOf(typedArray.getResourceId(i, i2));
    }

    public static Integer A0b(TypedArray typedArray, int i, int i2) {
        return Integer.valueOf(typedArray.getColor(i, i2));
    }

    public static Integer A0c(TypedArray typedArray, int i, int i2) {
        return Integer.valueOf(typedArray.getInt(i, i2));
    }

    public static Number A0d(C2JG c2jg) {
        C24750yX.A0G(c2jg, 0);
        return (Number) c2jg.A00();
    }

    public static Object A0e() {
        Object objA05 = AbstractC272018e.A05(115527);
        AbstractC272018e.A05(115526);
        return objA05;
    }

    public static String A0f(Context context, FbUserSession fbUserSession, ZeroCmsUtil zeroCmsUtil, String str, int i) {
        return zeroCmsUtil.A04(fbUserSession, str, context.getString(i));
    }

    public static String A0g(Object obj) {
        if (obj != null) {
            return ((HT4) obj).A0t(1270488759);
        }
        return null;
    }

    public static String A0h(StringBuilder sb, int i) {
        sb.append(i);
        sb.append(')');
        return sb.toString();
    }

    public static String A0i(StringBuilder sb, boolean z) {
        sb.append(z);
        sb.append(')');
        return sb.toString();
    }

    public static StringBuilder A0j() {
        StringBuilder sb = new StringBuilder();
        sb.append("Failure(error=");
        return sb;
    }

    public static SimpleDateFormat A0k(String str) {
        return new SimpleDateFormat(str, Locale.getDefault());
    }

    public static ArrayList A0l(SingleDateSelector singleDateSelector) {
        ArrayList arrayList = new ArrayList();
        Long l = singleDateSelector.A00;
        if (l != null) {
            arrayList.add(l);
        }
        return arrayList;
    }

    public static void A0m(Context context, View view, int i) {
        Drawable drawable = context.getDrawable(i);
        if (drawable != null) {
            view.setBackground(drawable);
        }
    }

    public static void A0n(Resources resources, GradientDrawable gradientDrawable, float f) {
        gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, f, resources.getDisplayMetrics()));
    }

    public static void A0o(Canvas canvas, Paint paint, Path path, float f, float f2) {
        path.lineTo(f, f2);
        path.close();
        canvas.drawPath(path, paint);
    }

    public static void A0p(Canvas canvas, Layout layout, float f, float f2) {
        canvas.translate(f, f2);
        layout.draw(canvas);
        canvas.restore();
    }

    public static void A0q(RectF rectF, Drawable drawable) {
        drawable.setBounds((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
    }

    public static void A0r(Drawable drawable, Runnable runnable) {
        C24750yX.A0G(runnable, 1);
        drawable.unscheduleSelf(runnable);
    }

    public static void A0s(Drawable drawable, Runnable runnable, long j) {
        C24750yX.A0G(runnable, 1);
        drawable.scheduleSelf(runnable, j);
    }

    public static void A0t(GradientDrawable gradientDrawable, C41922Jrn c41922Jrn, EnumC40026Iyq enumC40026Iyq, C41681s6 c41681s6) {
        gradientDrawable.setCornerRadius(c41922Jrn.A06(enumC40026Iyq, c41681s6));
    }

    public static void A0u(Parcel parcel, Iterator it) {
        parcel.writeFloat(((Number) it.next()).floatValue());
    }

    public static void A0v(SpannableString spannableString, Object obj) {
        spannableString.setSpan(obj, 0, spannableString.length(), 33);
    }

    public static void A0w(Property property, Object obj, List list, float[] fArr) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(obj, (Property<Object, Float>) property, fArr);
        C24750yX.A0C(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    public static void A0x(View view, int i) {
        view.setBackgroundDrawable(new ColorDrawable(i));
    }

    public static void A0y(View view, int i, int i2) {
        view.setLayoutParams(new C46R(i, i2));
    }

    public static void A0z(C62112rg c62112rg, ImagineSource imagineSource, String str) {
        c62112rg.A7f(TraceFieldType.AdhocEventName, str);
        c62112rg.A5q(TIM.A00(imagineSource), "surface");
    }

    public static void A10(FbUserSession fbUserSession, InterfaceC187018r0 interfaceC187018r0, C43961wV c43961wV) {
        ((XMALinearLayout) c43961wV.A01()).D6v(fbUserSession, interfaceC187018r0);
    }

    public static void A11(NG9 ng9, C2H4 c2h4, C29W c29w, String str, int i) {
        c2h4.A00(new IP3(ng9, c29w, str, i));
    }

    public static void A12(C0M4 c0m4, QuickPerformanceLogger quickPerformanceLogger, String str, int i) {
        quickPerformanceLogger.markerPoint(238954909, i, str);
        ((QuickPerformanceLogger) c0m4.get()).markerEnd(238954909, i, (short) 4);
    }

    public static void A13(C0M4 c0m4, InterfaceC879347t interfaceC879347t) {
        ((C41771sF) c0m4.get()).A0N(interfaceC879347t);
    }

    public static void A14(AbstractC88894Cm abstractC88894Cm, C41681s6 c41681s6) {
        abstractC88894Cm.A15(C41601rw.A02.A00(c41681s6.A0C));
    }

    public static void A15(C1GB c1gb, C2Pu c2Pu, List list) {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2Pu.A00 = c1gb.makeShallowCopy();
        list.add(c2Pu);
    }

    public static void A16(C2H4 c2h4, C29X c29x, EnumC40032Iyw enumC40032Iyw, Integer num) {
        c2h4.A00(new C38526IOt(c29x, enumC40032Iyw, num));
    }

    public static void A17(C29X c29x, C2IM c2im, AbstractCollection abstractCollection) {
        c2im.A2y(null);
        AbstractC49322Fi.A00(c2im, c29x);
        abstractCollection.add(c2im.A2N());
    }

    public static void A18(C5VS c5vs) {
        c5vs.A0f = 8;
    }

    public static void A19(LocalChannel localChannel, int i, ByteBuffer byteBuffer) {
        localChannel.send(new TypedBuffer(i, byteBuffer));
    }

    public static void A1A(Object obj) {
        new HashMap().put("screen", obj);
    }

    public static void A1B(Object obj, String str, StringBuilder sb, boolean z) {
        sb.append(str);
        sb.append(obj);
        sb.append(", activeLinkLease=");
        sb.append(z);
    }

    public static void A1C(Object obj, AbstractMap abstractMap) {
        if (abstractMap.containsKey(obj)) {
            return;
        }
        abstractMap.put(obj, new C91204No());
    }

    public static void A1D(StringBuilder sb, int i) {
        sb.append(i);
        sb.append('_');
    }

    public static void A1E(StringBuilder sb, Object obj) {
        sb.append(obj);
        sb.append(", params=");
    }

    public static void A1F(StringBuilder sb, Object obj) {
        sb.append(obj);
        sb.append(", itemIndex=");
    }

    public static void A1G(StringBuilder sb, String str) {
        sb.append(str);
        sb.append(", name=");
    }

    public static void A1H(StringBuilder sb, String str) {
        sb.append(str);
        sb.append(", prompt=");
    }

    public static void A1I(StringBuilder sb, String str) {
        sb.append(str);
        sb.append(", message=");
    }

    public static void A1J(StringBuilder sb, String str) {
        sb.append(str);
        sb.append(", imageUrl=");
    }

    public static void A1K(StringBuilder sb, String str) {
        sb.append(str);
        sb.append(", promptId=");
    }

    public static void A1L(StringBuilder sb, String str) {
        sb.append(str);
        sb.append(", mediaType=");
    }

    public static void A1M(StringBuilder sb, String str) {
        sb.append(str);
        sb.append(", requestId=");
    }

    public static void A1N(StringBuilder sb, String str) {
        sb.append(str);
        sb.append(", responseId=");
    }

    public static void A1O(StringBuilder sb, String str) {
        sb.append(str);
        sb.append(", surfaceSessionId=");
    }

    public static void A1P(StringBuilder sb, String str) {
        sb.append(str);
        sb.append(", metagenResponseId=");
    }

    public static void A1Q(StringBuilder sb, String str) {
        sb.append(str);
        sb.append(", bottomSheetSessionId=");
    }

    public static void A1R(StringBuilder sb, String str) {
        sb.append(str);
        sb.append((Object) null);
    }

    public static void A1S(StringBuilder sb, String str) {
        sb.append(str);
        sb.append((String) null);
    }

    public static void A1T(Throwable th) {
        C18960nH.A0H("ImmersiveVideoPlayerView", th.getMessage(), th);
    }

    public static void A1U(AbstractCollection abstractCollection, Iterator it) {
        Object next = it.next();
        if (next instanceof C37635HuA) {
            abstractCollection.add(next);
        }
    }

    public static boolean A1V(View view) {
        return view.getParent() == null;
    }

    public static boolean A1W(C1D3 c1d3, CharSequence charSequence, String str) {
        return str.toLowerCase(c1d3.A04()).contains(charSequence);
    }

    public static boolean A1X(C0M4 c0m4) {
        return ((C50e) c0m4.get()).A0G();
    }

    public static boolean A1Y(C8r3 c8r3) {
        return c8r3.A0V().isPresent();
    }

    public static boolean A1Z(GeneratedStickerSearchFragment generatedStickerSearchFragment, long j) {
        return ((MobileConfigUnsafeContext) C146606sq.A00(GeneratedStickerSearchFragment.A06(generatedStickerSearchFragment))).Ac4(j);
    }

    public static boolean A1a(C6J9 c6j9, C6J9 c6j92) {
        return !C24750yX.areEqual(c6j9.A03(), c6j92.A03());
    }

    public static boolean A1b(String str, StringBuilder sb) {
        sb.append(str);
        sb.append(false);
        return false;
    }
}

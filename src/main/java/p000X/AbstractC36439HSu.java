package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.StyleSpan;
import android.util.JsonReader;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.dsp.core.ColorData;
import com.facebook.fbui.widget.slidingviewgroup.SlidingViewGroup;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.messaging.montage.viewer.reaction.MontageReactionBadgeUserTileView;
import com.facebook.messaging.photos.editing.layer.Layer;
import com.facebook.messaging.rtc.incall.impl.mediasync.playbackview.MediaSyncPlaybackView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.stickers.generatedstickers.search.GeneratedStickerSearchFragment;
import com.facebook.systrace.Systrace;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import dalvik.annotation.optimization.NeverInline;
import java.io.StringReader;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function0;

/* renamed from: X.HSu */
/* loaded from: classes8.dex */
public abstract class AbstractC36439HSu {
    public static float A00(float f, float f2, float f3, float f4) {
        return (float) (((Math.atan2(f, f2) - Math.atan2(f3, f4)) * 180.0d) / 3.141592653589793d);
    }

    public static float A01(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static int A02(ValueAnimator valueAnimator) {
        C24750yX.A0G(valueAnimator, 0);
        Object animatedValue = valueAnimator.getAnimatedValue();
        C24750yX.A0K(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        return ((Number) animatedValue).intValue();
    }

    public static int A03(ValueAnimator valueAnimator) {
        Object animatedValue = valueAnimator.getAnimatedValue();
        C24750yX.A0K(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        return ((Number) animatedValue).intValue();
    }

    public static int A04(Resources.Theme theme, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(new int[]{i});
        int color = typedArrayObtainStyledAttributes.getColor(0, i2);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }

    public static int A05(View view) {
        return (view.getHeight() - view.getPaddingTop()) - view.getPaddingBottom();
    }

    public static int A06(View view, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return i + marginLayoutParams.getMarginStart() + marginLayoutParams.getMarginEnd();
    }

    public static int A07(View view, Object obj) {
        Display defaultDisplay = ((WindowManager) obj).getDefaultDisplay();
        Point point = new Point();
        if (view.getRootWindowInsets() != null) {
            defaultDisplay.getRealSize(point);
            return point.y - view.getRootWindowInsets().getStableInsetBottom();
        }
        defaultDisplay.getSize(point);
        return point.y;
    }

    public static int A08(ViewGroup viewGroup, int i) {
        View childAt = viewGroup.getChildAt(i);
        return childAt.getBottom() + ((ViewGroup.MarginLayoutParams) childAt.getLayoutParams()).bottomMargin;
    }

    public static int A09(InterfaceC881248q interfaceC881248q) {
        return AbstractC480329m.A00(interfaceC881248q).getResources().getDisplayMetrics().widthPixels;
    }

    public static int A0A(String str) {
        return (str.charAt(0) * 31) + str.charAt(str.length() - 1);
    }

    public static long A0B(long j, int i, int i2) {
        C4A7 c4a7A00 = C2H7.A00((int) (j >>> 32));
        return AbstractC49512Gc.A04(c4a7A00.A03(j), c4a7A00.A01(j), i, i2);
    }

    public static long A0C(C479229a c479229a, Function0 function0, Object[] objArr) {
        return ((C2H6) C2J4.A00(c479229a, function0, objArr)).A00;
    }

    public static Drawable A0D(Context context, I04 i04) {
        int iRound = Math.round(context.getResources().getDimension(C01882._name_removed__res_0x7f19001b));
        I04.A00(i04).setPadding(iRound, Math.round(context.getResources().getDimension(C01882._name_removed__res_0x7f190004)), iRound, iRound);
        return context.getDrawable(C01903.tappable_sticker_tooltip_triangle);
    }

    public static SpannableStringBuilder A0E(C208579ve c208579ve, MigColorScheme migColorScheme, CharSequence charSequence, String str) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new StyleSpan(1), 0, str.length(), 33);
        return new SpannableStringBuilder(c208579ve.A00(migColorScheme, charSequence)).append((CharSequence) " ").append((CharSequence) spannableString);
    }

    public static View A0F(View view) {
        return (View) view.getParent();
    }

    public static C0A1 A0G(C08290Eo c08290Eo, C0A1 c0a1, int i) {
        int i2 = c08290Eo.A0B().A01;
        int i3 = c08290Eo.A0B().A02;
        int i4 = c08290Eo.A0B().A00;
        C0A3 c0a3 = new C0A3(c0a1);
        C0PO c0poA00 = C0PO.A00(i2, i, i3, i4);
        AbstractC09330Kc abstractC09330Kc = c0a3.A00;
        abstractC09330Kc.A06(c0poA00);
        return abstractC09330Kc.A00();
    }

    public static FbUserSession A0H(View view) {
        Context context = view.getContext();
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        return C1BN.A06(interfaceC90234Iy);
    }

    public static FbUserSession A0I(View view) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(view.getContext(), 65552);
        FbUserSession fbUserSession = C19p.A07;
        return C1BN.A06(interfaceC90234Iy);
    }

    public static C09D A0J(String str, String str2, Throwable th) {
        C09E c09eA01 = C09D.A01(str, str2);
        c09eA01.A00 = 1;
        c09eA01.A04 = th;
        return new C09D(c09eA01);
    }

    public static ColorData A0K(int i, int i2) {
        return new ColorData(i, i2);
    }

    public static C49932Hw A0L(float f) {
        return new C49932Hw(f);
    }

    public static C2I2 A0M(C4J2 c4j2, Integer num, Object obj, float f) {
        return new C2I2(c4j2, num, obj, f, 0.0f);
    }

    public static InterfaceC44598KzI A0N(Object obj) {
        C24750yX.A0G(obj, 0);
        EnumC36988Hgc enumC36988HgcBIl = HY6.A00.BIl();
        C24750yX.A0G(enumC36988HgcBIl, 0);
        return S27.A00(enumC36988HgcBIl);
    }

    public static C1OB A0O(FbUserSession fbUserSession, AbstractC91064Mx abstractC91064Mx) {
        C1OB c1obA02 = C1O9.A02(fbUserSession);
        abstractC91064Mx.A07 = new C53582a8(453586272481763L);
        return c1obA02;
    }

    public static TreeJNI A0P(HT4 ht4, Class cls, int i) {
        return ht4.A0L(210515093, cls, i);
    }

    @NeverInline
    public static C271818c A0Q() {
        return new C271818c(3);
    }

    public static C26T A0R(C1GB c1gb, C41681s6 c41681s6, C2H4 c2h4, C29X c29x) {
        c2h4.A00(c1gb);
        return C2H5.A07(c41681s6, c2h4, c29x);
    }

    public static C1GB A0S(Runnable runnable, String str, C03G c03g) {
        Systrace.A07(runnable, str);
        return (C1GB) c03g.element;
    }

    public static C29X A0T() {
        C29Y c29y = C29X.A02;
        return new C29X(new C29X(null, new C61672qw(C0RG.A00, 100.0f, 0)), new C61672qw(C0RG.A01, 100.0f, 0));
    }

    public static C29X A0U(C29X c29x, Integer num, Object obj) {
        return new C29X(new C29X(c29x, new C61692qy(num, obj, 2)), new C61692qy(C0RG.A0N, true, 2));
    }

    public static C41723JmT A0V(C8r3 c8r3) {
        return ((MediaSyncPlaybackView) ((L6C) c8r3.A0V().get())).A0H;
    }

    public static MigColorScheme A0W(View view) {
        Context context = view.getContext();
        C24750yX.A0C(context);
        return (MigColorScheme) AbstractC272018e.A07(context, 66203);
    }

    public static InterfaceC88924Cq A0X(C0M4 c0m4) {
        return (InterfaceC88924Cq) ((C182898j8) c0m4.get()).A00.A00.get();
    }

    public static EL1 A0Y(Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        return new EL1(new C29733DxR(2, obj, obj2, obj3, obj4, z), 6);
    }

    public static FbTextView A0Z(FbFragmentActivity fbFragmentActivity, int i) {
        return (FbTextView) fbFragmentActivity.A2e(i);
    }

    @NeverInline
    public static C113475Ty A0a(C273418w c273418w) {
        return new C113475Ty((C113465Tw) c273418w.A00.get());
    }

    public static C5LB A0b(C0M4 c0m4) {
        return (C5LB) c0m4.get();
    }

    public static MediaResourceSendSource A0c(C6HV c6hv, String str, int i, boolean z) {
        return new MediaResourceSendSource(AbstractC157977az.A01(c6hv, i, true), AbstractC157977az.A02(i, z), str);
    }

    public static C43961wV A0d(View view, int i) {
        View viewA02 = AbstractC07540Bh.A02(view, i);
        C24750yX.A0K(viewA02, "null cannot be cast to non-null type android.view.ViewStub");
        return C43961wV.A00((ViewStub) viewA02);
    }

    public static C43961wV A0e(View view, int i) {
        View viewA02 = AbstractC07540Bh.A02(view, i);
        C24750yX.A0K(viewA02, "null cannot be cast to non-null type android.view.ViewStub");
        return C43961wV.A00((ViewStub) viewA02);
    }

    public static C43961wV A0f(View view, int i) {
        View viewA02 = AbstractC07540Bh.A02(view, i);
        C24750yX.A0K(viewA02, "null cannot be cast to non-null type android.view.ViewStub");
        return C43961wV.A00((ViewStub) viewA02);
    }

    @NeverInline
    public static C36524HXb A0g(String str) {
        C36524HXb c36524HXb = new C36524HXb(new JsonReader(new StringReader(str)));
        c36524HXb.BlV();
        return c36524HXb;
    }

    public static L28 A0h(Object obj) {
        return (L28) ((HT4) obj).A0M(-328728154, IA3.class, -1384212842);
    }

    public static L2E A0i(Object obj) {
        return (L2E) ((HT4) obj).A0K(-1409495869, IA9.class, 1197996566);
    }

    public static C41740Jml A0j(C0WC c0wc) {
        return (C41740Jml) c0wc.getValue();
    }

    public static ImagineEditCanvasParams A0k(C0K4 c0k4) {
        return (ImagineEditCanvasParams) c0k4.getValue();
    }

    public static ImagineMEmuParams A0l(C0K4 c0k4) {
        return (ImagineMEmuParams) c0k4.getValue();
    }

    public static IllegalStateException A0m(Thread thread) {
        return new IllegalStateException(AbstractC10760Rg.A0Z("Block must be accessed only on UI thread, but it is running on ", thread.getName()));
    }

    public static Long A0n(C62112rg c62112rg, LiveLocationSession liveLocationSession, String str) {
        c62112rg.A7f("live_location_session_id", UUID.nameUUIDFromBytes(AbstractC10760Rg.A0Y(str, liveLocationSession.A02, liveLocationSession.A05).getBytes()).toString());
        if (liveLocationSession.A0A) {
            return null;
        }
        return Long.valueOf(Long.parseLong(liveLocationSession.A08));
    }

    public static Object A0o(AnonymousClass473 anonymousClass473, Class cls, Function0 function0) {
        Object objA00 = ((G90) AbstractC29061Hl.A06(anonymousClass473, 101226)).A00(cls, function0);
        C24750yX.A0C(objA00);
        return objA00;
    }

    public static String A0p(GraphQlCallInput graphQlCallInput, ImagineNetworkService imagineNetworkService) {
        graphQlCallInput.A0A("surface_session_id", imagineNetworkService.A06);
        graphQlCallInput.A0A("surface", "INTENTS");
        return "surface";
    }

    public static String A0q(CharSequence charSequence, String str) {
        return AbstractC18130li.A0Q(charSequence) ? String.valueOf(AbstractC08010Dg.A01.A08()) : str;
    }

    public static String A0r(String str, int i) {
        return AbstractC10760Rg.A0R(str, ')', i);
    }

    public static String A0s(String str, String str2, String str3, String str4) {
        return AbstractC10760Rg.A0y(str, str2, str3, str4, ')');
    }

    public static void A0t(long j, StringBuilder sb) {
        sb.append((Object) C2H6.A04(j));
    }

    public static void A0u(Context context, TypedArray typedArray, View view) {
        int resourceId = typedArray.getResourceId(0, 0);
        if (resourceId != 0) {
            view.setContentDescription(context.getText(resourceId));
        }
    }

    @NeverInline
    public static void A0v(Context context, TypedArray typedArray, View view, int i) {
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId != 0) {
            view.setContentDescription(context.getText(resourceId));
        }
    }

    @NeverInline
    public static void A0w(Context context, TypedArray typedArray, TextView textView) {
        int resourceId = typedArray.getResourceId(0, 0);
        if (resourceId != 0) {
            textView.setText(context.getText(resourceId));
        }
    }

    @NeverInline
    public static void A0x(Context context, TypedArray typedArray, TextView textView, int i) {
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId != 0) {
            textView.setImeActionLabel(context.getText(resourceId), textView.getImeActionId());
        }
    }

    @NeverInline
    public static void A0y(Context context, TypedArray typedArray, TextView textView, int i) {
        int resourceId = typedArray.getResourceId(i, 0);
        if (resourceId != 0) {
            textView.setHint(context.getText(resourceId));
        }
    }

    public static void A0z(Context context, TextView textView, int i) {
        textView.setTextColor(context.getColor(i));
    }

    public static void A10(Context context, TextView textView, C2I2 c2i2, float f) {
        textView.setLetterSpacing(c2i2.A01 / (((int) f) / context.getResources().getDisplayMetrics().scaledDensity));
    }

    public static void A11(Context context, AbstractMap abstractMap) {
        abstractMap.put("device_id", AbstractC33121bL.A09());
        abstractMap.put("family_device_id", AbstractC33121bL.A0B(context));
    }

    public static void A12(Canvas canvas, Paint paint, Path path, Rect rect, Path[] pathArr) {
        canvas.drawPath(path, paint);
        canvas.restore();
        canvas.save();
        canvas.translate(rect.right, rect.top);
        canvas.rotate(90.0f);
        canvas.drawPath(pathArr[1], paint);
        canvas.restore();
        canvas.save();
        canvas.translate(rect.right, rect.bottom);
        canvas.rotate(180.0f);
        canvas.drawPath(pathArr[2], paint);
        canvas.restore();
        canvas.save();
        canvas.translate(rect.left, rect.bottom);
        canvas.rotate(270.0f);
        canvas.drawPath(pathArr[3], paint);
        canvas.restore();
    }

    public static void A13(Canvas canvas, Paint paint, Rect rect, int i) {
        paint.setColor(i);
        canvas.drawRect(rect.left, rect.top, rect.right, rect.bottom, paint);
    }

    public static void A14(Paint paint, float f) {
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeWidth(f);
        paint.setStyle(Paint.Style.STROKE);
        paint.setPathEffect(new CornerPathEffect(100.0f));
    }

    public static void A15(Rect rect, RectF rectF, float f, float f2) {
        rectF.set(f2, rect.top + f, rect.right - f, rect.bottom - f);
    }

    public static void A16(Bundle bundle, C0A7 c0a7, Class cls) {
        c0a7.A0G(bundle, cls, R.id._name_removed__res_0x7f0b0e4b);
        c0a7.A0G = true;
        Map map = C08O.A03;
        c0a7.A0X(AbstractC069208n.A01(cls));
        c0a7.A06();
    }

    public static void A17(IInterface iInterface, Parcel parcel, Parcelable parcelable) {
        parcel.writeInterfaceToken("com.meta.wearable.acdc.ACDCService");
        parcel.writeInt(1);
        parcelable.writeToParcel(parcel, 0);
        parcel.writeStrongInterface(iInterface);
    }

    public static void A18(Parcel parcel, boolean z) {
        parcel.writeValue(Boolean.valueOf(z));
    }

    public static void A19(View view) {
        Context context = view.getContext();
        C24750yX.A0C(context);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
    }

    public static void A1A(View view) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(view.getContext(), 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
    }

    public static void A1B(View view) {
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(view);
        }
    }

    public static void A1C(View view, float f, int i) {
        if (i != 0) {
            C24750yX.A0F(view.animate().setDuration(200L).scaleX(f).scaleY(f));
        } else {
            view.setScaleX(f);
            view.setScaleY(f);
        }
    }

    public static void A1D(View view, C44301x5 c44301x5, int i, int i2) {
        view.measure(AbstractC53732aN.A00(i), AbstractC53732aN.A00(i2));
        c44301x5.A01 = view.getMeasuredWidth();
        c44301x5.A00 = view.getMeasuredHeight();
    }

    public static void A1E(TextView textView) {
        textView.setMovementMethod(LinkMovementMethod.getInstance());
    }

    public static void A1F(TextView textView, C0M4 c0m4) {
        textView.setTextColor(((MigColorScheme) c0m4.get()).BCT());
    }

    public static void A1G(Fragment fragment) {
        C0X0 childFragmentManager = fragment.getChildFragmentManager();
        Map map = C08O.A03;
        childFragmentManager.A1O(AbstractC069208n.A01(C39419Ioj.class), 1);
    }

    public static void A1H(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, Object obj) {
        c62112rg.A7h(abstractC09640Lv, "event_data");
        c62112rg.A6X("page_id", Long.valueOf(Long.parseLong(((FbUserSessionImpl) obj).A00)));
    }

    public static void A1I(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, String str) {
        c62112rg.A7h(abstractC09640Lv, "event_data");
        c62112rg.A7f("avatar_session_id", str);
        c62112rg.A7f("product", "navigation");
    }

    public static void A1J(AbstractC09640Lv abstractC09640Lv, String str, String str2, int i) {
        abstractC09640Lv.A06("result_size", Long.valueOf(i));
        abstractC09640Lv.A07("search_query", str);
        abstractC09640Lv.A07("sticker_template_name", str2);
    }

    public static void A1K(C62112rg c62112rg, String str, String str2, String str3) {
        c62112rg.A7f("banner_feature", str);
        c62112rg.A7f("carrier_id", str2);
        c62112rg.A7f("eligibility_hash", str3);
    }

    public static void A1L(C62112rg c62112rg, String str, boolean z) {
        c62112rg.A7f("creation_session_id", str);
        c62112rg.A5N("is_selfie_view", Boolean.valueOf(z));
    }

    public static void A1M(SlidingViewGroup slidingViewGroup, float f) {
        C42035JuG c42035JuG;
        View childAt = slidingViewGroup.getChildAt(0);
        if (childAt == null || (c42035JuG = slidingViewGroup.A0A) == null) {
            return;
        }
        c42035JuG.A09 = childAt;
        c42035JuG.A0C = true;
        c42035JuG.A0M.A01(childAt, -f);
        c42035JuG.A0C = false;
        if (c42035JuG.A03 == 1) {
            c42035JuG.A0D(0);
        }
    }

    public static void A1N(C64U c64u, MontageReactionBadgeUserTileView montageReactionBadgeUserTileView) {
        Object obj = c64u.A05;
        C24750yX.A0K(obj, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
        ((Drawable) obj).setCallback(montageReactionBadgeUserTileView);
        Context context = montageReactionBadgeUserTileView.getContext();
        montageReactionBadgeUserTileView.A01 = context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f190014);
        montageReactionBadgeUserTileView.A00 = context.getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19000d);
    }

    public static void A1O(GraphQlCallInput graphQlCallInput, GraphQlCallInput graphQlCallInput2) {
        graphQlCallInput.A0A("param", "messages");
        C58472je c58472je = new C58472je(184);
        c58472je.A09("max_messages", 10);
        graphQlCallInput.A06(c58472je, "limit_clause");
        graphQlCallInput2.A06(graphQlCallInput, "messenger_thread");
    }

    public static void A1P(GraphQlQueryParamSet graphQlQueryParamSet, ImagineNetworkService imagineNetworkService, String str) {
        graphQlQueryParamSet.A06(str, TIM.A01(imagineNetworkService.A03));
        graphQlQueryParamSet.A06("surface_string_override", imagineNetworkService.A05);
    }

    public static void A1Q(C44301x5 c44301x5, C6J9 c6j9, int i, int i2) {
        AbstractC53732aN.A03(c44301x5, (float) c6j9.A00, i, i2);
    }

    public static void A1R(Layer layer) {
        layer.A0A(0.0f, 0.0f);
        layer.A08(-layer.A02);
        layer.A09(1.0f);
    }

    public static void A1S(AbstractC42001JtZ abstractC42001JtZ) {
        abstractC42001JtZ.A03 = true;
        abstractC42001JtZ.A05.setRotation(abstractC42001JtZ.A08());
    }

    public static void A1T(C6J1 c6j1, Object obj) {
        c6j1.A03(String.valueOf(obj.hashCode() & Integer.MAX_VALUE));
    }

    public static void A1U(Object obj, Object obj2) {
        HashMap map = new HashMap();
        map.put("screen", obj);
        map.put("action", obj2);
    }

    public static void A1V(Object obj, Object obj2, C28997Dkn c28997Dkn, int i) {
        c28997Dkn.A01 = obj;
        c28997Dkn.A02 = obj2;
        c28997Dkn.A00 = i;
    }

    public static void A1W(AbstractCollection abstractCollection, int i) {
        abstractCollection.remove(Integer.valueOf(i));
    }

    public static void A1X(AbstractCollection abstractCollection, Iterator it) {
        C4LQ c4lq = (C4LQ) ((C2D2) it.next()).A09();
        if (c4lq instanceof C2D5) {
            Bitmap bitmap = ((C2D5) c4lq).A04;
            C24750yX.A0C(bitmap);
            abstractCollection.add(bitmap);
        }
    }

    public static void A1Y(float[] fArr, float f, float f2) {
        fArr[4] = f;
        fArr[5] = f;
        fArr[6] = f2;
        fArr[7] = f2;
    }

    public static void A1Z(Object[] objArr, float f, float f2, int i) {
        objArr[i] = new PointF(f, f2);
    }

    public static boolean A1a(C273418w c273418w) {
        return C41321rL.A00((C41321rL) c273418w.A00.get()).A0p();
    }

    public static boolean A1b(GeneratedStickerSearchFragment generatedStickerSearchFragment) {
        return ((MobileConfigUnsafeContext) C146606sq.A00(GeneratedStickerSearchFragment.A06(generatedStickerSearchFragment))).Ac4(36319566307540415L);
    }
}

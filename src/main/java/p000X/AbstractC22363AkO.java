package p000X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.animation.OvershootInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.encryptedbackups.basefragment.BaseFragment;
import com.facebook.messaging.media.viewer.fragment.mediaview.MediaViewFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msgorcapinnedmessages.mca.MailboxMSGOrcaPinnedMessages$LoadViewDataOptions;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.callmanager.gen.CallApi;
import com.facebook.user.profilepic.PicSquare;
import com.facebook.user.profilepic.PicSquareUrlWithSize;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceUpdateMicIconEvent;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AkO */
/* loaded from: classes6.dex */
public abstract class AbstractC22363AkO {
    public static float A00(C36509HWk c36509HWk, HUH huh) {
        Rect rect = new Rect();
        Rect rect2 = new Rect();
        huh.A06(rect, c36509HWk);
        huh.A05(rect2);
        return (rect.height() * rect.width()) / (rect2.height() * rect2.width());
    }

    public static int A01(int i) {
        switch (i) {
            case 0:
                return 0;
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            case 9:
                return 9;
            case 10:
                return 10;
            case 11:
                return 11;
            case 12:
                return 12;
            case 13:
                return 13;
            case 14:
                return 14;
            case 15:
                return 15;
            case 16:
                return 16;
            case 17:
                return 17;
            case 18:
                return 18;
            case 19:
                return 19;
            case 20:
                return 20;
            case 21:
                return 21;
            case 22:
                return 22;
            case 23:
                return 23;
            case 24:
                return 24;
            case 25:
                return 25;
            case 26:
                return 26;
            case 27:
                return 27;
            case 28:
                return 28;
            case 29:
                return 29;
            case 30:
                return 30;
            case 31:
                return 31;
            case 32:
                return 32;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return 33;
            case 34:
                return 34;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return 35;
            case 36:
                return 36;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return 37;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return 38;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return 39;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return 40;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return 41;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return 42;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return 43;
            case 44:
                return 44;
            case 45:
                return 45;
            case 46:
                return 46;
            case 47:
                return 47;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return 48;
            default:
                return 49;
        }
    }

    public static int A02(InterfaceC881248q interfaceC881248q, int i) {
        return AbstractC480329m.A01(interfaceC881248q).A06(i);
    }

    public static long A03() {
        return Double.doubleToRawLongBits(15.0d);
    }

    public static long A04(float f) {
        return Float.floatToRawIntBits(f) | 9221683186994511872L;
    }

    public static long A05(int i) {
        if (i != 2) {
            return i != 4 ? 2L : 1L;
        }
        return 0L;
    }

    public static AnimatorSet A06(Object obj) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(obj, "alpha", 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(obj, "y", 0.0f);
        objectAnimatorOfFloat2.setInterpolator(new OvershootInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        return animatorSet;
    }

    public static Rect A07(Fragment fragment) {
        View view;
        View rootView;
        Rect rect = new Rect();
        Fragment fragment2 = fragment.mParentFragment;
        if (fragment2 != null && (view = fragment2.mView) != null && (rootView = view.getRootView()) != null) {
            rootView.getWindowVisibleDisplayFrame(rect);
        }
        return rect;
    }

    public static ShapeDrawable A08(Resources resources, float[] fArr, int i) {
        Arrays.fill(fArr, resources.getDimensionPixelOffset(i));
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, new RectF(0.0f, 0.0f, 0.0f, 0.0f), null));
        shapeDrawable.setPadding(new Rect(0, 0, 0, 0));
        shapeDrawable.mutate();
        return shapeDrawable;
    }

    public static Uri.Builder A09(String str) {
        return new Uri.Builder().scheme("fb-messenger").authority("community").appendQueryParameter("community_id", str);
    }

    public static Uri A0A(Resources resources, Uri.Builder builder, int i) {
        return builder.authority(resources.getResourcePackageName(i)).appendPath(resources.getResourceTypeName(i)).appendPath(resources.getResourceEntryName(i)).build();
    }

    public static ViewPropertyAnimator A0B(ViewPropertyAnimator viewPropertyAnimator, float f) {
        return viewPropertyAnimator.scaleX(f).scaleY(f);
    }

    public static C0PO A0C(C0A1 c0a1, int i) {
        C0PO c0poA0C = c0a1.A00.A0C(i);
        C24750yX.A0C(c0poA0C);
        return c0poA0C;
    }

    public static C34820Gfu A0D(Fragment fragment, String str) {
        return ((GDQ) AbstractC272018e.A07(fragment.requireContext(), 82473)).A03(fragment.requireContext(), str);
    }

    public static C53F A0E(InterfaceC84623wX interfaceC84623wX) {
        C53G c53gA00 = C53T.A00(C53F.A0P);
        c53gA00.A01(interfaceC84623wX);
        ((HTF) c53gA00).A05 = C53V.A05;
        c53gA00.A0M = true;
        return new C53F(c53gA00);
    }

    public static HT4 A0F(HT4 ht4, Class cls, int i) {
        return (HT4) ht4.A0L(-2045132926, cls, i);
    }

    public static C273418w A0G(AnonymousClass473 anonymousClass473) {
        return AbstractC29061Hl.A02(anonymousClass473, 66213);
    }

    public static AnonymousClass271 A0H(C41681s6 c41681s6, C2H4 c2h4, C29X c29x) {
        C57702iD c57702iDA05 = C57692iC.A05(c2h4.A00);
        c57702iDA05.A0G();
        c57702iDA05.A0p(36.0f);
        c57702iDA05.A0a(36.0f);
        c57702iDA05.A0D();
        c2h4.A00(c57702iDA05.A01);
        return C2H5.A0a(c41681s6, c2h4, c29x);
    }

    public static C29X A0I(C29X c29x, EnumC45451zD enumC45451zD, int i) {
        return new C29X(c29x, new C61682qx(C0RG.A0H, i, Double.doubleToRawLongBits(enumC45451zD.A00())));
    }

    public static C29X A0J(C29X c29x, EnumC45451zD enumC45451zD, int i) {
        return new C29X(c29x, new C61682qx(C0RG.A06, i, Double.doubleToRawLongBits(enumC45451zD.A00())));
    }

    public static C29X A0K(C29X c29x, EnumC45451zD enumC45451zD, int i) {
        return new C29X(c29x, new C61682qx(C0RG.A0A, i, Double.doubleToRawLongBits(enumC45451zD.A00())));
    }

    public static C29X A0L(C29X c29x, EnumC45451zD enumC45451zD, int i) {
        return new C29X(c29x, new C61682qx(C0RG.A03, i, Double.doubleToRawLongBits(enumC45451zD.A00())));
    }

    public static C29X A0M(C29X c29x, EnumC45451zD enumC45451zD, int i) {
        return new C29X(c29x, new C61682qx(C0RG.A07, i, Double.doubleToRawLongBits(enumC45451zD.A00())));
    }

    @NeverInline
    public static C29X A0N(C29X c29x, EnumC45451zD enumC45451zD, int i, long j) {
        return new C29X(new C29X(c29x, new C61682qx(C0RG.A0G, i, j)), new C61682qx(C0RG.A0H, i, Double.doubleToRawLongBits(enumC45451zD.A00())));
    }

    public static C29X A0O(C29X c29x, Integer num, double d, int i) {
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(d);
        return new C29X(new C29X(c29x, new C61682qx(C0RG.A0C, i, jDoubleToRawLongBits)), new C61682qx(num, i, jDoubleToRawLongBits));
    }

    public static C29X A0P(C29X c29x, Integer num, float f) {
        return new C29X(new C29X(c29x, new C61672qw(num, f, 1)), new C61672qw(C0RG.A0C, f, 1));
    }

    public static C29X A0Q(C29X c29x, Integer num, float f, int i) {
        return new C29X(new C29X(c29x, new C61672qw(num, f, i)), new C61672qw(C0RG.A01, f, i));
    }

    public static C45141yZ A0R(C45131yY c45131yY, C44101wk c44101wk, C2Q1 c2q1, Class cls, String str) {
        c2q1.A05(AbstractC90174Ip.A07(c44101wk, cls, str));
        c2q1.A04(AbstractC90174Ip.A0A(c44101wk, cls, str));
        c2q1.A03(AbstractC90174Ip.A0B(c44101wk, cls, str));
        c45131yY.A00(c2q1);
        C45141yZ c45141yZ = c45131yY.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    public static C51982Sb A0S() {
        C2SW c2sw = new C2SW();
        c2sw.A01 = 1;
        c2sw.A07 = new C2SY(new C44241wy(null, null, null, EnumC44251wz.A04, null, null, 2.0f, 0, 0, 0, false, false, false, false, true), null, null, false, false);
        return c2sw.ACS();
    }

    public static C5B3 A0T(S2B s2b, MigColorScheme migColorScheme, CharSequence charSequence, String str) {
        C24750yX.A0G(migColorScheme, 1);
        C5B3 c5b3 = new C5B3();
        c5b3.A02 = charSequence;
        c5b3.A04 = true;
        c5b3.A01 = migColorScheme;
        c5b3.A03 = str;
        c5b3.A00 = s2b;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c5b3;
    }

    public static C23061AwO A0U(BaseFragment baseFragment) {
        C23061AwO c23061AwOA02 = C93784aG.A02(baseFragment.requireContext(), baseFragment.A1f());
        c23061AwOA02.A0M(2132031743);
        c23061AwOA02.A05(2132031741);
        return c23061AwOA02;
    }

    public static C2HE A0V(C0DK c0dk, C41681s6 c41681s6, CharSequence charSequence, Object obj) {
        c0dk.A04(charSequence, "[learn_more_text]", new Object[]{obj}, 33);
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        c2heA05.A2q(c0dk.A00());
        return c2heA05;
    }

    public static C141436jZ A0W(C49D c49d, int i) {
        return new C141436jZ(AbstractC480029j.A08(c49d, i));
    }

    public static J2G A0X(L02 l02, C118825ig c118825ig) {
        Object objA07 = AbstractC42032JuC.A07(l02, c118825ig);
        C0CO.A02(objA07);
        return (J2G) objA07;
    }

    public static C1CP A0Y(String str, String str2) {
        C56662gH c56662gH = (C56662gH) C272118f.A01(16824);
        C1CP c1cp = new C1CP();
        c1cp.A04(str);
        c1cp.A0h = new PicSquare(new PicSquareUrlWithSize(c56662gH.A00(), str2), null, null);
        return c1cp;
    }

    public static C6J1 A0Z(String str, String str2, boolean z) {
        C45V c45v = new C45V();
        c45v.A03 = C0C4.A04(str);
        c45v.A04 = C4DM.A05;
        VideoDataSource videoDataSource = new VideoDataSource(c45v);
        C6J1 c6j1 = new C6J1();
        c6j1.A0Z = videoDataSource;
        c6j1.A0a = C6J3.AUDIO_ONLY;
        c6j1.A1F = z;
        c6j1.A0s = str2;
        c6j1.A2C = z;
        c6j1.A27 = false;
        return c6j1;
    }

    public static C72C A0a(InterfaceC1518978u interfaceC1518978u, Object obj) {
        AiVoiceUpdateMicIconEvent aiVoiceUpdateMicIconEvent = (AiVoiceUpdateMicIconEvent) obj;
        C72C c72c = (C72C) interfaceC1518978u.AWb(C72C.class);
        C24750yX.A0G(aiVoiceUpdateMicIconEvent, 0);
        boolean z = aiVoiceUpdateMicIconEvent.A00;
        if (c72c == null) {
            return new C72C(null, true, true, false, true, z, false, false);
        }
        return new C72C(c72c.A00, c72c.A01, c72c.A04, c72c.A05, c72c.A07, z, c72c.A06, c72c.A03);
    }

    @NeverInline
    public static AnonymousClass774 A0b(GalleryMediaItem galleryMediaItem, String str, boolean z, boolean z2) {
        C24750yX.A0G(galleryMediaItem, 2);
        AnonymousClass774 anonymousClass774 = new AnonymousClass774();
        anonymousClass774.A02 = "EditGalleryItemEvent";
        anonymousClass774.A00 = galleryMediaItem;
        anonymousClass774.A03 = z;
        anonymousClass774.A04 = z2;
        anonymousClass774.A01 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return anonymousClass774;
    }

    public static InterfaceC164527mK A0c(Object obj, Function1 function1) {
        return (InterfaceC164527mK) function1.invoke(obj);
    }

    public static C1510771f A0d(InterfaceC1518978u interfaceC1518978u, AnonymousClass705 anonymousClass705) {
        C1510771f c1510771f = new C1510771f(new TextWatcher[0]);
        C1510871g c1510871g = new C1510871g(anonymousClass705);
        c1510871g.A00 = c1510771f;
        interfaceC1518978u.Cvj(new AnonymousClass705(c1510871g));
        return c1510771f;
    }

    public static C1OU A0e(int i, int i2) {
        return new C1OU(new C1OT(AbstractC16250gj.A1H(new C1OS(i)), i2));
    }

    public static C51413Osp A0f(C0K4 c0k4) {
        return (C51413Osp) c0k4.getValue();
    }

    public static Enum A0g(HT4 ht4) {
        return ht4.A0h(EnumC25989CMj.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -306608466);
    }

    public static IllegalArgumentException A0h(Object obj) {
        StringBuilder sb = new StringBuilder();
        sb.append("Unknown ViewModel class: ");
        sb.append(obj);
        return new IllegalArgumentException(sb.toString());
    }

    public static Integer A0i(HT4 ht4, Class cls, int i) {
        TreeJNI treeJNIA0L = ht4.A0L(1481625679, cls, i);
        if (treeJNIA0L != null) {
            return Integer.valueOf(treeJNIA0L.getIntValue(3059181));
        }
        return null;
    }

    public static Integer A0j(Object obj) {
        return Integer.valueOf(((CallModel) obj).inCallState);
    }

    public static String A0k(HT8 ht8, Fragment fragment, CharSequence charSequence) {
        ht8.A0P(charSequence);
        ht8.A04();
        return fragment.requireContext().getResources().getString(2132018346);
    }

    public static String A0l(HT4 ht4) {
        return ht4.A0t(-1548283250);
    }

    public static String A0m(MJX mjx, Map map) {
        return (String) map.remove(mjx.value);
    }

    public static String A0n(C41731sB c41731sB, int i) {
        String strA0C = c41731sB.A0C(i);
        return strA0C == null ? "" : strA0C;
    }

    public static String A0o(C131016Ek c131016Ek) {
        C6ET c6et = (C6ET) c131016Ek.A01.A01.A00(C6ET.A01);
        if (c6et != null) {
            return c6et.A00;
        }
        return null;
    }

    public static String A0p(Iterator it) {
        Number number = (Number) it.next();
        C24750yX.A0F(number);
        return AbstractC18130li.A0F(AbstractC17850l8.A00(number.intValue()), 8);
    }

    public static UnsupportedOperationException A0q() {
        return new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    public static HashSet A0r(String str) {
        return AbstractC23750vr.A05(str);
    }

    public static List A0s() {
        return AbstractC16250gj.A1H(6, 14, 26, 6, 22, 4, 12, 12, 24, 10, 14, 22, 8, 16, 14, 6, 18, 14, 4);
    }

    public static C0K4 A0t(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C191228zL(obj, i));
    }

    public static void A0u(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        C24750yX.A0G(obj, i);
        C24750yX.A0G(obj2, 4);
        C24750yX.A0G(obj3, 5);
        C24750yX.A0G(obj4, 6);
    }

    public static void A0v(Context context, View view, MigColorScheme migColorScheme) {
        C39319Imt c39319ImtA00 = C39319Imt.A00(null, view, context.getString(2132025968), 0);
        c39319ImtA00.A0B(migColorScheme.B7P());
        c39319ImtA00.A0C(migColorScheme.AeB());
        c39319ImtA00.A06();
    }

    public static void A0w(Drawable drawable, C41681s6 c41681s6, C2H4 c2h4, C29X c29x, int i) {
        C49312Fh c49312FhA05 = C49302Fg.A05(c41681s6, i);
        c49312FhA05.A2S(drawable);
        c49312FhA05.A2Q();
        c49312FhA05.A2P();
        AbstractC49322Fi.A00(c49312FhA05, c29x);
        c2h4.A00(c49312FhA05.A2N());
    }

    public static void A0x(Bundle bundle, Parcelable parcelable, String str) {
        bundle.putParcelable(str, new OpaqueParcelable(parcelable));
    }

    public static void A0y(View view) {
        C39319Imt c39319ImtA00 = C39319Imt.A00(null, view, view.getContext().getString(2132025549), 0);
        AbstractC37304Hmt abstractC37304Hmt = c39319ImtA00.A0C;
        C24750yX.A0C(abstractC37304Hmt);
        ViewGroup.LayoutParams layoutParams = abstractC37304Hmt.getLayoutParams();
        C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.gravity = 80;
        abstractC37304Hmt.setLayoutParams(layoutParams2);
        c39319ImtA00.A0C.A00 = 1;
        c39319ImtA00.A06();
    }

    public static void A0z(View view) {
        view.setClickable(true);
        view.setImportantForAccessibility(2);
    }

    public static void A10(View view) {
        Object systemService = view.getContext().getSystemService("input_method");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static void A11(View view) {
        Object systemService = view.getContext().getSystemService("input_method");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static void A12(Fragment fragment) {
        C0X0 parentFragmentManager = fragment.getParentFragmentManager();
        Bundle bundle = new Bundle();
        bundle.putBoolean("mc_ai_bot_mentions_nux_accepted_key", true);
        parentFragmentManager.A1P("mc_ai_bot_mentions_nux_request_key", bundle);
    }

    public static void A13(Fragment fragment) {
        Toast.makeText(fragment.requireContext(), fragment.getString(2132022106), 1).show();
    }

    public static void A14(Fragment fragment) {
        Window window;
        FragmentActivity activity = fragment.getActivity();
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        window.setSoftInputMode(16);
    }

    public static void A15(AnonymousClass088 anonymousClass088, AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg) {
        c62112rg.A5q(anonymousClass088, "product_type");
        c62112rg.A5q(MKL.ANDROID, "platform");
        c62112rg.A6X("actual_event_time", Long.valueOf(System.currentTimeMillis()));
        c62112rg.A7h(abstractC09640Lv, "event_payload");
    }

    public static void A16(AnonymousClass088 anonymousClass088, C62112rg c62112rg, long j) {
        c62112rg.A6X(TraceFieldType.RequestID, Long.valueOf(j));
        c62112rg.A6X("request_position", 1L);
        c62112rg.A5q(anonymousClass088, "request_channel");
        c62112rg.Beo();
    }

    public static void A17(AnonymousClass088 anonymousClass088, C62112rg c62112rg, Object obj, String str, String str2) {
        c62112rg.A7f("event", str);
        c62112rg.A5q(anonymousClass088, "entrypoint");
        c62112rg.A7f("session_id", str2);
        c62112rg.A6Z("extra_data", C03S.A01(new C03R("flow_type", obj)));
        c62112rg.A7f("canonical_nav_chain", AbstractC55752eO.A00);
        c62112rg.Beo();
    }

    public static void A18(AnonymousClass088 anonymousClass088, C62112rg c62112rg, String str) {
        c62112rg.A7f("session_id", str);
        c62112rg.A5q(anonymousClass088, "entrypoint");
        c62112rg.A7f("canonical_nav_chain", AbstractC55752eO.A00);
        c62112rg.Beo();
    }

    @NeverInline
    public static void A19(C0Ma c0Ma, String str, int i) {
        c0Ma.A00.A69(str, Integer.valueOf(i));
    }

    public static void A1A(AbstractC09640Lv abstractC09640Lv, AbstractC09640Lv abstractC09640Lv2, AbstractC09640Lv abstractC09640Lv3, C62112rg c62112rg, String str) {
        abstractC09640Lv.A02(abstractC09640Lv2, str);
        c62112rg.A0C();
        c62112rg.A7h(abstractC09640Lv3, "surface");
        c62112rg.A7h(abstractC09640Lv, "target");
        c62112rg.Beo();
    }

    public static void A1B(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, String str) {
        abstractC09640Lv.A07("entrypoint", str);
        c62112rg.A7h(abstractC09640Lv, "event_data");
        c62112rg.A6X("page_id", null);
        c62112rg.Beo();
    }

    public static void A1C(AbstractC09640Lv abstractC09640Lv, C62112rg c62112rg, String str) {
        abstractC09640Lv.A07("id", str);
        c62112rg.A7h(abstractC09640Lv, "page");
    }

    public static void A1D(AbstractC09640Lv abstractC09640Lv, ThreadKey threadKey, long j) {
        abstractC09640Lv.A06("thread_id", Long.valueOf(j));
        EnumC140696i7 enumC140696i7A00 = C7UN.A00(threadKey);
        if (enumC140696i7A00 != null) {
            abstractC09640Lv.A01(enumC140696i7A00, "thread_type");
        }
    }

    public static void A1E(C56332fO c56332fO, ThreadKey threadKey, String str, String str2, boolean z) {
        c56332fO.A0C("thread_id", str);
        c56332fO.A0C(TraceFieldType.TransportType, str2);
        c56332fO.A0C("thread_type", threadKey.A06.toString());
        c56332fO.A0E(Boolean.valueOf(z));
        c56332fO.Beo();
    }

    public static void A1F(C62112rg c62112rg, ThreadKey threadKey, String str) {
        c62112rg.A7f("picker_location", str);
        c62112rg.A7f("thread_key", threadKey.A0z());
        c62112rg.A7f("new_theme_color", null);
    }

    public static void A1G(C62112rg c62112rg, Object obj, Object obj2) {
        c62112rg.A6Z("extra_data", C03S.A01(new C03R(obj, obj2)));
        c62112rg.A7f("canonical_nav_chain", AbstractC55752eO.A00);
        c62112rg.Beo();
    }

    @NeverInline
    public static void A1H(C62112rg c62112rg, String str, long j) {
        c62112rg.A7f("creation_session_id", str);
        c62112rg.A5q(CO5.A03, "send_source");
        c62112rg.A6X("absolute_position", Long.valueOf(j));
        c62112rg.A0D("is_download");
    }

    public static void A1I(C62112rg c62112rg, boolean z) {
        if (c62112rg.isSampled()) {
            c62112rg.A5N("is_ai_studio_agent", Boolean.valueOf(!z));
            c62112rg.Beo();
        }
    }

    public static void A1J(C2H4 c2h4, int i) {
        c2h4.A00(new C25149BrG(i));
    }

    public static void A1K(InterfaceC881248q interfaceC881248q, C2IM c2im, long j) {
        c2im.A2g(C2H6.A00(AbstractC480329m.A01(interfaceC881248q), j));
        c2im.A2c(C2H6.A00(AbstractC480329m.A01(interfaceC881248q), j));
        c2im.A2e(C2H6.A00(AbstractC480329m.A01(interfaceC881248q), j));
    }

    public static void A1L(C45131yY c45131yY, C44101wk c44101wk, C2Q1 c2q1, Class cls, String str) {
        c2q1.A05(AbstractC90174Ip.A0C(c44101wk, cls, str));
        c2q1.A04(AbstractC90174Ip.A08(c44101wk, cls, str));
        c2q1.A03(AbstractC90174Ip.A09(c44101wk, cls, str));
        c45131yY.A00(c2q1);
    }

    public static void A1M(C2IM c2im, boolean z) {
        c2im.A2Q();
        c2im.A2k(z ? 1 : 0);
        c2im.A2X();
        c2im.A2h(1.0f);
        c2im.A37(z);
        c2im.A2m(z ? 1 : 0);
        c2im.A2T();
        c2im.A33(null);
    }

    public static void A1N(C31881Euy c31881Euy, ImmutableList immutableList) {
        c31881Euy.A2S(immutableList);
        c31881Euy.A2Q(EnumC45451zD.A07.A00());
        c31881Euy.A2P(EnumC45451zD.A03.A00());
    }

    public static void A1O(FriendsTabFragment friendsTabFragment) {
        if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) C273518x.A00(131089).A00.get())).Ac4(72341890809012105L)) {
            friendsTabFragment.A0N.stop();
        }
    }

    public static void A1P(MediaViewFragment mediaViewFragment) {
        ((C133746Pz) mediaViewFragment.A1Q.A00.get()).A02(new C152387Av(2132022332));
    }

    public static void A1Q(C2HE c2he, int i) {
        c2he.A2h(i);
        c2he.A2Y();
        c2he.A2U();
    }

    public static void A1R(MailboxMSGOrcaPinnedMessages$LoadViewDataOptions mailboxMSGOrcaPinnedMessages$LoadViewDataOptions) {
        mailboxMSGOrcaPinnedMessages$LoadViewDataOptions.changedStoredProcedures = AbstractC23750vr.A07("orca_pinned_message_list", "orca_thread_model", "orca_participant_list", "orca_non_participant_sender_list");
    }

    public static void A1S(C80113nm c80113nm) {
        InterfaceC186928qq interfaceC186928qq;
        CallApi callApiAZD;
        String str = c80113nm.A04;
        if (str == null || (interfaceC186928qq = (InterfaceC186928qq) C8S7.A01.invoke(str)) == null || (callApiAZD = interfaceC186928qq.AZD()) == null) {
            return;
        }
        callApiAZD.end(1, "clicked_dialog_to_end_ongoing_call_to_start_ai_bot_voice_call", true);
    }

    public static void A1T(Long l, Object obj, Object obj2, String str) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) obj, C1OD.A02, str);
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A6X("page_id", AbstractC18180ln.A0g(((FbUserSessionImpl) obj2).A00));
            c62112rgA00.A6X("post_id", l);
            c62112rgA00.Beo();
        }
    }

    public static void A1U(Object obj, Object obj2, Object obj3, Object obj4) {
        C24750yX.A0G(obj, 1);
        C24750yX.A0G(obj2, 2);
        C24750yX.A0G(obj3, 3);
        C24750yX.A0G(obj4, 4);
    }

    @NeverInline
    public static void A1V(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        C24750yX.A0G(obj, 2);
        C24750yX.A0G(obj2, 3);
        C24750yX.A0G(obj3, 4);
        C24750yX.A0G(obj4, 5);
        C24750yX.A0G(obj5, 6);
    }

    public static void A1W(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        C24750yX.A0G(obj, 6);
        C24750yX.A0G(obj2, 11);
        C24750yX.A0G(obj3, 26);
        C24750yX.A0G(obj4, 28);
        C24750yX.A0G(obj5, 29);
    }

    public static void A1X(Object obj, String str, String str2) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) obj, C1OD.A02, str);
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("qr_unique_id", str2);
            c62112rgA00.Beo();
        }
    }

    public static void A1Y(Object obj, Map map, int i) {
        map.put("tile_index", String.valueOf(i));
        map.put("current_screen", "results");
        map.put("prompt_id", String.valueOf(obj));
    }

    @NeverInline
    public static void A1Z(Object obj, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C36563HYq(obj, null, i), c4d0, 3);
    }

    public static boolean A1a(C1510871g c1510871g, String str) {
        c1510871g.A00(str);
        c1510871g.A03 = !AbstractC18130li.A0Q(str);
        return str.length() > 0;
    }

    public static int[] A1b() {
        return new int[]{Color.parseColor("#F8E2F2"), Color.parseColor("#DDEDFE"), Color.parseColor("#DDF5ED")};
    }
}

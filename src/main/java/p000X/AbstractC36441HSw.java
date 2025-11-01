package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.icu.text.DateFormat;
import android.icu.util.TimeZone;
import android.media.MediaPlayer;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.facebook.dialtone.switcher.DialtoneManualSwitcher;
import com.facebook.drawingview.DrawingView;
import com.facebook.drawingview.model.DrawPoint;
import com.facebook.drawingview.model.Stroke;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.p116ui.media.contentsearch.ContentSearchResultItemView;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.resources.p103ui.FbToggleButton;
import com.facebook.widget.FlowLayout;
import com.facebook.zero.optin.activity.ZeroOptinInterstitialActivity;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.model.MediaEditE2eeAttachment;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* renamed from: X.HSw */
/* loaded from: classes8.dex */
public abstract class AbstractC36441HSw {
    public static int A00(Context context, float f, int i) {
        return AbstractC43351vP.A06(AbstractC41838JqJ.A01(context, i), Math.round(Color.alpha(r1) * f));
    }

    public static int A01(TextView textView, CharSequence charSequence) {
        if (AbstractC29281Ij.A0A(charSequence)) {
            return 8;
        }
        textView.setText(charSequence);
        return 0;
    }

    public static Bitmap A02(Bitmap bitmap, float f) {
        int iRint = (int) Math.rint(bitmap.getWidth() / f);
        int iRint2 = (int) Math.rint(bitmap.getHeight() / f);
        AbstractC11090Sv.A00(bitmap);
        return Bitmap.createScaledBitmap(bitmap, iRint, iRint2, true);
    }

    public static BTQ A03(BTQ btq, AbstractC52734PsS abstractC52734PsS, QR6 qr6, EnumC52261PjT enumC52261PjT, C0WC c0wc) {
        UUID uuid = qr6.A05;
        UUID uuid2 = qr6.A04;
        BTQ btq2 = new BTQ(abstractC52734PsS, QR6.A00(qr6.A00, qr6.A02, qr6.A01, enumC52261PjT, uuid, uuid2), (InterfaceC44567Kyn) btq.A02);
        c0wc.D60(btq2);
        return btq2;
    }

    public static C26u A04(C41681s6 c41681s6, C22826AsK c22826AsK) {
        c22826AsK.A01.A07 = false;
        c22826AsK.A2S(true);
        c22826AsK.A0K();
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2P(c22826AsK.A2N());
        return c26uA01;
    }

    public static C29X A05(C29X c29x) {
        return new C29X(c29x, new C61682qx(C0RG.A0N, 1, Double.doubleToRawLongBits(0.0d)));
    }

    public static C29X A06(C29X c29x, Integer num, Integer num2, int i) {
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(32.0d);
        return new C29X(new C29X(c29x, new C61682qx(num, i, jDoubleToRawLongBits)), new C61682qx(num2, i, jDoubleToRawLongBits));
    }

    public static C45111yW A07(C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(515262072463507L));
        return c45111yWA00;
    }

    public static C45111yW A08(C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        String string = Long.toString(0L);
        C24750yX.A0C(string);
        c45111yWA00.A03(C53582a8.class, new C53582a8(string));
        return c45111yWA00;
    }

    public static C209359xQ A09(PlatformGenericAttachmentItem platformGenericAttachmentItem, CallToAction callToAction) {
        String str = platformGenericAttachmentItem.A0A;
        return new C209359xQ(C6ZO.A09.A00(EnumC32459FLb.A0N, callToAction, str), null, "xma_action_cta_clicked");
    }

    public static C38466IMl A0A(C1GB c1gb, InterfaceC22548AnS interfaceC22548AnS, int i) {
        C24750yX.A0G(interfaceC22548AnS, 1);
        C38466IMl c38466IMl = new C38466IMl();
        c38466IMl.A03 = interfaceC22548AnS;
        c38466IMl.A01 = i;
        c38466IMl.A00 = i;
        c38466IMl.A02 = c1gb;
        return c38466IMl;
    }

    public static IO1 A0B(InterfaceC44193Ksb interfaceC44193Ksb, String str, String str2) {
        C24750yX.A0G(interfaceC44193Ksb, 3);
        IO1 io1 = new IO1();
        io1.A05 = str;
        io1.A06 = str2;
        io1.A04 = interfaceC44193Ksb;
        io1.A0B = true;
        io1.A01 = 0L;
        io1.A0A = true;
        return io1;
    }

    public static CharSequence A0C(CharSequence charSequence, List list) {
        CharSequence[] charSequenceArr = (CharSequence[]) list.toArray(new CharSequence[0]);
        return TextUtils.expandTemplate(charSequence, (CharSequence[]) Arrays.copyOf(charSequenceArr, charSequenceArr.length));
    }

    public static Object A0D(Parcel parcel, Iterator it) {
        Map.Entry entry = (Map.Entry) it.next();
        parcel.writeString((String) entry.getKey());
        return entry.getValue();
    }

    public static String A0E(ImagineSource imagineSource) {
        if (TIM.A00(imagineSource) == EnumC56836SXz.A0y) {
            return imagineSource.toString();
        }
        return null;
    }

    public static String A0F(String str, Locale locale, long j) {
        DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton(str, locale);
        instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
        return instanceForSkeleton.format(new Date(j));
    }

    public static Throwable A0G(Object obj) {
        C39594Irk c39594Irk;
        if (!(obj instanceof C39594Irk) || (c39594Irk = (C39594Irk) obj) == null) {
            return null;
        }
        return c39594Irk.A00;
    }

    public static HashSet A0H() {
        return AbstractC23750vr.A05("APPLICATION_RECEIVED", "AWAITING_PAYMENT", "CASH_ON_DELIVERY", "COMPLETED", "CUSTOM_LABEL", "DEPOSIT_RECEIVED", "FOLLOW_UP_SCHEDULED", "HOME_TOUR_COMPLETED", "HOME_TOUR_SCHEDULED", "LEASE_SIGNED", "MEETING_PLAN_ACCEPTED", "MEETING_PLAN_PENDING", "NEEDS_SHIPPING", "NOT_PURSUING", "OFFER_ACCEPTED", "OFFER_PENDING", "PAID", "SALE_PENDING", "SHIPPED", "SOLD", "TEST_DRIVE_COMPLETED", "TEST_DRIVE_SCHEDULED");
    }

    public static Iterator A0I(CharSequence charSequence) {
        return AbstractC12100Xa.A0k(C09O.A03(C09O.A0A(C43967KoK.A00, C09O.A05(C43966KoJ.A00, new C03L("@\\[(\\d+)(:\\d+)?:(.+?)]").A05(charSequence))))).iterator();
    }

    public static Map A0J(MetaAILoggingParams metaAILoggingParams, Object obj) {
        return C05A.A0D(new C03R("app_session_id", metaAILoggingParams.A02), new C03R("surface_session_id", metaAILoggingParams.A09), new C03R("entrypoint", metaAILoggingParams.A07), new C03R("camera_entry_point", metaAILoggingParams.A06), new C03R("unknown_source", obj));
    }

    public static void A0K(Context context, Resources resources, View view, int i, int i2) {
        view.setPadding(resources.getDimensionPixelOffset(i), view.getPaddingTop(), context.getResources().getDimensionPixelOffset(i2), view.getPaddingBottom());
    }

    public static void A0L(Context context, View view, InterfaceC22548AnS interfaceC22548AnS, int i) {
        String string = context.getString(i);
        C24750yX.A0C(string);
        C39319Imt c39319ImtA00 = C39319Imt.A00(null, view, string, -1);
        c39319ImtA00.A0B(interfaceC22548AnS.CsH(C0RG.A01));
        c39319ImtA00.A0C(interfaceC22548AnS.CsH(C0RG.A0c));
        c39319ImtA00.A0A(interfaceC22548AnS.CsH(C0RG.A0e));
        c39319ImtA00.A0D(null, null);
        c39319ImtA00.A0C.A00 = 0;
        c39319ImtA00.A09(null);
        c39319ImtA00.A06();
    }

    public static void A0M(Path path, float f, float f2, float f3, float f4) {
        path.setFillType(Path.FillType.EVEN_ODD);
        path.moveTo(f, f2);
        double d = f;
        double d2 = f3;
        double d3 = f4 / 2.0d;
        double d4 = d2 - d3;
        double d5 = f2;
        path.lineTo((float) (d - (100.0d * Math.cos(d4))), (float) (d5 - (100.0d * Math.sin(d4))));
        path.moveTo(f, f2);
        double d6 = d2 + d3;
        path.lineTo((float) (d - (100.0d * Math.cos(d6))), (float) (d5 - (100.0d * Math.sin(d6))));
    }

    public static void A0N(Path path, AbstractList abstractList, int i) {
        path.lineTo(((PointF) abstractList.get(i)).x, ((PointF) abstractList.get(i)).y);
    }

    public static void A0O(Drawable drawable, C37099HiW c37099HiW, int i) {
        int iA00 = C37099HiW.A00(c37099HiW);
        Rect rect = c37099HiW.A09;
        int i2 = (iA00 - i) / 2;
        int i3 = (iA00 + i) / 2;
        rect.set(i2, i2, i3, i3);
        drawable.setBounds(rect);
    }

    public static void A0P(Parcel parcel, Enum r3) {
        if (r3 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(r3.name());
        }
    }

    public static void A0Q(View view, View view2, ViewGroup viewGroup) {
        viewGroup.addView(view, new FrameLayout.LayoutParams(-1, -1));
        viewGroup.addView(view2, new FrameLayout.LayoutParams(-1, -1));
    }

    public static void A0R(View view, ContentSearchResultItemView contentSearchResultItemView, int i) {
        LottieAnimationView lottieAnimationView;
        C5ME c5me;
        view.setVisibility(i);
        contentSearchResultItemView.A03.setVisibility(8);
        if (contentSearchResultItemView.A01 != null) {
            contentSearchResultItemView.A0E.get();
            ImageView imageView = contentSearchResultItemView.A01;
            C24750yX.A0G(imageView, 0);
            if ((imageView instanceof LottieAnimationView) && (lottieAnimationView = (LottieAnimationView) imageView) != null && (c5me = lottieAnimationView.A08.A0U) != null && c5me.A08) {
                lottieAnimationView.A04();
            }
            contentSearchResultItemView.A01.setVisibility(8);
        }
    }

    public static void A0S(TextView textView, boolean z) {
        textView.setTextIsSelectable(z);
        textView.setFocusable(z);
        textView.setFocusableInTouchMode(z);
        textView.setEnabled(z);
        textView.setClickable(z);
        textView.setLongClickable(z);
    }

    public static void A0T(AnonymousClass088 anonymousClass088, C0Ma c0Ma, Throwable th) {
        c0Ma.A08(anonymousClass088, "update_trigger");
        c0Ma.A0C("exception_type", th.getClass().getName());
        c0Ma.A0C("exception_trace", Arrays.toString(th.getStackTrace()));
        c0Ma.A0C("exception_message", th.getMessage());
        c0Ma.Beo();
    }

    public static void A0U(AnonymousClass088 anonymousClass088, C62112rg c62112rg, long j) {
        c62112rg.A5q(anonymousClass088, "logged_in_user_type");
        c62112rg.A5g("client_timestamp_ms", Double.valueOf(j / 1.0d));
        c62112rg.A7f("thread_id", null);
        c62112rg.A7f("consumer_id", null);
        c62112rg.A7f("referrer", null);
        c62112rg.A7f("client_experiment_data", null);
    }

    public static void A0V(AbstractC09640Lv abstractC09640Lv, int i, int i2) {
        abstractC09640Lv.A06("page_number", Long.valueOf(i));
        abstractC09640Lv.A06("total_pages", Long.valueOf(i2));
    }

    public static void A0W(C62112rg c62112rg, Boolean bool, long j) {
        c62112rg.A6X("thread_id", Long.valueOf(j));
        c62112rg.A5N("is_try_again_sticker", bool);
        c62112rg.Beo();
    }

    public static void A0X(C62112rg c62112rg, String str) {
        c62112rg.A6X("page_id", -1L);
        c62112rg.A7f("ig_account_id", null);
        c62112rg.A6X("business_presence_node_id", -1L);
        c62112rg.A7f("logged_in_user_id", str);
    }

    public static void A0Y(C49Y c49y) {
        c49y.Cur(new Intent("com.facebook.zero.ACTION_ZERO_REFRESH_TOKEN").putExtra("zero_token_request_reason", "optin"));
    }

    public static void A0Z(DrawingView drawingView, DrawPoint drawPoint, Stroke stroke, float f, float f2) {
        stroke.mDrawPoints.add(drawPoint);
        Paint paint = drawingView.A0P;
        Canvas canvasA00 = DrawingView.A00(drawingView);
        C24750yX.A0F(canvasA00);
        drawPoint.A00(canvasA00, paint, drawingView);
        drawingView.A03 = f;
        drawingView.A04 = f2;
    }

    public static void A0a(GraphQlCallInput graphQlCallInput, MediaEditE2eeAttachment mediaEditE2eeAttachment, String str) {
        graphQlCallInput.A0A("attachment_message_timestamp", str);
        graphQlCallInput.A09(TraceFieldType.ContentType, Integer.valueOf(mediaEditE2eeAttachment.A00));
        graphQlCallInput.A0A("direct_path", mediaEditE2eeAttachment.A04);
        graphQlCallInput.A0A("encrypted_hash", mediaEditE2eeAttachment.A05);
        graphQlCallInput.A0A("media_key", mediaEditE2eeAttachment.A06);
        graphQlCallInput.A0A("media_key_timestamp", String.valueOf(mediaEditE2eeAttachment.A01));
        graphQlCallInput.A0A("plaintext_hash", mediaEditE2eeAttachment.A07);
    }

    public static void A0b(GraphQlQueryParamSet graphQlQueryParamSet, C84783ws c84783ws) {
        c84783ws.A00 = graphQlQueryParamSet;
        C1F6 c1f6 = new C1F6();
        c1f6.A08(1735518709);
        c1f6.A08(-338181066);
        c1f6.A08(109250890);
        c1f6.build();
    }

    public static void A0c(C58462jc c58462jc, JOC joc, IVN ivn, BitSet bitSet, boolean z) {
        ivn.A00 = c58462jc;
        bitSet.set(1);
        ivn.A01 = joc;
        bitSet.set(2);
        ivn.A02 = z;
        bitSet.set(3);
    }

    public static void A0d(C1287564u c1287564u, AbstractC88894Cm abstractC88894Cm, AnonymousClass277 anonymousClass277) {
        c1287564u.A09(anonymousClass277, C01872._name_removed__res_0x7f180347);
        c1287564u.A0B(anonymousClass277, C01882._name_removed__res_0x7f19002f);
        abstractC88894Cm.A1U(c1287564u.A01());
    }

    public static void A0e(C51932Rw c51932Rw) {
        AnonymousClass488 anonymousClass488 = C2IU.A00;
        c51932Rw.A03(anonymousClass488);
        c51932Rw.A01(0.0f);
        c51932Rw.A02 = new C2S0(new AccelerateInterpolator(), 500);
        c51932Rw.A03(anonymousClass488);
        c51932Rw.A02(0.0f);
        c51932Rw.A02 = new C2S0(new DecelerateInterpolator(), 500);
    }

    public static void A0f(C45111yW c45111yW) {
        c45111yW.A03(C53582a8.class, new C53582a8(Long.toString(0L)));
    }

    public static void A0g(FlowLayout flowLayout) {
        flowLayout.A02 = -1;
        flowLayout.A01 = 0;
        flowLayout.A04 = 0;
        flowLayout.A00 = 51;
        flowLayout.A03 = 1;
    }

    public static void A0h(ZeroOptinInterstitialActivity zeroOptinInterstitialActivity) {
        zeroOptinInterstitialActivity.A02 = (ViewGroup) zeroOptinInterstitialActivity.A2e(R.id._name_removed__res_0x7f0b0ffe);
        zeroOptinInterstitialActivity.A0J = (FbTextView) zeroOptinInterstitialActivity.A2e(R.id._name_removed__res_0x7f0b1008);
    }

    public static void A0i(ImmersiveVideoPlayerView immersiveVideoPlayerView) throws IllegalStateException {
        ((MediaPlayer) immersiveVideoPlayerView.A0H.getValue()).start();
        immersiveVideoPlayerView.getHandler().postDelayed(immersiveVideoPlayerView.A0G, 50L);
        ImmersiveVideoPlayerView.A04(immersiveVideoPlayerView, C0RG.A0C);
    }

    public static void A0j(Object obj, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(obj);
        AbstractC17300kB.A05("KFrescoController", sb.toString());
    }

    public static void A0k(Object obj, AbstractMap abstractMap, int i) {
        C91204No c91204No = (C91204No) abstractMap.get(obj);
        if (c91204No != null) {
            C91194Nm c91194Nm = c91204No.A03;
            c91194Nm.A0q = i;
            c91194Nm.A0r = -1;
            c91194Nm.A09 = -1;
            c91194Nm.A0B = -1;
            c91194Nm.A0A = -1;
        }
    }

    public static void A0l(AbstractCollection abstractCollection, Iterator it) {
        CallToAction callToActionA00 = AbstractC121895oX.A00((C121885oW) it.next());
        if (callToActionA00 != null) {
            abstractCollection.add(callToActionA00);
        }
    }

    public static void A0m(AbstractCollection abstractCollection, String[] strArr, int i) {
        abstractCollection.add(new C03L(AbstractC10760Rg.A0k("^(", strArr[i], "\\b).*$"), EnumC18340m4.A04));
    }

    public static void A0n(C0K4 c0k4, short s) {
        ((QuickPerformanceLogger) c0k4.getValue()).markerEnd(325725822, s);
        ((QuickPerformanceLogger) c0k4.getValue()).markerEnd(325715839, s);
        ((QuickPerformanceLogger) c0k4.getValue()).markerEnd(325724260, s);
    }

    public static void A0o(C0WC c0wc) {
        InterfaceC44567Kyn interfaceC44567Kyn;
        BTQ btq = (BTQ) c0wc.getValue();
        if (btq == null || (interfaceC44567Kyn = (InterfaceC44567Kyn) btq.A02) == null) {
            return;
        }
        interfaceC44567Kyn.close();
    }

    public static boolean A0p(Context context, DialtoneManualSwitcher dialtoneManualSwitcher, C41611rx c41611rx) {
        FbToggleButton fbToggleButton = dialtoneManualSwitcher.A0J;
        Typeface typeface = Typeface.DEFAULT_BOLD;
        fbToggleButton.setTypeface(typeface);
        dialtoneManualSwitcher.A0E.setTypeface(typeface);
        dialtoneManualSwitcher.A0G.setBackgroundColor(c41611rx.A03(context, EnumC41571rt.A2U));
        dialtoneManualSwitcher.A0G.setVisibility(0);
        dialtoneManualSwitcher.A0F.setVisibility(0);
        return false;
    }

    public static boolean A0q(ZeroOptinInterstitialActivity zeroOptinInterstitialActivity, int i) {
        if (i != 0) {
            return false;
        }
        zeroOptinInterstitialActivity.A0E.setText(zeroOptinInterstitialActivity.A0N);
        zeroOptinInterstitialActivity.A0E.setContentDescription(zeroOptinInterstitialActivity.A0N);
        zeroOptinInterstitialActivity.A0E.setVisibility(0);
        return true;
    }
}

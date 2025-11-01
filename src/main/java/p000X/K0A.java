package p000X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.viewpager.widget.ViewPager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.bugreporter.activity.bugreport.BugReportFragment;
import com.facebook.bugreporter.imageannotation.BugReportImageAnnotationFragment;
import com.facebook.bugreporter.imagepicker.BugReporterImagePickerDoodleFragment;
import com.facebook.bugreporter.imagepicker.BugReporterImagePickerFragment;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.dialtone.switcher.DialtoneManualSwitcher;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.maps.GenericMapsFragment;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.facebook.messaging.business.attachments.media.model.PlatformMediaAttachmentVideoData;
import com.facebook.messaging.business.attachments.media.views.PlatformMediaAttachmentVideoView;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.plugins.suggestasyoutype.disclosure.SAYTDisclosureBanner;
import com.facebook.messaging.emoji.MessengerEmojiColorPickerFragment;
import com.facebook.messaging.emoji.MessengerEmojiColorPickerView;
import com.facebook.messaging.internalprefs.fxpf.FXPFServiceCacheDebugFragment;
import com.facebook.messaging.livelocation.xma.LiveLocationActiveXMAView;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.composer.p054ui.EditorToolsIcon;
import com.facebook.messaging.montage.widget.reboundhorizontalscrollview.ReboundHorizontalScrollView;
import com.facebook.messaging.nativepagereply.savedreplies.creation.p056ui.SwipeableSavedRepliesTrayCreationView;
import com.facebook.messaging.p070ui.searchbar.ExpressionSearchBarView;
import com.facebook.messaging.professionalservices.booking.activities.AppointmentActivity;
import com.facebook.messaging.professionalservices.booking.protocol.AppointmentQueryConfig$QueryScenario;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.messaging.video.fullscreen.FullScreenVideoLaunchParam;
import com.facebook.messaging.video.fullscreen.FullscreenVideoActivity;
import com.facebook.messaging.xma.p073ui.XMALinearLayout;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.p116ui.media.contentsearch.ContentSearchResultItemView;
import com.facebook.p116ui.media.contentsearch.ContentSearchResultsView;
import com.facebook.pages.common.requesttime.shared.cancelappointment.RejectAppointmentActivity;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.payments.p093ui.PaymentFormEditTextView;
import com.facebook.payments.p2m.buyershipping.p090ui.BuyerShippingEditTextView;
import com.facebook.payments.p2m.buyershipping.p090ui.BuyerShippingSelectorView;
import com.facebook.phonenumbers.Phonenumber$PhoneNumber;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.rapidreporting.model.DialogStateData;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.smartcapture.logging.SelfieCaptureLoggerActivity;
import com.facebook.smartcapture.view.SelfieOnboardingActivity;
import com.facebook.stickers.model.Sticker;
import com.facebook.stickers.model.StickerTag;
import com.facebook.surveyplatform.remix.p113ui.RemixComponentPopupModalFragment;
import com.facebook.surveyplatform.remix.p113ui.RemixFooterFragment;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.video.plugins.SoundTogglePlugin;
import com.facebook.widget.text.BetterTextView;
import com.facebook.zero.optin.activity.ZeroOptinInterstitialActivity;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaSource;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K0A implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2318$t;
    public final Object A00;
    public final Object A01;

    public K0A(Object obj, Object obj2, int i) {
        this.f2318$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    public static int A00(K0A k0a, int i) {
        int iA05 = C0DX.A05(i);
        DialtoneManualSwitcher dialtoneManualSwitcher = (DialtoneManualSwitcher) k0a.A00;
        ((C41752Jmx) dialtoneManualSwitcher.A0A.get()).A02(dialtoneManualSwitcher.A0I, (FbUserSession) k0a.A01);
        return iA05;
    }

    public static void A01(View view, CharSequence charSequence) {
        Context context = view.getContext();
        C24750yX.A0G(context, 0);
        C41915Jre c41915Jre = new C41915Jre(context);
        c41915Jre.A06(false);
        c41915Jre.A04(EnumC39933IxG.A03);
        c41915Jre.A05(C0RG.A00);
        c41915Jre.A00.A07 = charSequence;
        c41915Jre.A02(CallerContext.A0B("DialtoneBannerTooltipUtil")).A02(view, view.getMeasuredWidth() / 2, 0);
    }

    public static void A02(View view, Object obj, Object obj2, int i) {
        view.setOnClickListener(new K0A(obj, obj2, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:708:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:755:0x0635  */
    /* JADX WARN: Removed duplicated region for block: B:820:0x0878  */
    /* JADX WARN: Removed duplicated region for block: B:830:0x090d  */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) throws IllegalStateException, IllegalAccessException, IOException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA05;
        int i;
        String str;
        C40791JSl c40791JSl;
        String str2;
        VideoPlayerParams videoPlayerParams;
        double d;
        double d2;
        int iA03;
        MediaResource mediaResourceA0p;
        int iA052;
        int i2;
        AbstractC10740Re abstractC10740Re;
        C0X0 childFragmentManager;
        String name;
        BugReporterImagePickerDoodleFragment bugReporterImagePickerDoodleFragment;
        int i3;
        switch (this.f2318$t) {
            case 0:
                iA05 = C0DX.A05(2063935644);
                ((J85) this.A01).A00();
                i = 992027560;
                C0DX.A0B(i, iA05);
                return;
            case 1:
                iA05 = C0DX.A05(-1273257568);
                K27 k27 = (K27) this.A01;
                Window.Callback callback = k27.A07;
                if (callback != null && k27.A0D) {
                    callback.onMenuItemSelected(0, (K2P) this.A00);
                }
                i = 731736577;
                C0DX.A0B(i, iA05);
                return;
            case 2:
                iA052 = C0DX.A05(-1646461068);
                C37634Hu9 c37634Hu9 = (C37634Hu9) this.A01;
                List list = C44C.A0J;
                InterfaceC44596KzG interfaceC44596KzG = c37634Hu9.A03;
                if (interfaceC44596KzG.BWi()) {
                    i2 = -1536135145;
                } else {
                    C37635HuA c37635HuA = (C37635HuA) this.A00;
                    if (c37635HuA.A04) {
                        AppCompatImageView appCompatImageView = c37634Hu9.A02;
                        ViewGroup.LayoutParams layoutParams = appCompatImageView.getLayoutParams();
                        C24750yX.A0K(layoutParams, AbstractC165597oP.A00(0));
                        ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, 0, 0, 0);
                        c37634Hu9.A01.setVisibility(8);
                        interfaceC44596KzG.CTA(AbstractC93734aB.A0B(appCompatImageView), null);
                        i2 = 1379994086;
                    } else if (c37635HuA.A02) {
                        AbstractC165607oQ.A1D(c37634Hu9.A0I.getContext(), 2132030457, 0);
                        i2 = -1698469478;
                    } else {
                        interfaceC44596KzG.CD2(c37635HuA);
                        C24750yX.A0C(c37634Hu9.A02.getContext());
                        C24750yX.A0C(c37635HuA.A00.toString());
                        new C43772Kku(15, c37634Hu9, c37635HuA).invoke(AnonymousClass001.A0K());
                        i2 = 1762652022;
                    }
                }
                C0DX.A0B(i2, iA052);
                return;
            case 3:
                iA052 = C0DX.A05(-460544245);
                C37804Hxl c37804Hxl = (C37804Hxl) this.A01;
                C37804Hxl.A01(c37804Hxl, "CALL_EXTENSION_CTA_CLICKED");
                C37804Hxl.A01(c37804Hxl, "CALL_EXTENSION_CONFIRMATION_DIALOG_SHOWN");
                C37804Hxl.A01(c37804Hxl, "CALL_EXTENSION_CONFIRMATION_DIALOG_CALL");
                Context context = c37804Hxl.A00;
                if (context.getPackageManager() != null && context.getPackageManager().checkPermission("android.permission.CALL_PHONE", context.getPackageName()) == 0) {
                    C37804Hxl.A00(c37804Hxl, "android.intent.action.CALL");
                    C37804Hxl.A01(c37804Hxl, "CALL_EXTENSION_CALL_INITIATED_DIRECTLY");
                    Intent intent = c37804Hxl.A01;
                    if (intent != null) {
                        AbstractC10200Or.A0B(c37804Hxl.A00, intent);
                    }
                } else if (c37804Hxl.mFragmentController != null) {
                    C37804Hxl.A01(c37804Hxl, "CALL_EXTENSION_PERMISSION_REQUEST");
                    InterfaceC50561OYr interfaceC50561OYr = c37804Hxl.mFragmentController;
                    if (interfaceC50561OYr != null && (abstractC10740Re = ((LLK) interfaceC50561OYr).A1K) != null) {
                        abstractC10740Re.A02("android.permission.CALL_PHONE");
                    }
                }
                i2 = -1465154502;
                C0DX.A0B(i2, iA052);
                return;
            case 4:
                iA05 = C0DX.A05(-1494679831);
                ((ILP) this.A01).A01.invoke(this.A00);
                i = -1154835811;
                C0DX.A0B(i, iA05);
                return;
            case 5:
                iA05 = C0DX.A05(-731320151);
                BugReporterImagePickerFragment bugReporterImagePickerFragment = (BugReporterImagePickerFragment) this.A00;
                BugReportAttachment bugReportAttachment = (BugReportAttachment) this.A01;
                Object parent = view.getParent();
                AnonymousClass066.A00(parent);
                BugReporterImagePickerFragment.A03((View) parent, bugReporterImagePickerFragment, bugReportAttachment);
                i = 1295094564;
                C0DX.A0B(i, iA05);
                return;
            case 6:
                iA052 = C0DX.A05(-253842498);
                BugReporterImagePickerFragment bugReporterImagePickerFragment2 = (BugReporterImagePickerFragment) this.A00;
                LinearLayout linearLayout = bugReporterImagePickerFragment2.A00;
                if (linearLayout == null || linearLayout.getChildCount() < 3) {
                    AnonymousClass066.A00(bugReporterImagePickerFragment2.A01);
                    if (C18N.A1X(C1CO.A03(), 72341418361756549L)) {
                        C272118f.A01(100719);
                        BugReportAttachment bugReportAttachment2 = (BugReportAttachment) this.A01;
                        JRJ jrj = new JRJ(view, this, bugReportAttachment2);
                        Uri uriA00 = bugReportAttachment2.A00();
                        BugReportImageAnnotationFragment bugReportImageAnnotationFragment = new BugReportImageAnnotationFragment();
                        bugReportImageAnnotationFragment.A02 = jrj;
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putParcelable("arg_screenshot_bitmap_uri", uriA00);
                        bugReportImageAnnotationFragment.setArguments(bundleA0G);
                        childFragmentManager = bugReporterImagePickerFragment2.getChildFragmentManager();
                        name = "BugReportImageAnnotationFragment";
                        bugReporterImagePickerDoodleFragment = bugReportImageAnnotationFragment;
                    } else {
                        BugReportAttachment bugReportAttachment3 = (BugReportAttachment) this.A01;
                        Uri uriA002 = bugReportAttachment3.A00();
                        BugReporterImagePickerDoodleFragment bugReporterImagePickerDoodleFragment2 = new BugReporterImagePickerDoodleFragment();
                        Bundle bundleA0G2 = C18N.A0G();
                        bundleA0G2.putParcelable("arg_screenshot_bitmap_uri", uriA002);
                        bugReporterImagePickerDoodleFragment2.setArguments(bundleA0G2);
                        bugReporterImagePickerFragment2.A03 = bugReporterImagePickerDoodleFragment2;
                        bugReporterImagePickerDoodleFragment2.A01 = new JRI(view, this, bugReportAttachment3);
                        childFragmentManager = bugReporterImagePickerFragment2.getChildFragmentManager();
                        name = BugReporterImagePickerDoodleFragment.class.getName();
                        bugReporterImagePickerDoodleFragment = bugReporterImagePickerDoodleFragment2;
                    }
                    bugReporterImagePickerDoodleFragment.A0x(childFragmentManager, name);
                    i2 = 1629858375;
                } else {
                    i2 = 1210260200;
                }
                C0DX.A0B(i2, iA052);
                return;
            case 7:
                iA05 = C0DX.A05(-1914766137);
                BugReporterImagePickerFragment bugReporterImagePickerFragment3 = (BugReporterImagePickerFragment) this.A00;
                BugReportAttachment bugReportAttachment4 = (BugReportAttachment) this.A01;
                Object parent2 = view.getParent();
                AnonymousClass066.A00(parent2);
                View view2 = (View) parent2;
                BugReportFragment bugReportFragment = bugReporterImagePickerFragment3.A02;
                if (bugReportFragment != null) {
                    List list2 = bugReportFragment.A03.A0z;
                    if (list2 != null) {
                        list2.remove(bugReportAttachment4);
                    }
                    C48677NGu c48677NGu = bugReporterImagePickerFragment3.A02.A03;
                    BugReportAttachmentMediaSource bugReportAttachmentMediaSource = bugReportAttachment4.A00;
                    C24750yX.A0G(bugReportAttachmentMediaSource, 0);
                    c48677NGu.A0I.A00.add(bugReportAttachmentMediaSource);
                }
                bugReporterImagePickerFragment3.A00.removeView(view2);
                BugReporterImagePickerFragment.A04(bugReporterImagePickerFragment3);
                i = 1721208841;
                C0DX.A0B(i, iA05);
                return;
            case 8:
                iA05 = C0DX.A05(1441743616);
                AbstractC93744aC.A17((Context) this.A01);
                C56628SMg c56628SMg = (C56628SMg) this.A00;
                if (c56628SMg.A0J.A01 != 0.0d) {
                    C56628SMg.A02(c56628SMg, 0.0d);
                    View.OnClickListener onClickListener = c56628SMg.A02;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                }
                i = -1187354621;
                C0DX.A0B(i, iA05);
                return;
            case 9:
                iA05 = C0DX.A05(-1199570144);
                ((InterfaceC44417KwL) this.A01).Bt6();
                ((Dialog) this.A00).dismiss();
                i = 1068411540;
                C0DX.A0B(i, iA05);
                return;
            case 10:
                iA05 = A00(this, 1892558996);
                i = -1461991030;
                C0DX.A0B(i, iA05);
                return;
            case 11:
                iA052 = C0DX.A05(708025994);
                DialtoneManualSwitcher dialtoneManualSwitcher = (DialtoneManualSwitcher) this.A00;
                C41692Jlt c41692Jlt = (C41692Jlt) ECG.A0t(dialtoneManualSwitcher.A0C);
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                FbTextView fbTextView = dialtoneManualSwitcher.A0I;
                synchronized (c41692Jlt) {
                    String strA11 = "";
                    C0M4 c0m4 = c41692Jlt.A03;
                    if (AbstractC93734aB.A0t(c0m4).A05("freemium_models_fup_banner")) {
                        strA11 = AbstractC36437HSs.A11(fbTextView.getResources(), fbUserSession, AbstractC36435HSq.A12(c41692Jlt.A04), "freemium_banner_tooltip_no_fup", 2132022875);
                        C41692Jlt.A01(c41692Jlt, "freemium_models_fup_banner");
                    } else if (AbstractC93734aB.A0t(c0m4).A05("freemium_models_banner")) {
                        strA11 = AbstractC36437HSs.A11(fbTextView.getResources(), fbUserSession, AbstractC36435HSq.A12(c41692Jlt.A04), "freemium_banner_tooltip_with_fup", 2132022876);
                        C41692Jlt.A01(c41692Jlt, "freemium_models_banner");
                    }
                    A01(fbTextView, strA11);
                }
                i2 = 1145837326;
                C0DX.A0B(i2, iA052);
                return;
            case 12:
                iA052 = C0DX.A05(793035832);
                DialtoneManualSwitcher dialtoneManualSwitcher2 = (DialtoneManualSwitcher) this.A00;
                C41692Jlt c41692Jlt2 = (C41692Jlt) ECG.A0t(dialtoneManualSwitcher2.A0C);
                FbUserSession fbUserSession2 = (FbUserSession) this.A01;
                FbTextView fbTextView2 = dialtoneManualSwitcher2.A0I;
                synchronized (c41692Jlt2) {
                    String strA112 = "";
                    C0M4 c0m42 = c41692Jlt2.A03;
                    if (AbstractC93734aB.A0t(c0m42).A05("special_pricing_free_photo_video_banner")) {
                        strA112 = AbstractC36437HSs.A11(fbTextView2.getResources(), fbUserSession2, AbstractC36435HSq.A12(c41692Jlt2.A04), "special_pricing_with_video_tooltip", 2132033356);
                    } else if (AbstractC93734aB.A0t(c0m42).A05("special_pricing_free_photo_banner")) {
                        strA112 = AbstractC36437HSs.A11(fbTextView2.getResources(), fbUserSession2, AbstractC36435HSq.A12(c41692Jlt2.A04), "special_pricing_photo_only_tooltip", 2132033355);
                    }
                    A01(fbTextView2, strA112);
                }
                i2 = -929488658;
                C0DX.A0B(i2, iA052);
                return;
            case 13:
                iA05 = A00(this, -1604108890);
                i = -248232128;
                C0DX.A0B(i, iA05);
                return;
            case 14:
                iA05 = C0DX.A05(-887922616);
                ((C41752Jmx) ((DialtoneManualSwitcher) this.A00).A0A.get()).A01();
                i = -1762124833;
                C0DX.A0B(i, iA05);
                return;
            case 15:
                iA05 = C0DX.A05(1937413856);
                ((C41752Jmx) ((DialtoneManualSwitcher) this.A00).A0A.get()).A01();
                i = 1406625146;
                C0DX.A0B(i, iA05);
                return;
            case 16:
                iA05 = A00(this, 565383162);
                i = 892882987;
                C0DX.A0B(i, iA05);
                return;
            case 17:
                iA05 = A00(this, 1836556834);
                i = 2067299835;
                C0DX.A0B(i, iA05);
                return;
            case 18:
                iA05 = C0DX.A05(-226124232);
                InterfaceC44226Kt8 interfaceC44226Kt8 = ((MenuItemC42184Jz3) ((MenuItem) this.A00)).A06;
                if (interfaceC44226Kt8 != null) {
                    FbTextView fbTextView3 = ((I0C) this.A01).A04;
                    if (fbTextView3 == null) {
                        str = "link";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    interfaceC44226Kt8.CBj(AbstractC93734aB.A0B(fbTextView3));
                }
                i = -1248125184;
                C0DX.A0B(i, iA05);
                return;
            case 19:
                iA05 = C0DX.A05(-1241841810);
                Intent intentA0D = AbstractC93734aB.A0D(C0C4.A04(((C40209J4x) this.A01).A03));
                C37905Hzv c37905Hzv = (C37905Hzv) this.A00;
                CallerContext callerContext = C37905Hzv.A07;
                AbstractC10200Or.A02(c37905Hzv.A01, intentA0D);
                i = -2048923983;
                C0DX.A0B(i, iA05);
                return;
            case 20:
                GenericMapsFragment genericMapsFragment = (GenericMapsFragment) this.A00;
                InterfaceC44620Kze interfaceC44620Kze = (InterfaceC44620Kze) this.A01;
                if (genericMapsFragment.A01.A04() != C0RG.A0N) {
                    genericMapsFragment.A04 = "mechanism_my_location_button";
                    genericMapsFragment.A02.A01(new JDF(), "mechanism_my_location_button");
                    return;
                } else {
                    if (genericMapsFragment.A00 != null) {
                        GenericMapsFragment.A02(genericMapsFragment, interfaceC44620Kze);
                        return;
                    }
                    interfaceC44620Kze.BLe().D1d();
                    interfaceC44620Kze.D1e(true);
                    genericMapsFragment.A05 = true;
                    interfaceC44620Kze.D28(genericMapsFragment);
                    return;
                }
            case 21:
                PlatformMediaAttachmentVideoView platformMediaAttachmentVideoView = (PlatformMediaAttachmentVideoView) this.A00;
                RichVideoPlayer richVideoPlayer = platformMediaAttachmentVideoView.A06;
                if (!richVideoPlayer.isPlaying()) {
                    richVideoPlayer.ChJ(EnumC105054wK.A2g);
                    JVA jva = platformMediaAttachmentVideoView.A03;
                    if (jva != null) {
                        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(jva.A00), "media_template_play_video");
                        if (c62112rgA0A.isSampled()) {
                            c62112rgA0A.A7f("pigeon_reserved_keyword_module", "messenger_commerce");
                            c62112rgA0A.A7f("trigger", "inline_video");
                            c62112rgA0A.Beo();
                        }
                    }
                    richVideoPlayer.D1c(EnumC105054wK.A24, false);
                    return;
                }
                if (platformMediaAttachmentVideoView.A04 != null && (videoPlayerParams = platformMediaAttachmentVideoView.A05) != null) {
                    PlatformMediaAttachmentVideoData platformMediaAttachmentVideoData = platformMediaAttachmentVideoView.A02;
                    if (platformMediaAttachmentVideoData != null) {
                        d = platformMediaAttachmentVideoData.A02;
                        d2 = platformMediaAttachmentVideoData.A00;
                    } else {
                        d = 0.0d;
                        d2 = 0.0d;
                    }
                    int iAhp = richVideoPlayer.Ahp();
                    CallerContext callerContext2 = PlatformMediaAttachmentVideoView.A07;
                    C24750yX.A0G(callerContext2, 6);
                    FullScreenVideoLaunchParam fullScreenVideoLaunchParam = new FullScreenVideoLaunchParam();
                    fullScreenVideoLaunchParam.A05 = videoPlayerParams;
                    fullScreenVideoLaunchParam.A02 = d;
                    fullScreenVideoLaunchParam.A01 = d2;
                    fullScreenVideoLaunchParam.A00 = ((int) d) / ((int) (platformMediaAttachmentVideoData != null ? platformMediaAttachmentVideoData.A00 : 0.0d));
                    fullScreenVideoLaunchParam.A03 = iAhp;
                    fullScreenVideoLaunchParam.A04 = callerContext2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    Context context2 = platformMediaAttachmentVideoView.getContext();
                    C24750yX.A0G(context2, 1);
                    Intent intentA0E = C18N.A0E(context2, FullscreenVideoActivity.class);
                    intentA0E.addFlags(268435456);
                    intentA0E.putExtra("full_screen_video_launch_param", fullScreenVideoLaunchParam);
                    AbstractC22359AkK.A16(context2, intentA0E);
                }
                JVA jva2 = platformMediaAttachmentVideoView.A03;
                if (jva2 != null) {
                    C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93734aB.A0J(jva2.A00), "media_template_click_to_fullscreen");
                    if (c62112rgA0A2.isSampled()) {
                        c62112rgA0A2.A7f("pigeon_reserved_keyword_module", "messenger_commerce");
                        c62112rgA0A2.A7f("trigger", "inline_video");
                        c62112rgA0A2.Beo();
                        return;
                    }
                    return;
                }
                return;
            case 22:
                int iA053 = C0DX.A05(1835612899);
                C37756Hww c37756Hww = (C37756Hww) this.A01;
                String str3 = c37756Hww.A02;
                if (str3 != null) {
                    View view3 = (View) this.A00;
                    try {
                        Uri uriA04 = C0C4.A04(str3);
                        if (uriA04 != null) {
                            GTB gtb = c37756Hww.A01;
                            if (gtb == null) {
                                str = "messengerBrowserLauncher";
                                C24750yX.A0O(str);
                                throw C0RU.createAndThrow();
                            }
                            FbUserSession fbUserSession3 = c37756Hww.A00;
                            if (fbUserSession3 != null) {
                                gtb.A0B(view3.getContext(), uriA04, fbUserSession3);
                            }
                            str = "fbUserSession";
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
                C0DX.A0B(710872277, iA053);
                return;
            case 23:
                iA05 = C0DX.A05(-1504993508);
                ((LC1) this.A00).A00();
                SAYTDisclosureBanner sAYTDisclosureBanner = (SAYTDisclosureBanner) this.A01;
                C28051Cd c28051Cd = SAYTDisclosureBanner.A06;
                JXV jxv = (JXV) C273418w.A0D(sAYTDisclosureBanner.A04);
                FbUserSession fbUserSession4 = sAYTDisclosureBanner.A01;
                C62112rg c62112rgA0A3 = C18O.A0A(jxv.A01(), "biim_smart_suggestions_suggestion_disclaimer_dismiss");
                if (c62112rgA0A3.isSampled()) {
                    AbstractC36436HSr.A1I(c62112rgA0A3);
                    AbstractC36439HSu.A1H(new C37696Hv9(), c62112rgA0A3, fbUserSession4);
                    JXV.A00(c62112rgA0A3, jxv);
                }
                i = -685586711;
                C0DX.A0B(i, iA05);
                return;
            case 24:
                iA05 = C0DX.A05(1579740321);
                ((C41736Jmh) AbstractC272018e.A05(115325)).A00((FbUserSession) this.A01, true);
                i = 297755058;
                C0DX.A0B(i, iA05);
                return;
            case 25:
                iA05 = C0DX.A05(456409683);
                ((C41736Jmh) AbstractC272018e.A05(115325)).A00((FbUserSession) this.A01, true);
                i = 263428851;
                C0DX.A0B(i, iA05);
                return;
            case 26:
                iA052 = C0DX.A05(-1903005150);
                Emoji emoji = ((AbstractC37596HtV) this.A01).A00;
                C37518HsD c37518HsD = (C37518HsD) this.A00;
                JWV jwv = c37518HsD.A0A;
                FbUserSession fbUserSession5 = c37518HsD.A02;
                if (jwv.A00(fbUserSession5) && ((InterfaceC77103i2) c37518HsD.A04.get()).BRp(emoji)) {
                    C37518HsD.A00(view, fbUserSession5, c37518HsD, emoji);
                    i2 = 1253198692;
                } else {
                    C27568Cxm c27568Cxm = c37518HsD.A08;
                    if (c27568Cxm != null) {
                        c27568Cxm.A00(emoji);
                    }
                    i2 = -2021849931;
                }
                C0DX.A0B(i2, iA052);
                return;
            case 27:
                iA05 = C0DX.A05(659698871);
                C40614JLf c40614JLf = ((C37522HsH) this.A00).A03;
                if (c40614JLf != null) {
                    Emoji emoji2 = ((AbstractC37596HtV) this.A01).A00;
                    MessengerEmojiColorPickerView messengerEmojiColorPickerView = c40614JLf.A00;
                    C37522HsH c37522HsH = messengerEmojiColorPickerView.A01;
                    c37522HsH.A04 = emoji2;
                    c37522HsH.A07();
                    C40613JLe c40613JLe = messengerEmojiColorPickerView.A02;
                    if (emoji2 != null) {
                        MessengerEmojiColorPickerFragment messengerEmojiColorPickerFragment = c40613JLe.A00;
                        InterfaceC77103i2 interfaceC77103i2 = messengerEmojiColorPickerFragment.A01;
                        AnonymousClass066.A00(interfaceC77103i2);
                        int iBEL = interfaceC77103i2.BEL(emoji2);
                        C201289gp c201289gp = messengerEmojiColorPickerFragment.A02;
                        AnonymousClass066.A00(c201289gp);
                        AnonymousClass066.A00(messengerEmojiColorPickerFragment.A00);
                        c201289gp.A01(iBEL);
                        messengerEmojiColorPickerFragment.A0z();
                    }
                }
                i = -32610278;
                C0DX.A0B(i, iA05);
                return;
            case 28:
                iA05 = C0DX.A05(-1531480307);
                Function1 function1 = ((C37501Hrw) this.A01).A04;
                Emoji emoji3 = ((AbstractC37596HtV) this.A00).A00;
                C24750yX.A0C(emoji3);
                function1.invoke(emoji3);
                i = 656539663;
                C0DX.A0B(i, iA05);
                return;
            case 29:
                iA05 = C0DX.A05(-1903436801);
                PlatformGenericAttachmentItem platformGenericAttachmentItem = (PlatformGenericAttachmentItem) this.A00;
                CallToAction callToAction = platformGenericAttachmentItem.A05;
                if (callToAction != null) {
                    ((XMALinearLayout) this.A01).A0G(new C209359xQ(C6ZO.A09.A00(EnumC32459FLb.A0B, callToAction, platformGenericAttachmentItem.A0A), null, "xma_action_cta_clicked"));
                }
                i = 1972536931;
                C0DX.A0B(i, iA05);
                return;
            case 30:
                iA05 = C0DX.A05(-881393125);
                FXPFServiceCacheDebugFragment fXPFServiceCacheDebugFragment = (FXPFServiceCacheDebugFragment) this.A01;
                CIN cin = fXPFServiceCacheDebugFragment.A00;
                if (cin == null) {
                    str = "serviceCacheHelper";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                cin.A06(fXPFServiceCacheDebugFragment.A03, (KQ5) this.A00, AbstractC76793hO.A00(80), fXPFServiceCacheDebugFragment.A05, C05A.A0E());
                i = 1485230059;
                C0DX.A0B(i, iA05);
                return;
            case 31:
                iA05 = C0DX.A05(1315727413);
                ((AbstractC37502Hrx) this.A00).A02.Bv2();
                i = 1258957138;
                C0DX.A0B(i, iA05);
                return;
            case 32:
                iA05 = C0DX.A05(-96725540);
                ((InterfaceC44519Ky1) this.A01).CK7();
                i = -1782320433;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                iA05 = C0DX.A05(-256609424);
                ((InterfaceC44519Ky1) this.A01).CK8();
                i = -114326668;
                C0DX.A0B(i, iA05);
                return;
            case 34:
                iA05 = C0DX.A05(1419549237);
                ((InterfaceC44520Ky2) this.A01).CX4();
                i = 926387548;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                iA05 = C0DX.A05(543312213);
                ((C37499Hru) this.A01).A02.invoke(this.A00);
                i = -1497824069;
                C0DX.A0B(i, iA05);
                return;
            case 36:
                iA052 = C0DX.A05(1972600652);
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A00;
                C34965GiI c34965GiI = (C34965GiI) AbstractC29061Hl.A06(anonymousClass473, 100927);
                LiveLocationActiveXMAView liveLocationActiveXMAView = (LiveLocationActiveXMAView) this.A01;
                FbTextView fbTextView4 = liveLocationActiveXMAView.A06;
                if (fbTextView4 != null) {
                    if (fbTextView4.getVisibility() == 0) {
                        C119495kE c119495kEALp = ((C35180Glu) C273418w.A0D(liveLocationActiveXMAView.A0N)).ALp();
                        String str4 = liveLocationActiveXMAView.A0B;
                        if (str4 == null) {
                            str = "groupishId";
                        } else {
                            C42340K3t c42340K3t = new C42340K3t();
                            c42340K3t.A00 = c34965GiI;
                            c42340K3t.A01 = c119495kEALp;
                            c42340K3t.A04 = str4;
                            c42340K3t.A03 = null;
                            c42340K3t.A02 = null;
                            c42340K3t.A05 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c42340K3t.A00(new C42329K3i(anonymousClass473, liveLocationActiveXMAView, 4));
                        }
                    } else {
                        LiveLocationActiveXMAView.A02(liveLocationActiveXMAView);
                    }
                    i2 = 1459356770;
                    C0DX.A0B(i2, iA052);
                    return;
                }
                str = "subtitleStop";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                iA052 = C0DX.A05(-175455601);
                C41999JtV c41999JtV = (C41999JtV) this.A00;
                if (c41999JtV.A0B()) {
                    Object obj = this.A01;
                    C37893Hzj c37893HzjA05 = ((C93784aG) c41999JtV.A0D.get()).A05(c41999JtV.A03.getContext());
                    c37893HzjA05.A03(2132025413);
                    c37893HzjA05.A02(2132025409);
                    c37893HzjA05.A04(DialogInterfaceOnClickListenerC42096JvP.A00(c41999JtV, 9), 2132025414);
                    c37893HzjA05.A05(new DialogInterfaceOnClickListenerC42081JvA(obj, c41999JtV, 2), 2132025411);
                    ((C41804Jnv) c37893HzjA05).A01.A0I = true;
                    DialogC37024HhJ dialogC37024HhJA00 = c37893HzjA05.A00();
                    c41999JtV.A09 = dialogC37024HhJA00;
                    JFP.A00(dialogC37024HhJA00);
                } else {
                    C41999JtV.A02(c41999JtV);
                }
                i2 = 1864356140;
                C0DX.A0B(i2, iA052);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                iA05 = C0DX.A05(1629201001);
                C37578HtC c37578HtC = (C37578HtC) this.A00;
                List list3 = C44C.A0J;
                JM9 jm9 = c37578HtC.A00;
                if (jm9 != null) {
                    Object obj2 = this.A01;
                    InterfaceC44606KzQ interfaceC44606KzQ = jm9.A00.A0C;
                    if (interfaceC44606KzQ != null) {
                        if (obj2 == C0RG.A01) {
                            interfaceC44606KzQ.Byq();
                        } else if (obj2 == C0RG.A0C) {
                            interfaceC44606KzQ.Bss();
                        } else {
                            interfaceC44606KzQ.C6Z();
                        }
                    }
                }
                i = -1027631074;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                iA05 = C0DX.A05(324439224);
                JMC jmc = ((J6S) this.A01).A06;
                if (jmc != null) {
                    Intent intent2 = ((C40193J4h) ((C40880JWj) this.A00).A00().get(0)).A00;
                    C24750yX.A0G(intent2, 0);
                    InterfaceC44607KzR interfaceC44607KzR = jmc.A00.A07;
                    if (interfaceC44607KzR != null) {
                        interfaceC44607KzR.C4A(intent2);
                    }
                }
                i = -285270501;
                C0DX.A0B(i, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                iA052 = C0DX.A05(1045537437);
                ReqContext reqContextA04 = C03H.A04("SwipeableMediaTrayPhotoGalleryFragment", 0);
                try {
                    C39195Iiq.A02((C39195Iiq) this.A01, null);
                    if (reqContextA04 != null) {
                        reqContextA04.close();
                    }
                    i2 = -583381269;
                    C0DX.A0B(i2, iA052);
                    return;
                } catch (Throwable th) {
                    try {
                        C0DX.A0B(1009701176, iA052);
                        throw th;
                    } catch (Throwable th2) {
                        C0GM.A00(reqContextA04, th);
                        C0DX.A0B(-1661919469, iA052);
                        throw th2;
                    }
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                IZR.A00((IZR) this.A00);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                iA052 = C0DX.A05(2074360575);
                EditorToolsIcon editorToolsIcon = (EditorToolsIcon) this.A01;
                C53F c53f = EditorToolsIcon.A0A;
                if (editorToolsIcon.A06) {
                    view.performHapticFeedback(1);
                }
                View.OnClickListener onClickListener2 = (View.OnClickListener) this.A00;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(editorToolsIcon);
                }
                i2 = -547560691;
                C0DX.A0B(i2, iA052);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                iA052 = C0DX.A05(-1834774994);
                ReboundHorizontalScrollView reboundHorizontalScrollView = (ReboundHorizontalScrollView) this.A01;
                int iIndexOfChild = reboundHorizontalScrollView.indexOfChild((View) this.A00);
                reboundHorizontalScrollView.A09(iIndexOfChild);
                List list4 = reboundHorizontalScrollView.A0H;
                int size = list4.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ((AbstractC40274J7t) list4.get(i4)).A02(iIndexOfChild);
                }
                i2 = 24797104;
                C0DX.A0B(i2, iA052);
                return;
            case 44:
                iA05 = C0DX.A05(2081636108);
                SwipeableSavedRepliesTrayCreationView swipeableSavedRepliesTrayCreationView = (SwipeableSavedRepliesTrayCreationView) this.A00;
                Object obj3 = this.A01;
                swipeableSavedRepliesTrayCreationView.A03.get();
                Context context3 = swipeableSavedRepliesTrayCreationView.getContext();
                MigColorScheme migColorScheme = swipeableSavedRepliesTrayCreationView.A09;
                C24750yX.A0I(context3, migColorScheme);
                C23061AwO c23061AwO = new C23061AwO(context3, migColorScheme);
                c23061AwO.A04();
                c23061AwO.A0M(2132034620);
                c23061AwO.A05(2132025970);
                c23061AwO.A0D(new DialogInterfaceOnClickListenerC42081JvA(obj3, swipeableSavedRepliesTrayCreationView, 4), 2132021600);
                c23061AwO.A07(DialogInterfaceOnClickListenerC42096JvP.A00(swipeableSavedRepliesTrayCreationView, 19));
                c23061AwO.A03();
                i = -442183781;
                C0DX.A0B(i, iA05);
                return;
            case 45:
                iA05 = C0DX.A05(1885789200);
                C40666JNi c40666JNi = ((C37601Hta) this.A00).A02.A00;
                if (c40666JNi != null) {
                    EnumC39924Ix7 enumC39924Ix7 = (EnumC39924Ix7) this.A01;
                    C37784HxQ c37784HxQ = c40666JNi.A00;
                    c37784HxQ.A03 = c37784HxQ.getString(enumC39924Ix7.optionStringId);
                    C37784HxQ.A01(c37784HxQ, "appointment_reminder_view");
                    c37784HxQ.A00 = enumC39924Ix7.timeInSecond;
                }
                i = 1031687900;
                C0DX.A0B(i, iA05);
                return;
            case 46:
                iA05 = C0DX.A05(-1906676119);
                L0V l0v = (L0V) this.A01;
                Long.parseLong(l0v.B4G().A0m());
                Bundle bundleA0G3 = C18N.A0G();
                bundleA0G3.putInt("custom_title_bar_nav_icon", C01892.fb_ic_cross_outline_24);
                C39217IjN c39217IjN = (C39217IjN) this.A00;
                GSD gsd = (GSD) c39217IjN.A03.get();
                Context context4 = c39217IjN.getContext();
                String str5 = C33651cP.A0q;
                String strA1J = AbstractC36435HSq.A1J(l0v);
                Boolean boolA0K = AnonymousClass001.A0K();
                gsd.A03(context4, bundleA0G3, StringFormatUtil.formatStrLocaleSafe(str5, strA1J, "BUBBLE", boolA0K, boolA0K, false));
                i = -11449888;
                C0DX.A0B(i, iA05);
                return;
            case 47:
                iA052 = C0DX.A05(-803740555);
                HT4 ht4 = (HT4) ((L0V) this.A01);
                TreeJNI treeJNIA0L = ht4.A0L(-338933785, C58462jc.class, 2105074997);
                long timeValue = treeJNIA0L != null ? treeJNIA0L.getTimeValue(109757538) * 1000 : 0L;
                HT4 ht42 = (HT4) ht4.A0V(C58462jc.class, 883647735);
                if (ht42 == null) {
                    i2 = -1996932147;
                } else {
                    C39217IjN c39217IjN2 = (C39217IjN) this.A00;
                    ((GSD) c39217IjN2.A03.get()).A05(c39217IjN2.getContext(), StringFormatUtil.formatStrLocaleSafe(C33651cP.A0s, ht4.A0m(), ht42.A0m(), Long.valueOf(timeValue), "BUBBLE_SCHEDULE"));
                    i2 = -534364346;
                }
                C0DX.A0B(i2, iA052);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                iA052 = C0DX.A05(-1574658014);
                L0V l0v2 = (L0V) this.A01;
                C38018I4l c38018I4lB4G = l0v2.B4G();
                if (c38018I4lB4G != null) {
                    HT4 ht43 = (HT4) l0v2;
                    HT4 ht44 = (HT4) ht43.A0V(C58462jc.class, 883647735);
                    if (ht44 != null) {
                        Context context5 = ((View) this.A00).getContext();
                        String strA0l = ht44.A0l();
                        String strA0m = c38018I4lB4G.A0m();
                        String strA0m2 = ht43.A0m();
                        AbstractC93764aE.A0k(0, context5, strA0l, strA0m);
                        Intent intentA0E2 = C18N.A0E(context5, RejectAppointmentActivity.class);
                        intentA0E2.putExtra("arg_rejection_type", "ADMIN_DECLINE");
                        intentA0E2.putExtra("arg_recipient", strA0l);
                        intentA0E2.putExtra("arg_page_id", strA0m);
                        if (strA0m2 == null) {
                            strA0m2 = "";
                        }
                        intentA0E2.putExtra("arg_request_id", strA0m2);
                        intentA0E2.putExtra("arg_recurring_appointment_type", "");
                        intentA0E2.putExtra("arg_referrer", "BUBBLE");
                        intentA0E2.putExtra("arg_is_instagram_appt", false);
                        AbstractC10200Or.A09(context5, intentA0E2);
                        i2 = 1552090335;
                    } else {
                        i2 = 578717007;
                    }
                }
                C0DX.A0B(i2, iA052);
                return;
            case 49:
                iA052 = C0DX.A05(-1975197704);
                String strA1J2 = AbstractC36435HSq.A1J((L0V) this.A01);
                Preconditions.checkArgument(!AbstractC29281Ij.A0A(strA1J2));
                Bundle bundleA0G4 = C18N.A0G();
                AppointmentQueryConfig$QueryScenario appointmentQueryConfig$QueryScenario = AppointmentQueryConfig$QueryScenario.QUERY_AN_APPOINTMENT_DETAILS;
                bundleA0G4.putParcelable("arg_appointments_query_scenario", appointmentQueryConfig$QueryScenario);
                bundleA0G4.putString("arg_an_appointment_details_query_param_appointment_id", strA1J2);
                C40258J6v c40258J6v = new C40258J6v();
                c40258J6v.A00 = bundleA0G4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Context context6 = ((View) this.A00).getContext();
                Preconditions.checkNotNull(context6);
                Parcelable parcelable = c40258J6v.A00.getParcelable("arg_appointments_query_scenario");
                if (!AppointmentQueryConfig$QueryScenario.USER_QUERY_APPOINTMENTS_WITH_A_PAGE.equals(parcelable)) {
                    boolean z = appointmentQueryConfig$QueryScenario.equals(parcelable);
                    Preconditions.checkArgument(z);
                    Intent intentA0E3 = C18N.A0E(context6, AppointmentActivity.class);
                    intentA0E3.putExtra("extra_appointment_query_config", c40258J6v.A00);
                    intentA0E3.putExtra("referrer", "BUBBLE");
                    intentA0E3.putExtra("thread_booking_requests", (String) null);
                    AbstractC10200Or.A09(context6, intentA0E3);
                    i2 = 423788310;
                }
                C0DX.A0B(i2, iA052);
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                iA052 = C0DX.A05(-1835746419);
                L0V l0v3 = (L0V) this.A01;
                C38018I4l c38018I4lB4G2 = l0v3.B4G();
                if (c38018I4lB4G2 == null) {
                    i2 = 1231289249;
                } else {
                    C39217IjN c39217IjN3 = (C39217IjN) this.A00;
                    HT4 ht45 = (HT4) l0v3;
                    ((GSD) c39217IjN3.A03.get()).A05(c39217IjN3.getContext(), StringFormatUtil.formatStrLocaleSafe(C33651cP.A0C, c38018I4lB4G2.A0m(), ht45.A0m(), ht45.A0h(EnumC39978Ixz.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1732253341), AbstractC165597oP.A00(289)));
                    i2 = 1536914271;
                }
                C0DX.A0B(i2, iA052);
                return;
            case 51:
                iA05 = C0DX.A05(750189557);
                IYN iyn = (IYN) this.A01;
                CallerContext callerContext3 = IYN.A0L;
                C6TN c6tn = iyn.A0D;
                if (c6tn != null) {
                    C181488gO c181488gO = iyn.A0F;
                    C06D.A02(c181488gO);
                    Message message = c181488gO.A03;
                    C24750yX.A0G(message, 1);
                    InterfaceC22325Ajm interfaceC22325Ajm = c6tn.A00.A02;
                    if (interfaceC22325Ajm != null) {
                        interfaceC22325Ajm.C9f(message);
                    }
                }
                C273418w c273418w = iyn.A0A;
                C06D.A02(c273418w);
                C208969wT c208969wT = (C208969wT) C273418w.A0D(c273418w);
                FbUserSession fbUserSession6 = (FbUserSession) this.A00;
                C181488gO c181488gO2 = iyn.A0F;
                C06D.A02(c181488gO2);
                Message message2 = c181488gO2.A03;
                C24750yX.A0B(message2);
                c208969wT.A01(fbUserSession6, message2);
                i = 1155811887;
                C0DX.A0B(i, iA05);
                return;
            case 52:
                iA052 = C0DX.A05(-1186641292);
                C40896JWz c40896JWz = (C40896JWz) this.A00;
                KEJ kej = c40896JWz.A04;
                if (!kej.A03(c40896JWz.A00)) {
                    C39194Iih c39194Iih = c40896JWz.A02;
                    AbstractC36439HSu.A1A(c39194Iih);
                    synchronized (c39194Iih) {
                        if (c39194Iih.A03 != null) {
                            C39194Iih.A01(c39194Iih, (short) 4);
                        }
                        int iA00 = AbstractC17160jp.A00();
                        c39194Iih.A03 = Integer.valueOf(iA00);
                        C18N.A0V(c39194Iih.A07).markerStart(385615800, iA00);
                    }
                }
                J3V j3v = c40896JWz.A00;
                C24750yX.A0G(j3v, 0);
                C42113Jvg c42113Jvg = kej.A00;
                if (c42113Jvg == null) {
                    c42113Jvg = (C42113Jvg) C272118f.A01(114900);
                    kej.A00 = c42113Jvg;
                }
                C24750yX.A0F(c42113Jvg);
                C42113Jvg.A02(j3v.A01, kej, c42113Jvg);
                ((View.OnClickListener) this.A01).onClick(view);
                i2 = -1212506545;
                C0DX.A0B(i2, iA052);
                return;
            case 53:
                iA052 = C0DX.A05(1600469302);
                i2 = 464633405;
                C0DX.A0B(i2, iA052);
                return;
            case 54:
                iA05 = C0DX.A05(-1331787069);
                Object obj4 = (InterfaceC44113KrJ) ((C37496Hrr) this.A00).A00;
                MJG mjg = (MJG) this.A01;
                C37767Hx7 c37767Hx7 = new C37767Hx7();
                Bundle bundleA0G5 = C18N.A0G();
                bundleA0G5.putString("offline_experiment_selected", mjg.name());
                c37767Hx7.setArguments(bundleA0G5);
                C0A7 c0a7A0F = AbstractC22357AkI.A0F((FragmentActivity) obj4);
                c0a7A0F.A0P(c37767Hx7, R.id._name_removed__res_0x7f0b0fc2);
                c0a7A0F.A0X(null);
                c0a7A0F.A06();
                i = 1001507962;
                C0DX.A0B(i, iA05);
                return;
            case 55:
                iA05 = C0DX.A05(13635345);
                C38994IeB c38994IeB = (C38994IeB) this.A00;
                Intent intentA00 = ((MXN) ECG.A0t(c38994IeB.A00)).A00(view.getContext(), (FbUserSession) this.A01, c38994IeB.A02, c38994IeB.A03);
                if (intentA00 != null && c38994IeB.A04 != null) {
                    ((NMB) c38994IeB.A01.get()).A04(PaymentsFlowStep.A0E, c38994IeB.A02, AbstractC44809L6o.A00(64));
                    c38994IeB.A04.A04(intentA00, 3);
                }
                i = -881999158;
                C0DX.A0B(i, iA05);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                iA05 = C0DX.A05(1640840437);
                C37753Hwt c37753Hwt = (C37753Hwt) this.A01;
                A53 a53 = (A53) C273418w.A0D(c37753Hwt.A04);
                if (c37753Hwt.A00 != null) {
                    a53.A03(EnumC39891Iwa.MCOM_ATTACH_RECEIPTS_TIER_2_FUNNEL, "see_more");
                    ((View) this.A00).setVisibility(8);
                    C37503Hry c37503Hry = c37753Hwt.A01;
                    if (c37503Hry != null && c37753Hwt.A03 != null) {
                        C24750yX.A0F(c37503Hry);
                        ImmutableList immutableList = c37753Hwt.A03;
                        AbstractC93754aD.A1J(immutableList);
                        c37503Hry.A04 = immutableList;
                        c37503Hry.A07();
                    }
                    i = -1590227119;
                    C0DX.A0B(i, iA05);
                    return;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 57:
                iA052 = C0DX.A05(1461377743);
                C37768Hx8 c37768Hx8 = (C37768Hx8) this.A01;
                String str6 = c37768Hx8.A04;
                if (str6 != null && str6.length() != 0 && c37768Hx8.A02 != null) {
                    JOI joi = (JOI) AbstractC272018e.A05(115383);
                    String str7 = c37768Hx8.A04;
                    C24750yX.A0F(str7);
                    C2N6.A07(str7, "invoiceId");
                    InterfaceC44316Kub interfaceC44316Kub = c37768Hx8.A02;
                    C24750yX.A0F(interfaceC44316Kub);
                    String strAtF = interfaceC44316Kub.AtF(R.id._name_removed__res_0x7f0b0f3c);
                    C2N6.A07(strAtF, "name");
                    InterfaceC44316Kub interfaceC44316Kub2 = c37768Hx8.A02;
                    C24750yX.A0F(interfaceC44316Kub2);
                    String strAtF2 = interfaceC44316Kub2.AtF(R.id._name_removed__res_0x7f0b1124);
                    C2N6.A07(strAtF2, "phoneNumber");
                    InterfaceC44316Kub interfaceC44316Kub3 = c37768Hx8.A02;
                    C24750yX.A0F(interfaceC44316Kub3);
                    String strAtF3 = interfaceC44316Kub3.AtF(R.id._name_removed__res_0x7f0b15ab);
                    C2N6.A07(strAtF3, "streetAddress");
                    InterfaceC44316Kub interfaceC44316Kub4 = c37768Hx8.A02;
                    C24750yX.A0F(interfaceC44316Kub4);
                    String strAtF4 = interfaceC44316Kub4.AtF(R.id._name_removed__res_0x7f0b18eb);
                    C2N6.A07(strAtF4, "zipCode");
                    InterfaceC44316Kub interfaceC44316Kub5 = c37768Hx8.A02;
                    C24750yX.A0F(interfaceC44316Kub5);
                    String strAtF5 = interfaceC44316Kub5.AtF(R.id._name_removed__res_0x7f0b124a);
                    C2N6.A07(strAtF5, "province");
                    InterfaceC44316Kub interfaceC44316Kub6 = c37768Hx8.A02;
                    C24750yX.A0F(interfaceC44316Kub6);
                    String strAtF6 = interfaceC44316Kub6.AtF(R.id._name_removed__res_0x7f0b06e3);
                    C2N6.A07(strAtF6, "district");
                    InterfaceC44316Kub interfaceC44316Kub7 = c37768Hx8.A02;
                    C24750yX.A0F(interfaceC44316Kub7);
                    String strAtF7 = interfaceC44316Kub7.AtF(R.id._name_removed__res_0x7f0b15b5);
                    C2N6.A07(strAtF7, "subDistrict");
                    C2N6.A07(strAtF6, "district");
                    C2N6.A07(str7, "invoiceId");
                    C2N6.A07(strAtF, "name");
                    C2N6.A07(strAtF2, "phoneNumber");
                    C2N6.A07(strAtF5, "province");
                    C2N6.A07(strAtF3, "streetAddress");
                    C2N6.A07(strAtF7, "subDistrict");
                    C2N6.A07(strAtF4, "zipCode");
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    FbUserSession fbUserSession7 = c37768Hx8.A00;
                    if (fbUserSession7 == null) {
                        IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
                        C0DX.A0B(-1295902943, iA052);
                        throw illegalStateExceptionA0O;
                    }
                    c37768Hx8.requireContext();
                    JQQ jqq = new JQQ((MigColorScheme) this.A00, c37768Hx8);
                    Object obj5 = c37768Hx8.A02;
                    C24750yX.A0F(obj5);
                    C24750yX.A0G(obj5, 4);
                    FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) obj5;
                    boolean z2 = true;
                    int[] iArr = {R.id._name_removed__res_0x7f0b0f3c, R.id._name_removed__res_0x7f0b1124, R.id._name_removed__res_0x7f0b15ab, R.id._name_removed__res_0x7f0b18eb};
                    int[] iArr2 = {R.id._name_removed__res_0x7f0b0f3d, R.id._name_removed__res_0x7f0b1125, R.id._name_removed__res_0x7f0b15ac, R.id._name_removed__res_0x7f0b18ec};
                    int i5 = 0;
                    do {
                        BuyerShippingEditTextView buyerShippingEditTextView = (BuyerShippingEditTextView) fbFragmentActivity.findViewById(iArr[i5]);
                        if (buyerShippingEditTextView != null) {
                            View viewFindViewById = fbFragmentActivity.findViewById(iArr2[i5]);
                            String strA0p = AbstractC22356AkH.A0p(((PaymentFormEditTextView) buyerShippingEditTextView).A02);
                            C24750yX.A0C(strA0p);
                            int length = strA0p.length();
                            if (length == 0 || (iArr[i5] == R.id._name_removed__res_0x7f0b18eb && length != 5)) {
                                if (viewFindViewById != null) {
                                    viewFindViewById.setVisibility(0);
                                }
                                buyerShippingEditTextView.A0o();
                                fbFragmentActivity.A2g();
                                buyerShippingEditTextView.A0p();
                                z2 = false;
                            } else {
                                AbstractC93754aD.A17(viewFindViewById);
                                buyerShippingEditTextView.A0n();
                                buyerShippingEditTextView.A0d(false);
                            }
                        }
                        i5++;
                    } while (i5 < 4);
                    boolean z3 = true;
                    int[] iArr3 = {R.id._name_removed__res_0x7f0b124a, R.id._name_removed__res_0x7f0b06e3, R.id._name_removed__res_0x7f0b15b5};
                    int[] iArr4 = {R.id._name_removed__res_0x7f0b1249, R.id._name_removed__res_0x7f0b06e2, R.id._name_removed__res_0x7f0b15b4};
                    int i6 = 0;
                    do {
                        BuyerShippingSelectorView buyerShippingSelectorView = (BuyerShippingSelectorView) fbFragmentActivity.findViewById(iArr3[i6]);
                        if (buyerShippingSelectorView != null) {
                            View viewFindViewById2 = fbFragmentActivity.findViewById(iArr4[i6]);
                            String strA0p2 = AbstractC22356AkH.A0p(((PaymentFormEditTextView) buyerShippingSelectorView).A02);
                            C24750yX.A0C(strA0p2);
                            if (strA0p2.length() == 0) {
                                if (viewFindViewById2 != null) {
                                    viewFindViewById2.setVisibility(0);
                                }
                                boolean z4 = buyerShippingSelectorView.A01;
                                int iBHB = BuyerShippingSelectorView.A00(buyerShippingSelectorView).BHB();
                                int iBOc = BuyerShippingSelectorView.A00(buyerShippingSelectorView).BOc();
                                if (z4) {
                                    i3 = C01903.buyershipping_darkmode_tetra_textview_error_background;
                                    if (iBHB == iBOc) {
                                        i3 = C01903.buyershipping_tetra_textview_error_background;
                                    }
                                } else {
                                    i3 = C01903.buyershipping_darkmode_tetra_textview_disabled_error_background;
                                    if (iBHB == iBOc) {
                                        i3 = C01903.buyershipping_tetra_textview_disabled_error_background;
                                    }
                                }
                                buyerShippingSelectorView.setBackgroundResource(i3);
                                fbFragmentActivity.A2g();
                                Drawable drawableA03 = AbstractC36438HSt.A0b().A03(AbstractC93734aB.A0B(buyerShippingSelectorView), SY2.A56);
                                AbstractC165617oR.A10(PorterDuff.Mode.SRC_IN, drawableA03, BuyerShippingSelectorView.A00(buyerShippingSelectorView).Ajl());
                                buyerShippingSelectorView.A0V(drawableA03);
                                buyerShippingSelectorView.A0d(true);
                                z3 = false;
                            } else {
                                AbstractC93754aD.A17(viewFindViewById2);
                                buyerShippingSelectorView.A0o();
                            }
                        }
                        i6++;
                    } while (i6 < 3);
                    if (z3) {
                        boolean z5 = z2;
                        BuyerShippingEditTextView buyerShippingEditTextView2 = (BuyerShippingEditTextView) fbFragmentActivity.findViewById(R.id._name_removed__res_0x7f0b1124);
                        View viewFindViewById3 = fbFragmentActivity.findViewById(R.id._name_removed__res_0x7f0b1125);
                        if (buyerShippingEditTextView2 != null) {
                            A2L a2l = (A2L) C272118f.A01(69194);
                            Phonenumber$PhoneNumber phonenumber$PhoneNumberA00 = a2l.A00(AbstractC22356AkH.A0p(((PaymentFormEditTextView) buyerShippingEditTextView2).A02));
                            if (phonenumber$PhoneNumberA00 == null || !a2l.A03(phonenumber$PhoneNumberA00)) {
                                if (viewFindViewById3 != null) {
                                    viewFindViewById3.setVisibility(0);
                                }
                                buyerShippingEditTextView2.A0o();
                                fbFragmentActivity.A2g();
                                buyerShippingEditTextView2.A0p();
                            } else if (z5) {
                                C37768Hx8 c37768Hx82 = jqq.A01;
                                MigColorScheme migColorScheme2 = jqq.A00;
                                BetterTextView betterTextView = c37768Hx82.A03;
                                if (betterTextView != null) {
                                    betterTextView.setEnabled(false);
                                    BetterTextView betterTextView2 = c37768Hx82.A03;
                                    C24750yX.A0F(betterTextView2);
                                    betterTextView2.setTextColor(migColorScheme2.Ak6());
                                }
                                synchronized (joi) {
                                    if (!ECH.A0d(joi.A00).A07()) {
                                        if (str7 == null || str7.length() == 0 || strAtF.length() == 0 || strAtF2.length() == 0 || strAtF4.length() == 0 || strAtF5.length() == 0 || strAtF6.length() == 0 || strAtF7.length() == 0 || strAtF3.length() == 0) {
                                            C37768Hx8.A01(migColorScheme2, c37768Hx82);
                                        } else {
                                            AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                                            C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, strAtF, "name");
                                            C06T.A00(c06tA0Q, strAtF2, ECE.A00(3));
                                            C06T.A00(c06tA0Q, strAtF4, "zip_code");
                                            C06T.A00(c06tA0Q, strAtF5, "province");
                                            C06T.A00(c06tA0Q, strAtF6, "district");
                                            C06T.A00(c06tA0Q, strAtF7, "sub_district");
                                            C06T.A00(c06tA0Q, strAtF3, AbstractC44809L6o.A00(159));
                                            C06T c06tA0Q2 = AbstractC93734aB.A0Q(anonymousClass067, str7, "invoice_id");
                                            c06tA0Q2.A0I(c06tA0Q, "new_address_input");
                                            C06T.A00(c06tA0Q2, null, "address_id");
                                            C273418w c273418wA0K = AbstractC165607oQ.A0K();
                                            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                                            GraphQlQueryParamSet.A00(c06tA0Q2, graphQlQueryParamSetA0U, "input");
                                            C273418w.A0J(c273418wA0K, KJX.A01(jqq, 17), C1O9.A02(fbUserSession7).A04(C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C38057I5y.class, "MCOMAddBuyerShippingMutationCall", null, "input", "fbandroid", -1128866234, 384, 3485739219L, 3485739219L, false, true))));
                                        }
                                    }
                                }
                            }
                        }
                    }
                    C0DX.A0B(i2, iA052);
                    return;
                }
                i2 = -644057298;
                C0DX.A0B(i2, iA052);
                return;
            case 58:
                iA052 = C0DX.A05(743298746);
                BuyerShippingSelectorView buyerShippingSelectorView2 = (BuyerShippingSelectorView) this.A01;
                String[] strArr = buyerShippingSelectorView2.A02;
                if (strArr != null) {
                    String str8 = buyerShippingSelectorView2.A00;
                    if (str8 != null) {
                        boolean z6 = str8.length() == 0;
                        if (z6) {
                            throw AnonymousClass001.A0P("Parameters to this method cannot be null");
                        }
                        if (strArr.length <= 0) {
                            throw AnonymousClass001.A0P("Parameters to this method cannot be null");
                        }
                        C23061AwO c23061AwOA04 = AbstractC22358AkJ.A0l().A04(AbstractC93734aB.A0B(buyerShippingSelectorView2));
                        c23061AwOA04.A0P(str8);
                        c23061AwOA04.A0N(new DialogInterfaceOnClickListenerC42081JvA(buyerShippingSelectorView2, strArr, 5), strArr);
                        AbstractC22355AkG.A17(c23061AwOA04);
                    }
                    C0DX.A0B(i2, iA052);
                    return;
                }
                i2 = -1293517675;
                C0DX.A0B(i2, iA052);
                return;
            case 59:
                iA052 = C0DX.A05(-1640624358);
                ((InterfaceC44458Kx0) this.A01).CDg();
                i2 = -1452599899;
                C0DX.A0B(i2, iA052);
                return;
            case 60:
                iA052 = C0DX.A05(448132331);
                AbstractC93744aC.A17((Context) this.A01);
                C39226Ijs c39226Ijs = (C39226Ijs) this.A00;
                C6UO c6uo = c39226Ijs.A05;
                MZp mZpA04 = C45074LNr.A04("action_click");
                AbstractC36438HSt.A1T(c39226Ijs.A04, mZpA04);
                mZpA04.A02(ML3.LEARN_MORE);
                c6uo.A06(mZpA04);
                AbstractC36436HSr.A11(AbstractC93744aC.A04(AbstractC93734aB.A0C(), "https://m.facebook.com/help/messenger-app/750020781733477"), c39226Ijs, AbstractC36435HSq.A10(c39226Ijs.A03).A03());
                i2 = -1746092529;
                C0DX.A0B(i2, iA052);
                return;
            case 61:
                iA052 = C0DX.A05(-1136221835);
                C39227Ijt c39227Ijt = (C39227Ijt) this.A00;
                CallerContext callerContext4 = C39227Ijt.A0D;
                C6UO c6uo2 = c39227Ijt.A05;
                MZp mZpA042 = C45074LNr.A04("action_click");
                AbstractC36438HSt.A1T(c39227Ijt.A04, mZpA042);
                mZpA042.A02(ML3.LEARN_MORE);
                c6uo2.A06(mZpA042);
                AbstractC36436HSr.A11(AbstractC93744aC.A04(AbstractC93734aB.A0C(), "https://m.facebook.com/help/messenger-app/750020781733477"), c39227Ijt, C09a.A00().A06());
                i2 = 1245125099;
                C0DX.A0B(i2, iA052);
                return;
            case 62:
                iA05 = C0DX.A05(-1237586785);
                for (C37759Hwz c37759Hwz : ((C39244IkJ) this.A00).A01) {
                    if (((HT4) this.A01).A0v(GraphQLStringDefUtil.A00(), "GraphQLPaymentsFormFieldActionType", 1583758243).equals("NEXT")) {
                        AbstractC1072652a.A00(c37759Hwz.A1Q());
                        Iterator it = c37759Hwz.A04.A00.iterator();
                        boolean zDKE = true;
                        while (it.hasNext()) {
                            zDKE &= ((InterfaceC44528KyA) it.next()).DKE();
                        }
                        if (zDKE && (c40791JSl = c37759Hwz.A05) != null) {
                            C40774JRt c40774JRt = c37759Hwz.A04;
                            ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(c40774JRt.A01);
                            C2N6.A07(immutableMapCopyOf, "files");
                            ImmutableMap immutableMapCopyOf2 = ImmutableMap.copyOf(c40774JRt.A02);
                            String strA00 = AbstractC93724aA.A00(206);
                            C2N6.A07(immutableMapCopyOf2, strA00);
                            J8F j8f = new J8F();
                            C2N6.A07(immutableMapCopyOf, "files");
                            j8f.A00 = immutableMapCopyOf;
                            C2N6.A07(immutableMapCopyOf2, strA00);
                            j8f.A01 = immutableMapCopyOf2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C48698NLi c48698NLi = c40791JSl.A02;
                            C49728Nvm c49728Nvm = (C49728Nvm) c48698NLi.A03;
                            C6UO c6uo3 = c40791JSl.A01.A02;
                            MZp mZpA043 = C45074LNr.A04("next_click");
                            mZpA043.A01(MLA.A0E);
                            String str9 = c40791JSl.A03;
                            if (str9 != null) {
                                mZpA043.A01.put("idv_screen", str9);
                            }
                            c6uo3.A06(mZpA043);
                            J8F j8f2 = c49728Nvm.A03;
                            if (j8f2 != null) {
                                HashMap mapA0w = AnonymousClass001.A0w();
                                mapA0w.putAll(j8f2.A00);
                                mapA0w.putAll(j8f.A00);
                                HashMap mapA0w2 = AnonymousClass001.A0w();
                                mapA0w2.putAll(c49728Nvm.A03.A01);
                                mapA0w2.putAll(j8f.A01);
                                ImmutableMap immutableMapCopyOf3 = ImmutableMap.copyOf((Map) mapA0w);
                                C2N6.A07(immutableMapCopyOf3, "files");
                                ImmutableMap immutableMapCopyOf4 = ImmutableMap.copyOf((Map) mapA0w2);
                                C2N6.A07(immutableMapCopyOf4, strA00);
                                j8f = new J8F();
                                C2N6.A07(immutableMapCopyOf3, "files");
                                j8f.A00 = immutableMapCopyOf3;
                                C2N6.A07(immutableMapCopyOf4, strA00);
                                j8f.A01 = immutableMapCopyOf4;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                            c49728Nvm.A03 = j8f;
                            c48698NLi.A03();
                        }
                    }
                }
                i = -288200921;
                C0DX.A0B(i, iA05);
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                iA052 = C0DX.A05(340208819);
                ((InterfaceC44561Kyh) this.A01).BsC();
                i2 = 94679283;
                C0DX.A0B(i2, iA052);
                return;
            case 64:
                iA052 = C0DX.A05(-261470078);
                ((InterfaceC44561Kyh) this.A01).BsC();
                i2 = -1439563457;
                C0DX.A0B(i2, iA052);
                return;
            case 65:
                iA052 = C0DX.A05(188825661);
                ((InterfaceC44561Kyh) this.A01).CMN();
                i2 = 1861648572;
                C0DX.A0B(i2, iA052);
                return;
            case 66:
                iA052 = C0DX.A05(1531861305);
                ((InterfaceC44561Kyh) this.A01).CSU();
                i2 = 31545765;
                C0DX.A0B(i2, iA052);
                return;
            case 67:
                iA05 = C0DX.A05(-105752662);
                C40773JRs c40773JRs = (C40773JRs) this.A01;
                C38967IdB c38967IdB = c40773JRs.A01;
                C6UO c6uo4 = (C6UO) c38967IdB.A00.get();
                MZp mZpA044 = C45074LNr.A04("action_click");
                EnumC46592MHa enumC46592MHa = c38967IdB.A02;
                mZpA044.A07(enumC46592MHa == null ? null : enumC46592MHa.mModeString);
                mZpA044.A01(MLA.A0H);
                mZpA044.A02(ML3.PRIMARY_BUTTON);
                c6uo4.A06(mZpA044);
                c40773JRs.A02.CDg();
                i = -1444230157;
                C0DX.A0B(i, iA05);
                return;
            case 68:
                iA052 = C0DX.A05(1489793527);
                ((DialogStateData) this.A01).A05 = "close_button";
                ((J5G) this.A00).A03.A03();
                i2 = -191635806;
                C0DX.A0B(i2, iA052);
                return;
            case 69:
                iA052 = C0DX.A05(1178576657);
                ((C37333Hnw) this.A00).A0J.A05 = "close_button";
                ((C41800Jnn) this.A01).A03();
                i2 = 785380550;
                C0DX.A0B(i2, iA052);
                return;
            case 70:
                iA052 = C0DX.A05(-1532681994);
                Context context7 = (Context) this.A00;
                MigColorScheme migColorScheme3 = (MigColorScheme) C273318u.A05(context7, 66204);
                C271918d.A00(68401).get();
                C24750yX.A0I(context7, migColorScheme3);
                C23061AwO c23061AwO2 = new C23061AwO(context7, migColorScheme3);
                View view4 = (View) this.A01;
                Resources resources = view4.getResources();
                c23061AwO2.A0P(resources.getString(2132024783));
                c23061AwO2.A0J(resources.getString(2132024780));
                c23061AwO2.A0G(DialogInterfaceOnClickListenerC42096JvP.A00(view4, 29), resources.getString(2132024782));
                c23061AwO2.A0E(new DialogInterfaceOnClickListenerC42079Jv8(3), resources.getString(2132024781));
                DialogInterfaceC37358Hog dialogInterfaceC37358HogA03 = c23061AwO2.A03();
                C03G c03gA0x = AbstractC22352AkD.A0x();
                c03gA0x.element = AbstractC79973nY.A02(C8J1.A01(view4)).A01(new C22477AmH(27, c03gA0x, dialogInterfaceC37358HogA03), true);
                i2 = 92067168;
                C0DX.A0B(i2, iA052);
                return;
            case 71:
                iA05 = C0DX.A05(-1013641700);
                C39021Iet c39021Iet = (C39021Iet) this.A01;
                ViewPager viewPager = c39021Iet.A04;
                C24750yX.A0F(viewPager);
                if (viewPager.A0I() == AnonymousClass001.A05(((C37619Hts) this.A00).A00)) {
                    InterfaceC44340Kv1 interfaceC44340Kv1 = (InterfaceC44340Kv1) ((AbstractC39019Ier) c39021Iet).A00.get();
                    if (interfaceC44340Kv1 != null) {
                        SelfieOnboardingActivity.A03((SelfieOnboardingActivity) interfaceC44340Kv1);
                    }
                    i = 1917201787;
                } else {
                    ViewPager viewPager2 = c39021Iet.A04;
                    C24750yX.A0F(viewPager2);
                    ViewPager viewPager3 = c39021Iet.A04;
                    C24750yX.A0F(viewPager3);
                    viewPager2.A0M(viewPager3.A0I() + 1);
                    i = 997063445;
                }
                C0DX.A0B(i, iA05);
                return;
            case 72:
                iA05 = C0DX.A05(-417849894);
                C37323Hna c37323Hna = (C37323Hna) this.A01;
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = c37323Hna.A01;
                if (onCheckedChangeListener != null) {
                    CompoundButton compoundButton = (CompoundButton) this.A00;
                    onCheckedChangeListener.onCheckedChanged(compoundButton, compoundButton.isChecked());
                }
                View.OnClickListener onClickListener3 = c37323Hna.A00;
                if (onClickListener3 != null) {
                    onClickListener3.onClick(view);
                }
                i = -1619907876;
                C0DX.A0B(i, iA05);
                return;
            case 73:
                iA05 = C0DX.A05(-342855278);
                C37296Hmi c37296Hmi = (C37296Hmi) this.A01;
                Context context8 = c37296Hmi.getContext();
                C24750yX.A0F(context8);
                int iA01 = AbstractC41984JtF.A01(context8, R.attr._name_removed__res_0x7f040b8f);
                C40242J6f c40242J6f = c37296Hmi.A04;
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener2 = (CompoundButton.OnCheckedChangeListener) this.A00;
                InterfaceC44340Kv1 interfaceC44340Kv12 = c37296Hmi.A03;
                C18P.A1I(context8, c40242J6f);
                C37323Hna c37323Hna2 = new C37323Hna(context8);
                c37323Hna2.A04 = c40242J6f;
                c37323Hna2.A01 = onCheckedChangeListener2;
                c37323Hna2.A03 = interfaceC44340Kv12;
                c37323Hna2.A02 = context8 instanceof SelfieCaptureLoggerActivity ? ((SelfieCaptureLoggerActivity) context8).getLogger() : null;
                c37323Hna2.setOrientation(1);
                c37323Hna2.setBackground(JFH.A00(context8.getResources().getDimension(C01882._name_removed__res_0x7f19000d), context8.getResources().getDimension(C01882._name_removed__res_0x7f19000d), 0.0f, 0.0f, AbstractC41984JtF.A01(context8, R.attr._name_removed__res_0x7f040b8a)));
                LayoutInflater.from(context8).inflate(C01932._name_removed__res_0x7f1e070d, (ViewGroup) c37323Hna2, true);
                c37323Hna2.setOnClickListener(K02.A00);
                View viewA0B = AbstractC165617oR.A0B(c37323Hna2, R.id._name_removed__res_0x7f0b139c);
                Button button = (Button) AbstractC165617oR.A0B(c37323Hna2, R.id._name_removed__res_0x7f0b1399);
                AbstractC41984JtF.A04(button);
                A02(button, c37323Hna2, viewA0B, 72);
                K07.A01(AbstractC36436HSr.A0M(c37323Hna2, R.id._name_removed__res_0x7f0b139a), c37323Hna2, 51);
                C40242J6f c40242J6f2 = c37323Hna2.A04;
                ECI.A0C(c37323Hna2, R.id._name_removed__res_0x7f0b139b).setText(c40242J6f2.A04);
                ECI.A0C(c37323Hna2, R.id._name_removed__res_0x7f0b1397).setText(c40242J6f2.A00);
                ECI.A0C(c37323Hna2, R.id._name_removed__res_0x7f0b1398).setText(c40242J6f2.A01);
                ECI.A0C(c37323Hna2, R.id._name_removed__res_0x7f0b139a).setText(c40242J6f2.A03);
                ECI.A0C(c37323Hna2, R.id._name_removed__res_0x7f0b139d).setText(c40242J6f2.A05);
                ECI.A0C(c37323Hna2, R.id._name_removed__res_0x7f0b1399).setText(c40242J6f2.A02);
                View viewA0M = AbstractC36436HSr.A0M(c37323Hna2, R.id._name_removed__res_0x7f0b186d);
                int iA012 = AbstractC41984JtF.A01(context8, R.attr._name_removed__res_0x7f040b8b);
                float fA01 = AbstractC36436HSr.A01(context8.getResources()) / 2.0f;
                viewA0M.setBackground(JFH.A00(fA01, fA01, fA01, fA01, iA012));
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C37302Hmr c37302Hmr = new C37302Hmr(context8, c37323Hna2, iA01, false);
                ViewGroup viewGroup = (ViewGroup) AbstractC165617oR.A0B(ECF.A0B((Activity) context8), R.id._name_removed__res_0x7f0b08f9);
                c37323Hna2.A00 = new K07(c37302Hmr, 52);
                viewGroup.addView(c37302Hmr);
                c37302Hmr.A01();
                i = -1153435366;
                C0DX.A0B(i, iA05);
                return;
            case 74:
                iA052 = C0DX.A05(1572425476);
                C39196Iiu c39196Iiu = (C39196Iiu) this.A01;
                C39196Iiu.A01((FbUserSession) this.A00, c39196Iiu);
                c39196Iiu.A0J.BjD();
                i2 = 1446139612;
                C0DX.A0B(i2, iA052);
                return;
            case 75:
                iA052 = C0DX.A05(1359669476);
                C39196Iiu c39196Iiu2 = (C39196Iiu) this.A01;
                C39196Iiu.A05((FbUserSession) this.A00, c39196Iiu2, AbstractC22356AkH.A0p(c39196Iiu2.A0G.A02), true);
                InterfaceC44608KzS interfaceC44608KzS = c39196Iiu2.A0I;
                if (interfaceC44608KzS != null) {
                    interfaceC44608KzS.BfO();
                }
                i2 = 573944509;
                C0DX.A0B(i2, iA052);
                return;
            case 76:
                iA052 = C0DX.A05(-465871287);
                C40732JQb c40732JQb = ((C37507Hs2) this.A01).A02;
                if (c40732JQb != null) {
                    StickerTag stickerTag = (StickerTag) this.A00;
                    C24750yX.A0G(stickerTag, 0);
                    FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(c40732JQb.A00);
                    C39196Iiu c39196Iiu3 = c40732JQb.A01;
                    C39196Iiu.A06(fbUserSessionA0M, c39196Iiu3, true);
                    ExpressionSearchBarView expressionSearchBarView = c39196Iiu3.A0G;
                    expressionSearchBarView.A02.setText(stickerTag.A03, TextView.BufferType.EDITABLE);
                    JWI jwi = expressionSearchBarView.A01;
                    if (jwi != null) {
                        jwi.A00(AbstractC22356AkH.A0p(expressionSearchBarView.A02));
                    }
                }
                i2 = -1818804976;
                C0DX.A0B(i2, iA052);
                return;
            case 77:
                iA052 = C0DX.A05(1611396005);
                try {
                    ((RemixFooterFragment) this.A00).A05.A01((InterfaceC44136Krg) this.A01);
                } catch (C79303mM e) {
                    C18960nH.A0M("RemixDismissibleFooterFragment", "%s: Error starting survey from intro, violated the state machine", e, "Survey Remix: ");
                }
                RemixFooterFragment remixFooterFragment = (RemixFooterFragment) this.A00;
                if (remixFooterFragment.A05.A07 instanceof KH3) {
                    remixFooterFragment.A06.dismiss();
                    JYO jyo = remixFooterFragment.A05;
                    JSu jSu = remixFooterFragment.A04;
                    RemixComponentPopupModalFragment remixComponentPopupModalFragment = new RemixComponentPopupModalFragment();
                    remixComponentPopupModalFragment.A01 = jyo;
                    remixComponentPopupModalFragment.A00 = jSu;
                    C0X0 c0x0 = remixFooterFragment.mFragmentManager;
                    if (c0x0 != null) {
                        remixComponentPopupModalFragment.A0x(c0x0, "RemixComponentPopupModalFragment");
                    }
                }
                i2 = 2111650777;
                C0DX.A0B(i2, iA052);
                return;
            case 78:
                iA052 = C0DX.A05(1267429609);
                try {
                    ((RemixFooterFragment) this.A00).A05.A01((InterfaceC44136Krg) this.A01);
                } catch (C79303mM e2) {
                    C18960nH.A0M("RemixFooterFragment", "%s: Error starting survey from intro, violated the state machine", e2, "Survey Remix: ");
                }
                RemixFooterFragment remixFooterFragment2 = (RemixFooterFragment) this.A00;
                if (remixFooterFragment2.A05.A07 instanceof KH3) {
                    remixFooterFragment2.A06.dismiss();
                    JYO jyo2 = remixFooterFragment2.A05;
                    JSu jSu2 = remixFooterFragment2.A04;
                    RemixComponentPopupModalFragment remixComponentPopupModalFragment2 = new RemixComponentPopupModalFragment();
                    remixComponentPopupModalFragment2.A01 = jyo2;
                    remixComponentPopupModalFragment2.A00 = jSu2;
                    remixComponentPopupModalFragment2.A0x(remixFooterFragment2.mFragmentManager, "RemixComponentPopupModalFragment");
                }
                i2 = 1448158274;
                C0DX.A0B(i2, iA052);
                return;
            case 79:
                ContentSearchResultItemView contentSearchResultItemView = (ContentSearchResultItemView) this.A00;
                if (contentSearchResultItemView.A04 != null) {
                    ReqContext reqContextA042 = C03H.A04("ContentSearchResultItemView", ReqContextTypeResolver.resolveName("ui_components"));
                    try {
                        C40735JQe c40735JQe = contentSearchResultItemView.A04;
                        Object tag = view.getTag();
                        C46R c46r = (C46R) view.getLayoutParams();
                        if (c46r != null && (iA03 = c46r.A00.A03()) >= 0) {
                            C37529HsO c37529HsO = c40735JQe.A01;
                            CallerContext callerContext5 = C37529HsO.A0a;
                            AbstractC49542Gf.A07(view, c37529HsO.A0G.getString(2132020621));
                            if (tag instanceof Sticker) {
                                Sticker sticker = (Sticker) tag;
                                C40865JVr c40865JVr = c37529HsO.A09;
                                if (c40865JVr != null) {
                                    c40865JVr.A00(sticker, iA03);
                                }
                            } else if (tag instanceof MediaResource) {
                                MediaResource mediaResource = (MediaResource) tag;
                                if (view instanceof ContentSearchResultItemView) {
                                    ContentSearchResultItemView contentSearchResultItemView2 = (ContentSearchResultItemView) view;
                                    if (contentSearchResultItemView2.A05.getVisibility() == 0) {
                                        contentSearchResultItemView2.A05.isPlaying();
                                    }
                                }
                                if (c37529HsO.A09 != null && iA03 < c37529HsO.A0F.size()) {
                                    C40865JVr c40865JVr2 = c37529HsO.A09;
                                    c37529HsO.A0F.get(iA03);
                                    ContentSearchResultsView contentSearchResultsView = c40865JVr2.A00;
                                    if (contentSearchResultsView.A03 != null) {
                                        if (mediaResource != null) {
                                            C5VS c5vsA00 = C5VS.A00();
                                            c5vsA00.A08(mediaResource);
                                            c5vsA00.A0Z = new MediaResourceSendSource(C5VY.A05, C5VZ.A07);
                                            mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
                                        } else {
                                            mediaResourceA0p = null;
                                        }
                                        C42018Jtu c42018Jtu = (C42018Jtu) contentSearchResultsView.A03.A00.A00;
                                        C41683Jli c41683Jli = c42018Jtu.A06;
                                        C37529HsO c37529HsO2 = ((ContentSearchResultsView) c42018Jtu.A0H.A01()).A07;
                                        int size2 = c37529HsO2.A01;
                                        if (size2 < 0) {
                                            size2 = c37529HsO2.A0F.size();
                                        }
                                        c41683Jli.A01(iA03, size2);
                                        InterfaceC44601KzL interfaceC44601KzL = c42018Jtu.A0A;
                                        if (interfaceC44601KzL != null) {
                                            interfaceC44601KzL.CER(mediaResourceA0p);
                                        }
                                        c42018Jtu.A0K = null;
                                    }
                                }
                            }
                        }
                        if (reqContextA042 != null) {
                            reqContextA042.close();
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        if (reqContextA042 == null) {
                            throw th3;
                        }
                        try {
                            reqContextA042.close();
                            throw th3;
                        } catch (Throwable th4) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th3, th4);
                            throw th3;
                        }
                    }
                }
                return;
            case 80:
                iA05 = C0DX.A05(943492519);
                SoundTogglePlugin soundTogglePlugin = (SoundTogglePlugin) this.A01;
                Boolean boolA00 = SoundTogglePlugin.A00(soundTogglePlugin);
                if (boolA00 != null) {
                    boolean z7 = !boolA00.booleanValue();
                    C6J9 c6j9 = ((AbstractC36482HUz) soundTogglePlugin).A05;
                    if (c6j9 == null || !C18O.A1Y(c6j9.A02("ShowSoundBlastSoundToggle"), true)) {
                        soundTogglePlugin.A01 = true;
                        soundTogglePlugin.A02.D4o(SoundTogglePlugin.A08, ((AbstractC36482HUz) soundTogglePlugin).A0A, !z7);
                        soundTogglePlugin.A01 = false;
                    }
                    SoundTogglePlugin.A01(AbstractC93754aD.A0M((Context) this.A00), soundTogglePlugin, z7);
                    C62112rg c62112rgA0A4 = C18O.A0A(C273418w.A03(soundTogglePlugin.A04), "video_player_control_click");
                    if (c62112rgA0A4.isSampled()) {
                        c62112rgA0A4.A7f("event", "click");
                        c62112rgA0A4.A7f("player_control", "sound_toggle");
                        c62112rgA0A4.A7f("video_plugin_session_id", "");
                        C6I3 c6i3 = soundTogglePlugin.A0M;
                        if (c6i3 == null || (str2 = c6i3.value) == null) {
                            str2 = "missing_rvp";
                        }
                        c62112rgA0A4.A7f("surface", str2);
                        c62112rgA0A4.A7f("ui_signature", "base");
                        c62112rgA0A4.A7f(TraceFieldType.VideoId, ((AbstractC36482HUz) soundTogglePlugin).A0A);
                        c62112rgA0A4.A7f("state_metadata", AbstractC10760Rg.A0Z("toggle_state=", z7 ? "on" : "off"));
                        c62112rgA0A4.Beo();
                    }
                    i = 1275803761;
                } else {
                    i = -409779655;
                }
                C0DX.A0B(i, iA05);
                return;
            case 81:
                iA052 = C0DX.A05(-1763209043);
                ((AbstractMenuC37525HsK) this.A00).A0P((MenuItemC42184Jz3) this.A01);
                i2 = 123394131;
                C0DX.A0B(i2, iA052);
                return;
            case 82:
                iA052 = C0DX.A05(57129082);
                InterfaceC44473KxF interfaceC44473KxF = (InterfaceC44473KxF) this.A00;
                C24750yX.A0F(view);
                interfaceC44473KxF.BnJ(view, ((C39181Ii5) this.A01).A01.Ahp());
                i2 = 492433784;
                C0DX.A0B(i2, iA052);
                return;
            case 83:
                iA052 = C0DX.A05(1041096988);
                ((Activity) this.A01).finish();
                i2 = -170565158;
                C0DX.A0B(i2, iA052);
                return;
            case 84:
                iA052 = C0DX.A05(-1028258419);
                ((C40986JaG) this.A01).A02.A07(3);
                i2 = -125417139;
                C0DX.A0B(i2, iA052);
                return;
            case 85:
                iA052 = C0DX.A05(1722972213);
                ((ZeroOptinInterstitialActivity) this.A00).A3H((Bundle) this.A01);
                i2 = 1534467956;
                C0DX.A0B(i2, iA052);
                return;
            case 86:
                iA052 = C0DX.A05(-1355641949);
                ((ZeroOptinInterstitialActivity) this.A00).A3H((Bundle) this.A01);
                i2 = 1120679852;
                C0DX.A0B(i2, iA052);
                return;
            case 87:
                iA052 = C0DX.A05(2099624974);
                C39312Imk c39312Imk = (C39312Imk) this.A00;
                int iA1r = ((LinearLayoutManager) c39312Imk.A02.A0K).A1r() + 1;
                if (iA1r < c39312Imk.A02.A0H.getItemCount()) {
                    c39312Imk.A00(((C37511Hs6) this.A01).A0K(iA1r));
                }
                i2 = -1415187758;
                C0DX.A0B(i2, iA052);
                return;
            case 88:
                iA052 = C0DX.A05(222419157);
                C39312Imk c39312Imk2 = (C39312Imk) this.A00;
                int iA1t = ((LinearLayoutManager) c39312Imk2.A02.A0K).A1t() - 1;
                if (iA1t >= 0) {
                    c39312Imk2.A00(((C37511Hs6) this.A01).A0K(iA1t));
                }
                i2 = -2026373734;
                C0DX.A0B(i2, iA052);
                return;
            case 89:
                iA052 = C0DX.A05(-648167951);
                ((View.OnClickListener) this.A01).onClick(view);
                ((AbstractC41920Jrl) this.A00).A07(1);
                i2 = 1670175681;
                C0DX.A0B(i2, iA052);
                return;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                iA052 = C0DX.A05(-1615330990);
                ((Function1) this.A00).invoke(((KPL) ((InterfaceC44194Ksc) this.A01)).A00);
                i2 = 112846875;
                C0DX.A0B(i2, iA052);
                return;
            default:
                iA052 = C0DX.A05(-1821593460);
                String strA0p3 = AbstractC22356AkH.A0p((EditText) this.A00);
                J5R j5r = (J5R) this.A01;
                C24750yX.A0G(strA0p3, 0);
                j5r.A03.invoke(strA0p3);
                i2 = 336622245;
                C0DX.A0B(i2, iA052);
                return;
        }
    }

    public K0A(K27 k27) {
        this.f2318$t = 1;
        this.A01 = k27;
        Context context = k27.A09.getContext();
        CharSequence charSequence = k27.A0C;
        K2P k2p = new K2P();
        k2p.A03 = 4096;
        k2p.A02 = 4096;
        k2p.A05 = null;
        k2p.A06 = null;
        k2p.A0A = false;
        k2p.A0B = false;
        k2p.A00 = 16;
        k2p.A04 = context;
        k2p.A01 = android.R.id.home;
        k2p.A08 = charSequence;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = k2p;
    }
}

package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.AudioManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Message;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.PopupMenu;
import android.widget.PopupWindow;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerTabStrip;
import androidx.viewpager.widget.ViewPager;
import com.facebook.account.recovery.common.model.AccountCandidateModel;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.login.p006ui.AuthFragmentLogoViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.bugreporter.activity.bugreport.BugReportFragment;
import com.facebook.bugreporter.imagepicker.BugReporterImagePickerDoodleFragment;
import com.facebook.bugreporter.imagepicker.BugReporterImagePickerFragment;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.contacts.picker.ContactPickerSingleTapActionButton;
import com.facebook.contacts.picker.SingleTapActionConfig;
import com.facebook.dialtone.activity.DialtoneUnsupportedCarrierInterstitialActivity;
import com.facebook.dialtone.activity.DialtoneWifiInterstitialActivity;
import com.facebook.dialtone.switcher.DialtoneManualSwitcher;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.facebook.maps.GenericMapsFragment;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.aibot.imagine.editwithai.nux.EditWithAiMediaEditorNux;
import com.facebook.messaging.business.ads.adcontext.MessengerAdContextAdItemView;
import com.facebook.messaging.business.attachments.generic.model.PlatformGenericAttachmentItem;
import com.facebook.messaging.business.attachments.generic.views.PlatformGenericAttachmentItemView;
import com.facebook.messaging.business.attachments.media.model.PlatformMediaAttachmentItem;
import com.facebook.messaging.business.attachments.photo.PlatformPhotoFullScreenFragment;
import com.facebook.messaging.business.commerce.model.retail.Shipment;
import com.facebook.messaging.business.common.activity.BusinessActivity;
import com.facebook.messaging.business.common.calltoaction.CallToActionContainerView;
import com.facebook.messaging.business.common.calltoaction.model.CallToAction;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.mediaviewer.InboxAdsMediaViewerGalleryFragment;
import com.facebook.messaging.business.plugins.suggestedreply.disclosure.SuggestedReplyDisclosureBanner;
import com.facebook.messaging.camerautil.CropImage;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment;
import com.facebook.messaging.highlightstab.moments.HighlightsMomentData;
import com.facebook.messaging.livelocation.bindings.LocationSharingNuxFragment;
import com.facebook.messaging.media.mediapicker.mediapickerenvironment.MediaPickerEnvironment;
import com.facebook.messaging.media.mediatraydialogfragment.MediaTrayDialogFragment;
import com.facebook.messaging.media.swipeablemediatray.SwipeableMediaTrayContainerView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.CanvasOverlayCropViewFragment;
import com.facebook.messaging.montage.composer.CanvasOverlayWritingPrompt;
import com.facebook.messaging.montage.composer.MontageComposerFragment;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.messaging.montage.composer.crop.AspectRatioOptionsDialog;
import com.facebook.messaging.montage.composer.crop.CanvasOverlayCropDraweeView;
import com.facebook.messaging.montage.composer.crop.CanvasOverlayCropOverlayView;
import com.facebook.messaging.montage.util.colors.MontageBackgroundColor;
import com.facebook.messaging.montage.util.customimage.MontageFriendsTabMomentsBackgroundCoordinator;
import com.facebook.messaging.montage.viewer.swipeablemediapicker.MontageViewerSwipeableMediaPickerContainerView;
import com.facebook.messaging.nativepagereply.savedreplies.creation.p056ui.SwipeableSavedRepliesTrayCreationView;
import com.facebook.messaging.photos.editing.TextStylesLayout;
import com.facebook.messaging.rtc.incall.impl.chiclet.ChicletParticipantsView;
import com.facebook.messaging.rtc.incall.impl.incoming.IncomingCallButtonsElongatedView;
import com.facebook.messaging.rtc.incall.impl.mediasync.autoplay.MediaSyncAutoPlayView;
import com.facebook.messaging.rtc.incall.impl.mediasync.playbackview.MediaSyncPlaybackView;
import com.facebook.messaging.rtc.incall.impl.mediasync.titleview.MediaSyncTitleExternalView;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.resources.p103ui.FbImageButton;
import com.facebook.rsys.cowatch.gen.CowatchMediaInfoModel;
import com.facebook.rsys.cowatch.gen.CowatchPlayerApi;
import com.facebook.rsys.cowatch.gen.CowatchPlayerModel;
import com.facebook.rsys.cowatchad.gen.CowatchAd;
import com.facebook.rsys.cowatchad.gen.CowatchAdModel;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.user.model.User;
import com.facebook.video.player.RichVideoPlayer;
import com.facebook.widget.CountdownRingContainer;
import com.facebook.widget.FbImageView;
import com.facebook.zero.cms.ZeroCmsUtil;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.style.layers.Property;
import com.meta.flytrap.attachment.model.AttachmentCounter;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaSource;
import java.lang.reflect.InvocationTargetException;
import java.util.Calendar;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class K09 implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2317$t;
    public final Object A00;

    public K09(C41999JtV c41999JtV, int i) {
        this.f2317$t = i;
        switch (i) {
            case 73:
            case 74:
                this.A00 = c41999JtV;
                break;
            default:
                this.A00 = c41999JtV;
                break;
        }
    }

    public static K09 A00(Object obj, int i) {
        return new K09(obj, i);
    }

    public static void A01(View view, Object obj, int i) {
        view.setOnClickListener(new K09(obj, i));
    }

    /* JADX WARN: Removed duplicated region for block: B:1553:0x0a2a  */
    /* JADX WARN: Removed duplicated region for block: B:1622:0x0bab  */
    /* JADX WARN: Removed duplicated region for block: B:1639:0x0bf9  */
    /* JADX WARN: Removed duplicated region for block: B:1694:0x0e02  */
    /* JADX WARN: Removed duplicated region for block: B:1757:0x0fc2  */
    /* JADX WARN: Removed duplicated region for block: B:2007:0x17d2  */
    /* JADX WARN: Removed duplicated region for block: B:2040:0x1846  */
    /* JADX WARN: Removed duplicated region for block: B:2179:0x1c03  */
    /* JADX WARN: Removed duplicated region for block: B:2184:0x1c19  */
    /* JADX WARN: Removed duplicated region for block: B:2252:0x1e3a A[PHI: r3
      0x1e3a: PHI (r3v31 com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment) = 
      (r3v197 com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment)
      (r3v198 com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment)
      (r3v199 com.facebook.messaging.expandablecomponent.dialogfragment.ExpandableBottomSheetDialogFragment)
     binds: [B:2243:0x1e20, B:2245:0x1e26, B:2251:0x1e38] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(View view) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException, InvocationTargetException {
        int iA05;
        IllegalStateException illegalStateExceptionA0k;
        int i;
        int i2;
        String str;
        C42039JuN c42039JuN;
        C42024Ju1 c42024Ju1;
        L0J k9j;
        L6X l6x;
        String str2;
        String str3;
        StringBuilder sbA0k;
        String str4;
        String str5;
        JLS jls;
        Bitmap bitmapCreateBitmap;
        Bitmap bitmapCreateBitmap2;
        int i3;
        InterfaceC44599KzJ interfaceC44599KzJ;
        DialogC39082Ift dialogC39082Ift;
        DialogC39082Ift dialogC39082Ift2;
        InterfaceC44606KzQ interfaceC44606KzQ;
        InterfaceC44606KzQ interfaceC44606KzQ2;
        boolean z;
        C39195Iiq c39195IiqA0U;
        C40261J7b c40261J7b;
        InterfaceC44607KzR interfaceC44607KzR;
        JQ4 jq4;
        C39195Iiq c39195Iiq;
        C40261J7b c40261J7b2;
        InterfaceC44607KzR interfaceC44607KzR2;
        JQ5 jq5;
        C37524HsJ c37524HsJ;
        Integer num;
        FbImageView fbImageView;
        JVP jvp;
        JQ4 jq42;
        C39195Iiq c39195Iiq2;
        ThreadKey threadKey;
        InterfaceC44607KzR interfaceC44607KzR3;
        float f;
        C0X0 c0x0BH4;
        Uri uri;
        boolean z2;
        C37520HsF c37520HsF;
        int iA052;
        int i4;
        Message message;
        Message messageObtain;
        C36858HeT c36858HeT;
        C48677NGu c48677NGu;
        BugReportAttachment bugReportAttachment;
        Integer num2;
        FbUserSession fbUserSession;
        DialtoneManualSwitcher dialtoneManualSwitcher;
        String strA0f;
        String strA00;
        String string;
        String strA002;
        Message message2;
        Message messageObtain2;
        int iA04;
        AccountCandidateModel accountCandidateModel;
        IllegalStateException th;
        int i5;
        Intent intentA02;
        C10E c10eA06;
        Shipment shipment;
        C7c1 c6ju;
        Rect rect;
        InterfaceC44294KuF interfaceC44294KuF;
        int i6;
        int i7;
        int iA0P;
        J60 j60;
        MontageBackgroundColor montageBackgroundColorA00;
        MontageBackgroundColor montageBackgroundColor;
        String strA0g;
        ThreadKey threadKey2;
        ThreadKey threadKey3;
        C6IC c6ic;
        ImmutableList immutableListM412of;
        ImmutableList immutableListA0Y;
        switch (this.f2317$t) {
            case 0:
                iA052 = C0DX.A05(-1621075994);
                C41643Jkz c41643Jkz = (C41643Jkz) this.A00;
                if (((view == c41643Jkz.A0K && (message = c41643Jkz.A0D) != null) || ((view == c41643Jkz.A0I && (message = c41643Jkz.A0B) != null) || (view == c41643Jkz.A0J && (message = c41643Jkz.A0C) != null))) && (messageObtain = Message.obtain(message)) != null) {
                    messageObtain.sendToTarget();
                }
                c41643Jkz.A0A.obtainMessage(1, c41643Jkz.A0Q).sendToTarget();
                i4 = 75702570;
                C0DX.A0B(i4, iA052);
                return;
            case 1:
                iA052 = C0DX.A05(-1061994802);
                SearchView searchView = (SearchView) this.A00;
                if (view == searchView.mSearchButton) {
                    searchView.onSearchClicked();
                } else if (view == searchView.mCloseButton) {
                    searchView.onCloseClicked();
                } else if (view == searchView.mGoButton) {
                    searchView.onSubmitQuery();
                } else if (view == searchView.mVoiceButton) {
                    searchView.onVoiceClicked();
                } else if (view == searchView.mSearchSrcTextView) {
                    searchView.forceSuggestionQuery();
                }
                i4 = 1206377867;
                C0DX.A0B(i4, iA052);
                return;
            case 2:
                iA052 = C0DX.A05(-1902541467);
                ((Toolbar) this.A00).A0G();
                i4 = 1567995446;
                C0DX.A0B(i4, iA052);
                return;
            case 3:
                iA052 = C0DX.A05(1062023179);
                ((PagerTabStrip) this.A00).A0B.A0M(r2.A0I() - 1);
                i4 = 2123052670;
                C0DX.A0B(i4, iA052);
                return;
            case 4:
                iA052 = C0DX.A05(-1108666659);
                ViewPager viewPager = ((PagerTabStrip) this.A00).A0B;
                viewPager.A0M(viewPager.A0I() + 1);
                i4 = 2096670552;
                C0DX.A0B(i4, iA052);
                return;
            case 5:
                iA052 = C0DX.A05(864100818);
                C36859HeU c36859HeU = (C36859HeU) this.A00;
                c36859HeU.A04.onCancel();
                c36859HeU.A02.post(new KQY(c36859HeU));
                i4 = 771978553;
                C0DX.A0B(i4, iA052);
                return;
            case 6:
                iA052 = C0DX.A05(-1898890083);
                C36859HeU c36859HeU2 = (C36859HeU) this.A00;
                c36859HeU2.A02.post(new KQY(c36859HeU2));
                C36860HeV c36860HeV = (C36860HeV) c36859HeU2.A03;
                switch (c36860HeV.f2182$t) {
                    case 0:
                        LDX ldx = (LDX) c36860HeV.A00;
                        C44937LDf c44937LDf = (C44937LDf) ldx.A0O.peek();
                        if (c44937LDf != null) {
                            c44937LDf.A03.Clp();
                            if (ldx.A0N) {
                                LDY ldy = ldx.A03;
                                if (ldy != null && (c36858HeT = ldx.A06) != null) {
                                    c36858HeT.A02.post(new RunnableC36985HgZ(ldy, c36858HeT));
                                    break;
                                }
                            } else {
                                AbstractC44947LDr.A00(new RunnableC44946LDq(ldx, 0));
                                break;
                            }
                        }
                        break;
                    case 1:
                        ((Runnable) c36860HeV.A00).run();
                        break;
                    default:
                        AbstractC22352AkD.A1R(c36860HeV.A00);
                        break;
                }
                i4 = 1972646498;
                C0DX.A0B(i4, iA052);
                return;
            case 7:
                iA052 = C0DX.A05(1201066312);
                ((C36858HeT) this.A00).A03.onCancel();
                i4 = 248976027;
                C0DX.A0B(i4, iA052);
                return;
            case 8:
                iA052 = C0DX.A05(-152787637);
                BugReporterImagePickerDoodleFragment bugReporterImagePickerDoodleFragment = (BugReporterImagePickerDoodleFragment) this.A00;
                CallerContext callerContext = BugReporterImagePickerDoodleFragment.A0C;
                C273418w.A0J(bugReporterImagePickerDoodleFragment.A0A, KJX.A01(bugReporterImagePickerDoodleFragment, 2), ECH.A0p(bugReporterImagePickerDoodleFragment.A06).submit(new CallableC36721Hc9(bugReporterImagePickerDoodleFragment, 3)));
                i4 = 844992229;
                C0DX.A0B(i4, iA052);
                return;
            case 9:
                iA052 = C0DX.A05(-2111651172);
                BugReporterImagePickerFragment bugReporterImagePickerFragment = (BugReporterImagePickerFragment) this.A00;
                AnonymousClass066.A00(bugReporterImagePickerFragment.A01);
                Intent intent = new Intent(ECE.A00(10));
                if (C18N.A1X(C1CO.A08(), 36314021502263319L)) {
                    String[] strArr = {"image/*", AnonymousClass000.A00(83)};
                    intent.setType("*/*");
                    intent.putExtra(AnonymousClass000.A00(57), strArr);
                } else {
                    intent.setType("image/*");
                }
                if (bugReporterImagePickerFragment.requireContext().getPackageManager() == null || intent.resolveActivity(bugReporterImagePickerFragment.requireContext().getPackageManager()) == null) {
                    C18960nH.A0F("BugReporterImagePickerFragment", AbstractC22351AkC.A00(420));
                } else {
                    AbstractC10740Re abstractC10740Re = bugReporterImagePickerFragment.A06;
                    if (abstractC10740Re != null) {
                        abstractC10740Re.A02(Intent.createChooser(intent, "Select Item"));
                    }
                }
                i4 = 902759999;
                C0DX.A0B(i4, iA052);
                return;
            case 10:
                iA052 = C0DX.A05(-591836648);
                BugReporterImagePickerFragment bugReporterImagePickerFragment2 = (BugReporterImagePickerFragment) this.A00;
                Object parent = view.getParent();
                AnonymousClass066.A00(parent);
                View view2 = (View) parent;
                BugReportFragment bugReportFragment = bugReporterImagePickerFragment2.A02;
                if (bugReportFragment != null && (bugReportAttachment = (c48677NGu = bugReportFragment.A03).A0J) != null) {
                    AttachmentCounter attachmentCounter = c48677NGu.A0I;
                    BugReportAttachmentMediaSource bugReportAttachmentMediaSource = bugReportAttachment.A00;
                    C24750yX.A0G(bugReportAttachmentMediaSource, 0);
                    attachmentCounter.A00.add(bugReportAttachmentMediaSource);
                    c48677NGu.A0J = null;
                }
                bugReporterImagePickerFragment2.A00.removeView(view2);
                BugReporterImagePickerFragment.A04(bugReporterImagePickerFragment2);
                i4 = 1564808467;
                C0DX.A0B(i4, iA052);
                return;
            case 11:
                iA052 = C0DX.A05(1230245812);
                ContactPickerSingleTapActionButton contactPickerSingleTapActionButton = (ContactPickerSingleTapActionButton) this.A00;
                int iIntValue = contactPickerSingleTapActionButton.A05.intValue();
                if (iIntValue != 0) {
                    if (iIntValue == 1) {
                        num2 = C0RG.A00;
                        ContactPickerSingleTapActionButton.A03(contactPickerSingleTapActionButton, num2, true);
                    }
                    i4 = -1676882151;
                } else {
                    SingleTapActionConfig singleTapActionConfigA00 = ContactPickerSingleTapActionButton.A00(contactPickerSingleTapActionButton);
                    if (singleTapActionConfigA00 == null || singleTapActionConfigA00.A02) {
                        num2 = C0RG.A01;
                        ContactPickerSingleTapActionButton.A03(contactPickerSingleTapActionButton, num2, true);
                    }
                    i4 = -1676882151;
                }
                C0DX.A0B(i4, iA052);
                return;
            case 12:
                iA052 = C0DX.A05(1817428766);
                DialtoneUnsupportedCarrierInterstitialActivity dialtoneUnsupportedCarrierInterstitialActivity = (DialtoneUnsupportedCarrierInterstitialActivity) this.A00;
                DialtoneUnsupportedCarrierInterstitialActivity.A1A(dialtoneUnsupportedCarrierInterstitialActivity, C18M.A00(1224));
                AbstractC93734aB.A0S(dialtoneUnsupportedCarrierInterstitialActivity.A01).A09(C0RG.A15);
                dialtoneUnsupportedCarrierInterstitialActivity.finish();
                i4 = 1207925640;
                C0DX.A0B(i4, iA052);
                return;
            case 13:
                iA052 = C0DX.A05(1581237419);
                DialtoneWifiInterstitialActivity dialtoneWifiInterstitialActivity = (DialtoneWifiInterstitialActivity) this.A00;
                DialtoneWifiInterstitialActivity.A1A(dialtoneWifiInterstitialActivity, C18M.A00(1230));
                AbstractC93734aB.A0S(dialtoneWifiInterstitialActivity.A01).A09(C0RG.A1O);
                dialtoneWifiInterstitialActivity.finish();
                i4 = 848191632;
                C0DX.A0B(i4, iA052);
                return;
            case 14:
                int iA053 = C0DX.A05(-1936642244);
                DialtoneManualSwitcher dialtoneManualSwitcher2 = (DialtoneManualSwitcher) this.A00;
                if (dialtoneManualSwitcher2.A02 != null) {
                    Integer num3 = C0RG.A00;
                    AbstractC93764aE.A0i();
                    AnonymousClass539 anonymousClass539A0d = AbstractC36437HSs.A0d(dialtoneManualSwitcher2);
                    if (C18N.A1X(C1CO.A08(), 36321683723798521L) || AbstractC93734aB.A0t(anonymousClass539A0d.A02).A05(C18M.A00(539))) {
                        num3 = C0RG.A01;
                    } else if (C18N.A1X(C1CO.A09(dialtoneManualSwitcher2.A0B), 36321889882229160L)) {
                        num3 = C0RG.A0C;
                    }
                    JPW jpw = dialtoneManualSwitcher2.A02;
                    Context context = dialtoneManualSwitcher2.getContext();
                    boolean zIsChecked = dialtoneManualSwitcher2.A0J.isChecked();
                    if (num3 == C0RG.A01) {
                        c42039JuN = jpw.A01;
                        str2 = "ppu_upgrade_banner";
                    } else {
                        Integer num4 = C0RG.A0C;
                        c42039JuN = jpw.A01;
                        if (num3 == num4) {
                            str2 = "prepaid_to_postpaid_upgrade_banner";
                        } else {
                            InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                            if (zIsChecked ? !C18N.A1X(interfaceC90164IoA08, 36310632781317072L) : !C18N.A1X(interfaceC90164IoA08, 36310632781382609L)) {
                                DialtoneManualSwitcher dialtoneManualSwitcher3 = c42039JuN.A04;
                                if (dialtoneManualSwitcher3 != null) {
                                    dialtoneManualSwitcher3.A0E.setClickable(false);
                                    DialtoneManualSwitcher dialtoneManualSwitcher4 = c42039JuN.A04;
                                    dialtoneManualSwitcher4.A0E.postDelayed(new RunnableC42914KQs(dialtoneManualSwitcher4), 3500L);
                                }
                                DialtoneManualSwitcher dialtoneManualSwitcherA0H = c42039JuN.A0H();
                                if (dialtoneManualSwitcherA0H != null) {
                                    String str6 = c42039JuN.A0T;
                                    synchronized (c42039JuN) {
                                        C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(c42039JuN.A0E), "zero_banner_mobile_center_click");
                                        C0M4 c0m4 = c42039JuN.A0R;
                                        String strA04 = C36881iW.A04(c0m4);
                                        if (C42039JuN.A0F(c42039JuN)) {
                                            strA04 = Integer.toString(AbstractC36438HSt.A0L(c42039JuN.A0M));
                                        }
                                        String strA0C = C18N.A0b(c0m4).A0C(AbstractC41861sQ.A00());
                                        if (strA0C == null) {
                                            strA0C = "";
                                        }
                                        if (c62112rgA0A.isSampled()) {
                                            AbstractC36439HSu.A1K(c62112rgA0A, str6, strA04, strA0C);
                                            CharSequence text = dialtoneManualSwitcherA0H.A0I.getText();
                                            c62112rgA0A.A7f("banner_text", text == null ? "" : text.toString());
                                            c62112rgA0A.Beo();
                                        }
                                    }
                                }
                                Intent intent2 = new Intent();
                                if (!((InterfaceC76493fQ) c42039JuN.A0P.get()).D8a()) {
                                    boolean zA05 = AbstractC93734aB.A0t(((AnonymousClass539) c42039JuN.A06.get()).A02).A05("banner_notifications");
                                    sbA0k = AnonymousClass001.A0k();
                                    str4 = C33651cP.A06;
                                    if (zA05) {
                                        AnonymousClass001.A1F(str4, "/?location=", "help_button", sbA0k);
                                        AbstractC36437HSs.A1Y(sbA0k, "&notification_acked=");
                                    }
                                    AbstractC36436HSr.A12(intent2, sbA0k.toString());
                                    AbstractC10200Or.A09(context, intent2);
                                } else if (AbstractC93734aB.A0t(c42039JuN.A0L).A05("zero_carrier_page_by_screen_resolver")) {
                                    sbA0k = AnonymousClass001.A0k();
                                    str4 = C33651cP.A03;
                                }
                                AnonymousClass001.A1F(str4, "/?location=", "help_button", sbA0k);
                                AbstractC36436HSr.A12(intent2, sbA0k.toString());
                                AbstractC10200Or.A09(context, intent2);
                            } else {
                                DialtoneManualSwitcher dialtoneManualSwitcherA0H2 = c42039JuN.A0H();
                                if (dialtoneManualSwitcherA0H2 != null && (str3 = c42039JuN.A0T) != null) {
                                    C42039JuN.A07(dialtoneManualSwitcherA0H2, c42039JuN, str3);
                                }
                                c42024Ju1 = (C42024Ju1) c42039JuN.A0N.get();
                                k9j = new K9J(c42039JuN);
                                l6x = null;
                                str2 = "dialtone_photo_interstitial";
                                c42024Ju1.A08(context, k9j, l6x, l6x, str2);
                            }
                        }
                    }
                    DialtoneManualSwitcher dialtoneManualSwitcherA0H3 = c42039JuN.A0H();
                    if (dialtoneManualSwitcherA0H3 != null && (str5 = c42039JuN.A0T) != null) {
                        C42039JuN.A07(dialtoneManualSwitcherA0H3, c42039JuN, str5);
                    }
                    c42024Ju1 = (C42024Ju1) c42039JuN.A0N.get();
                    k9j = new K9K(c42039JuN);
                    l6x = null;
                    c42024Ju1.A08(context, k9j, l6x, l6x, str2);
                }
                C0DX.A0B(-1056317718, iA053);
                return;
            case 15:
                iA052 = C0DX.A05(-865911219);
                DialtoneManualSwitcher dialtoneManualSwitcher5 = (DialtoneManualSwitcher) this.A00;
                JPW jpw2 = dialtoneManualSwitcher5.A02;
                if (jpw2 != null) {
                    CompoundButton compoundButton = (CompoundButton) view;
                    Context context2 = dialtoneManualSwitcher5.getContext();
                    boolean zIsChecked2 = compoundButton.isChecked();
                    C42039JuN c42039JuN2 = jpw2.A01;
                    if (zIsChecked2) {
                        C42039JuN.A0D(c42039JuN2, true);
                        fbUserSession = jpw2.A00;
                        C0M4 c0m42 = c42039JuN2.A08;
                        if (AbstractC93734aB.A0t(((C41801sJ) AbstractC93734aB.A0S(c0m42)).A0B).A06("dialtone_toggle_interstitial")) {
                            compoundButton.setChecked(false);
                            C0M4 c0m43 = c42039JuN2.A0J;
                            String strA042 = AbstractC36435HSq.A12(c0m43).A04(fbUserSession, "dialtone_switcher_default_carrier", context2.getResources().getString(2132021643));
                            boolean zA0S = AbstractC93734aB.A0S(c0m42).A0S();
                            ZeroCmsUtil zeroCmsUtilA12 = AbstractC36435HSq.A12(c0m43);
                            if (zA0S) {
                                strA0f = C18O.A0f(context2, strA042, 2132022803);
                                strA00 = AbstractC165597oP.A00(540);
                            } else {
                                strA0f = C18O.A0f(context2, C18N.A0b(c42039JuN2.A0R).A0G(C1O2.NORMAL, strA042), 2132021648);
                                strA00 = "dialtone_upgrade_message";
                            }
                            String strA043 = zeroCmsUtilA12.A04(fbUserSession, strA00, strA0f);
                            boolean zA0S2 = AbstractC93734aB.A0S(c0m42).A0S();
                            ZeroCmsUtil zeroCmsUtilA122 = AbstractC36435HSq.A12(c0m43);
                            if (zA0S2) {
                                string = context2.getString(2132022804);
                                strA002 = AbstractC165597oP.A00(541);
                            } else {
                                string = context2.getResources().getString(2132021649);
                                strA002 = "dialtone_upgrade_title";
                            }
                            String strA044 = zeroCmsUtilA122.A04(fbUserSession, strA002, string);
                            if (((C40925JYe) c42039JuN2.A0F.get()).A01()) {
                                AbstractC93734aB.A0S(c0m42).A09(C0RG.A0W);
                            } else {
                                C0M4 c0m44 = c42039JuN2.A0K;
                                ((C79Y) c0m44.get()).A07(new K9V(context2, compoundButton, fbUserSession, jpw2), "dialtone_toggle_interstitial", strA044, strA043);
                                ((C79Y) c0m44.get()).A05(((FragmentActivity) context2).BH4(), "dialtone_toggle_interstitial");
                            }
                        } else {
                            AbstractC93734aB.A0S(c0m42).A09(C0RG.A08);
                            compoundButton.setChecked(true);
                        }
                    } else {
                        C42039JuN.A0D(c42039JuN2, false);
                        fbUserSession = jpw2.A00;
                        synchronized (c42039JuN2) {
                            dialtoneManualSwitcher = c42039JuN2.A04;
                        }
                        AbstractC93734aB.A0S(c42039JuN2.A08).A0M(null, AbstractC41811sK.A00(C0RG.A0H));
                        if (!C18N.A0Q(c42039JuN2.A0C).Ac7(C18N.A0T(((AnonymousClass498) AbstractC272018e.A05(69207)).A04), false)) {
                            dialtoneManualSwitcher.A0J.setClickable(false);
                            dialtoneManualSwitcher.A0J.postDelayed(new RunnableC42913KQr(dialtoneManualSwitcher), 10000L);
                        }
                        c42039JuN2.A03.Cus(C18M.A00(1166));
                    }
                    C42039JuN.A02(fbUserSession, c42039JuN2);
                }
                i4 = 2089524536;
                C0DX.A0B(i4, iA052);
                return;
            case 16:
                iA052 = C0DX.A05(2057790888);
                DialtoneManualSwitcher dialtoneManualSwitcher6 = (DialtoneManualSwitcher) this.A00;
                JPW jpw3 = dialtoneManualSwitcher6.A02;
                if (jpw3 != null) {
                    C2IO.A01(new KUE(dialtoneManualSwitcher6.getContext(), jpw3));
                }
                i4 = -900691439;
                C0DX.A0B(i4, iA052);
                return;
            case 17:
                iA052 = C0DX.A05(-1952944982);
                DialtoneManualSwitcher dialtoneManualSwitcher7 = (DialtoneManualSwitcher) this.A00;
                C0M4 c0m45 = dialtoneManualSwitcher7.A0D;
                if (c0m45 == null || !AbstractC36438HSt.A1Z(c0m45)) {
                    dialtoneManualSwitcher7.A0N.onClick(view);
                    i4 = 1204370731;
                } else {
                    i4 = -441736030;
                }
                C0DX.A0B(i4, iA052);
                return;
            case 18:
                iA052 = C0DX.A05(1886357291);
                ((PopupMenu) this.A00).show();
                i4 = 1365037664;
                C0DX.A0B(i4, iA052);
                return;
            case 19:
                iA052 = C0DX.A05(528591693);
                i4 = 426500522;
                C0DX.A0B(i4, iA052);
                return;
            case 20:
                iA052 = C0DX.A05(-1444746640);
                i4 = 1523325158;
                C0DX.A0B(i4, iA052);
                return;
            case 21:
                iA052 = C0DX.A05(976262609);
                i4 = 1098775017;
                C0DX.A0B(i4, iA052);
                return;
            case 22:
                iA052 = C0DX.A05(1966523027);
                C41642Jky c41642Jky = (C41642Jky) this.A00;
                if (((view == c41642Jky.A0J && (message2 = c41642Jky.A0A) != null) || ((view == c41642Jky.A0H && (message2 = c41642Jky.A08) != null) || (view == c41642Jky.A0I && (message2 = c41642Jky.A09) != null))) && (messageObtain2 = Message.obtain(message2)) != null) {
                    messageObtain2.sendToTarget();
                }
                if (c41642Jky.A0U) {
                    c41642Jky.A07.obtainMessage(1, c41642Jky.A06).sendToTarget();
                }
                i4 = -2117042614;
                C0DX.A0B(i4, iA052);
                return;
            case 23:
                iA052 = C0DX.A05(-437528101);
                ((C42019Jtv) this.A00).A07();
                i4 = 824765214;
                C0DX.A0B(i4, iA052);
                return;
            case 24:
                iA052 = C0DX.A05(-1390345330);
                C4b5 c4b5 = new C4b5();
                C24750yX.A0G(view, 0);
                c4b5.A00 = view;
                ((JTI) this.A00).A04.invoke(c4b5);
                i4 = -1256401073;
                C0DX.A0B(i4, iA052);
                return;
            case 25:
                iA052 = C0DX.A05(-526665229);
                ((C42019Jtv) this.A00).A07();
                i4 = -1719222183;
                C0DX.A0B(i4, iA052);
                return;
            case 26:
                iA052 = C0DX.A05(1253750477);
                C37905Hzv c37905Hzv = (C37905Hzv) this.A00;
                CallerContext callerContext2 = C37905Hzv.A07;
                if (c37905Hzv.A04 != null && (iA04 = RecyclerView.A04(view)) != -1) {
                    c37905Hzv.A0P(c37905Hzv.getItem((iA04 - (AbstractC93744aC.A1X(c37905Hzv.A05, C0RG.A00) ? 1 : 0)) - 1));
                }
                i4 = 1902155081;
                C0DX.A0B(i4, iA052);
                return;
            case 27:
                iA052 = C0DX.A05(-80688146);
                C39214IjK c39214IjK = (C39214IjK) this.A00;
                if (c39214IjK.A0B != null) {
                    SXZ sxz = c39214IjK.A08.A00;
                    AbstractC36439HSu.A1U("frx_confirmation_screen", sxz.name());
                    if (sxz == SXZ.A0A) {
                        C41017Jao.A00("is_reported", AnonymousClass001.A0K());
                    }
                }
                C39214IjK.A00(AbstractC36439HSu.A0I(c39214IjK), c39214IjK, (T9K.A01.contains(c39214IjK.A08.A00) || T9K.A00.containsKey(c39214IjK.A08.A00)) ? C0RG.A01 : c39214IjK.A08.A0D ? C0RG.A0C : C0RG.A0N);
                i4 = 997480998;
                C0DX.A0B(i4, iA052);
                return;
            case 28:
                iA052 = C0DX.A05(1003807040);
                GenericMapsFragment genericMapsFragment = (GenericMapsFragment) this.A00;
                if (genericMapsFragment.A01.A04() != C0RG.A0N) {
                    genericMapsFragment.A02.A01(new JDF(), "mechanism_get_direction_button");
                    genericMapsFragment.A04 = "mechanism_get_direction_button";
                } else {
                    GenericMapsFragment.A01(genericMapsFragment);
                }
                i4 = -539904125;
                C0DX.A0B(i4, iA052);
                return;
            case 29:
                iA052 = C0DX.A05(-646514387);
                I06 i06 = (I06) this.A00;
                C47743MnS c47743MnS = i06.A02;
                if (c47743MnS != null) {
                    c47743MnS.A00 = "";
                }
                C37290Hmc c37290Hmc = i06.A01;
                if (c37290Hmc != null) {
                    c37290Hmc.setText("");
                }
                i4 = -1740123382;
                C0DX.A0B(i4, iA052);
                return;
            case 30:
                iA052 = C0DX.A05(-1743132879);
                C37500Hrv c37500Hrv = (C37500Hrv) this.A00;
                if (c37500Hrv.A03 != null && (accountCandidateModel = (AccountCandidateModel) view.getTag()) != null) {
                    c37500Hrv.A03.BnN(accountCandidateModel);
                }
                i4 = 86316670;
                C0DX.A0B(i4, iA052);
                return;
            case 31:
                iA052 = C0DX.A05(-94851151);
                EditWithAiMediaEditorNux editWithAiMediaEditorNux = (EditWithAiMediaEditorNux) this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C40654JMw c40654JMw = editWithAiMediaEditorNux.A00;
                if (c40654JMw != null) {
                    C42349K4c c42349K4c = c40654JMw.A00;
                    C42349K4c.A0B(c42349K4c);
                    C2J8 c2j8 = (C2J8) c42349K4c.A08.get();
                    FbUserSession fbUserSession2 = c42349K4c.A06;
                    ThreadKey threadKey4 = c42349K4c.A1D.A0B.A05;
                    C24750yX.A0G(fbUserSession2, 0);
                    C2J8.A0K(C2J9.A00(threadKey4), c2j8, AbstractC165647oU.A0W(threadKey4), "imagine_v2_edit_qp");
                }
                editWithAiMediaEditorNux.A0z();
                i4 = 1132823917;
                C0DX.A0B(i4, iA052);
                return;
            case 32:
                iA052 = C0DX.A05(1628408263);
                MessengerAdContextAdItemView messengerAdContextAdItemView = (MessengerAdContextAdItemView) this.A00;
                CallerContext callerContext3 = MessengerAdContextAdItemView.A05;
                RichVideoPlayer richVideoPlayer = messengerAdContextAdItemView.A03;
                boolean zIsPlaying = richVideoPlayer.isPlaying();
                EnumC105054wK enumC105054wK = EnumC105054wK.A2g;
                if (zIsPlaying) {
                    richVideoPlayer.Cgd(enumC105054wK);
                } else {
                    richVideoPlayer.ChJ(enumC105054wK);
                }
                i4 = 154757583;
                C0DX.A0B(i4, iA052);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                iA052 = C0DX.A05(226434985);
                PlatformGenericAttachmentItemView platformGenericAttachmentItemView = (PlatformGenericAttachmentItemView) this.A00;
                CallerContext callerContext4 = PlatformGenericAttachmentItemView.A0F;
                PlatformGenericAttachmentItem platformGenericAttachmentItem = platformGenericAttachmentItemView.A01;
                if (platformGenericAttachmentItem == null) {
                    th = AnonymousClass001.A0O();
                    i5 = -1030190829;
                    C0DX.A0B(i5, iA052);
                    throw th;
                }
                CallToAction callToAction = platformGenericAttachmentItem.A05;
                if (callToAction != null) {
                    platformGenericAttachmentItemView.A0G(new C209359xQ(C6ZO.A09.A00(EnumC32459FLb.A0N, callToAction, platformGenericAttachmentItem.A0A), null, "xma_action_cta_clicked"));
                }
                i4 = -2116582887;
                C0DX.A0B(i4, iA052);
                return;
            case 34:
                C38847Ib6 c38847Ib6 = (C38847Ib6) this.A00;
                PlatformMediaAttachmentItem platformMediaAttachmentItem = c38847Ib6.A03;
                String string2 = (platformMediaAttachmentItem == null || (uri = platformMediaAttachmentItem.A01) == null) ? "" : uri.toString();
                PlatformMediaAttachmentItem platformMediaAttachmentItem2 = c38847Ib6.A03;
                if (platformMediaAttachmentItem2 != null) {
                    f = platformMediaAttachmentItem2.A00;
                    if (f == 0.0f) {
                        f = 1.91f;
                    }
                }
                PlatformPhotoFullScreenFragment platformPhotoFullScreenFragment = new PlatformPhotoFullScreenFragment();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("image_uri", string2);
                bundleA0G.putFloat("aspect_ratio", f);
                platformPhotoFullScreenFragment.setArguments(bundleA0G);
                FragmentActivity fragmentActivity = (FragmentActivity) AnonymousClass039.A00(c38847Ib6.getContext(), FragmentActivity.class);
                if (fragmentActivity == null || (c0x0BH4 = fragmentActivity.BH4()) == null) {
                    return;
                }
                platformPhotoFullScreenFragment.A0x(c0x0BH4, "platformPhotoFullScreenFragment");
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                iA052 = C0DX.A05(-1123758071);
                IY9 iy9 = (IY9) this.A00;
                CallerContext callerContext5 = IY9.A0Z;
                if (!TextUtils.isEmpty(iy9.A0R)) {
                    String str7 = iy9.A0R;
                    if (!TextUtils.isEmpty(str7) && iy9.A07 != null) {
                        C0Js c0Js = iy9.A05;
                        Preconditions.checkNotNull(c0Js);
                        long jNow = c0Js.now();
                        IY9.A05(iy9, C0RG.A01);
                        C5LB c5lb = iy9.A0D;
                        Preconditions.checkNotNull(c5lb);
                        c5lb.A08(new C188778v3(new KJH(iy9, 1, jNow), 0), EnumC39724Itt.ITEM_PAGINATION, new CallableC43210Kas(str7, iy9, 3));
                    }
                }
                i4 = 45785364;
                C0DX.A0B(i4, iA052);
                return;
            case 36:
                iA052 = C0DX.A05(-94620387);
                IY8 iy8 = (IY8) this.A00;
                CallerContext callerContext6 = IY8.A0c;
                if (view != iy8.A0L || (shipment = iy8.A0F) == null || shipment.A03 == null) {
                    if (view == iy8.A0M && iy8.A0E != null) {
                        C40898JXb c40898JXb = iy8.A0G;
                        Preconditions.checkNotNull(c40898JXb);
                        Preconditions.checkNotNull(iy8.A08);
                        String str8 = iy8.A0E.A0H;
                        Preconditions.checkNotNull(str8);
                        C37653HuS c37653HuSA00 = C37653HuS.A00(c40898JXb.A00);
                        C2R7 c2r7 = new C2R7("did_tap_view_receipt_button");
                        c2r7.A0E("pigeon_reserved_keyword_module", "messenger_commerce");
                        c2r7.A0E("receipt_id", str8);
                        c37653HuSA00.A03(c2r7);
                        intentA02 = IY9.A02(iy8.getContext(), iy8.A0E.A0E);
                        c10eA06 = AbstractC36435HSq.A10(iy8.A0b).A06();
                    }
                    i4 = 1028074992;
                    C0DX.A0B(i4, iA052);
                    return;
                }
                C40898JXb c40898JXb2 = iy8.A0G;
                Preconditions.checkNotNull(c40898JXb2);
                Preconditions.checkNotNull(iy8.A08);
                String str9 = iy8.A0F.A0E;
                Preconditions.checkNotNull(str9);
                C37653HuS c37653HuSA002 = C37653HuS.A00(c40898JXb2.A00);
                C2R7 c2r72 = new C2R7("did_tap_change_shipping_button");
                c2r72.A0E("pigeon_reserved_keyword_module", "messenger_commerce");
                c2r72.A0E("shipment_id", str9);
                c37653HuSA002.A03(c2r72);
                intentA02 = AbstractC93734aB.A0D(iy8.A0F.A03);
                c10eA06 = AbstractC36435HSq.A10(iy8.A0b).A02();
                c10eA06.A0B(iy8.getContext(), intentA02);
                i4 = 1028074992;
                C0DX.A0B(i4, iA052);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                iA052 = C0DX.A05(-1487727684);
                ((BusinessActivity) this.A00).onBackPressed();
                i4 = -803141397;
                C0DX.A0B(i4, iA052);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                iA05 = C0DX.A05(1223281511);
                if (!(view.getTag() instanceof CallToAction)) {
                    illegalStateExceptionA0k = C18N.A0k();
                    i = -67343628;
                    C0DX.A0B(i, iA05);
                    throw illegalStateExceptionA0k;
                }
                Object tag = view.getTag();
                C24750yX.A0K(tag, "null cannot be cast to non-null type com.facebook.messaging.business.common.calltoaction.model.CallToAction");
                CallToAction callToAction2 = (CallToAction) tag;
                CallToActionContainerView callToActionContainerView = (CallToActionContainerView) this.A00;
                C6ZP c6zp = C6ZO.A09;
                String str10 = callToActionContainerView.A04;
                if (str10 == null) {
                    str = "targetId";
                } else {
                    EnumC32459FLb enumC32459FLb = callToActionContainerView.A02;
                    if (enumC32459FLb != null) {
                        callToActionContainerView.A0G(new C209359xQ(c6zp.A01(callToAction2, str10, enumC32459FLb.dbValue, callToActionContainerView.A03), new ABO(view, callToAction2), "xma_action_cta_clicked"));
                        i2 = 789018625;
                        C0DX.A0B(i2, iA05);
                        return;
                    }
                    str = "clickSource";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                iA05 = C0DX.A05(-1669235996);
                ((C09Z) this.A00).A10();
                i2 = 296475460;
                C0DX.A0B(i2, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                iA05 = C0DX.A05(332748284);
                C39241IkE c39241IkE = (C39241IkE) this.A00;
                C39241IkE.A00(c39241IkE.A00, c39241IkE, c39241IkE.A06, c39241IkE.A03.A0G);
                i2 = 233858409;
                C0DX.A0B(i2, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                iA05 = C0DX.A05(610287894);
                C39241IkE c39241IkE2 = (C39241IkE) this.A00;
                CallerContext callerContext7 = C39241IkE.A08;
                C40719JPm c40719JPm = c39241IkE2.A05;
                if (c40719JPm != null && (jls = c40719JPm.A01.A01) != null) {
                    int i8 = c40719JPm.A00;
                    InboxAdsMediaViewerGalleryFragment inboxAdsMediaViewerGalleryFragment = jls.A00;
                    CallerContext callerContext8 = InboxAdsMediaViewerGalleryFragment.A06;
                    J7Z j7z = inboxAdsMediaViewerGalleryFragment.A02;
                    FbUserSession fbUserSession3 = inboxAdsMediaViewerGalleryFragment.A00;
                    AnonymousClass066.A00(fbUserSession3);
                    InboxAdsData inboxAdsData = inboxAdsMediaViewerGalleryFragment.A01;
                    C0X0 c0x0 = inboxAdsMediaViewerGalleryFragment.mFragmentManager;
                    C65D c65d = C65D.A04;
                    C65K c65k = C65K.A05;
                    inboxAdsMediaViewerGalleryFragment.getContext();
                    AbstractC93754aD.A1K(fbUserSession3, inboxAdsData);
                    j7z.A00(c0x0, fbUserSession3, inboxAdsData, c65d, c65k, null, i8);
                }
                i2 = 1468305273;
                C0DX.A0B(i2, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                iA05 = C0DX.A05(-1857408105);
                AbstractC36482HUz abstractC36482HUz = (AbstractC36482HUz) this.A00;
                if (abstractC36482HUz.A06 != null) {
                    abstractC36482HUz.A06.A0A(new C6JU(EnumC105054wK.A2g, -1));
                    C39134Ih6.A00(EnumC39801Iv8.A05, abstractC36482HUz.A06);
                }
                i2 = 1680780281;
                C0DX.A0B(i2, iA05);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                iA05 = C0DX.A05(-1051159226);
                C6IC c6ic2 = ((AbstractC36482HUz) this.A00).A06;
                if (c6ic2 != null) {
                    AbstractC36448HTg.A02(EnumC105054wK.A2g, c6ic2);
                }
                i2 = -1763071127;
                C0DX.A0B(i2, iA05);
                return;
            case 44:
                iA05 = C0DX.A05(-1263790863);
                C39155IhW c39155IhW = (C39155IhW) this.A00;
                AbstractC93744aC.A17(c39155IhW.getContext());
                boolean z3 = !C39155IhW.A01(c39155IhW);
                C6IT c6it = new C6IT(EnumC105054wK.A2g, z3);
                C6IC c6ic3 = ((AbstractC36482HUz) c39155IhW).A06;
                if (c6ic3 != null) {
                    c6ic3.A0A(c6it);
                }
                C39155IhW.A00(c39155IhW, z3);
                i2 = 667728762;
                C0DX.A0B(i2, iA05);
                return;
            case 45:
                iA05 = C0DX.A05(-1618167796);
                Intent intentA0D = AbstractC93734aB.A0D(AbstractC93734aB.A0H("https://www.facebook.com/help/messenger-app/470448236874492?ref=learn_more"));
                KFW kfw = (KFW) this.A00;
                AbstractC10200Or.A0B((Context) kfw.A01, intentA0D);
                ((LC1) kfw.A02).A00();
                SuggestedReplyDisclosureBanner suggestedReplyDisclosureBanner = (SuggestedReplyDisclosureBanner) kfw.A00;
                JXV jxv = (JXV) suggestedReplyDisclosureBanner.A04.get();
                FbUserSession fbUserSession4 = suggestedReplyDisclosureBanner.A01;
                C62112rg c62112rgA0A2 = C18O.A0A(jxv.A01(), "biim_smart_suggestions_suggestion_disclaimer_click");
                if (c62112rgA0A2.isSampled()) {
                    AbstractC36436HSr.A1I(c62112rgA0A2);
                    AbstractC36439HSu.A1H(new C37695Hv8(), c62112rgA0A2, fbUserSession4);
                    JXV.A00(c62112rgA0A2, jxv);
                }
                i2 = 610057610;
                C0DX.A0B(i2, iA05);
                return;
            case 46:
                iA05 = C0DX.A05(-1802060818);
                KFW kfw2 = (KFW) this.A00;
                ((LC1) kfw2.A02).A00();
                SuggestedReplyDisclosureBanner suggestedReplyDisclosureBanner2 = (SuggestedReplyDisclosureBanner) kfw2.A00;
                JXV jxv2 = (JXV) suggestedReplyDisclosureBanner2.A04.get();
                FbUserSession fbUserSession5 = suggestedReplyDisclosureBanner2.A01;
                C62112rg c62112rgA0A3 = C18O.A0A(jxv2.A01(), "biim_smart_suggestions_suggestion_disclaimer_dismiss");
                if (c62112rgA0A3.isSampled()) {
                    AbstractC36436HSr.A1I(c62112rgA0A3);
                    AbstractC36439HSu.A1H(new C37696Hv9(), c62112rgA0A3, fbUserSession5);
                    JXV.A00(c62112rgA0A3, jxv2);
                }
                i2 = 1063296403;
                C0DX.A0B(i2, iA05);
                return;
            case 47:
                iA05 = C0DX.A05(-1961178438);
                FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) this.A00;
                fbFragmentActivity.setResult(0);
                fbFragmentActivity.finish();
                i2 = 926219509;
                C0DX.A0B(i2, iA05);
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                iA05 = C0DX.A05(1114217791);
                CropImage cropImage = (CropImage) this.A00;
                C41783JnT c41783JnT = cropImage.A09;
                if (c41783JnT != null && !cropImage.A0D) {
                    cropImage.A0D = true;
                    int i9 = cropImage.A02;
                    if (i9 == 0 || (i3 = cropImage.A03) == 0 || cropImage.A0E) {
                        Rect rectA02 = c41783JnT.A02();
                        int iWidth = rectA02.width();
                        int iHeight = rectA02.height();
                        bitmapCreateBitmap = Bitmap.createBitmap(iWidth, iHeight, Bitmap.Config.RGB_565);
                        AbstractC36435HSq.A0S(bitmapCreateBitmap).drawBitmap(cropImage.A06, rectA02, new Rect(0, 0, iWidth, iHeight), (Paint) null);
                        cropImage.A08.setImageBitmap(null);
                        cropImage.A06.recycle();
                        if (cropImage.A02 != 0 && cropImage.A03 != 0 && cropImage.A0E) {
                            Matrix matrixA0T = AbstractC36435HSq.A0T();
                            int i10 = cropImage.A02;
                            int i11 = cropImage.A03;
                            bitmapCreateBitmap.getWidth();
                            bitmapCreateBitmap.getHeight();
                            float width = bitmapCreateBitmap.getWidth();
                            float height = bitmapCreateBitmap.getHeight();
                            float f2 = i10;
                            float f3 = i11;
                            float f4 = width / height > f2 / f3 ? f3 / height : f2 / width;
                            if (f4 < 0.9f || f4 > 1.0f) {
                                matrixA0T.setScale(f4, f4);
                                int width2 = bitmapCreateBitmap.getWidth();
                                int height2 = bitmapCreateBitmap.getHeight();
                                AbstractC11090Sv.A00(bitmapCreateBitmap);
                                bitmapCreateBitmap2 = Bitmap.createBitmap(bitmapCreateBitmap, 0, 0, width2, height2, matrixA0T, true);
                            } else {
                                bitmapCreateBitmap2 = bitmapCreateBitmap;
                            }
                            if (bitmapCreateBitmap2 != bitmapCreateBitmap) {
                                bitmapCreateBitmap.recycle();
                            }
                            int iA0F = AbstractC36435HSq.A0F(bitmapCreateBitmap2.getWidth(), i10, 0);
                            int iA0F2 = AbstractC36435HSq.A0F(bitmapCreateBitmap2.getHeight(), i11, 0) / 2;
                            AbstractC11090Sv.A00(bitmapCreateBitmap2);
                            bitmapCreateBitmap = Bitmap.createBitmap(bitmapCreateBitmap2, iA0F / 2, iA0F2, i10, i11);
                            if (bitmapCreateBitmap != bitmapCreateBitmap2) {
                                bitmapCreateBitmap2.recycle();
                            }
                        }
                    } else {
                        bitmapCreateBitmap = Bitmap.createBitmap(i9, i3, Bitmap.Config.RGB_565);
                        Canvas canvasA0S = AbstractC36435HSq.A0S(bitmapCreateBitmap);
                        Rect rectA022 = cropImage.A09.A02();
                        Rect rect2 = new Rect(0, 0, cropImage.A02, cropImage.A03);
                        int iWidth2 = (rectA022.width() - rect2.width()) / 2;
                        int iHeight2 = (rectA022.height() - rect2.height()) / 2;
                        rectA022.inset(Math.max(0, iWidth2), Math.max(0, iHeight2));
                        rect2.inset(Math.max(0, -iWidth2), Math.max(0, -iHeight2));
                        canvasA0S.drawBitmap(cropImage.A06, rectA022, rect2, (Paint) null);
                        cropImage.A08.setImageBitmap(null);
                        cropImage.A06.recycle();
                    }
                    cropImage.A08.setImageBitmap(bitmapCreateBitmap);
                    cropImage.A08.A04.clear();
                    Bundle bundleA0B = AbstractC22356AkH.A0B(cropImage);
                    if (bundleA0B == null || (bundleA0B.getParcelable("data") == null && !bundleA0B.getBoolean("return-data"))) {
                        C42002Jta.A02(cropImage.A0H, cropImage, new KUS(bitmapCreateBitmap, cropImage), ECG.A0v(cropImage, 2132023697));
                    } else {
                        Bundle bundleA0G2 = C18N.A0G();
                        bundleA0G2.putParcelable("data", bitmapCreateBitmap);
                        cropImage.setResult(-1, new Intent().setAction("inline-data").putExtras(bundleA0G2));
                        cropImage.finish();
                    }
                }
                i2 = 999105695;
                C0DX.A0B(i2, iA05);
                return;
            case 49:
                iA05 = C0DX.A05(-1609382186);
                C37606Htf c37606Htf = (C37606Htf) this.A00;
                List list = C44C.A0J;
                C40609JLa c40609JLa = c37606Htf.A04;
                if (c40609JLa != null && c37606Htf.A05 != null) {
                    C24750yX.A0F(c40609JLa);
                    C42527KAz c42527KAz = c37606Htf.A05;
                    if (c42527KAz == null) {
                        illegalStateExceptionA0k = AnonymousClass001.A0O();
                        i = -2028616591;
                        C0DX.A0B(i, iA05);
                        throw illegalStateExceptionA0k;
                    }
                    C37508Hs3 c37508Hs3 = c40609JLa.A00;
                    JLZ jlz = c37508Hs3.A02;
                    if (jlz != null) {
                        int iIndexOf = c37508Hs3.A04.indexOf(c42527KAz);
                        J54 j54 = jlz.A00.A04;
                        if (j54 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        C180208df c180208df = ((C136696ax) j54.A03).A00.A0I;
                        ThreadKey threadKey5 = c180208df != null ? c180208df.A01 : null;
                        AbstractC62122ri abstractC62122riA00 = C41571Jjn.A00(j54.A02, "messenger_built_in_composer_shortcut_click");
                        if (abstractC62122riA00 != null) {
                            abstractC62122riA00.A09("shortcut_id", c42527KAz.A00.A06);
                            abstractC62122riA00.A07("position", iIndexOf);
                            abstractC62122riA00.A09("thread_id", threadKey5 != null ? AbstractC165617oR.A0j(threadKey5).toString() : null);
                            abstractC62122riA00.A03();
                        }
                        j54.A01.Bui(c42527KAz.A00);
                    }
                }
                i2 = 203162020;
                C0DX.A0B(i2, iA05);
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                iA05 = C0DX.A05(-1957319175);
                Object tag2 = view.getTag();
                if (tag2 instanceof AbstractC40273J7s) {
                    AbstractC40273J7s abstractC40273J7s = (AbstractC40273J7s) tag2;
                    C40611JLc c40611JLc = ((C37509Hs4) this.A00).A06;
                    if (c40611JLc != null) {
                        C137606cY.A06(abstractC40273J7s, c40611JLc.A00.A00);
                    }
                }
                i2 = -2023960737;
                C0DX.A0B(i2, iA05);
                return;
            case 51:
                iA052 = C0DX.A05(-1081510598);
                C37807Hxp c37807Hxp = (C37807Hxp) this.A00;
                PopupWindow popupWindow = c37807Hxp.A02;
                if (popupWindow != null && !popupWindow.isShowing()) {
                    C37807Hxp.A02(c37807Hxp);
                } else if (c37807Hxp.A0F != null || c37807Hxp.A0E != null) {
                    C0M4 c0m46 = c37807Hxp.A09;
                    AudioManager audioManager = ((J22) c0m46.get()).A00.A00;
                    if (!audioManager.isStreamMute(3)) {
                        boolean z4 = audioManager.getStreamVolume(3) == 0;
                        AudioManager audioManager2 = ((J22) c0m46.get()).A00.A00;
                        if (z4) {
                            audioManager2.adjustStreamVolume(3, 100, 0);
                            if (audioManager2.getStreamVolume(3) == 0) {
                                audioManager2.setStreamVolume(3, 1, 0);
                            }
                        } else {
                            audioManager2.adjustStreamVolume(3, -100, 0);
                        }
                        C37807Hxp.A03(c37807Hxp);
                        ((C118295hQ) c37807Hxp.A07.get()).A04(c37807Hxp.A04, "mute");
                    }
                    C0DX.A0B(i4, iA052);
                    return;
                }
                c37807Hxp.A0C.A00();
                C37807Hxp.A04(c37807Hxp);
                i4 = -102132519;
                C0DX.A0B(i4, iA052);
                return;
            case 52:
                iA05 = C0DX.A05(441711350);
                C39224Ijo c39224Ijo = (C39224Ijo) this.A00;
                if (AbstractC879047q.A01(c39224Ijo.getContext(), true)) {
                    C39224Ijo.A01(c39224Ijo);
                }
                i2 = -979216536;
                C0DX.A0B(i2, iA05);
                return;
            case 53:
                iA05 = C0DX.A05(884047494);
                C40614JLf c40614JLf = ((C37522HsH) this.A00).A03;
                if (c40614JLf != null) {
                    C37522HsH c37522HsH = c40614JLf.A00.A01;
                    c37522HsH.A04 = null;
                    c37522HsH.A07();
                }
                i2 = -1033732565;
                C0DX.A0B(i2, iA05);
                return;
            case 54:
                iA052 = C0DX.A05(2141889143);
                i4 = -1253228625;
                C0DX.A0B(i4, iA052);
                return;
            case 55:
                iA05 = C0DX.A05(459832672);
                AbstractC39182Ii6 abstractC39182Ii6 = (AbstractC39182Ii6) this.A00;
                InterfaceC44273Ktu interfaceC44273Ktu = abstractC39182Ii6.A05;
                if (interfaceC44273Ktu != null) {
                    interfaceC44273Ktu.D4n(48);
                }
                abstractC39182Ii6.A0e(abstractC39182Ii6.A0g());
                AbstractC36439HSu.A19(abstractC39182Ii6);
                AbstractC39182Ii6.A04(abstractC39182Ii6.A04, abstractC39182Ii6);
                AbstractC22357AkI.A1P(view);
                C42531KBd c42531KBd = new C42531KBd();
                c42531KBd.A00 = AbstractC93734aB.A1C(view);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                abstractC39182Ii6.A0b(c42531KBd, false);
                i2 = 233559416;
                C0DX.A0B(i2, iA05);
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                iA05 = C0DX.A05(-1045785922);
                ExpandableBottomSheetDialogFragment expandableBottomSheetDialogFragment = (ExpandableBottomSheetDialogFragment) this.A00;
                boolean z5 = expandableBottomSheetDialogFragment instanceof MediaTrayDialogFragment;
                ExpandableBottomSheetDialogFragment expandableBottomSheetDialogFragment2 = expandableBottomSheetDialogFragment;
                if (z5) {
                    MediaTrayDialogFragment mediaTrayDialogFragment = (MediaTrayDialogFragment) expandableBottomSheetDialogFragment;
                    SwipeableMediaTrayContainerView swipeableMediaTrayContainerView = mediaTrayDialogFragment.A01;
                    expandableBottomSheetDialogFragment2 = mediaTrayDialogFragment;
                    if (swipeableMediaTrayContainerView == null) {
                        expandableBottomSheetDialogFragment2.A0z();
                        i2 = 1646597260;
                    } else {
                        FbUserSession fbUserSession6 = mediaTrayDialogFragment.A00;
                        if (fbUserSession6 == null) {
                            C18N.A1A();
                            throw C0RU.createAndThrow();
                        }
                        expandableBottomSheetDialogFragment2 = mediaTrayDialogFragment;
                        if (!swipeableMediaTrayContainerView.A0Z(fbUserSession6)) {
                        }
                        i2 = 1646597260;
                    }
                }
                C0DX.A0B(i2, iA05);
                return;
            case 57:
                iA05 = C0DX.A05(482870671);
                ((SearchView) this.A00).onSearchClicked();
                i2 = -1388012263;
                C0DX.A0B(i2, iA05);
                return;
            case 58:
                iA05 = C0DX.A05(27731941);
                ((FbFragmentActivity) this.A00).finish();
                i2 = -1068812702;
                C0DX.A0B(i2, iA05);
                return;
            case 59:
                iA052 = C0DX.A05(-1557167098);
                C37786HxS c37786HxS = (C37786HxS) this.A00;
                String strA0j = AbstractC93744aC.A0j();
                JNP jnp = c37786HxS.A0A;
                if (jnp != null) {
                    C158757cV c158757cV = jnp.A00;
                    if (C18N.A1X(C1CO.A08(), 36324909245487110L)) {
                        C158757cV.A00(c158757cV, strA0j, C5QV.A0H.toString());
                    }
                }
                C37744Hvw c37744Hvw = c37786HxS.A05;
                if (c37744Hvw != null) {
                    c37744Hvw.A0L(strA0j);
                    i4 = 248982901;
                    C0DX.A0B(i4, iA052);
                    return;
                }
                str = "locationSharingPresenter";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 60:
                iA052 = C0DX.A05(964725441);
                C37786HxS c37786HxS2 = (C37786HxS) this.A00;
                String strA0j2 = AbstractC93744aC.A0j();
                JNP jnp2 = c37786HxS2.A0A;
                if (jnp2 != null) {
                    C158757cV c158757cV2 = jnp2.A00;
                    if (C18N.A1X(C1CO.A08(), 36324909245487110L)) {
                        C158757cV.A00(c158757cV2, strA0j2, C5QV.A0I.toString());
                    }
                }
                C37744Hvw c37744Hvw2 = c37786HxS2.A05;
                if (c37744Hvw2 != null) {
                    C37744Hvw.A03(c37744Hvw2, strA0j2, true);
                    i4 = 686948042;
                    C0DX.A0B(i4, iA052);
                    return;
                }
                str = "locationSharingPresenter";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 61:
                iA052 = C0DX.A05(-1604711534);
                C37786HxS c37786HxS3 = (C37786HxS) this.A00;
                String strA0j3 = AbstractC93744aC.A0j();
                JNP jnp3 = c37786HxS3.A0A;
                if (jnp3 != null) {
                    C158757cV.A00(jnp3.A00, strA0j3, C5QV.A0G.toString());
                }
                C37744Hvw c37744Hvw3 = c37786HxS3.A05;
                if (c37744Hvw3 != null) {
                    c37744Hvw3.A0J(strA0j3);
                    i4 = -1752187065;
                    C0DX.A0B(i4, iA052);
                    return;
                }
                str = "locationSharingPresenter";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 62:
                iA05 = C0DX.A05(512020965);
                C42523KAv c42523KAv = (C42523KAv) this.A00;
                c42523KAv.A0G = true;
                C37744Hvw c37744Hvw4 = c42523KAv.A0B.A00.A05;
                if (c37744Hvw4 != null) {
                    ((AbstractC37739Hvr) ((AbstractC37745Hvx) c37744Hvw4).A00).A08();
                    AbstractC37745Hvx.A07(c37744Hvw4, null, "MAP_CENTERED");
                    i2 = -1637155450;
                    C0DX.A0B(i2, iA05);
                    return;
                }
                str = "locationSharingPresenter";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                iA052 = C0DX.A05(1055732747);
                ReqContext reqContextA04 = C03H.A04(C37785HxR.__redex_internal_original_name, ReqContextTypeResolver.resolveName("ui_components"));
                try {
                    ((C37785HxR) this.A00).A06.A0L(null);
                    if (reqContextA04 != null) {
                        reqContextA04.close();
                    }
                    i4 = -1934268567;
                    C0DX.A0B(i4, iA052);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    if (reqContextA04 != null) {
                        try {
                            reqContextA04.close();
                        } catch (Throwable th3) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th3);
                        }
                    }
                    i5 = 435916153;
                    break;
                }
            case 64:
                iA05 = C0DX.A05(2136773114);
                ((C37785HxR) this.A00).A06.A0J(null);
                i2 = 466775306;
                C0DX.A0B(i2, iA05);
                return;
            case 65:
                iA05 = C0DX.A05(-1000738161);
                C37744Hvw.A03(((C37785HxR) this.A00).A06, null, true);
                i2 = 913211019;
                C0DX.A0B(i2, iA05);
                return;
            case 66:
                iA05 = C0DX.A05(2116351954);
                C42524KAw c42524KAw = (C42524KAw) this.A00;
                c42524KAw.A0Q = true;
                C37744Hvw c37744Hvw5 = c42524KAw.A0I.A00.A06;
                ((AbstractC37739Hvr) ((AbstractC37745Hvx) c37744Hvw5).A00).A08();
                AbstractC37745Hvx.A07(c37744Hvw5, null, "MAP_CENTERED");
                i2 = 472793520;
                C0DX.A0B(i2, iA05);
                return;
            case 67:
                iA05 = C0DX.A05(-1908255079);
                C37744Hvw c37744Hvw6 = ((C42524KAw) this.A00).A0I.A00.A06;
                if (((AbstractC40147J2l) c37744Hvw6).A01) {
                    AbstractC37745Hvx.A07(c37744Hvw6, null, "SHARER_UNSELECTED");
                }
                i2 = -883707822;
                C0DX.A0B(i2, iA05);
                return;
            case 68:
                iA05 = C0DX.A05(-491923292);
                LocationSharingNuxFragment locationSharingNuxFragment = (LocationSharingNuxFragment) this.A00;
                C40725JPu c40725JPu = locationSharingNuxFragment.A00;
                if (c40725JPu != null && (interfaceC44599KzJ = c40725JPu.A01.A03) != null) {
                    interfaceC44599KzJ.AOh(null, C0RG.A0J);
                }
                locationSharingNuxFragment.A10();
                i2 = -500878150;
                C0DX.A0B(i2, iA05);
                return;
            case 69:
                iA05 = C0DX.A05(1691827575);
                LocationSharingNuxFragment locationSharingNuxFragment2 = (LocationSharingNuxFragment) this.A00;
                C40725JPu c40725JPu2 = locationSharingNuxFragment2.A00;
                if (c40725JPu2 != null) {
                    C37744Hvw c37744Hvw7 = c40725JPu2.A00;
                    c37744Hvw7.A0F.D1r(new C42329K3i(c37744Hvw7, c37744Hvw7, 0));
                }
                locationSharingNuxFragment2.A10();
                i2 = 884728870;
                C0DX.A0B(i2, iA05);
                return;
            case 70:
                iA05 = C0DX.A05(396619261);
                ((C09Z) this.A00).A0z();
                i2 = 1163272309;
                C0DX.A0B(i2, iA05);
                return;
            case 71:
                iA05 = C0DX.A05(494817229);
                JWQ jwq = ((JRY) this.A00).A00;
                if (jwq != null && (dialogC39082Ift = jwq.A01) != null) {
                    dialogC39082Ift.dismiss();
                }
                i2 = 1763896466;
                C0DX.A0B(i2, iA05);
                return;
            case 72:
                iA05 = C0DX.A05(-62940639);
                JWQ jwq2 = ((JRZ) this.A00).A00;
                if (jwq2 != null && (dialogC39082Ift2 = jwq2.A01) != null) {
                    dialogC39082Ift2.dismiss();
                }
                i2 = 1875687665;
                C0DX.A0B(i2, iA05);
                return;
            case 73:
                C41999JtV.A03((C41999JtV) this.A00, null);
                return;
            case 74:
                C41999JtV c41999JtV = (C41999JtV) this.A00;
                JXS jxs = c41999JtV.A0S;
                if (jxs == null || (c37520HsF = jxs.A0G) == null) {
                    z2 = false;
                } else {
                    z2 = true;
                    if (!c37520HsF.A0F.A08) {
                    }
                }
                boolean z6 = !z2;
                Boolean boolValueOf = Boolean.valueOf(z6);
                if (jxs != null) {
                    C147906v1 c147906v1 = new C147906v1(jxs.A0A);
                    c147906v1.A0A = z6;
                    MediaPickerEnvironment mediaPickerEnvironment = new MediaPickerEnvironment(c147906v1);
                    jxs.A0A = mediaPickerEnvironment;
                    C40296J8r c40296J8rA00 = JXS.A00(mediaPickerEnvironment, !mediaPickerEnvironment.A0E, false);
                    C37520HsF c37520HsF2 = jxs.A0G;
                    if (c37520HsF2 != null) {
                        c37520HsF2.A0J(c40296J8rA00);
                    }
                }
                FbImageButton fbImageButton = c41999JtV.A0W;
                if (fbImageButton != null) {
                    fbImageButton.setSelected(z6);
                }
                FbImageButton fbImageButton2 = c41999JtV.A0W;
                if (fbImageButton2 != null) {
                    C45761zk c45761zkA0q = AbstractC36435HSq.A0q(c41999JtV.A0E);
                    EnumC34131dQ enumC34131dQ = z6 ? EnumC34131dQ.A4G : EnumC34131dQ.A4I;
                    MigColorScheme migColorScheme = c41999JtV.A0V;
                    AbstractC36436HSr.A1H(fbImageButton2, enumC34131dQ, c45761zkA0q, z6 ? migColorScheme.BOc() : migColorScheme.BOb());
                }
                InterfaceC44615KzZ interfaceC44615KzZ = c41999JtV.A0R;
                if (interfaceC44615KzZ != null) {
                    interfaceC44615KzZ.CEO(boolValueOf);
                    return;
                }
                return;
            case 75:
                iA05 = C0DX.A05(851918285);
                C41999JtV.A03((C41999JtV) this.A00, null);
                i2 = -1670986097;
                C0DX.A0B(i2, iA05);
                return;
            case 76:
                iA05 = C0DX.A05(28603736);
                K4Y k4y = (K4Y) this.A00;
                CallerContext callerContext9 = K4Y.A0Q;
                if (k4y.A0A != null) {
                    Preconditions.checkNotNull(k4y.A0F);
                    JQ1 jq1 = k4y.A0A;
                    MediaResource mediaResource = k4y.A0F;
                    C40821JTx c40821JTxA00 = K4Y.A00(k4y);
                    HtT htT = jq1.A01;
                    List list2 = C44C.A0J;
                    Preconditions.checkNotNull(htT.A03);
                    if (htT.A03.A0B) {
                        JMA jma = htT.A02;
                        if (jma != null) {
                            C37520HsF c37520HsF3 = jma.A00;
                            List list3 = c37520HsF3.A0K;
                            if (list3.size() < c37520HsF3.A0J.intValue() || list3.contains(mediaResource)) {
                                List list4 = c37520HsF3.A0K;
                                if (list4.contains(mediaResource)) {
                                    list4.remove(mediaResource);
                                    if (list4.isEmpty()) {
                                        if (!c37520HsF3.A0F.A02) {
                                            c37520HsF3.A0B(0, c37520HsF3.getItemCount(), new C41613JkT(false, false, false));
                                        }
                                    }
                                    interfaceC44606KzQ2 = c37520HsF3.A0C;
                                    if (interfaceC44606KzQ2 != null) {
                                        boolean zA1b = AbstractC165607oQ.A1b(list4);
                                        Iterator it = list4.iterator();
                                        while (true) {
                                            if (!it.hasNext()) {
                                                z = false;
                                            } else if (AbstractC93734aB.A0q(it).A0R == C5VO.A0I) {
                                                z = true;
                                            }
                                        }
                                        interfaceC44606KzQ2.CAa(mediaResource, zA1b, AbstractC36437HSs.A1b(z));
                                    }
                                } else {
                                    if (C6HV.A00.A09(c37520HsF3.A0G) && ThreadKey.A0r(c37520HsF3.A0F.A01)) {
                                        int size = list4.size();
                                        C0M4 c0m47 = c37520HsF3.A09;
                                        if (size == C18N.A08(AbstractC36438HSt.A0l(c0m47), 36596673299942876L)) {
                                            C93784aG c93784aG = (C93784aG) c37520HsF3.A08.get();
                                            View view3 = c37520HsF3.A03;
                                            Preconditions.checkNotNull(view3);
                                            C23061AwO c23061AwOA04 = c93784aG.A04(view3.getContext());
                                            c23061AwOA04.A0M(2132033809);
                                            c23061AwOA04.A0J(c37520HsF3.A03.getContext().getString(2132033807, AnonymousClass001.A1Z(C18N.A08(AbstractC36438HSt.A0l(c0m47), 36596673299942876L))));
                                            c23061AwOA04.A0D(DialogInterfaceOnClickListenerC42096JvP.A00(jma, 10), 2132033808);
                                            DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA04.A0L();
                                            c37520HsF3.A04 = dialogInterfaceC37358HogA0L;
                                            JFP.A00(dialogInterfaceC37358HogA0L);
                                        }
                                    }
                                    list4.add(mediaResource);
                                    if (list4.size() == 1) {
                                    }
                                    interfaceC44606KzQ2 = c37520HsF3.A0C;
                                    if (interfaceC44606KzQ2 != null) {
                                    }
                                }
                                C0DX.A0B(i2, iA05);
                                return;
                            }
                            c37520HsF3.A0C(c37520HsF3.A0H.indexOf(mediaResource), new C41613JkT(false, true, false));
                            int i12 = c37520HsF3.A0I.booleanValue() ? 2132025415 : 2132025410;
                            Object[] objArr = {c37520HsF3.A0J};
                            C152387Av c152387Av = new C152387Av();
                            c152387Av.A01 = i12;
                            c152387Av.A04 = objArr;
                            ((C133746Pz) c37520HsF3.A0A.get()).A01(c152387Av);
                        }
                    } else {
                        JMA jma2 = htT.A02;
                        if (jma2 != null && (interfaceC44606KzQ = jma2.A00.A0C) != null) {
                            interfaceC44606KzQ.CUe(c40821JTxA00, mediaResource);
                        }
                    }
                }
                i2 = -1266889736;
                C0DX.A0B(i2, iA05);
                return;
            case 77:
                iA05 = C0DX.A05(83425593);
                J6S j6s = (J6S) this.A00;
                JMC jmc = j6s.A06;
                if (jmc != null) {
                    RecyclerView recyclerView = jmc.A00.A0U().A03;
                    if (recyclerView == null) {
                        str = "recyclerView";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    j6s.A05.Cxj(recyclerView.getHeight());
                    j6s.A05.A02(0);
                }
                i2 = -1169436968;
                C0DX.A0B(i2, iA05);
                return;
            case 78:
                iA05 = C0DX.A05(473542900);
                JMD jmd = ((C41706Jm9) this.A00).A09;
                if (jmd != null && (c40261J7b = (c39195IiqA0U = jmd.A00.A0U()).A0c) != null && (interfaceC44607KzR = c39195IiqA0U.A0Z) != null) {
                    interfaceC44607KzR.CfN(C6HV.A16, c40261J7b.A00());
                }
                i2 = 1157884645;
                C0DX.A0B(i2, iA05);
                return;
            case 79:
                iA05 = C0DX.A05(865459036);
                C41706Jm9 c41706Jm9 = (C41706Jm9) this.A00;
                JMD jmd2 = c41706Jm9.A09;
                if (jmd2 != null) {
                    FbUserSession fbUserSession7 = c41706Jm9.A04;
                    C24750yX.A0G(fbUserSession7, 0);
                    jmd2.A00.A0Z(fbUserSession7);
                }
                i2 = -1723547578;
                C0DX.A0B(i2, iA05);
                return;
            case 80:
                iA05 = C0DX.A05(-1505700565);
                C41706Jm9 c41706Jm92 = (C41706Jm9) this.A00;
                c41706Jm92.A0J = !c41706Jm92.A0J;
                C41706Jm9.A00(c41706Jm92);
                i2 = -256027413;
                C0DX.A0B(i2, iA05);
                return;
            case 81:
                iA05 = C0DX.A05(1510072159);
                C39195Iiq c39195Iiq3 = (C39195Iiq) this.A00;
                InterfaceC44607KzR interfaceC44607KzR4 = c39195Iiq3.A0Z;
                C40261J7b c40261J7b3 = c39195Iiq3.A0c;
                if (interfaceC44607KzR4 != null && c40261J7b3 != null) {
                    interfaceC44607KzR4.CfN(C6HV.A16, c40261J7b3.A00());
                }
                i2 = -1572756139;
                C0DX.A0B(i2, iA05);
                return;
            case 82:
                iA05 = C0DX.A05(190058606);
                C40926JYf c40926JYf = ((C40268J7n) this.A00).A0B;
                if (c40926JYf != null) {
                    c40926JYf.A00();
                }
                i2 = 1987728746;
                C0DX.A0B(i2, iA05);
                return;
            case 83:
                iA05 = C0DX.A05(-1451192558);
                C40926JYf c40926JYf2 = ((C40268J7n) this.A00).A0B;
                if (c40926JYf2 != null) {
                    c40926JYf2.A01();
                }
                i2 = -702669749;
                C0DX.A0B(i2, iA05);
                return;
            case 84:
                iA05 = C0DX.A05(-1570194388);
                C40926JYf c40926JYf3 = ((C40268J7n) this.A00).A0B;
                if (c40926JYf3 != null) {
                    c40926JYf3.A02();
                }
                i2 = 1756485787;
                C0DX.A0B(i2, iA05);
                return;
            case 85:
                iA05 = C0DX.A05(361496215);
                C37590HtO c37590HtO = (C37590HtO) this.A00;
                List list5 = C44C.A0J;
                JMF jmf = c37590HtO.A02;
                if (jmf != null && (jq4 = jmf.A00.A0F) != null && (c40261J7b2 = (c39195Iiq = jq4.A01).A0c) != null && (interfaceC44607KzR2 = c39195Iiq.A0Z) != null) {
                    interfaceC44607KzR2.CfN(C6HV.A16, c40261J7b2.A00());
                }
                i2 = 2121246152;
                C0DX.A0B(i2, iA05);
                return;
            case 86:
                iA05 = C0DX.A05(790165478);
                C37591HtP c37591HtP = (C37591HtP) this.A00;
                List list6 = C44C.A0J;
                JMG jmg = c37591HtP.A03;
                if (jmg != null && (jq42 = jmg.A00.A0F) != null && (threadKey = (c39195Iiq2 = jq42.A01).A0d) != null && (interfaceC44607KzR3 = c39195Iiq2.A0Z) != null) {
                    if (c39195Iiq2.A0f == null) {
                        str = "colorScheme";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    interfaceC44607KzR3.C91(threadKey);
                }
                i2 = 1972378055;
                C0DX.A0B(i2, iA05);
                return;
            case 87:
                iA05 = C0DX.A05(-615489450);
                K4X k4x = (K4X) this.A00;
                C2C8 c2c8 = K4X.A0F;
                MediaResource mediaResource2 = k4x.A0B;
                if (mediaResource2 != null && (jq5 = k4x.A0A) != null) {
                    C37594HtS c37594HtS = jq5.A01;
                    List list7 = C44C.A0J;
                    JMH jmh = c37594HtS.A02;
                    if (jmh != null && ((num = (c37524HsJ = jmh.A00).A0I) == C0RG.A00 || num == C0RG.A01)) {
                        C37524HsJ.A00(ECJ.A0A(c37524HsJ.A03), c37524HsJ, mediaResource2);
                    }
                }
                i2 = 204176758;
                C0DX.A0B(i2, iA05);
                return;
            case 88:
                iA05 = C0DX.A05(-402975539);
                ((C09Z) this.A00).A0z();
                i2 = -2121713674;
                C0DX.A0B(i2, iA05);
                return;
            case 89:
                iA05 = C0DX.A05(206677446);
                InterfaceC44555Kyb interfaceC44555Kyb = ((C41971Jsi) this.A00).A0c;
                if (interfaceC44555Kyb != null) {
                    interfaceC44555Kyb.BoM();
                }
                i2 = 1953783777;
                C0DX.A0B(i2, iA05);
                return;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                iA05 = C0DX.A05(-249939500);
                InterfaceC44555Kyb interfaceC44555Kyb2 = ((C41971Jsi) this.A00).A0c;
                if (interfaceC44555Kyb2 != null) {
                    interfaceC44555Kyb2.CP0();
                }
                i2 = 75656104;
                C0DX.A0B(i2, iA05);
                return;
            case 91:
                iA05 = C0DX.A05(-1586665125);
                C39242IkF.A00((C39242IkF) this.A00, true);
                i2 = 1841929905;
                C0DX.A0B(i2, iA05);
                return;
            case 92:
                iA05 = C0DX.A05(-525718705);
                C39144IhK.A03((C39144IhK) this.A00, EnumC105054wK.A2g, !C39144IhK.A07(r3));
                i2 = -1604575838;
                C0DX.A0B(i2, iA05);
                return;
            case 93:
                iA052 = C0DX.A05(-1563133987);
                C54054QnB c54054QnBA00 = C54054QnB.A00();
                C39144IhK c39144IhK = (C39144IhK) this.A00;
                boolean zA08 = C39144IhK.A08(c39144IhK);
                J26 j26 = new J26();
                j26.A00 = zA08;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c54054QnBA00.A05(j26);
                boolean zA082 = C39144IhK.A08(c39144IhK);
                EnumC105054wK enumC105054wK2 = EnumC105054wK.A2g;
                C6IC c6ic4 = ((AbstractC36482HUz) c39144IhK).A06;
                if (zA082) {
                    if (c6ic4 != null) {
                        c6ju = new C6IF(enumC105054wK2);
                        c6ic4.A0A(c6ju);
                        i4 = -1898606321;
                    } else {
                        L6R l6r = ((AbstractC36482HUz) c39144IhK).A07;
                        if (l6r != null) {
                            l6r.Cgd(enumC105054wK2);
                        }
                        i4 = -1898606321;
                    }
                } else if (c6ic4 != null) {
                    c6ju = new C6JU(enumC105054wK2, -1);
                    c6ic4.A0A(c6ju);
                    i4 = -1898606321;
                } else {
                    L6R l6r2 = ((AbstractC36482HUz) c39144IhK).A07;
                    if (l6r2 != null) {
                        l6r2.ChJ(enumC105054wK2);
                    }
                    i4 = -1898606321;
                }
                C0DX.A0B(i4, iA052);
                return;
            case 94:
                iA05 = C0DX.A05(1467350892);
                C39144IhK.A02((C39144IhK) this.A00, 1);
                i2 = -743978889;
                C0DX.A0B(i2, iA05);
                return;
            case 95:
                iA05 = C0DX.A05(574064236);
                C39144IhK.A02((C39144IhK) this.A00, -1);
                i2 = 1641763923;
                C0DX.A0B(i2, iA05);
                return;
            case 96:
                iA05 = C0DX.A05(1407584980);
                C39238IkA c39238IkA = (C39238IkA) this.A00;
                c39238IkA.A05();
                JQ6 jq6 = c39238IkA.A0L;
                if (jq6 != null && (((fbImageView = jq6.A01.A0R) == null || fbImageView.getVisibility() != 0) && (jvp = jq6.A00.A07) != null)) {
                    jvp.A00(true);
                }
                i2 = -290627569;
                C0DX.A0B(i2, iA05);
                return;
            case 97:
                ((IZ8) this.A00).A06.A00();
                return;
            case 98:
                iA052 = C0DX.A05(-1355348295);
                CanvasOverlayCropViewFragment canvasOverlayCropViewFragment = (CanvasOverlayCropViewFragment) this.A00;
                CallerContext callerContext10 = CanvasOverlayCropViewFragment.A0J;
                try {
                    CanvasOverlayCropDraweeView canvasOverlayCropDraweeView = canvasOverlayCropViewFragment.A0B;
                    int i13 = canvasOverlayCropDraweeView.A03;
                    int i14 = canvasOverlayCropDraweeView.A02;
                    AspectRatioOptionsDialog aspectRatioOptionsDialog = new AspectRatioOptionsDialog();
                    Bundle bundleA0G3 = C18N.A0G();
                    bundleA0G3.putInt(Property.ICON_TEXT_FIT_WIDTH, i13);
                    bundleA0G3.putInt(Property.ICON_TEXT_FIT_HEIGHT, i14);
                    aspectRatioOptionsDialog.setArguments(bundleA0G3);
                    aspectRatioOptionsDialog.A00 = new JMY(canvasOverlayCropViewFragment);
                    aspectRatioOptionsDialog.A0x(canvasOverlayCropViewFragment.getChildFragmentManager(), "aspect-ratio-dialog");
                } catch (NullPointerException e) {
                    AbstractC165607oQ.A1D(canvasOverlayCropViewFragment.getContext(), 2132027205, 0);
                    C18N.A0I(canvasOverlayCropViewFragment.A0G).softReport("CanvasOverlayCropViewFragment", AbstractC10760Rg.A1C("Error showing crop options dialog: ", e), e);
                }
                i4 = 1245165742;
                C0DX.A0B(i4, iA052);
                return;
            case 99:
                iA052 = C0DX.A05(-842775337);
                CanvasOverlayCropViewFragment canvasOverlayCropViewFragment2 = (CanvasOverlayCropViewFragment) this.A00;
                CallerContext callerContext11 = CanvasOverlayCropViewFragment.A0J;
                canvasOverlayCropViewFragment2.A03 = null;
                canvasOverlayCropViewFragment2.A05.setVisibility(8);
                canvasOverlayCropViewFragment2.A0C.setVisibility(8);
                int i15 = canvasOverlayCropViewFragment2.A00;
                if (i15 != 0) {
                    if (i15 == 90) {
                        canvasOverlayCropViewFragment2.A00 = 0;
                    } else if (i15 == 180) {
                        canvasOverlayCropViewFragment2.A00 = 90;
                    } else if (i15 == 270) {
                        canvasOverlayCropViewFragment2.A00 = 180;
                    }
                    C0DX.A0B(i4, iA052);
                    return;
                }
                canvasOverlayCropViewFragment2.A00 = 270;
                CanvasOverlayCropDraweeView canvasOverlayCropDraweeView2 = canvasOverlayCropViewFragment2.A0B;
                AnonymousClass066.A00(canvasOverlayCropViewFragment2.A09);
                canvasOverlayCropDraweeView2.A01(canvasOverlayCropViewFragment2.A04, CanvasOverlayCropViewFragment.A0J, canvasOverlayCropViewFragment2.A00);
                i4 = 1167779133;
                C0DX.A0B(i4, iA052);
                return;
            case 100:
                iA05 = C0DX.A05(-1307839832);
                CanvasOverlayCropViewFragment canvasOverlayCropViewFragment3 = (CanvasOverlayCropViewFragment) this.A00;
                CallerContext callerContext12 = CanvasOverlayCropViewFragment.A0J;
                canvasOverlayCropViewFragment3.A03 = null;
                CanvasOverlayCropOverlayView canvasOverlayCropOverlayView = canvasOverlayCropViewFragment3.A0C;
                canvasOverlayCropOverlayView.A0I.setEmpty();
                canvasOverlayCropOverlayView.A04 = 0;
                canvasOverlayCropViewFragment3.A00 = 0;
                canvasOverlayCropViewFragment3.A07.setVisibility(8);
                CanvasOverlayCropDraweeView canvasOverlayCropDraweeView3 = canvasOverlayCropViewFragment3.A0B;
                Uri uri2 = canvasOverlayCropViewFragment3.A04;
                CallerContext callerContext13 = CanvasOverlayCropViewFragment.A0J;
                C24750yX.A0G(callerContext13, 1);
                if (uri2 != null) {
                    AbstractC1286864n.A02(canvasOverlayCropDraweeView3);
                    InterfaceC162197iL interfaceC162197iLA01 = C5LL.A01(uri2, null);
                    C53F c53fA0G = AbstractC22352AkD.A0G(canvasOverlayCropDraweeView3.A04);
                    C37864HzB c37864HzB = canvasOverlayCropDraweeView3.A0A;
                    AbstractC1286864n.A04(canvasOverlayCropDraweeView3, c37864HzB != null ? new AnonymousClass547(c37864HzB) : null, c53fA0G, interfaceC162197iLA01, callerContext13);
                }
                i2 = 1633600505;
                C0DX.A0B(i2, iA05);
                return;
            case 101:
                iA052 = C0DX.A05(1590453718);
                CanvasOverlayCropViewFragment canvasOverlayCropViewFragment4 = (CanvasOverlayCropViewFragment) this.A00;
                CallerContext callerContext14 = CanvasOverlayCropViewFragment.A0J;
                canvasOverlayCropViewFragment4.A0C.setVisibility(8);
                canvasOverlayCropViewFragment4.A06.setVisibility(8);
                canvasOverlayCropViewFragment4.A08.setVisibility(8);
                Rect rect3 = canvasOverlayCropViewFragment4.A0C.A0I;
                Bitmap bitmap = canvasOverlayCropViewFragment4.A02;
                if (bitmap != null && !bitmap.isRecycled() && ((rect = canvasOverlayCropViewFragment4.A03) == null || !rect3.equals(rect) || canvasOverlayCropViewFragment4.A00 != canvasOverlayCropViewFragment4.A01)) {
                    int i16 = rect3.left;
                    Rect rect4 = canvasOverlayCropViewFragment4.A0E;
                    int iA03 = (int) (((i16 - rect4.left) / AbstractC36435HSq.A03(rect4)) * canvasOverlayCropViewFragment4.A02.getWidth());
                    int iHeight3 = (int) (((rect3.top - rect4.top) / rect4.height()) * canvasOverlayCropViewFragment4.A02.getHeight());
                    int iA032 = (int) (((rect3.right - rect4.left) / AbstractC36435HSq.A03(rect4)) * canvasOverlayCropViewFragment4.A02.getWidth());
                    int iHeight4 = (int) (((rect3.bottom - rect4.top) / rect4.height()) * canvasOverlayCropViewFragment4.A02.getHeight());
                    C2D2 c2d2A05 = null;
                    try {
                        try {
                            c2d2A05 = ((C4KU) canvasOverlayCropViewFragment4.A0H.get()).A05(canvasOverlayCropViewFragment4.A02, iA03, iHeight3, iA032 - iA03, iHeight4 - iHeight3);
                            BitmapUtil bitmapUtil = (BitmapUtil) canvasOverlayCropViewFragment4.A0F.get();
                            AnonymousClass066.A00(canvasOverlayCropViewFragment4.A09);
                            C2D2 c2d2A03 = bitmapUtil.A03(AbstractC22353AkE.A0D(c2d2A05));
                            if (canvasOverlayCropViewFragment4.A0A != null) {
                                float width3 = iA03 / canvasOverlayCropViewFragment4.A02.getWidth();
                                float height3 = iHeight3 / canvasOverlayCropViewFragment4.A02.getHeight();
                                float width4 = iA032 / canvasOverlayCropViewFragment4.A02.getWidth();
                                float height4 = iHeight4 / canvasOverlayCropViewFragment4.A02.getHeight();
                                int i17 = canvasOverlayCropViewFragment4.A00;
                                RectF rectFA0b = i17 != 90 ? i17 != 180 ? i17 != 270 ? AbstractC36435HSq.A0b(width3, height3, width4, height4) : AbstractC36435HSq.A0b(1.0f - height4, width3, 1.0f - height3, width4) : AbstractC36435HSq.A0b(1.0f - width4, 1.0f - height4, 1.0f - width3, 1.0f - height3) : AbstractC36435HSq.A0b(height3, 1.0f - width4, height4, 1.0f - width3);
                                if (c2d2A03 != null) {
                                    canvasOverlayCropViewFragment4.A0A.Byz(rect3, rectFA0b, c2d2A03, canvasOverlayCropViewFragment4.A00);
                                }
                            }
                        } catch (RuntimeException e2) {
                            AbstractC165607oQ.A1D(canvasOverlayCropViewFragment4.getContext(), 2132027205, 0);
                            C18N.A0I(canvasOverlayCropViewFragment4.A0G).softReport("CanvasOverlayCropViewFragment", AbstractC10760Rg.A1C("Error creating bitmap when cropping a photo: ", e2), e2);
                        }
                    } finally {
                        C2D2.A04(c2d2A05);
                    }
                }
                canvasOverlayCropViewFragment4.A10();
                i4 = -1603658078;
                C0DX.A0B(i4, iA052);
                return;
            case 102:
                iA052 = C0DX.A05(-166074863);
                IZB izb = (IZB) this.A00;
                EnumSet enumSet = IZB.A05;
                C42016Jtr c42016Jtr = izb.A03.A00;
                c42016Jtr.A09.A05();
                c42016Jtr.A0I.invoke();
                i4 = -892562248;
                C0DX.A0B(i4, iA052);
                return;
            case 103:
                ((IZ9) this.A00).A08.A01();
                return;
            case EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1 /* 104 */:
                CircularArtPickerView circularArtPickerView = (CircularArtPickerView) this.A00;
                if (circularArtPickerView.A0g.A04) {
                    circularArtPickerView.A0U();
                    return;
                }
                return;
            case 105:
                iA052 = C0DX.A05(1743314991);
                JVZ jvz = ((C39193IiO) this.A00).A02;
                if (jvz != null) {
                    jvz.A00();
                }
                i4 = 1337484404;
                C0DX.A0B(i4, iA052);
                return;
            case 106:
                iA052 = C0DX.A05(2012377386);
                AbstractC41979JtA abstractC41979JtA = (AbstractC41979JtA) this.A00;
                C24750yX.A0F(view);
                if (abstractC41979JtA instanceof IZQ) {
                    ((IZQ) abstractC41979JtA).A0B.A00.A09.A06();
                } else if (abstractC41979JtA instanceof C38779IYz) {
                    C42349K4c c42349K4c2 = ((C38779IYz) abstractC41979JtA).A01.A00.A0A;
                    if (c42349K4c2.A1L.A0G.Al3().A01 == EnumC39851Ivw.A0T) {
                        c42349K4c2.A0U();
                    } else {
                        c42349K4c2.A11.A0h();
                    }
                } else if (abstractC41979JtA instanceof IZG) {
                    ((IZG) abstractC41979JtA).A06.A00.A05();
                } else if (abstractC41979JtA instanceof C38778IYy) {
                    C42349K4c c42349K4c3 = ((C38778IYy) abstractC41979JtA).A01.A00.A09.A00;
                    CallerContext callerContext15 = C42349K4c.A1j;
                    Intent intent3 = new Intent(AbstractC76793hO.A00(144));
                    C40974Ja4 c40974Ja4 = (C40974Ja4) c42349K4c3.A0z.get();
                    MontageComposerFragment montageComposerFragment = c42349K4c3.A1D;
                    c40974Ja4.A02(EnumC81693qi.A1g, montageComposerFragment.A0A);
                    intent3.setData(AbstractC93734aB.A0H(ECE.A00(65)));
                    AbstractC36435HSq.A10(c42349K4c3.A0q).A06().A0D(intent3, montageComposerFragment, 0);
                } else if (abstractC41979JtA instanceof IZ6) {
                    IZ6 iz6 = (IZ6) abstractC41979JtA;
                    iz6.A0S();
                    C41975Jt3 c41975Jt3 = iz6.A04.A00.A09;
                    C42349K4c c42349K4c4 = c41975Jt3.A00;
                    CallerContext callerContext16 = C42349K4c.A1j;
                    ((C40974Ja4) c42349K4c4.A0z.get()).A01(EnumC81693qi.A22, C2KN.A0T, C2KO.A17, C2KS.A06, c42349K4c4.A1D.A0A, null);
                    IFA ifa = ((G9a) c42349K4c4.A0m.get()).A00;
                    boolean z7 = ifa.A04;
                    C93784aG c93784aG2 = (C93784aG) c42349K4c4.A09.get();
                    Context context3 = c42349K4c4.A01;
                    C23061AwO c23061AwOA042 = c93784aG2.A04(context3);
                    c23061AwOA042.A0M(z7 ? 2132027231 : 2132027235);
                    c23061AwOA042.A0J(!z7 ? Html.fromHtml(AbstractC93744aC.A0l(context3.getResources(), ifa.A00, 2132027234), 0) : context3.getResources().getString(2132027230));
                    c23061AwOA042.A0D(DialogInterfaceOnClickListenerC42096JvP.A00(c41975Jt3, 15), z7 ? 2132027229 : 2132027233);
                    c23061AwOA042.A0B(new DialogInterfaceOnClickListenerC42079Jv8(2), z7 ? 2132027228 : 2132027232);
                    AbstractC22355AkG.A17(c23061AwOA042);
                } else if (abstractC41979JtA instanceof CanvasOverlayWritingPrompt) {
                    C40644JMm c40644JMm = ((CanvasOverlayWritingPrompt) abstractC41979JtA).A02;
                    if (c40644JMm != null) {
                        C42349K4c c42349K4c5 = c40644JMm.A00.A09.A00;
                        CallerContext callerContext17 = C42349K4c.A1j;
                        C41624Jkf.A01(c42349K4c5.A1E, "palette_writing_prompt");
                        c42349K4c5.A1L.D9g();
                        C42041JuR c42041JuR = c42349K4c5.A11;
                        EnumC39851Ivw enumC39851Ivw = c42041JuR.A0s;
                        EnumC39851Ivw enumC39851Ivw2 = EnumC39851Ivw.A0Q;
                        if (enumC39851Ivw == enumC39851Ivw2) {
                            C42041JuR.A0H(c42041JuR, EnumC39851Ivw.A0I);
                        } else {
                            C42041JuR.A0G(c42041JuR, enumC39851Ivw2);
                        }
                    }
                } else if (abstractC41979JtA instanceof IZM) {
                    IZM izm = (IZM) abstractC41979JtA;
                    if (!C18N.A1V(C1DO.A0A, AbstractC36438HSt.A0l(izm.A07), 36323023756873477L)) {
                        izm.A0A.A09(!r4.A0W.A01, true);
                        izm.A09.A00();
                        IZM.A01(izm);
                    }
                } else if (abstractC41979JtA instanceof IZE) {
                    IZE ize = (IZE) abstractC41979JtA;
                    if (C0DB.A00(ize.A07)) {
                        List list8 = ize.A07;
                        if (list8 != null) {
                            ize.A00 = AbstractC36435HSq.A0P(list8, ize.A00 + 1);
                            IZE.A00(ize);
                            if (((AbstractC41979JtA) ize).A06 == C6HZ.A06) {
                                ((C41685Jlm) ize.A03.get()).A00(((J60) ize.A07.get(ize.A00)).A05, 0);
                                C48c c48cA0V = C18P.A0V(ize.A02);
                                c48cA0V.Ck8(C57782iL.A0B, 0);
                                c48cA0V.commit();
                            }
                        }
                        C40641JMj c40641JMj = ize.A06;
                        if (c40641JMj != null) {
                            J60 j602 = (J60) ize.A07.get(ize.A00);
                            C42349K4c c42349K4c6 = c40641JMj.A00.A09.A00;
                            CallerContext callerContext18 = C42349K4c.A1j;
                            c42349K4c6.A1H = j602;
                            c42349K4c6.A11.A0o(j602);
                        }
                        C28051Cd c28051Cd = ize.A06() == C6HZ.A06 ? C57782iL.A0C : C57782iL.A0c;
                        C48c c48cA0V2 = C18P.A0V(ize.A02);
                        c48cA0V2.Ck8(c28051Cd, ize.A00);
                        c48cA0V2.commit();
                        AbstractC36435HSq.A1S(view);
                    }
                } else if (abstractC41979JtA instanceof IZ9) {
                    IZ9 iz9 = (IZ9) abstractC41979JtA;
                    C41883Jr4 c41883Jr4 = (C41883Jr4) iz9.A06.get();
                    String str11 = iz9.A0A;
                    MontageComposerFragment montageComposerFragment2 = ((AbstractC41979JtA) iz9).A05.A01;
                    C6HV c6hv = montageComposerFragment2.A0A;
                    ThreadKey threadKey6 = montageComposerFragment2.A0B.A05;
                    C24750yX.A0G(c6hv, 2);
                    if (str11 != null && !C18P.A1Z(c41883Jr4.A03)) {
                        C62112rg c62112rgA0A4 = C18O.A0A(C273418w.A03(c41883Jr4.A02), C18M.A00(1851));
                        EnumC77263iL enumC77263iL = null;
                        if (threadKey6 == null || (strA0g = C18O.A0g(threadKey6)) == null || !threadKey6.A16()) {
                            strA0g = null;
                        }
                        EnumC77263iL enumC77263iLA00 = AbstractC77253iK.A00(threadKey6);
                        if (threadKey6 != null && threadKey6.A16()) {
                            enumC77263iL = enumC77263iLA00;
                        }
                        if (c62112rgA0A4.isSampled()) {
                            c62112rgA0A4.A7f("target", "add_to_message");
                            AbstractC36435HSq.A1T(c62112rgA0A4, str11);
                            AbstractC41817JoA.A02(c62112rgA0A4, c6hv, true);
                            c62112rgA0A4.A5q(EnumC40046IzM.MEDIA_EDITOR, "surface");
                            AbstractC93734aB.A1K(enumC77263iL, c62112rgA0A4);
                            AbstractC36438HSt.A1I(c62112rgA0A4, threadKey6 != null && threadKey6.A15());
                            c62112rgA0A4.A7f("thread_id", strA0g);
                            c62112rgA0A4.Beo();
                        }
                    }
                    iz9.A08.A01();
                } else if (abstractC41979JtA instanceof IZJ) {
                    IZJ izj = (IZJ) abstractC41979JtA;
                    C42349K4c c42349K4c7 = izj.A06.A00.A09.A00;
                    CallerContext callerContext19 = C42349K4c.A1j;
                    C42041JuR c42041JuR2 = c42349K4c7.A11;
                    if (!c42041JuR2.A0z()) {
                        InterfaceC44639Kzy interfaceC44639KzyA03 = c42349K4c7.A1G.A03();
                        C6HZ c6hzA04 = c42349K4c7.A1G.A04();
                        if (c6hzA04 == C6HZ.A06) {
                            C41624Jkf.A01(c42349K4c7.A1E, "change_palette_background");
                            if (interfaceC44639KzyA03 instanceof C37790HxW) {
                                C37790HxW c37790HxW = (C37790HxW) interfaceC44639KzyA03;
                                do {
                                    C41685Jlm c41685Jlm = (C41685Jlm) C273418w.A0D(c37790HxW.A06);
                                    List list9 = c41685Jlm.A02;
                                    if (list9 == null || list9.isEmpty()) {
                                        int i18 = c41685Jlm.A00 + 1;
                                        MontageBackgroundColor[] montageBackgroundColorArr = C41685Jlm.A04;
                                        c41685Jlm.A00 = i18 % 6;
                                        C48c c48cA0A = C273418w.A0A(c41685Jlm.A03);
                                        c48cA0A.Ck8(C57782iL.A0B, c41685Jlm.A00);
                                        c48cA0A.commit();
                                        montageBackgroundColorA00 = montageBackgroundColorArr[c41685Jlm.A00];
                                    } else {
                                        c41685Jlm.A00 = AbstractC36435HSq.A0P(list9, c41685Jlm.A00 + 1);
                                        C48c c48cA0A2 = C273418w.A0A(c41685Jlm.A03);
                                        c48cA0A2.Ck8(C57782iL.A0B, c41685Jlm.A00);
                                        c48cA0A2.commit();
                                        montageBackgroundColorA00 = C40784JSd.A00(list9, c41685Jlm.A00);
                                    }
                                    c41685Jlm.A01 = montageBackgroundColorA00;
                                    montageBackgroundColor = c37790HxW.A02;
                                    if (montageBackgroundColor != null) {
                                    }
                                    c37790HxW.A1Y(montageBackgroundColorA00);
                                    c42349K4c7.A0S();
                                } while (C24750yX.areEqual(montageBackgroundColorA00, montageBackgroundColor));
                                c37790HxW.A1Y(montageBackgroundColorA00);
                                c42349K4c7.A0S();
                            }
                            if (!AbstractC36435HSq.A0v(c42349K4c7.A0Z).A0B(c42349K4c7.A06, c42349K4c7.A1D.A0A)) {
                                C41685Jlm c41685Jlm2 = (C41685Jlm) c42349K4c7.A0X.get();
                                List list10 = c41685Jlm2.A02;
                                C40784JSd c40784JSd = list10 != null ? (C40784JSd) list10.get(c41685Jlm2.A00) : null;
                                TextStylesLayout textStylesLayout = c42041JuR2.A0p;
                                if (textStylesLayout != null) {
                                    textStylesLayout.A04 = c40784JSd;
                                    TextStylesLayout.A02(textStylesLayout);
                                }
                                if (c40784JSd != null && (j60 = c42041JuR2.A0S.A00.A1H) != null) {
                                    C42041JuR.A0E(c42041JuR2, c40784JSd, j60);
                                }
                            }
                        } else if (c6hzA04 == C6HZ.A03) {
                            MontageFriendsTabMomentsBackgroundCoordinator montageFriendsTabMomentsBackgroundCoordinator = (MontageFriendsTabMomentsBackgroundCoordinator) c42349K4c7.A0c.get();
                            HighlightsMomentData highlightsMomentData = montageFriendsTabMomentsBackgroundCoordinator.A02;
                            if (highlightsMomentData == null) {
                                C24750yX.A0O("momentData");
                                throw C0RU.createAndThrow();
                            }
                            if (highlightsMomentData.A0F == AnonymousClass636.A05) {
                                iA0P = montageFriendsTabMomentsBackgroundCoordinator.A00 + 1;
                            } else {
                                List list11 = montageFriendsTabMomentsBackgroundCoordinator.A03;
                                if (list11 != null) {
                                    iA0P = AbstractC36435HSq.A0P(list11, montageFriendsTabMomentsBackgroundCoordinator.A00 + 1);
                                }
                                if (interfaceC44639KzyA03 instanceof C37788HxU) {
                                    ((C37788HxU) interfaceC44639KzyA03).A1X();
                                }
                            }
                            montageFriendsTabMomentsBackgroundCoordinator.A00 = iA0P;
                            if (interfaceC44639KzyA03 instanceof C37788HxU) {
                            }
                        }
                    }
                    if (((AbstractC41979JtA) izj).A06 == C6HZ.A03) {
                        IZJ.A00(izj);
                    } else {
                        IZJ.A01(izj, ((C41685Jlm) izj.A03.get()).A01);
                    }
                } else {
                    if (abstractC41979JtA instanceof IZ1) {
                        interfaceC44294KuF = ((IZ1) abstractC41979JtA).A03;
                    } else if (abstractC41979JtA instanceof IZD) {
                        IZD izd = (IZD) abstractC41979JtA;
                        JY3 jy3 = izd.A05;
                        jy3.A01(!jy3.A03);
                        izd.A06 = jy3.A03;
                    } else {
                        if (abstractC41979JtA instanceof IZO) {
                            IZO izo = (IZO) abstractC41979JtA;
                            User userAwz = ((C34640Gcq) izo.A06.get()).A01.Awz();
                            if (userAwz == null) {
                                throw AnonymousClass001.A0O();
                            }
                            if (userAwz.A2J) {
                                FbSharedPreferences fbSharedPreferencesA00 = C868642i.A00((C868642i) izo.A07.get());
                                C28051Cd c28051Cd2 = C57782iL.A09;
                                if (C18N.A1W(fbSharedPreferencesA00, c28051Cd2)) {
                                    IZO.A00(izo);
                                } else {
                                    FZI fzi = (FZI) izo.A05.get();
                                    Context context4 = view.getContext();
                                    boolean zA083 = C6HV.A00.A08(((AbstractC41979JtA) izo).A05.A01.A0A);
                                    C40636JMe c40636JMe = new C40636JMe(izo);
                                    C24750yX.A0G(context4, 1);
                                    if (((C34581eE) C273418w.A0D(fzi.A02)).A00()) {
                                        C34640Gcq c34640Gcq = fzi.A03;
                                        User userAwz2 = c34640Gcq.A01.Awz();
                                        if (userAwz2 == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        if (userAwz2.A2J && !C273418w.A0B(fzi.A01).Ac7(c28051Cd2, false)) {
                                            User userAwz3 = c34640Gcq.A01.Awz();
                                            if (userAwz3 == null) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            boolean z8 = userAwz3.A1q;
                                            int i19 = 2132027343;
                                            int i20 = 2132027339;
                                            if (!z8) {
                                                i19 = 2132027344;
                                                i20 = 2132027340;
                                            }
                                            String string3 = context4.getString(i20);
                                            Integer numA00 = c34640Gcq.A00();
                                            String strA0t = "";
                                            String string4 = "";
                                            if (numA00 != null) {
                                                int iIntValue2 = numA00.intValue();
                                                if (iIntValue2 == 0) {
                                                    i7 = 2132027336;
                                                } else if (iIntValue2 == 1) {
                                                    i7 = 2132027335;
                                                } else if (iIntValue2 == 2) {
                                                    i7 = 2132027334;
                                                } else if (iIntValue2 == 3) {
                                                    i7 = 2132027333;
                                                } else if (iIntValue2 == 4) {
                                                    i7 = 2132027332;
                                                }
                                                strA0t = C18N.A0t(context4, i7);
                                            }
                                            String strA0f2 = C18O.A0f(context4, strA0t, 2132027338);
                                            if (!zA083) {
                                                User userAwz4 = c34640Gcq.A01.Awz();
                                                if (userAwz4 == null) {
                                                    throw AnonymousClass001.A0O();
                                                }
                                                i6 = userAwz4.A1q ? 2132027342 : 2132027337;
                                                C23061AwO c23061AwOA043 = ((C93784aG) AbstractC93744aC.A0f(fzi.A00, 68401)).A04(context4);
                                                c23061AwOA043.A0M(i19);
                                                c23061AwOA043.A0J(AbstractC10760Rg.A0k(string3, "\n\n", strA0f2));
                                                c23061AwOA043.A0D(DialogInterfaceOnClickListenerC42096JvP.A00(c40636JMe, 14), 2132027341);
                                                if (zA083) {
                                                    c23061AwOA043.A0F(new DialogInterfaceOnClickListenerC42081JvA(c40636JMe, context4, 3), string4);
                                                }
                                                JFP.A00(c23061AwOA043.A0L());
                                                C18P.A14(fzi.A01.A00, c28051Cd2, true);
                                            }
                                            string4 = context4.getString(i6);
                                            C23061AwO c23061AwOA0432 = ((C93784aG) AbstractC93744aC.A0f(fzi.A00, 68401)).A04(context4);
                                            c23061AwOA0432.A0M(i19);
                                            c23061AwOA0432.A0J(AbstractC10760Rg.A0k(string3, "\n\n", strA0f2));
                                            c23061AwOA0432.A0D(DialogInterfaceOnClickListenerC42096JvP.A00(c40636JMe, 14), 2132027341);
                                            if (zA083) {
                                            }
                                            JFP.A00(c23061AwOA0432.A0L());
                                            C18P.A14(fzi.A01.A00, c28051Cd2, true);
                                        }
                                    }
                                }
                            }
                            C0DX.A0B(i4, iA052);
                            return;
                        }
                        if (abstractC41979JtA instanceof IZR) {
                            IZR.A00((IZR) abstractC41979JtA);
                        } else if (abstractC41979JtA instanceof IZS) {
                            interfaceC44294KuF = ((IZS) abstractC41979JtA).A06;
                        } else if (abstractC41979JtA instanceof IZL) {
                            IZL izl = (IZL) abstractC41979JtA;
                            izl.A0A.A0L.A01 = !r2.A01;
                            C42349K4c c42349K4c8 = izl.A09.A00.A09.A00;
                            CallerContext callerContext20 = C42349K4c.A1j;
                            Iterator it2 = c42349K4c8.A1G.A0A.iterator();
                            while (it2.hasNext()) {
                                KD2.A01(AbstractC36435HSq.A0u(it2));
                            }
                            IZL.A00(izl.A01, izl);
                        } else if (abstractC41979JtA instanceof IZ8) {
                            ((IZ8) abstractC41979JtA).A06.A00();
                        }
                    }
                    interfaceC44294KuF.CJ9();
                }
                i4 = 915203476;
                C0DX.A0B(i4, iA052);
                return;
            case 107:
                iA052 = C0DX.A05(-187411199);
                InterfaceC44577Kyx interfaceC44577Kyx = ((MontageViewerSwipeableMediaPickerContainerView) this.A00).A04;
                if (interfaceC44577Kyx != null) {
                    interfaceC44577Kyx.BvF();
                }
                i4 = -981977013;
                C0DX.A0B(i4, iA052);
                return;
            case MinidumpReader.MODULE_FULL_SIZE /* 108 */:
                iA052 = C0DX.A05(-23018245);
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                if (interfaceC875145mA00.Baj()) {
                    ThreadSummary threadSummary = (ThreadSummary) this.A00;
                    Long lValueOf = (threadSummary == null || (threadKey3 = threadSummary.A0i) == null) ? null : Long.valueOf(threadKey3.A01);
                    boolean zA1V = false;
                    if (threadSummary != null && (threadKey2 = threadSummary.A0i) != null) {
                        zA1V = AbstractC165627oS.A1V(threadKey2.A11() ? 1 : 0);
                    }
                    JVK jvk = (JVK) AbstractC272018e.A05(115628);
                    Integer num5 = C0RG.A00;
                    Integer num6 = num5;
                    C24750yX.A0G(num5, 0);
                    C0M4 c0m48 = jvk.A00.A00;
                    C18N.A0W(c0m48).markerStart(936459934);
                    C18N.A0W(c0m48).markerAnnotate(936459934, AbstractC40414JDj.A00(num5), AbstractC22351AkC.A00(761));
                    QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m48);
                    String strA003 = AbstractC40414JDj.A00(C0RG.A0N);
                    if (zA1V) {
                        num6 = C0RG.A01;
                    }
                    quickPerformanceLoggerA0W.markerAnnotate(936459934, strA003, num6.intValue() != 0 ? "group" : "one_to_one");
                    if (lValueOf != null) {
                        C18N.A0W(c0m48).markerAnnotate(936459934, AbstractC40414JDj.A00(C0RG.A01), lValueOf.longValue());
                    }
                    C18N.A0W(c0m48).markerPoint(936459934, AbstractC40415JDk.A00(num5));
                    Bundle bundleA0G4 = C18N.A0G();
                    if (lValueOf == null) {
                        throw AnonymousClass001.A0O();
                    }
                    bundleA0G4.putLong("thread_pk", lValueOf.longValue());
                    C38822Iac c38822Iac = new C38822Iac();
                    c38822Iac.setArguments(bundleA0G4);
                    interfaceC875145mA00.DA6(c38822Iac, C0RG.A0u, "save_photos_and_videos_fragment_content_tag");
                }
                i4 = 404289986;
                C0DX.A0B(i4, iA052);
                return;
            case 109:
                iA052 = C0DX.A05(2116576310);
                SwipeableSavedRepliesTrayCreationView swipeableSavedRepliesTrayCreationView = (SwipeableSavedRepliesTrayCreationView) this.A00;
                swipeableSavedRepliesTrayCreationView.A0A = null;
                SwipeableSavedRepliesTrayCreationView.A01(AbstractC22358AkJ.A0N(swipeableSavedRepliesTrayCreationView.getContext()), swipeableSavedRepliesTrayCreationView);
                i4 = 1453569099;
                C0DX.A0B(i4, iA052);
                return;
            case 110:
                C0DX.A05(-1161699483);
                throw new NullPointerException("runtimePermissionsUtil");
            case 111:
                iA052 = C0DX.A05(-161927272);
                C37758Hwy c37758Hwy = (C37758Hwy) this.A00;
                C40665JNh c40665JNh = c37758Hwy.A00;
                if (c40665JNh != null) {
                    boolean z9 = c37758Hwy.A05;
                    C37784HxQ c37784HxQ = c40665JNh.A00;
                    AnonymousClass066.A00(c37784HxQ.A01);
                    C209899yk.A00(c37784HxQ.A05, z9 ? "services_consumer_reminder_edit" : "services_request_appointment_click_create", c37784HxQ.A06);
                    Calendar calendar = c37784HxQ.A07;
                    Calendar calendar2 = c37784HxQ.A08;
                    Calendar calendar3 = Calendar.getInstance(TimeZone.getDefault());
                    calendar3.clear();
                    calendar3.set(calendar.get(1), calendar.get(2), calendar.get(5), calendar2.get(11), calendar2.get(12));
                    if (((int) (calendar3.getTimeInMillis() / 1000)) * 1000 <= C18P.A0D(c37784HxQ.A0I)) {
                        ((C133746Pz) c37784HxQ.A02.get()).A02(new C152387Av(c37784HxQ.getString(2132018689)));
                    }
                }
                i4 = -1743403117;
                C0DX.A0B(i4, iA052);
                return;
            case 112:
                iA052 = C0DX.A05(1331934182);
                C37784HxQ c37784HxQ2 = ((C37758Hwy) this.A00).A00.A00;
                AnonymousClass066.A00(c37784HxQ2.A01);
                C209899yk.A00(c37784HxQ2.A05, "services_consumer_reminder_delete", c37784HxQ2.A06);
                i4 = -1574659714;
                C0DX.A0B(i4, iA052);
                return;
            case 113:
                iA052 = C0DX.A05(1561902596);
                C40667JNj c40667JNj = ((C37749Hwp) this.A00).A00;
                if (c40667JNj != null) {
                    C37784HxQ c37784HxQ3 = c40667JNj.A00;
                    AnonymousClass066.A00(c37784HxQ3.A01);
                    C209899yk.A00(c37784HxQ3.A05, "services_request_appointment_init_continue", c37784HxQ3.A06);
                    C37784HxQ.A01(c37784HxQ3, "appointment_reminder_view");
                }
                i4 = 621915650;
                C0DX.A0B(i4, iA052);
                return;
            case 114:
                iA052 = C0DX.A05(1478706199);
                C40765JRk c40765JRk = ((C39217IjN) this.A00).A06;
                if (c40765JRk != null) {
                    C38842Ib0 c38842Ib0 = c40765JRk.A02;
                    com.facebook.messaging.model.messages.Message message3 = c40765JRk.A01;
                    if (C38842Ib0.A01(message3, c38842Ib0)) {
                        C38842Ib0.A00(message3, c38842Ib0);
                    }
                }
                i4 = -1196017228;
                C0DX.A0B(i4, iA052);
                return;
            case 115:
                iA052 = C0DX.A05(1901610233);
                ((C46137Lrr) this.A00).A02.invoke();
                i4 = -1554669106;
                C0DX.A0B(i4, iA052);
                return;
            case 116:
                iA052 = C0DX.A05(555440486);
                str = "presenter";
                C38816IaV c38816IaV = ((C41573Jjp) this.A00).A00.A03;
                if (c38816IaV != null) {
                    c38816IaV.A0b();
                    i4 = 1423383890;
                    C0DX.A0B(i4, iA052);
                    return;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 117:
                iA052 = C0DX.A05(-16508474);
                str = "presenter";
                ChicletParticipantsView chicletParticipantsView = ((C41573Jjp) this.A00).A00;
                AbstractC29061Hl.A06(AbstractC175878It.A01(chicletParticipantsView, "ChicletParticipantsView"), 66478);
                C38816IaV c38816IaV2 = chicletParticipantsView.A03;
                if (c38816IaV2 != null) {
                    c38816IaV2.A0b();
                    i4 = -616894498;
                    C0DX.A0B(i4, iA052);
                    return;
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 118:
                iA052 = C0DX.A05(682402534);
                IncomingCallButtonsElongatedView incomingCallButtonsElongatedView = (IncomingCallButtonsElongatedView) this.A00;
                C1928197v c1928197v = incomingCallButtonsElongatedView.A00;
                if (c1928197v != null) {
                    c1928197v.A01(incomingCallButtonsElongatedView.A02);
                }
                i4 = -1500345079;
                C0DX.A0B(i4, iA052);
                return;
            case 119:
                iA052 = C0DX.A05(-1696785125);
                C1928197v c1928197v2 = ((IncomingCallButtonsElongatedView) this.A00).A00;
                if (c1928197v2 != null) {
                    c1928197v2.A00();
                }
                i4 = 1745739506;
                C0DX.A0B(i4, iA052);
                return;
            case HucClient.BODY_UPLOAD_TIMEOUT_SECONDS /* 120 */:
                iA052 = C0DX.A05(-1012962127);
                MediaSyncAutoPlayView mediaSyncAutoPlayView = (MediaSyncAutoPlayView) this.A00;
                CallerContext callerContext21 = MediaSyncAutoPlayView.A08;
                boolean z10 = mediaSyncAutoPlayView.A01;
                C38815IaU c38815IaU = mediaSyncAutoPlayView.A00;
                if (z10) {
                    C24750yX.A0F(c38815IaU);
                    c38815IaU.A0b();
                    i4 = -1962002324;
                } else {
                    C24750yX.A0F(c38815IaU);
                    C38815IaU.A00(c38815IaU, "play_button");
                    CountdownRingContainer countdownRingContainer = mediaSyncAutoPlayView.A07;
                    if (countdownRingContainer.A0D) {
                        countdownRingContainer.A0D = false;
                        countdownRingContainer.A0C.removeMessages(1);
                        countdownRingContainer.invalidate();
                    }
                    i4 = -1169848344;
                }
                C0DX.A0B(i4, iA052);
                return;
            case 121:
                iA052 = C0DX.A05(1794220090);
                MediaSyncAutoPlayView mediaSyncAutoPlayView2 = (MediaSyncAutoPlayView) this.A00;
                CallerContext callerContext22 = MediaSyncAutoPlayView.A08;
                C38815IaU c38815IaU2 = mediaSyncAutoPlayView2.A00;
                C24750yX.A0F(c38815IaU2);
                ((J6D) C273418w.A0D(c38815IaU2.A05)).A00 = 1;
                CowatchPlayerApi cowatchPlayerApi = (CowatchPlayerApi) C273318u.A05(c38815IaU2.A00, 66760);
                if (cowatchPlayerApi != null) {
                    cowatchPlayerApi.endSession("close_button", "media_player");
                }
                ((C118295hQ) C273418w.A0D(c38815IaU2.A03)).A03(c38815IaU2.A01, "close_button");
                i4 = 1522140436;
                C0DX.A0B(i4, iA052);
                return;
            case 122:
                iA052 = C0DX.A05(406021126);
                MediaSyncAutoPlayView mediaSyncAutoPlayView3 = (MediaSyncAutoPlayView) this.A00;
                CallerContext callerContext23 = MediaSyncAutoPlayView.A08;
                if (mediaSyncAutoPlayView3.A01) {
                    C38815IaU c38815IaU3 = mediaSyncAutoPlayView3.A00;
                    C24750yX.A0F(c38815IaU3);
                    c38815IaU3.A0b();
                }
                i4 = 890689027;
                C0DX.A0B(i4, iA052);
                return;
            case 123:
                iA052 = C0DX.A05(-422531543);
                ((C38818IaX) ((MediaSyncPlaybackView) this.A00).A0L.getValue()).A0b();
                i4 = -1039332508;
                C0DX.A0B(i4, iA052);
                return;
            case 124:
                iA052 = C0DX.A05(990010873);
                C38818IaX c38818IaX = (C38818IaX) ((MediaSyncPlaybackView) this.A00).A0L.getValue();
                CowatchPlayerModel cowatchPlayerModelA02 = C38818IaX.A02(c38818IaX);
                C0M4 c0m49 = c38818IaX.A09.A00;
                if (((JYG) c0m49.get()).A07) {
                    for (InterfaceC44304KuP interfaceC44304KuP : ((JYG) c0m49.get()).A06) {
                        if (interfaceC44304KuP instanceof C38808IaN) {
                            C38808IaN c38808IaN = (C38808IaN) interfaceC44304KuP;
                            if (c38808IaN.f2258$t == 0) {
                                ((C38816IaV) c38808IaN.A00).A0b();
                            }
                        }
                    }
                } else if (cowatchPlayerModelA02 != null) {
                    C8JB c8jb = (C8JB) AbstractC29061Hl.A04(c38818IaX.A05, c38818IaX.A06, 66075);
                    if (c8jb.A0P()) {
                        c8jb.A0I(C8JC.A08);
                    }
                    if (C38818IaX.A07(C38818IaX.A01(c38818IaX, cowatchPlayerModelA02), cowatchPlayerModelA02)) {
                        C41637Jkt c41637Jkt = c38818IaX.A0M;
                        CowatchMediaInfoModel cowatchMediaInfoModel = cowatchPlayerModelA02.mediaInfo;
                        boolean z11 = cowatchMediaInfoModel != null ? cowatchMediaInfoModel.isNonInteractable : false;
                        C41723JmT c41723JmT = c41637Jkt.A00;
                        if (c41723JmT != null && c41723JmT.A01() != null) {
                            C0M4 c0m410 = c41637Jkt.A05.A00;
                            if (((C40785JSf) c0m410.get()).A02 || (!((C40601pw) c41637Jkt.A04.get()).A05() && !((JYG) c41637Jkt.A03.get()).A07)) {
                                C41723JmT c41723JmT2 = c41637Jkt.A00;
                                C24750yX.A0F(c41723JmT2);
                                C6IC c6icA01 = c41723JmT2.A01();
                                C24750yX.A0F(c6icA01);
                                boolean z12 = !((C40785JSf) c0m410.get()).A02;
                                C6IH c6ih = new C6IH();
                                c6ih.A01 = z12;
                                c6ih.A00 = z11;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c6icA01.A0A(c6ih);
                            }
                        }
                    } else {
                        c38818IaX.A02 = !c38818IaX.A02;
                        C38818IaX.A04(c38818IaX);
                    }
                }
                i4 = 1821308252;
                C0DX.A0B(i4, iA052);
                return;
            case AuthFragmentLogoViewGroup.LOGIN_GROUP_ANIM_DURATION_MS /* 125 */:
                iA052 = C0DX.A05(-665646545);
                ((C38818IaX) ((MediaSyncPlaybackView) this.A00).A0L.getValue()).A0c();
                i4 = -1007129960;
                C0DX.A0B(i4, iA052);
                return;
            case 126:
                iA052 = C0DX.A05(1019232982);
                C38991Ie5 c38991Ie5 = (C38991Ie5) this.A00;
                C118295hQ c118295hQ = (C118295hQ) c38991Ie5.A06.get();
                FbUserSession fbUserSession8 = C19p.A07;
                C118295hQ.A00(C273418w.A04(c118295hQ.A03), c118295hQ, "cowatch_rr_pressed");
                C38991Ie5.A03(c38991Ie5, -10000);
                i4 = -824569356;
                C0DX.A0B(i4, iA052);
                return;
            case StringTreeSet.OFFSET_BASE_ENCODING /* 127 */:
                iA052 = C0DX.A05(53193351);
                C38991Ie5 c38991Ie52 = (C38991Ie5) this.A00;
                C118295hQ c118295hQ2 = (C118295hQ) c38991Ie52.A06.get();
                FbUserSession fbUserSession9 = C19p.A07;
                C118295hQ.A00(C273418w.A04(c118295hQ2.A03), c118295hQ2, "cowatch_ff_pressed");
                C38991Ie5.A03(c38991Ie52, HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
                i4 = 687818662;
                C0DX.A0B(i4, iA052);
                return;
            case 128:
                iA052 = C0DX.A05(1487529392);
                C38991Ie5 c38991Ie53 = (C38991Ie5) this.A00;
                C167327sI c167327sIA00 = C38991Ie5.A00(c38991Ie53);
                if (c167327sIA00 != null && (c6ic = c38991Ie53.A0C) != null) {
                    AbstractC36448HTg.A03(EnumC105054wK.A2g, c6ic, c167327sIA00.Ahp());
                }
                C38991Ie5.A02(c38991Ie53);
                i4 = 912561330;
                C0DX.A0B(i4, iA052);
                return;
            case 129:
                iA052 = C0DX.A05(488638920);
                C38991Ie5 c38991Ie54 = (C38991Ie5) this.A00;
                C6IC c6ic5 = c38991Ie54.A0C;
                if (c6ic5 != null) {
                    AbstractC36448HTg.A02(EnumC105054wK.A2g, c6ic5);
                }
                C38991Ie5.A02(c38991Ie54);
                i4 = -1381390011;
                C0DX.A0B(i4, iA052);
                return;
            case 130:
                iA052 = C0DX.A05(-2126605464);
                MediaSyncTitleExternalView mediaSyncTitleExternalView = (MediaSyncTitleExternalView) this.A00;
                CallerContext callerContext24 = MediaSyncTitleExternalView.A0G;
                C40673JNq c40673JNq = mediaSyncTitleExternalView.A01;
                if (c40673JNq != null) {
                    ((C38818IaX) c40673JNq.A00.A0L.getValue()).A0c();
                }
                i4 = -1909251166;
                C0DX.A0B(i4, iA052);
                return;
            case 131:
                iA052 = C0DX.A05(-1581849820);
                MediaSyncTitleExternalView mediaSyncTitleExternalView2 = (MediaSyncTitleExternalView) this.A00;
                CallerContext callerContext25 = MediaSyncTitleExternalView.A0G;
                C40673JNq c40673JNq2 = mediaSyncTitleExternalView2.A01;
                if (c40673JNq2 != null) {
                    MediaSyncPlaybackView mediaSyncPlaybackView = c40673JNq2.A00;
                    C38818IaX c38818IaX2 = (C38818IaX) mediaSyncPlaybackView.A0L.getValue();
                    Context contextA0B = AbstractC93734aB.A0B(mediaSyncPlaybackView);
                    CowatchPlayerModel cowatchPlayerModelA022 = C38818IaX.A02(c38818IaX2);
                    CowatchAdModel cowatchAdModel = (CowatchAdModel) AbstractC186988qx.A04(CowatchAdModel.CONVERTER, C38818IaX.A00(c38818IaX2).A01());
                    if (cowatchPlayerModelA022 != null) {
                        K4W k4w = (K4W) C273418w.A0D(c38818IaX2.A0H);
                        FbUserSession fbUserSession10 = c38818IaX2.A06;
                        C41723JmT c41723JmTA0V = AbstractC36439HSu.A0V(c38818IaX2);
                        String str12 = cowatchPlayerModelA022.mediaID;
                        if (str12 == null) {
                            str12 = "";
                        }
                        CowatchAd cowatchAd = cowatchAdModel != null ? cowatchAdModel.currentAd : null;
                        Activity activityA00 = C0A0.A00(contextA0B);
                        if (activityA00 != null && c41723JmTA0V != null) {
                            C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(AbstractC41929Jru.A01(contextA0B));
                            I0d i0dA00 = JCH.A00(c41681s6A0L);
                            if (cowatchAd == null || !cowatchAd.isSponsored) {
                                I1E i1eA00 = JCF.A00(c41681s6A0L);
                                I1Q i1qA05 = AbstractC42040JuP.A05(i1eA00, c41681s6A0L, 2132025439);
                                SY2 sy2 = SY2.AGl;
                                AbstractC42040JuP.A0E(sy2, i1eA00, i1qA05);
                                i1eA00.A02 = new ViewOnClickListenerC34484GaH(c41681s6A0L, fbUserSession10, k4w, str12, 2);
                                i1eA00.A0q(2132025438);
                                i1eA00.A01 = 2;
                                C40599JKq c40599JKq = new C40599JKq(i1eA00);
                                if (C18N.A1X(AbstractC36438HSt.A0m(k4w.A05), 2342156983474003966L)) {
                                    I1E i1eA002 = JCF.A00(c41681s6A0L);
                                    AbstractC42040JuP.A0E(sy2, i1eA002, AbstractC42040JuP.A05(i1eA002, c41681s6A0L, 2132025437));
                                    i1eA002.A02 = new ViewOnClickListenerC48817NbU(15, fbUserSession10, c41681s6A0L, k4w);
                                    i1eA002.A0q(2132025436);
                                    immutableListM412of = ImmutableList.m412of((Object) new C40599JKq(i1eA002), (Object) c40599JKq);
                                } else {
                                    immutableListM412of = ImmutableList.m411of((Object) c40599JKq);
                                }
                                C24750yX.A0F(immutableListM412of);
                            } else {
                                ViewOnClickListenerC42241Jzy viewOnClickListenerC42241Jzy = new ViewOnClickListenerC42241Jzy(6, cowatchAd, k4w, fbUserSession10, c41681s6A0L);
                                I1E i1eA003 = JCF.A00(c41681s6A0L);
                                AbstractC42040JuP.A0E(SY2.AB4, i1eA003, AbstractC42040JuP.A05(i1eA003, c41681s6A0L, 2132026095));
                                i1eA003.A02 = viewOnClickListenerC42241Jzy;
                                i1eA003.A0l("hide");
                                C40599JKq c40599JKq2 = new C40599JKq(i1eA003);
                                I1E i1eA004 = JCF.A00(c41681s6A0L);
                                AbstractC42040JuP.A0E(SY2.AGl, i1eA004, AbstractC42040JuP.A05(i1eA004, c41681s6A0L, 2132026096));
                                i1eA004.A02 = viewOnClickListenerC42241Jzy;
                                i1eA004.A0l("report");
                                C40599JKq c40599JKq3 = new C40599JKq(i1eA004);
                                I1E i1eA005 = JCF.A00(c41681s6A0L);
                                AbstractC42040JuP.A0E(SY2.ABF, i1eA005, AbstractC42040JuP.A05(i1eA005, c41681s6A0L, 2132026098));
                                i1eA005.A02 = viewOnClickListenerC42241Jzy;
                                i1eA005.A0l("why");
                                C40599JKq c40599JKq4 = new C40599JKq(i1eA005);
                                I1E i1eA006 = JCF.A00(c41681s6A0L);
                                AbstractC42040JuP.A0E(SY2.AGL, i1eA006, AbstractC42040JuP.A05(i1eA006, c41681s6A0L, 2132026097));
                                i1eA006.A02 = viewOnClickListenerC42241Jzy;
                                i1eA006.A0l("what");
                                immutableListM412of = ImmutableList.m414of((Object) c40599JKq2, (Object) c40599JKq3, (Object) c40599JKq4, (Object) new C40599JKq(i1eA006));
                                C24750yX.A0C(immutableListM412of);
                            }
                            I0d i0dA0Q = i0dA00.A0Q(immutableListM412of);
                            C56522SCd c56522SCdA01 = HVB.A01(c41723JmTA0V.A07);
                            if (c56522SCdA01 != null && (immutableListA0Y = c56522SCdA01.A0Y()) != null && !immutableListA0Y.isEmpty()) {
                                I1E i1eA007 = JCF.A00(c41681s6A0L);
                                AbstractC42040JuP.A0E(SY2.A5p, i1eA007, AbstractC42040JuP.A05(i1eA007, c41681s6A0L, 2132021083));
                                i1eA007.A02 = new ViewOnClickListenerC42242Jzz(2, fbUserSession10, k4w, c41723JmTA0V, c56522SCdA01, c41681s6A0L);
                                i0dA0Q.A02.add((Object) new C40599JKq(i1eA007));
                            }
                            JYR jyrA00 = AbstractC41811Jo4.A00(c41681s6A0L);
                            jyrA00.A01 = activityA00;
                            jyrA00.A0C = i0dA0Q;
                            jyrA00.A06 = new C42373K5b(k4w, 3);
                            JB9 jb9A01 = jyrA00.A01(K4W.A0B);
                            jb9A01.A02();
                            k4w.A01 = jb9A01;
                        }
                    }
                }
                i4 = -392267387;
                C0DX.A0B(i4, iA052);
                return;
            default:
                iA052 = C0DX.A05(1589999998);
                MediaSyncTitleExternalView mediaSyncTitleExternalView3 = (MediaSyncTitleExternalView) this.A00;
                CallerContext callerContext26 = MediaSyncTitleExternalView.A0G;
                C40673JNq c40673JNq3 = mediaSyncTitleExternalView3.A01;
                if (c40673JNq3 != null) {
                    ((C38818IaX) c40673JNq3.A00.A0L.getValue()).A0b();
                }
                i4 = 4772552;
                C0DX.A0B(i4, iA052);
                return;
        }
    }

    public K09(Object obj, int i) {
        this.f2317$t = i;
        this.A00 = obj;
    }

    public K09(C37785HxR c37785HxR, int i) {
        this.f2317$t = i;
        this.A00 = c37785HxR;
    }
}

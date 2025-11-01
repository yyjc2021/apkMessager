package p000X;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.ParcelFormatException;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.media.attachment.Kaleidoscope;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.instagram.common.clips.model.HSLColorAdjustments;
import com.instagram.common.clips.model.LayoutTransform;
import com.instagram.common.clips.model.RetouchFilterParams;
import com.instagram.common.clips.model.SubjectCutout;
import com.instagram.common.clips.model.SubjectEffectData;
import com.instagram.common.clips.model.VideoCropParams;
import com.instagram.common.clips.model.VoiceEnhanceParams;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.flytrap.attachment.model.AttachmentCounter;
import com.meta.flytrap.attachment.model.BugReportAttachment;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaSource;
import com.meta.flytrap.attachment.model.BugReportAttachmentMediaType;
import com.meta.flytrap.attachment.model.BugReportAttachmentResult$Failed;
import com.meta.flytrap.attachment.model.BugReportAttachmentResult$Skipped;
import com.meta.flytrap.attachment.model.BugReportAttachmentResult$Success;
import com.meta.foa.cds.CdsBottomSheetDimmingBehaviour;
import com.meta.foa.cds.CdsBottomSheetTopSpan;
import com.meta.foa.cds.CdsOpenScreenCallerDismissCallback;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import com.meta.foa.screens.EmptyArgs;
import com.meta.images.metadata.gen_ai.model.ImageUploadProvenanceMetadata;
import com.meta.metaai.aistudio.home.model.AiStudioHomeParams;
import com.meta.metaai.demos.MetaAIButtonDemoArgs;
import com.meta.metaai.imagine.cameraroll.model.CanvasCameraRollParams;
import com.meta.metaai.imagine.creation.model.EntrypointContextParams;
import com.meta.metaai.imagine.creation.model.ImagineCanvasImage;
import com.meta.metaai.imagine.creation.model.ImagineCanvasParams;
import com.meta.metaai.imagine.creation.model.ImagineCreateParams;
import com.meta.metaai.imagine.creation.model.MEmuClientInteractionParams;
import com.meta.metaai.imagine.creation.model.PromptSummaryData;
import com.meta.metaai.imagine.creation.model.StoryPromptMetadata;
import com.meta.metaai.imagine.edit.model.EditCanvasMediaParams;
import com.meta.metaai.imagine.edit.model.ImagineEditCanvasParams;
import com.meta.metaai.imagine.feedback.model.FeedbackBadResultParams;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.model.ImagineEditParams;
import com.meta.metaai.imagine.model.ImagineFeature;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.model.MediaEditE2eeAttachment;
import com.meta.metaai.imagine.model.MediaEditE2eeParams;
import com.meta.metaai.imagine.model.MediaEditParams;
import com.meta.metaai.imagine.model.PopoverParams;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.imagine.service.model.CreatorAttribution;
import com.meta.metaai.imagine.service.model.EditSuggestionResponse;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.service.model.ImagineSuggestion;
import com.meta.metaai.imagine.service.model.SpotlightItem;
import com.meta.metaai.imagine.service.model.SuggestionsPromptMetadata;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.model.ImagineVideoResponse;
import com.meta.metaai.messaging.contextualtask.model.ContextualTaskParams;
import com.meta.metaai.messaging.contextualtask.model.Message;
import com.meta.metaai.messaging.contextualtask.model.Task;
import com.meta.metaai.messaging.peoplesummary.model.PeopleSummaryParams;
import com.meta.metaai.psi.model.MetaAIPsiConversationModel;
import com.meta.metaai.psi.model.MetaAIPsiQueryModel;
import com.meta.metaai.psi.model.MetaAiPsiMessageModel;
import com.meta.metaai.shared.feedback.model.FeedbackMedia;
import com.meta.metaai.shared.feedback.model.FeedbackSuggestionPreviewState;
import com.meta.metaai.shared.feedback.optionsprovider.FeedbackBadOption;
import com.meta.metaai.shared.litho.p129ui.feedback.FeedbackFragmentArgs;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.shared.nux.model.MetaAINuxArgs;
import com.meta.metaai.shared.nux.model.MetaAINuxUiConfig;
import com.spotify.sdk.android.auth.AuthorizationRequest;
import com.spotify.sdk.android.auth.AuthorizationResponse;
import com.spotify.sdk.android.auth.PKCEInformation;
import fxcache.model.FxCalAccount;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import libraries.access.src.main.base.common.FXAccessLibraryDeviceRequest;
import libraries.access.src.main.base.common.FXAccessLibraryDeviceRequestItem;
import libraries.access.src.main.base.common.FXDeviceItem;
import libraries.fxcache.model.switcher.FxCalAccountWithSwitcherInfo;
import libraries.fxcache.model.switcher.SwitcherCategorizedNotifMap;
import libraries.fxcallauncher.model.FxUnifiedLauncherAddedAccount;
import libraries.fxcallauncher.model.FxUnifiedLauncherCallbackInfo;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jvq */
/* loaded from: classes8.dex */
public final class C42123Jvq implements Parcelable.Creator {

    /* renamed from: $t */
    public final int f2301$t;

    public C42123Jvq(int i) {
        this.f2301$t = i;
    }

    public static C42123Jvq A00(int i) {
        return new C42123Jvq(i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1276:0x164f A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:688:0x013f A[DONT_GENERATE] */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) throws IllegalAccessException, IllegalArgumentException {
        Parcelable.Creator creator;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        ArrayList arrayListA0u;
        Integer num5;
        Integer num6;
        Integer num7;
        Integer num8;
        LinkedHashMap linkedHashMapA0s;
        Integer num9;
        Integer num10;
        Integer num11;
        Integer num12;
        ArrayList arrayListA0u2;
        Integer num13;
        Integer num14;
        FXAccessLibraryDeviceRequestItem fXAccessLibraryDeviceRequestItem;
        Parcelable switcherCategorizedNotifMap;
        PKCEInformation pKCEInformation;
        switch (this.f2301$t) {
            case 0:
                int iA01 = ECI.A01(parcel);
                ArrayList arrayListA0u3 = AnonymousClass001.A0u(iA01);
                for (int i = 0; i != iA01; i++) {
                    AbstractC36438HSt.A17(parcel, arrayListA0u3);
                }
                int i2 = parcel.readInt();
                ArrayList arrayListA0u4 = AnonymousClass001.A0u(i2);
                for (int i3 = 0; i3 != i2; i3++) {
                    AbstractC36438HSt.A17(parcel, arrayListA0u4);
                }
                int i4 = parcel.readInt();
                ArrayList arrayListA0u5 = AnonymousClass001.A0u(i4);
                for (int i5 = 0; i5 != i4; i5++) {
                    AbstractC36438HSt.A17(parcel, arrayListA0u5);
                }
                int i6 = parcel.readInt();
                ArrayList arrayListA0u6 = AnonymousClass001.A0u(i6);
                for (int i7 = 0; i7 != i6; i7++) {
                    AbstractC36438HSt.A17(parcel, arrayListA0u6);
                }
                int i8 = parcel.readInt();
                ArrayList arrayListA0u7 = AnonymousClass001.A0u(i8);
                for (int i9 = 0; i9 != i8; i9++) {
                    AbstractC36438HSt.A17(parcel, arrayListA0u7);
                }
                int i10 = parcel.readInt();
                ArrayList arrayListA0u8 = AnonymousClass001.A0u(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    AbstractC36438HSt.A17(parcel, arrayListA0u8);
                }
                int i12 = parcel.readInt();
                ArrayList arrayListA0u9 = AnonymousClass001.A0u(i12);
                for (int i13 = 0; i13 != i12; i13++) {
                    AbstractC36438HSt.A17(parcel, arrayListA0u9);
                }
                int i14 = parcel.readInt();
                ArrayList arrayListA0u10 = AnonymousClass001.A0u(i14);
                for (int i15 = 0; i15 != i14; i15++) {
                    AbstractC36438HSt.A17(parcel, arrayListA0u10);
                }
                HSLColorAdjustments hSLColorAdjustments = new HSLColorAdjustments();
                hSLColorAdjustments.A00 = arrayListA0u3;
                hSLColorAdjustments.A01 = arrayListA0u4;
                hSLColorAdjustments.A02 = arrayListA0u5;
                hSLColorAdjustments.A03 = arrayListA0u6;
                hSLColorAdjustments.A04 = arrayListA0u7;
                hSLColorAdjustments.A05 = arrayListA0u8;
                hSLColorAdjustments.A06 = arrayListA0u9;
                hSLColorAdjustments.A07 = arrayListA0u10;
                switcherCategorizedNotifMap = hSLColorAdjustments;
                synchronized (AnonymousClass085.A00) {
                }
                return switcherCategorizedNotifMap;
            case 1:
                C24750yX.A0G(parcel, 0);
                switcherCategorizedNotifMap = new LayoutTransform(PeL.valueOf(parcel.readString()), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readFloat(), parcel.readInt(), parcel.readInt(), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 2:
                switcherCategorizedNotifMap = new RetouchFilterParams(AbstractC165627oS.A15(parcel), parcel.readFloat());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 3:
                int iA012 = ECI.A01(parcel);
                String string = parcel.readString();
                String string2 = parcel.readString();
                int i16 = parcel.readInt();
                ArrayList arrayListA0u11 = AnonymousClass001.A0u(i16);
                int iA013 = 0;
                for (int i17 = 0; i17 != i16; i17++) {
                    AbstractC36438HSt.A17(parcel, arrayListA0u11);
                }
                int i18 = parcel.readInt();
                ArrayList arrayListA0u12 = AnonymousClass001.A0u(i18);
                for (int i19 = 0; i19 != i18; i19++) {
                    AbstractC36438HSt.A17(parcel, arrayListA0u12);
                }
                boolean zA1S = C18P.A1S(parcel);
                int i20 = parcel.readInt();
                ArrayList arrayListA0u13 = AnonymousClass001.A0u(i20);
                while (iA013 != i20) {
                    iA013 = C18O.A01(parcel, SubjectCutout.class.getClassLoader(), arrayListA0u13, iA013);
                }
                switcherCategorizedNotifMap = new SubjectCutout(string, string2, parcel.readString(), arrayListA0u11, arrayListA0u12, arrayListA0u13, iA012, zA1S);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 4:
                String strA15 = AbstractC165627oS.A15(parcel);
                String string3 = parcel.readString();
                String string4 = parcel.readString();
                int i21 = parcel.readInt();
                ArrayList arrayListA0u14 = AnonymousClass001.A0u(i21);
                int iA02 = 0;
                while (iA02 != i21) {
                    iA02 = ECI.A02(parcel, SubjectCutout.CREATOR, arrayListA0u14, iA02);
                }
                int i22 = parcel.readInt();
                LinkedHashMap linkedHashMapA0s2 = AbstractC22352AkD.A0s(i22);
                for (int i23 = 0; i23 != i22; i23++) {
                    linkedHashMapA0s2.put(parcel.readString(), Float.valueOf(parcel.readFloat()));
                }
                switcherCategorizedNotifMap = new SubjectEffectData(parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), strA15, string3, string4, arrayListA0u14, linkedHashMapA0s2);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 5:
                C24750yX.A0G(parcel, 0);
                double d = parcel.readDouble();
                float f = parcel.readFloat();
                float f2 = parcel.readFloat();
                float f3 = parcel.readFloat();
                VideoCropParams videoCropParams = new VideoCropParams();
                videoCropParams.A00 = d;
                videoCropParams.A01 = f;
                videoCropParams.A03 = f2;
                videoCropParams.A02 = f3;
                fXAccessLibraryDeviceRequestItem = videoCropParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 6:
                Float fValueOf = ECI.A01(parcel) == 0 ? null : Float.valueOf(parcel.readFloat());
                Float fValueOf2 = parcel.readInt() != 0 ? Float.valueOf(parcel.readFloat()) : null;
                boolean zA1S2 = C18P.A1S(parcel);
                VoiceEnhanceParams voiceEnhanceParams = new VoiceEnhanceParams();
                voiceEnhanceParams.A01 = fValueOf;
                voiceEnhanceParams.A00 = fValueOf2;
                voiceEnhanceParams.A02 = zA1S2;
                fXAccessLibraryDeviceRequestItem = voiceEnhanceParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 7:
                int iA014 = ECI.A01(parcel);
                ArrayList arrayListA0u15 = AnonymousClass001.A0u(iA014);
                int iA015 = 0;
                while (iA015 != iA014) {
                    iA015 = C18O.A01(parcel, AttachmentCounter.class.getClassLoader(), arrayListA0u15, iA015);
                }
                AttachmentCounter attachmentCounter = new AttachmentCounter();
                attachmentCounter.A00 = arrayListA0u15;
                fXAccessLibraryDeviceRequestItem = attachmentCounter;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 8:
                C24750yX.A0G(parcel, 0);
                Parcelable.Creator creator2 = BugReportAttachment.CREATOR;
                switcherCategorizedNotifMap = new BugReportAttachment((BugReportAttachmentMediaSource) BugReportAttachmentMediaSource.CREATOR.createFromParcel(parcel), BugReportAttachmentMediaType.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 9:
                switcherCategorizedNotifMap = BugReportAttachmentMediaSource.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 10:
                C24750yX.A0G(parcel, 0);
                C47R[] c47rArr = BugReportAttachmentResult$Failed.A05;
                switcherCategorizedNotifMap = new BugReportAttachmentResult$Failed((BugReportAttachmentMediaSource) BugReportAttachmentMediaSource.CREATOR.createFromParcel(parcel), BugReportAttachmentMediaType.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 11:
                C24750yX.A0G(parcel, 0);
                C47R[] c47rArr2 = BugReportAttachmentResult$Skipped.A05;
                switcherCategorizedNotifMap = new BugReportAttachmentResult$Skipped((BugReportAttachmentMediaSource) BugReportAttachmentMediaSource.CREATOR.createFromParcel(parcel), BugReportAttachmentMediaType.valueOf(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 12:
                C24750yX.A0G(parcel, 0);
                BugReportAttachment bugReportAttachment = (BugReportAttachment) BugReportAttachment.CREATOR.createFromParcel(parcel);
                C24750yX.A0G(bugReportAttachment, 1);
                BugReportAttachmentResult$Success bugReportAttachmentResult$Success = new BugReportAttachmentResult$Success();
                bugReportAttachmentResult$Success.A00 = bugReportAttachment;
                fXAccessLibraryDeviceRequestItem = bugReportAttachmentResult$Success;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 13:
                ECH.A1B(parcel);
                switcherCategorizedNotifMap = CdsBottomSheetDimmingBehaviour.Default.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 14:
                C24750yX.A0G(parcel, 0);
                float f4 = parcel.readFloat();
                CdsBottomSheetDimmingBehaviour.FixedAlpha fixedAlpha = new CdsBottomSheetDimmingBehaviour.FixedAlpha();
                fixedAlpha.A00 = f4;
                fXAccessLibraryDeviceRequestItem = fixedAlpha;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 15:
                int iA016 = ECI.A01(parcel);
                CdsBottomSheetTopSpan.C0493Dp c0493Dp = new CdsBottomSheetTopSpan.C0493Dp();
                c0493Dp.A00 = iA016;
                fXAccessLibraryDeviceRequestItem = c0493Dp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 16:
                C24750yX.A0G(parcel, 0);
                float f5 = parcel.readFloat();
                CdsBottomSheetTopSpan.ScreenPercent screenPercent = new CdsBottomSheetTopSpan.ScreenPercent();
                screenPercent.A00 = f5;
                fXAccessLibraryDeviceRequestItem = screenPercent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 17:
                InterfaceC50493OVg interfaceC50493OVg = (InterfaceC50493OVg) AbstractC42008Jth.A02(InterfaceC50493OVg.class, Integer.valueOf(ECI.A01(parcel)));
                if (interfaceC50493OVg == null) {
                    C28901Gt.A01(C1HA.A03, "CdsOpenScreenCallerDismissCallback", "Expected non-null CallerDismissCallbackRunnable from BloksDataStorage", null);
                    switcherCategorizedNotifMap = new CdsOpenScreenCallerDismissCallback(KKG.A00);
                } else {
                    switcherCategorizedNotifMap = new CdsOpenScreenCallerDismissCallback(interfaceC50493OVg);
                }
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 18:
                switcherCategorizedNotifMap = new CdsOpenScreenConfig$BottomSheetMargins(ECI.A01(parcel), parcel.readInt(), parcel.readInt(), parcel.readInt());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 19:
                ECH.A1B(parcel);
                switcherCategorizedNotifMap = EmptyArgs.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 20:
                ImageUploadProvenanceMetadata imageUploadProvenanceMetadata = new ImageUploadProvenanceMetadata();
                if (ECI.A03(parcel, imageUploadProvenanceMetadata) == 0) {
                    imageUploadProvenanceMetadata.A00 = null;
                } else {
                    imageUploadProvenanceMetadata.A00 = parcel.readString();
                }
                imageUploadProvenanceMetadata.A06 = AnonymousClass001.A1P(parcel.readInt(), 1);
                if (parcel.readInt() == 0) {
                    imageUploadProvenanceMetadata.A01 = null;
                } else {
                    imageUploadProvenanceMetadata.A01 = parcel.readString();
                }
                imageUploadProvenanceMetadata.A07 = C18P.A1T(parcel);
                if (parcel.readInt() == 0) {
                    imageUploadProvenanceMetadata.A02 = null;
                } else {
                    imageUploadProvenanceMetadata.A02 = parcel.readString();
                }
                imageUploadProvenanceMetadata.A08 = C18P.A1T(parcel);
                imageUploadProvenanceMetadata.A09 = ECI.A1Z(parcel);
                imageUploadProvenanceMetadata.A03 = parcel.readInt() != 0 ? parcel.readString() : null;
                imageUploadProvenanceMetadata.A04 = parcel.readString();
                imageUploadProvenanceMetadata.A05 = C18P.A0j(parcel);
                pKCEInformation = imageUploadProvenanceMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                return pKCEInformation;
            case 21:
                switcherCategorizedNotifMap = new AiStudioHomeParams(EnumC39808IvF.valueOf(parcel.readString()), EnumC39809IvG.valueOf(AbstractC165627oS.A15(parcel)), parcel.readString(), parcel.readFloat(), parcel.readInt(), parcel.readInt(), parcel.readInt(), AnonymousClass001.A1N(parcel.readInt()), parcel.readInt() != 0);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 22:
                ECH.A1B(parcel);
                switcherCategorizedNotifMap = new MetaAIButtonDemoArgs();
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 23:
                int iA017 = ECI.A01(parcel);
                EnumC39780Iun enumC39780IunValueOf = EnumC39780Iun.valueOf(parcel.readString());
                C24750yX.A0G(enumC39780IunValueOf, 2);
                CanvasCameraRollParams canvasCameraRollParams = new CanvasCameraRollParams();
                canvasCameraRollParams.A00 = iA017;
                canvasCameraRollParams.A01 = enumC39780IunValueOf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = canvasCameraRollParams;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 24:
                if (ECI.A01(parcel) == 0) {
                    num14 = null;
                } else {
                    String string5 = parcel.readString();
                    if (!string5.equals("FB_POST")) {
                        throw AnonymousClass001.A0L(string5);
                    }
                    num14 = C0RG.A00;
                }
                String string6 = parcel.readString();
                String string7 = parcel.readString();
                EntrypointContextParams entrypointContextParams = new EntrypointContextParams();
                entrypointContextParams.A00 = num14;
                entrypointContextParams.A01 = string6;
                entrypointContextParams.A02 = string7;
                fXAccessLibraryDeviceRequestItem = entrypointContextParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 25:
                switcherCategorizedNotifMap = new ImagineCanvasImage(EnumC39826IvX.valueOf(parcel.readString()), EnumC40013Iyc.valueOf(parcel.readString()), AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt(), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 26:
                C24750yX.A0G(parcel, 0);
                ImagineSource imagineSource = (ImagineSource) C18O.A07(parcel, ImagineCanvasParams.class);
                String string8 = parcel.readString();
                String string9 = parcel.readString();
                String string10 = parcel.readString();
                String string11 = parcel.readString();
                EnumC77263iL enumC77263iLValueOf = parcel.readInt() == 0 ? null : EnumC77263iL.valueOf(parcel.readString());
                MetaAILoggingParams metaAILoggingParams = (MetaAILoggingParams) C18O.A07(parcel, ImagineCanvasParams.class);
                boolean zA1S3 = C18P.A1S(parcel);
                boolean zA1S4 = C18P.A1S(parcel);
                String string12 = parcel.readString();
                String string13 = parcel.readString();
                EnumC39783Iuq enumC39783IuqValueOf = parcel.readInt() == 0 ? null : EnumC39783Iuq.valueOf(parcel.readString());
                boolean zA1S5 = C18P.A1S(parcel);
                if (parcel.readInt() == 0) {
                    arrayListA0u2 = null;
                } else {
                    int i24 = parcel.readInt();
                    arrayListA0u2 = AnonymousClass001.A0u(i24);
                    int iA022 = 0;
                    while (iA022 != i24) {
                        iA022 = ECI.A02(parcel, ImagineCanvasImage.CREATOR, arrayListA0u2, iA022);
                    }
                }
                boolean zA1S6 = C18P.A1S(parcel);
                if (parcel.readInt() == 0) {
                    num13 = null;
                } else {
                    String string14 = parcel.readString();
                    if (!string14.equals("USER_SELECTED_LOCAL_IMAGE")) {
                        throw AnonymousClass001.A0L(string14);
                    }
                    num13 = C0RG.A00;
                }
                switcherCategorizedNotifMap = new ImagineCanvasParams(enumC77263iLValueOf, (ImageAspectRatio) C18O.A07(parcel, ImagineCanvasParams.class), imagineSource, enumC39783IuqValueOf, metaAILoggingParams, num13, parcel.readInt() == 0 ? null : AbstractC41138Jcn.A00(parcel.readString()), string8, string9, string10, string11, string12, string13, parcel.readString(), parcel.readString(), parcel.readString(), arrayListA0u2, zA1S3, zA1S4, zA1S5, zA1S6, C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 27:
                C24750yX.A0G(parcel, 0);
                ImagineSource imagineSource2 = (ImagineSource) C18O.A07(parcel, ImagineCreateParams.class);
                String string15 = parcel.readString();
                PromptParams promptParams = (PromptParams) C18O.A07(parcel, ImagineCreateParams.class);
                boolean zA1S7 = C18P.A1S(parcel);
                boolean zA1S8 = C18P.A1S(parcel);
                boolean zA1S9 = C18P.A1S(parcel);
                boolean zA1S10 = C18P.A1S(parcel);
                boolean zA1S11 = C18P.A1S(parcel);
                Integer numA00 = AbstractC41138Jcn.A00(parcel.readString());
                ImageAspectRatio imageAspectRatio = (ImageAspectRatio) C18O.A07(parcel, ImagineCreateParams.class);
                ImagineFeature imagineFeature = (ImagineFeature) C18O.A07(parcel, ImagineCreateParams.class);
                String string16 = parcel.readString();
                String string17 = parcel.readString();
                String string18 = parcel.readString();
                boolean zA1S12 = C18P.A1S(parcel);
                String string19 = parcel.readString();
                String string20 = parcel.readString();
                String string21 = parcel.readString();
                EnumC77263iL enumC77263iLValueOf2 = parcel.readInt() == 0 ? null : EnumC77263iL.valueOf(parcel.readString());
                MetaAILoggingParams metaAILoggingParams2 = (MetaAILoggingParams) C18O.A07(parcel, ImagineCreateParams.class);
                boolean zA1S13 = C18P.A1S(parcel);
                boolean zA1S14 = C18P.A1S(parcel);
                boolean zA1S15 = C18P.A1S(parcel);
                PopoverParams popoverParams = (PopoverParams) C18O.A07(parcel, ImagineCreateParams.class);
                int i25 = parcel.readInt();
                MediaEditParams mediaEditParams = (MediaEditParams) C18O.A07(parcel, ImagineCreateParams.class);
                boolean zA1S16 = C18P.A1S(parcel);
                boolean zA1S17 = C18P.A1S(parcel);
                boolean zA1S18 = C18P.A1S(parcel);
                boolean zA1S19 = C18P.A1S(parcel);
                String string22 = parcel.readString();
                String string23 = parcel.readString();
                if (string23.equals("None")) {
                    num11 = C0RG.A00;
                } else {
                    if (!string23.equals("MEmuPregen")) {
                        throw AnonymousClass001.A0L(string23);
                    }
                    num11 = C0RG.A01;
                }
                CharSequence charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
                boolean zA1S20 = C18P.A1S(parcel);
                String string24 = parcel.readString();
                if (string24.equals("Never")) {
                    num12 = C0RG.A00;
                } else if (string24.equals("MEmu")) {
                    num12 = C0RG.A01;
                } else {
                    if (!string24.equals("MEmuCleared")) {
                        throw AnonymousClass001.A0L(string24);
                    }
                    num12 = C0RG.A0C;
                }
                switcherCategorizedNotifMap = new ImagineCreateParams(enumC77263iLValueOf2, (EntrypointContextParams) (parcel.readInt() == 0 ? null : EntrypointContextParams.CREATOR.createFromParcel(parcel)), (MEmuClientInteractionParams) (parcel.readInt() == 0 ? null : MEmuClientInteractionParams.CREATOR.createFromParcel(parcel)), imageAspectRatio, imagineFeature, imagineSource2, mediaEditParams, popoverParams, promptParams, metaAILoggingParams2, parcel.readInt() != 0 ? EnumC39908Iwr.valueOf(parcel.readString()) : null, charSequence, numA00, num11, num12, string15, string16, string17, string18, string19, string20, string21, string22, i25, zA1S7, zA1S8, zA1S9, zA1S10, zA1S11, zA1S12, zA1S13, zA1S14, zA1S15, zA1S16, zA1S17, zA1S18, zA1S19, zA1S20, C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 28:
                EnumC40037IzD enumC40037IzDValueOf = ECI.A01(parcel) == 0 ? null : EnumC40037IzD.valueOf(parcel.readString());
                EnumC40058IzY enumC40058IzYValueOf = parcel.readInt() == 0 ? null : EnumC40058IzY.valueOf(parcel.readString());
                EnumC77263iL enumC77263iLValueOf3 = parcel.readInt() != 0 ? EnumC77263iL.valueOf(parcel.readString()) : null;
                String string25 = parcel.readString();
                MEmuClientInteractionParams mEmuClientInteractionParams = new MEmuClientInteractionParams();
                mEmuClientInteractionParams.A01 = enumC40037IzDValueOf;
                mEmuClientInteractionParams.A02 = enumC40058IzYValueOf;
                mEmuClientInteractionParams.A00 = enumC77263iLValueOf3;
                mEmuClientInteractionParams.A03 = string25;
                fXAccessLibraryDeviceRequestItem = mEmuClientInteractionParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 29:
                String strA152 = AbstractC165627oS.A15(parcel);
                if (strA152.equals("GENERATED")) {
                    num10 = C0RG.A00;
                } else if (strA152.equals("CREATOR")) {
                    num10 = C0RG.A01;
                } else {
                    if (!strA152.equals("GENERIC")) {
                        throw AnonymousClass001.A0L(strA152);
                    }
                    num10 = C0RG.A0C;
                }
                switcherCategorizedNotifMap = new PromptSummaryData(parcel.readString(), parcel.readString(), num10, parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 30:
                String strA153 = AbstractC165627oS.A15(parcel);
                long j = parcel.readLong();
                String string26 = parcel.readString();
                String string27 = parcel.readString();
                boolean zA1S21 = C18P.A1S(parcel);
                String string28 = parcel.readString();
                C18P.A1J(strA153, string26);
                StoryPromptMetadata storyPromptMetadata = new StoryPromptMetadata();
                storyPromptMetadata.A03 = strA153;
                storyPromptMetadata.A00 = j;
                storyPromptMetadata.A01 = string26;
                storyPromptMetadata.A04 = string27;
                storyPromptMetadata.A05 = zA1S21;
                storyPromptMetadata.A02 = string28;
                fXAccessLibraryDeviceRequestItem = storyPromptMetadata;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 31:
                String strA154 = AbstractC165627oS.A15(parcel);
                if (strA154.equals("CANVAS_IMAGE")) {
                    num9 = C0RG.A00;
                } else if (strA154.equals("CANVAS_IMAGE_MEMU")) {
                    num9 = C0RG.A01;
                } else if (strA154.equals("META_AI_SENT_IMAGE")) {
                    num9 = C0RG.A0C;
                } else if (strA154.equals("META_AI_SENT_MEMU_IMAGE")) {
                    num9 = C0RG.A0N;
                } else if (strA154.equals("USER_SENT_IMAGE_IN_CHAT_THREAD")) {
                    num9 = C0RG.A0Y;
                } else {
                    if (!strA154.equals("USER_SELECTED_LOCAL_IMAGE")) {
                        throw AnonymousClass001.A0L(strA154);
                    }
                    num9 = C0RG.A0j;
                }
                switcherCategorizedNotifMap = new EditCanvasMediaParams((ImageAspectRatio) C18O.A07(parcel, EditCanvasMediaParams.class), (MediaEditE2eeParams) C18O.A07(parcel, EditCanvasMediaParams.class), num9, parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 32:
                C24750yX.A0G(parcel, 0);
                switcherCategorizedNotifMap = new ImagineEditCanvasParams(parcel.readInt() == 0 ? null : EnumC77263iL.valueOf(parcel.readString()), EnumC39955Ixc.valueOf(parcel.readString()), (EditCanvasMediaParams) EditCanvasMediaParams.CREATOR.createFromParcel(parcel), (ImagineSource) C18O.A07(parcel, ImagineEditCanvasParams.class), (MetaAILoggingParams) C18O.A07(parcel, ImagineEditCanvasParams.class), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C24750yX.A0G(parcel, 0);
                switcherCategorizedNotifMap = new FeedbackBadResultParams((ImagineSource) C18O.A07(parcel, FeedbackBadResultParams.class), (ImagineGeneratedMedia) C18O.A07(parcel, FeedbackBadResultParams.class), parcel.readFloat(), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 34:
                EnumC56830SXs enumC56830SXsValueOf = EnumC56830SXs.valueOf(AbstractC165627oS.A15(parcel));
                String string29 = parcel.readString();
                String string30 = parcel.readString();
                String string31 = parcel.readString();
                String string32 = parcel.readString();
                if (string32.equals("NONE")) {
                    num8 = C0RG.A00;
                } else if (string32.equals("CAPTURE_CONSENT")) {
                    num8 = C0RG.A01;
                } else if (string32.equals("LIVE_CAPTURE")) {
                    num8 = C0RG.A0C;
                } else if (string32.equals("EXTENDED_CAPTURE")) {
                    num8 = C0RG.A0N;
                } else {
                    if (!string32.equals("SWAP_ME_CONSENT")) {
                        throw AnonymousClass001.A0L(string32);
                    }
                    num8 = C0RG.A0Y;
                }
                boolean zA1S22 = C18P.A1S(parcel);
                if (parcel.readInt() == 0) {
                    linkedHashMapA0s = null;
                } else {
                    int i26 = parcel.readInt();
                    linkedHashMapA0s = AbstractC22352AkD.A0s(i26);
                    for (int i27 = 0; i27 != i26; i27++) {
                        linkedHashMapA0s.put(parcel.readString(), parcel.readString());
                    }
                }
                switcherCategorizedNotifMap = new ImagineMEmuParams(enumC56830SXsValueOf, parcel.readInt() != 0 ? EnumC56836SXz.valueOf(parcel.readString()) : null, (ImagineSource) C18O.A07(parcel, ImagineMEmuParams.class), num8, string29, string30, string31, parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), linkedHashMapA0s, zA1S22, C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                switcherCategorizedNotifMap = ImageAspectRatio.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 36:
                C24750yX.A0G(parcel, 0);
                switcherCategorizedNotifMap = new ImagineEditParams(parcel.readInt() == 0 ? null : EnumC77263iL.valueOf(parcel.readString()), (ImageAspectRatio) ImageAspectRatio.CREATOR.createFromParcel(parcel), (ImagineFeature) ImagineFeature.CREATOR.createFromParcel(parcel), (ImagineSource) ImagineSource.CREATOR.createFromParcel(parcel), (MediaEditParams) (parcel.readInt() == 0 ? null : MediaEditParams.CREATOR.createFromParcel(parcel)), (PopoverParams) (parcel.readInt() == 0 ? null : PopoverParams.CREATOR.createFromParcel(parcel)), (PromptParams) (parcel.readInt() == 0 ? null : PromptParams.CREATOR.createFromParcel(parcel)), (MetaAILoggingParams) C18O.A07(parcel, ImagineEditParams.class), parcel.readInt() != 0 ? EnumC39908Iwr.valueOf(parcel.readString()) : null, AbstractC41138Jcn.A00(parcel.readString()), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                switcherCategorizedNotifMap = ImagineFeature.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                switcherCategorizedNotifMap = ImagineSource.valueOf(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                switcherCategorizedNotifMap = new MediaEditE2eeAttachment(ECJ.A0b(parcel), AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readLong());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C24750yX.A0G(parcel, 0);
                Long lA0b = ECJ.A0b(parcel);
                MediaEditE2eeAttachment mediaEditE2eeAttachment = (MediaEditE2eeAttachment) MediaEditE2eeAttachment.CREATOR.createFromParcel(parcel);
                C24750yX.A0G(mediaEditE2eeAttachment, 2);
                MediaEditE2eeParams mediaEditE2eeParams = new MediaEditE2eeParams();
                mediaEditE2eeParams.A01 = lA0b;
                mediaEditE2eeParams.A00 = mediaEditE2eeAttachment;
                fXAccessLibraryDeviceRequestItem = mediaEditE2eeParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                String strA155 = AbstractC165627oS.A15(parcel);
                String string33 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                boolean zA1S23 = C18P.A1S(parcel);
                String string34 = parcel.readString();
                Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(C18P.A1S(parcel));
                String string35 = parcel.readString();
                Integer numA0W = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                Integer numA0W2 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                String string36 = parcel.readString();
                if (string36.equals("EDIT_BACKDROP_PREGEN_IMAGE")) {
                    num6 = C0RG.A00;
                } else if (string36.equals("EDIT_BACKDROP_INITIAL_PROMPT")) {
                    num6 = C0RG.A01;
                } else if (string36.equals("V2V")) {
                    num6 = C0RG.A0C;
                } else {
                    if (!string36.equals("OTHER")) {
                        throw AnonymousClass001.A0L(string36);
                    }
                    num6 = C0RG.A0N;
                }
                String string37 = parcel.readString();
                if (string37.equals("IMAGINE")) {
                    num7 = C0RG.A00;
                } else if (string37.equals("MEMU")) {
                    num7 = C0RG.A01;
                } else {
                    if (!string37.equals("OTHER")) {
                        throw AnonymousClass001.A0L(string37);
                    }
                    num7 = C0RG.A0C;
                }
                switcherCategorizedNotifMap = new MediaEditParams((MediaEditE2eeParams) (parcel.readInt() != 0 ? MediaEditE2eeParams.CREATOR.createFromParcel(parcel) : null), boolValueOf, numA0W, numA0W2, num6, num7, strA155, string33, string34, string35, parcel.readString(), parcel.readString(), parcel.readString(), arrayListCreateStringArrayList, zA1S23, C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C24750yX.A0G(parcel, 0);
                boolean zA1S24 = C18P.A1S(parcel);
                SpannableString spannableString = (SpannableString) parcel.readValue(PopoverParams.class.getClassLoader());
                C24750yX.A0G(spannableString, 2);
                PopoverParams popoverParams2 = new PopoverParams();
                popoverParams2.A01 = zA1S24;
                popoverParams2.A00 = spannableString;
                fXAccessLibraryDeviceRequestItem = popoverParams2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                switcherCategorizedNotifMap = new PromptParams(AbstractC165627oS.A15(parcel), parcel.readString(), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 44:
                String strA156 = AbstractC165627oS.A15(parcel);
                String string38 = parcel.readString();
                String string39 = parcel.readString();
                boolean zA1S25 = C18P.A1S(parcel);
                C18P.A1I(strA156, string38);
                CreatorAttribution creatorAttribution = new CreatorAttribution();
                creatorAttribution.A00 = strA156;
                creatorAttribution.A01 = string38;
                creatorAttribution.A02 = string39;
                creatorAttribution.A03 = zA1S25;
                fXAccessLibraryDeviceRequestItem = creatorAttribution;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 45:
                C24750yX.A0G(parcel, 0);
                ImagineError imagineError = (ImagineError) C18O.A07(parcel, EditSuggestionResponse.Failure.class);
                C24750yX.A0G(imagineError, 1);
                EditSuggestionResponse.Failure failure = new EditSuggestionResponse.Failure();
                failure.A00 = imagineError;
                fXAccessLibraryDeviceRequestItem = failure;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 46:
                ECH.A1B(parcel);
                switcherCategorizedNotifMap = EditSuggestionResponse.Loading.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 47:
                String strA157 = AbstractC165627oS.A15(parcel);
                C24750yX.A0G(strA157, 1);
                EditSuggestionResponse.Success success = new EditSuggestionResponse.Success();
                success.A00 = strA157;
                fXAccessLibraryDeviceRequestItem = success;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                String strA158 = AbstractC165627oS.A15(parcel);
                ImagineError.Cancelled cancelled = new ImagineError.Cancelled();
                cancelled.A00 = strA158;
                fXAccessLibraryDeviceRequestItem = cancelled;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 49:
                C24750yX.A0G(parcel, 0);
                Throwable th = (Throwable) parcel.readSerializable();
                ImagineError.GraphQLFailure graphQLFailure = new ImagineError.GraphQLFailure();
                graphQLFailure.A00 = th;
                fXAccessLibraryDeviceRequestItem = graphQLFailure;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                String strA159 = AbstractC165627oS.A15(parcel);
                boolean zA1S26 = C18P.A1S(parcel);
                ImagineError.IgnoreMEmu ignoreMEmu = new ImagineError.IgnoreMEmu();
                ignoreMEmu.A00 = strA159;
                ignoreMEmu.A01 = zA1S26;
                fXAccessLibraryDeviceRequestItem = ignoreMEmu;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 51:
                switcherCategorizedNotifMap = new ImagineError.InvalidResponse(AbstractC165627oS.A15(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 52:
                String strA1510 = AbstractC165627oS.A15(parcel);
                ImagineError.NoMEmuProfile noMEmuProfile = new ImagineError.NoMEmuProfile();
                noMEmuProfile.A00 = strA1510;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = noMEmuProfile;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 53:
                switcherCategorizedNotifMap = new ImagineError.Unknown(AbstractC165627oS.A15(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 54:
                String strA1511 = AbstractC165627oS.A15(parcel);
                String string40 = parcel.readString();
                String string41 = parcel.readString();
                String string42 = parcel.readString();
                String string43 = parcel.readString();
                String string44 = parcel.readString();
                EnumC39826IvX enumC39826IvXValueOf = EnumC39826IvX.valueOf(parcel.readString());
                C03R c03r = (C03R) parcel.readSerializable();
                EnumC40013Iyc enumC40013IycValueOf = EnumC40013Iyc.valueOf(parcel.readString());
                String string45 = parcel.readString();
                String string46 = parcel.readString();
                PromptSummaryData promptSummaryData = (PromptSummaryData) C18O.A07(parcel, ImagineGeneratedMedia.class);
                SuggestionsPromptMetadata suggestionsPromptMetadata = (SuggestionsPromptMetadata) (parcel.readInt() == 0 ? null : SuggestionsPromptMetadata.CREATOR.createFromParcel(parcel));
                boolean zA1S27 = C18P.A1S(parcel);
                String string47 = parcel.readString();
                String string48 = parcel.readString();
                Boolean boolValueOf2 = parcel.readInt() != 0 ? Boolean.valueOf(C18P.A1S(parcel)) : null;
                int i28 = parcel.readInt();
                ArrayList arrayListA0u16 = AnonymousClass001.A0u(i28);
                int iA018 = 0;
                while (iA018 != i28) {
                    iA018 = C18O.A01(parcel, ImagineGeneratedMedia.class.getClassLoader(), arrayListA0u16, iA018);
                }
                switcherCategorizedNotifMap = new ImagineGeneratedMedia(enumC39826IvXValueOf, enumC40013IycValueOf, promptSummaryData, (MediaEditE2eeParams) C18O.A07(parcel, ImagineGeneratedMedia.class), suggestionsPromptMetadata, boolValueOf2, strA1511, string40, string41, string42, string43, string44, string45, string46, string47, string48, parcel.readString(), parcel.readString(), arrayListA0u16, c03r, zA1S27, C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 55:
                String strA1512 = AbstractC165627oS.A15(parcel);
                String string49 = parcel.readString();
                String string50 = parcel.readString();
                EnumC39849Ivu enumC39849IvuValueOf = EnumC39849Ivu.valueOf(parcel.readString());
                EnumC39826IvX enumC39826IvXValueOf2 = parcel.readInt() == 0 ? null : EnumC39826IvX.valueOf(parcel.readString());
                boolean zA1S28 = C18P.A1S(parcel);
                String string51 = parcel.readString();
                String string52 = parcel.readString();
                CreatorAttribution creatorAttribution2 = (CreatorAttribution) (parcel.readInt() == 0 ? null : CreatorAttribution.CREATOR.createFromParcel(parcel));
                Object objCreateFromParcel = parcel.readInt() != 0 ? SuggestionsPromptMetadata.CREATOR.createFromParcel(parcel) : null;
                boolean zA1S29 = C18P.A1S(parcel);
                String string53 = parcel.readString();
                EnumC39996IyL enumC39996IyLValueOf = EnumC39996IyL.valueOf(parcel.readString());
                String string54 = parcel.readString();
                AbstractC165637oT.A1P(strA1512, string49, enumC39849IvuValueOf);
                AbstractC22357AkI.A1Q(string53, 12, enumC39996IyLValueOf);
                ImagineSuggestion imagineSuggestion = new ImagineSuggestion();
                imagineSuggestion.A08 = strA1512;
                imagineSuggestion.A05 = string49;
                imagineSuggestion.A07 = string50;
                imagineSuggestion.A03 = enumC39849IvuValueOf;
                imagineSuggestion.A00 = enumC39826IvXValueOf2;
                imagineSuggestion.A0D = zA1S28;
                imagineSuggestion.A0A = string51;
                imagineSuggestion.A0B = string52;
                imagineSuggestion.A02 = creatorAttribution2;
                imagineSuggestion.A04 = (SuggestionsPromptMetadata) objCreateFromParcel;
                imagineSuggestion.A0C = zA1S29;
                imagineSuggestion.A06 = string53;
                imagineSuggestion.A01 = enumC39996IyLValueOf;
                imagineSuggestion.A09 = string54;
                fXAccessLibraryDeviceRequestItem = imagineSuggestion;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                String strA1513 = AbstractC165627oS.A15(parcel);
                String string55 = parcel.readString();
                int iA023 = 0;
                boolean zA1N = AnonymousClass001.A1N(parcel.readInt());
                int i29 = parcel.readInt();
                ArrayList arrayListA0u17 = AnonymousClass001.A0u(i29);
                int iA024 = 0;
                while (iA024 != i29) {
                    iA024 = ECI.A02(parcel, ImagineSuggestion.CREATOR, arrayListA0u17, iA024);
                }
                int i30 = parcel.readInt();
                ArrayList arrayListA0u18 = AnonymousClass001.A0u(i30);
                while (iA023 != i30) {
                    iA023 = ECI.A02(parcel, ImagineSuggestion.CREATOR, arrayListA0u18, iA023);
                }
                switcherCategorizedNotifMap = new SpotlightItem(strA1513, string55, arrayListA0u17, arrayListA0u18, zA1N);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 57:
                String strA1514 = AbstractC165627oS.A15(parcel);
                Long lA0b2 = ECJ.A0b(parcel);
                String string56 = parcel.readString();
                String string57 = parcel.readString();
                String string58 = parcel.readString();
                boolean zA1S30 = C18P.A1S(parcel);
                String string59 = parcel.readString();
                SuggestionsPromptMetadata suggestionsPromptMetadata2 = new SuggestionsPromptMetadata();
                suggestionsPromptMetadata2.A04 = strA1514;
                suggestionsPromptMetadata2.A00 = lA0b2;
                suggestionsPromptMetadata2.A02 = string56;
                suggestionsPromptMetadata2.A05 = string57;
                suggestionsPromptMetadata2.A01 = string58;
                suggestionsPromptMetadata2.A06 = zA1S30;
                suggestionsPromptMetadata2.A03 = string59;
                fXAccessLibraryDeviceRequestItem = suggestionsPromptMetadata2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 58:
                String strA1515 = AbstractC165627oS.A15(parcel);
                String string60 = parcel.readString();
                String string61 = parcel.readString();
                String string62 = parcel.readString();
                if (string62.equals("Complete")) {
                    num5 = C0RG.A00;
                } else if (string62.equals("Failed")) {
                    num5 = C0RG.A01;
                } else if (string62.equals("FailedIntegrity")) {
                    num5 = C0RG.A0C;
                } else if (string62.equals("Pending")) {
                    num5 = C0RG.A0N;
                } else if (string62.equals("Running")) {
                    num5 = C0RG.A0Y;
                } else if (string62.equals("AwaitingEnqueue")) {
                    num5 = C0RG.A0j;
                } else if (string62.equals("FailedRateLimit")) {
                    num5 = C0RG.A0u;
                } else {
                    if (!string62.equals("Unknown")) {
                        throw AnonymousClass001.A0L(string62);
                    }
                    num5 = C0RG.A15;
                }
                switcherCategorizedNotifMap = new ImagineVideoGeneration(num5, strA1515, string60, string61, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readLong(), parcel.readLong());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 59:
                C24750yX.A0G(parcel, 0);
                switcherCategorizedNotifMap = new ImagineVideoParams(EnumC39955Ixc.valueOf(parcel.readString()), (ImagineSource) C18O.A07(parcel, ImagineVideoParams.class), (ImagineVideoParams.StartingAsset) C18O.A07(parcel, ImagineVideoParams.class), parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 60:
                C24750yX.A0G(parcel, 0);
                Uri uri = (Uri) C18O.A07(parcel, ImagineVideoParams.StartingAsset.UserImage.class);
                C24750yX.A0G(uri, 1);
                ImagineVideoParams.StartingAsset.UserImage userImage = new ImagineVideoParams.StartingAsset.UserImage();
                userImage.A00 = uri;
                fXAccessLibraryDeviceRequestItem = userImage;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 61:
                C24750yX.A0G(parcel, 0);
                Uri uri2 = (Uri) C18O.A07(parcel, ImagineVideoParams.StartingAsset.UserVideo.class);
                C24750yX.A0G(uri2, 1);
                ImagineVideoParams.StartingAsset.UserVideo userVideo = new ImagineVideoParams.StartingAsset.UserVideo();
                userVideo.A00 = uri2;
                fXAccessLibraryDeviceRequestItem = userVideo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 62:
                String strA1516 = AbstractC165627oS.A15(parcel);
                C24750yX.A0G(strA1516, 1);
                ImagineVideoParams.StartingAsset.VideoGenEnt videoGenEnt = new ImagineVideoParams.StartingAsset.VideoGenEnt();
                videoGenEnt.A00 = strA1516;
                fXAccessLibraryDeviceRequestItem = videoGenEnt;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                String strA1517 = AbstractC165627oS.A15(parcel);
                String string63 = parcel.readString();
                String string64 = parcel.readString();
                boolean zA1S31 = C18P.A1S(parcel);
                String string65 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
                String string66 = parcel.readString();
                String string67 = parcel.readString();
                String string68 = parcel.readString();
                boolean zA1S32 = C18P.A1S(parcel);
                String string69 = parcel.readString();
                String string70 = parcel.readString();
                String string71 = parcel.readString();
                int i31 = parcel.readInt();
                int i32 = parcel.readInt();
                boolean zA1S33 = C18P.A1S(parcel);
                String string72 = parcel.readString();
                Integer numA0W3 = parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel);
                Integer numA0W4 = parcel.readInt() != 0 ? AbstractC93744aC.A0W(parcel) : null;
                String string73 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList3 = parcel.createStringArrayList();
                Integer numA002 = AbstractC41140Jcp.A00(parcel.readString());
                C18P.A1J(strA1517, string64);
                AbstractC22361AkM.A0z(6, arrayListCreateStringArrayList2, string66, string67);
                AbstractC165617oR.A1W(string69, 11, string70);
                C24750yX.A0G(numA002, 22);
                ImagineVideoResponse.OptimisticGenerate optimisticGenerate = new ImagineVideoResponse.OptimisticGenerate();
                optimisticGenerate.A07 = strA1517;
                optimisticGenerate.A06 = string63;
                optimisticGenerate.A08 = string64;
                optimisticGenerate.A0K = zA1S31;
                optimisticGenerate.A0C = string65;
                optimisticGenerate.A0H = arrayListCreateStringArrayList2;
                optimisticGenerate.A0G = string66;
                optimisticGenerate.A05 = string67;
                optimisticGenerate.A0E = string68;
                optimisticGenerate.A0J = zA1S32;
                optimisticGenerate.A0B = string69;
                optimisticGenerate.A09 = string70;
                optimisticGenerate.A0A = string71;
                optimisticGenerate.A01 = i31;
                optimisticGenerate.A00 = i32;
                optimisticGenerate.A0L = zA1S33;
                optimisticGenerate.A0D = string72;
                optimisticGenerate.A03 = numA0W3;
                optimisticGenerate.A02 = numA0W4;
                optimisticGenerate.A0F = string73;
                optimisticGenerate.A0I = arrayListCreateStringArrayList3;
                optimisticGenerate.A04 = numA002;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = optimisticGenerate;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 64:
                String strA1518 = AbstractC165627oS.A15(parcel);
                String string74 = parcel.readString();
                String string75 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList4 = parcel.createStringArrayList();
                String string76 = parcel.readString();
                String string77 = parcel.readString();
                String string78 = parcel.readString();
                boolean zA1S34 = C18P.A1S(parcel);
                String string79 = parcel.readString();
                boolean zA1S35 = C18P.A1S(parcel);
                Integer numA003 = AbstractC41140Jcp.A00(parcel.readString());
                String string80 = parcel.readString();
                int i33 = parcel.readInt();
                int i34 = parcel.readInt();
                String string81 = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList5 = parcel.createStringArrayList();
                AbstractC22363AkO.A1U(strA1518, string74, string75, arrayListCreateStringArrayList4);
                AbstractC22360AkL.A1P(string77, string78);
                AbstractC165617oR.A1V(string79, 9, numA003);
                ImagineVideoResponse.OptimisticReEdit optimisticReEdit = new ImagineVideoResponse.OptimisticReEdit();
                optimisticReEdit.A05 = strA1518;
                optimisticReEdit.A04 = string74;
                optimisticReEdit.A08 = string75;
                optimisticReEdit.A0C = arrayListCreateStringArrayList4;
                optimisticReEdit.A0B = string76;
                optimisticReEdit.A09 = string77;
                optimisticReEdit.A03 = string78;
                optimisticReEdit.A0E = zA1S34;
                optimisticReEdit.A06 = string79;
                optimisticReEdit.A0F = zA1S35;
                optimisticReEdit.A02 = numA003;
                optimisticReEdit.A07 = string80;
                optimisticReEdit.A01 = i33;
                optimisticReEdit.A00 = i34;
                optimisticReEdit.A0A = string81;
                optimisticReEdit.A0D = arrayListCreateStringArrayList5;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = optimisticReEdit;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 65:
                String strA1519 = AbstractC165627oS.A15(parcel);
                String string82 = parcel.readString();
                C18P.A1I(strA1519, string82);
                ImagineVideoResponse.SelectPromptPieceResult selectPromptPieceResult = new ImagineVideoResponse.SelectPromptPieceResult();
                selectPromptPieceResult.A01 = strA1519;
                selectPromptPieceResult.A00 = string82;
                fXAccessLibraryDeviceRequestItem = selectPromptPieceResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 66:
                C24750yX.A0G(parcel, 0);
                ImagineVideoGeneration imagineVideoGeneration = (ImagineVideoGeneration) ImagineVideoGeneration.CREATOR.createFromParcel(parcel);
                C24750yX.A0G(imagineVideoGeneration, 1);
                ImagineVideoResponse.Success success2 = new ImagineVideoResponse.Success();
                success2.A00 = imagineVideoGeneration;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = success2;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 67:
                C24750yX.A0G(parcel, 0);
                File file = (File) parcel.readSerializable();
                C24750yX.A0G(file, 1);
                ImagineVideoResponse.TrimResult trimResult = new ImagineVideoResponse.TrimResult();
                trimResult.A00 = file;
                fXAccessLibraryDeviceRequestItem = trimResult;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 68:
                C24750yX.A0G(parcel, 0);
                Task task = (Task) C18O.A07(parcel, ContextualTaskParams.class);
                long j2 = parcel.readLong();
                int iA025 = 0;
                boolean zA1N2 = AnonymousClass001.A1N(parcel.readInt());
                long j3 = parcel.readLong();
                int i35 = parcel.readInt();
                int i36 = parcel.readInt();
                ArrayList arrayListA0u19 = AnonymousClass001.A0u(i36);
                while (iA025 != i36) {
                    iA025 = ECI.A02(parcel, Message.CREATOR, arrayListA0u19, iA025);
                }
                String string83 = parcel.readString();
                C24750yX.A0G(task, 1);
                ContextualTaskParams contextualTaskParams = new ContextualTaskParams();
                contextualTaskParams.A03 = task;
                contextualTaskParams.A01 = j2;
                contextualTaskParams.A07 = zA1N2;
                contextualTaskParams.A02 = j3;
                contextualTaskParams.A00 = i35;
                contextualTaskParams.A06 = arrayListA0u19;
                contextualTaskParams.A05 = string83;
                contextualTaskParams.A04 = C0RG.A1O;
                fXAccessLibraryDeviceRequestItem = contextualTaskParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 69:
                String strA1520 = AbstractC165627oS.A15(parcel);
                String string84 = parcel.readString();
                long j4 = parcel.readLong();
                C18P.A1I(strA1520, string84);
                Message message = new Message();
                message.A02 = strA1520;
                message.A01 = string84;
                message.A00 = j4;
                fXAccessLibraryDeviceRequestItem = message;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 70:
                ECH.A1B(parcel);
                switcherCategorizedNotifMap = Task.AnalyzeMessages.A00;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 71:
                String strA1521 = AbstractC165627oS.A15(parcel);
                C24750yX.A0G(strA1521, 1);
                Task.MetaAI metaAI = new Task.MetaAI();
                ((Task) metaAI).A00 = "Meta AI";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                metaAI.A00 = strA1521;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = metaAI;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 72:
                String strA1522 = AbstractC165627oS.A15(parcel);
                long j5 = parcel.readLong();
                C24750yX.A0G(strA1522, 1);
                PeopleSummaryParams peopleSummaryParams = new PeopleSummaryParams();
                peopleSummaryParams.A02 = strA1522;
                peopleSummaryParams.A00 = j5;
                peopleSummaryParams.A01 = C0RG.A02;
                fXAccessLibraryDeviceRequestItem = peopleSummaryParams;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 73:
                String strA1523 = AbstractC165627oS.A15(parcel);
                String string85 = parcel.readString();
                int i37 = parcel.readInt();
                ArrayList arrayListA0u20 = AnonymousClass001.A0u(i37);
                int iA026 = 0;
                while (iA026 != i37) {
                    iA026 = ECI.A02(parcel, MetaAiPsiMessageModel.CREATOR, arrayListA0u20, iA026);
                }
                C18P.A1I(strA1523, string85);
                MetaAIPsiConversationModel metaAIPsiConversationModel = new MetaAIPsiConversationModel();
                metaAIPsiConversationModel.A00 = strA1523;
                metaAIPsiConversationModel.A01 = string85;
                metaAIPsiConversationModel.A02 = arrayListA0u20;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = metaAIPsiConversationModel;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 74:
                C24750yX.A0G(parcel, 0);
                ArrayList<String> arrayListCreateStringArrayList6 = parcel.createStringArrayList();
                ArrayList<String> arrayListCreateStringArrayList7 = parcel.createStringArrayList();
                String string86 = parcel.readString();
                if (parcel.readInt() == 0) {
                    arrayListA0u = null;
                } else {
                    int i38 = parcel.readInt();
                    arrayListA0u = AnonymousClass001.A0u(i38);
                    int iA027 = 0;
                    while (iA027 != i38) {
                        iA027 = ECI.A02(parcel, MetaAIPsiConversationModel.CREATOR, arrayListA0u, iA027);
                    }
                }
                MetaAIPsiQueryModel metaAIPsiQueryModel = new MetaAIPsiQueryModel();
                metaAIPsiQueryModel.A03 = arrayListCreateStringArrayList6;
                metaAIPsiQueryModel.A01 = arrayListCreateStringArrayList7;
                metaAIPsiQueryModel.A00 = string86;
                metaAIPsiQueryModel.A02 = arrayListA0u;
                fXAccessLibraryDeviceRequestItem = metaAIPsiQueryModel;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 75:
                switcherCategorizedNotifMap = new MetaAiPsiMessageModel(AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 76:
                String strA1524 = AbstractC165627oS.A15(parcel);
                String string87 = parcel.readString();
                String string88 = parcel.readString();
                String string89 = parcel.readString();
                if (parcel.readInt() == 0) {
                    num4 = null;
                } else {
                    String string90 = parcel.readString();
                    if (string90.equals("PORTRAIT")) {
                        num4 = C0RG.A00;
                    } else {
                        if (!string90.equals("SQUARE")) {
                            throw AnonymousClass001.A0L(string90);
                        }
                        num4 = C0RG.A01;
                    }
                }
                C18P.A1I(strA1524, string87);
                FeedbackMedia feedbackMedia = new FeedbackMedia();
                feedbackMedia.A02 = strA1524;
                feedbackMedia.A01 = string87;
                feedbackMedia.A03 = string88;
                feedbackMedia.A04 = string89;
                feedbackMedia.A00 = num4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = feedbackMedia;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 77:
                String strA1525 = AbstractC165627oS.A15(parcel);
                if (strA1525.equals("TEXT")) {
                    num3 = C0RG.A00;
                } else if (strA1525.equals("IMAGE")) {
                    num3 = C0RG.A01;
                } else {
                    if (!strA1525.equals("VIDEO")) {
                        throw AnonymousClass001.A0L(strA1525);
                    }
                    num3 = C0RG.A0C;
                }
                switcherCategorizedNotifMap = new FeedbackSuggestionPreviewState((FeedbackMedia) (parcel.readInt() == 0 ? null : FeedbackMedia.CREATOR.createFromParcel(parcel)), num3, parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 78:
                switcherCategorizedNotifMap = new FeedbackBadOption(EnumC39840Ivl.valueOf(parcel.readString()), ECI.A01(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 79:
                C24750yX.A0G(parcel, 0);
                Bundle bundle = parcel.readBundle(C18O.A0Q(C41195Jdj.A00));
                if (bundle == null) {
                    throw AnonymousClass001.A0P("No Bundle found for FoaUserSession contained in the given Parcel.");
                }
                FbUserSession fbUserSessionA00 = C3D8.A00(bundle);
                if (fbUserSessionA00 == null) {
                    throw AnonymousClass001.A0P("No FoaUserSession found in the Bundle of given Parcel.");
                }
                String string91 = parcel.readString();
                if (string91.equals("REASON")) {
                    num2 = C0RG.A00;
                } else {
                    if (!string91.equals("FEEDBACK")) {
                        throw AnonymousClass001.A0L(string91);
                    }
                    num2 = C0RG.A01;
                }
                FeedbackSuggestionPreviewState feedbackSuggestionPreviewState = (FeedbackSuggestionPreviewState) C18O.A07(parcel, FeedbackFragmentArgs.class);
                int i39 = parcel.readInt();
                ArrayList arrayListA0u21 = AnonymousClass001.A0u(i39);
                int iA019 = 0;
                while (iA019 != i39) {
                    iA019 = C18O.A01(parcel, FeedbackFragmentArgs.class.getClassLoader(), arrayListA0u21, iA019);
                }
                switcherCategorizedNotifMap = new FeedbackFragmentArgs(fbUserSessionA00, feedbackSuggestionPreviewState, num2, parcel.readInt() == 0 ? null : AbstractC93744aC.A0W(parcel), arrayListA0u21);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 80:
                switcherCategorizedNotifMap = new MetaAILoggingParams(EnumC40066Izg.valueOf(parcel.readString()), parcel.readInt() == 0 ? null : EnumC77263iL.valueOf(parcel.readString()), AbstractC165627oS.A15(parcel), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 81:
                C24750yX.A0G(parcel, 0);
                MetaAINuxUiConfig metaAINuxUiConfig = (MetaAINuxUiConfig) MetaAINuxUiConfig.CREATOR.createFromParcel(parcel);
                boolean zA1S36 = C18P.A1S(parcel);
                boolean zA1S37 = C18P.A1S(parcel);
                EnumC39908Iwr enumC39908IwrValueOf = EnumC39908Iwr.valueOf(parcel.readString());
                String string92 = parcel.readString();
                String string93 = parcel.readString();
                MetaAILoggingParams metaAILoggingParams3 = (MetaAILoggingParams) C18O.A07(parcel, MetaAINuxArgs.class);
                String string94 = parcel.readString();
                if (string94.equals("NONE")) {
                    num = C0RG.A00;
                } else if (string94.equals("ICON")) {
                    num = C0RG.A01;
                } else {
                    if (!string94.equals("VIDEO")) {
                        throw AnonymousClass001.A0L(string94);
                    }
                    num = C0RG.A0C;
                }
                switcherCategorizedNotifMap = new MetaAINuxArgs(metaAILoggingParams3, enumC39908IwrValueOf, metaAINuxUiConfig, num, string92, string93, zA1S36, zA1S37, C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 82:
                C24750yX.A0G(parcel, 0);
                switcherCategorizedNotifMap = new MetaAINuxUiConfig(parcel.readString(), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel), C18P.A1S(parcel));
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 83:
                AuthorizationRequest authorizationRequest = new AuthorizationRequest();
                authorizationRequest.A02 = parcel.readString();
                authorizationRequest.A04 = parcel.readString();
                authorizationRequest.A03 = parcel.readString();
                authorizationRequest.A05 = parcel.readString();
                authorizationRequest.A08 = parcel.createStringArray();
                authorizationRequest.A07 = AbstractC93754aD.A1R(parcel.readByte());
                authorizationRequest.A06 = AnonymousClass001.A0w();
                authorizationRequest.A01 = parcel.readString();
                authorizationRequest.A00 = (PKCEInformation) C18O.A07(parcel, PKCEInformation.class);
                Bundle bundle2 = parcel.readBundle(C18O.A0Q(authorizationRequest));
                Iterator<String> it = bundle2.keySet().iterator();
                while (it.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it);
                    authorizationRequest.A06.put(strA0h, bundle2.getString(strA0h));
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                return authorizationRequest;
            case 84:
                AuthorizationResponse authorizationResponse = new AuthorizationResponse();
                authorizationResponse.A00 = parcel.readInt();
                authorizationResponse.A04 = parcel.readString();
                authorizationResponse.A06 = parcel.readString();
                authorizationResponse.A02 = parcel.readString();
                authorizationResponse.A03 = parcel.readString();
                authorizationResponse.A01 = C0RG.A00(5)[parcel.readInt()];
                authorizationResponse.A05 = parcel.readString();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                return authorizationResponse;
            case 85:
                PKCEInformation pKCEInformation2 = new PKCEInformation();
                pKCEInformation2.A02 = parcel.readString();
                pKCEInformation2.A00 = parcel.readString();
                pKCEInformation2.A01 = parcel.readString();
                pKCEInformation = pKCEInformation2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 86:
                String strA1526 = AbstractC165627oS.A15(parcel);
                if (strA1526 == null) {
                    strA1526 = "";
                }
                String string95 = parcel.readString();
                if (string95 == null) {
                    string95 = "";
                }
                String string96 = parcel.readString();
                if (string96 == null) {
                    string96 = "";
                }
                String string97 = parcel.readString();
                if (string97 == null) {
                    string97 = "";
                }
                String string98 = parcel.readString();
                if (string98 == null) {
                    string98 = "";
                }
                switcherCategorizedNotifMap = new FxCalAccount(strA1526, string95, string96, string97, string98);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 87:
                C24750yX.A0G(parcel, 0);
                List listCreateTypedArrayList = parcel.createTypedArrayList(FXAccessLibraryDeviceRequestItem.CREATOR);
                if (listCreateTypedArrayList == null) {
                    listCreateTypedArrayList = C17700kr.A00;
                }
                FXAccessLibraryDeviceRequest fXAccessLibraryDeviceRequest = new FXAccessLibraryDeviceRequest();
                fXAccessLibraryDeviceRequest.A00 = listCreateTypedArrayList;
                fXAccessLibraryDeviceRequestItem = fXAccessLibraryDeviceRequest;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 88:
                C24750yX.A0G(parcel, 0);
                FXAccessLibraryDeviceRequestItem fXAccessLibraryDeviceRequestItem2 = new FXAccessLibraryDeviceRequestItem();
                String string99 = parcel.readString();
                String string100 = parcel.readString();
                String string101 = parcel.readString();
                if (string99 == null || string100 == null || string101 == null) {
                    throw new ParcelFormatException("Did not find expected field");
                }
                fXAccessLibraryDeviceRequestItem2.A01 = EnumC1081956b.valueOf(string99);
                fXAccessLibraryDeviceRequestItem2.A02 = MHI.valueOf(string100);
                fXAccessLibraryDeviceRequestItem2.A00 = string101;
                fXAccessLibraryDeviceRequestItem = fXAccessLibraryDeviceRequestItem2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                switcherCategorizedNotifMap = fXAccessLibraryDeviceRequestItem;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 89:
                String strA1527 = AbstractC165627oS.A15(parcel);
                String string102 = parcel.readString();
                String string103 = parcel.readString();
                long j6 = parcel.readLong();
                switcherCategorizedNotifMap = new FXDeviceItem(j6 != -1 ? Long.valueOf(j6) : null, string103, strA1527 != null ? EnumC1081956b.valueOf(strA1527) : null, string102 != null ? MHI.valueOf(string102) : null);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                String strA1528 = AbstractC165627oS.A15(parcel);
                if (strA1528 == null) {
                    strA1528 = "";
                }
                String string104 = parcel.readString();
                if (string104 == null) {
                    string104 = "";
                }
                String string105 = parcel.readString();
                if (string105 == null) {
                    string105 = "";
                }
                String string106 = parcel.readString();
                if (string106 == null) {
                    string106 = "";
                }
                String string107 = parcel.readString();
                if (string107 == null) {
                    string107 = "";
                }
                int i40 = parcel.readInt();
                int i41 = parcel.readInt();
                int i42 = parcel.readInt();
                String string108 = parcel.readString();
                boolean zA0L = C51T.A0L(parcel);
                String string109 = parcel.readString();
                if (string109 == null) {
                    string109 = "";
                }
                String string110 = parcel.readString();
                if (string110 == null) {
                    string110 = "";
                }
                boolean zA0L2 = C51T.A0L(parcel);
                boolean zA0L3 = C51T.A0L(parcel);
                int i43 = parcel.readInt();
                Object obj = SwitcherCategorizedNotifMap.class.getDeclaredField("CREATOR").get(null);
                if (!(obj instanceof Parcelable.Creator) || (creator = (Parcelable.Creator) obj) == null) {
                    throw AbstractC22361AkM.A0i(SwitcherCategorizedNotifMap.class);
                }
                SwitcherCategorizedNotifMap switcherCategorizedNotifMap2 = (SwitcherCategorizedNotifMap) creator.createFromParcel(parcel);
                String string111 = parcel.readString();
                if (string111 == null) {
                    string111 = "";
                }
                int i44 = parcel.readInt();
                C24750yX.A0F(switcherCategorizedNotifMap2);
                switcherCategorizedNotifMap = new FxCalAccountWithSwitcherInfo(strA1528, string104, string105, string106, string107, string108, string109, string110, string111, switcherCategorizedNotifMap2, i40, i41, i42, i43, i44, zA0L, zA0L2, zA0L3);
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 91:
                switcherCategorizedNotifMap = new SwitcherCategorizedNotifMap(ECI.A01(parcel), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 92:
                String strA1529 = AbstractC165627oS.A15(parcel);
                if (strA1529 == null) {
                    strA1529 = "";
                }
                String string112 = parcel.readString();
                if (string112 == null) {
                    string112 = "";
                }
                String string113 = parcel.readString();
                String str = string113 != null ? string113 : "";
                FxUnifiedLauncherAddedAccount fxUnifiedLauncherAddedAccount = new FxUnifiedLauncherAddedAccount();
                fxUnifiedLauncherAddedAccount.A02 = strA1529;
                fxUnifiedLauncherAddedAccount.A01 = string112;
                fxUnifiedLauncherAddedAccount.A00 = str;
                switcherCategorizedNotifMap = fxUnifiedLauncherAddedAccount;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            case 93:
                String strA1530 = AbstractC165627oS.A15(parcel);
                if (strA1530 == null) {
                    strA1530 = "";
                }
                C17700kr c17700kr = C17700kr.A00;
                parcel.createTypedArray(FxUnifiedLauncherAddedAccount.A03);
                String string114 = parcel.readString();
                if (string114 == null) {
                    string114 = "";
                }
                String string115 = parcel.readString();
                if (string115 == null) {
                    string115 = "";
                }
                String string116 = parcel.readString();
                if (string116 == null) {
                    string116 = "";
                }
                C24750yX.A0G(c17700kr, 2);
                FxUnifiedLauncherCallbackInfo fxUnifiedLauncherCallbackInfo = new FxUnifiedLauncherCallbackInfo();
                fxUnifiedLauncherCallbackInfo.A02 = strA1530;
                fxUnifiedLauncherCallbackInfo.A04 = c17700kr;
                fxUnifiedLauncherCallbackInfo.A03 = string114;
                fxUnifiedLauncherCallbackInfo.A01 = string115;
                fxUnifiedLauncherCallbackInfo.A00 = string116;
                switcherCategorizedNotifMap = fxUnifiedLauncherCallbackInfo;
                synchronized (AnonymousClass085.A00) {
                }
                break;
            default:
                return null;
        }
    }

    @Override // android.os.Parcelable.Creator
    public /* bridge */ /* synthetic */ Object[] newArray(int i) {
        switch (this.f2301$t) {
            case 0:
                return new HSLColorAdjustments[i];
            case 1:
                return new LayoutTransform[i];
            case 2:
                return new RetouchFilterParams[i];
            case 3:
                return new SubjectCutout[i];
            case 4:
                return new SubjectEffectData[i];
            case 5:
                return new VideoCropParams[i];
            case 6:
                return new VoiceEnhanceParams[i];
            case 7:
                return new AttachmentCounter[i];
            case 8:
                return new BugReportAttachment[i];
            case 9:
                return new BugReportAttachmentMediaSource[i];
            case 10:
                return new BugReportAttachmentResult$Failed[i];
            case 11:
                return new BugReportAttachmentResult$Skipped[i];
            case 12:
                return new BugReportAttachmentResult$Success[i];
            case 13:
                return new CdsBottomSheetDimmingBehaviour.Default[i];
            case 14:
                return new CdsBottomSheetDimmingBehaviour.FixedAlpha[i];
            case 15:
                return new CdsBottomSheetTopSpan.C0493Dp[i];
            case 16:
                return new CdsBottomSheetTopSpan.ScreenPercent[i];
            case 17:
                return new CdsOpenScreenCallerDismissCallback[i];
            case 18:
                return new CdsOpenScreenConfig$BottomSheetMargins[i];
            case 19:
                return new EmptyArgs[i];
            case 20:
                return new ImageUploadProvenanceMetadata[i];
            case 21:
                return new AiStudioHomeParams[i];
            case 22:
                return new MetaAIButtonDemoArgs[i];
            case 23:
                return new CanvasCameraRollParams[i];
            case 24:
                return new EntrypointContextParams[i];
            case 25:
                return new ImagineCanvasImage[i];
            case 26:
                return new ImagineCanvasParams[i];
            case 27:
                return new ImagineCreateParams[i];
            case 28:
                return new MEmuClientInteractionParams[i];
            case 29:
                return new PromptSummaryData[i];
            case 30:
                return new StoryPromptMetadata[i];
            case 31:
                return new EditCanvasMediaParams[i];
            case 32:
                return new ImagineEditCanvasParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                return new FeedbackBadResultParams[i];
            case 34:
                return new ImagineMEmuParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return new ImageAspectRatio[i];
            case 36:
                return new ImagineEditParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return new ImagineFeature[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return new ImagineSource[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return new MediaEditE2eeAttachment[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return new MediaEditE2eeParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                return new MediaEditParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return new PopoverParams[i];
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return new PromptParams[i];
            case 44:
                return new CreatorAttribution[i];
            case 45:
                return new EditSuggestionResponse.Failure[i];
            case 46:
                return new EditSuggestionResponse.Loading[i];
            case 47:
                return new EditSuggestionResponse.Success[i];
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return new ImagineError.Cancelled[i];
            case 49:
                return new ImagineError.GraphQLFailure[i];
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                return new ImagineError.IgnoreMEmu[i];
            case 51:
                return new ImagineError.InvalidResponse[i];
            case 52:
                return new ImagineError.NoMEmuProfile[i];
            case 53:
                return new ImagineError.Unknown[i];
            case 54:
                return new ImagineGeneratedMedia[i];
            case 55:
                return new ImagineSuggestion[i];
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                return new SpotlightItem[i];
            case 57:
                return new SuggestionsPromptMetadata[i];
            case 58:
                return new ImagineVideoGeneration[i];
            case 59:
                return new ImagineVideoParams[i];
            case 60:
                return new ImagineVideoParams.StartingAsset.UserImage[i];
            case 61:
                return new ImagineVideoParams.StartingAsset.UserVideo[i];
            case 62:
                return new ImagineVideoParams.StartingAsset.VideoGenEnt[i];
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                return new ImagineVideoResponse.OptimisticGenerate[i];
            case 64:
                return new ImagineVideoResponse.OptimisticReEdit[i];
            case 65:
                return new ImagineVideoResponse.SelectPromptPieceResult[i];
            case 66:
                return new ImagineVideoResponse.Success[i];
            case 67:
                return new ImagineVideoResponse.TrimResult[i];
            case 68:
                return new ContextualTaskParams[i];
            case 69:
                return new Message[i];
            case 70:
                return new Task.AnalyzeMessages[i];
            case 71:
                return new Task.MetaAI[i];
            case 72:
                return new PeopleSummaryParams[i];
            case 73:
                return new MetaAIPsiConversationModel[i];
            case 74:
                return new MetaAIPsiQueryModel[i];
            case 75:
                return new MetaAiPsiMessageModel[i];
            case 76:
                return new FeedbackMedia[i];
            case 77:
                return new FeedbackSuggestionPreviewState[i];
            case 78:
                return new FeedbackBadOption[i];
            case 79:
                return new FeedbackFragmentArgs[i];
            case 80:
                return new MetaAILoggingParams[i];
            case 81:
                return new MetaAINuxArgs[i];
            case 82:
                return new MetaAINuxUiConfig[i];
            case 83:
                return new AuthorizationRequest[i];
            case 84:
                return new AuthorizationResponse[i];
            case 85:
                return new PKCEInformation[i];
            case 86:
                return new FxCalAccount[i];
            case 87:
                return new FXAccessLibraryDeviceRequest[i];
            case 88:
                return new FXAccessLibraryDeviceRequestItem[i];
            case 89:
                return new FXDeviceItem[i];
            case Kaleidoscope.DANGEROUS_THREAT_SCORE /* 90 */:
                return new FxCalAccountWithSwitcherInfo[i];
            case 91:
                return new SwitcherCategorizedNotifMap[i];
            case 92:
                return new FxUnifiedLauncherAddedAccount[i];
            case 93:
                return new FxUnifiedLauncherCallbackInfo[i];
            default:
                return C18N.A1Z();
        }
    }
}

package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.opengl.Matrix;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.android.billingclient.api.SkuDetails;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.FilterManagerImpl;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.TypedParameterMap;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.transformmatrix.model.TransformMatrixParams;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.games.nativetos.kcomponents.GamingLoginNativeToSProfileCardComponent;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.communityprofile.fragment.ChangeCommunityProfilePictureBottomMenuFragment;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.contactstab.FriendsTabFragment;
import com.facebook.messaging.highlightstab.listener.impl.HighlightsCommonUtils$openComposer$1;
import com.facebook.messaging.highlightstab.model.HighlightsAttachmentContent;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.messaging.highlightstab.xsharelibraries.composer.layouts.HighlightsTabComposerMode;
import com.facebook.messaging.memories.model.MemoryListItemModel;
import com.facebook.messaging.memories.viewer.activity.MemoryViewerActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.omnipicker.OmnipickerActivity;
import com.facebook.messaging.professionalmode.adscreation.optinflow.ProModeAdsCreationOptInActivity;
import com.facebook.messaging.publicchats.creation.newgroupchat.model.CreatePublicChatParams;
import com.facebook.messaging.publicchats.creation.newgroupchat.model.CreatePublicChatSummary;
import com.facebook.messaging.quickpromotion.chatentity.plugins.logging.chatentitythreadinlinevideoplayerlogging.ChatEntityThreadInlineVideoPlayerLoggingImplementation;
import com.facebook.messaging.sharedimage.SharedMedia;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.oxygen.sdk.app.installapi.contract.common.ErrorType;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.rsys.sdk.RsysSdkImpl;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.facebook.stickers.model.StickerPack;
import com.facebook.user.model.User;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.video.engine.api.VideoPlayerParams;
import com.facebook.xapp.messaging.composer.activate.event.DeactivateAllEvent;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchAiImagineCreateEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.gallery.event.SelectionChangedGalleryEvent;
import com.facebook.xapp.messaging.composer.gallery.event.SendRemoteMediaEvent;
import com.facebook.xapp.messaging.composer.permission.event.LaunchPermissionSettingsEvent;
import com.facebook.xapp.messaging.composer.permission.event.RequestPermissionsEvent;
import com.facebook.xapp.messaging.composer.sticker.event.ActivateStickers;
import com.facebook.xapp.messaging.composer.sticker.event.OpenToStickerPackEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerLoggingEvent;
import com.facebook.xapp.messaging.gallery.model.GalleryMediaItem;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.model.PromptParams;
import com.meta.metaai.shared.model.MetaAILoggingParams;
import com.meta.metaai.shared.nux.model.MetaAINuxArgs;
import com.meta.metaai.shared.nux.model.MetaAINuxUiConfig;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.AlJ */
/* loaded from: classes6.dex */
public final class C22419AlJ extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f898$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22419AlJ(C2JG c2jg, C2JG c2jg2, C2JG c2jg3, C2JG c2jg4, C25195Bs0 c25195Bs0, int i) {
        super(1);
        this.f898$t = i;
        this.A04 = c25195Bs0;
        if (5 - i != 0) {
            this.A01 = c2jg;
            this.A02 = c2jg2;
            this.A00 = c2jg3;
            this.A03 = c2jg4;
        } else {
            this.A03 = c2jg;
            this.A01 = c2jg2;
            this.A00 = c2jg3;
            this.A02 = c2jg4;
        }
    }

    public static Object A00(Object obj, C22419AlJ c22419AlJ) {
        C1YE c1ye;
        SharedMedia sharedMedia;
        Uri uri;
        C24750yX.A0G(obj, 0);
        C273418w c273418w = (C273418w) c22419AlJ.A03;
        C0M4 c0m4 = c273418w.A00;
        C131276Fw c131276Fw = (C131276Fw) c0m4.get();
        IQP iqp = (IQP) c22419AlJ.A04;
        String str = iqp.A06;
        PlayerOrigin playerOrigin = (PlayerOrigin) c22419AlJ.A01;
        C6IX c6ixA06 = c131276Fw.A07(playerOrigin, str).A06();
        if (c6ixA06 == null || !c6ixA06.A00()) {
            JU7 ju7 = ((C58347TAy) c22419AlJ.A00).A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            c1ye = ju7.A03;
            c1ye.A05("messaging.threadview.messagelist.inlinevideoplayer.logging.ThreadInlineVideoPlayerLoggingInterfaceSpec", "logInlineVideoClickToStartVideo");
            try {
                if (JU7.A00(ju7)) {
                    atomicIntegerA15.getAndIncrement();
                    c1ye.A04("messaging.quickpromotion.chatentity.logging.chatentitythreadinlinevideoplayerlogging.ChatEntityThreadInlineVideoPlayerLoggingImplementation", "logInlineVideoClickToStartVideo");
                    try {
                        try {
                            ChatEntityThreadInlineVideoPlayerLoggingImplementation.A00(ju7.A04, "start_video");
                            C18P.A18(c1ye);
                        } finally {
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                }
                c1ye.A00();
                IQP.A05(iqp, playerOrigin, (C131276Fw) c0m4.get(), new C6JU(EnumC105054wK.A2g, -1));
            } finally {
            }
        } else {
            IQP.A05(iqp, playerOrigin, (C131276Fw) c0m4.get(), new C6IF(EnumC105054wK.A2g));
            VideoPlayerParams videoPlayerParams = iqp.A04.A03;
            VideoDataSource videoDataSource = videoPlayerParams.A0a;
            if (videoDataSource == null || (uri = videoDataSource.A07) == null) {
                sharedMedia = null;
            } else {
                int i = videoPlayerParams.A0O;
                C5VS c5vsA00 = C5VS.A00();
                ThreadKey threadKey = iqp.A03;
                c5vsA00.A0K = threadKey;
                c5vsA00.A07(C5VO.A0I);
                c5vsA00.A0U = new MediaUploadResult(iqp.A06);
                c5vsA00.A0G = uri;
                c5vsA00.A08 = i;
                c5vsA00.A0F = iqp.A00;
                sharedMedia = new SharedMedia(AbstractC93734aB.A0p(c5vsA00), "", AbstractC93734aB.A15(threadKey), "");
            }
            C0X0 c0x0 = iqp.A01;
            if (c0x0 != null && sharedMedia != null) {
                JU7 ju72 = ((C58347TAy) c22419AlJ.A00).A00.A00;
                AtomicInteger atomicIntegerA152 = C18N.A15();
                c1ye = ju72.A03;
                c1ye.A05("messaging.threadview.messagelist.inlinevideoplayer.logging.ThreadInlineVideoPlayerLoggingInterfaceSpec", "logInlineVideoClickToOpenImmersiveView");
                try {
                    if (JU7.A00(ju72)) {
                        atomicIntegerA152.getAndIncrement();
                        c1ye.A04("messaging.quickpromotion.chatentity.logging.chatentitythreadinlinevideoplayerlogging.ChatEntityThreadInlineVideoPlayerLoggingImplementation", "logInlineVideoClickToOpenImmersiveView");
                        try {
                            try {
                                ChatEntityThreadInlineVideoPlayerLoggingImplementation.A00(ju72.A04, "enable_immersive_view");
                                C18P.A18(c1ye);
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } finally {
                        }
                    }
                    c1ye.A00();
                    FbUserSession fbUserSession = iqp.A02;
                    AbstractC165607oQ.A1O(((C479229a) c22419AlJ.A02).A06);
                    AbstractC26514Cen.A00(c0x0, fbUserSession, iqp.A03, null, CKB.A02, sharedMedia, AbstractC93734aB.A0y(sharedMedia), "photo_view_fragment", new C29972E3n(4, c273418w, playerOrigin, iqp), 0, false, true, false);
                } finally {
                }
            }
        }
        return C0Es.A00;
    }

    public static Object A01(Object obj, C22419AlJ c22419AlJ) {
        int i;
        int i2;
        Map.Entry entry = (Map.Entry) obj;
        C24750yX.A0G(entry, 0);
        String strA0j = AnonymousClass001.A0j(entry);
        String strA0i = AnonymousClass001.A0i(entry);
        TypedParameterMap typedParameterMap = (TypedParameterMap) c22419AlJ.A03;
        Number number = (Number) typedParameterMap.A06.get("timestamp_override");
        int iIntValue = number != null ? number.intValue() : -1;
        Long lValueOf = iIntValue >= 0 ? Long.valueOf(iIntValue * 1000000) : null;
        if (C24750yX.areEqual(strA0j, "default")) {
            typedParameterMap.A08.get("default_layer");
        }
        QPw qPwBIi = ((InterfaceC55858RrB) c22419AlJ.A02).BIi((Long) c22419AlJ.A01, lValueOf, strA0i);
        if (qPwBIi != null) {
            FilterManagerImpl filterManagerImpl = (FilterManagerImpl) c22419AlJ.A00;
            C54364R2o c54364R2o = (C54364R2o) c22419AlJ.A04;
            if (C24750yX.areEqual(strA0j, "default")) {
                C52664PrG c52664PrG = qPwBIi.A02;
                if (c52664PrG.A02 % 180 != 0) {
                    i = c52664PrG.A01;
                    i2 = c52664PrG.A03;
                } else {
                    i = c52664PrG.A03;
                    i2 = c52664PrG.A01;
                }
                int i3 = qPwBIi.A00;
                int i4 = qPwBIi.A01;
                int i5 = c52664PrG.A00;
                filterManagerImpl.setDefaultInput(i3, i4, i, i2, QU3.A00(i4 != 36197 ? C0RG.A00 : (i5 == -1 || !(i5 == 6 || i5 == 7)) ? C0RG.A01 : C0RG.A0N), QU2.A00(i5 != -1 ? i5 != 6 ? i5 != 7 ? C0RG.A15 : C0RG.A0B : C0RG.A1O : C0RG.A0C));
                if (c52664PrG.A03 > 0 && c52664PrG.A01 > 0) {
                    TransformMatrixParams transformMatrixParams = c54364R2o.A00.getTransformMatrixParams();
                    transformMatrixParams.A00 = i / i2;
                    transformMatrixParams.A0B = i;
                    transformMatrixParams.A0A = i2;
                }
                float[] fArr = c52664PrG.A05;
                if (fArr != null) {
                    float[] fArr2 = c54364R2o.A03;
                    Matrix.setIdentityM(fArr2, 0);
                    Matrix.translateM(fArr2, 0, -0.5f, -0.5f, 0.0f);
                    Matrix.multiplyMM(fArr2, 0, fArr2, 0, fArr, 0);
                    Matrix.translateM(fArr2, 0, 0.5f, 0.5f, 0.0f);
                    QSf.A01(c54364R2o.A00, fArr2);
                }
            } else {
                filterManagerImpl.setTextureInput(strA0j, qPwBIi);
            }
        }
        return C0Es.A00;
    }

    public static Object A02(Object obj, C22419AlJ c22419AlJ) {
        C4b5 c4b5 = (C4b5) obj;
        C24750yX.A0G(c4b5, 0);
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) c22419AlJ.A01;
        C27580Cxy c27580Cxy = (C27580Cxy) AbstractC29061Hl.A06(anonymousClass473, 82547);
        D4P d4p = (D4P) AbstractC29061Hl.A06(anonymousClass473, 82695);
        Parcelable parcelableA01 = ParcelableSecondaryData.A01((ParcelableSecondaryData) c22419AlJ.A00, Community.class, null);
        if (parcelableA01 == null) {
            throw AnonymousClass001.A0O();
        }
        Community community = (Community) parcelableA01;
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(c4b5.A00());
        boolean zA1S = AnonymousClass001.A1S(c27580Cxy.A01.A03);
        ChangeCommunityProfilePictureBottomMenuFragment changeCommunityProfilePictureBottomMenuFragment = new ChangeCommunityProfilePictureBottomMenuFragment();
        changeCommunityProfilePictureBottomMenuFragment.A06 = false;
        changeCommunityProfilePictureBottomMenuFragment.A05 = zA1S;
        User user = (User) c22419AlJ.A04;
        changeCommunityProfilePictureBottomMenuFragment.A00 = new DRI(4, community, d4p, user, interfaceC875145mA00);
        changeCommunityProfilePictureBottomMenuFragment.A04 = new C22368AkU(26, community, interfaceC875145mA00, user, d4p);
        changeCommunityProfilePictureBottomMenuFragment.A01 = (UBW) c22419AlJ.A03;
        changeCommunityProfilePictureBottomMenuFragment.A0x((C0X0) c22419AlJ.A02, "change_profile_picture_fragment");
        D4P.A00(d4p, null, null, 9, 2, AbstractC22357AkI.A0B(community), AbstractC22358AkJ.A09(community), AbstractC22358AkJ.A0B(user));
        return C0Es.A00;
    }

    public static Object A03(Object obj, C22419AlJ c22419AlJ) {
        C4b5 c4b5A0F = AbstractC165617oR.A0F(obj);
        GQ3 gq3A0f = AbstractC22359AkK.A0f();
        View viewA00 = c4b5A0F.A00();
        C24669BjW c24669BjW = (C24669BjW) c22419AlJ.A04;
        MigColorScheme migColorScheme = c24669BjW.A04;
        EOX eoxA01 = gq3A0f.A01(viewA00, migColorScheme);
        K2O k2o = eoxA01.A04;
        C2H4 c2h4 = (C2H4) c22419AlJ.A03;
        MenuItem menuItemAdd = k2o.add(AbstractC480029j.A08(c2h4, 2132020397));
        C0M4 c0m4 = ((C273418w) c22419AlJ.A02).A00;
        AbstractC22359AkK.A18(menuItemAdd, EnumC34131dQ.A5V, (C45761zk) c0m4.get(), migColorScheme);
        menuItemAdd.setOnMenuItemClickListener(new DEf(c24669BjW, 3));
        MenuItem menuItemAdd2 = k2o.add(AbstractC480029j.A08(c2h4, 2132020398));
        C22724AqU c22724AqU = (C22724AqU) c22419AlJ.A00;
        C2JG c2jg = (C2JG) c22419AlJ.A01;
        AbstractC22359AkK.A18(menuItemAdd2, EnumC34131dQ.A31, (C45761zk) c0m4.get(), migColorScheme);
        menuItemAdd2.setOnMenuItemClickListener(new DEh(c2h4, c2jg, c22724AqU, c24669BjW));
        eoxA01.A01();
        return C0Es.A00;
    }

    public static Object A04(Object obj, C22419AlJ c22419AlJ) {
        String str = (String) obj;
        C24750yX.A0G(str, 0);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00((View) c22419AlJ.A04);
        Context context = (Context) c22419AlJ.A01;
        FragmentActivity fragmentActivity = (FragmentActivity) ((Activity) c22419AlJ.A00);
        AnonymousClass473 anonymousClass473 = (AnonymousClass473) c22419AlJ.A02;
        C24750yX.A0G(anonymousClass473, 0);
        C39671Isz c39671Isz = new C39671Isz(anonymousClass473, null, new C40982JaC(CKR.A09, new C41779JnP(0.0f, 2047, false, false), null, null, null, str, null, 257407, false, ((ThreadKey) c22419AlJ.A03).A16()));
        C28555Dcj c28555Dcj = new C28555Dcj(0);
        C24750yX.A0G(context, 0);
        interfaceC875145mA00.DA5(AbstractC41147Jcw.A00(context, fragmentActivity, c28555Dcj, c39671Isz, AbstractC36434HSp.A00(38)), "ThreadSettingsAiUpdatesClickHandler");
        return C0Es.A00;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1000:0x0876 A[Catch: all -> 0x0944, TryCatch #1 {all -> 0x0944, blocks: (B:986:0x0852, B:988:0x0856, B:990:0x0860, B:992:0x0865, B:997:0x086f, B:1000:0x0876, B:1003:0x0887, B:1014:0x08a6, B:1018:0x08c1, B:1020:0x08da, B:1024:0x08e5, B:1026:0x0914, B:1027:0x0919, B:1028:0x091e, B:1030:0x0922, B:1031:0x0928, B:1033:0x092c, B:1034:0x0932, B:1036:0x0936, B:1037:0x093c, B:1008:0x0897, B:1011:0x089f), top: B:1427:0x0852 }] */
    /* JADX WARN: Removed duplicated region for block: B:1001:0x087a  */
    /* JADX WARN: Removed duplicated region for block: B:1005:0x088d  */
    /* JADX WARN: Removed duplicated region for block: B:1006:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:1018:0x08c1 A[Catch: all -> 0x0944, TRY_ENTER, TryCatch #1 {all -> 0x0944, blocks: (B:986:0x0852, B:988:0x0856, B:990:0x0860, B:992:0x0865, B:997:0x086f, B:1000:0x0876, B:1003:0x0887, B:1014:0x08a6, B:1018:0x08c1, B:1020:0x08da, B:1024:0x08e5, B:1026:0x0914, B:1027:0x0919, B:1028:0x091e, B:1030:0x0922, B:1031:0x0928, B:1033:0x092c, B:1034:0x0932, B:1036:0x0936, B:1037:0x093c, B:1008:0x0897, B:1011:0x089f), top: B:1427:0x0852 }] */
    /* JADX WARN: Removed duplicated region for block: B:1019:0x08d8  */
    /* JADX WARN: Removed duplicated region for block: B:1023:0x08e4  */
    /* JADX WARN: Removed duplicated region for block: B:1026:0x0914 A[Catch: all -> 0x0944, TryCatch #1 {all -> 0x0944, blocks: (B:986:0x0852, B:988:0x0856, B:990:0x0860, B:992:0x0865, B:997:0x086f, B:1000:0x0876, B:1003:0x0887, B:1014:0x08a6, B:1018:0x08c1, B:1020:0x08da, B:1024:0x08e5, B:1026:0x0914, B:1027:0x0919, B:1028:0x091e, B:1030:0x0922, B:1031:0x0928, B:1033:0x092c, B:1034:0x0932, B:1036:0x0936, B:1037:0x093c, B:1008:0x0897, B:1011:0x089f), top: B:1427:0x0852 }] */
    /* JADX WARN: Removed duplicated region for block: B:1028:0x091e A[Catch: all -> 0x0944, TryCatch #1 {all -> 0x0944, blocks: (B:986:0x0852, B:988:0x0856, B:990:0x0860, B:992:0x0865, B:997:0x086f, B:1000:0x0876, B:1003:0x0887, B:1014:0x08a6, B:1018:0x08c1, B:1020:0x08da, B:1024:0x08e5, B:1026:0x0914, B:1027:0x0919, B:1028:0x091e, B:1030:0x0922, B:1031:0x0928, B:1033:0x092c, B:1034:0x0932, B:1036:0x0936, B:1037:0x093c, B:1008:0x0897, B:1011:0x089f), top: B:1427:0x0852 }] */
    /* JADX WARN: Removed duplicated region for block: B:1078:0x0a8f A[Catch: all -> 0x11d4, TryCatch #0 {all -> 0x11d4, blocks: (B:1065:0x0a5f, B:1067:0x0a6c, B:1068:0x0a6e, B:1079:0x0a92, B:1080:0x0a94, B:1085:0x0a9f, B:1087:0x0aa5, B:1089:0x0aab, B:1090:0x0aaf, B:1092:0x0ab8, B:1093:0x0aba, B:1095:0x0ac1, B:1096:0x0ac5, B:1109:0x0b0c, B:1110:0x0b10, B:1112:0x0b16, B:1097:0x0ac8, B:1099:0x0ad9, B:1101:0x0af3, B:1103:0x0afb, B:1105:0x0b01, B:1407:0x11b7, B:1123:0x0b41, B:1125:0x0b47, B:1127:0x0b4d, B:1129:0x0b53, B:1404:0x11a3, B:1405:0x11a9, B:1406:0x11aa, B:1134:0x0b5e, B:1136:0x0b62, B:1137:0x0b70, B:1138:0x0b73, B:1139:0x0b77, B:1145:0x0b81, B:1146:0x0b9a, B:1148:0x0ba0, B:1150:0x0ba9, B:1151:0x0bae, B:1154:0x0bc5, B:1158:0x0bd1, B:1408:0x11b8, B:1409:0x11be, B:1166:0x0be5, B:1168:0x0bee, B:1170:0x0bf4, B:1172:0x0bfc, B:1175:0x0c13, B:1177:0x0c1f, B:1179:0x0c2b, B:1181:0x0c37, B:1182:0x0c3d, B:1183:0x0c3e, B:1184:0x0c41, B:1187:0x0c52, B:1189:0x0c5e, B:1191:0x0c6a, B:1193:0x0c78, B:1194:0x0c7e, B:1195:0x0c7f, B:1220:0x0cf6, B:1222:0x0cfd, B:1229:0x0d2d, B:1233:0x0d45, B:1234:0x0d49, B:1238:0x0d53, B:1239:0x0d57, B:1241:0x0d76, B:1243:0x0d7a, B:1245:0x0d82, B:1237:0x0d4e, B:1232:0x0d40, B:1227:0x0d17, B:1412:0x11c6, B:1413:0x11cc, B:1196:0x0c82, B:1197:0x0c89, B:1199:0x0c8f, B:1202:0x0c99, B:1204:0x0ca7, B:1206:0x0cad, B:1207:0x0cb3, B:1208:0x0cb4, B:1414:0x11cd, B:1415:0x11d3, B:1209:0x0cb7, B:1210:0x0cc5, B:1212:0x0ccb, B:1214:0x0cd9, B:1216:0x0ce3, B:1218:0x0cef, B:1219:0x0cf5, B:1410:0x11bf, B:1411:0x11c5, B:1115:0x0b2b, B:1117:0x0b31, B:1246:0x0da3, B:1248:0x0dab, B:1075:0x0a7c, B:1078:0x0a8f), top: B:1426:0x0a5f }] */
    /* JADX WARN: Removed duplicated region for block: B:1156:0x0bcd  */
    /* JADX WARN: Removed duplicated region for block: B:1160:0x0bd9  */
    /* JADX WARN: Removed duplicated region for block: B:1265:0x0e3a  */
    /* JADX WARN: Removed duplicated region for block: B:1268:0x0e47  */
    /* JADX WARN: Removed duplicated region for block: B:1392:0x1115  */
    /* JADX WARN: Removed duplicated region for block: B:817:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:826:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:828:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:871:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:979:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:997:0x086f A[Catch: all -> 0x0944, TryCatch #1 {all -> 0x0944, blocks: (B:986:0x0852, B:988:0x0856, B:990:0x0860, B:992:0x0865, B:997:0x086f, B:1000:0x0876, B:1003:0x0887, B:1014:0x08a6, B:1018:0x08c1, B:1020:0x08da, B:1024:0x08e5, B:1026:0x0914, B:1027:0x0919, B:1028:0x091e, B:1030:0x0922, B:1031:0x0928, B:1033:0x092c, B:1034:0x0932, B:1036:0x0936, B:1037:0x093c, B:1008:0x0897, B:1011:0x089f), top: B:1427:0x0852 }] */
    /* JADX WARN: Removed duplicated region for block: B:998:0x0873  */
    /* JADX WARN: Type inference failed for: r0v233, types: [X.51q] */
    /* JADX WARN: Type inference failed for: r0v237, types: [X.51q] */
    /* JADX WARN: Type inference failed for: r0v97, types: [com.facebook.xapp.messaging.composer.sticker.event.ActivateStickers] */
    /* JADX WARN: Type inference failed for: r1v139, types: [X.53g] */
    /* JADX WARN: Type inference failed for: r2v221, types: [X.GCu] */
    /* JADX WARN: Type inference failed for: r4v57, types: [java.lang.Object[], java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r7v20, types: [com.facebook.litho.LithoView, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A05(Object obj, C22419AlJ c22419AlJ, int i) throws Resources.NotFoundException {
        C03L c03l;
        int length;
        boolean zEndsWith;
        Integer num;
        Integer num2;
        OpenToStickerPackEvent openToStickerPackEvent;
        C137236bs c137236bs;
        boolean z;
        ComposerEvent stickerLoggingEvent;
        C49412Fr c49412FrA0g;
        Object[] objArr;
        Function2 c22461Am1;
        WeakReference weakReference;
        Activity activity;
        String str;
        String strAF2;
        Boolean boolValueOf;
        CHM chm;
        C25812CDy c25812CDy;
        boolean zA1S;
        String strA0N;
        C118275hO c118275hOAzx;
        String str2;
        FragmentActivity fragmentActivity;
        C0X0 c0x0BH4;
        Context contextRequireContext;
        CJW cjw;
        Activity activityA1Q;
        String string;
        switch (i) {
            case 21:
                MediaResource mediaResource = (MediaResource) obj;
                C24750yX.A0G(mediaResource, 0);
                User user = (User) c22419AlJ.A04;
                c137236bs = (C137236bs) c22419AlJ.A00;
                if (user == null) {
                    stickerLoggingEvent = new SendRemoteMediaEvent(mediaResource);
                    AbstractC167517se.A02(c137236bs, stickerLoggingEvent);
                    return C0Es.A00;
                }
                Context context = c137236bs.A00;
                FbUserSession fbUserSession = (FbUserSession) c22419AlJ.A01;
                View view = ((Fragment) c22419AlJ.A02).mView;
                Object obj2 = c22419AlJ.A03;
                C18O.A1N(fbUserSession, 1, obj2);
                if (view != null) {
                    C130776Dg c130776Dg = new C130776Dg();
                    String str3 = mediaResource.A0y;
                    c130776Dg.A0K = AbstractC130786Dh.A00(str3);
                    if (str3 == null) {
                        str3 = "";
                    }
                    c130776Dg.A0F = str3;
                    if (str3 == null) {
                        C2N6.A07(str3, "mimeType");
                        throw C0RU.createAndThrow();
                    }
                    c130776Dg.A01 = mediaResource.A00;
                    c130776Dg.A01(mediaResource.A0G.toString());
                    c130776Dg.A02 = mediaResource.A04;
                    Uri uri = mediaResource.A0F;
                    if (uri == null || (string = uri.toString()) == null) {
                        string = "";
                    }
                    c130776Dg.A0H = string;
                    c130776Dg.A05 = mediaResource.A05;
                    c130776Dg.A0M = mediaResource.A1A;
                    c130776Dg.A06 = mediaResource;
                    ImmutableList immutableListM411of = ImmutableList.m411of((Object) new Photo(c130776Dg));
                    C118365ha c118365ha = new C118365ha();
                    c118365ha.A03("");
                    C24750yX.A0F(immutableListM411of);
                    C24750yX.A0G(immutableListM411of, 0);
                    c118365ha.A00 = immutableListM411of;
                    C5WY c5wy = C5WY.A00;
                    List listA07 = C24750yX.A07(true);
                    String str4 = mediaResource.A0w;
                    if (str4 == null) {
                        str4 = "";
                    }
                    List listA072 = C24750yX.A07(str4);
                    String str5 = mediaResource.A0v;
                    if (str5 == null) {
                        str5 = "";
                    }
                    List listA073 = C24750yX.A07(str5);
                    String str6 = mediaResource.A0j;
                    if (str6 == null) {
                        str6 = "";
                    }
                    List listA074 = C24750yX.A07(str6);
                    String str7 = mediaResource.A0u;
                    c118365ha.A01(c5wy, new AIGeneratedMetadata(listA07, listA072, listA073, listA074, C24750yX.A07(str7 != null ? str7 : "")));
                    C1E6.A0E(new C35959H8x(1, fbUserSession, view, obj2, context, user, new C5WZ(c118365ha)), ((C112695Px) AbstractC272018e.A07(context, 82912)).A04(fbUserSession, user, false), AbstractC22358AkJ.A10());
                }
                return C0Es.A00;
            case 22:
                c49412FrA0g = AbstractC22355AkG.A0g(obj);
                C25270BtQ c25270BtQ = (C25270BtQ) c22419AlJ.A04;
                objArr = new Object[]{c25270BtQ.A01.A04};
                c22461Am1 = new E4C(4, c22419AlJ.A03, c25270BtQ, c22419AlJ.A01, c22419AlJ.A00, c22419AlJ.A02);
                c49412FrA0g.A02(c22461Am1, objArr);
                return C0Es.A00;
            case 23:
                if (AnonymousClass001.A1U(obj) && !((C23947BRy) c22419AlJ.A03).A03) {
                    Context context2 = (Context) c22419AlJ.A01;
                    AnonymousClass473 anonymousClass473 = (AnonymousClass473) c22419AlJ.A02;
                    C24750yX.A0G(anonymousClass473, 0);
                    AbstractC41149Jcy.A01(context2, anonymousClass473, new MetaAINuxArgs(new MetaAILoggingParams(EnumC40066Izg.MISC, null, C24750yX.A03(((C6SQ) c22419AlJ.A00).A00), null, null, null, null, null, null, null, null), EnumC39908Iwr.A0B, new MetaAINuxUiConfig(null, false, true, false, true), C0RG.A00, AbstractC41152Jd1.A01(C0RG.A0E), null, false, ((ThreadKey) c22419AlJ.A04).A15(), AbstractC33121bL.A0O(), C42031JuB.A00.A09(anonymousClass473), false), E0U.A00);
                }
                return C0Es.A00;
            case 24:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C27759D2u c27759D2u = (C27759D2u) c22419AlJ.A04;
                ThreadKey threadKey = (ThreadKey) c22419AlJ.A03;
                FbUserSession fbUserSession2 = (FbUserSession) c22419AlJ.A02;
                Context context3 = (Context) c22419AlJ.A00;
                InterfaceC36376HQb interfaceC36376HQb = (InterfaceC36376HQb) c22419AlJ.A01;
                ?? r2 = (C34213GCu) C273318u.A05(context3, 100052);
                C1CI c1ciA07 = C273418w.A07(c27759D2u.A00);
                C18P.A1J(context3, c1ciA07);
                B6R b6r = new B6R();
                b6r.A00 = context3;
                b6r.A03 = zA1U;
                b6r.A01 = c1ciA07;
                b6r.A02 = interfaceC36376HQb;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                r2.A01(fbUserSession2, b6r, threadKey);
                return C0Es.A00;
            case 25:
                if (AnonymousClass001.A1U(obj)) {
                    AnonymousClass473 anonymousClass4732 = (AnonymousClass473) c22419AlJ.A03;
                    Context context4 = (Context) c22419AlJ.A01;
                    CLQ clq = (CLQ) c22419AlJ.A02;
                    EnumC25889CIj enumC25889CIj = (EnumC25889CIj) c22419AlJ.A00;
                    HXU.A00(context4);
                    C48707NLu.A02(context4, (C48707NLu) AbstractC29061Hl.A06(anonymousClass4732, 132479), clq, enumC25889CIj, null, true);
                    if (enumC25889CIj == EnumC25889CIj.A02) {
                        AbstractC272018e.A05(67912);
                        C1tQ.A00();
                    }
                } else {
                    Context context5 = (Context) c22419AlJ.A01;
                    CLQ clq2 = (CLQ) c22419AlJ.A02;
                    EnumC25889CIj enumC25889CIj2 = (EnumC25889CIj) c22419AlJ.A00;
                    AbstractC93764aE.A13(context5, clq2, enumC25889CIj2);
                    Intent intentA0E = C18N.A0E(context5, ProModeAdsCreationOptInActivity.class);
                    intentA0E.putExtra("ad_entrypoint", clq2.name());
                    intentA0E.putExtra("ad_action", enumC25889CIj2.name());
                    AbstractC10200Or.A09(context5, intentA0E);
                }
                return C0Es.A00;
            case 26:
                CreatePublicChatSummary createPublicChatSummary = (CreatePublicChatSummary) obj;
                C93814aK c93814aK = (C93814aK) AbstractC165607oQ.A14(c22419AlJ.A03);
                C24750yX.A0C(c93814aK);
                ((C34820Gfu) c22419AlJ.A02).DDQ();
                c93814aK.A05(-1);
                String str8 = createPublicChatSummary.A04;
                Long lA0c = str8 != null ? C18O.A0c(str8) : null;
                String str9 = createPublicChatSummary.A03;
                if (!createPublicChatSummary.A05) {
                    C26973Cmb c26973Cmb = (C26973Cmb) c22419AlJ.A00;
                    String str10 = createPublicChatSummary.A02;
                    String strA0k = createPublicChatSummary.A01;
                    Integer num3 = createPublicChatSummary.A00;
                    B4Y b4y = c26973Cmb.A00;
                    int i2 = B4Y.A0O;
                    C179708cY.A00((C179708cY) C273418w.A0D(b4y.A0J)).markerEnd(946999519, (short) 3);
                    str2 = "fbUserSession";
                    if (b4y.A08) {
                        C273418w.A0G(b4y.A0H);
                        if (b4y.A00 != null) {
                            CJW cjw2 = b4y.A03;
                            if (cjw2 != null) {
                                C22369AkV.A05(CO7.A0Q, null, C05A.A03(AbstractC93754aD.A1b("entry_point", C118315hS.A05(cjw2))), 110, 8, C118315hS.A00(cjw2));
                                contextRequireContext = b4y.requireContext();
                                C271918d c271918dA0J = AbstractC22352AkD.A0J(contextRequireContext, 66203);
                                String strA0k2 = AbstractC93744aC.A0k(contextRequireContext.getResources(), 2132021119);
                                if (num3 != null || num3.intValue() != 1545126 || strA0k == null) {
                                    strA0k = AbstractC93744aC.A0k(contextRequireContext.getResources(), 2132021118);
                                }
                                C125865w9 c125865w9 = (C125865w9) C28231Dh.A01(contextRequireContext, 49309);
                                contextRequireContext.getResources();
                                c125865w9.A01(contextRequireContext, new GRP(null, new DDF(b4y, 112), null, strA0k, strA0k2, AbstractC22354AkF.A0j(c271918dA0J).Ajy()));
                            }
                            str2 = "entryPoint";
                        }
                    } else {
                        C273418w.A0G(b4y.A0I);
                        FbUserSession fbUserSession3 = b4y.A00;
                        if (fbUserSession3 != null) {
                            C30185ECc.A0C(fbUserSession3, null, C05A.A0D(C18N.A17("error_message", str10), C18N.A17(TraceFieldType.ErrorCode, null), C18N.A17(AbstractC50862Ofx.A00(246), String.valueOf((Object) null))), 59, 10, 2);
                            contextRequireContext = b4y.requireContext();
                            C271918d c271918dA0J2 = AbstractC22352AkD.A0J(contextRequireContext, 66203);
                            String strA0k22 = AbstractC93744aC.A0k(contextRequireContext.getResources(), 2132021119);
                            if (num3 != null) {
                                strA0k = AbstractC93744aC.A0k(contextRequireContext.getResources(), 2132021118);
                                C125865w9 c125865w92 = (C125865w9) C28231Dh.A01(contextRequireContext, 49309);
                                contextRequireContext.getResources();
                                c125865w92.A01(contextRequireContext, new GRP(null, new DDF(b4y, 112), null, strA0k, strA0k22, AbstractC22354AkF.A0j(c271918dA0J2).Ajy()));
                            }
                        }
                    }
                    return C0Es.A00;
                }
                ThreadKey threadKeyA07 = ((CreatePublicChatParams) c22419AlJ.A01).A07 ? ThreadKey.A07(lA0c != null ? lA0c.longValue() : 0L) : ThreadKey.A08(lA0c != null ? lA0c.longValue() : 0L);
                C24750yX.A0F(threadKeyA07);
                B4Y b4y2 = ((C26973Cmb) c22419AlJ.A00).A00;
                Context contextRequireContext2 = b4y2.requireContext();
                int i3 = B4Y.A0O;
                C179708cY.A00((C179708cY) C273418w.A0D(b4y2.A0J)).markerEnd(946999519, (short) 2);
                str2 = "fbUserSession";
                if (b4y2.A08) {
                    C273418w.A0G(b4y2.A0H);
                    if (b4y2.A00 != null) {
                        long jA0w = threadKeyA07.A0w();
                        CJW cjw3 = b4y2.A03;
                        if (cjw3 != null) {
                            C22369AkV.A05(CO7.A0Q, Long.valueOf(jA0w), C05A.A03(AbstractC93754aD.A1b("entry_point", C118315hS.A05(cjw3))), 8, 8, C118315hS.A00(cjw3));
                            if (!b4y2.A08) {
                                CYL cyl = (CYL) AbstractC272018e.A07(contextRequireContext2, 82535);
                                if (cyl.A01()) {
                                    C53222Yx c53222Yx = (C53222Yx) C273418w.A0D(b4y2.A0G);
                                    if (b4y2.A00 != null) {
                                        if (!C18N.A1X(C53222Yx.A00(c53222Yx), 36318990786444101L)) {
                                            C1289265n c1289265n = (C1289265n) C28231Dh.A01(contextRequireContext2, 68269);
                                            cjw = b4y2.A03;
                                            if (cjw == null) {
                                                if (cjw == CJW.A02) {
                                                    b4y2.A1X();
                                                    b4y2.A1Y();
                                                    c1289265n.A06(threadKeyA07, "BiiM Broadcast Channel Creation");
                                                } else {
                                                    if (b4y2.A08) {
                                                        c1289265n.A06(threadKeyA07, "Public Broadcast Channel Creation");
                                                    } else {
                                                        c1289265n.A06(threadKeyA07, "Public Chat Creation");
                                                        if (str9 != null) {
                                                            FbUserSession fbUserSession4 = b4y2.A00;
                                                            if (fbUserSession4 != null) {
                                                                FLX flx = b4y2.A08 ? FLX.A05 : FLX.A06;
                                                                String str11 = b4y2.A07;
                                                                if (str11 == null) {
                                                                    str2 = "threadName";
                                                                } else {
                                                                    GSl.A01(contextRequireContext2, null, fbUserSession4, flx, threadKeyA07, C18O.A0Z(), str9, str11, "chat_creation_sheet", "public_chats_invite_member_button", null, null, null, true, true);
                                                                }
                                                            }
                                                        }
                                                    }
                                                    if (AnonymousClass039.A00(b4y2.getContext(), OmnipickerActivity.class) != null && (activityA1Q = b4y2.A1Q()) != null) {
                                                        activityA1Q.finish();
                                                    }
                                                }
                                                return C0Es.A00;
                                            }
                                        } else if (b4y2.A00 != null) {
                                            cyl.A00();
                                            C1289265n c1289265n2 = (C1289265n) C28231Dh.A01(contextRequireContext2, 68269);
                                            cjw = b4y2.A03;
                                            if (cjw == null) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        str2 = "entryPoint";
                    }
                } else {
                    C273418w.A0G(b4y2.A0I);
                    FbUserSession fbUserSession5 = b4y2.A00;
                    if (fbUserSession5 != null) {
                        C30185ECc.A05(fbUserSession5, AbstractC165617oR.A0j(threadKeyA07), 60, 10, 2);
                        if (!b4y2.A08) {
                        }
                    }
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 27:
                C112665Pu c112665PuA0M = AbstractC22355AkG.A0M(obj);
                if (((C24851BmS) c22419AlJ.A04).A0E) {
                    C2JG c2jg = (C2JG) c22419AlJ.A00;
                    if (AbstractC165627oS.A1Y(c2jg)) {
                        int actionMasked = c112665PuA0M.A00().getActionMasked();
                        if (actionMasked == 0) {
                            ((C10700Qz) c22419AlJ.A02).element = C273418w.A01((C273418w) c22419AlJ.A01);
                            UAz uAz = ((TNG) c22419AlJ.A03).A06;
                            if (uAz.isRunning()) {
                                uAz.pause();
                            }
                        } else if (actionMasked != 1) {
                            if (actionMasked == 3) {
                                ((TNG) c22419AlJ.A03).A03();
                            }
                        } else if (C273418w.A01((C273418w) c22419AlJ.A01) - ((C10700Qz) c22419AlJ.A02).element < ViewConfiguration.getLongPressTimeout()) {
                            if (AbstractC165627oS.A1Y(c2jg)) {
                                TNG tng = (TNG) c22419AlJ.A03;
                                tng.A07.invoke();
                                TNG.A00(tng);
                            }
                        }
                    }
                }
                return true;
            case 28:
                C170877yM c170877yM = (C170877yM) obj;
                C24750yX.A0G(c170877yM, 0);
                C78333kU.A00.A04(AbstractC36434HSp.A00(78), AbstractC10760Rg.A0Z("ComposerActionEvent: ", c170877yM.A01().BKa()), null);
                ComposerEvent composerEventA01 = c170877yM.A01();
                if (composerEventA01 instanceof AnonymousClass776) {
                    ImmutableList immutableList = ((AnonymousClass776) composerEventA01).A00;
                    ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
                    Iterator it = immutableList.iterator();
                    while (it.hasNext()) {
                        arrayListA1R.add(((GalleryMediaItem) it.next()).A06);
                    }
                    C22572Anr c22572Anr = (C22572Anr) c22419AlJ.A04;
                    C80113nm c80113nm = c22572Anr.A04;
                    if (c80113nm == null) {
                        str2 = "rpStore";
                    } else {
                        c80113nm.A00.invoke(new C185288nX(arrayListA1R));
                        InterfaceC22289Aj9 interfaceC22289Aj9 = c22572Anr.A03;
                        if (interfaceC22289Aj9 != null) {
                            interfaceC22289Aj9.CrE();
                            return C0Es.A00;
                        }
                        str2 = "activeDrawerSharedState";
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                if (!(composerEventA01 instanceof SelectionChangedGalleryEvent)) {
                    if (composerEventA01 instanceof LaunchAiImagineCreateEvent) {
                        String str12 = ((LaunchAiImagineCreateEvent) composerEventA01).A01;
                        PromptParams promptParams = str12 != null ? new PromptParams(str12, str12, false, false, true, true) : null;
                        ThreadKey threadKey2 = (ThreadKey) c22419AlJ.A03;
                        if (threadKey2 != null && (fragmentActivity = (FragmentActivity) c22419AlJ.A00) != null && (c0x0BH4 = fragmentActivity.BH4()) != null) {
                            C22572Anr c22572Anr2 = (C22572Anr) c22419AlJ.A04;
                            ((C28163DOn) c22572Anr2.A0D.invoke(c0x0BH4)).Bd5(((C137236bs) c22419AlJ.A01).A00, (FbUserSession) c22419AlJ.A02, null, threadKey2, CKZ.A0M, promptParams, "session_id", new C22819AsD(c22572Anr2, 14), false);
                        }
                    } else if (composerEventA01 instanceof AnonymousClass774) {
                        AnonymousClass774 anonymousClass774 = (AnonymousClass774) composerEventA01;
                        GalleryMediaItem galleryMediaItem = anonymousClass774.A00;
                        boolean z2 = anonymousClass774.A03;
                        C22572Anr c22572Anr3 = (C22572Anr) c22419AlJ.A04;
                        C142436lS c142436lS = c22572Anr3.A01;
                        if (c142436lS == null) {
                            str2 = "montageEditItemBundleCreator";
                            C24750yX.A0O(str2);
                            throw C0RU.createAndThrow();
                        }
                        Bundle bundleAJf = c142436lS.AJf(galleryMediaItem, anonymousClass774.A01, z2, anonymousClass774.A04);
                        bundleAJf.putSerializable(C18M.A00(19), false);
                        Bundle bundleA04 = c22572Anr3.A0B.A04(((C137236bs) c22419AlJ.A01).A00, (ThreadKey) c22419AlJ.A03, c22572Anr3.A0C);
                        FragmentActivity fragmentActivity2 = (FragmentActivity) c22419AlJ.A00;
                        if (fragmentActivity2 != null) {
                            C22572Anr.A01(bundleA04, bundleAJf, fragmentActivity2, c22572Anr3);
                        }
                    } else if (composerEventA01 instanceof RequestPermissionsEvent) {
                        C22572Anr c22572Anr4 = (C22572Anr) c22419AlJ.A04;
                        Object obj3 = c22419AlJ.A02;
                        Activity activity2 = (Activity) c22419AlJ.A00;
                        C22697Apx c22697Apx = c22572Anr4.A02;
                        ImmutableList immutableList2 = c22697Apx.A02;
                        if (!immutableList2.isEmpty()) {
                            int size = immutableList2.size();
                            ?? r4 = new String[size];
                            for (int i4 = 0; i4 < size; i4++) {
                                r4[i4] = AbstractC93744aC.A0g(immutableList2, i4);
                            }
                            ImmutableList immutableList3 = c22697Apx.A01;
                            C24750yX.A0C(immutableList3);
                            C42659KGd c42659KGd = new C42659KGd(0, activity2, c22572Anr4, obj3);
                            if ((AbstractC061004r.A0I("android.permission.READ_MEDIA_IMAGES", r4) || AbstractC061004r.A0I(AbstractC93724aA.A00(1), r4)) && immutableList3.contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
                                C6F3 c6f3 = new C6F3();
                                c6f3.A00 = 0;
                                c6f3.A01 = 0;
                                ((C186188pa) C273418w.A0D(c22572Anr4.A0A)).A0C(activity2).AHe(new RequestPermissionsConfig(c6f3), c42659KGd, r4);
                            } else {
                                ((C186188pa) C273418w.A0D(c22572Anr4.A0A)).A0C(activity2).AHf(c42659KGd, r4);
                            }
                        }
                    } else if (composerEventA01 instanceof LaunchPermissionSettingsEvent) {
                        ((L77) C272118f.A01(65777)).A02();
                    }
                }
                return C0Es.A00;
            case 29:
                C25191Brw c25191Brw = (C25191Brw) c22419AlJ.A04;
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) c22419AlJ.A03;
                C22709Aq9 c22709Aq9 = (C22709Aq9) c22419AlJ.A00;
                Object obj4 = c22419AlJ.A01;
                C2JG c2jg2 = (C2JG) c22419AlJ.A02;
                C22539AnJ c22539AnJA0c = AbstractC22358AkJ.A0c();
                if (c25191Brw.A08) {
                    c2jg2.A01();
                } else if (c25191Brw.A09) {
                    Me3.A00(AbstractC480329m.A00(interfaceC881248q), new CEF(1, interfaceC881248q, c22539AnJA0c, obj4, c22709Aq9, c25191Brw), C0RG.A0C);
                } else {
                    C25191Brw.A05(interfaceC881248q, c22539AnJA0c, c22709Aq9, c25191Brw);
                }
                C27792D4l c27792D4lA02 = c22539AnJA0c.A02(CO6.A01, c25191Brw.A00);
                c27792D4lA02.A01 = EnumC26023CNx.A0A;
                c27792D4lA02.A00 = CO3.A0J;
                c27792D4lA02.A01();
                return C0Es.A00;
            case 30:
                AbstractC201259gm abstractC201259gm = (AbstractC201259gm) obj;
                ((View) c22419AlJ.A02).setVisibility(AbstractC165627oS.A01(AbstractC165627oS.A1a(new C187098rB(abstractC201259gm, 22)) ? 1 : 0));
                View view2 = (View) c22419AlJ.A01;
                view2.setVisibility(AbstractC165627oS.A01(AbstractC165627oS.A1a(new C187098rB(abstractC201259gm, 23)) ? 1 : 0));
                View view3 = (View) c22419AlJ.A00;
                view3.setVisibility(AbstractC165627oS.A01(AbstractC165627oS.A1a(new C187098rB(abstractC201259gm, 24)) ? 1 : 0));
                BTJ btjA00 = abstractC201259gm.A00();
                if (btjA00 != null) {
                    C193609Bs.A01(view2, view3, btjA00, (C193609Bs) c22419AlJ.A04, abstractC201259gm.A01(AbstractC93734aB.A0B((View) c22419AlJ.A03)));
                }
                if (abstractC201259gm instanceof C9RW) {
                    AbstractC22354AkF.A14(C18N.A0G(), (Fragment) c22419AlJ.A04, AbstractC165597oP.A00(728));
                }
                return C0Es.A00;
            case 31:
                C23947BRy c23947BRy = (C23947BRy) obj;
                C24750yX.A0G(c23947BRy, 0);
                if (!c23947BRy.A03) {
                    ?? r7 = (LithoView) c22419AlJ.A03;
                    FbUserSession fbUserSession6 = (FbUserSession) c22419AlJ.A02;
                    CharSequence charSequence = (CharSequence) c23947BRy.A00;
                    MigColorScheme migColorScheme = (MigColorScheme) c22419AlJ.A00;
                    CTZ ctz = (CTZ) c22419AlJ.A04;
                    C90W c90w = new C90W(46, r7, ctz);
                    C18Q.A0W(fbUserSession6, charSequence, migColorScheme);
                    C24420BfV c24420BfV = new C24420BfV();
                    c24420BfV.A00 = fbUserSession6;
                    c24420BfV.A02 = charSequence;
                    c24420BfV.A01 = migColorScheme;
                    c24420BfV.A03 = c90w;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r7.A11(c24420BfV);
                    C2J8.A0M(AbstractC22357AkI.A0d(ctz.A01), 20);
                    ((C143036mS) C273418w.A0D(ctz.A02)).A0P((Context) c22419AlJ.A01, fbUserSession6, EnumC25928CKa.A0I, C5On.A00, c23947BRy.A05, false);
                }
                return C0Es.A00;
            case 32:
                CSP csp = (CSP) obj;
                C24750yX.A0G(csp, 0);
                List<Member> list = csp.A00;
                if (list == null) {
                    list = C17700kr.A00;
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                C24750yX.A0F(builder);
                C0M4 c0m4 = (C0M4) c22419AlJ.A03;
                for (Member member : list) {
                    c0m4.get();
                    builder.add((Object) D0K.A00(member, 36));
                }
                ((HP5) c22419AlJ.A04).CZp(C1C4.A01(builder));
                int iIntValue = csp.A01.intValue();
                if (iIntValue == 1) {
                    ((C23116AxS) c22419AlJ.A02).A02();
                } else {
                    if (iIntValue != 2 && iIntValue != 0) {
                        throw C18N.A16();
                    }
                    ((LiveData) c22419AlJ.A02).removeObservers((LifecycleOwner) c22419AlJ.A01);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C1926296l c1926296l = (C1926296l) c22419AlJ.A04;
                C41681s6 c41681s6A0R = AbstractC22353AkE.A0R(c22419AlJ.A01);
                C1075453g c1075453g = (C1075453g) c22419AlJ.A03;
                int i5 = C1926296l.A04;
                ((ScheduledExecutorService) C272118f.A01(16427)).schedule(new RunnableC28827DhQ(c41681s6A0R, c1075453g, c1926296l), 0L, TimeUnit.MILLISECONDS);
                AnonymousClass473 anonymousClass4733 = (AnonymousClass473) c22419AlJ.A00;
                ?? r1 = (C1075453g) c22419AlJ.A02;
                D39 d39 = (D39) AbstractC22352AkD.A0m(r1);
                if (d39 == null) {
                    d39 = (D39) AbstractC29061Hl.A06(anonymousClass4733, 83079);
                    r1.A01(d39);
                }
                AbstractC272018e.A05(68358);
                InterfaceC22305AjS interfaceC22305AjS = c1926296l.A01;
                C24750yX.A0G(interfaceC22305AjS, 0);
                String strA0t = null;
                if (C183088jV.A00(interfaceC22305AjS) && (c118275hOAzx = interfaceC22305AjS.Azx()) != null) {
                    strA0t = c118275hOAzx.A0t(896379593);
                }
                D39.A00(d39, (short) 4);
                d39.A00 = strA0t;
                d39.A01 = true;
                C273418w.A0C(d39.A02).markerStart(385614963);
                if (strA0t != null) {
                    Context contextA00 = C41681s6.A00(c41681s6A0R);
                    AbstractC272018e.A05(68358);
                    C118275hO c118275hOAzx2 = interfaceC22305AjS.Azx();
                    Intent intentA00 = AbstractC26527CfB.A00(contextA00, c1926296l.A02.A03, strA0t, C24750yX.areEqual(c118275hOAzx2 != null ? c118275hOAzx2.A12() : null, AbstractC165597oP.A00(74)));
                    intentA00.setFlags(2228224);
                    if (!AbstractC10200Or.A09(contextA00, intentA00)) {
                        if (d39.A01 && C24750yX.areEqual(d39.A00, strA0t)) {
                            D39.A00(d39, (short) 3);
                        }
                    }
                }
                return C0Es.A00;
            case 34:
                InterfaceC30055E6s interfaceC30055E6s = (InterfaceC30055E6s) obj;
                try {
                    if (interfaceC30055E6s instanceof EC5) {
                        EC5 ec5 = (EC5) interfaceC30055E6s;
                        C24750yX.A0G(ec5, 1);
                        boolean z3 = ec5 instanceof C25812CDy;
                        if (z3) {
                            c25812CDy = (C25812CDy) ec5;
                            float fA00 = c25812CDy != null ? c25812CDy.A00() : 0.0f;
                            int i6 = 0;
                            int i7 = c25812CDy == null ? (int) c25812CDy.A00 : 0;
                            int i8 = c25812CDy == null ? (int) c25812CDy.A01 : 0;
                            zA1S = AbstractC93754aD.A1S((fA00 > 0.1d ? 1 : (fA00 == 0.1d ? 0 : -1)));
                            boolean z4 = ec5 instanceof EC3;
                            if (!(ec5 instanceof C25811CDx)) {
                                i6 = 2132018650;
                            } else if (z3) {
                                i6 = 2132018648;
                            } else if (ec5 instanceof EC2) {
                                i6 = 2132018651;
                            } else if (ec5 instanceof C25805CDr) {
                                i6 = 2132018649;
                            }
                            ((TextView) c22419AlJ.A03).setText(i6);
                            ProgressBar progressBar = (ProgressBar) c22419AlJ.A01;
                            progressBar.setMax(i8);
                            progressBar.setProgress(i7);
                            progressBar.setIndeterminate(zA1S);
                            TextView textView = (TextView) c22419AlJ.A02;
                            if (zA1S) {
                                NumberFormat percentInstance = NumberFormat.getPercentInstance();
                                percentInstance.setMaximumFractionDigits(0);
                                strA0N = AbstractC10760Rg.A0N(percentInstance.format(Float.valueOf(fA00)), ' ');
                            } else {
                                strA0N = "";
                            }
                            textView.setText(strA0N);
                            ((View) c22419AlJ.A00).setVisibility(z4 ? 0 : 4);
                            C0K4 c0k4 = ((C23068AwZ) c22419AlJ.A04).A00;
                            C23105AxC c23105AxCA0k = AbstractC22353AkE.A0k(c0k4);
                            Map mapA0D = C05A.A0D(C18N.A17("allowMobileData", String.valueOf(AbstractC22353AkE.A0k(c0k4).A01)), AbstractC22357AkI.A14("isCancelable", z4));
                            c23105AxCA0k.A01(!(interfaceC30055E6s instanceof C25811CDx) ? new C25795CDh(mapA0D) : interfaceC30055E6s instanceof C25812CDy ? new C25790CDc(mapA0D) : interfaceC30055E6s instanceof EC2 ? new C25792CDe(mapA0D) : interfaceC30055E6s instanceof C25805CDr ? new C25794CDg(mapA0D) : new P3l(C0RG.A01, mapA0D));
                        } else {
                            c25812CDy = null;
                        }
                        int i62 = 0;
                        if (c25812CDy == null) {
                        }
                        if (c25812CDy == null) {
                        }
                        zA1S = AbstractC93754aD.A1S((fA00 > 0.1d ? 1 : (fA00 == 0.1d ? 0 : -1)));
                        boolean z42 = ec5 instanceof EC3;
                        if (!(ec5 instanceof C25811CDx)) {
                        }
                        ((TextView) c22419AlJ.A03).setText(i62);
                        ProgressBar progressBar2 = (ProgressBar) c22419AlJ.A01;
                        progressBar2.setMax(i8);
                        progressBar2.setProgress(i7);
                        progressBar2.setIndeterminate(zA1S);
                        TextView textView2 = (TextView) c22419AlJ.A02;
                        if (zA1S) {
                        }
                        textView2.setText(strA0N);
                        ((View) c22419AlJ.A00).setVisibility(z42 ? 0 : 4);
                        C0K4 c0k42 = ((C23068AwZ) c22419AlJ.A04).A00;
                        C23105AxC c23105AxCA0k2 = AbstractC22353AkE.A0k(c0k42);
                        Map mapA0D2 = C05A.A0D(C18N.A17("allowMobileData", String.valueOf(AbstractC22353AkE.A0k(c0k42).A01)), AbstractC22357AkI.A14("isCancelable", z42));
                        c23105AxCA0k2.A01(!(interfaceC30055E6s instanceof C25811CDx) ? new C25795CDh(mapA0D2) : interfaceC30055E6s instanceof C25812CDy ? new C25790CDc(mapA0D2) : interfaceC30055E6s instanceof EC2 ? new C25792CDe(mapA0D2) : interfaceC30055E6s instanceof C25805CDr ? new C25794CDg(mapA0D2) : new P3l(C0RG.A01, mapA0D2));
                    }
                } catch (Throwable th) {
                    C23068AwZ c23068AwZ = (C23068AwZ) c22419AlJ.A04;
                    C23105AxC.A00(th, c23068AwZ.A00);
                    Fragment fragment = c23068AwZ.mParentFragment;
                    if ((fragment instanceof CHM) && (chm = (CHM) fragment) != null) {
                        CHM.A0A(chm, ErrorType.INTERNAL_UNRECOVERABLE);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                InterfaceC50513OWf interfaceC50513OWf = (InterfaceC50513OWf) obj;
                C24750yX.A0G(interfaceC50513OWf, 0);
                MGn mGnBAn = interfaceC50513OWf.BAn();
                MGn mGn = MGn.A0A;
                C104684vL c104684vL = (C104684vL) c22419AlJ.A04;
                if (mGnBAn == mGn) {
                    C104524v2 c104524v2 = c104684vL.A00;
                    BTM btm = (BTM) c22419AlJ.A01;
                    String str13 = btm.A01;
                    String strA06 = ((C7TU) c22419AlJ.A03).A06();
                    Map mapA0E = (Map) c22419AlJ.A02;
                    if (mapA0E == null) {
                        mapA0E = C05A.A0E();
                    }
                    LinkedHashMap linkedHashMapA04 = C05A.A04(mapA0E);
                    linkedHashMapA04.put(MJX.A05.value, str13);
                    if (strA06 != null) {
                        linkedHashMapA04.put(MJX.A0A.value, strA06);
                    }
                    String str14 = (String) linkedHashMapA04.remove(MJX.A09.value);
                    EnumC56835SXy enumC56835SXyA01 = TIA.A01(AbstractC93764aE.A0d(linkedHashMapA04), str14);
                    C152967Dh c152967DhA0B = c104524v2.A0B(Boolean.valueOf(C18O.A1W(linkedHashMapA04.remove(MJX.A0L.value), "true")), strA06, str14, str13, (String) linkedHashMapA04.remove(MJX.A0N.value), (String) linkedHashMapA04.remove(MJX.A0R.value), (String) linkedHashMapA04.remove(MJX.A0W.value));
                    C62112rg c62112rgA0A = C18O.A0A(c104524v2.A03, "client_notify_dcpexternalconfirm_success");
                    if (c62112rgA0A.isSampled()) {
                        String str15 = c104524v2.A01;
                        if (str15 == null) {
                            str15 = c104524v2.A04;
                        }
                        AbstractC93734aB.A1L(c62112rgA0A, str15);
                        C104524v2.A06(enumC56835SXyA01, c152967DhA0B, c62112rgA0A, c104524v2, linkedHashMapA04);
                    }
                    C27469Cvd c27469Cvd = (C27469Cvd) c22419AlJ.A00;
                    if (c27469Cvd != null) {
                        c27469Cvd.A00(btm);
                    }
                } else {
                    c104684vL.A00.A0N(interfaceC50513OWf, ((BTM) c22419AlJ.A01).A01, ((C7TU) c22419AlJ.A03).A06(), (Map) c22419AlJ.A02);
                    C27469Cvd c27469Cvd2 = (C27469Cvd) c22419AlJ.A00;
                    if (c27469Cvd2 != null) {
                        c27469Cvd2.A00.A06(MI9.A04, null);
                    }
                }
                return C0Es.A00;
            case 36:
                OYk oYk = (OYk) obj;
                C24750yX.A0G(oYk, 0);
                C104714vO c104714vO = (C104714vO) c22419AlJ.A04;
                C104524v2 c104524v22 = c104714vO.A02;
                BRR brr = (BRR) c22419AlJ.A03;
                c104524v22.A0Q(brr, c104714vO.A05(), false);
                InterfaceC164807mn interfaceC164807mn = c104714vO.A01;
                interfaceC164807mn.BiQ("fetch_product_end");
                BT1 bt1 = (BT1) c22419AlJ.A01;
                Map map = (Map) c22419AlJ.A02;
                List list2 = (List) c22419AlJ.A00;
                try {
                    C23941BRs c23941BRsB8B = oYk.B8B();
                    String str16 = brr.A09;
                    BT1 bt12 = brr.A01;
                    String str17 = bt12 != null ? bt12.A01 : null;
                    Integer num4 = brr.A02;
                    String str18 = brr.A08;
                    if (num4 == null || bt1 == null) {
                        if (str18 != null) {
                            C1BN.A0A();
                            if (!C18N.A1X(C1CO.A08(), 36314262021808323L)) {
                                str18 = brr.A09;
                            }
                        }
                        return C0Es.A00;
                    }
                    str18 = bt1.A00;
                    LinkedHashMap linkedHashMapA042 = C05A.A04(map);
                    if (num4 != null) {
                        if (list2 != null) {
                            boolean z5 = false;
                            if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                                Iterator it2 = list2.iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        if (C24750yX.areEqual(((C7TU) it2.next()).A0A(), brr.A06)) {
                                            z5 = true;
                                        }
                                    }
                                }
                            }
                            boolValueOf = Boolean.valueOf(z5);
                        } else {
                            boolValueOf = null;
                        }
                        linkedHashMapA042.put("account_id", str18);
                        linkedHashMapA042.put("active_initial_purchase_token", bt1 != null ? bt1.A01 : null);
                        linkedHashMapA042.put("cache_contains_initial_purchase", boolValueOf != null ? boolValueOf.toString() : null);
                    }
                    c104524v22.A0U(String.valueOf(c23941BRsB8B.A00), c23941BRsB8B.A01, linkedHashMapA042);
                    NGU nguA03 = c104714vO.A03();
                    if (nguA03 != null) {
                        ArrayList<C46781MPn> arrayListA0v = null;
                        ArrayList arrayListA0t = null;
                        C27531Cwn c27531Cwn = new C27531Cwn();
                        c27531Cwn.A00 = 0;
                        c27531Cwn.A03 = true;
                        C46987MZi c46987MZi = null;
                        String str19 = null;
                        Nv3 nv3 = (Nv3) oYk;
                        C46987MZi c46987MZiA02 = nv3.A02();
                        if (c46987MZiA02 != null) {
                            c46987MZi = c46987MZiA02;
                            if (c46987MZiA02.A00() != null) {
                                if (c46987MZiA02.A00() == null) {
                                    throw null;
                                }
                                String str20 = c46987MZiA02.A00().A03;
                                if (str20 != null) {
                                    str19 = str20;
                                }
                            }
                        } else {
                            SkuDetails skuDetailsA03 = nv3.A03();
                            if (skuDetailsA03 != null) {
                                arrayListA0t = AnonymousClass001.A0t();
                                arrayListA0t.add(skuDetailsA03);
                            }
                        }
                        String str21 = str16 != null ? str16 : null;
                        String str22 = str18 != null ? str18 : null;
                        if (nv3.A02() != null && (strAF2 = nv3.AF2(str17)) != null) {
                            if (nv3.A04(strAF2)) {
                                throw new C28970Djo(MI9.A0H, AbstractC10760Rg.A0Z("Invalid offer token: ", strAF2));
                            }
                            if (TextUtils.isEmpty(strAF2)) {
                                throw AnonymousClass001.A0L("offerToken can not be empty");
                            }
                            str19 = strAF2;
                        }
                        if (num4 != null && bt1 != null && (str = bt1.A01) != null) {
                            C27531Cwn c27531Cwn2 = new C27531Cwn();
                            int i9 = 0;
                            c27531Cwn2.A00 = 0;
                            c27531Cwn2.A01 = str;
                            switch (num4.intValue()) {
                                case 0:
                                    c27531Cwn2.A00 = i9;
                                    C27206Cqb c27206CqbA00 = c27531Cwn2.A00();
                                    c27531Cwn = new C27531Cwn();
                                    c27531Cwn.A00 = 0;
                                    c27531Cwn.A01 = c27206CqbA00.A01;
                                    c27531Cwn.A00 = c27206CqbA00.A00;
                                    c27531Cwn.A02 = c27206CqbA00.A02;
                                    break;
                                case 1:
                                    i9 = 1;
                                    c27531Cwn2.A00 = i9;
                                    C27206Cqb c27206CqbA002 = c27531Cwn2.A00();
                                    c27531Cwn = new C27531Cwn();
                                    c27531Cwn.A00 = 0;
                                    c27531Cwn.A01 = c27206CqbA002.A01;
                                    c27531Cwn.A00 = c27206CqbA002.A00;
                                    c27531Cwn.A02 = c27206CqbA002.A02;
                                    break;
                                case 2:
                                    i9 = 2;
                                    c27531Cwn2.A00 = i9;
                                    C27206Cqb c27206CqbA0022 = c27531Cwn2.A00();
                                    c27531Cwn = new C27531Cwn();
                                    c27531Cwn.A00 = 0;
                                    c27531Cwn.A01 = c27206CqbA0022.A01;
                                    c27531Cwn.A00 = c27206CqbA0022.A00;
                                    c27531Cwn.A02 = c27206CqbA0022.A02;
                                    break;
                                case 3:
                                    i9 = 3;
                                    c27531Cwn2.A00 = i9;
                                    C27206Cqb c27206CqbA00222 = c27531Cwn2.A00();
                                    c27531Cwn = new C27531Cwn();
                                    c27531Cwn.A00 = 0;
                                    c27531Cwn.A01 = c27206CqbA00222.A01;
                                    c27531Cwn.A00 = c27206CqbA00222.A00;
                                    c27531Cwn.A02 = c27206CqbA00222.A02;
                                    break;
                                case 4:
                                    i9 = 6;
                                    c27531Cwn2.A00 = i9;
                                    C27206Cqb c27206CqbA002222 = c27531Cwn2.A00();
                                    c27531Cwn = new C27531Cwn();
                                    c27531Cwn.A00 = 0;
                                    c27531Cwn.A01 = c27206CqbA002222.A01;
                                    c27531Cwn.A00 = c27206CqbA002222.A00;
                                    c27531Cwn.A02 = c27206CqbA002222.A02;
                                    break;
                                case 5:
                                    i9 = 5;
                                    c27531Cwn2.A00 = i9;
                                    C27206Cqb c27206CqbA0022222 = c27531Cwn2.A00();
                                    c27531Cwn = new C27531Cwn();
                                    c27531Cwn.A00 = 0;
                                    c27531Cwn.A01 = c27206CqbA0022222.A01;
                                    c27531Cwn.A00 = c27206CqbA0022222.A00;
                                    c27531Cwn.A02 = c27206CqbA0022222.A02;
                                    break;
                                default:
                                    throw C18N.A16();
                            }
                        }
                        if (nv3.A02() != null) {
                            AbstractC48727NNs.A04(c46987MZi, "ProductDetails is required for constructing ProductDetailsParams.");
                            if (c46987MZi.A06 != null) {
                                AbstractC48727NNs.A04(str19, "offerToken is required for constructing ProductDetailsParams for subscriptions.");
                            }
                            C46781MPn c46781MPn = new C46781MPn();
                            c46781MPn.A00 = c46987MZi;
                            c46781MPn.A01 = str19;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            arrayListA0v = AnonymousClass001.A0v(C24750yX.A07(c46781MPn));
                        }
                        boolean z6 = true;
                        if (arrayListA0t != null) {
                            boolean z7 = arrayListA0t.isEmpty() ? false : true;
                            if (arrayListA0v != null) {
                                boolean z8 = arrayListA0v.isEmpty() ? false : true;
                                if (z7) {
                                    if (z8) {
                                        throw AnonymousClass001.A0L("Set SkuDetails or ProductDetailsParams, not both.");
                                    }
                                } else if (!z8) {
                                    throw AnonymousClass001.A0L("Details of the products must be provided.");
                                }
                                String strA00 = AbstractC44809L6o.A00(521);
                                if (!z7) {
                                    C46781MPn c46781MPn2 = (C46781MPn) arrayListA0v.get(0);
                                    for (int i10 = 0; i10 < arrayListA0v.size(); i10++) {
                                        C46781MPn c46781MPn3 = (C46781MPn) arrayListA0v.get(i10);
                                        if (c46781MPn3 == null) {
                                            throw AnonymousClass001.A0L("ProductDetailsParams cannot be null.");
                                        }
                                        if (i10 != 0) {
                                            String str23 = c46781MPn3.A00.A02;
                                            if (!str23.equals(c46781MPn2.A00.A02) && !str23.equals(strA00)) {
                                                throw AnonymousClass001.A0L("All products should have same ProductType.");
                                            }
                                        }
                                    }
                                    C46987MZi c46987MZi2 = c46781MPn2.A00;
                                    String strOptString = c46987MZi2.A08.optString("packageName");
                                    for (C46781MPn c46781MPn4 : arrayListA0v) {
                                        if (!c46987MZi2.A02.equals(strA00)) {
                                            C46987MZi c46987MZi3 = c46781MPn4.A00;
                                            if (!c46987MZi3.A02.equals(strA00) && !strOptString.equals(c46987MZi3.A08.optString("packageName"))) {
                                                throw AnonymousClass001.A0L("All products must have the same package name.");
                                            }
                                        }
                                    }
                                } else {
                                    if (arrayListA0t.contains(null)) {
                                        throw AnonymousClass001.A0L("SKU cannot be null.");
                                    }
                                    if (arrayListA0t.size() > 1) {
                                        SkuDetails skuDetails = (SkuDetails) arrayListA0t.get(0);
                                        String strOptString2 = skuDetails.A01.optString("type");
                                        int size2 = arrayListA0t.size();
                                        for (int i11 = 0; i11 < size2; i11++) {
                                            SkuDetails skuDetails2 = (SkuDetails) arrayListA0t.get(i11);
                                            if (!strOptString2.equals(strA00) && !skuDetails2.A01.optString("type").equals(strA00) && !strOptString2.equals(skuDetails2.A01.optString("type"))) {
                                                throw AnonymousClass001.A0L("SKUs should have the same type.");
                                            }
                                        }
                                        String strOptString3 = skuDetails.A01.optString("packageName");
                                        int size3 = arrayListA0t.size();
                                        for (int i12 = 0; i12 < size3; i12++) {
                                            SkuDetails skuDetails3 = (SkuDetails) arrayListA0t.get(i12);
                                            if (!strOptString2.equals(strA00) && !skuDetails3.A01.optString("type").equals(strA00) && !strOptString3.equals(skuDetails3.A01.optString("packageName"))) {
                                                throw AnonymousClass001.A0L("All SKUs must have the same package name.");
                                            }
                                        }
                                    }
                                }
                                C48154Muo c48154Muo = new C48154Muo();
                                if ((!z7 || ((SkuDetails) arrayListA0t.get(0)).A01.optString("packageName").isEmpty()) && (!z8 || ((C46781MPn) arrayListA0v.get(0)).A00.A08.optString("packageName").isEmpty())) {
                                    z6 = false;
                                }
                                c48154Muo.A05 = z6;
                                c48154Muo.A02 = str22;
                                c48154Muo.A03 = str21;
                                c48154Muo.A00 = c27531Cwn.A00();
                                c48154Muo.A04 = arrayListA0t != null ? AnonymousClass001.A0v(arrayListA0t) : AnonymousClass001.A0t();
                                c48154Muo.A01 = arrayListA0v != null ? MD9.A01(arrayListA0v) : MD9.A00();
                                MR6 mr6 = new MR6();
                                mr6.A00 = c48154Muo;
                                mr6.A01 = nv3;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                interfaceC164807mn.BiQ("payment_init");
                                interfaceC164807mn.BiQ("android_launch_payment_start");
                                C7RR c7rr = ((AbstractC22714AqG) c104714vO).A00.A04;
                                if (c7rr != null && (weakReference = c7rr.A02) != null && (activity = (Activity) weakReference.get()) != null) {
                                    DU5 du5 = new DU5(c104714vO);
                                    C49713Nux c49713Nux = new C49713Nux();
                                    c49713Nux.A00 = 3;
                                    c49713Nux.A01 = 3;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    new LxT(activity, mr6, c49713Nux, nguA03, du5).A02();
                                }
                            }
                        }
                        return C0Es.A00;
                    }
                    if (c104714vO.A00.A03()) {
                        c104714vO.A03.A07(DU8.A00);
                    }
                    return C0Es.A00;
                } catch (Throwable th2) {
                    C24750yX.A0G(map, 1);
                    LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                    MGn mGn2 = MGn.A0D;
                    String message = th2.getMessage();
                    if (message == null) {
                        message = "Failed launching billing flow";
                    }
                    AbstractC48715NMr.A00(mGn2, message, linkedHashMap);
                    c104524v22.A0V(linkedHashMap);
                    AbstractC157517aA.A00(c104524v22, linkedHashMap);
                    throw th2;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                String strA0v = AbstractC22356AkH.A0v(obj);
                C03L c03l2 = (C03L) c22419AlJ.A01;
                if ((c03l2 != null && c03l2.A07(strA0v)) || ((c03l = (C03L) c22419AlJ.A02) != null && c03l.A07(strA0v))) {
                    return CKM.A08;
                }
                C03L c03l3 = (C03L) c22419AlJ.A04;
                if (c03l3 != null && c03l3.A07(strA0v)) {
                    return CKM.A06;
                }
                C03L c03l4 = (C03L) c22419AlJ.A00;
                if (c03l4 != null && c03l4.A07(strA0v)) {
                    return CKM.A07;
                }
                C03L c03l5 = AbstractC26660ChU.A00;
                List list3 = (List) c22419AlJ.A03;
                C18P.A1I(c03l5, list3);
                C10610Qo c10610QoA00 = C03L.A00(strA0v, c03l5);
                if (c10610QoA00 == null) {
                    return null;
                }
                String strA002 = c10610QoA00.A00();
                StringBuilder sbA0k = AnonymousClass001.A0k();
                int length2 = strA002.length();
                for (int i13 = 0; i13 < length2; i13++) {
                    AbstractC22364AkP.A19(strA002, sbA0k, i13);
                }
                String string2 = sbA0k.toString();
                if (string2 == null || (length = string2.length()) < 10) {
                    return null;
                }
                Iterator it3 = list3.iterator();
                while (it3.hasNext()) {
                    String strA0h = AnonymousClass001.A0h(it3);
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    int length3 = strA0h.length();
                    for (int i14 = 0; i14 < length3; i14++) {
                        AbstractC22364AkP.A19(strA0h, sbA0k2, i14);
                    }
                    String string3 = sbA0k2.toString();
                    int length4 = string3.length();
                    if (length4 >= 10) {
                        if (length4 == 10 || length == 10) {
                            if (string3.endsWith(string2)) {
                                return CKM.A09;
                            }
                            zEndsWith = string2.endsWith(string3);
                        } else {
                            zEndsWith = string2.equals(string3);
                        }
                        if (zEndsWith) {
                            return CKM.A09;
                        }
                    }
                }
                if (length != strA0v.length()) {
                    return CKM.A04;
                }
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case 44:
            case 45:
            default:
                C27320Csa c27320Csa = (C27320Csa) c22419AlJ.A00;
                if (c27320Csa != null) {
                    c27320Csa.A00.A02();
                }
                KQA kqa = (KQA) c22419AlJ.A01;
                if (kqa != null) {
                    DAK dak = ((IQR) c22419AlJ.A04).A02;
                    if (dak != null) {
                        dak.A03(kqa);
                    }
                    ((C2JG) c22419AlJ.A02).A02();
                    ((C2JG) c22419AlJ.A03).A02();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                if (AnonymousClass001.A1U(obj)) {
                    InterfaceC44608KzS interfaceC44608KzS = (InterfaceC44608KzS) c22419AlJ.A00;
                    if (interfaceC44608KzS != null) {
                        interfaceC44608KzS.Clr();
                    }
                } else {
                    View view4 = (View) c22419AlJ.A03;
                    if (view4 != null) {
                        C34376GKp.A00((Context) c22419AlJ.A02, view4, (InterfaceC22548AnS) c22419AlJ.A01);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c49412FrA0g = AbstractC22355AkG.A0g(obj);
                Object[] objArrA1a = AbstractC22352AkD.A1a();
                C25275Btc c25275Btc = (C25275Btc) c22419AlJ.A04;
                c49412FrA0g.A02(new E4C(5, c22419AlJ.A03, c25275Btc, c22419AlJ.A01, c22419AlJ.A00, c22419AlJ.A02), objArrA1a);
                objArr = new Object[]{Long.valueOf(c25275Btc.A02), Boolean.valueOf(c25275Btc.A03)};
                c22461Am1 = new C22461Am1(c25275Btc, 25);
                c49412FrA0g.A02(c22461Am1, objArr);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C24861Bmc c24861Bmc = (C24861Bmc) c22419AlJ.A04;
                FbUserSession fbUserSession7 = c24861Bmc.A08;
                InterfaceC22548AnS interfaceC22548AnS = c24861Bmc.A0B;
                boolean z9 = c24861Bmc.A0M;
                ColorStateList colorStateList = c24861Bmc.A04;
                ColorStateList colorStateList2 = c24861Bmc.A05;
                int i15 = c24861Bmc.A01;
                float f = c24861Bmc.A00;
                InterfaceC30135E9v interfaceC30135E9v = c24861Bmc.A0D;
                boolean z10 = C18O.A1Y(c24861Bmc.A0H, true) && z9;
                C57162hE c57162hE = (C57162hE) c22419AlJ.A02;
                List list4 = (List) c22419AlJ.A03;
                Function2 function2 = (Function2) c22419AlJ.A00;
                Function2 function22 = (Function2) c22419AlJ.A01;
                Boolean boolValueOf2 = Boolean.valueOf(z10);
                AbstractC165637oT.A1P(fbUserSession7, interfaceC22548AnS, c57162hE);
                AbstractC165617oR.A1W(function2, 11, function22);
                C24840BmH c24840BmH = new C24840BmH();
                c24840BmH.A04 = fbUserSession7;
                c24840BmH.A06 = interfaceC22548AnS;
                c24840BmH.A0C = z9;
                c24840BmH.A05 = c57162hE;
                c24840BmH.A02 = colorStateList;
                c24840BmH.A03 = colorStateList2;
                c24840BmH.A01 = i15;
                c24840BmH.A00 = f;
                c24840BmH.A09 = list4;
                c24840BmH.A07 = interfaceC30135E9v;
                c24840BmH.A0A = function2;
                c24840BmH.A0B = function22;
                c24840BmH.A08 = boolValueOf2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c24840BmH;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                CQ6 cq6 = (CQ6) obj;
                C24750yX.A0G(cq6, 0);
                if (cq6 instanceof C25834CGc) {
                    num = C0RG.A00;
                    num2 = C0RG.A01;
                } else {
                    if (cq6 instanceof C25833CGb) {
                        C25833CGb c25833CGb = (C25833CGb) cq6;
                        int iIntValue2 = c25833CGb.A01.intValue();
                        if (iIntValue2 != 0) {
                            if (iIntValue2 != 1 && iIntValue2 != 2) {
                                throw C18N.A16();
                            }
                            StickerPack stickerPack = c25833CGb.A00;
                            if (!stickerPack.A0H) {
                                InterfaceC1518978u interfaceC1518978u = (InterfaceC1518978u) c22419AlJ.A02;
                                C70G c70g = new C70G((C70H) c22419AlJ.A04);
                                c70g.A05 = false;
                                c70g.A08 = true;
                                interfaceC1518978u.Cvj(new C70H(c70g));
                                AbstractC167517se.A02((C137236bs) c22419AlJ.A01, DeactivateAllEvent.A03);
                                ((AnonymousClass799) c22419AlJ.A00).A00(AbstractC071909t.A00(AbstractC93754aD.A1b("stickerPack", stickerPack)));
                            }
                            return C0Es.A00;
                        }
                        Integer num5 = C0RG.A00;
                        openToStickerPackEvent = new OpenToStickerPackEvent(num5, num5, ((OpenToStickerPackEvent) c22419AlJ.A03).A02, c25833CGb.A00.A0B);
                        c137236bs = (C137236bs) c22419AlJ.A01;
                        C70H c70h = (C70H) c22419AlJ.A04;
                        InterfaceC163037jn interfaceC163037jn = AbstractC147486uJ.A00;
                        z = c70h.A05;
                        if (!z) {
                            openToStickerPackEvent = new ActivateStickers(openToStickerPackEvent, false);
                        }
                        AbstractC167517se.A02(c137236bs, openToStickerPackEvent);
                        if (z) {
                            COQ coq = COQ.A02;
                            ImmutableMap immutableMapM424of = ImmutableMap.m424of((Object) "composer_surface", (Object) "row_selector");
                            C24750yX.A0C(immutableMapM424of);
                            stickerLoggingEvent = new StickerLoggingEvent(coq, immutableMapM424of);
                            AbstractC167517se.A02(c137236bs, stickerLoggingEvent);
                        }
                        return C0Es.A00;
                    }
                    if (!(cq6 instanceof C25835CGd)) {
                        throw C18N.A16();
                    }
                    num = C0RG.A00;
                    num2 = C0RG.A0C;
                }
                OpenToStickerPackEvent openToStickerPackEvent2 = (OpenToStickerPackEvent) c22419AlJ.A03;
                openToStickerPackEvent = new OpenToStickerPackEvent(num, num2, openToStickerPackEvent2.A02, openToStickerPackEvent2.A03);
                c137236bs = (C137236bs) c22419AlJ.A01;
                C70H c70h2 = (C70H) c22419AlJ.A04;
                InterfaceC163037jn interfaceC163037jn2 = AbstractC147486uJ.A00;
                z = c70h2.A05;
                if (!z) {
                }
                AbstractC167517se.A02(c137236bs, openToStickerPackEvent);
                if (z) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                D1D.A01((C4H5) c22419AlJ.A01, (InterfaceC30135E9v) c22419AlJ.A02, (COS) c22419AlJ.A04, (InterfaceC30059E6w) c22419AlJ.A03);
                return C0Es.A00;
            case 46:
                Runnable runnableA10 = AbstractC22359AkK.A10(c22419AlJ.A02);
                if (runnableA10 != null) {
                    ((C9OK) c22419AlJ.A04).A01.removeCallbacks(runnableA10);
                }
                Runnable runnableA102 = AbstractC22359AkK.A10(c22419AlJ.A00);
                if (runnableA102 != null) {
                    ((C9OK) c22419AlJ.A04).A01.removeCallbacks(runnableA102);
                }
                ((C2JG) c22419AlJ.A03).A04(AbstractC93734aB.A10());
                ((C2JG) c22419AlJ.A01).A04(1);
                return C0Es.A00;
            case 47:
                C24750yX.A0G(null, 0);
                throw C0RU.createAndThrow();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                SpannableString spannableString = (SpannableString) obj;
                C24750yX.A0G(spannableString, 0);
                Context contextA09 = AbstractC165617oR.A09(c22419AlJ.A03);
                C9OO c9oo = (C9OO) c22419AlJ.A04;
                int iBIY = c9oo.A05.BIY(contextA09, c9oo.A04);
                CharSequence charSequence2 = (CharSequence) c22419AlJ.A02;
                String str24 = ((C155057Ma) ((AbstractC40254J6r) c22419AlJ.A01)).A00.A07;
                if (str24 == null) {
                    str24 = "";
                }
                Bitmap bitmap = (Bitmap) c22419AlJ.A00;
                C18O.A1M(charSequence2, 2, str24);
                String string4 = charSequence2.toString();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                int iA08 = AbstractC18130li.A08(string4, str24, 0, false);
                while (iA08 >= 0) {
                    Integer numValueOf = Integer.valueOf(iA08);
                    int length5 = str24.length() + iA08;
                    AbstractC22356AkH.A1V(numValueOf, Integer.valueOf(length5), arrayListA0t2);
                    iA08 = AbstractC18130li.A08(string4, str24, length5, false);
                }
                SpannableString spannableString2 = new SpannableString(charSequence2);
                Object[] spans = spannableString.getSpans(0, charSequence2.length(), Object.class);
                C24750yX.A0C(spans);
                for (Object obj5 : spans) {
                    int spanStart = spannableString.getSpanStart(obj5);
                    int spanEnd = spannableString.getSpanEnd(obj5);
                    if (!(arrayListA0t2 instanceof Collection) || !arrayListA0t2.isEmpty()) {
                        Iterator it4 = arrayListA0t2.iterator();
                        while (it4.hasNext()) {
                            C03R c03rA12 = AbstractC22353AkE.A12(it4);
                            int iA04 = AbstractC22357AkI.A04(c03rA12);
                            int iA042 = AbstractC22356AkH.A04(c03rA12);
                            if (spanEnd <= iA04 || spanStart >= iA042) {
                                spannableString2.setSpan(obj5, spanStart, spanEnd, spannableString.getSpanFlags(obj5));
                            }
                        }
                    }
                }
                if (bitmap == null) {
                    return spannableString2;
                }
                Bitmap.Config config = bitmap.getConfig();
                if (config == null) {
                    throw AnonymousClass001.A0O();
                }
                Bitmap bitmapCopy = bitmap.copy(config, bitmap.isMutable());
                Iterator it5 = arrayListA0t2.iterator();
                while (it5.hasNext()) {
                    C03R c03rA122 = AbstractC22353AkE.A12(it5);
                    int iA043 = AbstractC22357AkI.A04(c03rA122);
                    int iA044 = AbstractC22356AkH.A04(c03rA122);
                    C24750yX.A0F(bitmapCopy);
                    spannableString2.setSpan(new C37184Hk2(contextA09, bitmapCopy, Integer.valueOf(iBIY)), iA043, iA044, 33);
                }
                return spannableString2;
        }
    }

    public static Object A06(C22419AlJ c22419AlJ) {
        GamingLoginNativeToSProfileCardComponent gamingLoginNativeToSProfileCardComponent = (GamingLoginNativeToSProfileCardComponent) c22419AlJ.A04;
        gamingLoginNativeToSProfileCardComponent.A03.A00();
        CUP cup = (CUP) c22419AlJ.A02;
        FbUserSession fbUserSession = (FbUserSession) c22419AlJ.A00;
        InterfaceC881248q interfaceC881248q = (InterfaceC881248q) c22419AlJ.A03;
        Context contextA00 = AbstractC480329m.A00(interfaceC881248q);
        String str = ((C27614Cyd) c22419AlJ.A01).A04;
        C43993Koo c43993Koo = new C43993Koo(47, gamingLoginNativeToSProfileCardComponent, interfaceC881248q);
        C24750yX.A0G(fbUserSession, 0);
        if (str == null) {
            c43993Koo.invoke(false);
        } else {
            C28524DcE c28524DcE = new C28524DcE(0, contextA00, fbUserSession, cup, c43993Koo);
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            GraphQlQueryParamSet.A00(AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "gaming_avatar_url"), graphQlQueryParamSetA0U, "input");
            AbstractC22362AkN.A1L(graphQlQueryParamSetA0U, cup.A03);
            C84783ws c84783ws = new C84783ws(C23425B7u.class, null, "GamingLoginNativeToSOpenGamingProfileCardInformationDialogActionQuery", null, "fbandroid", null, 585944457, 0, 387887094L, 387887094L, false, true);
            AbstractC22364AkP.A0y(graphQlQueryParamSetA0U, c84783ws);
            C273418w.A0J(cup.A01, c28524DcE, AbstractC93744aC.A0T(fbUserSession, AbstractC22354AkF.A07(c84783ws)));
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A07(C22419AlJ c22419AlJ) throws NumberFormatException {
        C62112rg c62112rgA0A;
        C38480IMz c38480IMz = (C38480IMz) c22419AlJ.A04;
        Object obj = c22419AlJ.A01;
        C78023jr c78023jr = (C78023jr) ((C03G) c22419AlJ.A00).element;
        C70473Ld c70473Ld = (C70473Ld) c22419AlJ.A03;
        C2JG c2jg = (C2JG) c22419AlJ.A02;
        if (c78023jr != null) {
            long jA00 = c78023jr.A00();
            int i = (int) ((jA00 >>> 48) & 63);
            if (i == 0) {
                String str = c38480IMz.A04;
                InterfaceC09560Li interfaceC09560Li = c70473Ld.A00;
                if (interfaceC09560Li != null) {
                    interfaceC09560Li.updateOverrideForParam(jA00, str);
                }
                c2jg.A05(new C43769Kkr(c2jg, 37));
                AbstractC22360AkL.A1B(c38480IMz.A01, obj);
                c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "dogfooding_assistant");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f(AbstractC93724aA.A00(26), "override_mobile_config");
                    c62112rgA0A.Beo();
                }
            } else {
                if (i == 1) {
                    boolean z = Boolean.parseBoolean(c38480IMz.A04);
                    InterfaceC09560Li interfaceC09560Li2 = c70473Ld.A00;
                    if (interfaceC09560Li2 != null) {
                        interfaceC09560Li2.updateOverrideForParam(jA00, z);
                    }
                } else if (i == 2) {
                    long j = Long.parseLong(c38480IMz.A04);
                    InterfaceC09560Li interfaceC09560Li3 = c70473Ld.A00;
                    if (interfaceC09560Li3 != null) {
                        interfaceC09560Li3.updateOverrideForParam(jA00, j);
                    }
                } else if (i != 3 && i == 4) {
                    double d = Double.parseDouble(c38480IMz.A04);
                    InterfaceC09560Li interfaceC09560Li4 = c70473Ld.A00;
                    if (interfaceC09560Li4 != null) {
                        interfaceC09560Li4.updateOverrideForParam(jA00, d);
                    }
                }
                c2jg.A05(new C43769Kkr(c2jg, 37));
                AbstractC22360AkL.A1B(c38480IMz.A01, obj);
                c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "dogfooding_assistant");
                if (c62112rgA0A.isSampled()) {
                }
            }
        }
        return C0Es.A00;
    }

    public static Object A08(C22419AlJ c22419AlJ) {
        C1075453g c1075453g = (C1075453g) c22419AlJ.A03;
        if (!AbstractC22360AkL.A1X(c1075453g)) {
            c1075453g.A00();
            C24668BjV c24668BjV = (C24668BjV) c22419AlJ.A04;
            ((C22724AqU) c22419AlJ.A01).A02(new CommunityMessagingLoggerModel(null, null, String.valueOf(c24668BjV.A00), String.valueOf(c24668BjV.A05), null, null, null, "channel_list", "admin_onboarding_suggested_actions_rendered", null, null, C18O.A0x("num_community_member", String.valueOf(c24668BjV.A03.A00))));
        }
        C24668BjV c24668BjV2 = (C24668BjV) c22419AlJ.A04;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c22419AlJ.A02;
        AbstractC93754aD.A1A((InterfaceC17960lN) c22419AlJ.A00, fbSharedPreferences.edit(), C18O.A0K(C1DM.A0q, String.valueOf(c24668BjV2.A00)));
        C18N.A1I(fbSharedPreferences.edit(), C18O.A0K(C1DM.A0r, String.valueOf(c24668BjV2.A00)), true);
        return C0Es.A00;
    }

    public static Object A09(C22419AlJ c22419AlJ) {
        C479229a c479229a = (C479229a) c22419AlJ.A02;
        MemoryListItemModel memoryListItemModel = (MemoryListItemModel) c22419AlJ.A03;
        String str = memoryListItemModel.A06;
        Context context = c479229a.A06.A0C;
        Intent intentA0E = C18N.A0E(context, MemoryViewerActivity.class);
        intentA0E.putExtra("memory_id", str);
        intentA0E.putExtra("entrypoint_type", 10L);
        AbstractC10200Or.A09(context, intentA0E);
        C33F c33f = (C33F) c22419AlJ.A04;
        long j = memoryListItemModel.A01;
        C120065lK c120065lK = (C120065lK) c22419AlJ.A00;
        AbstractC272018e.A05(82670);
        C27819D5u.A01(c33f.A00, "memory_presend_click", "inbox_tray", j);
        C120065lK.A03(c120065lK, Long.valueOf(j), 3L, 6L);
        C0M4 c0m4 = ((C273418w) c22419AlJ.A01).A00;
        ((C209559xq) c0m4.get()).A00();
        ((C209559xq) c0m4.get()).A02("entrypoint_inbox");
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:152:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0162 A[PHI: r4 r5 r6
      0x0162: PHI (r4v14 X.2JG) = (r4v11 X.2JG), (r4v17 X.2JG) binds: [B:155:0x0160, B:136:0x00e2] A[DONT_GENERATE, DONT_INLINE]
      0x0162: PHI (r5v12 X.2JG) = (r5v9 X.2JG), (r5v15 X.2JG) binds: [B:155:0x0160, B:136:0x00e2] A[DONT_GENERATE, DONT_INLINE]
      0x0162: PHI (r6v9 java.lang.String) = (r6v6 java.lang.String), (r6v11 java.lang.String) binds: [B:155:0x0160, B:136:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        AnonymousClass706 anonymousClass706;
        int i;
        C5W3 c5w3;
        AnonymousClass709 anonymousClass709;
        InterfaceC44631Kzp c168027tY;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int i2;
        Object obj6;
        C2JG c2jg;
        String str;
        C23962BSz c23962BSz;
        String str2;
        String strA00;
        C2JG c2jg2;
        C2JG c2jg3;
        boolean z;
        Object objValueOf;
        C27484Cvt c27484Cvt;
        Object obj7;
        int i3 = this.f898$t;
        switch (i3) {
            case 0:
                return A00(obj, this);
            case 1:
                return A01(obj, this);
            case 2:
                return A07(this);
            case 3:
                return A06(this);
            case 4:
                Map map = (Map) this.A01;
                map.put(this.A03, obj);
                ((LiveData) this.A04).setValue(((Function2) this.A00).invoke(((C03G) this.A02).element, C05A.A0A(map)));
                return C0Es.A00;
            case 5:
                c27484Cvt = (C27484Cvt) obj;
                AbstractC22355AkG.A1P((C2JG) this.A00, C25195Bs0.A05((C25195Bs0) this.A04, AbstractC22356AkH.A0x(this.A03), c27484Cvt.A00(), (List) AbstractC22352AkD.A0n(this.A01)));
                obj7 = this.A02;
                c2jg = (C2JG) obj7;
                objValueOf = c27484Cvt.A00();
                c2jg.A03(objValueOf);
                return C0Es.A00;
            case 6:
                c27484Cvt = (C27484Cvt) obj;
                AbstractC22355AkG.A1P((C2JG) this.A00, C25195Bs0.A05((C25195Bs0) this.A04, c27484Cvt.A00(), AbstractC22356AkH.A0x(this.A02), (List) AbstractC22352AkD.A0n(this.A01)));
                obj7 = this.A03;
                c2jg = (C2JG) obj7;
                objValueOf = c27484Cvt.A00();
                c2jg.A03(objValueOf);
                return C0Es.A00;
            case 7:
                C2JG c2jg4 = (C2JG) this.A01;
                strA00 = ((C27484Cvt) obj).A00();
                c2jg2 = (C2JG) this.A02;
                c2jg3 = (C2JG) this.A00;
                C41681s6 c41681s6A0R = AbstractC22353AkE.A0R(this.A03);
                int length = strA00.length();
                Object string = length == 0 ? AbstractC165607oQ.A09(c41681s6A0R).getString(2132018416) : c2jg4.A00();
                C24750yX.A0F(string);
                c2jg4.A03(string);
                z = false;
                if (length > 0) {
                    z = true;
                }
                AbstractC22355AkG.A1P(c2jg2, z);
                c2jg3.A03(strA00);
                return C0Es.A00;
            case 8:
                C22795Arn c22795Arn = (C22795Arn) obj;
                C24750yX.A0G(c22795Arn, 0);
                C24573Bhy c24573Bhy = (C24573Bhy) this.A04;
                C2JG c2jg5 = (C2JG) this.A03;
                C57162hE c57162hE = (C57162hE) this.A01;
                C41681s6 c41681s6 = (C41681s6) this.A00;
                c2jg = (C2JG) this.A02;
                List list = (List) c24573Bhy.A01.A00;
                str = c22795Arn.A06;
                BSQ bsq = (BSQ) list.get(Integer.parseInt(str));
                String str3 = bsq.A00;
                if (str3 != null) {
                    C25502Bxe.A07(c41681s6, c57162hE, str3);
                }
                String str4 = bsq.A04;
                if (str4 != null) {
                    c2jg5.A03(str4);
                    c24573Bhy.A02.A0J(null, str4);
                }
                objValueOf = Integer.valueOf(Integer.parseInt(str));
                c2jg.A03(objValueOf);
                return C0Es.A00;
            case 9:
                BsJ bsJ = (BsJ) this.A04;
                C2JG c2jg6 = (C2JG) this.A02;
                strA00 = ((C27484Cvt) obj).A00();
                c2jg2 = (C2JG) this.A01;
                c2jg3 = (C2JG) this.A00;
                CallerContext callerContext = BsJ.A0N;
                c2jg6.A03(strA00.length() == 0 ? bsJ.A0A : c2jg6.A00());
                BSa bSa = bsJ.A05;
                z = false;
                if (bSa != null) {
                    boolean z2 = bSa.A09 ? false : true;
                    if (!AbstractC18130li.A0Q(strA00) && z2) {
                    }
                    AbstractC22355AkG.A1P(c2jg2, z);
                    c2jg3.A03(strA00);
                }
                return C0Es.A00;
            case 10:
                C22795Arn c22795Arn2 = (C22795Arn) obj;
                C24750yX.A0G(c22795Arn2, 0);
                BsJ bsJ2 = (BsJ) this.A04;
                C2JG c2jg7 = (C2JG) this.A03;
                C57162hE c57162hE2 = (C57162hE) this.A01;
                C41681s6 c41681s62 = (C41681s6) this.A00;
                c2jg = (C2JG) this.A02;
                CallerContext callerContext2 = BsJ.A0N;
                List list2 = bsJ2.A0D;
                if (list2 != null && (c23962BSz = (C23962BSz) list2.get(Integer.parseInt(c22795Arn2.A06))) != null && (str2 = c23962BSz.A00) != null) {
                    C25502Bxe.A07(c41681s62, c57162hE2, str2);
                    c2jg7.A03(str2);
                    bsJ2.A06.A0J(bsJ2.A04, str2);
                }
                str = c22795Arn2.A06;
                objValueOf = Integer.valueOf(Integer.parseInt(str));
                c2jg.A03(objValueOf);
                return C0Es.A00;
            case 11:
                return A04(obj, this);
            case 12:
                C24482BgV c24482BgV = (C24482BgV) this.A04;
                int i4 = ((CTo) this.A02).A01;
                C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                String str5 = c24482BgV.A03;
                c22724AqUA0a.A02(new CommunityMessagingLoggerModel(D0D.A00(str5), D0D.A01(str5), null, null, null, null, null, "community_creation_nux_interstitial", "community_creation_nux_interstitial_rendered", null, null, C18O.A0x("carousel_page", String.valueOf(i4))));
                AbstractC22352AkD.A1R(this.A03);
                return C0Es.A00;
            case 13:
                return A02(obj, this);
            case 14:
                return A08(this);
            case 15:
                return A03(obj, this);
            case 16:
                C56332fO c56332fOA0F = AbstractC22356AkH.A0F(obj);
                HighlightsFeedContent highlightsFeedContent = (HighlightsFeedContent) this.A02;
                C22710AqA.A03(c56332fOA0F, (HighlightsAttachmentContent) this.A00, highlightsFeedContent);
                C22710AqA.A01(c56332fOA0F, (CO4) this.A03, (EnumC26013CNn) this.A01, highlightsFeedContent, null);
                return c56332fOA0F;
            case 17:
                C22485AmP c22485AmP = (C22485AmP) this.A02;
                HighlightsFeedContent highlightsFeedContent2 = (HighlightsFeedContent) this.A03;
                FriendsTabFragment friendsTabFragment = c22485AmP.A00;
                Context context = friendsTabFragment.getContext();
                Fragment fragment = friendsTabFragment.mParentFragment;
                if (context != null && fragment != null) {
                    Lifecycle lifecycle = friendsTabFragment.getLifecycle();
                    C0X0 parentFragmentManager = fragment.getParentFragmentManager();
                    FbUserSession fbUserSession = friendsTabFragment.A03;
                    Preconditions.checkNotNull(fbUserSession);
                    View view = friendsTabFragment.mView;
                    AbstractC93764aE.A0k(0, lifecycle, fbUserSession, highlightsFeedContent2);
                    HighlightsTabComposerMode highlightsTabComposerMode = HighlightsTabComposerMode.A02;
                    Long l = highlightsFeedContent2.A0L;
                    if (l != null) {
                        AbstractC42681u7.A02(null, AbstractC43031uk.A00(), new HighlightsCommonUtils$openComposer$1(context, null, view, parentFragmentManager, lifecycle, fbUserSession, highlightsFeedContent2, highlightsTabComposerMode, "", null, null, l.longValue()), LifecycleKt.getCoroutineScope(lifecycle), 2);
                    }
                }
                C22710AqA c22710AqAA00 = ((C22711AqC) this.A04).A00((Context) this.A00);
                Object obj8 = this.A01;
                synchronized (c22710AqAA00) {
                    boolean zA0V = C24750yX.A0V(obj8, highlightsFeedContent2);
                    if (!C22710AqA.A0C(highlightsFeedContent2)) {
                        C22710AqA.A07(c22710AqAA00, new C22370AkW(c22710AqAA00, 37), zA0V ? 1 : 0);
                    }
                }
                return C0Es.A00;
            case 18:
                Number number = (Number) obj;
                if (number == null || number.intValue() != 1) {
                    AbstractC22352AkD.A1R(this.A03);
                } else {
                    C140996id.A00((Context) this.A00, (Function0) this.A03, (Function0) this.A02);
                }
                return C0Es.A00;
            case 19:
                return A09(this);
            case 20:
                RecyclerView recyclerView = (RecyclerView) obj;
                if (recyclerView != null) {
                    recyclerView.A1J(new C23209Az1(0, this.A03, this.A02, this.A01, this.A04));
                    ((C120855mo) this.A00).A04(E0D.A00);
                }
                return C0Es.A00;
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            default:
                return A05(obj, this, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                boolean zA1U = AnonymousClass001.A1U(obj);
                AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A02;
                if (zA1U) {
                    abstractC62992t9.setFuture(RsysSdkImpl.A00((C22685Apl) this.A00, (C1915890x) this.A03, (RsysSdkImpl) this.A04));
                } else {
                    final C90l c90l = (C90l) this.A01;
                    abstractC62992t9.set(new AbstractC198769aG(c90l) { // from class: X.9UK
                        public final C90l A00;

                        {
                            C24750yX.A0G(c90l, 1);
                            this.A00 = c90l;
                        }

                        public boolean equals(Object obj9) {
                            return this == obj9 || ((obj9 instanceof C9UK) && this.A00 == ((C9UK) obj9).A00);
                        }

                        public int hashCode() {
                            return this.A00.hashCode();
                        }
                    });
                }
                return C0Es.A00;
            case 44:
                anonymousClass706 = (AnonymousClass706) obj;
                i = 0;
                C24750yX.A0G(anonymousClass706, 0);
                c5w3 = C5W3.A0Z;
                anonymousClass709 = AnonymousClass709.A0h;
                ThreadKey threadKey = (ThreadKey) this.A04;
                c168027tY = new C1732887d(threadKey);
                obj3 = this.A02;
                obj2 = this.A00;
                obj4 = this.A03;
                obj5 = this.A01;
                i2 = 28;
                obj6 = threadKey;
                anonymousClass706.A00(c5w3, C186848qi.A02(anonymousClass709, c168027tY, new C22534AnD(i2, obj2, obj5, obj4, obj6, obj3)), new InterfaceC22152Agc[i]);
                return C0Es.A00;
            case 45:
                anonymousClass706 = (AnonymousClass706) obj;
                i = 0;
                C24750yX.A0G(anonymousClass706, 0);
                c5w3 = C5W3.A0Z;
                anonymousClass709 = AnonymousClass709.A0p;
                c168027tY = new C168027tY();
                obj2 = this.A00;
                obj3 = this.A02;
                Object obj9 = this.A04;
                obj4 = this.A03;
                obj5 = this.A01;
                i2 = 29;
                obj6 = obj9;
                anonymousClass706.A00(c5w3, C186848qi.A02(anonymousClass709, c168027tY, new C22534AnD(i2, obj2, obj5, obj4, obj6, obj3)), new InterfaceC22152Agc[i]);
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22419AlJ(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        super(1);
        this.f898$t = i;
        this.A04 = obj;
        this.A01 = obj2;
        this.A00 = obj3;
        this.A02 = obj4;
        this.A03 = obj5;
    }
}

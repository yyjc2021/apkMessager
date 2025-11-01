package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.wearable.common.comms.rtc.hera.util.Log;
import com.facebook.wearable.common.comms.rtc.hera.video.mixer.RawVideoMixer;
import com.facebook.wearable.common.comms.rtc.hera.video.util.RawVideoFrameDistributor;
import com.facebook.wearable.connectivity.bluetooth.gattreader2.GattReader2;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.storyreply.sender.StoryReplyMessageSender;
import com.facebook.xapp.messaging.powerups.avatars.repository.datasource.AvatarPowerUpArtifactoSource;
import com.facebook.xapp.messaging.threadview.renderer.xma.customtemplate.music.repository.MusicSongDetailsRepositoryImpl;
import com.facebook.xapp.messaging.threadview.summary.graphql.C0375xb0c2db9d;
import com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.compose.material3.bottomsheet.AnchoredDraggableState;
import com.meta.metaai.aistudio.home.service.AiStudioHomeNetworkService$fetchAisBySection$$inlined$map$1$2;
import com.meta.metaai.imagine.creation.impl.data.C0505x9e95c59e;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Kcp */
/* loaded from: classes8.dex */
public final class C43307Kcp extends C0M7 {

    /* renamed from: $t */
    public final int f2498$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C43307Kcp(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(interfaceC09350Kg);
        this.f2498$t = i;
        this.A03 = obj;
    }

    public static void A00(Object obj, C43307Kcp c43307Kcp) {
        c43307Kcp.A02 = obj;
        c43307Kcp.A00 |= Integer.MIN_VALUE;
    }

    @NeverInline
    public static boolean A01(int i, Object obj) {
        return (obj instanceof C43307Kcp) && ((C43307Kcp) obj).f2498$t == i;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        switch (this.f2498$t) {
            case 0:
                this.A03 = obj;
                this.A00 |= Integer.MIN_VALUE;
                return Log.A00(null, null, this, null);
            case 1:
                A00(obj, this);
                return ((RawVideoMixer) this.A03).release(this);
            case 2:
                A00(obj, this);
                return ((RawVideoFrameDistributor) this.A03).release(this);
            case 3:
                A00(obj, this);
                return ((GattReader2) this.A03).A03(null, null, this, 0L, false);
            case 4:
                A00(obj, this);
                return ((GattReader2) this.A03).A04(null, null, null, this);
            case 5:
                A00(obj, this);
                return GattReader2.A02(null, (GattReader2) this.A03, this, null);
            case 6:
            case 7:
            case 11:
            case 13:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
                A00(obj, this);
                return ((C22376Akc) this.A03).emit(null, this);
            case 8:
                A00(obj, this);
                return ((C22610AoU) this.A03).emit(null, this);
            case 9:
                A00(obj, this);
                return StoryReplyMessageSender.A00(null, (StoryReplyMessageSender) this.A03, this);
            case 10:
                A00(obj, this);
                return StoryReplyMessageSender.A01((StoryReplyMessageSender) this.A03, null, this);
            case 12:
                A00(obj, this);
                return ((AvatarPowerUpArtifactoSource) this.A03).A00(this);
            case 14:
                A00(obj, this);
                return ((MusicSongDetailsRepositoryImpl) this.A03).A00(null, null, null, null, this);
            case 20:
                A00(obj, this);
                return ((C0375xb0c2db9d) this.A03).emit(null, this);
            case 21:
                A00(obj, this);
                return NOC.A02((NOC) this.A03, this);
            case 22:
                A00(obj, this);
                return ((MDCoreAuthoritativeStoreV1Impl) this.A03).A0B(this);
            case 23:
                A00(obj, this);
                return ((MDCoreAuthoritativeStoreV1Impl) this.A03).BJD(this);
            case 24:
                A00(obj, this);
                return ((AnchoredDraggableState) this.A03).A07(null, this, null);
            case 25:
                A00(obj, this);
                return ((AnchoredDraggableState) this.A03).A06(null, null, this, null);
            case 26:
                A00(obj, this);
                return ((C43260Kbp) this.A03).emit(null, this);
            case 27:
            case 29:
                A00(obj, this);
                return ((C22418AlI) this.A03).emit(null, this);
            case 28:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 45:
            case 46:
            case 47:
                A00(obj, this);
                return ((C43258Kbm) this.A03).emit(null, this);
            case 30:
                A00(obj, this);
                return ((AiStudioHomeNetworkService$fetchAisBySection$$inlined$map$1$2) this.A03).emit(null, this);
            case 31:
            case 32:
            case 34:
            case 36:
                A00(obj, this);
                return ((C43254Kbh) this.A03).emit(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                A00(obj, this);
                return ((C43256Kbj) this.A03).emit(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                A00(obj, this);
                return ((HT9) this.A03).emit(null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                A00(obj, this);
                return ((ImagineEditRepository) this.A03).A07(null, null, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                A00(obj, this);
                return ((ImagineGenerationImageRepository) this.A03).A04(null, this);
            case 44:
                A00(obj, this);
                return ((C0505x9e95c59e) this.A03).emit(null, this);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                A00(obj, this);
                return ((ImagineEditCanvasRepository) this.A03).A04(null, this);
            default:
                A00(obj, this);
                return MEmuDataRepository.A00((MEmuDataRepository) this.A03, null, null, null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43307Kcp(InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.f2498$t = 0;
    }
}

package p000X;

import android.app.Application;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Looper;
import android.os.Parcelable;
import android.view.PixelCopy;
import android.view.Window;
import androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.model.ARCapabilityMinVersionModeling;
import com.facebook.cameracore.ardelivery.model.AREffectAsyncAsset;
import com.facebook.cameracore.ardelivery.model.ARRequestAsset;
import com.facebook.cameracore.ardelivery.model.VersionedCapability;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.rsys.metaaivoicestate.gen.PsiToolQueryPlan;
import com.facebook.wearable.datax.Connection;
import com.facebook.wearable.datax.LocalChannel;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import com.instagram.direct.modularsync.orchestrator.MDCoreDeltaHandlingOrchestrator;
import com.instagram.direct.modularsync.orchestrator.MDCoreDeltaProcessor;
import com.instagram.direct.modularsync.orchestrator.MDCoreResnapshotHandler;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.common.monad.railway.Result;
import com.meta.compose.material3.bottomsheet.AnchoredDraggableState;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.edit.data.ImagineEditCanvasRepository;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineSharedNetworkService;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.imagine.video.trimmer.VideoTrimmerUtil$extractFrames$2;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.promptsheet.creation.impl.viewmodel.DeterministicThreadAIViewModel;
import com.meta.metaai.shared.nux.data.MetaAINuxRepository;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;
import com.meta.wearable.acdc.sdk.auth.ConstellationAuthentication;
import com.meta.wearable.acdc.sdk.device.common.LinkConnectionJob;
import com.meta.wearable.acdc.sdk.socket.bluetooth.BluetoothSocketWrapper;
import com.meta.wearable.acdc.sdk.socketfactory.ble.BluetoothLowEnergySocketFactory;
import com.meta.wearable.warp.core.api.transport.acdc.Device;
import com.meta.wearable.warp.core.api.transport.acdc.Transport;
import fxcache.model.FxCalAccountLinkageInfo;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.serialization.PolymorphicSerializer;
import libraries.fxcache.model.switcher.FxCalAccountLinkageInfoForSwitcher;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kdd */
/* loaded from: classes8.dex */
public final class C43336Kdd extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2526$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43336Kdd(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2526$t = i;
        this.A03 = obj;
    }

    public static C43336Kdd A00(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        return new C43336Kdd(obj, obj2, interfaceC09350Kg, i, 42);
    }

    public static void A01(Object obj, Object obj2, C43336Kdd c43336Kdd, int i) {
        c43336Kdd.A01 = obj;
        c43336Kdd.A02 = obj2;
        c43336Kdd.A00 = i;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        int i;
        Object obj4;
        Object obj5;
        int i2;
        Object obj6;
        Object obj7;
        int i3;
        Object obj8;
        int i4;
        C43336Kdd c43336KddA00;
        Object obj9;
        Object obj10;
        Object obj11;
        int i5;
        switch (this.f2526$t) {
            case 0:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 0;
                c43336KddA00 = A00(obj2, obj3, interfaceC09350Kg, i);
                c43336KddA00.A02 = obj;
                return c43336KddA00;
            case 1:
                obj9 = this.A03;
                obj10 = this.A01;
                obj11 = this.A02;
                i5 = 1;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 2:
                return new C43336Kdd(interfaceC09350Kg, (InterfaceC43091uq) this.A01);
            case 3:
                obj11 = this.A02;
                obj9 = this.A03;
                obj10 = this.A01;
                i5 = 3;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 4:
                obj11 = this.A02;
                obj9 = this.A03;
                obj10 = this.A01;
                i5 = 4;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 5:
                obj4 = this.A02;
                obj5 = this.A01;
                i2 = 5;
                C43336Kdd c43336Kdd = new C43336Kdd(obj4, obj5, interfaceC09350Kg, i2);
                c43336Kdd.A03 = obj;
                return c43336Kdd;
            case 6:
                obj6 = this.A01;
                obj7 = this.A03;
                i3 = 6;
                c43336KddA00 = A00(obj7, obj6, interfaceC09350Kg, i3);
                c43336KddA00.A02 = obj;
                return c43336KddA00;
            case 7:
                obj6 = this.A01;
                obj7 = this.A03;
                i3 = 7;
                c43336KddA00 = A00(obj7, obj6, interfaceC09350Kg, i3);
                c43336KddA00.A02 = obj;
                return c43336KddA00;
            case 8:
                obj8 = this.A03;
                i4 = 8;
                return new C43336Kdd(obj8, interfaceC09350Kg, i4);
            case 9:
                obj9 = this.A03;
                obj10 = this.A01;
                obj11 = this.A02;
                i5 = 9;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 10:
                obj9 = this.A03;
                obj11 = this.A02;
                obj10 = this.A01;
                i5 = 10;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 11:
                obj10 = this.A01;
                obj9 = this.A03;
                obj11 = this.A02;
                i5 = 11;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 12:
                obj9 = this.A03;
                obj11 = this.A02;
                obj10 = this.A01;
                i5 = 12;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 13:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 13;
                c43336KddA00 = A00(obj2, obj3, interfaceC09350Kg, i);
                c43336KddA00.A02 = obj;
                return c43336KddA00;
            case 14:
                obj6 = this.A01;
                obj7 = this.A03;
                i3 = 14;
                c43336KddA00 = A00(obj7, obj6, interfaceC09350Kg, i3);
                c43336KddA00.A02 = obj;
                return c43336KddA00;
            case 15:
                obj11 = this.A02;
                obj10 = this.A01;
                obj9 = this.A03;
                i5 = 15;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 16:
                obj11 = this.A02;
                obj10 = this.A01;
                obj9 = this.A03;
                i5 = 16;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 17:
                obj11 = this.A02;
                obj10 = this.A01;
                obj9 = this.A03;
                i5 = 17;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 18:
                obj9 = this.A03;
                obj10 = this.A01;
                obj11 = this.A02;
                i5 = 18;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 19:
                obj11 = this.A02;
                obj10 = this.A01;
                obj9 = this.A03;
                i5 = 19;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 20:
                obj9 = this.A03;
                obj10 = this.A01;
                obj11 = this.A02;
                i5 = 20;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 21:
                return A00(this.A03, this.A01, interfaceC09350Kg, 21);
            case 22:
                obj9 = this.A03;
                obj10 = this.A01;
                obj11 = this.A02;
                i5 = 22;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 23:
                obj10 = this.A01;
                obj9 = this.A03;
                obj11 = this.A02;
                i5 = 23;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 24:
                obj9 = this.A03;
                obj11 = this.A02;
                obj10 = this.A01;
                i5 = 24;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 25:
                obj9 = this.A03;
                obj11 = this.A02;
                obj10 = this.A01;
                i5 = 25;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 26:
                obj4 = this.A02;
                obj5 = this.A01;
                i2 = 26;
                C43336Kdd c43336Kdd2 = new C43336Kdd(obj4, obj5, interfaceC09350Kg, i2);
                c43336Kdd2.A03 = obj;
                return c43336Kdd2;
            case 27:
                obj10 = this.A01;
                obj9 = this.A03;
                obj11 = this.A02;
                i5 = 27;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 28:
                obj9 = this.A03;
                obj11 = this.A02;
                obj10 = this.A01;
                i5 = 28;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 29:
                obj9 = this.A03;
                obj10 = this.A01;
                obj11 = this.A02;
                i5 = 29;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 30:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 30;
                c43336KddA00 = A00(obj2, obj3, interfaceC09350Kg, i);
                c43336KddA00.A02 = obj;
                return c43336KddA00;
            case 31:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 31;
                c43336KddA00 = A00(obj2, obj3, interfaceC09350Kg, i);
                c43336KddA00.A02 = obj;
                return c43336KddA00;
            case 32:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 32;
                c43336KddA00 = A00(obj2, obj3, interfaceC09350Kg, i);
                c43336KddA00.A02 = obj;
                return c43336KddA00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 33;
                c43336KddA00 = A00(obj2, obj3, interfaceC09350Kg, i);
                c43336KddA00.A02 = obj;
                return c43336KddA00;
            case 34:
                C43336Kdd c43336Kdd3 = new C43336Kdd(this.A03, interfaceC09350Kg, 34);
                c43336Kdd3.A01 = obj;
                return c43336Kdd3;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 35;
                c43336KddA00 = A00(obj2, obj3, interfaceC09350Kg, i);
                c43336KddA00.A02 = obj;
                return c43336KddA00;
            case 36:
                obj4 = this.A02;
                obj5 = this.A01;
                i2 = 36;
                C43336Kdd c43336Kdd22 = new C43336Kdd(obj4, obj5, interfaceC09350Kg, i2);
                c43336Kdd22.A03 = obj;
                return c43336Kdd22;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 37;
                c43336KddA00 = A00(obj2, obj3, interfaceC09350Kg, i);
                c43336KddA00.A02 = obj;
                return c43336KddA00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj2 = this.A03;
                obj3 = this.A01;
                i = 38;
                c43336KddA00 = A00(obj2, obj3, interfaceC09350Kg, i);
                c43336KddA00.A02 = obj;
                return c43336KddA00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj9 = this.A03;
                obj11 = this.A02;
                obj10 = this.A01;
                i5 = 39;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj8 = this.A03;
                i4 = 40;
                return new C43336Kdd(obj8, interfaceC09350Kg, i4);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj8 = this.A03;
                i4 = 41;
                return new C43336Kdd(obj8, interfaceC09350Kg, i4);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj8 = this.A03;
                i4 = 42;
                return new C43336Kdd(obj8, interfaceC09350Kg, i4);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj8 = this.A03;
                i4 = 43;
                return new C43336Kdd(obj8, interfaceC09350Kg, i4);
            case 44:
                obj4 = this.A02;
                obj5 = this.A01;
                i2 = 44;
                C43336Kdd c43336Kdd222 = new C43336Kdd(obj4, obj5, interfaceC09350Kg, i2);
                c43336Kdd222.A03 = obj;
                return c43336Kdd222;
            case 45:
                obj9 = this.A03;
                obj10 = this.A01;
                obj11 = this.A02;
                i5 = 45;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 46:
                obj11 = this.A02;
                obj9 = this.A03;
                obj10 = this.A01;
                i5 = 46;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            case 47:
                obj11 = this.A02;
                obj9 = this.A03;
                obj10 = this.A01;
                i5 = 47;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
            default:
                obj11 = this.A02;
                obj9 = this.A03;
                obj10 = this.A01;
                i5 = 48;
                return new C43336Kdd(obj10, obj9, obj11, interfaceC09350Kg, i5);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C43336Kdd) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:1287:0x0eeb, code lost:
    
        if (r3.collect(r1, r37) == r8) goto L1288;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1463:0x122e, code lost:
    
        if (r0 == r6) goto L1464;
     */
    /* JADX WARN: Removed duplicated region for block: B:1108:0x0863  */
    /* JADX WARN: Removed duplicated region for block: B:1200:0x0b65 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1273:0x0e38 A[Catch: IOException -> 0x0e77, all -> 0x0ef6, TryCatch #1 {IOException -> 0x0e77, blocks: (B:1270:0x0e2f, B:1271:0x0e32, B:1273:0x0e38, B:1274:0x0e6d), top: B:1481:0x0e2f }] */
    /* JADX WARN: Removed duplicated region for block: B:1274:0x0e6d A[Catch: IOException -> 0x0e77, all -> 0x0ef6, TRY_LEAVE, TryCatch #1 {IOException -> 0x0e77, blocks: (B:1270:0x0e2f, B:1271:0x0e32, B:1273:0x0e38, B:1274:0x0e6d), top: B:1481:0x0e2f }] */
    /* JADX WARN: Removed duplicated region for block: B:1285:0x0ed0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1288:0x0eed A[PHI: r8
      0x0eed: PHI (r8v45 java.lang.Object) = (r8v6 java.lang.Object), (r8v37 java.lang.Object), (r8v46 java.lang.Object) binds: [B:1284:0x0ece, B:926:0x03bd, B:1287:0x0eeb] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1308:0x0f2f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1352:0x104e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1437:0x11b5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1462:0x1222  */
    /* JADX WARN: Removed duplicated region for block: B:1464:0x1230 A[PHI: r6
      0x1230: PHI (r6v78 java.lang.Object) = (r6v0 java.lang.Object), (r6v21 java.lang.Object), (r6v79 java.lang.Object) binds: [B:1453:0x11fa, B:1307:0x0f2d, B:1463:0x122e] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1517:0x0926 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:823:0x0101 A[Catch: all -> 0x011c, TryCatch #9 {all -> 0x011c, blocks: (B:811:0x00ce, B:817:0x00eb, B:821:0x00fb, B:823:0x0101, B:828:0x0116, B:820:0x00f8, B:816:0x00e7), top: B:1493:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:828:0x0116 A[Catch: all -> 0x011c, TRY_LEAVE, TryCatch #9 {all -> 0x011c, blocks: (B:811:0x00ce, B:817:0x00eb, B:821:0x00fb, B:823:0x0101, B:828:0x0116, B:820:0x00f8, B:816:0x00e7), top: B:1493:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:927:0x03bf A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:824:0x0111 -> B:817:0x00eb). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        Object next;
        Object objAfG;
        C0AY c0ay;
        String str;
        Object c0ak;
        Transport transport;
        C48M c48m;
        Object obj2;
        boolean zA1U;
        Object objA02;
        Device device;
        C48M c48m2;
        C0AY c0ay2;
        Object objA00;
        Object c0ak2;
        C0AY c0ay3;
        BluetoothSocket bluetoothSocket;
        InterfaceC880948m interfaceC880948mA02;
        Object objA002;
        Object obj3;
        Object obj4;
        C0AY c0ay4;
        Object objA022;
        String str2;
        Object c43248Kba;
        Object obj5;
        Function1 function1;
        Object c0aw;
        Object obj6;
        C41902JrN c41902JrN;
        Object obj7;
        Object obj8;
        Object obj9;
        Object obj10;
        C4GG c4ggA0m;
        Object obj11;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        HT4 ht4A0J4;
        VersionedCapability versionedCapabilityFromServerValue;
        int i;
        InterfaceC17500kW interfaceC17500kW;
        Object obj12;
        Object obj13;
        int i2;
        Object obj14;
        String str3;
        C0AY c0ay5;
        Object fxCalAccountLinkageInfoForSwitcher;
        Map map;
        Object obj15;
        Object obj16;
        Map map2;
        Object obj17;
        Object obj18;
        Object obj19;
        C4CZ c4cz;
        C43161ux c43161uxBcq;
        Object obj20;
        Device device2;
        C48M c48m3;
        Object objA05 = obj;
        switch (this.f2526$t) {
            case 0:
                objA002 = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C0AX.A01(objA05);
                    Object obj21 = this.A02;
                    InterfaceC12090Wz interfaceC12090Wz = ((MDCoreDeltaHandlingOrchestrator) this.A03).A08.A03;
                    C43258Kbm c43258Kbm = new C43258Kbm(this.A01, obj21, 1);
                    this.A00 = 1;
                    break;
                } else {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                }
                throw AbstractC22352AkD.A0t();
            case 1:
                objAfG = C0AY.A02;
                int i4 = this.A00;
                if (i4 == 0) {
                    C0AX.A01(objA05);
                    MDCoreResnapshotHandler mDCoreResnapshotHandler = (MDCoreResnapshotHandler) this.A03;
                    C36646Hav c36646HavA00 = C36646Hav.A00(mDCoreResnapshotHandler, this.A02, 7);
                    Integer num = (Integer) this.A01;
                    this.A00 = 1;
                    objA02 = MDCoreResnapshotHandler.A00(mDCoreResnapshotHandler, num, this, c36646HavA00);
                    break;
                } else {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
            case 2:
                C0AY c0ay6 = C0AY.A02;
                int i5 = this.A00;
                try {
                    if (i5 == 0) {
                        C0AX.A01(objA05);
                        c4cz = (C4CZ) this.A01;
                        c43161uxBcq = c4cz.Bcq();
                    } else if (i5 == 1) {
                        c43161uxBcq = (C43161ux) this.A03;
                        c4cz = (C4CZ) this.A02;
                        C0AX.A01(objA05);
                        obj20 = objA05;
                        if (AnonymousClass001.A1U(obj20)) {
                            C0Es c0Es = C0Es.A00;
                            c4cz.ADv(null);
                            return c0Es;
                        }
                        InterfaceC880948m interfaceC880948m = (InterfaceC880948m) c43161uxBcq.A00();
                        this.A02 = c4cz;
                        this.A03 = c43161uxBcq;
                        this.A00 = 2;
                        if (interfaceC880948m.Bcs(this) == c0ay6) {
                            return c0ay6;
                        }
                    } else {
                        if (i5 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        c43161uxBcq = (C43161ux) this.A03;
                        c4cz = (C4CZ) this.A02;
                        C0AX.A01(objA05);
                    }
                    this.A02 = c4cz;
                    this.A03 = c43161uxBcq;
                    this.A00 = 1;
                    Object objA01 = c43161uxBcq.A01(this);
                    obj20 = objA01;
                    if (objA01 == c0ay6) {
                        return c0ay6;
                    }
                    if (AnonymousClass001.A1U(obj20)) {
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC111445Km.A00(th, c4cz);
                        throw th2;
                    }
                }
            case 3:
                c0ay4 = C0AY.A02;
                int i6 = this.A00;
                if (i6 == 0) {
                    C0AX.A01(objA05);
                    C39275Il4 c39275Il4 = new C39275Il4();
                    BSM bsm = (BSM) this.A02;
                    c39275Il4.A00 = bsm.A00;
                    InterfaceC44143Krn interfaceC44143Krn = (InterfaceC44143Krn) bsm.A01;
                    obj19 = c39275Il4;
                    if (interfaceC44143Krn != null) {
                        MDCoreDeltaProcessor mDCoreDeltaProcessor = ((C40875JWb) this.A03).A01;
                        this.A00 = 1;
                        Object objA023 = mDCoreDeltaProcessor.A02(interfaceC44143Krn, this);
                        obj19 = objA023;
                        if (objA023 == c0ay4) {
                            return c0ay4;
                        }
                    }
                } else {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA05);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA05);
                    obj19 = objA05;
                }
                Function2 function2 = (Function2) this.A01;
                this.A00 = 2;
                objA022 = function2.invoke(obj19, this);
                if (objA022 == c0ay4) {
                    return c0ay4;
                }
                return C0Es.A00;
            case 4:
                C0AY c0ay7 = C0AY.A02;
                int i7 = this.A00;
                if (i7 == 0) {
                    C0AX.A01(objA05);
                    Function2 function22 = (Function2) this.A02;
                    Object obj22 = this.A03;
                    this.A00 = 1;
                    if (function22.invoke(obj22, this) == c0ay7) {
                        return c0ay7;
                    }
                } else {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                }
                AbstractC42831uN.A04(new C43296KcQ(), (C4D0) this.A01);
                return C0Es.A00;
            case 5:
                objAfG = C0AY.A02;
                int i8 = this.A00;
                if (i8 == 0) {
                    C0AX.A01(objA05);
                    Object obj23 = this.A03;
                    C03G c03gA0x = AbstractC22352AkD.A0x();
                    C07400Ar c07400Ar = new C07400Ar(new SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(null, (Function0) this.A02));
                    C43260Kbp c43260Kbp = new C43260Kbp(0, obj23, c03gA0x, this.A01);
                    this.A00 = 1;
                    objA02 = c07400Ar.collect(c43260Kbp, this);
                    break;
                } else {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
            case 6:
                objAfG = C0AY.A02;
                int i9 = this.A00;
                if (i9 == 0) {
                    C0AX.A01(objA05);
                    Object obj24 = this.A02;
                    Function3 function3 = (Function3) this.A01;
                    JP3 jp3 = ((AnchoredDraggableState) this.A03).A09;
                    this.A00 = 1;
                    objA02 = function3.invoke(jp3, obj24, this);
                    break;
                } else {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
            case 7:
                objAfG = C0AY.A02;
                int i10 = this.A00;
                if (i10 == 0) {
                    C0AX.A01(objA05);
                    C03R c03r = (C03R) this.A02;
                    Object obj25 = c03r.first;
                    Object obj26 = c03r.second;
                    C08Q c08q = (C08Q) this.A01;
                    JP3 jp32 = ((AnchoredDraggableState) this.A03).A09;
                    this.A00 = 1;
                    objA02 = c08q.invoke(jp32, obj25, obj26, this);
                    break;
                } else {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
            case 8:
                C0AY c0ay8 = C0AY.A02;
                int i11 = this.A00;
                Object obj27 = null;
                if (i11 == 0) {
                    C0AX.A01(objA05);
                    C39711Itg c39711Itg = (C39711Itg) this.A03;
                    map = c39711Itg.A07;
                    obj15 = EnumC39759IuS.A02;
                    C40950JZf c40950JZf = (C40950JZf) c39711Itg.A06.get(obj15);
                    if (c40950JZf != null) {
                        C39711Itg c39711Itg2 = (C39711Itg) this.A03;
                        A01(map, obj15, this, 1);
                        Parcelable parcelableA0W = c39711Itg2.A0W(c40950JZf);
                        obj16 = parcelableA0W;
                        if (parcelableA0W == c0ay8) {
                            return c0ay8;
                        }
                    } else {
                        obj16 = null;
                    }
                } else {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        obj17 = this.A02;
                        map2 = (Map) this.A01;
                        C0AX.A01(objA05);
                        obj18 = objA05;
                        obj27 = obj18;
                        C24750yX.A0K(obj27, "null cannot be cast to non-null type libraries.fxcache.model.switcher.FxCalAccountLinkageInfoForSwitcher");
                        map2.put(obj17, obj27);
                        return C0Es.A00;
                    }
                    obj15 = this.A02;
                    map = (Map) this.A01;
                    C0AX.A01(objA05);
                    obj16 = objA05;
                }
                C24750yX.A0K(obj16, "null cannot be cast to non-null type fxcache.model.FxCalAccountLinkageInfo");
                map.put(obj15, obj16);
                C39711Itg c39711Itg3 = (C39711Itg) this.A03;
                map2 = c39711Itg3.A07;
                obj17 = EnumC39759IuS.A03;
                C40950JZf c40950JZf2 = (C40950JZf) c39711Itg3.A06.get(obj17);
                if (c40950JZf2 != null) {
                    C39711Itg c39711Itg4 = (C39711Itg) this.A03;
                    A01(map2, obj17, this, 2);
                    Parcelable parcelableA0W2 = c39711Itg4.A0W(c40950JZf2);
                    obj18 = parcelableA0W2;
                    if (parcelableA0W2 == c0ay8) {
                        return c0ay8;
                    }
                    obj27 = obj18;
                }
                C24750yX.A0K(obj27, "null cannot be cast to non-null type libraries.fxcache.model.switcher.FxCalAccountLinkageInfoForSwitcher");
                map2.put(obj17, obj27);
                return C0Es.A00;
            case 9:
                objAfG = C0AY.A02;
                int i12 = this.A00;
                if (i12 == 0) {
                    C0AX.A01(objA05);
                    C39711Itg c39711Itg5 = (C39711Itg) this.A03;
                    C40950JZf c40950JZf3 = (C40950JZf) this.A01;
                    Object obj28 = this.A02;
                    this.A00 = 1;
                    if (obj28 instanceof FxCalAccountLinkageInfo) {
                        C47R[] c47rArr = FxCalAccountLinkageInfo.A03;
                        FxCalAccountLinkageInfo fxCalAccountLinkageInfo = (FxCalAccountLinkageInfo) obj28;
                        fxCalAccountLinkageInfoForSwitcher = new FxCalAccountLinkageInfo(fxCalAccountLinkageInfo.A01, C39711Itg.A02(obj28, C43856KmS.A00), fxCalAccountLinkageInfo.A00);
                    } else {
                        if (!(obj28 instanceof FxCalAccountLinkageInfoForSwitcher)) {
                            throw AnonymousClass001.A0L("Unsupported data type");
                        }
                        C47R[] c47rArr2 = FxCalAccountLinkageInfoForSwitcher.A03;
                        FxCalAccountLinkageInfoForSwitcher fxCalAccountLinkageInfoForSwitcher2 = (FxCalAccountLinkageInfoForSwitcher) obj28;
                        fxCalAccountLinkageInfoForSwitcher = new FxCalAccountLinkageInfoForSwitcher(fxCalAccountLinkageInfoForSwitcher2.A01, C39711Itg.A02(obj28, C43857KmT.A00), fxCalAccountLinkageInfoForSwitcher2.A00);
                    }
                    C5I4 c5i4 = c39711Itg5.A09;
                    C5I8 c5i8 = c5i4.A02;
                    C08O c08oA1G = AbstractC93734aB.A1G(Parcelable.class);
                    c5i8.A00.get(c08oA1G);
                    AbstractC99654l4.A02(c39711Itg5.A00, c40950JZf3.A03, c5i4.A01(fxCalAccountLinkageInfoForSwitcher, new PolymorphicSerializer(c08oA1G)));
                    C81533qR.A00(c39711Itg5.A03, c40950JZf3.A01.A03, "", null);
                    objA02 = C0Es.A00;
                    break;
                } else {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
            case 10:
                obj3 = objA05;
                c0ay5 = C0AY.A02;
                int i13 = this.A00;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return obj3;
                }
                C0AX.A01(objA05);
                AbstractC22357AkI.A1V((InterfaceC880948m) ((C27511CwS) this.A03).A01.remove(this.A02));
                Object obj29 = this.A03;
                Object obj30 = this.A02;
                Object obj31 = this.A01;
                this.A00 = 1;
                objA002 = AbstractC42831uN.A00(this, new C29049DmB(obj30, (InterfaceC09350Kg) null, obj29, obj31, 37));
                return objA002 != c0ay5 ? c0ay5 : objA002;
            case 11:
                objAfG = C0AY.A02;
                int i14 = this.A00;
                if (i14 == 0) {
                    C0AX.A01(objA05);
                    InterfaceC17500kW interfaceC17500kW2 = (InterfaceC17500kW) this.A01;
                    C43258Kbm c43258Kbm2 = new C43258Kbm(this.A03, this.A02, 5);
                    this.A00 = 1;
                    objA02 = interfaceC17500kW2.collect(c43258Kbm2, this);
                    break;
                } else {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
            case 12:
                objAfG = C0AY.A02;
                int i15 = this.A00;
                if (i15 == 0) {
                    C0AX.A01(objA05);
                    C23154Ay6 c23154Ay6 = (C23154Ay6) this.A03;
                    long j = C23154Ay6.A0k;
                    InterfaceC12030Wt interfaceC12030Wt = c23154Ay6.A0T;
                    C40316J9l c40316J9l = (C40316J9l) this.A02;
                    PsiToolQueryPlan psiToolQueryPlan = (PsiToolQueryPlan) this.A01;
                    KLR klr = new KLR();
                    klr.A01 = c40316J9l;
                    klr.A00 = psiToolQueryPlan;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A00 = 1;
                    objA02 = interfaceC12030Wt.emit(klr, this);
                    break;
                } else {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
            case 13:
                obj3 = objA05;
                c0ay5 = C0AY.A02;
                int i16 = this.A00;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return obj3;
                }
                C0AX.A01(objA05);
                C40918JXv c40918JXv = (C40918JXv) this.A02;
                KLU klu = (KLU) this.A03;
                Window window = (Window) this.A01;
                this.A00 = 1;
                C0PP c0ppA15 = AbstractC22357AkI.A15(this);
                PixelCopy.request(window, c40918JXv.A00(), new PixelCopyOnPixelCopyFinishedListenerC48788Nb1(C43991Kom.A01(c0ppA15, 1), 1), klu.A00);
                objA002 = c0ppA15.A00();
                if (objA002 != c0ay5) {
                }
                break;
            case 14:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA05);
                C4D0 c4d0 = (C4D0) this.A02;
                String strA0i = C18P.A0i();
                List list = (List) this.A01;
                Object obj32 = this.A03;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    AbstractC42681u7.A02(null, null, new C29026Dlo(obj32, it.next(), c4d0, strA0i, null, 16), c4d0, 3);
                }
                return C0Es.A00;
            case 15:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA05);
                boolean z = this.A02 instanceof C25875CHv;
                J10 j10 = (J10) this.A01;
                boolean z2 = j10 instanceof C39527IqU;
                if (z) {
                    C39656Isk c39656Isk = (C39656Isk) this.A03;
                    if (z2) {
                        C37454Hqy c37454Hqy = c39656Isk.A0B;
                        if (c37454Hqy == null) {
                            str3 = "editViewModel";
                        } else {
                            C37454Hqy.A04(c37454Hqy, "Add me");
                            C39656Isk.A03((C39656Isk) this.A03, new C39524IqR(null, false));
                        }
                    } else {
                        C37455Hqz c37455Hqz = c39656Isk.A0A;
                        if (c37455Hqz == null) {
                            str3 = "viewModel";
                        } else {
                            C37455Hqz.A05(c37455Hqz, C39521IqO.A00);
                            ImagineGenerationImageRepository imagineGenerationImageRepository = c37455Hqz.A08;
                            imagineGenerationImageRepository.A00 = EnumC39782Iup.A02;
                            C0WC c0wc = imagineGenerationImageRepository.A0B;
                            while (!c0wc.AH4(c0wc.getValue(), KO0.A00)) {
                            }
                            if (j10 instanceof C39529IqW) {
                                C39529IqW c39529IqW = (C39529IqW) j10;
                                String strA0Z = c39529IqW.A01;
                                if (!C37455Hqz.A0C(c37455Hqz, strA0Z)) {
                                    strA0Z = AbstractC10760Rg.A0Z("me ", strA0Z);
                                }
                                C37455Hqz.A08(c37455Hqz, null, null, strA0Z, c39529IqW.A00);
                            } else if (j10 instanceof C39525IqS) {
                                C39525IqS c39525IqS = (C39525IqS) j10;
                                C37455Hqz.A07(c37455Hqz, c39525IqS.A01, c39525IqS.A00);
                            } else if (j10 instanceof C39526IqT) {
                                C39526IqT c39526IqT = (C39526IqT) j10;
                                C37455Hqz.A09(c37455Hqz, c39526IqT.A02, c39526IqT.A00, c39526IqT.A01);
                            } else {
                                C37455Hqz.A02(c37455Hqz);
                            }
                        }
                    }
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                if (z2) {
                    C39656Isk.A03((C39656Isk) this.A03, new C39524IqR(null, false));
                }
                return C0Es.A00;
            case 16:
                objAfG = C0AY.A02;
                int i17 = this.A00;
                i = 1;
                if (i17 == 0) {
                    C0AX.A01(objA05);
                    interfaceC17500kW = (InterfaceC17500kW) this.A02;
                    obj12 = this.A01;
                    obj13 = this.A03;
                    i2 = 11;
                    C43258Kbm c43258Kbm3 = new C43258Kbm(obj13, obj12, i2);
                    this.A00 = i;
                    objA02 = interfaceC17500kW.collect(c43258Kbm3, this);
                    break;
                } else {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
            case 17:
                objAfG = C0AY.A02;
                int i18 = this.A00;
                i = 1;
                if (i18 == 0) {
                    C0AX.A01(objA05);
                    interfaceC17500kW = (InterfaceC17500kW) this.A02;
                    obj12 = this.A01;
                    obj13 = this.A03;
                    i2 = 12;
                    C43258Kbm c43258Kbm32 = new C43258Kbm(obj13, obj12, i2);
                    this.A00 = i;
                    objA02 = interfaceC17500kW.collect(c43258Kbm32, this);
                    break;
                } else {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
            case 18:
                C0AY c0ay9 = C0AY.A02;
                int i19 = this.A00;
                if (i19 == 0) {
                    C0AX.A01(objA05);
                    ImagineEditCanvasRepository imagineEditCanvasRepository = ((C37453Hqx) this.A03).A03;
                    ImagineGeneratedMedia imagineGeneratedMedia = (ImagineGeneratedMedia) this.A01;
                    ImagineGeneratedMedia imagineGeneratedMedia2 = (ImagineGeneratedMedia) this.A02;
                    this.A00 = 1;
                    Object objA024 = imagineEditCanvasRepository.A03.A02(ImageAspectRatio.A03, imagineGeneratedMedia, imagineGeneratedMedia2, this);
                    obj14 = objA024;
                    if (objA024 == c0ay9) {
                        return c0ay9;
                    }
                } else {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    obj14 = objA05;
                }
                JGU jgu = (JGU) obj14;
                if (jgu instanceof C25860CHg) {
                    C37453Hqx.A02(new C41763Jn8(C42852KNx.A00, null, (ImagineGeneratedMedia) ((C25860CHg) jgu).A00, (ImagineGeneratedMedia) this.A01, null, true), (C37453Hqx) this.A03, null);
                } else {
                    if (!(jgu instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    C37453Hqx.A04((C37453Hqx) this.A03, (ImagineError) ((C39433Iox) jgu).A00, (ImagineGeneratedMedia) this.A01, null);
                }
                return C0Es.A00;
            case 19:
                objAfG = C0AY.A02;
                int i20 = this.A00;
                i = 1;
                if (i20 == 0) {
                    C0AX.A01(objA05);
                    interfaceC17500kW = (InterfaceC17500kW) this.A02;
                    obj12 = this.A01;
                    obj13 = this.A03;
                    i2 = 14;
                    C43258Kbm c43258Kbm322 = new C43258Kbm(obj13, obj12, i2);
                    this.A00 = i;
                    objA02 = interfaceC17500kW.collect(c43258Kbm322, this);
                    break;
                } else {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
            case 20:
                C0AY c0ay10 = C0AY.A02;
                int i21 = this.A00;
                if (i21 == 0) {
                    C0AX.A01(objA05);
                    AnonymousClass473 anonymousClass473 = ((R7G) this.A03).A04;
                    C24750yX.A0G(anonymousClass473, 0);
                    FbUserSession fbUserSession = (FbUserSession) anonymousClass473;
                    Map mapA00 = AbstractC175188Fq.A00(((R7G) this.A03).A00, (C175138Fk) AbstractC272018e.A05(67992));
                    C24750yX.A0C(mapA00);
                    C58472je c58472jeA00 = C92F.A00(mapA00);
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    C24750yX.A0G(((R7G) this.A03).A04, 0);
                    AbstractC165637oT.A12(FbInjector.A00());
                    graphQlQueryParamSetA0U.A06("id", C18N.A1X(C1CO.A08(), 36324071727518902L) ? "514103198082567" : "1508018619809563");
                    C24750yX.A0F(c58472jeA00);
                    graphQlQueryParamSetA0U.A01(c58472jeA00, AbstractC165597oP.A00(53));
                    C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C38092I7h.class, null, "FBMEmuEffectQuery", null, "fbandroid", null, -105963528, 0, 2501093043L, 2501093043L, false, true));
                    C24750yX.A0G(((R7G) this.A03).A04, 0);
                    AbstractC93764aE.A0h();
                    ((AbstractC91064Mx) c84793wtA0F).A03 = C18N.A0B(C1CO.A08(), 36605546704346827L);
                    C24750yX.A0G(((R7G) this.A03).A04, 0);
                    AbstractC93764aE.A0h();
                    c84793wtA0F.A04 = C18N.A0B(C1CO.A08(), 36605546704412364L);
                    C41916Jrg.A02(EnumC40075Izp.A0a, (C41916Jrg) this.A01);
                    SettableFuture settableFutureA0T = AbstractC93744aC.A0T(fbUserSession, c84793wtA0F);
                    this.A00 = 1;
                    Object objA003 = C5L7.A00(settableFutureA0T, this);
                    obj11 = objA003;
                    if (objA003 == c0ay10) {
                        return c0ay10;
                    }
                } else {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    obj11 = objA05;
                }
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj11;
                C41916Jrg.A02(EnumC40075Izp.A0Z, (C41916Jrg) this.A01);
                if (abstractC1519679d == null) {
                    function1 = (Function1) this.A02;
                    c0aw = C39534Iqb.A00;
                } else {
                    HT4 ht4 = (HT4) abstractC1519679d.BAr();
                    if (ht4 != null && (ht4A0J = C18N.A0J(ht4, C38091I7g.class, -1010122401, -1445268631)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, C38090I7f.class, -1306084975, -864522865)) != null && (ht4A0J3 = C18N.A0J(ht4A0J2, C38089I7e.class, 297668752, 1525892407)) != null && (ht4A0J4 = C18N.A0J(ht4A0J3, C38088I7d.class, 2066854973, 1214642794)) != null) {
                        MIJ mij = MIJ.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                        ARRequestAsset.CompressionMethod compressionMethodFromString = ht4A0J4.A0h(mij, -2051744141) != null ? ARRequestAsset.CompressionMethod.fromString(AbstractC36437HSs.A14(ht4A0J4, mij, -2051744141)) : ARRequestAsset.CompressionMethod.ZIP;
                        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J4, C38087I7c.class, -2095121329, 649064474);
                        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA0x);
                        Iterator<E> it2 = immutableListA0x.iterator();
                        while (it2.hasNext()) {
                            HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                            String strA0m = ht4A0V.A0m();
                            if (strA0m == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            String strA0t = ht4A0V.A0t(-553259998);
                            if (strA0t == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            ImmutableList immutableListA0R = AbstractC93764aE.A0R(ht4A0V, 1492260284);
                            String strA0n = ht4A0V.A0n();
                            if (strA0n == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            arrayListA1R.add(new AREffectAsyncAsset(strA0m, strA0t, immutableListA0R, strA0n, compressionMethodFromString, false));
                        }
                        String strA0l = ht4A0J2.A0l();
                        if (strA0l == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String strA0n2 = ht4A0J4.A0n();
                        if (strA0n2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String strA0m2 = ht4A0J2.A0m();
                        if (strA0m2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String strA0m3 = ht4A0J3.A0m();
                        if (strA0m3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String strA0t2 = ht4A0J4.A0t(1152095023);
                        if (strA0t2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        long intValue = ht4A0J4.getIntValue(1681295657);
                        long intValue2 = ht4A0J4.getIntValue(789880110);
                        C24750yX.A0F(compressionMethodFromString);
                        ImmutableList immutableListA0c = ht4A0J3.A0c(-1269628825, C38086I7b.class, -945266937);
                        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
                        Iterator<E> it3 = immutableListA0c.iterator();
                        while (it3.hasNext()) {
                            HT4 ht4A0V2 = AbstractC93734aB.A0V(it3);
                            String strA0t3 = ht4A0V2.A0t(-1096319662);
                            if (strA0t3 != null && (versionedCapabilityFromServerValue = VersionedCapability.fromServerValue(strA0t3)) != null) {
                                arrayListA0y.add(new ARCapabilityMinVersionModeling(versionedCapabilityFromServerValue, ht4A0V2.getIntValue(-294914069)));
                            }
                        }
                        String strA0t4 = ht4A0J4.A0t(-553259998);
                        if (strA0t4 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        String strA0t5 = ht4A0J3.A0t(1113849080);
                        if (strA0t5 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        boolean booleanValue = ht4A0J4.getBooleanValue(302666991);
                        boolean booleanValue2 = ht4A0J2.getBooleanValue(-1026561853);
                        C24750yX.A0G(compressionMethodFromString, 12);
                        R7G r7g = (R7G) this.A03;
                        InterfaceC56142Rwh interfaceC56142Rwh = r7g.A01;
                        if (interfaceC56142Rwh == null) {
                            C24750yX.A0O("arEffectController");
                            throw C0RU.createAndThrow();
                        }
                        C48168MvA c48168MvA = r7g.A03;
                        C24750yX.A0C(c48168MvA);
                        C41916Jrg c41916Jrg = (C41916Jrg) this.A01;
                        Function1 function12 = (Function1) this.A02;
                        AbstractC22360AkL.A1O(c41916Jrg, function12);
                        QJU qju = new QJU();
                        qju.A03 = false;
                        qju.A02 = false;
                        qju.A00 = false;
                        qju.A01 = false;
                        interfaceC56142Rwh.Cyd(ARRequestAsset.A00(compressionMethodFromString, null, strA0l, "ignoredFilename", strA0n2, strA0m2, strA0m3, strA0t2, null, strA0t4, strA0t5, arrayListA0y, arrayListA1R, intValue, intValue2, false, false, booleanValue, booleanValue2), qju, new K4E(c41916Jrg, function12), c48168MvA, strA0m2);
                        return C0Es.A00;
                    }
                    function1 = (Function1) this.A02;
                    c0aw = C39533Iqa.A00;
                }
                function1.invoke(c0aw);
                return C0Es.A00;
            case 21:
                C0AY c0ay11 = C0AY.A02;
                int i22 = this.A00;
                if (i22 == 0) {
                    C0AX.A01(objA05);
                    C39563Ir4.A02((C39563Ir4) this.A03, null);
                    C39563Ir4 c39563Ir4 = (C39563Ir4) this.A03;
                    c41902JrN = c39563Ir4.A06.A00;
                    MEmuDataRepository mEmuDataRepository = c39563Ir4.A05;
                    Bitmap bitmap = (Bitmap) this.A01;
                    this.A02 = c41902JrN;
                    this.A00 = 1;
                    Object objA03 = mEmuDataRepository.A03(bitmap, this);
                    obj7 = objA03;
                    if (objA03 == c0ay11) {
                        return c0ay11;
                    }
                } else {
                    if (i22 != 1) {
                        if (i22 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA05);
                        obj8 = objA05;
                        obj9 = (InterfaceC44739L3v) obj8;
                        if (obj9 != null && (obj10 = (InterfaceC44738L3u) ((HT4) obj9).A0L(723625093, C38213IBy.class, -1155789843)) != null) {
                            c4ggA0m = ECI.A0m(((HT4) obj10).A0c(1097546742, C38212IBx.class, 1014477773));
                            while (true) {
                                if (c4ggA0m.hasNext()) {
                                    C39563Ir4.A02((C39563Ir4) this.A03, null);
                                } else if (((HT4) ((InterfaceC44737L3t) c4ggA0m.next())).A0h(EnumC40016Iyf.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1700459158) != EnumC40016Iyf.VERIFIED) {
                                    C40961JZq c40961JZq = ((C39563Ir4) this.A03).A09;
                                    if (c40961JZq == null) {
                                        C24750yX.A0O("navigationManager");
                                        throw C0RU.createAndThrow();
                                    }
                                    c40961JZq.A01();
                                    C0WC c0wc2 = ((C39563Ir4) this.A03).A0K;
                                    while (!c0wc2.AH4(c0wc2.getValue(), EnumC39835Ivg.A05)) {
                                    }
                                }
                            }
                        }
                        return C0Es.A00;
                    }
                    c41902JrN = (C41902JrN) this.A02;
                    C0AX.A01(objA05);
                    obj7 = objA05;
                }
                C39563Ir4 c39563Ir42 = (C39563Ir4) this.A03;
                c39563Ir42.A06 = C41902JrN.A01(c39563Ir42.A06, new C41749Jmu((Bitmap) this.A01, C0RG.A0C, (String) obj7), c41902JrN.A01);
                C41916Jrg.A00(EnumC40075Izp.A02, null, EnumC40042IzI.CENTER, null, null, null, null, ((C39563Ir4) this.A03).A04, null, null, null, null, null, false);
                C41749Jmu c41749Jmu = ((C39563Ir4) this.A03).A06.A00.A00;
                if (c41749Jmu != null) {
                    List listA07 = C24750yX.A07(c41749Jmu);
                    MEmuDataRepository mEmuDataRepository2 = ((C39563Ir4) this.A03).A05;
                    this.A02 = null;
                    this.A00 = 2;
                    Object objA052 = mEmuDataRepository2.A05(listA07, this);
                    obj8 = objA052;
                    if (objA052 == c0ay11) {
                        return c0ay11;
                    }
                    obj9 = (InterfaceC44739L3v) obj8;
                    if (obj9 != null) {
                        c4ggA0m = ECI.A0m(((HT4) obj10).A0c(1097546742, C38212IBx.class, 1014477773));
                        while (true) {
                            if (c4ggA0m.hasNext()) {
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 22:
                C0AY c0ay12 = C0AY.A02;
                int i23 = this.A00;
                if (i23 == 0) {
                    C0AX.A01(objA05);
                    ImagineSharedNetworkService imagineSharedNetworkService = (ImagineSharedNetworkService) this.A03;
                    Context context = imagineSharedNetworkService.A00;
                    AnonymousClass473 anonymousClass4732 = imagineSharedNetworkService.A02;
                    Bitmap bitmap2 = (Bitmap) this.A01;
                    KLH klh = (KLH) this.A02;
                    this.A00 = 1;
                    Object objA004 = JGT.A00(context, bitmap2, anonymousClass4732, klh, this);
                    obj6 = objA004;
                    if (objA004 == c0ay12) {
                        return c0ay12;
                    }
                } else {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    obj6 = objA05;
                }
                return ((C53928Qj7) obj6).A05;
            case 23:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA05);
                AbstractC22356AkH.A1S(this.A01);
                function1 = ((ImagineVideoViewModel) this.A03).A0L;
                c0aw = new C0AW(this.A02);
                function1.invoke(c0aw);
                return C0Es.A00;
            case 24:
                c0ay4 = C0AY.A02;
                int i24 = this.A00;
                if (i24 == 0) {
                    C0AX.A01(objA05);
                    Application application = ((AndroidViewModel) this.A03).application;
                    C24750yX.A0K(application, AbstractC22351AkC.A00(13));
                    File file = (File) this.A02;
                    C43987Koe c43987KoeA00 = C43987Koe.A00(this.A01, this.A03, 30);
                    this.A00 = 1;
                    C0G7 c0g7A00 = C0G6.A00(new VideoTrimmerUtil$extractFrames$2(application, new C54555RAq(AbstractC53315QBw.A00, false), new RBA(), new RBO(), new RBT(), file, null, c43987KoeA00, 1, 60));
                    obj5 = c0g7A00;
                    if (c0g7A00 == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i24 != 1) {
                        if (i24 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA05);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA05);
                    obj5 = objA05;
                }
                C43343Kdn c43343Kdn = new C43343Kdn(this.A03, 8);
                this.A00 = 2;
                objA022 = C0B1.A00(this, c43343Kdn, (InterfaceC17500kW) obj5);
                if (objA022 == c0ay4) {
                }
                return C0Es.A00;
            case 25:
                c0ay4 = C0AY.A02;
                int i25 = this.A00;
                if (i25 == 0) {
                    C0AX.A01(objA05);
                    DeterministicThreadAIViewModel deterministicThreadAIViewModel = (DeterministicThreadAIViewModel) this.A03;
                    C41952JsM c41952JsM = deterministicThreadAIViewModel.A03;
                    String str4 = ((C39587Ird) this.A02).A04;
                    C39667Isv c39667Isv = deterministicThreadAIViewModel.A04;
                    this.A00 = 1;
                    C41612JkS c41612JkS = c41952JsM.A02;
                    String str5 = c39667Isv.A02;
                    String str6 = c39667Isv.A03;
                    Integer num2 = c39667Isv.A01;
                    Integer num3 = C0RG.A0Y;
                    Integer num4 = C0RG.A00;
                    C24750yX.A0G(str5, 1);
                    C24750yX.A0G(str6, 2);
                    AbstractC22363AkO.A0u(3, num2, num3, num4, str4);
                    C42462K8m c42462K8mA00 = JHL.A00();
                    C58472je c58472jeA0H = AbstractC22352AkD.A0H(183);
                    int iIntValue = num2.intValue();
                    if (iIntValue == 0) {
                        str2 = "IG_DIRECT";
                    } else {
                        if (iIntValue != 1) {
                            throw C18N.A16();
                        }
                        str2 = "MESSENGER";
                    }
                    c58472jeA0H.A0A("surface_type", str2);
                    c58472jeA0H.A0A("task_name", C41612JkS.A01(num3));
                    C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(187);
                    C58472je c58472jeA0H3 = AbstractC22352AkD.A0H(189);
                    c58472jeA0H3.A0A("thread_id", str5);
                    c58472jeA0H3.A0A("thread_type", str6);
                    AbstractC36439HSu.A1O(c58472jeA0H3, c58472jeA0H2);
                    C58472je c58472jeA0H4 = AbstractC22352AkD.A0H(188);
                    c58472jeA0H4.A0A("param", "question");
                    c58472jeA0H4.A0A("value", str4);
                    c43248Kba = new C43248Kba(c41952JsM, C41612JkS.A00(c58472jeA0H2, c58472jeA0H4, c58472jeA0H, c42462K8mA00, c41612JkS), 5);
                } else {
                    if (i25 != 1) {
                        if (i25 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA05);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA05);
                    c43248Kba = objA05;
                }
                C43258Kbm c43258Kbm4 = new C43258Kbm(this.A02, this.A01, 21);
                this.A00 = 2;
                objA022 = ((InterfaceC17500kW) c43248Kba).collect(c43258Kbm4, this);
                if (objA022 == c0ay4) {
                }
                return C0Es.A00;
            case 26:
                c0ay2 = C0AY.A02;
                int i26 = this.A00;
                if (i26 != 0) {
                    if (i26 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
                C0AX.A01(objA05);
                C4KY c4ky = (C4KY) this.A03;
                C43762Kkk c43762KkkA01 = C43762Kkk.A01(((C4JT) this.A02).ASc(new C28014DIl(c4ky, 26), new C42441K7r(c4ky, 2), (InterfaceC89604Fx) this.A01, C1E5.A01), 20);
                this.A00 = 1;
                objA00 = AbstractC85313yE.A00(this, c43762KkkA01, c4ky);
                if (objA00 == c0ay2) {
                    return c0ay2;
                }
                return C0Es.A00;
            case 27:
                c0ay2 = C0AY.A02;
                int i27 = this.A00;
                if (i27 != 0) {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
                C0AX.A01(objA05);
                MetaAINuxRepository metaAINuxRepository = new MetaAINuxRepository((Application) this.A01, (AnonymousClass473) this.A03);
                EnumC39908Iwr enumC39908Iwr = (EnumC39908Iwr) this.A02;
                this.A00 = 1;
                if (enumC39908Iwr != EnumC39908Iwr.A0A) {
                    objA00 = metaAINuxRepository.A02.A02(enumC39908Iwr, this);
                    if (objA00 != c0ay2) {
                    }
                    if (objA00 == c0ay2) {
                    }
                    return C0Es.A00;
                }
                objA00 = C0Es.A00;
                if (objA00 == c0ay2) {
                }
                return C0Es.A00;
            case 28:
                c0ay4 = C0AY.A02;
                int i28 = this.A00;
                if (i28 != 0) {
                    if (i28 != 1 && i28 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
                C0AX.A01(objA05);
                TaskViewModel taskViewModel = (TaskViewModel) this.A03;
                if (taskViewModel.A04.A0B != null) {
                    C40945JZa c40945JZaA00 = TaskViewModel.A00(taskViewModel);
                    if (C24750yX.areEqual(c40945JZaA00.A03, ((TaskViewModel) this.A03).A04.A0B)) {
                        TaskViewModel taskViewModel2 = (TaskViewModel) this.A03;
                        Function0 function0 = (Function0) this.A02;
                        Function0 function02 = (Function0) this.A01;
                        this.A00 = 1;
                        objA022 = TaskViewModel.A02(c40945JZaA00, taskViewModel2, null, this, function0, function02);
                        if (objA022 == c0ay4) {
                        }
                    }
                } else {
                    Integer num5 = ((HT5) taskViewModel.A06.getValue()).A06;
                    if (num5 != null) {
                        TaskViewModel taskViewModel3 = (TaskViewModel) this.A03;
                        Function0 function03 = (Function0) this.A02;
                        Function0 function04 = (Function0) this.A01;
                        int iIntValue2 = num5.intValue();
                        C40945JZa c40945JZaA01 = TaskViewModel.A01(taskViewModel3, iIntValue2);
                        if (c40945JZaA01 != null) {
                            Integer numA0k = AbstractC22352AkD.A0k(iIntValue2);
                            this.A00 = 2;
                            objA022 = TaskViewModel.A02(c40945JZaA01, taskViewModel3, numA0k, this, function03, function04);
                            if (objA022 == c0ay4) {
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 29:
                c0ay3 = C0AY.A02;
                int i29 = this.A00;
                if (i29 != 0) {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return obj;
                }
                C0AX.A01(objA05);
                WriteSuggestionsRepository writeSuggestionsRepository = (WriteSuggestionsRepository) this.A03;
                Application application2 = writeSuggestionsRepository.A00;
                AnonymousClass473 anonymousClass4733 = writeSuggestionsRepository.A02;
                Bitmap bitmap3 = (Bitmap) this.A01;
                KLH klh2 = new KLH((EnumC44931LCz) this.A02, 50, true);
                this.A00 = 1;
                objAfG = JGT.A00(application2, bitmap3, anonymousClass4733, klh2, this);
                return objAfG == c0ay3 ? c0ay3 : objAfG;
            case 30:
                C0AY c0ay13 = C0AY.A02;
                int i30 = this.A00;
                if (i30 == 0) {
                    C0AX.A01(objA05);
                    Object obj33 = this.A02;
                    C42895KPv c42895KPv = (C42895KPv) this.A03;
                    InterfaceC12030Wt interfaceC12030Wt2 = c42895KPv.A0b;
                    C43260Kbp c43260Kbp2 = new C43260Kbp(6, obj33, c42895KPv, this.A01);
                    this.A00 = 1;
                    if (interfaceC12030Wt2.collect(c43260Kbp2, this) == c0ay13) {
                        return c0ay13;
                    }
                } else {
                    if (i30 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                }
                throw AbstractC22352AkD.A0t();
            case 31:
                C0AY c0ay14 = C0AY.A02;
                int i31 = this.A00;
                if (i31 == 0) {
                    C0AX.A01(objA05);
                    InterfaceC44567Kyn interfaceC44567Kyn = (InterfaceC44567Kyn) this.A02;
                    C41877Jqx c41877Jqx = ((LinkConnectionJob) this.A03).A08;
                    UUID uuid = (UUID) this.A01;
                    long jA0F = AbstractC36436HSr.A0F(uuid);
                    LinkConnectionJob linkConnectionJob = (LinkConnectionJob) this.A03;
                    IFF iff = linkConnectionJob.A04;
                    UUID uuid2 = (UUID) iff.A02;
                    int i32 = iff.A00;
                    int i33 = linkConnectionJob.A03;
                    C18O.A1L(uuid, 1, uuid2);
                    C41877Jqx.A02(EnumC40071Izl.SOCKET_CONNECTION_START, c41877Jqx, uuid2, uuid, i32, i33, jA0F);
                    LinkConnectionJob linkConnectionJob2 = (LinkConnectionJob) this.A03;
                    UUID uuid3 = (UUID) this.A01;
                    C24750yX.A0F(uuid3);
                    this.A00 = 1;
                    Object objA005 = LinkConnectionJob.A00(linkConnectionJob2, interfaceC44567Kyn, uuid3, this);
                    obj4 = objA005;
                    if (objA005 == c0ay14) {
                        return c0ay14;
                    }
                } else {
                    if (i31 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    obj4 = objA05;
                }
                Result result = (Result) obj4;
                C43994Kop.A02(result, this.A01, this.A03, 39);
                C43994Kop.A01(result, this.A01, this.A03, 40);
                return result;
            case 32:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA05);
                InterfaceC44567Kyn interfaceC44567Kyn2 = (InterfaceC44567Kyn) this.A02;
                LinkConnectionJob linkConnectionJob3 = (LinkConnectionJob) this.A03;
                Object obj34 = this.A01;
                C24750yX.A0F(obj34);
                C39705ItX c39705ItX = C39705ItX.A00;
                String str7 = linkConnectionJob3.A0E;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("[session=");
                sbA0k.append(obj34);
                AbstractC42362K4q.A05(c39705ItX, "] Creating preamble link...", str7, sbA0k);
                try {
                    AbstractC52734PsS abstractC52734PsSACe = interfaceC44567Kyn2.ACe();
                    C53999QlK c53999QlK = linkConnectionJob3.A06;
                    c53999QlK.A0D.compareAndSet(true, false);
                    c53999QlK.A0E.compareAndSet(true, false);
                    c53999QlK.A08(abstractC52734PsSACe, null);
                    c53999QlK.A07(abstractC52734PsSACe);
                    return AbstractC42006Jte.A02(C18N.A17(abstractC52734PsSACe, interfaceC44567Kyn2));
                } catch (IllegalStateException unused) {
                    StringBuilder sbA0y = AbstractC36438HSt.A0y(obj34, "[session=");
                    sbA0y.append("] Failed to attach ");
                    EnumC39827IvY enumC39827IvY = linkConnectionJob3.A0A;
                    sbA0y.append(enumC39827IvY);
                    AbstractC42362K4q.A04(c39705ItX, " link to preamble pipeline", str7, sbA0y);
                    interfaceC44567Kyn2.close();
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    AbstractC93744aC.A1N(enumC39827IvY, "Failed to attach ", " link to preamble pipeline", sbA0k2);
                    return AbstractC42006Jte.A00(C0RG.A01, sbA0k2.toString(), 1015);
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c0ay3 = C0AY.A02;
                int i34 = this.A00;
                if (i34 != 0) {
                    if (i34 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return obj;
                }
                C0AX.A01(objA05);
                C03R c03r2 = (C03R) this.A02;
                Object obj35 = c03r2.first;
                InterfaceC44567Kyn interfaceC44567Kyn3 = (InterfaceC44567Kyn) c03r2.second;
                LinkConnectionJob linkConnectionJob4 = (LinkConnectionJob) this.A03;
                UUID uuid4 = (UUID) this.A01;
                C24750yX.A0F(uuid4);
                this.A00 = 1;
                C39705ItX c39705ItX2 = C39705ItX.A00;
                String str8 = linkConnectionJob4.A0E;
                StringBuilder sbA0w = AbstractC36438HSt.A0w();
                sbA0w.append(uuid4);
                AbstractC42362K4q.A05(c39705ItX2, "] Performing airshield...", str8, sbA0w);
                Connection connection = linkConnectionJob4.A07;
                linkConnectionJob4.A01 = new ConstellationAuthentication(uuid4, connection, linkConnectionJob4.A0D, linkConnectionJob4.A09);
                AtomicBoolean atomicBooleanA1K = AbstractC36435HSq.A1K(false);
                C0PP c0ppA152 = AbstractC22357AkI.A15(this);
                C41877Jqx c41877Jqx2 = linkConnectionJob4.A08;
                long jCurrentTimeMillis = System.currentTimeMillis();
                IFF iff2 = linkConnectionJob4.A04;
                UUID uuid5 = (UUID) iff2.A02;
                int i35 = iff2.A00;
                int i36 = linkConnectionJob4.A03;
                int iA0A = AbstractC165627oS.A0A(uuid4, uuid5, 1);
                C41877Jqx.A02(EnumC40071Izl.ENCRYPTION_START, c41877Jqx2, uuid5, uuid4, i35, i36, jCurrentTimeMillis);
                long j2 = LinkConnectionJob.A0P;
                C52852PuX c52852PuX = new C52852PuX();
                c52852PuX.A00 = j2;
                c52852PuX.A01 = j2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C53999QlK c53999QlK2 = linkConnectionJob4.A06;
                Looper mainLooper = Looper.getMainLooper();
                C43783Kl5 c43783Kl5 = new C43783Kl5(linkConnectionJob4, interfaceC44567Kyn3, uuid4, atomicBooleanA1K, c0ppA152, 2);
                HTP htp = new HTP(8, c0ppA152, obj35, uuid4, linkConnectionJob4, interfaceC44567Kyn3, atomicBooleanA1K);
                C43783Kl5 c43783Kl52 = new C43783Kl5(linkConnectionJob4, interfaceC44567Kyn3, uuid4, atomicBooleanA1K, c0ppA152, iA0A);
                HZH hzh = new HZH(linkConnectionJob4, 16);
                C22534AnD c22534AnD = new C22534AnD(49, c0ppA152, atomicBooleanA1K, interfaceC44567Kyn3, linkConnectionJob4, uuid4);
                C24750yX.A0G(connection, 1);
                C24750yX.A0G(c53999QlK2, 2);
                linkConnectionJob4.A00 = new C54038Qmm(mainLooper, c53999QlK2, c52852PuX, connection, hzh, c22534AnD, c43783Kl5, htp, c43783Kl52);
                c53999QlK2.A0E.compareAndSet(false, true);
                Function1 function13 = linkConnectionJob4.A0I;
                if (function13 != null) {
                    function13.invoke(interfaceC44567Kyn3);
                }
                C54038Qmm c54038Qmm = linkConnectionJob4.A00;
                if (c54038Qmm != null) {
                    C54038Qmm.A01(c54038Qmm, new C55043RYg(c54038Qmm, 12));
                }
                c53999QlK2.A06();
                objAfG = c0ppA152.A00();
                if (objAfG == c0ay3) {
                }
                break;
            case 34:
                C0AY c0ay15 = C0AY.A02;
                int i37 = this.A00;
                if (i37 == 0) {
                    C0AX.A01(objA05);
                    bluetoothSocket = (BluetoothSocket) this.A01;
                    BluetoothSocketWrapper bluetoothSocketWrapper = (BluetoothSocketWrapper) this.A03;
                    bluetoothSocketWrapper.A01 = bluetoothSocket;
                    interfaceC880948mA02 = AbstractC42681u7.A02(null, null, new C36564HYr(bluetoothSocket, bluetoothSocketWrapper, (InterfaceC09350Kg) null, 40), bluetoothSocketWrapper.A06, 3);
                    try {
                        bluetoothSocket.connect();
                        A01(bluetoothSocket, interfaceC880948mA02, this, 1);
                        if (AbstractC42901uW.A00(this, interfaceC880948mA02) == c0ay15) {
                            return c0ay15;
                        }
                        if (bluetoothSocket.isConnected()) {
                        }
                        A01(objA002, null, this, 2);
                    } catch (IOException e) {
                        e = e;
                        C39705ItX c39705ItX3 = C39705ItX.A00;
                        StringBuilder sbA0n = AnonymousClass001.A0n("[session=");
                        sbA0n.append(((BluetoothSocketWrapper) this.A03).A03);
                        AbstractC42362K4q.A07(c39705ItX3, "] Initial connection failed", "BluetoothSocketWrapper", sbA0n, e);
                        StringBuilder sbA0k3 = AnonymousClass001.A0k();
                        sbA0k3.append("\n                The ");
                        sbA0k3.append(((BluetoothSocketWrapper) this.A03).A02);
                        sbA0k3.append(" socket failed due to an IOException upon initial connection.\n                This is usually normal. This means the connection is not available to the device\n                such as being too far away, offline, or this ");
                        sbA0k3.append(((BluetoothSocketWrapper) this.A03).A02);
                        AbstractC36438HSt.A1W(" is not running on the\n                device: ", sbA0k3, e);
                        objA002 = AbstractC42006Jte.A00(C0RG.A0C, AbstractC18280lx.A0m(AnonymousClass001.A0e("\"))\n                ", sbA0k3)), 1012);
                        A01(objA002, null, this, 3);
                        if (AbstractC42901uW.A00(this, interfaceC880948mA02) == c0ay15) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        A01(th, null, this, 4);
                        if (AbstractC42901uW.A00(this, interfaceC880948mA02) == c0ay15) {
                            return c0ay15;
                        }
                    }
                } else {
                    if (i37 != 1) {
                        if (i37 == 2 || i37 == 3) {
                            obj3 = this.A01;
                            C0AX.A01(objA05);
                            return obj3;
                        }
                        Throwable th4 = (Throwable) this.A01;
                        C0AX.A01(objA05);
                        throw th4;
                    }
                    interfaceC880948mA02 = (InterfaceC880948m) this.A02;
                    bluetoothSocket = (BluetoothSocket) this.A01;
                    try {
                        C0AX.A01(objA05);
                        if (bluetoothSocket.isConnected()) {
                            C39705ItX c39705ItX4 = C39705ItX.A00;
                            StringBuilder sbA0n2 = AnonymousClass001.A0n("[session=");
                            sbA0n2.append(((BluetoothSocketWrapper) this.A03).A03);
                            AbstractC42362K4q.A04(c39705ItX4, "] Connection timed out after 10000 milliseconds", "BluetoothSocketWrapper", sbA0n2);
                            StringBuilder sbA0k4 = AnonymousClass001.A0k();
                            sbA0k4.append("The ");
                            sbA0k4.append(((BluetoothSocketWrapper) this.A03).A02);
                            objA002 = AbstractC42006Jte.A00(C0RG.A0C, AnonymousClass001.A0e(" socket initial connection timed out after 10000 milliseconds.", sbA0k4), 1042);
                        } else {
                            objA002 = AbstractC42006Jte.A02(C0Es.A00);
                        }
                        A01(objA002, null, this, 2);
                    } catch (IOException e2) {
                        e = e2;
                        C39705ItX c39705ItX32 = C39705ItX.A00;
                        StringBuilder sbA0n3 = AnonymousClass001.A0n("[session=");
                        sbA0n3.append(((BluetoothSocketWrapper) this.A03).A03);
                        AbstractC42362K4q.A07(c39705ItX32, "] Initial connection failed", "BluetoothSocketWrapper", sbA0n3, e);
                        StringBuilder sbA0k32 = AnonymousClass001.A0k();
                        sbA0k32.append("\n                The ");
                        sbA0k32.append(((BluetoothSocketWrapper) this.A03).A02);
                        sbA0k32.append(" socket failed due to an IOException upon initial connection.\n                This is usually normal. This means the connection is not available to the device\n                such as being too far away, offline, or this ");
                        sbA0k32.append(((BluetoothSocketWrapper) this.A03).A02);
                        AbstractC36438HSt.A1W(" is not running on the\n                device: ", sbA0k32, e);
                        objA002 = AbstractC42006Jte.A00(C0RG.A0C, AbstractC18280lx.A0m(AnonymousClass001.A0e("\"))\n                ", sbA0k32)), 1012);
                        A01(objA002, null, this, 3);
                        if (AbstractC42901uW.A00(this, interfaceC880948mA02) == c0ay15) {
                        }
                    }
                }
                if (AbstractC42901uW.A00(this, interfaceC880948mA02) == c0ay15) {
                    return c0ay15;
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c0ay3 = C0AY.A02;
                int i38 = this.A00;
                if (i38 != 0) {
                    if (i38 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return obj;
                }
                C0AX.A01(objA05);
                BluetoothDevice bluetoothDevice = (BluetoothDevice) this.A02;
                BluetoothLowEnergySocketFactory bluetoothLowEnergySocketFactory = (BluetoothLowEnergySocketFactory) this.A03;
                UUID uuid6 = (UUID) this.A01;
                this.A00 = 1;
                objAfG = BluetoothLowEnergySocketFactory.A02(bluetoothDevice, bluetoothLowEnergySocketFactory, uuid6, this);
                if (objAfG == c0ay3) {
                }
                break;
            case 36:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA05);
                Object obj36 = this.A03;
                C39705ItX c39705ItX5 = C39705ItX.A00;
                StringBuilder sbA0x = AbstractC36438HSt.A0x();
                sbA0x.append(this.A02);
                c39705ItX5.mo0d("GattHandler", AnonymousClass001.A0e("] Requesting to read PSM characteristic: Success", sbA0x));
                return AbstractC42006Jte.A02(C18N.A17(obj36, this.A01));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA05);
                C03R c03r3 = (C03R) this.A02;
                Object obj37 = this.A01;
                byte[] bArr = (byte[]) c03r3.first;
                Object obj38 = c03r3.second;
                C39705ItX c39705ItX6 = C39705ItX.A00;
                StringBuilder sbA0k5 = AnonymousClass001.A0k();
                sbA0k5.append("LOW: [session=");
                sbA0k5.append(obj37);
                c39705ItX6.mo0d("GattHandler", AnonymousClass001.A0e("] Read PSM", sbA0k5));
                try {
                    c0ak2 = Integer.valueOf(((bArr[3] & 255) << 8) | (bArr[2] & 255));
                } catch (Throwable th5) {
                    c0ak2 = new C0AK(th5);
                }
                Throwable thA00 = C0AW.A00(c0ak2);
                if (thA00 != null) {
                    AbstractC42362K4q.A03(c39705ItX6, thA00, "] Read PSM, failure: ", "GattHandler", AbstractC36438HSt.A0y(obj37, "LOW: [session="));
                    return AbstractC42006Jte.A01(CFi.A00);
                }
                int iA01 = AnonymousClass001.A01(c0ak2);
                StringBuilder sbA0y2 = AbstractC36438HSt.A0y(obj37, "LOW: [session=");
                sbA0y2.append("] Read PSM, success: ");
                c39705ItX6.mo0d("GattHandler", AbstractC93734aB.A1A(sbA0y2, iA01));
                return AbstractC42006Jte.A02(C18N.A17(Integer.valueOf(iA01), obj38));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C0AY c0ay16 = C0AY.A02;
                int i39 = this.A00;
                if (i39 == 0) {
                    C0AX.A01(objA05);
                    Object obj39 = this.A02;
                    C42894KPu c42894KPu = (C42894KPu) this.A03;
                    InterfaceC12030Wt interfaceC12030Wt3 = c42894KPu.A0S;
                    C43260Kbp c43260Kbp3 = new C43260Kbp(7, obj39, c42894KPu, this.A01);
                    this.A00 = 1;
                    if (interfaceC12030Wt3.collect(c43260Kbp3, this) == c0ay16) {
                        return c0ay16;
                    }
                } else {
                    if (i39 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c0ay2 = C0AY.A02;
                int i40 = this.A00;
                if (i40 != 0) {
                    if (i40 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    return C0Es.A00;
                }
                C0AX.A01(objA05);
                Lifecycle lifecycle = ((LifecycleOwner) this.A03).getLifecycle();
                Object obj40 = this.A02;
                Object obj41 = this.A01;
                this.A00 = 1;
                if (obj40 == Lifecycle.State.INITIALIZED) {
                    throw AnonymousClass001.A0L("launchWithState cannot start work with the INITIALIZED lifecycle state.");
                }
                if (lifecycle.getCurrentState() != Lifecycle.State.DESTROYED) {
                    objA00 = AbstractC42831uN.A00(this, new C29049DmB(lifecycle, obj40, obj41, (InterfaceC09350Kg) null, 49));
                    if (objA00 != c0ay2) {
                    }
                    if (objA00 == c0ay2) {
                    }
                    return C0Es.A00;
                }
                objA00 = C0Es.A00;
                if (objA00 == c0ay2) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            default:
                C0AY c0ay17 = C0AY.A02;
                int i41 = this.A00;
                try {
                    if (i41 == 0) {
                        C0AX.A01(objA05);
                        device2 = (Device) this.A03;
                        c48m3 = device2.A0Q;
                        A01(c48m3, device2, this, 1);
                        if (c48m3.Bej(this) == c0ay17) {
                            return c0ay17;
                        }
                    } else {
                        if (i41 != 1) {
                            if (i41 != 2) {
                                throw AnonymousClass001.A0N();
                            }
                            c48m3 = (C48M) this.A01;
                            try {
                                C0AX.A01(objA05);
                                C0Es c0Es2 = C0Es.A00;
                                c48m3.DGa(null);
                                return c0Es2;
                            } catch (Throwable th6) {
                                th = th6;
                                c48m3.DGa(null);
                                throw th;
                            }
                        }
                        device2 = (Device) this.A02;
                        c48m3 = (C48M) this.A01;
                        C0AX.A01(objA05);
                    }
                    A01(c48m3, null, this, 2);
                    Device.A06(device2);
                    C0Es c0Es22 = C0Es.A00;
                    c48m3.DGa(null);
                    return c0Es22;
                } catch (Throwable th7) {
                    th = th7;
                    c48m3.DGa(null);
                    throw th;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C0AY c0ay18 = C0AY.A02;
                int i42 = this.A00;
                try {
                    if (i42 == 0) {
                        C0AX.A01(objA05);
                        device = (Device) this.A03;
                        c48m2 = device.A0Q;
                        A01(c48m2, device, this, 1);
                        if (c48m2.Bej(this) == c0ay18) {
                            return c0ay18;
                        }
                    } else {
                        if (i42 != 1) {
                            if (i42 != 2) {
                                throw AnonymousClass001.A0N();
                            }
                            C0AX.A01(objA05);
                            return C0Es.A00;
                        }
                        device = (Device) this.A02;
                        c48m2 = (C48M) this.A01;
                        C0AX.A01(objA05);
                    }
                    JUI jui = device.A05;
                    if (jui != null) {
                        jui.A02 = null;
                        jui.A03 = null;
                    }
                    if (jui != null) {
                        LocalChannel localChannel = jui.A01;
                        if (localChannel != null) {
                            localChannel.close();
                        }
                        jui.A01 = null;
                        JUI.A00(jui, "SNAM channel closed");
                    }
                    device.A05 = null;
                    c48m2.DGa(null);
                    Device device3 = (Device) this.A03;
                    this.A01 = null;
                    this.A02 = null;
                    this.A00 = 2;
                    if (Device.A02(device3, this) == c0ay18) {
                        return c0ay18;
                    }
                    return C0Es.A00;
                } catch (Throwable th8) {
                    c48m2.DGa(null);
                    throw th8;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                objAfG = C0AY.A02;
                int i43 = this.A00;
                try {
                    if (i43 == 0) {
                        C0AX.A01(objA05);
                        transport = (Transport) this.A03;
                        c48m = transport.A0H;
                        A01(c48m, transport, this, 1);
                        if (c48m.Bej(this) == objAfG) {
                            return objAfG;
                        }
                    } else {
                        if (i43 != 1) {
                            if (i43 != 2) {
                                if (i43 != 3) {
                                    throw AnonymousClass001.A0N();
                                }
                                C0AX.A01(objA05);
                                return C0Es.A00;
                            }
                            c48m = (C48M) this.A01;
                            try {
                                C0AX.A01(objA05);
                                obj2 = objA05;
                                zA1U = AnonymousClass001.A1U(obj2);
                                c48m.DGa(null);
                                if (zA1U) {
                                    Transport transport2 = (Transport) this.A03;
                                    this.A01 = null;
                                    this.A00 = 3;
                                    objA02 = Transport.A02(transport2, this);
                                    break;
                                }
                                return C0Es.A00;
                            } catch (Throwable th9) {
                                th = th9;
                                c48m.DGa(null);
                                throw th;
                            }
                        }
                        transport = (Transport) this.A02;
                        c48m = (C48M) this.A01;
                        C0AX.A01(objA05);
                    }
                    A01(c48m, null, this, 2);
                    Object objA032 = Transport.A03(transport, this);
                    obj2 = objA032;
                    if (objA032 == objAfG) {
                        return objAfG;
                    }
                    zA1U = AnonymousClass001.A1U(obj2);
                    c48m.DGa(null);
                    if (zA1U) {
                    }
                    return C0Es.A00;
                } catch (Throwable th10) {
                    th = th10;
                    c48m.DGa(null);
                    throw th;
                }
            case 44:
                C0AY c0ay19 = C0AY.A02;
                int i44 = this.A00;
                try {
                    if (i44 == 0) {
                        C0AX.A01(objA05);
                        InterfaceC89424Fb interfaceC89424Fb = (InterfaceC89424Fb) this.A02;
                        Object obj42 = this.A01;
                        this.A00 = 1;
                        if (interfaceC89424Fb.Cuo(obj42, this) == c0ay19) {
                            return c0ay19;
                        }
                    } else {
                        if (i44 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA05);
                    }
                    c0ak = C0Es.A00;
                } catch (Throwable th11) {
                    c0ak = new C0AK(th11);
                }
                return new C43241vC((c0ak instanceof C0AK) ^ true ? C0Es.A00 : new C103774tF(C0AW.A00(c0ak)));
            case 45:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA05);
                InterfaceC44543KyP interfaceC44543KyP = ((MVV) this.A03).A01;
                if (interfaceC44543KyP != null) {
                    AbstractC36680HbT.A00((C36624HaZ) this.A01, C44871L9k.A01, interfaceC44543KyP);
                }
                if (((File) this.A02).exists()) {
                    ((File) this.A02).delete();
                }
                return C0Es.A00;
            case 46:
                c0ay = C0AY.A02;
                int i45 = this.A00;
                str = "free_ping_job";
                if (i45 != 0) {
                    if (i45 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    ((C40944JYz) this.A02).A00(str);
                    return objA05;
                }
                C0AX.A01(objA05);
                ((C40944JYz) this.A02).A01("free_ping_job");
                C42036JuI c42036JuI = (C42036JuI) this.A03;
                EnumC680438g enumC680438g = (EnumC680438g) this.A01;
                C40944JYz c40944JYz = (C40944JYz) this.A02;
                this.A00 = 1;
                objA05 = C42036JuI.A04(c40944JYz, this, enumC680438g, c42036JuI);
                if (objA05 == c0ay) {
                    return c0ay;
                }
                ((C40944JYz) this.A02).A00(str);
                return objA05;
            case 47:
                c0ay = C0AY.A02;
                int i46 = this.A00;
                str = "paid_ping_job";
                if (i46 != 0) {
                    if (i46 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                    ((C40944JYz) this.A02).A00(str);
                    return objA05;
                }
                C0AX.A01(objA05);
                ((C40944JYz) this.A02).A01("paid_ping_job");
                C42036JuI c42036JuI2 = (C42036JuI) this.A03;
                EnumC680438g enumC680438g2 = (EnumC680438g) this.A01;
                C40944JYz c40944JYz2 = (C40944JYz) this.A02;
                this.A00 = 1;
                objA05 = C42036JuI.A05(c40944JYz2, this, enumC680438g2, c42036JuI2);
                if (objA05 == c0ay) {
                }
                ((C40944JYz) this.A02).A00(str);
                return objA05;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C0AY c0ay20 = C0AY.A02;
                int i47 = this.A00;
                if (i47 == 0) {
                    C0AX.A01(objA05);
                    Collection collection = (Collection) this.A02;
                    this.A00 = 1;
                    if (AbstractC126935yV.A00(collection, this) == c0ay20) {
                        return c0ay20;
                    }
                } else {
                    if (i47 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA05);
                }
                List list2 = (List) this.A02;
                EnumC680438g enumC680438g3 = (EnumC680438g) this.A01;
                Iterator it4 = list2.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next = it4.next();
                        if (C42036JuI.A0C(enumC680438g3, (JA0) ((C4BV) next).AfG())) {
                        }
                    } else {
                        next = null;
                    }
                }
                C4BV c4bv = (C4BV) next;
                if (c4bv == null || (objAfG = c4bv.AfG()) == null) {
                    return ((C4BV) AbstractC12100Xa.A0W((List) this.A02)).AfG();
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43336Kdd(Object obj, Object obj2, Object obj3, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2526$t = i;
        this.A01 = obj;
        this.A03 = obj2;
        this.A02 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43336Kdd(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2526$t = i;
        this.A02 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43336Kdd(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.f2526$t = i;
        this.A03 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43336Kdd(InterfaceC09350Kg interfaceC09350Kg, InterfaceC43091uq interfaceC43091uq) {
        super(2, interfaceC09350Kg);
        this.f2526$t = 2;
        this.A01 = interfaceC43091uq;
    }
}

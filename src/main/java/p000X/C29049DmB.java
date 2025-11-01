package p000X;

import android.bluetooth.BluetoothGatt;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.net.Uri;
import android.text.Html;
import android.text.TextPaint;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelKt;
import androidx.room.util.DBUtil__DBUtil_androidKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.errorreporting.lacrima.common.check.DirectReports;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.imagepipeline.nativecode.NativeBlurFilter;
import com.facebook.litho.LithoView;
import com.facebook.messaging.common.bitmaps.BitmapExtKt;
import com.facebook.messaging.common.bitmaps.BitmapUtil;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.magicmod.odml.CutoutStickerODMLService;
import com.facebook.messaging.montage.composer.magicmod.service.MagicModUploadImageService;
import com.facebook.messaging.montage.composer.magicmod.viewmodel.MagicModBackdropFragmentViewModel;
import com.facebook.messaging.montage.composer.util.MontageMediaResourceHelper;
import com.facebook.messaging.montage.data.addyours.participation.repository.AddYoursPromptEditSettingsRepositoryImpl;
import com.facebook.messaging.msys.advancedcrypto.threadsettings.AdvancedCryptoThreadOpener;
import com.facebook.messaging.pinnedmessages.bottomsheet.MsysPinnedMessagesListBottomSheet;
import com.facebook.messaging.search.repository.local.threadpk.SearchThreadPkRepository;
import com.facebook.messaging.threads.intents.intentskt.ArmadilloGroupThreadIntentHandler;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.threadview.msysbanneractionhandler.MessageRequestMsysBannerHandler;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msgorcapinnedmessages.mca.MailboxMSGOrcaPinnedMessages$LoadViewDataOptions;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.payments.dcp.xapp.controller.coro.PurchaseHistoryControllerCoro;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.note.p096ui.consumption.suggestedreplies.NoteSuggestedRepliesFetcher;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.wearable.connectivity.bluetooth.gattreader2.GattReader2;
import com.facebook.xapp.messaging.tee.data.TEEMessageForRequest;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;
import com.google.common.util.concurrent.SettableFuture;
import com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.imagine.video.model.ImagineVideoGeneration;
import com.meta.metaai.task.core.data.TaskRepository;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import com.meta.wearable.acdc.sdk.device.common.LinkConnectionJob;
import com.meta.wearable.acdc.sdk.socketfactory.ble.GattHandler;
import dalvik.annotation.optimization.NeverInline;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.DmB */
/* loaded from: classes6.dex */
public final class C29049DmB extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1469$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29049DmB(Object obj, InterfaceC09350Kg interfaceC09350Kg, Object obj2, Object obj3, int i) {
        super(2, interfaceC09350Kg);
        this.f1469$t = i;
        this.A01 = obj;
        this.A03 = obj2;
        this.A04 = obj3;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        int i;
        Object obj6;
        Object obj7;
        Object obj8;
        int i2;
        Object obj9;
        Object obj10;
        Object obj11;
        int i3;
        C29049DmB c29049DmB;
        Object obj12;
        Object obj13;
        Object obj14;
        int i4;
        Object obj15;
        Object obj16;
        Object obj17;
        int i5;
        Object obj18;
        Object obj19;
        int i6;
        Object obj20;
        Object obj21;
        Object obj22;
        int i7;
        Object obj23;
        Object obj24;
        Object obj25;
        int i8;
        Object obj26;
        Object obj27;
        Object obj28;
        int i9;
        switch (this.f1469$t) {
            case 0:
                return new C29049DmB(this.A01, interfaceC09350Kg, this.A03, this.A04, 0);
            case 1:
                Object obj29 = this.A04;
                return new C29049DmB(this.A01, interfaceC09350Kg, this.A03, obj29, 1);
            case 2:
                obj2 = this.A03;
                obj3 = this.A02;
                obj4 = this.A01;
                obj5 = this.A04;
                i = 2;
                return new C29049DmB(obj5, obj2, obj4, obj3, interfaceC09350Kg, i);
            case 3:
                obj2 = this.A03;
                obj4 = this.A01;
                obj3 = this.A02;
                obj5 = this.A04;
                i = 3;
                return new C29049DmB(obj5, obj2, obj4, obj3, interfaceC09350Kg, i);
            case 4:
                obj6 = this.A04;
                obj7 = this.A03;
                obj8 = this.A01;
                i2 = 4;
                c29049DmB = new C29049DmB(obj8, interfaceC09350Kg, obj7, obj6, i2);
                c29049DmB.A02 = obj;
                return c29049DmB;
            case 5:
                obj2 = this.A03;
                obj5 = this.A04;
                obj3 = this.A02;
                obj4 = this.A01;
                i = 5;
                return new C29049DmB(obj5, obj2, obj4, obj3, interfaceC09350Kg, i);
            case 6:
                obj2 = this.A03;
                obj5 = this.A04;
                obj4 = this.A01;
                obj3 = this.A02;
                i = 6;
                return new C29049DmB(obj5, obj2, obj4, obj3, interfaceC09350Kg, i);
            case 7:
                obj9 = this.A01;
                obj10 = this.A03;
                obj11 = this.A04;
                i3 = 7;
                c29049DmB = new C29049DmB(obj9, interfaceC09350Kg, obj10, obj11, i3);
                c29049DmB.A02 = obj;
                return c29049DmB;
            case 8:
                obj5 = this.A04;
                obj2 = this.A03;
                obj4 = this.A01;
                obj3 = this.A02;
                i = 8;
                return new C29049DmB(obj5, obj2, obj4, obj3, interfaceC09350Kg, i);
            case 9:
                obj9 = this.A01;
                obj10 = this.A03;
                obj11 = this.A04;
                i3 = 9;
                c29049DmB = new C29049DmB(obj9, interfaceC09350Kg, obj10, obj11, i3);
                c29049DmB.A02 = obj;
                return c29049DmB;
            case 10:
                obj9 = this.A01;
                obj10 = this.A03;
                obj11 = this.A04;
                i3 = 10;
                c29049DmB = new C29049DmB(obj9, interfaceC09350Kg, obj10, obj11, i3);
                c29049DmB.A02 = obj;
                return c29049DmB;
            case 11:
                obj9 = this.A01;
                obj10 = this.A03;
                obj11 = this.A04;
                i3 = 11;
                c29049DmB = new C29049DmB(obj9, interfaceC09350Kg, obj10, obj11, i3);
                c29049DmB.A02 = obj;
                return c29049DmB;
            case 12:
                obj9 = this.A01;
                obj10 = this.A03;
                obj11 = this.A04;
                i3 = 12;
                c29049DmB = new C29049DmB(obj9, interfaceC09350Kg, obj10, obj11, i3);
                c29049DmB.A02 = obj;
                return c29049DmB;
            case 13:
                obj2 = this.A03;
                obj3 = this.A02;
                obj5 = this.A04;
                obj4 = this.A01;
                i = 13;
                return new C29049DmB(obj5, obj2, obj4, obj3, interfaceC09350Kg, i);
            case 14:
                obj12 = this.A03;
                obj13 = this.A04;
                obj14 = this.A01;
                i4 = 14;
                return new C29049DmB(obj14, interfaceC09350Kg, obj12, obj13, i4);
            case 15:
                obj2 = this.A03;
                obj5 = this.A04;
                obj3 = this.A02;
                obj4 = this.A01;
                i = 15;
                return new C29049DmB(obj5, obj2, obj4, obj3, interfaceC09350Kg, i);
            case 16:
                obj4 = this.A01;
                obj5 = this.A04;
                obj2 = this.A03;
                obj3 = this.A02;
                i = 16;
                return new C29049DmB(obj5, obj2, obj4, obj3, interfaceC09350Kg, i);
            case 17:
                obj2 = this.A03;
                obj5 = this.A04;
                obj4 = this.A01;
                obj3 = this.A02;
                i = 17;
                return new C29049DmB(obj5, obj2, obj4, obj3, interfaceC09350Kg, i);
            case 18:
                obj15 = this.A03;
                obj16 = this.A04;
                obj17 = this.A01;
                i5 = 18;
                c29049DmB = new C29049DmB(obj17, interfaceC09350Kg, obj15, obj16, i5);
                c29049DmB.A02 = obj;
                return c29049DmB;
            case 19:
                obj2 = this.A03;
                obj3 = this.A02;
                obj4 = this.A01;
                obj5 = this.A04;
                i = 19;
                return new C29049DmB(obj5, obj2, obj4, obj3, interfaceC09350Kg, i);
            case 20:
                obj2 = this.A03;
                obj4 = this.A01;
                obj5 = this.A04;
                obj3 = this.A02;
                i = 20;
                return new C29049DmB(obj5, obj2, obj4, obj3, interfaceC09350Kg, i);
            case 21:
                obj2 = this.A03;
                obj4 = this.A01;
                obj5 = this.A04;
                obj3 = this.A02;
                i = 21;
                return new C29049DmB(obj5, obj2, obj4, obj3, interfaceC09350Kg, i);
            case 22:
                obj18 = this.A03;
                obj19 = this.A04;
                i6 = 22;
                return new C29049DmB(obj18, obj19, interfaceC09350Kg, i6);
            case 23:
                obj15 = this.A03;
                obj16 = this.A04;
                obj17 = this.A01;
                i5 = 23;
                c29049DmB = new C29049DmB(obj17, interfaceC09350Kg, obj15, obj16, i5);
                c29049DmB.A02 = obj;
                return c29049DmB;
            case 24:
                obj12 = this.A03;
                obj13 = this.A04;
                obj14 = this.A01;
                i4 = 24;
                return new C29049DmB(obj14, interfaceC09350Kg, obj12, obj13, i4);
            case 25:
                obj2 = this.A03;
                obj4 = this.A01;
                obj5 = this.A04;
                obj3 = this.A02;
                i = 25;
                return new C29049DmB(obj5, obj2, obj4, obj3, interfaceC09350Kg, i);
            case 26:
                obj20 = this.A01;
                obj21 = this.A04;
                obj22 = this.A03;
                i7 = 26;
                c29049DmB = new C29049DmB(obj20, interfaceC09350Kg, obj22, obj21, i7);
                c29049DmB.A02 = obj;
                return c29049DmB;
            case 27:
                C29049DmB c29049DmB2 = new C29049DmB(this.A03, this.A04, interfaceC09350Kg, 27);
                c29049DmB2.A01 = obj;
                return c29049DmB2;
            case 28:
                obj3 = this.A02;
                obj2 = this.A03;
                obj4 = this.A01;
                obj5 = this.A04;
                i = 28;
                return new C29049DmB(obj5, obj2, obj4, obj3, interfaceC09350Kg, i);
            case 29:
                obj2 = this.A03;
                obj4 = this.A01;
                obj3 = this.A02;
                obj5 = null;
                i = 29;
                return new C29049DmB(obj5, obj2, obj4, obj3, interfaceC09350Kg, i);
            case 30:
                obj18 = this.A03;
                obj19 = this.A04;
                i6 = 30;
                return new C29049DmB(obj18, obj19, interfaceC09350Kg, i6);
            case 31:
                obj2 = this.A03;
                obj4 = this.A01;
                obj3 = this.A02;
                obj5 = this.A04;
                i = 31;
                return new C29049DmB(obj5, obj2, obj4, obj3, interfaceC09350Kg, i);
            case 32:
                obj5 = this.A04;
                obj4 = this.A01;
                obj3 = this.A02;
                obj2 = this.A03;
                i = 32;
                return new C29049DmB(obj5, obj2, obj4, obj3, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj20 = this.A01;
                obj21 = this.A04;
                obj22 = this.A03;
                i7 = 33;
                c29049DmB = new C29049DmB(obj20, interfaceC09350Kg, obj22, obj21, i7);
                c29049DmB.A02 = obj;
                return c29049DmB;
            case 34:
                obj20 = this.A01;
                obj21 = this.A04;
                obj22 = this.A03;
                i7 = 34;
                c29049DmB = new C29049DmB(obj20, interfaceC09350Kg, obj22, obj21, i7);
                c29049DmB.A02 = obj;
                return c29049DmB;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj18 = this.A03;
                obj19 = this.A04;
                i6 = 35;
                return new C29049DmB(obj18, obj19, interfaceC09350Kg, i6);
            case 36:
                obj6 = this.A04;
                obj7 = this.A03;
                obj8 = this.A01;
                i2 = 36;
                c29049DmB = new C29049DmB(obj8, interfaceC09350Kg, obj7, obj6, i2);
                c29049DmB.A02 = obj;
                return c29049DmB;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj23 = this.A03;
                obj24 = this.A01;
                obj25 = this.A04;
                i8 = 37;
                c29049DmB = new C29049DmB(obj24, interfaceC09350Kg, obj23, obj25, i8);
                c29049DmB.A02 = obj;
                return c29049DmB;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj2 = this.A03;
                obj5 = this.A04;
                obj4 = this.A01;
                obj3 = this.A02;
                i = 38;
                return new C29049DmB(obj5, obj2, obj4, obj3, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj2 = this.A03;
                obj5 = this.A04;
                obj4 = this.A01;
                obj3 = this.A02;
                i = 39;
                return new C29049DmB(obj5, obj2, obj4, obj3, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj26 = this.A04;
                obj27 = this.A02;
                obj28 = this.A01;
                i9 = 40;
                C29049DmB c29049DmB3 = new C29049DmB(obj27, obj28, obj26, interfaceC09350Kg, i9);
                c29049DmB3.A03 = obj;
                return c29049DmB3;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj2 = this.A03;
                obj5 = this.A04;
                obj3 = this.A02;
                obj4 = this.A01;
                i = 41;
                return new C29049DmB(obj5, obj2, obj4, obj3, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj18 = this.A03;
                obj19 = this.A04;
                i6 = 42;
                return new C29049DmB(obj18, obj19, interfaceC09350Kg, i6);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj15 = this.A03;
                obj16 = this.A04;
                obj17 = this.A01;
                i5 = 43;
                c29049DmB = new C29049DmB(obj17, interfaceC09350Kg, obj15, obj16, i5);
                c29049DmB.A02 = obj;
                return c29049DmB;
            case 44:
                obj23 = this.A03;
                obj24 = this.A01;
                obj25 = this.A04;
                i8 = 44;
                c29049DmB = new C29049DmB(obj24, interfaceC09350Kg, obj23, obj25, i8);
                c29049DmB.A02 = obj;
                return c29049DmB;
            case 45:
                obj23 = this.A03;
                obj24 = this.A01;
                obj25 = this.A04;
                i8 = 45;
                c29049DmB = new C29049DmB(obj24, interfaceC09350Kg, obj23, obj25, i8);
                c29049DmB.A02 = obj;
                return c29049DmB;
            case 46:
                obj23 = this.A03;
                obj24 = this.A01;
                obj25 = this.A04;
                i8 = 46;
                c29049DmB = new C29049DmB(obj24, interfaceC09350Kg, obj23, obj25, i8);
                c29049DmB.A02 = obj;
                return c29049DmB;
            case 47:
                obj23 = this.A03;
                obj24 = this.A01;
                obj25 = this.A04;
                i8 = 47;
                c29049DmB = new C29049DmB(obj24, interfaceC09350Kg, obj23, obj25, i8);
                c29049DmB.A02 = obj;
                return c29049DmB;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj2 = this.A03;
                obj5 = this.A04;
                obj3 = this.A02;
                obj4 = this.A01;
                i = 48;
                return new C29049DmB(obj5, obj2, obj4, obj3, interfaceC09350Kg, i);
            default:
                obj27 = this.A02;
                obj28 = this.A01;
                obj26 = this.A04;
                i9 = 49;
                C29049DmB c29049DmB32 = new C29049DmB(obj27, obj28, obj26, interfaceC09350Kg, i9);
                c29049DmB32.A03 = obj;
                return c29049DmB32;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29049DmB) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:1354:0x0919, code lost:
    
        if (r0 == r3) goto L1355;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1443:0x0bd8, code lost:
    
        if (p000X.AbstractC165627oS.A1Y((p000X.C2JG) r30.A04) != false) goto L1454;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1453:0x0bfe, code lost:
    
        if (p000X.AbstractC165627oS.A1Y((p000X.C2JG) r30.A04) != false) goto L1454;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1454:0x0c00, code lost:
    
        r30.A00 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1455:0x0c06, code lost:
    
        if (p000X.AbstractC22357AkI.A0l(r30) != r2) goto L1458;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1456:0x0c08, code lost:
    
        return r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1072:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:1081:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:1082:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:1083:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:1084:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:1085:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:1086:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:1087:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:1097:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:1166:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:1169:0x0390  */
    /* JADX WARN: Removed duplicated region for block: B:1172:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:1178:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:1196:0x0461 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1331:0x0852 A[PHI: r4
      0x0852: PHI (r4v158 java.lang.Object) = (r4v96 java.lang.Object), (r4v137 java.lang.Object), (r4v159 java.lang.Object) binds: [B:1326:0x0816, B:1135:0x0306, B:1330:0x0850] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1334:0x088a A[PHI: r2
      0x088a: PHI (r2v229 java.lang.Object) = (r2v207 java.lang.Object), (r2v230 java.lang.Object) binds: [B:1333:0x0888, B:1330:0x0850] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1355:0x091b A[PHI: r3
      0x091b: PHI (r3v154 java.lang.Object) = 
      (r3v77 java.lang.Object)
      (r3v83 java.lang.Object)
      (r3v85 java.lang.Object)
      (r3v136 java.lang.Object)
      (r3v144 java.lang.Object)
      (r3v149 java.lang.Object)
      (r3v155 java.lang.Object)
     binds: [B:1354:0x0919, B:1349:0x08ed, B:1341:0x08b4, B:1333:0x0888, B:1079:0x019f, B:1063:0x012b, B:1050:0x00cd] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1494:0x0cba  */
    /* JADX WARN: Removed duplicated region for block: B:1499:0x0cd5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1500:0x0cd6  */
    /* JADX WARN: Removed duplicated region for block: B:1571:0x0ed6 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:1576:0x0ee8  */
    /* JADX WARN: Removed duplicated region for block: B:1578:0x0eec A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1590:0x0f28  */
    /* JADX WARN: Removed duplicated region for block: B:1602:0x0fdd A[RETURN] */
    /* JADX WARN: Type inference failed for: r3v127, types: [int] */
    /* JADX WARN: Type inference failed for: r3v130, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v161 */
    /* JADX WARN: Type inference failed for: r3v162 */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        ImmutableList immutableListA1J;
        double doubleValue;
        EnumC25970CLq enumC25970CLq;
        String strA0t;
        int iA08;
        int iA06;
        int color;
        float width;
        ImmutableList immutableListA0b;
        C58462jc c58462jc;
        C58462jc c58462jc2;
        String strA0t2;
        String str;
        Integer num;
        int i;
        C0AY c0ay;
        C2D2 c2d2A07;
        AbstractC63382tr abstractC63382trA00;
        Function2 c22380Akg;
        int i2;
        Object objA00;
        CutoutStickerODMLService cutoutStickerODMLService;
        Object objA002;
        C2D2 c2d2;
        TaskViewModel taskViewModel;
        Function0 function0;
        Object value;
        HT5 ht5;
        C39678It6 c39678It6;
        C0AY c0ay2;
        JGU jgu;
        ImagineVideoGeneration imagineVideoGenerationA00;
        C0BN c0bn;
        boolean z;
        Integer num2;
        Object obj2;
        L41 l41;
        Object objA01;
        C0AY c0ay3;
        int i3;
        C4D0 c4d0;
        Object activity;
        String str2;
        Object objA003;
        C2D2 c2d2A04;
        Bitmap bitmap;
        C0WC c0wc;
        Object value2;
        C22379Akf c22379Akf;
        BTS bts;
        boolean z2;
        boolean z3;
        Set set;
        EnumC25901CIz enumC25901CIz;
        EnumC25921CJt enumC25921CJt;
        boolean z4;
        boolean z5;
        boolean z6;
        MessageRequestMsysBannerHandler messageRequestMsysBannerHandler;
        MessageRequestMsysBannerHandler messageRequestMsysBannerHandler2;
        ThreadSummary threadSummary;
        Object objA0F;
        InterfaceC17500kW interfaceC17500kWA15;
        InterfaceC17470kT c28961Dje;
        int i4;
        Object obj3;
        Object obj4;
        Object obj5;
        int i5;
        E90 e90;
        List listA0e;
        C4D0 c4d02;
        C4BV c4bvA01;
        ThreadKey threadKey;
        C27201CqW c27201CqW;
        LithoView lithoView;
        Object objA004;
        BluetoothGatt bluetoothGatt;
        Iterator it;
        User user;
        EnumC131656Hr enumC131656Hr;
        C03R c03r;
        String string;
        Object objA005 = obj;
        switch (this.f1469$t) {
            case 0:
                c0ay = C0AY.A02;
                switch (this.A00) {
                    case 0:
                        C0AX.A01(objA005);
                        MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel = (MagicModBackdropFragmentViewModel) this.A03;
                        boolean z7 = magicModBackdropFragmentViewModel.A0I == C0RG.A01 && C18N.A1X(MagicModBackdropFragmentViewModel.A00(magicModBackdropFragmentViewModel), 36324170510062942L);
                        MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel2 = (MagicModBackdropFragmentViewModel) this.A03;
                        if (!z7) {
                            MagicModUploadImageService magicModUploadImageService = (MagicModUploadImageService) C273418w.A0D(magicModBackdropFragmentViewModel2.A0D);
                            FbUserSession fbUserSession = ((MagicModBackdropFragmentViewModel) this.A03).A01;
                            BTR btr = (BTR) this.A04;
                            C2D2 c2d22 = (C2D2) this.A01;
                            this.A00 = 5;
                            objA005 = magicModUploadImageService.A02(fbUserSession, c2d22, btr, this);
                            if (objA005 == c0ay) {
                                return c0ay;
                            }
                            abstractC63382trA00 = AbstractC43031uk.A00();
                            c22380Akg = new C22380Akg(objA005, this.A03, (InterfaceC09350Kg) null, 9);
                            i2 = 6;
                            this.A00 = i2;
                            objA00 = AbstractC42681u7.A00(this, abstractC63382trA00, c22380Akg);
                            if (objA00 == c0ay) {
                            }
                            return C0Es.A00;
                        }
                        if (!C18N.A1X(MagicModBackdropFragmentViewModel.A00(magicModBackdropFragmentViewModel2), 36324170511439207L) && (c2d2 = (C2D2) this.A01) != null && c2d2.A0A()) {
                            c2d2A07 = ((C2D2) this.A01).A07();
                            cutoutStickerODMLService = (CutoutStickerODMLService) C273418w.A0D(((MagicModBackdropFragmentViewModel) this.A03).A05);
                            AbstractC22353AkE.A17(((MagicModBackdropFragmentViewModel) this.A03).A00);
                            this.A02 = c2d2A07;
                            this.A00 = 2;
                            C28051Cd c28051Cd = C1DM.A17;
                            String strBGH = C273418w.A0B(cutoutStickerODMLService.A01).BGH(c28051Cd);
                            if (cutoutStickerODMLService.A05.get()) {
                                objA002 = C0Es.A00;
                                if (objA002 == c0ay) {
                                }
                                if (c2d2A07 != null) {
                                }
                                abstractC63382trA00 = AbstractC43031uk.A00();
                                c22380Akg = new C22494AmY(this.A03, null, 45);
                                this.A02 = null;
                                i2 = 3;
                                this.A00 = i2;
                                objA00 = AbstractC42681u7.A00(this, abstractC63382trA00, c22380Akg);
                                if (objA00 == c0ay) {
                                }
                            }
                            return C0Es.A00;
                        }
                        BitmapUtil bitmapUtil = (BitmapUtil) C273418w.A0D(((MagicModBackdropFragmentViewModel) this.A03).A03);
                        Uri uri = (Uri) ((BTR) this.A04).A00;
                        this.A00 = 1;
                        objA005 = bitmapUtil.A08(uri, this);
                        if (objA005 == c0ay) {
                            return c0ay;
                        }
                        c2d2A07 = (C2D2) objA005;
                        cutoutStickerODMLService = (CutoutStickerODMLService) C273418w.A0D(((MagicModBackdropFragmentViewModel) this.A03).A05);
                        AbstractC22353AkE.A17(((MagicModBackdropFragmentViewModel) this.A03).A00);
                        this.A02 = c2d2A07;
                        this.A00 = 2;
                        C28051Cd c28051Cd2 = C1DM.A17;
                        String strBGH2 = C273418w.A0B(cutoutStickerODMLService.A01).BGH(c28051Cd2);
                        if (cutoutStickerODMLService.A05.get() || ((strBGH2 != null && strBGH2.length() != 0 && AnonymousClass001.A0G(strBGH2).exists()) || (objA002 = CutoutStickerODMLService.A00(EnumC25920CJs.A04, cutoutStickerODMLService, c28051Cd2, "MessengerCutoutStickerU2NetModelConfigId", this)) != c0ay)) {
                            objA002 = C0Es.A00;
                        }
                        if (objA002 == c0ay) {
                            return c0ay;
                        }
                        if (c2d2A07 != null || !c2d2A07.A0A()) {
                            abstractC63382trA00 = AbstractC43031uk.A00();
                            c22380Akg = new C22494AmY(this.A03, null, 45);
                            this.A02 = null;
                            i2 = 3;
                            this.A00 = i2;
                            objA00 = AbstractC42681u7.A00(this, abstractC63382trA00, c22380Akg);
                            if (objA00 == c0ay) {
                                return c0ay;
                            }
                            return C0Es.A00;
                        }
                        Bitmap bitmapA0D = AbstractC22353AkE.A0D(c2d2A07);
                        C24750yX.A0F(bitmapA0D);
                        MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel3 = (MagicModBackdropFragmentViewModel) this.A03;
                        C24750yX.A0G(bitmapA0D, 1);
                        CYK cyk = new CYK();
                        cyk.A01 = bitmapA0D;
                        cyk.A02 = AnonymousClass001.A0t();
                        cyk.A00 = -1;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        magicModBackdropFragmentViewModel3.A0H = cyk;
                        MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel4 = (MagicModBackdropFragmentViewModel) this.A03;
                        Context contextA08 = AbstractC22353AkE.A08(magicModBackdropFragmentViewModel4.A00);
                        String str3 = ((BTR) this.A04).A01;
                        this.A02 = null;
                        this.A00 = 4;
                        objA00 = MagicModBackdropFragmentViewModel.A01(contextA08, bitmapA0D, magicModBackdropFragmentViewModel4, str3, this);
                        if (objA00 == c0ay) {
                        }
                        return C0Es.A00;
                    case 1:
                        C0AX.A01(objA005);
                        c2d2A07 = (C2D2) objA005;
                        cutoutStickerODMLService = (CutoutStickerODMLService) C273418w.A0D(((MagicModBackdropFragmentViewModel) this.A03).A05);
                        AbstractC22353AkE.A17(((MagicModBackdropFragmentViewModel) this.A03).A00);
                        this.A02 = c2d2A07;
                        this.A00 = 2;
                        C28051Cd c28051Cd22 = C1DM.A17;
                        String strBGH22 = C273418w.A0B(cutoutStickerODMLService.A01).BGH(c28051Cd22);
                        if (cutoutStickerODMLService.A05.get()) {
                        }
                        return C0Es.A00;
                    case 2:
                        c2d2A07 = (C2D2) this.A02;
                        C0AX.A01(objA005);
                        if (c2d2A07 != null) {
                        }
                        abstractC63382trA00 = AbstractC43031uk.A00();
                        c22380Akg = new C22494AmY(this.A03, null, 45);
                        this.A02 = null;
                        i2 = 3;
                        this.A00 = i2;
                        objA00 = AbstractC42681u7.A00(this, abstractC63382trA00, c22380Akg);
                        if (objA00 == c0ay) {
                        }
                        return C0Es.A00;
                    case 3:
                    case 4:
                    default:
                        C0AX.A01(objA005);
                        return C0Es.A00;
                    case 5:
                        C0AX.A01(objA005);
                        abstractC63382trA00 = AbstractC43031uk.A00();
                        c22380Akg = new C22380Akg(objA005, this.A03, (InterfaceC09350Kg) null, 9);
                        i2 = 6;
                        this.A00 = i2;
                        objA00 = AbstractC42681u7.A00(this, abstractC63382trA00, c22380Akg);
                        if (objA00 == c0ay) {
                        }
                        return C0Es.A00;
                }
            case 1:
                objA003 = C0AY.A02;
                int i6 = this.A00;
                if (i6 == 0) {
                    C0AX.A01(objA005);
                    Bitmap bitmap2 = (Bitmap) this.A04;
                    List listA0m = AbstractC12100Xa.A0m(((C22379Akf) ((MagicModBackdropFragmentViewModel) this.A03).A0L.getValue()).A05.A03);
                    this.A00 = 1;
                    objA005 = BitmapExtKt.A01(bitmap2, listA0m, this);
                    break;
                } else {
                    if (i6 != 1) {
                        if (i6 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        c2d2A04 = (C2D2) this.A02;
                        C0AX.A01(objA005);
                        bitmap = (Bitmap) objA005;
                        int i7 = BitmapExtKt.A00;
                        C24750yX.A0G(bitmap, 0);
                        NativeBlurFilter.iterativeBoxBlur(bitmap, 2, 5);
                        BSY.A00((MagicModBackdropFragmentViewModel) this.A03);
                        c0wc = ((MagicModBackdropFragmentViewModel) this.A03).A0L;
                        do {
                            value2 = c0wc.getValue();
                            c22379Akf = (C22379Akf) value2;
                            BSY bsy = c22379Akf.A05;
                            bts = new BTS(bitmap, c2d2A04);
                            z2 = bsy.A06;
                            z3 = bsy.A07;
                            set = bsy.A03;
                            enumC25901CIz = bsy.A02;
                            enumC25921CJt = bsy.A01;
                            z4 = bsy.A05;
                            z5 = bsy.A04;
                            z6 = bsy.A08;
                            C24750yX.A0G(set, 2);
                        } while (!c0wc.AH4(value2, C22379Akf.A01(null, null, null, null, c22379Akf, new BSY(bts, enumC25921CJt, enumC25901CIz, set, z2, z3, z4, z5, z6), null, null, null, 2031, false, false)));
                        return C0Es.A00;
                    }
                    C0AX.A01(objA005);
                }
                BSP bsp = (BSP) objA005;
                Bitmap bitmap3 = (Bitmap) bsp.A04;
                if (((C2D2) this.A01).A0A()) {
                    c2d2A04 = ((BitmapUtil) C273418w.A0D(((MagicModBackdropFragmentViewModel) this.A03).A03)).A04(AbstractC22357AkI.A0C((C2D2) this.A01), bitmap3, PorterDuff.Mode.CLEAR);
                    C2D2 c2d2A072 = c2d2A04.A07();
                    MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel5 = (MagicModBackdropFragmentViewModel) this.A03;
                    magicModBackdropFragmentViewModel5.A0F.A01(c2d2A072, (N22) C273418w.A0D(((MagicModBackdropFragmentViewModel) this.A03).A0E), bsp, ViewModelKt.getViewModelScope(magicModBackdropFragmentViewModel5));
                    if (C18N.A1X(MagicModBackdropFragmentViewModel.A00((MagicModBackdropFragmentViewModel) this.A03), 36324170511308134L)) {
                        MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel6 = (MagicModBackdropFragmentViewModel) this.A03;
                        magicModBackdropFragmentViewModel6.A0F.A02((N22) C273418w.A0D(((MagicModBackdropFragmentViewModel) this.A03).A0E), bsp, ViewModelKt.getViewModelScope(magicModBackdropFragmentViewModel6));
                    }
                    this.A02 = c2d2A04;
                    this.A00 = 2;
                    objA005 = BitmapExtKt.A02(bitmap3, this, 5);
                    if (objA005 == objA003) {
                        return objA003;
                    }
                    bitmap = (Bitmap) objA005;
                    int i72 = BitmapExtKt.A00;
                    C24750yX.A0G(bitmap, 0);
                    NativeBlurFilter.iterativeBoxBlur(bitmap, 2, 5);
                    BSY.A00((MagicModBackdropFragmentViewModel) this.A03);
                    c0wc = ((MagicModBackdropFragmentViewModel) this.A03).A0L;
                    do {
                        value2 = c0wc.getValue();
                        c22379Akf = (C22379Akf) value2;
                        BSY bsy2 = c22379Akf.A05;
                        bts = new BTS(bitmap, c2d2A04);
                        z2 = bsy2.A06;
                        z3 = bsy2.A07;
                        set = bsy2.A03;
                        enumC25901CIz = bsy2.A02;
                        enumC25921CJt = bsy2.A01;
                        z4 = bsy2.A05;
                        z5 = bsy2.A04;
                        z6 = bsy2.A08;
                        C24750yX.A0G(set, 2);
                    } while (!c0wc.AH4(value2, C22379Akf.A01(null, null, null, null, c22379Akf, new BSY(bts, enumC25921CJt, enumC25901CIz, set, z2, z3, z4, z5, z6), null, null, null, 2031, false, false)));
                }
                return C0Es.A00;
            case 2:
                objA0F = C0AY.A02;
                int i8 = this.A00;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA005);
                    return obj;
                }
                C0AX.A01(objA005);
                MontageMediaResourceHelper montageMediaResourceHelper = MontageMediaResourceHelper.A00;
                MediaResource mediaResource = (MediaResource) this.A03;
                FbUserSession fbUserSession2 = (FbUserSession) this.A02;
                CallerContext callerContext = (CallerContext) this.A04;
                this.A00 = 1;
                objA004 = MontageMediaResourceHelper.A00(fbUserSession2, callerContext, montageMediaResourceHelper, mediaResource, this);
                return objA004 != objA0F ? objA0F : objA004;
            case 3:
                c0ay2 = C0AY.A02;
                int i9 = this.A00;
                if (i9 == 0) {
                    C0AX.A01(objA005);
                    AddYoursPromptEditSettingsRepositoryImpl addYoursPromptEditSettingsRepositoryImpl = (AddYoursPromptEditSettingsRepositoryImpl) C273418w.A0D(((C23094Ax0) this.A03).A02);
                    Context context = (Context) this.A01;
                    C23094Ax0 c23094Ax0 = (C23094Ax0) this.A03;
                    FbUserSession fbUserSession3 = c23094Ax0.A00;
                    if (fbUserSession3 == null) {
                        str2 = "fbUserSession";
                    } else {
                        String str4 = c23094Ax0.A01;
                        if (str4 == null) {
                            str2 = "promptId";
                        } else {
                            BSk bSk = (BSk) this.A02;
                            boolean z8 = bSk.A02;
                            boolean z9 = bSk.A01;
                            this.A00 = 1;
                            objA005 = addYoursPromptEditSettingsRepositoryImpl.A00(context, fbUserSession3, str4, this, z8, z9);
                        }
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                if (i9 != 1) {
                    if (i9 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA005);
                    return C0Es.A00;
                }
                C0AX.A01(objA005);
                C22412AlC c22412AlCA00 = C22412AlC.A00(this.A04, 113);
                this.A00 = 2;
                objA01 = ((InterfaceC17500kW) objA005).collect(c22412AlCA00, this);
                if (objA01 == c0ay2) {
                    return c0ay2;
                }
                return C0Es.A00;
            case 4:
                C0AY c0ay4 = C0AY.A02;
                int i10 = this.A00;
                str2 = "fbUserSession";
                if (i10 == 0) {
                    C0AX.A01(objA005);
                    c4d02 = (C4D0) this.A02;
                    C32974FgS c32974FgS = (C32974FgS) this.A04;
                    FbUserSession fbUserSession4 = ((C25691C4m) this.A03).A01;
                    if (fbUserSession4 != null) {
                        User user2 = (User) this.A01;
                        C24750yX.A0F(user2);
                        SettableFuture settableFutureA01 = c32974FgS.A01(fbUserSession4, user2);
                        this.A02 = c4d02;
                        this.A00 = 1;
                        objA005 = AbstractC46997MZt.A00(settableFutureA01, this);
                        if (objA005 == c0ay4) {
                            return c0ay4;
                        }
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                if (i10 != 1) {
                    if (i10 == 2) {
                        c4bvA01 = (C4BV) this.A02;
                        C0AX.A01(objA005);
                        c27201CqW = (C27201CqW) objA005;
                        this.A02 = c27201CqW;
                        this.A00 = 3;
                        objA005 = c4bvA01.AAi(this);
                        if (objA005 == c0ay4) {
                            return c0ay4;
                        }
                        C27201CqW c27201CqW2 = (C27201CqW) objA005;
                        Context context2 = ((Fragment) this.A03).getContext();
                        if (context2 != null) {
                        }
                        Context context3 = ((Fragment) this.A03).getContext();
                        ImmutableList immutableListA0d = C18N.A0d(AbstractC22359AkK.A13(new String[]{string, context3 != null ? context3.getString(2132019111) : null}));
                        ImmutableList.Builder builder = ImmutableList.builder();
                        builder.addAll(c27201CqW2.A00);
                        builder.addAll(immutableListA0d);
                        builder.addAll(c27201CqW.A00);
                        C25691C4m c25691C4m = (C25691C4m) this.A03;
                        ArrayList arrayListA0v = AnonymousClass001.A0v(C1C4.A01(builder));
                        Collections.shuffle(arrayListA0v);
                        c25691C4m.A0C = ImmutableList.copyOf((Collection) AbstractC12100Xa.A0p(arrayListA0v, 6));
                        C25691C4m c25691C4m2 = (C25691C4m) this.A03;
                        lithoView = c25691C4m2.A02;
                        if (lithoView != null) {
                        }
                        return C0Es.A00;
                    }
                    if (i10 != 3) {
                        throw AnonymousClass001.A0N();
                    }
                    c27201CqW = (C27201CqW) this.A02;
                    C0AX.A01(objA005);
                    C27201CqW c27201CqW22 = (C27201CqW) objA005;
                    Context context22 = ((Fragment) this.A03).getContext();
                    String string2 = context22 != null ? context22.getString(2132019110) : null;
                    Context context32 = ((Fragment) this.A03).getContext();
                    ImmutableList immutableListA0d2 = C18N.A0d(AbstractC22359AkK.A13(new String[]{string2, context32 != null ? context32.getString(2132019111) : null}));
                    ImmutableList.Builder builder2 = ImmutableList.builder();
                    builder2.addAll(c27201CqW22.A00);
                    builder2.addAll(immutableListA0d2);
                    builder2.addAll(c27201CqW.A00);
                    C25691C4m c25691C4m3 = (C25691C4m) this.A03;
                    ArrayList arrayListA0v2 = AnonymousClass001.A0v(C1C4.A01(builder2));
                    Collections.shuffle(arrayListA0v2);
                    c25691C4m3.A0C = ImmutableList.copyOf((Collection) AbstractC12100Xa.A0p(arrayListA0v2, 6));
                    C25691C4m c25691C4m22 = (C25691C4m) this.A03;
                    lithoView = c25691C4m22.A02;
                    if (lithoView != null) {
                        FbUserSession fbUserSession5 = c25691C4m22.A01;
                        if (fbUserSession5 != null) {
                            MigColorScheme migColorScheme = c25691C4m22.A08;
                            if (migColorScheme == null) {
                                AbstractC22352AkD.A15();
                                throw C0RU.createAndThrow();
                            }
                            ThreadKey threadKey2 = c25691C4m22.A03;
                            if (threadKey2 == null) {
                                AbstractC22352AkD.A13();
                                throw C0RU.createAndThrow();
                            }
                            User user3 = c25691C4m22.A0A;
                            if (user3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            UserKey userKey = user3.A0n;
                            C24750yX.A0C(userKey);
                            C25691C4m c25691C4m4 = (C25691C4m) this.A03;
                            String str5 = c25691C4m4.A0E;
                            if (str5 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            String str6 = c25691C4m4.A0D;
                            ImmutableList immutableList = c25691C4m4.A0C;
                            View view = c25691C4m4.mView;
                            C26940Cm3 c26940Cm3 = c25691C4m4.A04;
                            if (c26940Cm3 == null) {
                                C24750yX.A0O("suggestionsClickListener");
                                throw C0RU.createAndThrow();
                            }
                            C24790BlT c24790BlT = new C24790BlT();
                            c24790BlT.A02 = fbUserSession5;
                            c24790BlT.A05 = migColorScheme;
                            c24790BlT.A01 = c25691C4m22;
                            c24790BlT.A03 = threadKey2;
                            c24790BlT.A06 = userKey;
                            c24790BlT.A09 = str5;
                            c24790BlT.A08 = str6;
                            c24790BlT.A07 = immutableList;
                            c24790BlT.A00 = view;
                            c24790BlT.A04 = c26940Cm3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            lithoView.A11(c24790BlT);
                        }
                        C24750yX.A0O(str2);
                        throw C0RU.createAndThrow();
                    }
                    return C0Es.A00;
                }
                c4d02 = (C4D0) this.A02;
                C0AX.A01(objA005);
                ThreadSummary threadSummary2 = (ThreadSummary) objA005;
                if (threadSummary2 != null && (threadKey = threadSummary2.A0i) != null) {
                    ((C25691C4m) this.A03).A03 = threadKey;
                }
                C22589Ao8 c22589Ao8 = new C22589Ao8(this.A03, null, 4);
                C0AR c0ar = C0AR.A00;
                Integer num3 = C0RG.A00;
                c4bvA01 = AbstractC42681u7.A01(num3, c0ar, c22589Ao8, c4d02);
                C122715q4 c122715q4A01 = AbstractC42681u7.A01(num3, c0ar, new C22589Ao8(this.A03, null, 5), c4d02);
                this.A02 = c4bvA01;
                this.A00 = 2;
                objA005 = c122715q4A01.AAi(this);
                if (objA005 == c0ay4) {
                    return c0ay4;
                }
                c27201CqW = (C27201CqW) objA005;
                this.A02 = c27201CqW;
                this.A00 = 3;
                objA005 = c4bvA01.AAi(this);
                if (objA005 == c0ay4) {
                }
                C27201CqW c27201CqW222 = (C27201CqW) objA005;
                Context context222 = ((Fragment) this.A03).getContext();
                if (context222 != null) {
                }
                Context context322 = ((Fragment) this.A03).getContext();
                ImmutableList immutableListA0d22 = C18N.A0d(AbstractC22359AkK.A13(new String[]{string2, context322 != null ? context322.getString(2132019111) : null}));
                ImmutableList.Builder builder22 = ImmutableList.builder();
                builder22.addAll(c27201CqW222.A00);
                builder22.addAll(immutableListA0d22);
                builder22.addAll(c27201CqW.A00);
                C25691C4m c25691C4m32 = (C25691C4m) this.A03;
                ArrayList arrayListA0v22 = AnonymousClass001.A0v(C1C4.A01(builder22));
                Collections.shuffle(arrayListA0v22);
                c25691C4m32.A0C = ImmutableList.copyOf((Collection) AbstractC12100Xa.A0p(arrayListA0v22, 6));
                C25691C4m c25691C4m222 = (C25691C4m) this.A03;
                lithoView = c25691C4m222.A02;
                if (lithoView != null) {
                }
                return C0Es.A00;
            case 5:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA005);
                AdvancedCryptoThreadOpener.A01((Context) this.A04, (ThreadKey) this.A02, (AdvancedCryptoThreadOpener) this.A03, (EnumC28021Bz) this.A01);
                return C0Es.A00;
            case 6:
                c0ay2 = C0AY.A02;
                int i11 = this.A00;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA005);
                    return C0Es.A00;
                }
                C0AX.A01(objA005);
                AdvancedCryptoThreadOpener advancedCryptoThreadOpener = (AdvancedCryptoThreadOpener) this.A03;
                Context context4 = (Context) this.A04;
                SingletonImmutableSet singletonImmutableSet = new SingletonImmutableSet(this.A01);
                EnumC28021Bz enumC28021Bz = (EnumC28021Bz) this.A02;
                this.A00 = 1;
                objA01 = AdvancedCryptoThreadOpener.A00(context4, advancedCryptoThreadOpener, enumC28021Bz, singletonImmutableSet, null, this);
                if (objA01 == c0ay2) {
                }
                return C0Es.A00;
            case 7:
                c0ay2 = C0AY.A02;
                int i12 = this.A00;
                i4 = 1;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA005);
                    return C0Es.A00;
                }
                C0AX.A01(objA005);
                obj3 = this.A02;
                interfaceC17500kWA15 = ((C5O0) this.A01).A03;
                obj4 = this.A03;
                obj5 = this.A04;
                i5 = 4;
                c28961Dje = new C28965Djj(i5, obj5, obj4, obj3);
                this.A00 = i4;
                objA01 = interfaceC17500kWA15.collect(c28961Dje, this);
                if (objA01 == c0ay2) {
                }
                return C0Es.A00;
            case 8:
                objA003 = C0AY.A02;
                int i13 = this.A00;
                if (i13 == 0) {
                    C0AX.A01(objA005);
                    MailboxFeature mailboxFeature = (MailboxFeature) this.A04;
                    long j = ((Db1) this.A03).A01;
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C59118TiV(7, j, mailboxFeature, mailboxFutureImplA04), false);
                    this.A00 = 1;
                    objA005 = C2C2.A00(mailboxFutureImplA04, this);
                    if (objA005 == objA003) {
                        return objA003;
                    }
                } else {
                    if (i13 != 1) {
                        if (i13 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA005);
                        return obj;
                    }
                    C0AX.A01(objA005);
                }
                F88 f88 = (F88) this.A01;
                Object obj6 = ((MailboxNullable) objA005).value;
                if (obj6 == null || (string = obj6.toString()) == null) {
                    string = ConstantsKt.CAMERA_ID_FRONT;
                }
                MailboxFutureImpl mailboxFutureImplA01 = f88.A01((MailboxMSGOrcaPinnedMessages$LoadViewDataOptions) this.A02, string, 0, ((Db1) this.A03).A00, false, true, true);
                this.A00 = 2;
                Object objA006 = C2C2.A00(mailboxFutureImplA01, this);
                return objA006 != objA003 ? objA006 : objA003;
            case 9:
                C0AY c0ay5 = C0AY.A02;
                int i14 = this.A00;
                if (i14 == 0) {
                    C0AX.A01(objA005);
                    C4D0 c4d03 = (C4D0) this.A02;
                    Object objA04 = AbstractC29061Hl.A04(((Db1) this.A03).A02, (AnonymousClass473) this.A01, 99769);
                    Object objA042 = AbstractC29061Hl.A04(((Db1) this.A03).A02, (AnonymousClass473) this.A01, 66407);
                    MailboxMSGOrcaPinnedMessages$LoadViewDataOptions mailboxMSGOrcaPinnedMessages$LoadViewDataOptions = new MailboxMSGOrcaPinnedMessages$LoadViewDataOptions();
                    AbstractC22363AkO.A1R(mailboxMSGOrcaPinnedMessages$LoadViewDataOptions);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    C22378Ake c22378Ake = new C22378Ake(objA04, mailboxMSGOrcaPinnedMessages$LoadViewDataOptions, this.A03, (InterfaceC09350Kg) null, 37);
                    C0AR c0ar2 = C0AR.A00;
                    Integer num4 = C0RG.A00;
                    arrayListA0t.add(AbstractC42681u7.A01(num4, c0ar2, c22378Ake, c4d03));
                    if (C18N.A1X(C1CO.A08(), 36323500495098122L)) {
                        arrayListA0t.add(AbstractC42681u7.A01(num4, c0ar2, new C29049DmB(objA042, this.A03, objA04, mailboxMSGOrcaPinnedMessages$LoadViewDataOptions, null, 8), c4d03));
                    }
                    this.A00 = 1;
                    objA005 = AbstractC126935yV.A00(arrayListA0t, this);
                    if (objA005 == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA005);
                }
                List list = (List) objA005;
                if (!list.isEmpty()) {
                    C112255Nq c112255NqA00 = AbstractC26460Cdu.A00((CUJ) list.get(0));
                    Db1 db1 = (Db1) this.A03;
                    db1.A04 = c112255NqA00 != null ? db1.A03.A00(c112255NqA00) : C17700kr.A00;
                    if (list.size() == 2) {
                        C112255Nq c112255NqA002 = AbstractC26460Cdu.A00((CUJ) list.get(1));
                        Db1 db12 = (Db1) this.A03;
                        db12.A05 = c112255NqA002 != null ? db12.A03.A00(c112255NqA002) : C17700kr.A00;
                    }
                    e90 = (E90) this.A04;
                    Db1 db13 = (Db1) this.A03;
                    listA0e = AbstractC12100Xa.A0e(db13.A05, db13.A04);
                    e90.CXl(new BTS(C0RG.A0C, listA0e));
                }
                return C0Es.A00;
            case 10:
                c0ay2 = C0AY.A02;
                int i15 = this.A00;
                i4 = 1;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA005);
                    return C0Es.A00;
                }
                C0AX.A01(objA005);
                obj3 = this.A02;
                interfaceC17500kWA15 = (InterfaceC17500kW) this.A01;
                obj4 = this.A03;
                obj5 = this.A04;
                i5 = 5;
                c28961Dje = new C28965Djj(i5, obj5, obj4, obj3);
                this.A00 = i4;
                objA01 = interfaceC17500kWA15.collect(c28961Dje, this);
                if (objA01 == c0ay2) {
                }
                return C0Es.A00;
            case 11:
                C0AY c0ay6 = C0AY.A02;
                int i16 = this.A00;
                if (i16 == 0) {
                    C0AX.A01(objA005);
                    C4D0 c4d04 = (C4D0) this.A02;
                    Object objA043 = AbstractC29061Hl.A04(((C28455Db3) this.A03).A03, (AnonymousClass473) this.A01, 99769);
                    MailboxMSGOrcaPinnedMessages$LoadViewDataOptions mailboxMSGOrcaPinnedMessages$LoadViewDataOptions2 = new MailboxMSGOrcaPinnedMessages$LoadViewDataOptions();
                    AbstractC22363AkO.A1R(mailboxMSGOrcaPinnedMessages$LoadViewDataOptions2);
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    arrayListA0t2.add(AbstractC22356AkH.A11(new C22378Ake(objA043, mailboxMSGOrcaPinnedMessages$LoadViewDataOptions2, this.A03, (InterfaceC09350Kg) null, 38), c4d04));
                    this.A00 = 1;
                    objA005 = AbstractC126935yV.A00(arrayListA0t2, this);
                    if (objA005 == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA005);
                }
                List list2 = (List) objA005;
                if (!list2.isEmpty()) {
                    C112255Nq c112255NqA003 = AbstractC26461Cdv.A00((CUJ) list2.get(0));
                    C28455Db3 c28455Db3 = (C28455Db3) this.A03;
                    c28455Db3.A00 = c112255NqA003 != null ? c28455Db3.A04.A00(c112255NqA003) : C17700kr.A00;
                    e90 = (E90) this.A04;
                    listA0e = ((C28455Db3) this.A03).A00;
                    e90.CXl(new BTS(C0RG.A0C, listA0e));
                }
                return C0Es.A00;
            case 12:
                c0ay2 = C0AY.A02;
                int i17 = this.A00;
                i4 = 1;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA005);
                    return C0Es.A00;
                }
                C0AX.A01(objA005);
                obj3 = this.A02;
                interfaceC17500kWA15 = (InterfaceC17500kW) this.A01;
                obj4 = this.A03;
                obj5 = this.A04;
                i5 = 6;
                c28961Dje = new C28965Djj(i5, obj5, obj4, obj3);
                this.A00 = i4;
                objA01 = interfaceC17500kWA15.collect(c28961Dje, this);
                if (objA01 == c0ay2) {
                }
                return C0Es.A00;
            case 13:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA005);
                List listA0f = (List) BTN.A00(((CU2) this.A03).A02);
                InterfaceC30045E6i interfaceC30045E6i = (InterfaceC30045E6i) this.A02;
                if (interfaceC30045E6i instanceof C23972BVl) {
                    List list3 = ((C23972BVl) interfaceC30045E6i).A01;
                    BRD brd = (BRD) this.A01;
                    Iterator it2 = list3.iterator();
                    while (it2.hasNext()) {
                        listA0f = AbstractC12100Xa.A0f(new BTO(brd, AnonymousClass001.A0h(it2), ((C23972BVl) interfaceC30045E6i).A00), listA0f);
                    }
                } else {
                    if (!(interfaceC30045E6i instanceof BVm)) {
                        throw C18N.A16();
                    }
                    ((Function1) this.A04).invoke(((BVm) interfaceC30045E6i).A01);
                }
                C0WC c0wc2 = ((CU2) this.A03).A02;
                while (!c0wc2.AH4(c0wc2.getValue(), new BTN(AbstractC93744aC.A1W(listA0f), listA0f, 12))) {
                }
                return C0Es.A00;
            case 14:
                objA003 = C0AY.A02;
                int i18 = this.A00;
                if (i18 == 0) {
                    C0AX.A01(objA005);
                    AbstractC63382tr abstractC63382trA14 = AbstractC22353AkE.A14();
                    C22380Akg c22380Akg2 = new C22380Akg(this.A01, this.A03, (InterfaceC09350Kg) null, 39);
                    this.A00 = 1;
                    objA005 = AbstractC42681u7.A00(this, abstractC63382trA14, c22380Akg2);
                    if (objA005 == objA003) {
                        return objA003;
                    }
                } else {
                    if (i18 != 1) {
                        if (i18 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        user = (User) this.A02;
                        C0AX.A01(objA005);
                        ThreadKey threadKey3 = (ThreadKey) objA005;
                        C27401CuO c27401CuO = (C27401CuO) C273418w.A0D(((DAH) this.A03).A04);
                        DAH dah = (DAH) this.A03;
                        FbUserSession fbUserSession6 = dah.A03;
                        C0X0 c0x0 = dah.A01;
                        switch (((CLL) this.A04).ordinal()) {
                            case 0:
                                enumC131656Hr = EnumC131656Hr.A0R;
                                break;
                            case 1:
                                enumC131656Hr = EnumC131656Hr.A0S;
                                break;
                            case 2:
                                enumC131656Hr = EnumC131656Hr.A0y;
                                break;
                            case 3:
                                enumC131656Hr = EnumC131656Hr.A0T;
                                break;
                            case 4:
                                enumC131656Hr = EnumC131656Hr.A0V;
                                break;
                            case 5:
                                enumC131656Hr = EnumC131656Hr.A0U;
                                break;
                            case 6:
                                enumC131656Hr = EnumC131656Hr.A0W;
                                break;
                            default:
                                throw C18N.A16();
                        }
                        c27401CuO.A00(c0x0, enumC131656Hr, fbUserSession6, threadKey3, user);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA005);
                }
                User user4 = (User) objA005;
                AbstractC63382tr abstractC63382trA142 = AbstractC22353AkE.A14();
                C22380Akg c22380Akg3 = new C22380Akg(user4, this.A03, (InterfaceC09350Kg) null, 38);
                this.A02 = user4;
                this.A00 = 2;
                Object objA007 = AbstractC42681u7.A00(this, abstractC63382trA142, c22380Akg3);
                if (objA007 != objA003) {
                    user = user4;
                    objA005 = objA007;
                    ThreadKey threadKey32 = (ThreadKey) objA005;
                    C27401CuO c27401CuO2 = (C27401CuO) C273418w.A0D(((DAH) this.A03).A04);
                    DAH dah2 = (DAH) this.A03;
                    FbUserSession fbUserSession62 = dah2.A03;
                    C0X0 c0x02 = dah2.A01;
                    switch (((CLL) this.A04).ordinal()) {
                    }
                    c27401CuO2.A00(c0x02, enumC131656Hr, fbUserSession62, threadKey32, user);
                    return C0Es.A00;
                }
            case 15:
                c0ay2 = C0AY.A02;
                int i19 = this.A00;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA005);
                    return C0Es.A00;
                }
                C0AX.A01(objA005);
                MsysPinnedMessagesListBottomSheet msysPinnedMessagesListBottomSheet = (MsysPinnedMessagesListBottomSheet) this.A03;
                CHG chg = MigBottomSheetDialogFragment.A00;
                InterfaceC30139E9z interfaceC30139E9z = msysPinnedMessagesListBottomSheet.pinnedMessageRepository;
                if (interfaceC30139E9z == null) {
                    C24750yX.A0O("pinnedMessageRepository");
                    throw C0RU.createAndThrow();
                }
                FbUserSession fbUserSession7 = (FbUserSession) this.A04;
                InterfaceC17500kW interfaceC17500kWB5j = interfaceC30139E9z.B5j(fbUserSession7);
                if (interfaceC17500kWB5j != null && (interfaceC17500kWA15 = AbstractC22359AkK.A15(interfaceC17500kWB5j)) != null) {
                    c28961Dje = new C28961Dje(3, this.A01, this.A02, this.A03, fbUserSession7);
                    this.A00 = 1;
                    objA01 = interfaceC17500kWA15.collect(c28961Dje, this);
                    if (objA01 == c0ay2) {
                    }
                }
                return C0Es.A00;
            case 16:
                C0AY c0ay7 = C0AY.A02;
                int i20 = this.A00;
                if (i20 == 0) {
                    C0AX.A01(objA005);
                    SearchThreadPkRepository searchThreadPkRepository = (SearchThreadPkRepository) this.A01;
                    long j2 = ((C31755Es2) this.A04).A08.A0i.A04;
                    this.A00 = 1;
                    objA005 = searchThreadPkRepository.A00(this, j2);
                    if (objA005 == c0ay7) {
                        return c0ay7;
                    }
                } else {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA005);
                }
                Number number = (Number) objA005;
                if (number != null) {
                    C30229EEa c30229EEa = (C30229EEa) this.A03;
                    C31755Es2 c31755Es2 = (C31755Es2) this.A04;
                    C30229EEa.A0E(c31755Es2.A08, c31755Es2, c30229EEa, (EnumC28021Bz) this.A02, number.longValue());
                }
                return C0Es.A00;
            case 17:
                c0ay2 = C0AY.A02;
                int i21 = this.A00;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA005);
                    return C0Es.A00;
                }
                C0AX.A01(objA005);
                ArmadilloGroupThreadIntentHandler armadilloGroupThreadIntentHandler = (ArmadilloGroupThreadIntentHandler) this.A03;
                Context context5 = (Context) this.A04;
                FbUserSession fbUserSession8 = (FbUserSession) this.A01;
                Uri uri2 = (Uri) this.A02;
                this.A00 = 1;
                objA01 = armadilloGroupThreadIntentHandler.A00(context5, uri2, fbUserSession8, this);
                if (objA01 == c0ay2) {
                }
                return C0Es.A00;
            case 18:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA005);
                C92434Tx c92434Tx = (C92434Tx) this.A02;
                D8O.A00(((MetaAiThreadSummaryRepository) this.A03).A08, "summary_request_start");
                ((C0BN) this.A04).element = true;
                DAw dAw = (DAw) ((MetaAiThreadSummaryRepository) this.A03).A09.getValue();
                ThreadKey threadKey4 = ((MetaAiThreadSummaryRepository) this.A03).A06;
                List list4 = (List) this.A01;
                C24750yX.A0H(list4, 1, c92434Tx);
                C2J8 c2j8A0d = AbstractC22357AkI.A0d(dAw.A03);
                long j3 = dAw.A00;
                C2J8.A0E(j3 == 2 ? C2ON.A0G : j3 == 4 ? C2ON.A0E : j3 == 10 ? C2ON.A0F : C2ON.A0x, threadKey4, c2j8A0d, null, dAw.A05, null, 10, 84);
                C58472je c58472jeA00 = DAw.A00();
                DAw.A05(GraphQlCallInput.A02, c58472jeA00, threadKey4, threadKey4.A19() ? ConstantsKt.CAMERA_ID_BACK : C18O.A0g(threadKey4));
                c58472jeA00.A0B("where_clause", ImmutableList.m410of());
                ArrayList arrayListA1S = AnonymousClass177.A1S(list4);
                Iterator it3 = list4.iterator();
                while (it3.hasNext()) {
                    arrayListA1S.add(DAw.A01((TEEMessageForRequest) it3.next()));
                }
                c58472jeA00.A0B("message_list", arrayListA1S);
                C99824lL c99824lLA02 = C99824lL.A02(AbstractC22358AkJ.A0P(c58472jeA00), new C84803wu(C23824BNd.class, "GenAIThreadSummaryGenerateE2EEConnectionMutation", null, null, "fbandroid", 1000575898, 1536, 4038347415L, 4038347415L, false, true));
                c99824lLA02.A05(c92434Tx.A00);
                c99824lLA02.A0G = C18N.A1X(C1CO.A03(), 72339764802947924L);
                c99824lLA02.A06(c92434Tx.A01);
                if (C18N.A1X(C1CO.A03(), 72339764802292558L)) {
                    c99824lLA02.A08 = EnumC84823wx.A03;
                }
                return AbstractC22355AkG.A0c(new C22471AmB(threadKey4, new C0BN(), dAw, null, 44), C22440Alf.A00(dAw, DAw.A04(c99824lLA02, dAw), 43));
            case 19:
                C0AY c0ay8 = C0AY.A02;
                int i22 = this.A00;
                try {
                    if (i22 == 0) {
                        C0AX.A01(objA005);
                        C2BT c2btA00 = ((C2BR) AbstractC93744aC.A0f(((CRZ) this.A03).A00, 66826)).A00((Context) this.A04, (FbUserSession) this.A01, (UserKey) this.A02);
                        this.A00 = 1;
                        objA005 = C5L7.A00(c2btA00.A00(), this);
                        if (objA005 == c0ay8) {
                            return c0ay8;
                        }
                    } else {
                        if (i22 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA005);
                    }
                    return (User) objA005;
                } catch (Exception e) {
                    if (!(e instanceof ExecutionException) && !(e instanceof C5XN)) {
                        throw e;
                    }
                    DirectReports.A01("MessengerBlockUserFromMenuItem", "opFetchUserByKey failed");
                    return null;
                }
            case 20:
                C0AY c0ay9 = C0AY.A02;
                int i23 = this.A00;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA005);
                    return obj;
                }
                C0AX.A01(objA005);
                C142886mD c142886mD = (C142886mD) this.A03;
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                ThreadKey threadKey5 = (ThreadKey) this.A02;
                this.A00 = 1;
                InterfaceC76673fl interfaceC76673fl = c142886mD.A00.A00.A00;
                C24750yX.A0G(anonymousClass473, 1);
                Integer num5 = C1C7.A00;
                C29931Lm c29931Lm = new C29931Lm(interfaceC76673fl, anonymousClass473, 69073);
                C42811uK c42811uKA0w = AbstractC22360AkL.A0w(this);
                ((CBQ) c29931Lm.get()).A00(C22388Ako.A00(c42811uKA0w, 140), threadKey5.A01);
                objA0F = c42811uKA0w.A0F();
                if (objA0F == c0ay9) {
                    return c0ay9;
                }
                break;
            case 21:
                C0AY c0ay10 = C0AY.A02;
                int i24 = this.A00;
                try {
                    if (i24 != 0) {
                        if (i24 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA005);
                        return objA005;
                    }
                    C0AX.A01(objA005);
                    C22684Apk c22684Apk = new C22684Apk(this.A01, this.A03, this.A02, this.A04, (InterfaceC09350Kg) null, 32, 42);
                    this.A00 = 1;
                    objA003 = C5U2.A00(this, c22684Apk, 50L);
                    if (objA003 == c0ay10) {
                        return c0ay10;
                    }
                } catch (C77013hp unused) {
                    return null;
                }
            case 22:
                objA003 = C0AY.A02;
                int i25 = this.A00;
                if (i25 == 0) {
                    C0AX.A01(objA005);
                    messageRequestMsysBannerHandler = (MessageRequestMsysBannerHandler) this.A03;
                    try {
                        C113085Ry c113085RyA0a = AbstractC22360AkL.A0a((C5Rw) C273418w.A0D(messageRequestMsysBannerHandler.A03), ((MessageRequestMsysBannerHandler) this.A03).A04);
                        this.A01 = messageRequestMsysBannerHandler;
                        this.A02 = messageRequestMsysBannerHandler;
                        this.A00 = 1;
                        objA005 = c113085RyA0a.A01(this);
                        if (objA005 != objA003) {
                            messageRequestMsysBannerHandler2 = messageRequestMsysBannerHandler;
                        }
                    } catch (Exception unused2) {
                        messageRequestMsysBannerHandler2 = messageRequestMsysBannerHandler;
                        threadSummary = null;
                        messageRequestMsysBannerHandler = messageRequestMsysBannerHandler2;
                        messageRequestMsysBannerHandler.A05 = threadSummary;
                        MessageRequestMsysBannerHandler.A00((MessageRequestMsysBannerHandler) this.A03);
                        return C0Es.A00;
                    }
                }
                if (i25 != 1) {
                    throw AnonymousClass001.A0N();
                }
                messageRequestMsysBannerHandler = (MessageRequestMsysBannerHandler) this.A02;
                messageRequestMsysBannerHandler2 = (MessageRequestMsysBannerHandler) this.A01;
                try {
                    C0AX.A01(objA005);
                } catch (Exception unused3) {
                    threadSummary = null;
                    messageRequestMsysBannerHandler = messageRequestMsysBannerHandler2;
                    messageRequestMsysBannerHandler.A05 = threadSummary;
                    MessageRequestMsysBannerHandler.A00((MessageRequestMsysBannerHandler) this.A03);
                    return C0Es.A00;
                }
                threadSummary = (ThreadSummary) objA005;
                messageRequestMsysBannerHandler.A05 = threadSummary;
                MessageRequestMsysBannerHandler.A00((MessageRequestMsysBannerHandler) this.A03);
                return C0Es.A00;
            case 23:
                c0ay2 = C0AY.A02;
                int i26 = this.A00;
                if (i26 != 0) {
                    if (i26 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA005);
                    return C0Es.A00;
                }
                C0AX.A01(objA005);
                Object obj7 = this.A02;
                PurchaseHistoryControllerCoro purchaseHistoryControllerCoro = (PurchaseHistoryControllerCoro) this.A03;
                NGU ngu = (NGU) this.A04;
                EnumC46557MFk enumC46557MFk = (EnumC46557MFk) this.A01;
                C29977E3s c29977E3s = new C29977E3s(obj7, 23);
                this.A00 = 1;
                objA01 = purchaseHistoryControllerCoro.A01(ngu, enumC46557MFk, this, c29977E3s);
                if (objA01 == c0ay2) {
                }
                return C0Es.A00;
            case 24:
                objA003 = C0AY.A02;
                int i27 = this.A00;
                if (i27 == 0) {
                    C0AX.A01(objA005);
                    PurchaseHistoryControllerCoro purchaseHistoryControllerCoro2 = (PurchaseHistoryControllerCoro) this.A03;
                    NGU ngu2 = (NGU) this.A04;
                    EnumC46557MFk enumC46557MFk2 = EnumC46557MFk.A02;
                    this.A00 = 1;
                    objA005 = PurchaseHistoryControllerCoro.A00(ngu2, enumC46557MFk2, purchaseHistoryControllerCoro2, this, true);
                    if (objA005 == objA003) {
                        return objA003;
                    }
                } else {
                    if (i27 != 1) {
                        if (i27 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        c03r = (C03R) this.A02;
                        C0AX.A01(objA005);
                        C03R c03r2 = (C03R) objA005;
                        C24750yX.A0G(c03r, 1);
                        C24750yX.A0G(c03r2, 2);
                        C26123CSu c26123CSu = new C26123CSu();
                        c26123CSu.A00 = c03r;
                        c26123CSu.A01 = c03r2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC22352AkD.A1V(this.A01, c26123CSu);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA005);
                }
                C03R c03r3 = (C03R) objA005;
                PurchaseHistoryControllerCoro purchaseHistoryControllerCoro3 = (PurchaseHistoryControllerCoro) this.A03;
                NGU ngu3 = (NGU) this.A04;
                EnumC46557MFk enumC46557MFk3 = EnumC46557MFk.A03;
                this.A02 = c03r3;
                this.A00 = 2;
                Object objA008 = PurchaseHistoryControllerCoro.A00(ngu3, enumC46557MFk3, purchaseHistoryControllerCoro3, this, true);
                if (objA008 != objA003) {
                    c03r = c03r3;
                    objA005 = objA008;
                    C03R c03r22 = (C03R) objA005;
                    C24750yX.A0G(c03r, 1);
                    C24750yX.A0G(c03r22, 2);
                    C26123CSu c26123CSu2 = new C26123CSu();
                    c26123CSu2.A00 = c03r;
                    c26123CSu2.A01 = c03r22;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    AbstractC22352AkD.A1V(this.A01, c26123CSu2);
                    return C0Es.A00;
                }
            case 25:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA005);
                DHX dhx = (DHX) this.A03;
                FbUserSession fbUserSession9 = (FbUserSession) this.A01;
                Context context6 = (Context) this.A04;
                C23861BOo c23861BOo = (C23861BOo) this.A02;
                List list5 = DHX.A0E;
                synchronized (dhx) {
                    C58462jc c58462jcA0w = c23861BOo.A0w();
                    if (c58462jcA0w != null && (immutableListA1J = c58462jcA0w.A1J(951551140)) != null) {
                        HashMap mapA04 = ((NNN) AbstractC93744aC.A0c(context6, 1, 132599)).A04(fbUserSession9, AbstractC26548CfW.A00(c23861BOo));
                        C4GG c4ggA0e = C18N.A0e(immutableListA1J);
                        while (c4ggA0e.hasNext()) {
                            C58462jc c58462jc3 = (C58462jc) c4ggA0e.next();
                            Iterator it4 = DHX.A0E.iterator();
                            while (it4.hasNext()) {
                                int iA082 = C18P.A08(it4);
                                C24750yX.A0F(c58462jc3);
                                C09370Kj c09370KjA01 = dhx.A01(fbUserSession9, c58462jc3, iA082);
                                if (c09370KjA01 != null) {
                                    C0M4 c0m4A0I = AbstractC165607oQ.A0I(dhx.A03);
                                    C24750yX.A0G(c58462jc3, 0);
                                    if (c58462jc3.A0c(-771233956, C58462jc.class, -542733514).size() > 0 || !c09370KjA01.exists()) {
                                        HashSet hashSet = DHX.A0D;
                                        if (!hashSet.contains(c09370KjA01.getPath())) {
                                            boolean zA1P = AnonymousClass001.A1P(iA082, 1);
                                            double doubleValue2 = 0.0d;
                                            if (zA1P) {
                                                C58462jc c58462jcA0K = C18N.A0K(c58462jc3, -1186076013, 258098564);
                                                if (c58462jcA0K != null) {
                                                    doubleValue = c58462jcA0K.getDoubleValue(917768301);
                                                    doubleValue2 = c58462jcA0K.getDoubleValue(1844688320);
                                                    enumC25970CLq = (EnumC25970CLq) c58462jcA0K.A0h(EnumC25970CLq.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1658726670);
                                                    if (enumC25970CLq == null) {
                                                    }
                                                } else {
                                                    doubleValue = 0.0d;
                                                }
                                                enumC25970CLq = EnumC25970CLq.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                            } else {
                                                C58462jc c58462jcA0K2 = C18N.A0K(c58462jc3, -2079085481, -1379537612);
                                                if (c58462jcA0K2 != null) {
                                                    doubleValue = c58462jcA0K2.getDoubleValue(917768301);
                                                    doubleValue2 = c58462jcA0K2.getDoubleValue(1844688320);
                                                    enumC25970CLq = (EnumC25970CLq) c58462jcA0K2.A0h(EnumC25970CLq.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1658726670);
                                                    if (enumC25970CLq == null) {
                                                    }
                                                } else {
                                                    doubleValue = 0.0d;
                                                }
                                                enumC25970CLq = EnumC25970CLq.UNSET_OR_UNRECOGNIZED_ENUM_VALUE;
                                            }
                                            C58462jc c58462jcA0K3 = C18N.A0K(c58462jc3, -1777944483, -1469394733);
                                            Typeface typefaceA00 = null;
                                            if (c58462jcA0K3 != null && (immutableListA0b = c58462jcA0K3.A0b(-1857425737, C58462jc.class)) != null && (c58462jc = (C58462jc) AbstractC12100Xa.A0V(immutableListA0b)) != null && (c58462jc2 = (C58462jc) c58462jc.A0T(C58462jc.class, 1866859064)) != null && (strA0t2 = c58462jc2.A0t(-1540063109)) != null && (mapA04 == null || (typefaceA00 = (Typeface) mapA04.get(strA0t2)) == null)) {
                                                throw new COW("Font resource not found while generating frame asset!");
                                            }
                                            try {
                                                try {
                                                    hashSet.add(c09370KjA01.getPath());
                                                    c0m4A0I.get();
                                                    if (c58462jc3.A0c(-771233956, C58462jc.class, -542733514).size() > 0) {
                                                        C27182CqD c27182CqD = (C27182CqD) c0m4A0I.get();
                                                        C24750yX.A0G(fbUserSession9, 0);
                                                        String strA0t3 = c58462jc3.A0t(-1318083737);
                                                        StringBuilder sbA0k = AnonymousClass001.A0k();
                                                        C4GG c4ggA0e2 = C18N.A0e(c58462jc3.A0c(-771233956, C58462jc.class, -542733514));
                                                        int intValue = 0;
                                                        while (c4ggA0e2.hasNext()) {
                                                            C58462jc c58462jc4 = (C58462jc) c4ggA0e2.next();
                                                            if (strA0t3 != null) {
                                                                sbA0k.append(C24750yX.A05(strA0t3, intValue, c58462jc4.getIntValue(-1019779949)));
                                                            }
                                                            EnumC25971CLr enumC25971CLr = (EnumC25971CLr) c58462jc4.A0h(EnumC25971CLr.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1037551860);
                                                            String strA0y = (enumC25971CLr == null || enumC25971CLr.ordinal() != 1) ? "" : AbstractC22354AkF.A0y((C78543ks) C273418w.A0D(c27182CqD.A01), C0RG.A00, C273418w.A00(c27182CqD.A00));
                                                            intValue = c58462jc4.getIntValue(-1019779949);
                                                            sbA0k.append(strA0y);
                                                        }
                                                        if (strA0t3 != null) {
                                                            sbA0k.append(C24750yX.A05(strA0t3, intValue, strA0t3.length()));
                                                        }
                                                        strA0t = C24750yX.A03(sbA0k);
                                                    } else {
                                                        strA0t = c58462jc3.A0t(-1318083737);
                                                        if (strA0t == null) {
                                                            strA0t = "";
                                                        }
                                                    }
                                                    String strA0t4 = c58462jc3.A0t(-2115337775);
                                                    if (strA0t4 == null) {
                                                        throw AnonymousClass001.A0O();
                                                    }
                                                    String strA0m = c23861BOo.A0m();
                                                    if (strA0m == null) {
                                                        throw AnonymousClass001.A0O();
                                                    }
                                                    C273418w.A07(dhx.A09).A00();
                                                    try {
                                                        String strA03 = C24750yX.A03(Html.fromHtml(strA0t));
                                                        if (strA03.length() == 0) {
                                                            InterfaceC09250Jq interfaceC09250JqA04 = ((C51155Ol7) C273418w.A0D(dhx.A04)).A04("frame_empty_text", DHX.__redex_internal_original_name, null, null);
                                                            if (interfaceC09250JqA04 != null) {
                                                                interfaceC09250JqA04.A8c("id", strA0m);
                                                                interfaceC09250JqA04.report();
                                                            }
                                                        } else {
                                                            if (zA1P) {
                                                                C0M4 c0m4 = dhx.A08.A00;
                                                                iA08 = ((C113595Um) c0m4.get()).A06();
                                                                iA06 = ((C113595Um) c0m4.get()).A08();
                                                            } else {
                                                                C0M4 c0m42 = dhx.A08.A00;
                                                                iA08 = ((C113595Um) c0m42.get()).A08();
                                                                iA06 = ((C113595Um) c0m42.get()).A06();
                                                            }
                                                            float f = (float) (iA08 * (doubleValue / 100.0d));
                                                            if (!AbstractC18130li.A0V(strA0t4, "#", false)) {
                                                                strA0t4 = AbstractC10760Rg.A0N(strA0t4, '#');
                                                            }
                                                            try {
                                                                color = Color.parseColor(strA0t4);
                                                            } catch (IllegalArgumentException unused4) {
                                                                color = -1;
                                                            }
                                                            TextPaint textPaint = new TextPaint(3);
                                                            textPaint.setColor(color);
                                                            textPaint.setTextSize(f);
                                                            if (typefaceA00 == null) {
                                                                typefaceA00 = C43911wQ.A00(dhx.A01, null, C0RG.A00, C0RG.A0C);
                                                            }
                                                            textPaint.setTypeface(typefaceA00);
                                                            int textSize = (int) textPaint.getTextSize();
                                                            int i28 = (int) (iA06 * (doubleValue2 / 100.0d));
                                                            if (i28 <= 0) {
                                                                throw AnonymousClass001.A0P("Check failed.");
                                                            }
                                                            if (textSize <= 0) {
                                                                throw AnonymousClass001.A0P("Check failed.");
                                                            }
                                                            C2D2 c2d2A03 = ((C4KU) C273418w.A0D(dhx.A07)).A03(i28, textSize);
                                                            try {
                                                                AbstractC22353AkE.A0D(c2d2A03).setHasAlpha(true);
                                                                Canvas canvasA0D = AbstractC22360AkL.A0D(c2d2A03);
                                                                float fMeasureText = textPaint.measureText(strA03);
                                                                int iOrdinal = enumC25970CLq.ordinal();
                                                                int i29 = 0;
                                                                if (iOrdinal != 2) {
                                                                    if (iOrdinal == 1) {
                                                                        width = (canvasA0D.getWidth() - fMeasureText) / 2.0f;
                                                                    } else if (iOrdinal == 3) {
                                                                        width = canvasA0D.getWidth() - fMeasureText;
                                                                    }
                                                                    i29 = (int) width;
                                                                }
                                                                canvasA0D.drawText(strA03, i29, canvasA0D.getHeight(), textPaint);
                                                                FileOutputStream fileOutputStream = new FileOutputStream(c09370KjA01);
                                                                try {
                                                                    AbstractC22353AkE.A0D(c2d2A03).compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                                                                    fileOutputStream.close();
                                                                    c2d2A03.close();
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    fileOutputStream.close();
                                                                    c2d2A03.close();
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                            }
                                                        }
                                                        hashSet.remove(c09370KjA01.getPath());
                                                    } catch (Throwable th3) {
                                                        throw th3;
                                                    }
                                                } catch (Throwable th4) {
                                                    hashSet.remove(c09370KjA01.getPath());
                                                    throw th4;
                                                }
                                            } catch (IOException e2) {
                                                C18960nH.A0H(DHX.__redex_internal_original_name, "i/o exception while generating frame asset", e2);
                                                throw e2;
                                            }
                                        }
                                    }
                                    c09370KjA01.setLastModified(System.currentTimeMillis());
                                }
                            }
                        }
                    }
                }
                return null;
            case 26:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA005);
                if (AbstractC42831uN.A05((C4D0) this.A02)) {
                    ((Function1) this.A01).invoke(this.A04);
                    ((C32723Fa8) this.A03).A03 = null;
                }
                return C0Es.A00;
            case 27:
                C0AY c0ay11 = C0AY.A02;
                int i30 = this.A00;
                if (i30 == 0) {
                    C0AX.A01(objA005);
                    c4d0 = (C4D0) this.A01;
                    C23331B4a c23331B4a = (C23331B4a) this.A03;
                    activity = c23331B4a.getActivity();
                    FbUserSession fbUserSession10 = c23331B4a.A00;
                    str2 = "fbUserSession";
                    if (fbUserSession10 != null) {
                        EB7 eb7 = (EB7) C1C7.A02(null, fbUserSession10, 65623);
                        FbUserSession fbUserSession11 = ((C23331B4a) this.A03).A00;
                        if (fbUserSession11 != null) {
                            Note note = (Note) this.A04;
                            this.A01 = c4d0;
                            this.A02 = activity;
                            this.A00 = 1;
                            objA005 = eb7.ANc(fbUserSession11, note, this);
                            if (objA005 == c0ay11) {
                                return c0ay11;
                            }
                        }
                    }
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                if (i30 != 1) {
                    throw AnonymousClass001.A0N();
                }
                activity = this.A02;
                c4d0 = (C4D0) this.A01;
                C0AX.A01(objA005);
                if (objA005 instanceof C32308FAk) {
                    AbstractC42681u7.A02(null, AbstractC43031uk.A00(), new C22416AlG(activity, this.A03, null, 6), c4d0, 2);
                } else {
                    if (!(objA005 instanceof C32309FAl)) {
                        throw C18N.A16();
                    }
                    AbstractC42681u7.A02(null, AbstractC43031uk.A00(), new C22416AlG(activity, objA005, null, 7), c4d0, 2);
                }
                return C0Es.A00;
            case 28:
                C0AY c0ay12 = C0AY.A02;
                int i31 = this.A00;
                try {
                    if (i31 == 0) {
                        C0AX.A01(objA005);
                        NoteSuggestedRepliesFetcher noteSuggestedRepliesFetcher = (NoteSuggestedRepliesFetcher) AbstractC165617oR.A0o(this.A04);
                        Context contextA00 = AbstractC480329m.A00((InterfaceC881248q) this.A02);
                        long j4 = ((C24745Bkk) this.A03).A03.A05;
                        this.A00 = 1;
                        objA005 = noteSuggestedRepliesFetcher.A01(contextA00, this, j4);
                        if (objA005 == c0ay12) {
                            return c0ay12;
                        }
                    } else {
                        if (i31 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA005);
                    }
                    List list6 = (List) objA005;
                    AbstractC22352AkD.A1U(this.A01, list6);
                    if (list6.isEmpty()) {
                        ((C24745Bkk) this.A03).A06.invoke();
                    }
                } catch (Exception unused5) {
                    ((C2JG) this.A01).A03(C17700kr.A00);
                    ((C24745Bkk) this.A03).A06.invoke();
                }
                return C0Es.A00;
            case 29:
                C0AY c0ay13 = C0AY.A02;
                int i32 = this.A00;
                try {
                    if (i32 == 0) {
                        C0AX.A01(objA005);
                        NNN nnn = (NNN) this.A03;
                        FbUserSession fbUserSession12 = (FbUserSession) this.A01;
                        C49364Nmo c49364Nmo = (C49364Nmo) this.A02;
                        this.A00 = 1;
                        if (NNN.A00(fbUserSession12, c49364Nmo, nnn, this) == c0ay13) {
                            return c0ay13;
                        }
                    } else {
                        if (i32 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA005);
                    }
                } catch (Exception unused6) {
                }
                return C0Es.A00;
            case 30:
                objA004 = C0AY.A02;
                int i33 = this.A00;
                if (i33 != 0) {
                    if (i33 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA005);
                    return obj;
                }
                C0AX.A01(objA005);
                C40818JTt c40818JTt = (C40818JTt) this.A03;
                List list7 = (List) this.A04;
                this.A01 = c40818JTt;
                this.A02 = list7;
                this.A00 = 1;
                C42811uK c42811uKA0w2 = AbstractC22360AkL.A0w(this);
                long j5 = C40818JTt.A06;
                C114305Yu c114305Yu = (C114305Yu) C273418w.A0D(c40818JTt.A02);
                ArrayList arrayListA1R = AnonymousClass177.A1R(list7);
                Iterator it5 = list7.iterator();
                while (it5.hasNext()) {
                    arrayListA1R.add(C18N.A0a(AnonymousClass001.A0h(it5)));
                }
                c114305Yu.A00(C18N.A0d(arrayListA1R)).A01(new DM7(c42811uKA0w2, 2));
                objA003 = c42811uKA0w2.A0F();
                if (objA003 == objA004) {
                }
                break;
            case 31:
                objA004 = C0AY.A02;
                int i34 = this.A00;
                if (i34 != 0) {
                    if (i34 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA005);
                    return obj;
                }
                C0AX.A01(objA005);
                GattReader2 gattReader2 = (GattReader2) this.A03;
                BluetoothGatt bluetoothGatt2 = (BluetoothGatt) this.A01;
                UUID uuid = (UUID) this.A02;
                UUID uuid2 = (UUID) this.A04;
                this.A00 = 1;
                objA003 = gattReader2.A04(bluetoothGatt2, uuid, uuid2, this);
                if (objA003 == objA004) {
                }
                break;
            case 32:
                c0ay = C0AY.A02;
                int i35 = this.A00;
                if (i35 != 0) {
                    if (i35 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA005);
                    return C0Es.A00;
                }
                C0AX.A01(objA005);
                InterfaceC17500kW interfaceC17500kW = (InterfaceC17500kW) ((CXW) this.A04).A05.getValue();
                C28965Djj c28965Djj = new C28965Djj(11, this.A02, this.A03, this.A01);
                this.A00 = 1;
                objA00 = interfaceC17500kW.collect(c28965Djj, this);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA005);
                JGU jgu2 = (JGU) this.A02;
                ((C03G) this.A01).element = jgu2;
                if ((jgu2 instanceof C25860CHg) && jgu2 != null) {
                    C0BN c0bn2 = (C0BN) this.A04;
                    if (!c0bn2.element) {
                        c0bn2.element = true;
                        ((DAw) this.A03).A04.A01(((BTO) ((C25860CHg) jgu2).A00).A02);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C0AY c0ay14 = C0AY.A02;
                int i36 = this.A00;
                if (i36 == 0) {
                    C0AX.A01(objA005);
                    NOC noc = ((MDCoreAuthoritativeStoreV1Impl) this.A03).A02;
                    C46071LpY c46071LpY = (C46071LpY) this.A04;
                    C46115Lqi[] c46115LqiArr = {new C46115Lqi(c46071LpY.A00, c46071LpY.A03, c46071LpY.A01, c46071LpY.A05, c46071LpY.A02)};
                    this.A00 = 1;
                    if (noc.A04(this, c46115LqiArr) == c0ay14) {
                        return c0ay14;
                    }
                } else {
                    if (i36 != 1) {
                        if (i36 == 2) {
                            C0AX.A01(objA005);
                            it = ((C46071LpY) this.A04).A04.iterator();
                            if (it.hasNext()) {
                            }
                            return C0Es.A00;
                        }
                        if (i36 != 3) {
                            throw AnonymousClass001.A0N();
                        }
                        it = (Iterator) this.A02;
                        C0AX.A01(objA005);
                        if (it.hasNext()) {
                            it.next();
                            throw AnonymousClass001.A0R("getMessageId");
                        }
                        return C0Es.A00;
                    }
                    C0AX.A01(objA005);
                }
                NOC noc2 = ((MDCoreAuthoritativeStoreV1Impl) this.A03).A02;
                C23944BRv[] c23944BRvArr = {new C23944BRv(((C46071LpY) this.A04).A03, null, 3, false)};
                this.A00 = 2;
                if (DBUtil__DBUtil_androidKt.A01(noc2.A0B, this, new C50239OHz(c23944BRvArr, noc2, 24), false, true) == c0ay14) {
                    return c0ay14;
                }
                it = ((C46071LpY) this.A04).A04.iterator();
                if (it.hasNext()) {
                }
                return C0Es.A00;
            case 36:
                C0AY c0ay15 = C0AY.A02;
                Object obj8 = this.A00;
                try {
                    if (obj8 == 0) {
                        C0AX.A01(objA005);
                        Object obj9 = this.A02;
                        Function1 function1 = (Function1) this.A04;
                        this.A02 = obj9;
                        this.A00 = 1;
                        objA005 = function1.invoke(this);
                        obj8 = obj9;
                        if (objA005 == c0ay15) {
                            return c0ay15;
                        }
                    } else {
                        if (obj8 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        Object obj10 = this.A02;
                        C0AX.A01(objA005);
                        obj8 = obj10;
                    }
                    objA0F = (CQA) objA005;
                    if (C24750yX.areEqual(((C27511CwS) this.A03).A01.get(this.A01), obj8)) {
                        ((C27511CwS) this.A03).A01.remove(this.A01);
                        return objA0F;
                    }
                } finally {
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C0AY c0ay16 = C0AY.A02;
                int i37 = this.A00;
                if (i37 == 0) {
                    C0AX.A01(objA005);
                    C4D0 c4d05 = (C4D0) this.A02;
                    C27511CwS c27511CwS = (C27511CwS) this.A03;
                    ConcurrentHashMap concurrentHashMap = c27511CwS.A01;
                    Object obj11 = this.A01;
                    Object obj12 = this.A04;
                    Object objPutIfAbsent = concurrentHashMap.get(obj11);
                    if (objPutIfAbsent == null) {
                        C122715q4 c122715q4A012 = AbstractC42681u7.A01(C0RG.A01, C0AR.A00, new C29049DmB(obj11, (InterfaceC09350Kg) null, c27511CwS, obj12, 36), c4d05);
                        objPutIfAbsent = concurrentHashMap.putIfAbsent(obj11, c122715q4A012);
                        if (objPutIfAbsent == null) {
                            objPutIfAbsent = c122715q4A012;
                        }
                    }
                    this.A00 = 1;
                    objA005 = ((C4BV) objPutIfAbsent).AAi(this);
                    if (objA005 == c0ay16) {
                        return c0ay16;
                    }
                } else {
                    if (i37 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA005);
                }
                C24750yX.A0K(objA005, "null cannot be cast to non-null type com.meta.metaai.common.mvvm.SingleFlightResult<T of com.meta.metaai.common.mvvm.SingleFlightImpl.handleJoin>");
                return objA005;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c0ay3 = C0AY.A02;
                int i38 = this.A00;
                i3 = 1;
                if (i38 == 0) {
                    C0AX.A01(objA005);
                    if (((IRA) this.A03).A03 == C0RG.A00) {
                        break;
                    }
                    return C0Es.A00;
                }
                if (i38 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA005);
                C120855mo c120855mo = (C120855mo) this.A01;
                List list8 = (List) this.A02;
                C24750yX.A0G(list8, 0);
                c120855mo.A02(C0RG.A00, AnonymousClass001.A05(list8), 0);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c0ay3 = C0AY.A02;
                int i39 = this.A00;
                i3 = 1;
                if (i39 == 0) {
                    C0AX.A01(objA005);
                    if (((IRN) this.A03).A03 == C0RG.A00) {
                        break;
                    }
                    return C0Es.A00;
                }
                if (i39 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA005);
                C120855mo c120855mo2 = (C120855mo) this.A01;
                List list82 = (List) this.A02;
                C24750yX.A0G(list82, 0);
                c120855mo2.A02(C0RG.A00, AnonymousClass001.A05(list82), 0);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c0ay2 = C0AY.A02;
                int i40 = this.A00;
                if (i40 == 0) {
                    C0AX.A01(objA005);
                    jgu = (JGU) this.A03;
                    if (jgu instanceof C25860CHg) {
                        InterfaceC89424Fb interfaceC89424Fb = (InterfaceC89424Fb) this.A04;
                        this.A03 = jgu;
                        this.A00 = 1;
                        if (interfaceC89424Fb.Cuo(jgu, this) == c0ay2) {
                            return c0ay2;
                        }
                        Object obj13 = (L43) JGU.A01(jgu);
                        if (obj13 != null) {
                            c0bn = (C0BN) this.A02;
                            if (imagineVideoGenerationA00 != null) {
                                z = true;
                                c0bn.element = z;
                            }
                        }
                        return C0Es.A00;
                    }
                    if (!(jgu instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    InterfaceC89424Fb interfaceC89424Fb2 = (InterfaceC89424Fb) this.A04;
                    this.A00 = 2;
                    if (interfaceC89424Fb2.Cuo(jgu, this) == c0ay2) {
                        return c0ay2;
                    }
                    ((C0BN) this.A02).element = true;
                    z = true;
                } else {
                    if (i40 == 1) {
                        jgu = (JGU) this.A03;
                        C0AX.A01(objA005);
                        Object obj132 = (L43) JGU.A01(jgu);
                        imagineVideoGenerationA00 = (obj132 != null || (obj2 = (L42) ((HT4) obj132).A0L(112202875, IC6.class, -42410940)) == null || (l41 = (L41) AbstractC165607oQ.A0H((HT4) obj2, IC5.class, -1166442541, -1518090178)) == null) ? null : AbstractC41139Jco.A00(l41, null, null);
                        c0bn = (C0BN) this.A02;
                        if (imagineVideoGenerationA00 != null || (num2 = imagineVideoGenerationA00.A02) == C0RG.A00 || num2 == C0RG.A0C) {
                            z = true;
                            c0bn.element = z;
                        } else {
                            z = false;
                            if (num2 == C0RG.A01) {
                            }
                            c0bn.element = z;
                        }
                        return C0Es.A00;
                    }
                    if (i40 != 2) {
                        if (i40 != 3) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA005);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA005);
                    ((C0BN) this.A02).element = true;
                    z = true;
                }
                if (!z) {
                    ((C0CN) this.A01).element++;
                    this.A03 = null;
                    this.A00 = 3;
                    objA01 = AbstractC43451vZ.A01(this, 10000L);
                    if (objA01 == c0ay2) {
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C0AY c0ay17 = C0AY.A02;
                int i41 = this.A00;
                if (i41 == 0) {
                    C0AX.A01(objA005);
                    C0WF c0wf = ((InterfaceC44804L6j) this.A03).Aoc().A07;
                    C28961Dje c28961Dje2 = new C28961Dje(4, this.A01, this.A02, this.A03, this.A04);
                    this.A00 = 1;
                    if (c0wf.collect(c28961Dje2, this) == c0ay17) {
                        return c0ay17;
                    }
                } else {
                    if (i41 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA005);
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C0AY c0ay18 = C0AY.A02;
                int i42 = this.A00;
                if (i42 == 0) {
                    C0AX.A01(objA005);
                    C40945JZa c40945JZa = ((HT5) ((TaskViewModel) this.A03).A06.getValue()).A01;
                    if (c40945JZa != null) {
                        taskViewModel = (TaskViewModel) this.A03;
                        function0 = (Function0) this.A04;
                        C0WC c0wc3 = taskViewModel.A05;
                        while (!c0wc3.AH4(c0wc3.getValue(), new KPN(2132026775))) {
                        }
                        TaskRepository taskRepository = taskViewModel.A03;
                        this.A01 = taskViewModel;
                        this.A02 = function0;
                        this.A00 = 1;
                        objA005 = taskRepository.A05(c40945JZa, this);
                        if (objA005 == c0ay18) {
                            return c0ay18;
                        }
                    }
                    return C0Es.A00;
                }
                if (i42 != 1) {
                    throw AnonymousClass001.A0N();
                }
                function0 = (Function0) this.A02;
                taskViewModel = (TaskViewModel) this.A01;
                C0AX.A01(objA005);
                C03R c03r4 = (C03R) objA005;
                boolean zA1U = AnonymousClass001.A1U(c03r4.first);
                C0WC c0wc4 = taskViewModel.A05;
                if (zA1U) {
                    while (!c0wc4.AH4(c0wc4.getValue(), KPO.A00)) {
                    }
                    C0WC c0wc5 = taskViewModel.A06;
                    if (((HT5) c0wc5.getValue()).A02 instanceof C39678It6) {
                        J1E j1e = ((HT5) c0wc5.getValue()).A02;
                        C24750yX.A0K(j1e, "null cannot be cast to non-null type com.meta.metaai.task.core.viewmodel.FDDTaskConfirmationState.Active");
                        C40945JZa c40945JZaBI3 = ((C39678It6) j1e).A00.BI3();
                        C24750yX.A0G(c40945JZaBI3, 1);
                        C28560Dco c28560Dco = new C28560Dco();
                        c28560Dco.A00 = c40945JZaBI3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        do {
                            value = c0wc5.getValue();
                            ht5 = (HT5) c0wc5.getValue();
                            c39678It6 = new C39678It6();
                            c39678It6.A00 = c28560Dco;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } while (!c0wc5.AH4(value, HT5.A01(null, c39678It6, null, null, null, ht5, null, null, 509)));
                        function0.invoke();
                        while (!c0wc4.AH4(c0wc4.getValue(), C28561Dcp.A00)) {
                        }
                    }
                } else {
                    while (!c0wc4.AH4(c0wc4.getValue(), KPO.A00)) {
                    }
                    while (!c0wc4.AH4(c0wc4.getValue(), new KPM(new C41972Jsm(C0RG.A15, (String) c03r4.second, C29660DwF.A00, C29661DwG.A00)))) {
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA005);
                return AbstractC22356AkH.A11(new C43336Kdd(this.A04, this.A03, this.A01, (InterfaceC09350Kg) null, 29), (C4D0) this.A02);
            case 44:
                C0AY c0ay19 = C0AY.A02;
                int i43 = this.A00;
                if (i43 == 0) {
                    C0AX.A01(objA005);
                    Object obj14 = this.A02;
                    C39705ItX.A00.mo0d(((LinkConnectionJob) this.A03).A0E, "Starting connection job");
                    C08Q c08q = ((LinkConnectionJob) this.A03).A0J;
                    Object obj15 = this.A01;
                    Object obj16 = this.A04;
                    this.A00 = 1;
                    objA005 = c08q.invoke(obj14, obj15, obj16, this);
                    if (objA005 == c0ay19) {
                        return c0ay19;
                    }
                } else {
                    if (i43 != 1) {
                        if (i43 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA005);
                        C39705ItX.A00.mo0d(((LinkConnectionJob) this.A03).A0E, "Connection job finished");
                        return C0Es.A00;
                    }
                    C0AX.A01(objA005);
                }
                C43261Kbq c43261Kbq = new C43261Kbq(this.A03, 43);
                this.A00 = 2;
                if (((InterfaceC17500kW) objA005).collect(c43261Kbq, this) == c0ay19) {
                    return c0ay19;
                }
                C39705ItX.A00.mo0d(((LinkConnectionJob) this.A03).A0E, "Connection job finished");
                return C0Es.A00;
            case 45:
                objA0F = C0AY.A02;
                int i44 = this.A00;
                if (i44 == 0) {
                    C0AX.A01(objA005);
                    bluetoothGatt = (BluetoothGatt) this.A02;
                    this.A02 = bluetoothGatt;
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, 100L) == objA0F) {
                        return objA0F;
                    }
                } else {
                    if (i44 != 1) {
                        if (i44 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA005);
                        return obj;
                    }
                    bluetoothGatt = (BluetoothGatt) this.A02;
                    C0AX.A01(objA005);
                }
                GattHandler gattHandler = (GattHandler) this.A03;
                Object obj17 = this.A01;
                Object obj18 = this.A04;
                this.A02 = null;
                this.A00 = 2;
                C39705ItX c39705ItX = C39705ItX.A00;
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("LOW: [session=");
                sbA0k2.append(obj17);
                c39705ItX.mo0d("GattHandler", AnonymousClass001.A0e("] Discovering services", sbA0k2));
                objA004 = GattHandler.A00(bluetoothGatt, gattHandler, this, new C43309Kct(obj18, bluetoothGatt, obj17, null, 4));
                if (objA004 != objA0F) {
                }
                break;
            case 46:
                objA004 = C0AY.A02;
                int i45 = this.A00;
                if (i45 != 0) {
                    if (i45 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA005);
                    return obj;
                }
                C0AX.A01(objA005);
                BluetoothGatt bluetoothGatt3 = (BluetoothGatt) this.A02;
                GattHandler gattHandler2 = (GattHandler) this.A03;
                Object obj19 = this.A01;
                Object obj20 = this.A04;
                this.A00 = 1;
                C39705ItX c39705ItX2 = C39705ItX.A00;
                StringBuilder sbA0k3 = AnonymousClass001.A0k();
                sbA0k3.append("LOW: [session=");
                sbA0k3.append(obj19);
                c39705ItX2.mo0d("GattHandler", AnonymousClass001.A0e("] Requesting to read PSM characteristic", sbA0k3));
                objA003 = GattHandler.A00(bluetoothGatt3, gattHandler2, this, new C43309Kct(obj20, bluetoothGatt3, obj19, null, 5));
                if (objA003 == objA004) {
                }
                break;
            case 47:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA005);
                Object obj21 = this.A02;
                if (C24750yX.areEqual(obj21, CFb.A00)) {
                    str = "The gatt characteristic was not found on the Meta SVC UUID, this is likely a device\nbug";
                    num = C0RG.A01;
                    i = 1028;
                } else if (C24750yX.areEqual(obj21, CFc.A00)) {
                    str = "We received a response for a different gatt characteristic to the expected one.\n                This is likely due to a threading bug in ACDC or CoreKit";
                    num = C0RG.A01;
                    i = 1030;
                } else if (C24750yX.areEqual(obj21, CFe.A00)) {
                    str = "We received a disconnection from GATT while waiting for a response";
                    num = C0RG.A0C;
                    i = 1031;
                } else if (obj21 instanceof CFa) {
                    str = "We received an error response from the device in response to a GATT request";
                    num = C0RG.A01;
                    i = 1032;
                } else if (C24750yX.areEqual(obj21, CFg.A00)) {
                    str = "Creating a gatt socket returned null from the OS. This is likely an android OS bug.";
                    num = C0RG.A01;
                    i = 1057;
                } else if (C24750yX.areEqual(obj21, CFh.A00)) {
                    str = "We received a null response from GattInterface, this is likely a bug in ACDC";
                    num = C0RG.A01;
                    i = 1033;
                } else if (C24750yX.areEqual(obj21, CFl.A00)) {
                    str = "The META GATT service is not found on device, this could signal a device bug or the\n                 phone's gatt cache getting into an invalid state. Unpair, repair and reboot both\n                 phone and device resolve";
                    num = C0RG.A01;
                    i = 1029;
                } else if (C24750yX.areEqual(obj21, CFm.A00)) {
                    str = "The phone rejected the gatt request, this could mean this phone is incompatible.";
                    num = C0RG.A01;
                    i = 1034;
                } else if (C24750yX.areEqual(obj21, CFn.A00)) {
                    str = "The phone is unable to execute the required gatt operation, this phone is not\n                compatible with ACDC.";
                    num = C0RG.A01;
                    i = 1035;
                } else if (C24750yX.areEqual(obj21, CFi.A00)) {
                    str = "Not able to resolve PSM from the characteristic value, this is likely an issue with the characteristic sent from the device";
                    num = C0RG.A01;
                    i = 1038;
                } else if (C24750yX.areEqual(obj21, CFd.A00)) {
                    str = "Unable to connect due to gatt operation timeout after 2000 milliseconds";
                    num = C0RG.A0C;
                    i = 1036;
                } else if (C24750yX.areEqual(obj21, CFk.A00)) {
                    str = "Gatt was connected, but discovering services timed out after 2000 milliseconds";
                    num = C0RG.A01;
                    i = 1048;
                } else if (C24750yX.areEqual(obj21, CFf.A00)) {
                    str = "Gatt was connected and services were discovered,\n              but MTU negotation timed out after 2000 milliseconds";
                    num = C0RG.A01;
                    i = 1049;
                } else {
                    if (!C24750yX.areEqual(obj21, CFj.A00)) {
                        throw C18N.A16();
                    }
                    str = "Gatt was connected, services were discovered and MTU was negotiated,\n              but reading the characteristic timed out after 2000 milliseconds";
                    num = C0RG.A01;
                    i = 1050;
                }
                BT8 bt8 = new BT8(num, str, i);
                C39705ItX c39705ItX3 = C39705ItX.A00;
                StringBuilder sbA0k4 = AnonymousClass001.A0k();
                sbA0k4.append("LOW: [session=");
                sbA0k4.append(this.A01);
                sbA0k4.append("] failed GATT operation due to: ");
                c39705ItX3.mo1e("GattHandler", AnonymousClass001.A0e(bt8.A02, sbA0k4));
                BluetoothGatt bluetoothGatt4 = (BluetoothGatt) ((C03G) this.A04).element;
                if (bluetoothGatt4 != null) {
                    bluetoothGatt4.close();
                }
                return AbstractC42006Jte.A01(bt8);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA005);
                C51251OoY c51251OoY = (C51251OoY) this.A03;
                C51251OoY.A06(c51251OoY, new C59818TyA(5, this.A04, this.A01, c51251OoY, this.A02));
                return C0Es.A00;
            case 49:
                c0ay = C0AY.A02;
                int i46 = this.A00;
                if (i46 != 0) {
                    if (i46 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA005);
                    return C0Es.A00;
                }
                C0AX.A01(objA005);
                C4D0 c4d06 = (C4D0) this.A03;
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                C42651u4 c42651u4 = ((C42651u4) AbstractC42631u1.A00).A01;
                C29036Dly c29036Dly = new C29036Dly((Lifecycle) this.A02, (Lifecycle.State) this.A01, c4d06, (Function2) this.A04, null);
                this.A00 = 1;
                objA00 = AbstractC42681u7.A00(this, c42651u4, c29036Dly);
                if (objA00 == c0ay) {
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29049DmB(Object obj, Object obj2, Object obj3, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1469$t = i;
        this.A02 = obj;
        this.A01 = obj2;
        this.A04 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29049DmB(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1469$t = i;
        this.A03 = obj;
        this.A04 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29049DmB(Object obj, Object obj2, Object obj3, Object obj4, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1469$t = i;
        this.A04 = obj;
        this.A03 = obj2;
        this.A01 = obj3;
        this.A02 = obj4;
    }
}

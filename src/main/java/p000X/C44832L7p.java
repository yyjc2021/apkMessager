package p000X;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.view.Window;
import android.view.WindowManager;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.foundation.HoverableNode;
import androidx.compose.foundation.gestures.MouseWheelScrollingLogic;
import androidx.compose.foundation.gestures.PressGestureScopeImpl;
import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import androidx.compose.p002ui.platform.AndroidComposeView;
import androidx.lifecycle.BlockRunner;
import androidx.lifecycle.ViewModelKt;
import androidx.room.TriggerBasedInvalidationTracker;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkerWrapper;
import androidx.work.multiprocess.IListenableWorkerImpl;
import androidx.work.multiprocess.IWorkManagerImplCallback;
import androidx.work.multiprocess.RemoteCoroutineWorker;
import androidx.work.multiprocess.RemoteListenableDelegatingWorker;
import androidx.work.multiprocess.parcelable.ParcelableRemoteWorkRequest;
import androidx.work.multiprocess.parcelable.ParcelableResult;
import androidx.work.multiprocess.parcelable.ParcelableWorkerParameters;
import com.bloks.components.bkcomponentsavatareditorautogenmediagallery.MediaRepository$fetchMediaItems$2;
import com.facebook.avatar.autogen.facetracker.AEFaceTrackerManager;
import com.facebook.browser.lite.RecentTabsActivity;
import com.facebook.browser.lite.tabs.viewmodel.RecentTabsDataProvider;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.FbAvatarEditorBaseActivity;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.messenger.plugins.channelhealthapphttpproberplugin.ChannelHealthAppHttpProberPluginPostmailbox;
import com.facebook.smartcapture.facetracker.FaceTrackerModelsProvider;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.L7p */
/* loaded from: classes9.dex */
public final class C44832L7p extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2645$t;
    public int A00;
    public Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C44832L7p(int i, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f2645$t = i;
    }

    public static Object A00(Object obj, C44832L7p c44832L7p) {
        C0AX.A01(obj);
        return c44832L7p.A01;
    }

    public static void A01(Object obj, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C44832L7p(obj, null, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        Object obj2;
        int i2;
        switch (this.f2645$t) {
            case 0:
                obj2 = this.A01;
                i2 = 0;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 1:
                obj2 = this.A01;
                i2 = 1;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 2:
                obj2 = this.A01;
                i2 = 2;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 3:
                obj2 = this.A01;
                i2 = 3;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 4:
                obj2 = this.A01;
                i2 = 4;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 5:
                obj2 = this.A01;
                i2 = 5;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 6:
                obj2 = this.A01;
                i2 = 6;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 7:
                i = 7;
                break;
            case 8:
                obj2 = this.A01;
                i2 = 8;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 9:
                obj2 = this.A01;
                i2 = 9;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 10:
                obj2 = this.A01;
                i2 = 10;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 11:
                obj2 = this.A01;
                i2 = 11;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 12:
                obj2 = this.A01;
                i2 = 12;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 13:
                obj2 = this.A01;
                i2 = 13;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 14:
                obj2 = this.A01;
                i2 = 14;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 15:
                obj2 = this.A01;
                i2 = 15;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 16:
                obj2 = this.A01;
                i2 = 16;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 17:
                obj2 = this.A01;
                i2 = 17;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 18:
                obj2 = this.A01;
                i2 = 18;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 19:
                obj2 = this.A01;
                i2 = 19;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 20:
                obj2 = this.A01;
                i2 = 20;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 21:
                i = 21;
                break;
            case 22:
                obj2 = this.A01;
                i2 = 22;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 23:
                obj2 = this.A01;
                i2 = 23;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 24:
                obj2 = this.A01;
                i2 = 24;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 25:
                obj2 = this.A01;
                i2 = 25;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 26:
                obj2 = this.A01;
                i2 = 26;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 27:
                obj2 = this.A01;
                i2 = 27;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 28:
                obj2 = this.A01;
                i2 = 28;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 29:
                obj2 = this.A01;
                i2 = 29;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 30:
                obj2 = this.A01;
                i2 = 30;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 31:
                obj2 = this.A01;
                i2 = 31;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 32:
                obj2 = this.A01;
                i2 = 32;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj2 = this.A01;
                i2 = 33;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 34:
                obj2 = this.A01;
                i2 = 34;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj2 = this.A01;
                i2 = 35;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 36:
                obj2 = this.A01;
                i2 = 36;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj2 = this.A01;
                i2 = 37;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj2 = this.A01;
                i2 = 38;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj2 = this.A01;
                i2 = 39;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj2 = this.A01;
                i2 = 40;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj2 = this.A01;
                i2 = 41;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj2 = this.A01;
                i2 = 42;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj2 = this.A01;
                i2 = 43;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 44:
                obj2 = this.A01;
                i2 = 44;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 45:
                obj2 = this.A01;
                i2 = 45;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 46:
                obj2 = this.A01;
                i2 = 46;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case 47:
                obj2 = this.A01;
                i2 = 47;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj2 = this.A01;
                i2 = 48;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
            default:
                obj2 = this.A01;
                i2 = 49;
                return new C44832L7p(obj2, interfaceC09350Kg, i2);
        }
        C44832L7p c44832L7p = new C44832L7p(i, interfaceC09350Kg);
        c44832L7p.A01 = obj;
        return c44832L7p;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
        int i = this.f2645$t;
        InterfaceC09350Kg interfaceC09350KgA13 = AbstractC22353AkE.A13(obj2, obj, this);
        if (28 - i != 0) {
            return ((C44832L7p) interfaceC09350KgA13).invokeSuspend(C0Es.A00);
        }
        C0Es c0Es = C0Es.A00;
        ((C44832L7p) interfaceC09350KgA13).invokeSuspend(c0Es);
        return c0Es;
    }

    /* JADX WARN: Code restructure failed: missing block: B:700:0x059a, code lost:
    
        if (r4 == r0) goto L701;
     */
    /* JADX WARN: Removed duplicated region for block: B:429:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:637:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:646:0x0495 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:698:0x0585 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:701:0x059c A[PHI: r0
      0x059c: PHI (r0v47 X.0AY) = (r0v29 X.0AY), (r0v48 X.0AY) binds: [B:700:0x059a, B:697:0x0583] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C0AY c0ay;
        Object objA04;
        C0AY c0ay2;
        Object objCollect;
        Window window;
        WindowManager.LayoutParams attributes;
        float f;
        Activity activity;
        Window window2;
        Window window3;
        AEFaceTrackerManager aEFaceTrackerManager;
        C49176Nib c49176Nib;
        Integer num;
        PressGestureScopeImpl pressGestureScopeImpl;
        C4D0 c4d0;
        C48M c48m;
        Object objA00 = obj;
        switch (this.f2645$t) {
            case 0:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                S77 s77 = (S77) A00(obj, this);
                if (s77.A01 == null) {
                    C58600TYy c58600TYy = new C58600TYy();
                    InterfaceC60160UBq interfaceC60160UBq = s77.A02;
                    if (interfaceC60160UBq != null) {
                        AbstractC42681u7.A02(null, null, new L74(interfaceC60160UBq, c58600TYy, null, 0), s77.A07(), 3);
                    }
                    s77.A01 = c58600TYy;
                }
                return C0Es.A00;
            case 1:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                S77.A01((S77) A00(obj, this));
                return C0Es.A00;
            case 2:
                C0AY c0ay3 = C0AY.A02;
                int i = this.A00;
                if (i == 0) {
                    long jAxQ = ((UAj) AbstractC57405Smj.A00(TRj.A09, (S77) A00(obj, this))).AxQ();
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, jAxQ) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                Function0 function0 = ((S43) this.A01).A02;
                if (function0 != null) {
                    function0.invoke();
                }
                return C0Es.A00;
            case 3:
                c0ay2 = C0AY.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                C0CN c0cn = new C0CN();
                C0CN c0cn2 = new C0CN();
                C0CN c0cn3 = new C0CN();
                C56413S5h c56413S5h = (C56413S5h) this.A01;
                InterfaceC12030Wt interfaceC12030Wt = ((C58601TYz) c56413S5h.A00).A00;
                C28961Dje c28961Dje = new C28961Dje(0, c0cn2, c0cn, c56413S5h, c0cn3);
                this.A00 = 1;
                objCollect = interfaceC12030Wt.collect(c28961Dje, this);
                if (objCollect == c0ay2) {
                    return c0ay2;
                }
                return C0Es.A00;
            case 4:
                c0ay2 = C0AY.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                AbstractC58722TbZ abstractC58722TbZ = (AbstractC58722TbZ) A00(obj, this);
                this.A00 = 1;
                objCollect = AbstractC57417Smv.A00(abstractC58722TbZ, this, null);
                if (objCollect == c0ay2) {
                }
                return C0Es.A00;
            case 5:
                c0ay2 = C0AY.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                HoverableNode hoverableNode = (HoverableNode) A00(obj, this);
                this.A00 = 1;
                objCollect = HoverableNode.A00(hoverableNode, this);
                if (objCollect == c0ay2) {
                }
                return C0Es.A00;
            case 6:
                c0ay2 = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                HoverableNode hoverableNode2 = (HoverableNode) A00(obj, this);
                this.A00 = 1;
                objCollect = HoverableNode.A01(hoverableNode2, this);
                if (objCollect == c0ay2) {
                }
                return C0Es.A00;
            case 7:
                C0AY c0ay4 = C0AY.A02;
                int i6 = this.A00;
                if (i6 == 0) {
                    c4d0 = (C4D0) A00(obj, this);
                } else {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    c4d0 = (C4D0) this.A01;
                    C0AX.A01(obj);
                }
                while (AbstractC42901uW.A04(c4d0.getCoroutineContext())) {
                    C50236OHw c50236OHw = new C50236OHw(1);
                    this.A01 = c4d0;
                    this.A00 = 1;
                    if (CZV.A00(this, c50236OHw) == c0ay4) {
                        return c0ay4;
                    }
                }
                return C0Es.A00;
            case 8:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                InterfaceC43091uq interfaceC43091uq = ((MouseWheelScrollingLogic) A00(obj, this)).A06;
                this.A00 = 1;
                objA04 = AbstractC42831uN.A00(this, new L74((InterfaceC09350Kg) null, interfaceC43091uq, 8));
                return objA04 == c0ay ? objA04 : c0ay;
            case 9:
            case 13:
            case 16:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                pressGestureScopeImpl = (PressGestureScopeImpl) A00(obj, this);
                pressGestureScopeImpl.A01 = true;
                c48m = pressGestureScopeImpl.A00;
                if (c48m.BYt()) {
                    c48m.DGa(null);
                }
                return C0Es.A00;
            case 10:
            case 12:
            case 14:
            case 15:
            case 18:
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                pressGestureScopeImpl = (PressGestureScopeImpl) A00(obj, this);
                pressGestureScopeImpl.A02 = true;
                c48m = pressGestureScopeImpl.A00;
                if (c48m.BYt()) {
                }
                return C0Es.A00;
            case 11:
            case 17:
                c0ay2 = C0AY.A02;
                int i8 = this.A00;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                PressGestureScopeImpl pressGestureScopeImpl2 = (PressGestureScopeImpl) A00(obj, this);
                this.A00 = 1;
                objCollect = pressGestureScopeImpl2.A00(this);
                if (objCollect == c0ay2) {
                }
                return C0Es.A00;
            case 19:
                c0ay2 = C0AY.A02;
                int i9 = this.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C58620TZt c58620TZt = ((TBW) A00(obj, this)).A00;
                Float f2 = new Float(0.0f);
                TYP typ = new TYP(new Float(0.5f), 1.0f, 400.0f);
                this.A00 = 1;
                objCollect = SuspendAnimationKt.A01(new TYE(typ, c58620TZt.A02, c58620TZt.A04, c58620TZt.getValue(), f2), c58620TZt, this, new C50236OHw(0), c58620TZt.A01);
                if (objCollect != c0ay2) {
                    objCollect = C0Es.A00;
                }
                if (objCollect == c0ay2) {
                }
                return C0Es.A00;
            case 20:
                c0ay2 = C0AY.A02;
                int i10 = this.A00;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Sep sep = (Sep) A00(obj, this);
                this.A00 = 1;
                objCollect = ((C58601TYz) sep.A00).A00.collect(new C59878TzA(new C56376S3v(16), sep, 0), this);
                if (objCollect != c0ay2) {
                }
                if (objCollect == c0ay2) {
                }
                return C0Es.A00;
            case 21:
                if (this.A00 == 0) {
                    return Boolean.valueOf(C18O.A1W(A00(obj, this), SUM.A06));
                }
                throw AnonymousClass001.A0N();
            case 22:
                c0ay2 = C0AY.A02;
                if (this.A00 == 0) {
                    S6O s6o = (S6O) A00(obj, this);
                    PointerInputEventHandler pointerInputEventHandler = s6o.A02;
                    this.A00 = 2;
                    objCollect = pointerInputEventHandler.invoke(s6o, this);
                    if (objCollect == c0ay2) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 23:
                c0ay2 = C0AY.A02;
                int i11 = this.A00;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                AndroidComposeView androidComposeView = ((C58603TZb) A00(obj, this)).A01;
                this.A00 = 1;
                objCollect = androidComposeView.A0o.A0b(this);
                if (objCollect != c0ay2) {
                }
                if (objCollect == c0ay2) {
                }
                return C0Es.A00;
            case 24:
                c0ay2 = C0AY.A02;
                int i12 = this.A00;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                AndroidComposeView androidComposeView2 = ((C58603TZb) A00(obj, this)).A01;
                this.A00 = 1;
                objCollect = androidComposeView2.A04.A08(this);
                if (objCollect != c0ay2) {
                }
                if (objCollect == c0ay2) {
                }
                return C0Es.A00;
            case 25:
                C0AY c0ay5 = C0AY.A02;
                int i13 = this.A00;
                if (i13 == 0) {
                    C0AX.A01(obj);
                    long j = ((BlockRunner) this.A01).timeoutInMs;
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, j) == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                BlockRunner blockRunner = (BlockRunner) this.A01;
                if (!blockRunner.liveData.hasActiveObservers()) {
                    InterfaceC880948m interfaceC880948m = blockRunner.runningJob;
                    if (interfaceC880948m != null) {
                        interfaceC880948m.ADv(null);
                    }
                    ((BlockRunner) this.A01).runningJob = null;
                }
                return C0Es.A00;
            case 26:
                c0ay2 = C0AY.A02;
                int i14 = this.A00;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                TriggerBasedInvalidationTracker triggerBasedInvalidationTracker = ((C102364qE) A00(obj, this)).A03;
                this.A00 = 1;
                objCollect = triggerBasedInvalidationTracker.A05(this);
                if (objCollect == c0ay2) {
                }
                return C0Es.A00;
            case 27:
                c0ay = C0AY.A02;
                int i15 = this.A00;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C4BV c4bv = (C4BV) A00(obj, this);
                this.A00 = 1;
                objA04 = c4bv.AAi(this);
                if (objA04 == c0ay) {
                }
                break;
            case 28:
                int i16 = this.A00;
                if (i16 == 0) {
                    C0AX.A01(obj);
                    this.A00 = 1;
                    throw AnonymousClass001.A0P("Not implemented");
                }
                if (i16 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return obj;
            case 29:
                c0ay = C0AY.A02;
                int i17 = this.A00;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                CoroutineWorker coroutineWorker = (CoroutineWorker) A00(obj, this);
                this.A00 = 1;
                objA04 = coroutineWorker.A00();
                if (objA04 == c0ay) {
                }
                break;
            case 30:
                c0ay = C0AY.A02;
                int i18 = this.A00;
                if (i18 != 0) {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                WorkerWrapper workerWrapper = (WorkerWrapper) this.A01;
                this.A00 = 1;
                objA04 = WorkerWrapper.A00(workerWrapper, this);
                if (objA04 == c0ay) {
                }
                break;
            case 31:
                c0ay = C0AY.A02;
                int i19 = this.A00;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                RemoteCoroutineWorker remoteCoroutineWorker = (RemoteCoroutineWorker) A00(obj, this);
                this.A00 = 1;
                objA04 = remoteCoroutineWorker.A00(this);
                if (objA04 == c0ay) {
                }
                break;
            case 32:
                C0AY c0ay6 = C0AY.A02;
                int i20 = this.A00;
                if (i20 == 0) {
                    String strA01 = ((AbstractC44838L7w) A00(obj, this)).mWorkerParams.A02.A01("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME");
                    String strA012 = ((AbstractC44838L7w) this.A01).mWorkerParams.A02.A01("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME");
                    final String strA013 = ((AbstractC44838L7w) this.A01).mWorkerParams.A02.A01("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME");
                    if (strA01 == null) {
                        throw AnonymousClass001.A0L("Need to specify a package name for the Remote Service.");
                    }
                    if (strA012 == null) {
                        throw AnonymousClass001.A0L("Need to specify a class name for the Remote Service.");
                    }
                    if (strA013 == null) {
                        throw AnonymousClass001.A0L("Need to specify a class name for the RemoteListenableWorker to delegate to.");
                    }
                    ((RemoteListenableDelegatingWorker) this.A01).A00 = new ComponentName(strA01, strA012);
                    RemoteListenableDelegatingWorker remoteListenableDelegatingWorker = (RemoteListenableDelegatingWorker) this.A01;
                    N0P n0p = remoteListenableDelegatingWorker.A02;
                    ComponentName componentName = remoteListenableDelegatingWorker.A00;
                    C24750yX.A0F(componentName);
                    final RemoteListenableDelegatingWorker remoteListenableDelegatingWorker2 = (RemoteListenableDelegatingWorker) this.A01;
                    ListenableFuture listenableFutureA00 = n0p.A00(componentName, new InterfaceC50430OSj() { // from class: X.NdV
                        @Override // p000X.InterfaceC50430OSj
                        public final void ASa(IWorkManagerImplCallback iWorkManagerImplCallback, Object obj2) {
                            String str = strA013;
                            WorkerParameters workerParameters = remoteListenableDelegatingWorker2.A01;
                            ParcelableRemoteWorkRequest parcelableRemoteWorkRequest = new ParcelableRemoteWorkRequest();
                            parcelableRemoteWorkRequest.A01 = str;
                            ParcelableWorkerParameters parcelableWorkerParameters = new ParcelableWorkerParameters();
                            parcelableWorkerParameters.A05 = workerParameters.A09;
                            parcelableWorkerParameters.A02 = workerParameters.A02;
                            parcelableWorkerParameters.A04 = workerParameters.A08;
                            parcelableWorkerParameters.A03 = workerParameters.A06;
                            parcelableWorkerParameters.A01 = workerParameters.A01;
                            parcelableWorkerParameters.A00 = workerParameters.A00;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            parcelableRemoteWorkRequest.A00 = parcelableWorkerParameters;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            byte[] bArrA01 = N4E.A01(parcelableRemoteWorkRequest);
                            C24750yX.A0C(bArrA01);
                            ((IListenableWorkerImpl) obj2).DD2(iWorkManagerImplCallback, bArrA01);
                        }
                    });
                    C24750yX.A0C(listenableFutureA00);
                    AbstractC44838L7w abstractC44838L7w = (AbstractC44838L7w) this.A01;
                    this.A00 = 1;
                    objA00 = AbstractC88744Br.A00(abstractC44838L7w, listenableFutureA00, this);
                    if (objA00 == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                Object objA002 = N4E.A00(ParcelableResult.CREATOR, (byte[]) objA00);
                C24750yX.A0C(objA002);
                ParcelableResult parcelableResult = (ParcelableResult) objA002;
                C101804pE.A01();
                N0P n0p2 = ((RemoteListenableDelegatingWorker) this.A01).A02;
                synchronized (n0p2.A02) {
                    NRD nrd = n0p2.A01;
                    if (nrd != null) {
                        n0p2.A00.unbindService(nrd);
                        n0p2.A01 = null;
                    }
                }
                MWH mwh = parcelableResult.A00;
                C24750yX.A0C(mwh);
                return mwh;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c0ay = C0AY.A02;
                int i21 = this.A00;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                Function1 function1 = (Function1) A00(obj, this);
                this.A00 = 1;
                objA04 = function1.invoke(this);
                if (objA04 == c0ay) {
                }
                break;
            case 34:
                C0AY c0ay7 = C0AY.A02;
                int i22 = this.A00;
                if (i22 == 0) {
                    Object obj2 = ((C27564Cxf) A00(obj, this)).A00.get();
                    C24750yX.A0C(obj2);
                    C23221AzF c23221AzF = C23221AzF.A00;
                    this.A00 = 1;
                    objA00 = AbstractC27653CzO.A00(c23221AzF, null, (List) obj2, this);
                    if (objA00 == c0ay7) {
                        return c0ay7;
                    }
                } else {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                Throwable th = (Throwable) objA00;
                if (th == null) {
                    return null;
                }
                throw th;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c0ay2 = C0AY.A02;
                int i23 = this.A00;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                C41004Jab c41004Jab = JK1.A02;
                if (c41004Jab == null) {
                    C24750yX.A0O("mediaRepository");
                    throw C0RU.createAndThrow();
                }
                Context context = (Context) this.A01;
                int i24 = JK1.A00;
                JK1.A00 = i24 + 1;
                int i25 = JK1.A01;
                C43800KlY c43800KlY = C43800KlY.A00;
                boolean z = JK1.A05;
                this.A00 = 1;
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                objCollect = AbstractC42681u7.A00(this, C8RU.A01, new MediaRepository$fetchMediaItems$2(context, c41004Jab, null, c43800KlY, i25, i24, z));
                if (objCollect != c0ay2) {
                }
                if (objCollect == c0ay2) {
                }
                return C0Es.A00;
            case 36:
                c0ay2 = C0AY.A02;
                int i26 = this.A00;
                aEFaceTrackerManager = null;
                try {
                } catch (C77013hp e) {
                    C18960nH.A0H("AEFaceTrackerManager", "Timeout fetching facetracker models", e);
                    c49176Nib = AEFaceTrackerManager.delegate;
                    if (c49176Nib != null) {
                        num = C0RG.A0Y;
                        C24750yX.A0G(num, 0);
                        c49176Nib.A03.A03(num);
                        break;
                    }
                } catch (C46675MLd e2) {
                    C18960nH.A0H("AEFaceTrackerManager", "Failed to fetch facetracker models", e2);
                    c49176Nib = AEFaceTrackerManager.delegate;
                    if (c49176Nib != null) {
                        num = C0RG.A0N;
                        C24750yX.A0G(num, 0);
                        c49176Nib.A03.A03(num);
                    }
                }
                if (i26 != 0) {
                    if (i26 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                AEFaceTrackerManager aEFaceTrackerManager2 = (AEFaceTrackerManager) this.A01;
                this.A00 = 1;
                objCollect = C5U2.A00(this, new C44832L7p(AbstractC42681u7.A01(C0RG.A00, C0AR.A00, new C44832L7p(aEFaceTrackerManager2, null, 38), aEFaceTrackerManager2.coroutineScope), null, 37), ChannelHealthAppHttpProberPluginPostmailbox.PROBE_TIMEOUT_MS);
                if (objCollect != c0ay2) {
                    objCollect = C0Es.A00;
                }
                if (objCollect == c0ay2) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c0ay2 = C0AY.A02;
                int i27 = this.A00;
                if (i27 != 0) {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C4BV c4bv2 = (C4BV) A00(obj, this);
                this.A00 = 1;
                objCollect = c4bv2.AAi(this);
                if (objCollect == c0ay2) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                AEFaceTrackerManager aEFaceTrackerManager3 = (AEFaceTrackerManager) A00(obj, this);
                FaceTrackerModelsProvider faceTrackerModelsProvider = aEFaceTrackerManager3.faceTrackerModelsProvider;
                if (faceTrackerModelsProvider != null) {
                    aEFaceTrackerManager3.paths = faceTrackerModelsProvider.B0u(aEFaceTrackerManager3.context);
                }
                AEFaceTrackerManager aEFaceTrackerManager4 = (AEFaceTrackerManager) this.A01;
                if (aEFaceTrackerManager4.paths != null) {
                    AEFaceTrackerManager.access$createFaceTracker(aEFaceTrackerManager4);
                    return C0Es.A00;
                }
                C49176Nib c49176Nib2 = AEFaceTrackerManager.delegate;
                if (c49176Nib2 != null) {
                    Integer num2 = C0RG.A0N;
                    C24750yX.A0G(num2, 0);
                    c49176Nib2.A03.A03(num2);
                }
                aEFaceTrackerManager = null;
                AEFaceTrackerManager.faceTrackerManager = aEFaceTrackerManager;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c0ay2 = C0AY.A02;
                int i28 = this.A00;
                if (i28 != 0) {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C49176Nib c49176Nib3 = (C49176Nib) A00(obj, this);
                C10670Qw c10670Qw = new C10670Qw(new C10660Qv(null, new L9C(c49176Nib3, 31), c49176Nib3.A06));
                OIA oia = new OIA(this.A01, 2);
                this.A00 = 1;
                objCollect = c10670Qw.collect(oia, this);
                if (objCollect == c0ay2) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                Activity activity2 = (Activity) A00(obj, this);
                if (activity2 == null || (window3 = activity2.getWindow()) == null) {
                    attributes = null;
                } else {
                    attributes = window3.getAttributes();
                    if (attributes != null) {
                        f = -1.0f;
                        attributes.screenBrightness = f;
                    }
                }
                activity = (Activity) this.A01;
                if (activity != null && (window2 = activity.getWindow()) != null) {
                    window2.setAttributes(attributes);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                Activity activity3 = (Activity) A00(obj, this);
                if (activity3 != null && (window = activity3.getWindow()) != null) {
                    attributes = window.getAttributes();
                    if (attributes != null) {
                        f = 1.0f;
                        attributes.screenBrightness = f;
                    }
                }
                activity = (Activity) this.A01;
                if (activity != null) {
                    window2.setAttributes(attributes);
                    break;
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C0AY c0ay8 = C0AY.A02;
                int i29 = this.A00;
                if (i29 != 0) {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                } else {
                    if (((RecentTabsActivity) A00(obj, this)).A01 == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    long jA08 = C18N.A08(AbstractC93744aC.A0L(AbstractC47559MkP.A01), 36602437149202678L);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, jA08) == c0ay8) {
                        return c0ay8;
                    }
                }
                RecentTabsActivity recentTabsActivity = (RecentTabsActivity) this.A01;
                C45045LLn c45045LLn = recentTabsActivity.A02;
                if (c45045LLn != null) {
                    InterfaceC880948m interfaceC880948m2 = c45045LLn.A04;
                    if (interfaceC880948m2 != null) {
                        interfaceC880948m2.ADv(null);
                    }
                    c45045LLn.A04 = AbstractC42681u7.A02(null, null, new L74(c45045LLn, recentTabsActivity, null, 47), ViewModelKt.getViewModelScope(c45045LLn), 3);
                    return C0Es.A00;
                }
                C24750yX.A0O("viewModel");
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C0AY c0ay9 = C0AY.A02;
                int i30 = this.A00;
                if (i30 == 0) {
                    RecentTabsActivity recentTabsActivity2 = (RecentTabsActivity) A00(obj, this);
                    C45045LLn c45045LLn2 = recentTabsActivity2.A02;
                    if (c45045LLn2 != null) {
                        C0WF c0wf = c45045LLn2.A07;
                        OIA oia2 = new OIA(recentTabsActivity2, 3);
                        this.A00 = 1;
                        if (c0wf.collect(oia2, this) == c0ay9) {
                            return c0ay9;
                        }
                    }
                    C24750yX.A0O("viewModel");
                    throw C0RU.createAndThrow();
                }
                if (i30 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                throw new C20440pp();
            case 44:
                C0AY c0ay10 = C0AY.A02;
                int i31 = this.A00;
                if (i31 == 0) {
                    C0AX.A01(obj);
                    C0VW c0vwA00 = AbstractC07270Ab.A00(NPO.A03(C18N.A0g(), null));
                    OIA oia3 = new OIA(this.A01, 4);
                    this.A00 = 1;
                    if (c0vwA00.collect(oia3, this) == c0ay10) {
                        return c0ay10;
                    }
                } else {
                    if (i31 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw new C20440pp();
            case 45:
                C0AY c0ay11 = C0AY.A02;
                int i32 = this.A00;
                if (i32 == 0) {
                    RecentTabsDataProvider recentTabsDataProvider = ((C45045LLn) A00(obj, this)).A01;
                    MFW mfw = recentTabsDataProvider.A02;
                    this.A00 = 1;
                    if (recentTabsDataProvider.A01(mfw, this) == c0ay11) {
                        return c0ay11;
                    }
                } else {
                    if (i32 != 1) {
                        C0AX.A01(obj);
                        throw new C20440pp();
                    }
                    C0AX.A01(obj);
                }
                C45045LLn c45045LLn3 = (C45045LLn) this.A01;
                C0WF c0wf2 = c45045LLn3.A01.A0C;
                OIA oia4 = new OIA(c45045LLn3, 5);
                this.A00 = 2;
                if (c0wf2.collect(oia4, this) == c0ay11) {
                    return c0ay11;
                }
                throw new C20440pp();
            case 46:
                c0ay2 = C0AY.A02;
                int i33 = this.A00;
                if (i33 != 0) {
                    if (i33 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C273418w.A0G(((FbAvatarEditorBaseActivity) A00(obj, this)).A0F);
                this.A00 = 1;
                objCollect = C0Es.A00;
                if (objCollect == c0ay2) {
                }
                return C0Es.A00;
            case 47:
                c0ay = C0AY.A02;
                int i34 = this.A00;
                if (i34 != 0) {
                    if (i34 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                C4AO c4ao = (C4AO) this.A01;
                this.A00 = 1;
                objA04 = C2C2.A00(c4ao, this);
                if (objA04 == c0ay) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c0ay = C0AY.A02;
                int i35 = this.A00;
                if (i35 != 0) {
                    if (i35 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                InterfaceC17500kW interfaceC17500kW = ((AvatarConfigRepository) A00(obj, this)).A06;
                this.A00 = 1;
                objA04 = AbstractC12960b4.A04(this, interfaceC17500kW);
                if (objA04 == c0ay) {
                }
                break;
            case 49:
                c0ay = C0AY.A02;
                int i36 = this.A00;
                if (i36 == 0) {
                    C44832L7p c44832L7p = new C44832L7p(A00(obj, this), null, 48);
                    this.A00 = 1;
                    objA00 = C5U2.A01(this, c44832L7p, 10000L);
                    break;
                } else {
                    if (i36 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                if (objA00 == null) {
                    objA00 = C0AX.A00(new TimeoutException());
                }
                return new C0AW(objA00);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C44832L7p(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2645$t = i;
        this.A01 = obj;
    }
}

package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import androidx.compose.foundation.gestures.PressGestureScopeImpl;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProduceStateScopeImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import androidx.room.coroutines.Pool;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.caa.shared.passkey.PasskeyService;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbavatar.sticker.repository.messaging.artifacto.AvatarStickerArtifactoMediator;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.services.AiBotCreationService;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotPickerFetchSectionService;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotPickerFetchService;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotSearchService;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.Akp */
/* loaded from: classes6.dex */
public final class C22389Akp extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f869$t;
    public int A00;
    public Object A01;
    public Object A02;
    public Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22389Akp(PressGestureScopeImpl pressGestureScopeImpl, C57329SlT c57329SlT, InterfaceC09350Kg interfaceC09350Kg, Function3 function3, int i) {
        super(2, interfaceC09350Kg);
        this.f869$t = i;
        switch (i) {
            case 7:
            case 8:
                this.A02 = function3;
                this.A03 = pressGestureScopeImpl;
                this.A01 = c57329SlT;
                break;
            default:
                this.A01 = function3;
                this.A02 = pressGestureScopeImpl;
                this.A03 = c57329SlT;
                break;
        }
    }

    public static Object A00(Object obj, C22389Akp c22389Akp) {
        C0AY c0ay = C0AY.A02;
        int i = c22389Akp.A00;
        if (i == 0) {
            C0AX.A01(obj);
            C4KY c4ky = (C4KY) c22389Akp.A02;
            NetworkRequest networkRequest = (NetworkRequest) ((C101884pM) c22389Akp.A01).A02.A00;
            if (networkRequest == null) {
                c4ky.AGG(null);
            } else {
                C43772Kku c43772Kku = new C43772Kku(11, AbstractC42681u7.A02(null, null, new L74(c22389Akp.A03, c4ky, null, 35), c4ky, 3), c4ky);
                C56252Rz4 c56252Rz4 = new C56252Rz4(Build.VERSION.SDK_INT >= 30 ? LHV.A02.A04(((C4r9) c22389Akp.A03).A00, networkRequest, c43772Kku) : Ma2.A00(((C4r9) c22389Akp.A03).A00, networkRequest, c43772Kku), 30);
                c22389Akp.A00 = 1;
                if (AbstractC85313yE.A00(c22389Akp, c56252Rz4, c4ky) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }

    public static Object A01(Object obj, C22389Akp c22389Akp) {
        Object objA07;
        C0AY c0ay = C0AY.A02;
        int i = c22389Akp.A00;
        if (i == 0) {
            C0AX.A01(obj);
            String[] strArr = (String[]) c22389Akp.A01;
            objA07 = AbstractC23750vr.A07(Arrays.copyOf(strArr, strArr.length));
            InterfaceC12030Wt interfaceC12030Wt = ((CXd) c22389Akp.A03).A0A;
            c22389Akp.A02 = objA07;
            c22389Akp.A00 = 1;
            if (interfaceC12030Wt.emit(objA07, c22389Akp) == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            objA07 = c22389Akp.A02;
            C0AX.A01(obj);
        }
        C102364qE c102364qE = ((CXd) c22389Akp.A03).A05;
        C24750yX.A0G(objA07, 0);
        ReentrantLock reentrantLock = c102364qE.A06;
        reentrantLock.lock();
        try {
            List listA0m = AbstractC12100Xa.A0m(c102364qE.A05.values());
            reentrantLock.unlock();
            Iterator it = listA0m.iterator();
            while (it.hasNext()) {
                it.next();
            }
            return C0Es.A00;
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0039 A[Catch: all -> 0x004d, TryCatch #0 {all -> 0x004d, blocks: (B:73:0x0030, B:74:0x0033, B:76:0x0039, B:70:0x0023, B:78:0x0047, B:69:0x001f), top: B:86:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0047 A[Catch: all -> 0x004d, TRY_LEAVE, TryCatch #0 {all -> 0x004d, blocks: (B:73:0x0030, B:74:0x0033, B:76:0x0039, B:70:0x0023, B:78:0x0047, B:69:0x001f), top: B:86:0x0006 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x002d -> B:74:0x0033). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A02(Object obj, C22389Akp c22389Akp) {
        C4CZ c4cz;
        C43161ux c43161uxBcq;
        C0AY c0ay = C0AY.A02;
        int i = c22389Akp.A00;
        try {
            if (i == 0) {
                C0AX.A01(obj);
                c4cz = (C4CZ) c22389Akp.A01;
                c43161uxBcq = c4cz.Bcq();
                c22389Akp.A02 = c4cz;
                c22389Akp.A03 = c43161uxBcq;
                c22389Akp.A00 = 1;
                obj = c43161uxBcq.A01(c22389Akp);
                if (obj == c0ay) {
                }
                if (AnonymousClass001.A1U(obj)) {
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                c43161uxBcq = (C43161ux) c22389Akp.A03;
                c4cz = (C4CZ) c22389Akp.A02;
                C0AX.A01(obj);
                if (AnonymousClass001.A1U(obj)) {
                    c43161uxBcq.A00();
                    T8X.A00.set(false);
                    TUt.A05();
                    c22389Akp.A02 = c4cz;
                    c22389Akp.A03 = c43161uxBcq;
                    c22389Akp.A00 = 1;
                    obj = c43161uxBcq.A01(c22389Akp);
                    if (obj == c0ay) {
                        return c0ay;
                    }
                    if (AnonymousClass001.A1U(obj)) {
                        C0Es c0Es = C0Es.A00;
                        AbstractC111445Km.A00(null, c4cz);
                        return c0Es;
                    }
                }
            }
        } finally {
        }
    }

    public static Object A03(Object obj, C22389Akp c22389Akp) throws Throwable {
        Object objA00;
        C0AY c0ay = C0AY.A02;
        int i = c22389Akp.A00;
        if (i == 0) {
            C0AX.A01(obj);
            if (C24750yX.areEqual(c22389Akp.A02, C0AR.A00)) {
                InterfaceC17500kW interfaceC17500kW = (InterfaceC17500kW) c22389Akp.A03;
                C22412AlC c22412AlCA00 = C22412AlC.A00(c22389Akp.A01, 1);
                c22389Akp.A00 = 1;
                objA00 = interfaceC17500kW.collect(c22412AlCA00, c22389Akp);
            } else {
                InterfaceC09530Lf interfaceC09530Lf = (InterfaceC09530Lf) c22389Akp.A02;
                L74 l74 = new L74(c22389Akp.A03, c22389Akp.A01, null, 25);
                c22389Akp.A00 = 2;
                objA00 = AbstractC42681u7.A00(c22389Akp, interfaceC09530Lf, l74);
            }
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1 && i != 2) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
        }
        return C0Es.A00;
    }

    public static Object A04(Object obj, C22389Akp c22389Akp) {
        C0AY c0ay = C0AY.A02;
        int i = c22389Akp.A00;
        try {
            if (i == 0) {
                C0AX.A01(obj);
                Object obj2 = c22389Akp.A02;
                ((C58592TYp) c22389Akp.A03).A04.D60(true);
                Function2 function2 = (Function2) c22389Akp.A01;
                c22389Akp.A00 = 1;
                if (function2.invoke(obj2, c22389Akp) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
            ((C58592TYp) c22389Akp.A03).A04.D60(C18N.A0g());
            return C0Es.A00;
        } catch (Throwable th) {
            ((C58592TYp) c22389Akp.A03).A04.D60(C18N.A0g());
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1134:0x02ca A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1273:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:1293:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:1296:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:1314:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:1323:0x0751  */
    /* JADX WARN: Removed duplicated region for block: B:1334:0x079d  */
    /* JADX WARN: Removed duplicated region for block: B:1437:0x0adf  */
    /* JADX WARN: Removed duplicated region for block: B:1460:0x0b6b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1471:0x0b9a  */
    /* JADX WARN: Removed duplicated region for block: B:1474:0x0ba3  */
    /* JADX WARN: Removed duplicated region for block: B:1482:0x0bc0  */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.B5Q, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r3v24, types: [X.2rd] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v27, types: [X.B5X, androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r3v79 */
    /* JADX WARN: Type inference failed for: r3v80 */
    /* JADX WARN: Type inference failed for: r4v28, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r4v29, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v30, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A05(Object obj, C22389Akp c22389Akp, int i) throws Resources.NotFoundException {
        ?? r3;
        Context contextRequireContext;
        int i2;
        long jLongValue;
        AbstractC27651CzM abstractC27651CzM;
        C0AY c0ay;
        InterfaceC17470kT interfaceC17470kT;
        Object objEmit;
        B5Q b5q;
        C34820Gfu c34820GfuA0D;
        long jLongValue2;
        AbstractC27651CzM abstractC27651CzM2;
        BSa bSa;
        String str;
        String str2;
        BT8 bt8;
        String string;
        B5P b5p;
        ?? A1R;
        String str3;
        String str4;
        C34820Gfu c34820Gfu;
        String string2;
        EnumC25983CMd enumC25983CMd;
        Context contextRequireContext2;
        int i3;
        C22454Alu c22454Alu;
        Activity activityA1Q;
        String strA0z;
        String str5;
        Context contextRequireContext3;
        int i4;
        B5X b5x;
        B5X b5x2;
        BSa bSa2;
        String str6;
        C22456Alw c22456Alw;
        String str7;
        Object next;
        Object value;
        BRN brnA00;
        int i5;
        InterfaceC17470kT interfaceC17470kT2;
        InterfaceC17470kT interfaceC17470kT3;
        int i6;
        Object obj2;
        Function3 function3;
        C4D0 c4d0;
        L74 l74;
        Object obj3;
        Iterable iterable;
        Object objA0B = obj;
        switch (i) {
            case 24:
                c0ay = C0AY.A02;
                int i7 = c22389Akp.A00;
                i6 = 1;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0B);
                    return C0Es.A00;
                }
                C0AX.A01(objA0B);
                obj2 = c22389Akp.A03;
                function3 = ((C23222AzG) ((AbstractC27424Cur) c22389Akp.A02)).A01;
                Object obj4 = c22389Akp.A01;
                c22389Akp.A00 = i6;
                objEmit = function3.invoke(obj4, obj2, c22389Akp);
                if (objEmit == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 25:
                C0AY c0ay2 = C0AY.A02;
                int i8 = c22389Akp.A00;
                if (i8 == 0) {
                    C0AX.A01(objA0B);
                    Function2 function2 = (Function2) c22389Akp.A01;
                    D1M d1m = D1M.A00;
                    c22389Akp.A00 = 1;
                    objA0B = function2.invoke(d1m, c22389Akp);
                    if (objA0B == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0B);
                }
                C22389Akp c22389Akp2 = new C22389Akp(c22389Akp.A02, objA0B, null, 26);
                AtomicReference atomicReference = ((C27564Cxf) c22389Akp.A03).A00;
                do {
                    C24750yX.A0G(atomicReference, 0);
                    obj3 = atomicReference.get();
                    iterable = (Iterable) obj3;
                    List list = AbstractC26623Cgo.A00;
                    C24750yX.A0G(iterable, 1);
                } while (!C1GT.A00(atomicReference, obj3, AbstractC12100Xa.A0e(iterable, C24750yX.A07(c22389Akp2))));
                return objA0B;
            case 26:
                c0ay = C0AY.A02;
                int i9 = c22389Akp.A00;
                i6 = 1;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0B);
                    return C0Es.A00;
                }
                C0AX.A01(objA0B);
                obj2 = c22389Akp.A03;
                function3 = (Function3) c22389Akp.A02;
                Object obj42 = c22389Akp.A01;
                c22389Akp.A00 = i6;
                objEmit = function3.invoke(obj42, obj2, c22389Akp);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 27:
                C0AY c0ay3 = C0AY.A02;
                int i10 = c22389Akp.A00;
                if (i10 == 0) {
                    C0AX.A01(objA0B);
                    long jA0A = C18N.A0A(C1DO.A0A, ((NG9) c22389Akp.A01).A0D.A00, 36593202979407134L);
                    c22389Akp.A00 = 1;
                    if (AbstractC43451vZ.A01(c22389Akp, jA0A) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0B);
                }
                c4d0 = ((NG9) c22389Akp.A01).A0T;
                l74 = new L74(c22389Akp.A03, c22389Akp.A02, null, 44);
                AbstractC42681u7.A02(null, null, l74, c4d0, 3);
                return C0Es.A00;
            case 28:
                C0AY c0ay4 = C0AY.A02;
                int i11 = c22389Akp.A00;
                if (i11 == 0) {
                    C0AX.A01(objA0B);
                    long jA0A2 = C18N.A0A(C1DO.A0A, ((NG9) c22389Akp.A01).A0D.A00, 36593202979407134L);
                    c22389Akp.A00 = 1;
                    if (AbstractC43451vZ.A01(c22389Akp, jA0A2) == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0B);
                }
                c4d0 = ((NG9) c22389Akp.A01).A0T;
                l74 = new L74(c22389Akp.A03, c22389Akp.A02, null, 45);
                AbstractC42681u7.A02(null, null, l74, c4d0, 3);
                return C0Es.A00;
            case 29:
                c0ay = C0AY.A02;
                int i12 = c22389Akp.A00;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0B);
                    return C0Es.A00;
                }
                C0AX.A01(objA0B);
                LifecycleOwner lifecycleOwner = (LifecycleOwner) c22389Akp.A01;
                Lifecycle.State state = Lifecycle.State.RESUMED;
                L74 l742 = new L74(c22389Akp.A03, c22389Akp.A02, null, 49);
                c22389Akp.A00 = 1;
                objEmit = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleOwner, state, l742, c22389Akp);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 30:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            default:
                c0ay = C0AY.A02;
                int i13 = c22389Akp.A00;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0B);
                    return C0Es.A00;
                }
                C0AX.A01(objA0B);
                Function3 function32 = (Function3) c22389Akp.A02;
                Object obj5 = c22389Akp.A03;
                C58570TUn c58570TUn = new C58570TUn(((C57329SlT) c22389Akp.A01).A04);
                c22389Akp.A00 = 1;
                objEmit = function32.invoke(obj5, c58570TUn, c22389Akp);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 31:
                if (c22389Akp.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0B);
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) c22389Akp.A02;
                C44871L9k c44871L9k = (C44871L9k) c22389Akp.A01;
                PasskeyService passkeyService = (PasskeyService) c22389Akp.A03;
                C44961LEk c44961LEk = PasskeyService.A08;
                AbstractC36680HbT.A00(passkeyService.A02, c44871L9k, interfaceC44543KyP);
                return C0Es.A00;
            case 32:
                C0AY c0ay5 = C0AY.A02;
                int i14 = c22389Akp.A00;
                if (i14 == 0) {
                    C0AX.A01(objA0B);
                    PasskeyService passkeyService2 = (PasskeyService) c22389Akp.A03;
                    C36912HfM c36912HfM = new C36912HfM(passkeyService2, c22389Akp.A02, null, 2);
                    c22389Akp.A00 = 1;
                    objA0B = PasskeyService.A02(passkeyService2, c22389Akp, c36912HfM);
                    if (objA0B == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0B);
                }
                LKN lkn = (LKN) objA0B;
                if (lkn != null) {
                    A07((C46090Lpv) c22389Akp.A01, lkn.A00, c22389Akp, true);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c0ay = C0AY.A02;
                int i15 = c22389Akp.A00;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0B);
                    return C0Es.A00;
                }
                C0AX.A01(objA0B);
                Lifecycle lifecycle = ((LifecycleOwner) c22389Akp.A02).getLifecycle();
                Lifecycle.State state2 = Lifecycle.State.STARTED;
                C22390Akq c22390Akq = new C22390Akq(c22389Akp.A01, c22389Akp.A03, null, 1);
                c22389Akp.A00 = 1;
                objEmit = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycle, state2, c22390Akq, c22389Akp);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 34:
                c0ay = C0AY.A02;
                int i16 = c22389Akp.A00;
                i5 = 2;
                if (i16 != 0) {
                    if (i16 != 1) {
                        if (i16 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0B);
                        return C0Es.A00;
                    }
                    interfaceC17470kT2 = (InterfaceC17470kT) c22389Akp.A02;
                    C0AX.A01(objA0B);
                    c22389Akp.A02 = null;
                    c22389Akp.A00 = i5;
                    objEmit = interfaceC17470kT2.emit(objA0B, c22389Akp);
                    if (objEmit == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA0B);
                interfaceC17470kT2 = (InterfaceC17470kT) c22389Akp.A02;
                AvatarStickerArtifactoMediator avatarStickerArtifactoMediator = (AvatarStickerArtifactoMediator) c22389Akp.A03;
                ThreadKey threadKey = (ThreadKey) c22389Akp.A01;
                c22389Akp.A02 = interfaceC17470kT2;
                c22389Akp.A00 = 1;
                objA0B = AvatarStickerArtifactoMediator.A00(avatarStickerArtifactoMediator, threadKey, c22389Akp);
                if (objA0B == c0ay) {
                    return c0ay;
                }
                c22389Akp.A02 = null;
                c22389Akp.A00 = i5;
                objEmit = interfaceC17470kT2.emit(objA0B, c22389Akp);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 36:
                c0ay = C0AY.A02;
                int i17 = c22389Akp.A00;
                if (i17 == 0) {
                    C0AX.A01(objA0B);
                    interfaceC17470kT3 = (InterfaceC17470kT) c22389Akp.A02;
                    UgcAiBotPickerFetchService ugcAiBotPickerFetchService = ((CWw) c22389Akp.A03).A02;
                    BT5 bt5 = ugcAiBotPickerFetchService.A00;
                    ugcAiBotPickerFetchService.A00 = null;
                    if (bt5 != null) {
                        c22389Akp.A02 = interfaceC17470kT3;
                        c22389Akp.A00 = 1;
                        if (interfaceC17470kT3.emit(bt5, c22389Akp) == c0ay) {
                            return c0ay;
                        }
                    }
                } else {
                    if (i17 != 1) {
                        if (i17 == 2) {
                            interfaceC17470kT3 = (InterfaceC17470kT) c22389Akp.A02;
                            C0AX.A01(objA0B);
                            c22389Akp.A02 = null;
                            c22389Akp.A00 = 3;
                            objEmit = interfaceC17470kT3.emit(objA0B, c22389Akp);
                            if (objEmit == c0ay) {
                            }
                            return C0Es.A00;
                        }
                        C0AX.A01(objA0B);
                        return C0Es.A00;
                    }
                    interfaceC17470kT3 = (InterfaceC17470kT) c22389Akp.A02;
                    C0AX.A01(objA0B);
                }
                CWw cWw = (CWw) c22389Akp.A03;
                UgcAiBotPickerFetchService ugcAiBotPickerFetchService2 = cWw.A02;
                FbUserSession fbUserSession = cWw.A00;
                c22389Akp.A02 = interfaceC17470kT3;
                c22389Akp.A00 = 2;
                DAQ.A01("network_load", 283782488);
                if (ugcAiBotPickerFetchService2.A01 != null) {
                    DAQ.A01("loading_next_page", 283782991);
                }
                objA0B = UgcAiBotPickerFetchService.A01(fbUserSession, ugcAiBotPickerFetchService2, c22389Akp);
                if (objA0B == c0ay) {
                    return c0ay;
                }
                c22389Akp.A02 = null;
                c22389Akp.A00 = 3;
                objEmit = interfaceC17470kT3.emit(objA0B, c22389Akp);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c0ay = C0AY.A02;
                int i18 = c22389Akp.A00;
                i5 = 2;
                if (i18 != 0) {
                    if (i18 != 1) {
                        if (i18 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0B);
                        return C0Es.A00;
                    }
                    interfaceC17470kT2 = (InterfaceC17470kT) c22389Akp.A02;
                    C0AX.A01(objA0B);
                    c22389Akp.A02 = null;
                    c22389Akp.A00 = i5;
                    objEmit = interfaceC17470kT2.emit(objA0B, c22389Akp);
                    if (objEmit == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA0B);
                interfaceC17470kT2 = (InterfaceC17470kT) c22389Akp.A02;
                CWw cWw2 = (CWw) c22389Akp.A03;
                UgcAiBotSearchService ugcAiBotSearchService = cWw2.A03;
                FbUserSession fbUserSession2 = cWw2.A00;
                c22389Akp.A02 = interfaceC17470kT2;
                c22389Akp.A00 = 1;
                objA0B = ugcAiBotSearchService.A01(fbUserSession2, c22389Akp);
                if (objA0B == c0ay) {
                }
                c22389Akp.A02 = null;
                c22389Akp.A00 = i5;
                objEmit = interfaceC17470kT2.emit(objA0B, c22389Akp);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c0ay = C0AY.A02;
                int i19 = c22389Akp.A00;
                i5 = 2;
                if (i19 != 0) {
                    if (i19 != 1) {
                        if (i19 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0B);
                        return C0Es.A00;
                    }
                    interfaceC17470kT2 = (InterfaceC17470kT) c22389Akp.A02;
                    C0AX.A01(objA0B);
                    c22389Akp.A02 = null;
                    c22389Akp.A00 = i5;
                    objEmit = interfaceC17470kT2.emit(objA0B, c22389Akp);
                    if (objEmit == c0ay) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA0B);
                interfaceC17470kT2 = (InterfaceC17470kT) c22389Akp.A02;
                CWw cWw3 = (CWw) c22389Akp.A03;
                UgcAiBotPickerFetchSectionService ugcAiBotPickerFetchSectionService = cWw3.A01;
                FbUserSession fbUserSession3 = cWw3.A00;
                c22389Akp.A02 = interfaceC17470kT2;
                c22389Akp.A00 = 1;
                objA0B = ugcAiBotPickerFetchSectionService.A01(fbUserSession3, c22389Akp);
                if (objA0B == c0ay) {
                }
                c22389Akp.A02 = null;
                c22389Akp.A00 = i5;
                objEmit = interfaceC17470kT2.emit(objA0B, c22389Akp);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c0ay = C0AY.A02;
                int i20 = c22389Akp.A00;
                if (i20 != 0) {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA0B);
                    return C0Es.A00;
                }
                C0AX.A01(objA0B);
                UgcAiBotPickerFetchService ugcAiBotPickerFetchService3 = ((CWw) c22389Akp.A03).A02;
                FbUserSession fbUserSession4 = (FbUserSession) c22389Akp.A02;
                c22389Akp.A00 = 1;
                objEmit = ugcAiBotPickerFetchService3.A02(fbUserSession4, c22389Akp);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (c22389Akp.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0B);
                BT5 bt52 = (BT5) c22389Akp.A02;
                Iterator itA10 = AbstractC22353AkE.A10(bt52.A03);
                while (true) {
                    if (itA10.hasNext()) {
                        next = itA10.next();
                        if (((BSV) next).A00 == EnumC25988CMi.HSCROLL_ICEBREAKERS) {
                        }
                    } else {
                        next = null;
                    }
                }
                BSV bsv = (BSV) next;
                if (bsv != null) {
                    C23099Ax6 c23099Ax6 = (C23099Ax6) c22389Akp.A03;
                    Object obj6 = c22389Akp.A01;
                    String str8 = bsv.A03;
                    c23099Ax6.A05 = str8;
                    if (AbstractC22357AkI.A0P(c23099Ax6.A02).A19(c23099Ax6.A01)) {
                        AbstractC42681u7.A02(null, null, C29053DmF.A01(c23099Ax6, obj6, str8, null, 1), ViewModelKt.getViewModelScope(c23099Ax6), 3);
                    }
                }
                List list2 = ((BRN) ((C23099Ax6) c22389Akp.A03).A07.getValue()).A03;
                C23099Ax6 c23099Ax62 = (C23099Ax6) c22389Akp.A03;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator itA102 = AbstractC22353AkE.A10(bt52.A03);
                while (itA102.hasNext()) {
                    BSV bsv2 = (BSV) itA102.next();
                    List list3 = (List) ((Map) bt52.A02).get(bsv2.A03);
                    if (list3 != null) {
                        ArrayList arrayListA1R = AnonymousClass177.A1R(list3);
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            arrayListA1R.add(C23099Ax6.A00((BRS) it.next(), c23099Ax62));
                        }
                        arrayListA0t.add(new BTS(bsv2, arrayListA1R));
                    }
                }
                ArrayList arrayListA0e = AbstractC12100Xa.A0e(arrayListA0t, list2);
                C0WC c0wc = ((C23099Ax6) c22389Akp.A03).A07;
                do {
                    value = c0wc.getValue();
                    BRN brn = (BRN) value;
                    boolean z = bt52.A01;
                    boolean z2 = bt52.A00;
                    String str9 = brn.A02;
                    String str10 = brn.A01;
                    boolean z3 = brn.A08;
                    boolean z4 = brn.A06;
                    boolean z5 = brn.A07;
                    boolean z6 = brn.A0B;
                    boolean z7 = brn.A0A;
                    boolean z8 = brn.A09;
                    SpannableString spannableString = brn.A00;
                    C24750yX.A0I(str9, str10);
                    C24750yX.A0G(arrayListA0e, 11);
                    brnA00 = BRN.A00(str9, str10, z3, z4, z5);
                    brnA00.A0B = z6;
                    brnA00.A0A = z7;
                    brnA00.A09 = z8;
                    brnA00.A00 = spannableString;
                    brnA00.A05 = z;
                    brnA00.A04 = z2;
                    brnA00.A03 = arrayListA0e;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } while (!c0wc.AH4(value, brnA00));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                if (c22389Akp.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0B);
                BQF bqf = (BQF) c22389Akp.A02;
                B5X b5x3 = (B5X) c22389Akp.A03;
                LithoView lithoView = b5x3.A01;
                Long lA0l = null;
                if (lithoView != null) {
                    int[] iArr = C25239Bsr.A0O;
                    FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(b5x3.A08);
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(((B5X) c22389Akp.A03).A05);
                    B5X b5x4 = (B5X) c22389Akp.A03;
                    AbstractC27651CzM abstractC27651CzM3 = b5x4.A02;
                    if (abstractC27651CzM3 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C22456Alw c22456Alw2 = bqf.A00;
                    BSa bSa3 = bqf.A01;
                    C23960BSx c23960BSx = bqf.A02;
                    EnumC25885CIf enumC25885CIfA01 = B5X.A01(b5x4);
                    boolean zA1Y = C18O.A1Y(bqf.A05, true);
                    int iA08 = C18N.A08(C34781ei.A03(AbstractC22357AkI.A0P(((B5X) c22389Akp.A03).A04), AbstractC165607oQ.A0C(((B5X) c22389Akp.A03).A08)), 72623125267088659L);
                    B5X b5x5 = (B5X) c22389Akp.A03;
                    C45441zC c45441zC = b5x5.A07;
                    String str11 = c22456Alw2 != null ? c22456Alw2.A0D : null;
                    boolean zA1b = AbstractC22362AkN.A1b(b5x5.A08);
                    C273418w.A0G(((B5X) c22389Akp.A03).A04);
                    boolean zA0f = C34781ei.A0f(AbstractC165607oQ.A0C(((B5X) c22389Akp.A03).A08));
                    B5X b5x6 = (B5X) c22389Akp.A03;
                    C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(b5x6, 6);
                    boolean zA1X = B5X.A01(b5x6) == EnumC25885CIf.A03 ? C18N.A1X(C34781ei.A03(AbstractC22357AkI.A0P(((B5X) c22389Akp.A03).A04), ((B5X) c22389Akp.A03).A08.getValue()), 72341650291760539L) : false;
                    C273418w.A0G(((B5X) c22389Akp.A03).A04);
                    lithoView.A11(new C25239Bsr(null, fbUserSessionA0C, c45441zC, c22456Alw2, bSa3, c23960BSx, enumC25885CIfA01, abstractC27651CzM3, migColorSchemeA0o, str11, AiBotCreationViewModel.A08(((B5X) c22389Akp.A03).A09), c22615AoZA0w, SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, iA08, 30, zA1Y, true, zA1b, false, zA0f, zA1X, false, C18N.A1X(C1CO.A05(AbstractC165607oQ.A0C(((B5X) c22389Akp.A03).A08)), 72340890083334277L)));
                }
                C03G c03g = (C03G) c22389Akp.A01;
                C22456Alw c22456Alw3 = bqf.A00;
                if (c22456Alw3 != null && (str7 = c22456Alw3.A0A) != null) {
                    lA0l = AbstractC22352AkD.A0l(Long.parseLong(str7));
                }
                c03g.element = lA0l;
                B5X b5x7 = (B5X) c22389Akp.A03;
                if ((c22456Alw3 != null && (str6 = c22456Alw3.A0C) != null) || ((bSa2 = bqf.A01) != null && (str6 = bSa2.A02) != null)) {
                    B5X.A02(b5x7, AbstractC22362AkN.A0z(b5x7), str6);
                    C34820Gfu c34820Gfu2 = b5x7.A00;
                    if (c34820Gfu2 != null) {
                        c34820Gfu2.DDQ();
                    }
                    AbstractC27651CzM abstractC27651CzM4 = b5x7.A02;
                    if (abstractC27651CzM4 != null) {
                        abstractC27651CzM4.A0A();
                    }
                }
                B5X b5x8 = (B5X) c22389Akp.A03;
                BSa bSa4 = bqf.A01;
                if (bSa4 != null && !bSa4.A09 && bqf.A06 != null && (c22456Alw = bqf.A00) != null && !c22456Alw.A0T && b5x8.A03) {
                    b5x8.A03 = false;
                    AbstractC27651CzM abstractC27651CzM5 = b5x8.A02;
                    if (abstractC27651CzM5 != null) {
                        abstractC27651CzM5.A0B();
                    }
                }
                if (B5X.A01((B5X) c22389Akp.A03) == EnumC25885CIf.A03 && c22456Alw3 != null && c22456Alw3.A0D != null && AbstractC22357AkI.A0P(((B5X) c22389Akp.A03).A04).A1E(AbstractC165607oQ.A0C(((B5X) c22389Akp.A03).A08))) {
                    DA3 da3A0X = AbstractC22358AkJ.A0X(((B5X) c22389Akp.A03).A06);
                    C2ON c2onA01 = AiBotCreationViewModel.A01(((B5X) c22389Akp.A03).A09);
                    String strA08 = AiBotCreationViewModel.A08(((B5X) c22389Akp.A03).A09);
                    String strA07 = AiBotCreationViewModel.A07(((B5X) c22389Akp.A03).A09);
                    String strA06 = AiBotCreationViewModel.A06(((B5X) c22389Akp.A03).A09);
                    C62112rg c62112rgA02 = DA3.A02(da3A0X);
                    if (c62112rgA02.isSampled()) {
                        AbstractC22361AkM.A15(c2onA01, c62112rgA02, "settings_main_screen_replace_image_shown", strA08);
                        AbstractC22362AkN.A1I(c62112rgA02, strA07);
                        AbstractC22352AkD.A1C(c62112rgA02, AbstractC22358AkJ.A0t(strA06));
                        AbstractC22359AkK.A1G(c62112rgA02);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                if (c22389Akp.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0B);
                E6A e6a = (E6A) c22389Akp.A02;
                if (e6a != null) {
                    B5X b5x9 = (B5X) c22389Akp.A03;
                    Number number = (Number) ((C03G) c22389Akp.A01).element;
                    if (e6a.equals(DK7.A00)) {
                        C34820Gfu c34820Gfu3 = b5x9.A00;
                        if (c34820Gfu3 != null) {
                            c34820Gfu3.DDQ();
                        }
                        AbstractC27651CzM abstractC27651CzM6 = b5x9.A02;
                        if (abstractC27651CzM6 != null) {
                            abstractC27651CzM6.A0A();
                        }
                        if (number != null) {
                            jLongValue2 = number.longValue();
                            abstractC27651CzM2 = b5x9.A02;
                            if (abstractC27651CzM2 != null) {
                                abstractC27651CzM2.A0E(jLongValue2);
                            }
                        }
                    } else if (e6a.equals(DK4.A00)) {
                        contextRequireContext3 = b5x9.requireContext();
                        i4 = 2132018480;
                        b5x2 = b5x9;
                        String strA0t = C18N.A0t(contextRequireContext3, i4);
                        c34820GfuA0D = b5x2.A00;
                        if (c34820GfuA0D == null) {
                            c34820GfuA0D = AbstractC22363AkO.A0D(b5x2, strA0t);
                            b5x2.A00 = c34820GfuA0D;
                        }
                        c34820GfuA0D.ABM();
                    } else if (e6a instanceof BUt) {
                        strA0z = AbstractC22362AkN.A0z(b5x9);
                        str5 = ((BUt) e6a).A00;
                        b5x = b5x9;
                        B5X.A02(b5x, strA0z, str5);
                        c34820Gfu = b5x.A00;
                        if (c34820Gfu != null) {
                            c34820Gfu.DDQ();
                        }
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                if (c22389Akp.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0B);
                E68 e68 = (E68) c22389Akp.A02;
                if (e68 != null) {
                    r3 = (B5X) c22389Akp.A03;
                    Number number2 = (Number) ((C03G) c22389Akp.A01).element;
                    if (e68.equals(DK1.A00)) {
                        C34820Gfu c34820Gfu4 = r3.A00;
                        if (c34820Gfu4 != null) {
                            c34820Gfu4.DDQ();
                        }
                        if (number2 != null) {
                            jLongValue = number2.longValue();
                            abstractC27651CzM = r3.A02;
                            r3 = r3;
                            if (abstractC27651CzM != null) {
                                abstractC27651CzM.A0E(jLongValue);
                            }
                        }
                        activityA1Q = r3.A1Q();
                        if (activityA1Q != null) {
                            activityA1Q.finish();
                        }
                    } else if (e68.equals(DK0.A00)) {
                        contextRequireContext3 = r3.requireContext();
                        i4 = 2132018411;
                        b5x2 = r3;
                        String strA0t2 = C18N.A0t(contextRequireContext3, i4);
                        c34820GfuA0D = b5x2.A00;
                        if (c34820GfuA0D == null) {
                        }
                        c34820GfuA0D.ABM();
                    } else {
                        if (!(e68 instanceof BUr)) {
                            throw C18N.A16();
                        }
                        strA0z = AbstractC22362AkN.A0z(r3);
                        str5 = ((BUr) e68).A00;
                        b5x = r3;
                        B5X.A02(b5x, strA0z, str5);
                        c34820Gfu = b5x.A00;
                        if (c34820Gfu != null) {
                        }
                    }
                }
                return C0Es.A00;
            case 44:
                if (c22389Akp.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0B);
                BQF bqf2 = (BQF) c22389Akp.A02;
                E6A e6a2 = (E6A) c22389Akp.A01;
                if (e6a2 != null) {
                    B5B b5b = (B5B) c22389Akp.A03;
                    C22456Alw c22456Alw4 = bqf2.A00;
                    Map map = null;
                    if (c22456Alw4 != null) {
                        str3 = c22456Alw4.A0G;
                        C22454Alu c22454Alu2 = c22456Alw4.A04;
                        if (c22454Alu2 != null) {
                            str4 = c22454Alu2.A06;
                        }
                        c22454Alu = c22456Alw4.A04;
                        if (c22454Alu != null) {
                            map = (Map) c22454Alu.A00;
                        }
                        if (!e6a2.equals(DK7.A00)) {
                            C34820Gfu c34820Gfu5 = b5b.A01;
                            if (c34820Gfu5 != null) {
                                c34820Gfu5.DDQ();
                            }
                            AbstractC27651CzM abstractC27651CzM7 = b5b.A03;
                            if (abstractC27651CzM7 != null) {
                                abstractC27651CzM7.A0A();
                            }
                            if (str4 != null) {
                                if (map == null || (enumC25983CMd = (EnumC25983CMd) map.get(str4)) == null) {
                                    string2 = "";
                                    C24750yX.A0F(string2);
                                    if (string2.length() > 0) {
                                        AbstractC22355AkG.A1V((C133746Pz) AbstractC22356AkH.A0l(b5b, 49494), string2);
                                    }
                                } else {
                                    int iOrdinal = enumC25983CMd.ordinal();
                                    if (iOrdinal != 7) {
                                        if (iOrdinal == 3) {
                                            contextRequireContext2 = b5b.requireContext();
                                            i3 = 2132018394;
                                        }
                                        string2 = "";
                                        C24750yX.A0F(string2);
                                        if (string2.length() > 0) {
                                        }
                                    } else {
                                        contextRequireContext2 = b5b.requireContext();
                                        i3 = 2132018395;
                                    }
                                    string2 = contextRequireContext2.getString(i3);
                                    C24750yX.A0F(string2);
                                    if (string2.length() > 0) {
                                    }
                                }
                            }
                            if (str3 != null) {
                                ViewModel viewModelA0J = AbstractC22353AkE.A0J(b5b.A09);
                                AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22550AnU(viewModelA0J, str3, null, 14), ViewModelKt.getViewModelScope(viewModelA0J), 2);
                            }
                        } else if (e6a2.equals(DK4.A00)) {
                            String strA0t3 = C18N.A0t(b5b.requireContext(), 2132018480);
                            c34820GfuA0D = b5b.A01;
                            if (c34820GfuA0D == null) {
                                c34820GfuA0D = AbstractC22363AkO.A0D(b5b, strA0t3);
                                b5b.A01 = c34820GfuA0D;
                            }
                            c34820GfuA0D.ABM();
                        } else if (e6a2 instanceof BUt) {
                            String strA0z2 = AbstractC22362AkN.A0z(b5b);
                            String str12 = ((BUt) e6a2).A00;
                            C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
                            Context context = b5b.getContext();
                            if (context == null) {
                                throw AnonymousClass001.A0O();
                            }
                            C23061AwO c23061AwOA04 = c93784aGA0l.A04(context);
                            c23061AwOA04.A0J(str12);
                            c23061AwOA04.A0F(DialogInterfaceOnClickListenerC27872DBm.A00, AbstractC22363AkO.A0k(c23061AwOA04, b5b, strA0z2));
                            AbstractC22355AkG.A17(c23061AwOA04);
                            c34820Gfu = b5b.A01;
                            if (c34820Gfu != null) {
                            }
                        }
                    } else {
                        str3 = null;
                    }
                    str4 = null;
                    if (c22456Alw4 != null) {
                        c22454Alu = c22456Alw4.A04;
                        if (c22454Alu != null) {
                        }
                    }
                    if (!e6a2.equals(DK7.A00)) {
                    }
                }
                return C0Es.A00;
            case 45:
                C0AY c0ay6 = C0AY.A02;
                int i21 = c22389Akp.A00;
                if (i21 == 0) {
                    C0AX.A01(objA0B);
                    bt8 = (BT8) c22389Akp.A01;
                    Bundle bundle = ((Fragment) c22389Akp.A03).mArguments;
                    if (bundle != null && (string = bundle.getString("UgcCreationInitialDescriptionFragment.creation_type")) != null) {
                        b5p = (B5P) c22389Akp.A03;
                        LithoView lithoView2 = b5p.A00;
                        if (lithoView2 != null) {
                            CallerContext callerContext = BsJ.A0N;
                            FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(b5p.A06);
                            MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(b5p.A03);
                            AbstractC27651CzM abstractC27651CzM8 = b5p.A01;
                            if (abstractC27651CzM8 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            Context context2 = b5p.getContext();
                            if (context2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            Integer numA0k = AbstractC22352AkD.A0k(1);
                            int i22 = bt8.A00;
                            String strA0s = AbstractC165617oR.A0s(context2, numA0k, AbstractC22352AkD.A0k(i22), 2132018351);
                            C24750yX.A0C(strA0s);
                            Context context3 = b5p.getContext();
                            if (context3 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            String strA0t4 = C18N.A0t(context3, 2132018416);
                            String str13 = bt8.A02;
                            if (str13 == null) {
                                str13 = "";
                            }
                            Context context4 = b5p.getContext();
                            if (context4 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            String strA0t5 = C18N.A0t(context4, 2132018415);
                            C0M4 c0m4 = b5p.A02.A00;
                            C34781ei c34781eiA0R = AbstractC22355AkG.A0R(c0m4);
                            C0K4 c0k4 = b5p.A06;
                            int iA082 = C18N.A08(C34781ei.A03(c34781eiA0R, AbstractC165607oQ.A0C(c0k4)), 72623125266957585L);
                            C22615AoZ c22615AoZA0w2 = AbstractC22352AkD.A0w(b5p, 13);
                            BTD btd = (BTD) bt8.A01;
                            List list4 = btd != null ? (List) btd.A01 : null;
                            EnumC25960CLg enumC25960CLg = EnumC25960CLg.A09;
                            C45441zC c45441zC2 = b5p.A05;
                            boolean z9 = ((BTD) AbstractC22353AkE.A0Z(b5p.A07).A0H.getValue()).A03;
                            LifecycleOwner viewLifecycleOwner = b5p.getViewLifecycleOwner();
                            boolean zA1b2 = AbstractC22362AkN.A1b(c0k4);
                            boolean zA1X2 = AbstractC22362AkN.A1X(c0m4, c0k4);
                            boolean zA1Y2 = AbstractC22362AkN.A1Y(c0m4, c0k4);
                            c0m4.get();
                            lithoView2.A11(new BsJ(viewLifecycleOwner, fbUserSessionA0C2, c45441zC2, enumC25960CLg, null, abstractC27651CzM8, migColorSchemeA0o2, strA0s, strA0t4, str13, strA0t5, string, list4, c22615AoZA0w2, iA082, 6, 1, i22, z9, zA1b2, zA1X2, zA1Y2, C34781ei.A0f(AbstractC165607oQ.A0C(c0k4))));
                        }
                    }
                    return C0Es.A00;
                }
                if (i21 != 1) {
                    throw AnonymousClass001.A0N();
                }
                b5p = (B5P) c22389Akp.A02;
                bt8 = (BT8) c22389Akp.A01;
                C0AX.A01(objA0B);
                do {
                    BTD btd2 = (BTD) bt8.A01;
                    if (btd2 != null) {
                        boolean z10 = btd2.A03;
                        if (z10) {
                            AbstractC22360AkL.A1G(b5p.A05);
                            c22389Akp.A01 = bt8;
                            c22389Akp.A02 = b5p;
                            c22389Akp.A00 = 1;
                        } else if (!z10) {
                            DA3 da3A0X2 = AbstractC22358AkJ.A0X(b5p.A04);
                            C0K4 c0k42 = b5p.A07;
                            String strA082 = AiBotCreationViewModel.A08(c0k42);
                            C2ON c2onA012 = B5P.A01(b5p);
                            String strA072 = AiBotCreationViewModel.A07(c0k42);
                            List list5 = (List) btd2.A01;
                            if (list5 != null) {
                                A1R = AnonymousClass177.A1R(list5);
                                Iterator it2 = list5.iterator();
                                while (it2.hasNext()) {
                                    String str14 = ((C23962BSz) it2.next()).A00;
                                    if (str14 == null) {
                                        str14 = "";
                                    }
                                    A1R.add(str14);
                                }
                            } else {
                                A1R = C17700kr.A00;
                            }
                            C24750yX.A0G(A1R, 3);
                            C62112rg c62112rgA022 = DA3.A02(da3A0X2);
                            if (c62112rgA022.isSampled()) {
                                AbstractC22362AkN.A1J(c62112rgA022, "suggestions", A1R.toString(), AbstractC22360AkL.A0v(c62112rgA022, strA072, "enhanced_creation_description_suggestions_shown"));
                                AbstractC22363AkO.A18(c2onA012, c62112rgA022, strA082);
                            }
                            Integer num = C0RG.A00;
                            C24750yX.A0G(num, 0);
                            AbstractC26261CaW.A00(num, 400887964);
                        }
                    }
                    return C0Es.A00;
                } while (AbstractC22357AkI.A0l(c22389Akp) != c0ay6);
                return c0ay6;
            case 46:
                if (c22389Akp.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0B);
                BQF bqf3 = (BQF) c22389Akp.A02;
                B5Q b5q2 = (B5Q) c22389Akp.A03;
                LithoView lithoView3 = b5q2.A01;
                if (lithoView3 != null) {
                    int[] iArr2 = C25239Bsr.A0O;
                    FbUserSession fbUserSessionA0C3 = AbstractC165607oQ.A0C(b5q2.A07);
                    MigColorScheme migColorSchemeA0o3 = AbstractC165627oS.A0o(((B5Q) c22389Akp.A03).A04);
                    AbstractC27651CzM abstractC27651CzM9 = ((B5Q) c22389Akp.A03).A02;
                    if (abstractC27651CzM9 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C22456Alw c22456Alw5 = bqf3.A00;
                    BSa bSa5 = bqf3.A01;
                    C23960BSx c23960BSx2 = bqf3.A02;
                    EnumC25885CIf enumC25885CIf = EnumC25885CIf.A02;
                    boolean zA1Y3 = AbstractC22359AkK.A1Y(bqf3.A05);
                    int iA083 = C18N.A08(C34781ei.A03(AbstractC22357AkI.A0P(((B5Q) c22389Akp.A03).A03), AbstractC165607oQ.A0C(((B5Q) c22389Akp.A03).A07)), 72623125266957585L);
                    int iA084 = C18N.A08(C34781ei.A03(AbstractC22357AkI.A0P(((B5Q) c22389Akp.A03).A03), AbstractC165607oQ.A0C(((B5Q) c22389Akp.A03).A07)), 72623125267088659L);
                    int iA085 = C18N.A08(C34781ei.A03(AbstractC22357AkI.A0P(((B5Q) c22389Akp.A03).A03), AbstractC165607oQ.A0C(((B5Q) c22389Akp.A03).A07)), 72623125267023122L);
                    B5Q b5q3 = (B5Q) c22389Akp.A03;
                    C45441zC c45441zC3 = b5q3.A06;
                    String strA073 = AiBotCreationViewModel.A07(b5q3.A08);
                    boolean zA1b3 = AbstractC22362AkN.A1b(((B5Q) c22389Akp.A03).A07);
                    boolean zA1B = AbstractC22357AkI.A0P(((B5Q) c22389Akp.A03).A03).A1B(AbstractC165607oQ.A0C(((B5Q) c22389Akp.A03).A07));
                    C273418w.A0G(((B5Q) c22389Akp.A03).A03);
                    lithoView3.A11(new C25239Bsr(null, fbUserSessionA0C3, c45441zC3, c22456Alw5, bSa5, c23960BSx2, enumC25885CIf, abstractC27651CzM9, migColorSchemeA0o3, strA073, AiBotCreationViewModel.A08(((B5Q) c22389Akp.A03).A08), C29175DoM.A00, iA083, iA084, iA085, zA1Y3, false, zA1b3, zA1B, C34781ei.A0f(AbstractC165607oQ.A0C(((B5Q) c22389Akp.A03).A07)), C18N.A1X(AbstractC22359AkK.A0k(AbstractC22357AkI.A0P(((B5Q) c22389Akp.A03).A03), ((B5Q) c22389Akp.A03).A07.getValue()), 72341650291826076L), false, false));
                }
                C03G c03g2 = (C03G) c22389Akp.A01;
                C22456Alw c22456Alw6 = bqf3.A00;
                c03g2.element = (c22456Alw6 == null || (str2 = c22456Alw6.A0A) == null) ? null : AbstractC22352AkD.A0l(Long.parseLong(str2));
                B5Q b5q4 = (B5Q) c22389Akp.A03;
                if ((c22456Alw6 != null && (str = c22456Alw6.A0C) != null) || ((bSa = bqf3.A01) != null && (str = bSa.A02) != null)) {
                    B5Q.A01(b5q4, AbstractC22362AkN.A0z(b5q4), str);
                    AbstractC22356AkH.A1H(b5q4);
                    AbstractC27651CzM abstractC27651CzM10 = b5q4.A02;
                    if (abstractC27651CzM10 != null) {
                        abstractC27651CzM10.A0A();
                    }
                }
                return C0Es.A00;
            case 47:
                if (c22389Akp.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0B);
                E6A e6a3 = (E6A) c22389Akp.A02;
                if (e6a3 != null) {
                    B5Q b5q5 = (B5Q) c22389Akp.A03;
                    Number number3 = (Number) ((C03G) c22389Akp.A01).element;
                    if (e6a3.equals(DK7.A00)) {
                        AbstractC22356AkH.A1H(b5q5);
                        AbstractC27651CzM abstractC27651CzM11 = b5q5.A02;
                        if (abstractC27651CzM11 != null) {
                            abstractC27651CzM11.A0A();
                        }
                        if (number3 != null) {
                            jLongValue2 = number3.longValue();
                            abstractC27651CzM2 = b5q5.A02;
                            if (abstractC27651CzM2 != null) {
                            }
                        }
                    } else if (e6a3.equals(DK4.A00)) {
                        contextRequireContext = b5q5.requireContext();
                        i2 = 2132018480;
                        b5q = b5q5;
                        String strA0t6 = C18N.A0t(contextRequireContext, i2);
                        c34820GfuA0D = b5q.A00;
                        if (c34820GfuA0D == null) {
                            c34820GfuA0D = AbstractC22363AkO.A0D(b5q, strA0t6);
                            b5q.A00 = c34820GfuA0D;
                        }
                        c34820GfuA0D.ABM();
                    } else if (e6a3 instanceof BUt) {
                        B5Q.A01(b5q5, AbstractC22362AkN.A0z(b5q5), ((BUt) e6a3).A00);
                        AbstractC22356AkH.A1H(b5q5);
                    }
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                if (c22389Akp.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0B);
                E68 e682 = (E68) c22389Akp.A02;
                if (e682 != null) {
                    r3 = (B5Q) c22389Akp.A03;
                    Number number4 = (Number) ((C03G) c22389Akp.A01).element;
                    if (e682.equals(DK1.A00)) {
                        AbstractC22356AkH.A1H(r3);
                        if (number4 != null) {
                            jLongValue = number4.longValue();
                            abstractC27651CzM = r3.A02;
                            r3 = r3;
                            if (abstractC27651CzM != null) {
                            }
                        }
                        activityA1Q = r3.A1Q();
                        if (activityA1Q != null) {
                        }
                    } else if (e682.equals(DK0.A00)) {
                        contextRequireContext = r3.requireContext();
                        i2 = 2132018411;
                        b5q = r3;
                        String strA0t62 = C18N.A0t(contextRequireContext, i2);
                        c34820GfuA0D = b5q.A00;
                        if (c34820GfuA0D == null) {
                        }
                        c34820GfuA0D.ABM();
                    } else {
                        if (!(e682 instanceof BUr)) {
                            throw C18N.A16();
                        }
                        B5Q.A01(r3, AbstractC22362AkN.A0z(r3), ((BUr) e682).A00);
                        AbstractC22356AkH.A1H(r3);
                    }
                }
                return C0Es.A00;
            case 49:
                c0ay = C0AY.A02;
                int i23 = c22389Akp.A00;
                if (i23 == 0) {
                    C0AX.A01(objA0B);
                    interfaceC17470kT = (InterfaceC17470kT) c22389Akp.A02;
                    C26186CWx c26186CWx = (C26186CWx) c22389Akp.A03;
                    AiBotCreationService aiBotCreationService = c26186CWx.A01;
                    FbUserSession fbUserSession5 = c26186CWx.A00;
                    c22389Akp.A02 = interfaceC17470kT;
                    c22389Akp.A00 = 1;
                    objA0B = aiBotCreationService.A0B(fbUserSession5, c22389Akp);
                    if (objA0B == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i23 != 1) {
                        if (i23 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA0B);
                        return C0Es.A00;
                    }
                    interfaceC17470kT = (InterfaceC17470kT) c22389Akp.A02;
                    C0AX.A01(objA0B);
                }
                c22389Akp.A02 = null;
                c22389Akp.A00 = 2;
                objEmit = interfaceC17470kT.emit(objA0B, c22389Akp);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
        }
    }

    @NeverInline
    public static C22389Akp A06(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        return new C22389Akp(obj, obj2, interfaceC09350Kg, i, 42);
    }

    @NeverInline
    public static void A07(C46090Lpv c46090Lpv, String str, C22389Akp c22389Akp, boolean z) {
        PasskeyService.A06(c46090Lpv, str, z);
        C44871L9k c44871L9kA01 = PasskeyService.A01((PasskeyService) c22389Akp.A03, str);
        PasskeyService passkeyService = (PasskeyService) c22389Akp.A03;
        if (c44871L9kA01 == null) {
            PasskeyService.A05(passkeyService, new COT("Passkey callback arguments malformed"));
        } else {
            PasskeyService.A04(passkeyService, c44871L9kA01, passkeyService.A05);
        }
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        Object obj4;
        int i;
        Object obj5;
        Object obj6;
        int i2;
        Function3 function3;
        PressGestureScopeImpl pressGestureScopeImpl;
        C57329SlT c57329SlT;
        int i3;
        Object obj7;
        Object obj8;
        int i4;
        C22389Akp c22389Akp;
        Object obj9;
        Object obj10;
        int i5;
        Object obj11;
        Object obj12;
        int i6;
        C22389Akp c22389Akp2;
        switch (this.f869$t) {
            case 0:
                obj2 = this.A01;
                obj3 = this.A02;
                obj4 = this.A03;
                i = 0;
                return new C22389Akp(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 1:
                obj4 = this.A03;
                obj3 = this.A02;
                obj2 = this.A01;
                i = 1;
                return new C22389Akp(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 2:
                obj9 = this.A03;
                obj10 = this.A01;
                i5 = 2;
                c22389Akp2 = A06(obj9, obj10, interfaceC09350Kg, i5);
                c22389Akp2.A02 = obj;
                return c22389Akp2;
            case 3:
                obj4 = this.A03;
                obj3 = this.A02;
                obj2 = this.A01;
                i = 3;
                return new C22389Akp(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 4:
                obj11 = this.A01;
                obj12 = this.A03;
                i6 = 4;
                c22389Akp2 = A06(obj12, obj11, interfaceC09350Kg, i6);
                c22389Akp2.A02 = obj;
                return c22389Akp2;
            case 5:
                obj5 = this.A01;
                obj6 = this.A02;
                i2 = 5;
                c22389Akp = new C22389Akp(obj6, obj5, interfaceC09350Kg, i2);
                c22389Akp.A03 = obj;
                return c22389Akp;
            case 6:
                obj9 = this.A03;
                obj10 = this.A01;
                i5 = 6;
                c22389Akp2 = A06(obj9, obj10, interfaceC09350Kg, i5);
                c22389Akp2.A02 = obj;
                return c22389Akp2;
            case 7:
                function3 = (Function3) this.A02;
                pressGestureScopeImpl = (PressGestureScopeImpl) this.A03;
                c57329SlT = (C57329SlT) this.A01;
                i3 = 7;
                return new C22389Akp(pressGestureScopeImpl, c57329SlT, interfaceC09350Kg, function3, i3);
            case 8:
                function3 = (Function3) this.A02;
                pressGestureScopeImpl = (PressGestureScopeImpl) this.A03;
                c57329SlT = (C57329SlT) this.A01;
                i3 = 8;
                return new C22389Akp(pressGestureScopeImpl, c57329SlT, interfaceC09350Kg, function3, i3);
            case 9:
                function3 = (Function3) this.A01;
                pressGestureScopeImpl = (PressGestureScopeImpl) this.A02;
                c57329SlT = (C57329SlT) this.A03;
                i3 = 9;
                return new C22389Akp(pressGestureScopeImpl, c57329SlT, interfaceC09350Kg, function3, i3);
            case 10:
                obj7 = this.A02;
                obj8 = this.A01;
                i4 = 10;
                c22389Akp = new C22389Akp(obj7, obj8, interfaceC09350Kg, i4);
                c22389Akp.A03 = obj;
                return c22389Akp;
            case 11:
                obj4 = this.A03;
                obj3 = this.A02;
                obj2 = this.A01;
                i = 11;
                return new C22389Akp(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 12:
                obj5 = this.A01;
                obj6 = this.A02;
                i2 = 12;
                c22389Akp = new C22389Akp(obj6, obj5, interfaceC09350Kg, i2);
                c22389Akp.A03 = obj;
                return c22389Akp;
            case 13:
                obj5 = this.A01;
                obj6 = this.A02;
                i2 = 13;
                c22389Akp = new C22389Akp(obj6, obj5, interfaceC09350Kg, i2);
                c22389Akp.A03 = obj;
                return c22389Akp;
            case 14:
                return new C22389Akp(interfaceC09350Kg, (InterfaceC43091uq) this.A01);
            case 15:
                obj3 = this.A02;
                obj4 = this.A03;
                obj2 = this.A01;
                i = 15;
                return new C22389Akp(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 16:
                return A06(this.A03, this.A01, interfaceC09350Kg, 16);
            case 17:
                return new C22389Akp(this.A02, this.A01, interfaceC09350Kg, 17);
            case 18:
                obj7 = this.A02;
                obj8 = this.A01;
                i4 = 18;
                c22389Akp = new C22389Akp(obj7, obj8, interfaceC09350Kg, i4);
                c22389Akp.A03 = obj;
                return c22389Akp;
            case 19:
                obj5 = this.A01;
                obj6 = this.A02;
                i2 = 19;
                c22389Akp = new C22389Akp(obj6, obj5, interfaceC09350Kg, i2);
                c22389Akp.A03 = obj;
                return c22389Akp;
            case 20:
                obj11 = this.A01;
                obj12 = this.A03;
                i6 = 20;
                c22389Akp2 = A06(obj12, obj11, interfaceC09350Kg, i6);
                c22389Akp2.A02 = obj;
                return c22389Akp2;
            case 21:
                return new C22389Akp(this.A02, this.A01, interfaceC09350Kg, 21);
            case 22:
                obj4 = this.A03;
                obj2 = this.A01;
                obj3 = this.A02;
                i = 22;
                return new C22389Akp(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 23:
                obj3 = this.A02;
                obj2 = this.A01;
                obj4 = this.A03;
                i = 23;
                return new C22389Akp(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 24:
                obj7 = this.A02;
                obj8 = this.A01;
                i4 = 24;
                c22389Akp = new C22389Akp(obj7, obj8, interfaceC09350Kg, i4);
                c22389Akp.A03 = obj;
                return c22389Akp;
            case 25:
                obj2 = this.A01;
                obj4 = this.A03;
                obj3 = this.A02;
                i = 25;
                return new C22389Akp(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 26:
                obj7 = this.A02;
                obj8 = this.A01;
                i4 = 26;
                c22389Akp = new C22389Akp(obj7, obj8, interfaceC09350Kg, i4);
                c22389Akp.A03 = obj;
                return c22389Akp;
            case 27:
                obj2 = this.A01;
                obj4 = this.A03;
                obj3 = this.A02;
                i = 27;
                return new C22389Akp(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 28:
                obj2 = this.A01;
                obj3 = this.A02;
                obj4 = this.A03;
                i = 28;
                return new C22389Akp(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 29:
                obj2 = this.A01;
                obj4 = this.A03;
                obj3 = this.A02;
                i = 29;
                return new C22389Akp(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 30:
                obj4 = this.A03;
                obj2 = this.A01;
                obj3 = this.A02;
                i = 30;
                return new C22389Akp(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 31:
                obj3 = this.A02;
                obj2 = this.A01;
                obj4 = this.A03;
                i = 31;
                return new C22389Akp(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 32:
                obj4 = this.A03;
                obj2 = this.A01;
                obj3 = this.A02;
                i = 32;
                return new C22389Akp(obj4, obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj3 = this.A02;
                obj2 = this.A01;
                obj4 = this.A03;
                i = 33;
                return new C22389Akp(obj4, obj3, obj2, interfaceC09350Kg, i);
            case 34:
                obj9 = this.A03;
                obj10 = this.A01;
                i5 = 34;
                c22389Akp2 = A06(obj9, obj10, interfaceC09350Kg, i5);
                c22389Akp2.A02 = obj;
                return c22389Akp2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj7 = this.A02;
                obj8 = this.A01;
                i4 = 35;
                c22389Akp = new C22389Akp(obj7, obj8, interfaceC09350Kg, i4);
                c22389Akp.A03 = obj;
                return c22389Akp;
            case 36:
                obj9 = this.A03;
                obj10 = this.A01;
                i5 = 36;
                c22389Akp2 = A06(obj9, obj10, interfaceC09350Kg, i5);
                c22389Akp2.A02 = obj;
                return c22389Akp2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj9 = this.A03;
                obj10 = this.A01;
                i5 = 37;
                c22389Akp2 = A06(obj9, obj10, interfaceC09350Kg, i5);
                c22389Akp2.A02 = obj;
                return c22389Akp2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj9 = this.A03;
                obj10 = this.A01;
                i5 = 38;
                c22389Akp2 = A06(obj9, obj10, interfaceC09350Kg, i5);
                c22389Akp2.A02 = obj;
                return c22389Akp2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj4 = this.A03;
                obj2 = this.A01;
                obj3 = this.A02;
                i = 39;
                return new C22389Akp(obj4, obj3, obj2, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj9 = this.A03;
                obj10 = this.A01;
                i5 = 40;
                c22389Akp2 = A06(obj9, obj10, interfaceC09350Kg, i5);
                c22389Akp2.A02 = obj;
                return c22389Akp2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj9 = this.A03;
                obj10 = this.A01;
                i5 = 41;
                c22389Akp2 = A06(obj9, obj10, interfaceC09350Kg, i5);
                c22389Akp2.A02 = obj;
                return c22389Akp2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c22389Akp2 = new C22389Akp(this.A03, this.A01, interfaceC09350Kg, 42, 42);
                c22389Akp2.A02 = obj;
                return c22389Akp2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj9 = this.A03;
                obj10 = this.A01;
                i5 = 43;
                c22389Akp2 = A06(obj9, obj10, interfaceC09350Kg, i5);
                c22389Akp2.A02 = obj;
                return c22389Akp2;
            case 44:
                obj11 = this.A01;
                obj12 = this.A03;
                i6 = 44;
                c22389Akp2 = A06(obj12, obj11, interfaceC09350Kg, i6);
                c22389Akp2.A02 = obj;
                return c22389Akp2;
            case 45:
                C22389Akp c22389Akp3 = new C22389Akp((B5P) this.A03, interfaceC09350Kg);
                c22389Akp3.A01 = obj;
                return c22389Akp3;
            case 46:
                obj9 = this.A03;
                obj10 = this.A01;
                i5 = 46;
                c22389Akp2 = A06(obj9, obj10, interfaceC09350Kg, i5);
                c22389Akp2.A02 = obj;
                return c22389Akp2;
            case 47:
                obj9 = this.A03;
                obj10 = this.A01;
                i5 = 47;
                c22389Akp2 = A06(obj9, obj10, interfaceC09350Kg, i5);
                c22389Akp2.A02 = obj;
                return c22389Akp2;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj9 = this.A03;
                obj10 = this.A01;
                i5 = 48;
                c22389Akp2 = A06(obj9, obj10, interfaceC09350Kg, i5);
                c22389Akp2.A02 = obj;
                return c22389Akp2;
            default:
                obj9 = this.A03;
                obj10 = this.A01;
                i5 = 49;
                c22389Akp2 = A06(obj9, obj10, interfaceC09350Kg, i5);
                c22389Akp2.A02 = obj;
                return c22389Akp2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22389Akp) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:586:0x0387 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay;
        Object objInvoke;
        C0L8 c0l8;
        ECD ecd;
        C03G c03g;
        int i;
        Function2 function2;
        Object produceStateScopeImpl;
        Object obj2;
        int i2;
        int i3 = this.f869$t;
        switch (i3) {
            case 0:
                C0AY c0ay2 = C0AY.A02;
                int i4 = this.A00;
                if (i4 == 0) {
                    C0AX.A01(obj);
                    long j = AbstractC26622Cgn.A00;
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, j) == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj);
                        ((S77) this.A03).A04 = (TZ0) this.A02;
                        return C0Es.A00;
                    }
                    C0AX.A01(obj);
                }
                InterfaceC60160UBq interfaceC60160UBq = (InterfaceC60160UBq) this.A01;
                TZ0 tz0 = (TZ0) this.A02;
                this.A00 = 2;
                if (interfaceC60160UBq.AQJ(tz0, this) == c0ay2) {
                    return c0ay2;
                }
                ((S77) this.A03).A04 = (TZ0) this.A02;
                return C0Es.A00;
            case 1:
                C0AY c0ay3 = C0AY.A02;
                int i5 = this.A00;
                if (i5 == 0) {
                    C0AX.A01(obj);
                    InterfaceC60160UBq interfaceC60160UBq2 = (InterfaceC60160UBq) this.A03;
                    InterfaceC60050U5k interfaceC60050U5k = (InterfaceC60050U5k) this.A02;
                    this.A00 = 1;
                    if (interfaceC60160UBq2.AQJ(interfaceC60050U5k, this) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                InterfaceC76093eU interfaceC76093eU = (InterfaceC76093eU) this.A01;
                if (interfaceC76093eU != null) {
                    interfaceC76093eU.dispose();
                }
                return C0Es.A00;
            case 2:
                return A04(obj, this);
            case 3:
                c0ay = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                C58592TYp c58592TYp = (C58592TYp) this.A03;
                C27084Cob c27084Cob = c58592TYp.A00;
                U7M u7m = c58592TYp.A01;
                EnumC39729Ity enumC39729Ity = (EnumC39729Ity) this.A02;
                C22389Akp c22389AkpA06 = A06(c58592TYp, this.A01, null, 2);
                this.A00 = 1;
                objInvoke = AbstractC42831uN.A00(this, new C29044Dm6(enumC39729Ity, c27084Cob, u7m, null, c22389AkpA06));
                if (objInvoke == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 4:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                i2 = 1;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                Object obj3 = this.A02;
                function2 = (Function2) this.A01;
                produceStateScopeImpl = new C43230KbH(this.A03, obj3, 0);
                this.A00 = i2;
                objInvoke = function2.invoke(produceStateScopeImpl, this);
                if (objInvoke == c0ay) {
                }
                return C0Es.A00;
            case 5:
                c0ay = C0AY.A02;
                int i8 = this.A00;
                i2 = 1;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                Object obj4 = this.A03;
                function2 = (Function2) this.A01;
                produceStateScopeImpl = new C59830TyM(obj4, this.A02, 4);
                this.A00 = i2;
                objInvoke = function2.invoke(produceStateScopeImpl, this);
                if (objInvoke == c0ay) {
                }
                return C0Es.A00;
            case 6:
                c0ay = C0AY.A02;
                int i9 = this.A00;
                i = 1;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                U7M u7m2 = (U7M) this.A02;
                ScrollingLogic scrollingLogic = (ScrollingLogic) this.A03;
                scrollingLogic.A05 = u7m2;
                function2 = (Function2) this.A01;
                produceStateScopeImpl = scrollingLogic.A07;
                this.A00 = i;
                objInvoke = function2.invoke(produceStateScopeImpl, this);
                if (objInvoke == c0ay) {
                }
                return C0Es.A00;
            case 7:
            case 8:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            default:
                return A05(obj, this, i3);
            case 9:
                c0ay = C0AY.A02;
                int i10 = this.A00;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                Function3 function3 = (Function3) this.A01;
                Object obj5 = this.A02;
                C58570TUn c58570TUn = new C58570TUn(((C57329SlT) this.A03).A04);
                this.A00 = 1;
                objInvoke = function3.invoke(obj5, c58570TUn, this);
                if (objInvoke == c0ay) {
                }
                return C0Es.A00;
            case 10:
                c0ay = C0AY.A02;
                int i11 = this.A00;
                if (i11 == 0) {
                    C0AX.A01(obj);
                    obj2 = this.A03;
                    InterfaceC880948m interfaceC880948m = (InterfaceC880948m) this.A02;
                    this.A03 = obj2;
                    this.A00 = 1;
                    if (interfaceC880948m.Bcs(this) == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i11 != 1) {
                        if (i11 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj);
                        return C0Es.A00;
                    }
                    obj2 = this.A03;
                    C0AX.A01(obj);
                }
                Function2 function22 = (Function2) this.A01;
                this.A03 = null;
                this.A00 = 2;
                objInvoke = function22.invoke(obj2, this);
                if (objInvoke == c0ay) {
                }
                return C0Es.A00;
            case 11:
                c0ay = C0AY.A02;
                int i12 = this.A00;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                C56419S5n c56419S5n = (C56419S5n) this.A03;
                E71 e71 = c56419S5n.A00;
                C29063DmY c29063DmY = new C29063DmY(c56419S5n, (InterfaceC60153UAx) this.A02, (Function0) this.A01);
                this.A00 = 1;
                objInvoke = e71.ACG(this, c29063DmY);
                if (objInvoke == c0ay) {
                }
                return C0Es.A00;
            case 12:
                c0ay = C0AY.A02;
                int i13 = this.A00;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                Object obj6 = this.A03;
                Function3 function32 = (Function3) this.A01;
                Object obj7 = this.A02;
                this.A00 = 1;
                objInvoke = function32.invoke(obj6, obj7, this);
                if (objInvoke == c0ay) {
                }
                return C0Es.A00;
            case 13:
                c0ay = C0AY.A02;
                int i14 = this.A00;
                i = 1;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                C4D0 c4d0 = (C4D0) this.A03;
                function2 = (Function2) this.A01;
                produceStateScopeImpl = new ProduceStateScopeImpl((MutableState) this.A02, c4d0.getCoroutineContext());
                this.A00 = i;
                objInvoke = function2.invoke(produceStateScopeImpl, this);
                if (objInvoke == c0ay) {
                }
                return C0Es.A00;
            case 14:
                return A02(obj, this);
            case 15:
                return A03(obj, this);
            case 16:
                return A01(obj, this);
            case 17:
                C0AY c0ay4 = C0AY.A02;
                int i15 = this.A00;
                if (i15 == 0) {
                    C0AX.A01(obj);
                    c03g = (C03G) this.A01;
                    Pool pool = (Pool) this.A02;
                    this.A03 = c03g;
                    this.A00 = 1;
                    obj = pool.A00(this);
                    if (obj == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    c03g = (C03G) this.A03;
                    C0AX.A01(obj);
                }
                c03g.element = obj;
                return C0Es.A00;
            case 18:
                C0AY c0ay5 = C0AY.A02;
                int i16 = this.A00;
                try {
                    if (i16 == 0) {
                        C0AX.A01(obj);
                        Object obj8 = this.A03;
                        ECD ecd2 = (ECD) this.A02;
                        Function2 function23 = (Function2) this.A01;
                        this.A03 = ecd2;
                        this.A00 = 1;
                        obj = function23.invoke(obj8, this);
                        ecd = ecd2;
                        if (obj == c0ay5) {
                            return c0ay5;
                        }
                    } else {
                        if (i16 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        ECD ecd3 = (ECD) this.A03;
                        C0AX.A01(obj);
                        ecd = ecd3;
                    }
                } catch (Throwable th) {
                    obj = AbstractC22352AkD.A0u(th);
                }
                Throwable thA00 = C0AW.A00(obj);
                if (thA00 == null) {
                    ((AbstractC879847y) ecd).A0U(obj);
                } else {
                    ecd.AH8(thA00);
                }
                return C0Es.A00;
            case 19:
                C0AY c0ay6 = C0AY.A02;
                int i17 = this.A00;
                try {
                    if (i17 == 0) {
                        C0AX.A01(obj);
                        Object obj9 = this.A03;
                        Function2 function24 = (Function2) this.A01;
                        this.A00 = 1;
                        obj = function24.invoke(obj9, this);
                        if (obj == c0ay6) {
                            return c0ay6;
                        }
                    } else {
                        if (i17 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj);
                    }
                    ((C102984rc) this.A02).A00(obj);
                } catch (CancellationException unused) {
                    C102984rc c102984rc = (C102984rc) this.A02;
                    c102984rc.A03 = true;
                    C102994rd c102994rd = c102984rc.A00;
                    if (c102994rd != null && c102994rd.A00.cancel(true)) {
                        c102984rc.A02 = null;
                        c102984rc.A00 = null;
                        c102984rc.A01 = null;
                    }
                } catch (Throwable th2) {
                    ((C102984rc) this.A02).A01(th2);
                }
                return C0Es.A00;
            case 20:
                return A00(obj, this);
            case 21:
                C0AY c0ay7 = C0AY.A02;
                int i18 = this.A00;
                if (i18 == 0) {
                    C0AX.A01(obj);
                    c0l8 = (C0L8) this.A02;
                    ListenableFuture listenableFuture = (ListenableFuture) this.A01;
                    this.A03 = c0l8;
                    this.A00 = 1;
                    obj = AbstractC46997MZt.A00(listenableFuture, this);
                    if (obj == c0ay7) {
                        return c0ay7;
                    }
                } else {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    c0l8 = (C0L8) this.A03;
                    C0AX.A01(obj);
                }
                return c0l8.apply(obj);
            case 22:
                c0ay = C0AY.A02;
                int i19 = this.A00;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                Function3 function33 = (Function3) this.A03;
                Object obj10 = this.A01;
                C23219AzD c23219AzD = new C23219AzD((CancellationException) this.A02);
                this.A00 = 1;
                objInvoke = function33.invoke(obj10, c23219AzD, this);
                if (objInvoke == c0ay) {
                }
                return C0Es.A00;
            case 23:
                c0ay = C0AY.A02;
                int i20 = this.A00;
                if (i20 != 0) {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                Function3 function34 = (Function3) this.A02;
                Object obj11 = this.A01;
                Throwable th3 = (Throwable) this.A03;
                Ma7.A00(th3);
                C23220AzE c23220AzE = new C23220AzE(th3);
                this.A00 = 1;
                objInvoke = function34.invoke(obj11, c23220AzE, this);
                if (objInvoke == c0ay) {
                }
                return C0Es.A00;
            case 30:
                C0AY c0ay8 = C0AY.A02;
                int i21 = this.A00;
                if (i21 == 0) {
                    C0AX.A01(obj);
                    PasskeyService passkeyService = (PasskeyService) this.A03;
                    C36912HfM c36912HfM = new C36912HfM(passkeyService, this.A02, null, 1);
                    this.A00 = 1;
                    obj = PasskeyService.A02(passkeyService, this, c36912HfM);
                    if (obj == c0ay8) {
                        return c0ay8;
                    }
                } else {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                MO9 mo9 = (MO9) obj;
                if (mo9 != null) {
                    AbstractC46779MPl abstractC46779MPl = mo9.A00;
                    C24750yX.A0K(abstractC46779MPl, "null cannot be cast to non-null type androidx.credentials.PublicKeyCredential");
                    A07((C46090Lpv) this.A01, ((LKO) abstractC46779MPl).A00, this, false);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c0ay = C0AY.A02;
                int i22 = this.A00;
                if (i22 != 0) {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                C4D0 c4d02 = (C4D0) this.A03;
                C51092Nv c51092Nv = (C51092Nv) this.A02;
                InterfaceC09530Lf coroutineContext = c4d02.getCoroutineContext();
                C24750yX.A0G(coroutineContext, 0);
                c51092Nv.A00 = coroutineContext;
                Function2 function25 = (Function2) this.A01;
                Object obj12 = this.A02;
                this.A00 = 1;
                objInvoke = function25.invoke(obj12, this);
                if (objInvoke == c0ay) {
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22389Akp(B5P b5p, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f869$t = 45;
        this.A03 = b5p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22389Akp(Object obj, Object obj2, Object obj3, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f869$t = i;
        this.A03 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22389Akp(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f869$t = i;
        this.A02 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22389Akp(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.f869$t = i;
        this.A03 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22389Akp(InterfaceC09350Kg interfaceC09350Kg, InterfaceC43091uq interfaceC43091uq) {
        super(2, interfaceC09350Kg);
        this.f869$t = 14;
        this.A01 = interfaceC43091uq;
    }
}

package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.firebase.iid.FirebaseInstanceId;
import com.instagram.common.notifications.push.intf.PushChannelType;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.1Cq */
/* loaded from: classes2.dex */
public final class C28131Cq implements C4FF {
    public final C273418w A01;
    public final C273418w A02;
    public final Context A03;
    public TriState A00 = TriState.UNSET;
    public final AtomicBoolean A04 = new AtomicBoolean(false);

    public C28131Cq() {
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A03 = contextA00;
        this.A02 = C273518x.A00(16639);
        this.A01 = C273518x.A00(65727);
    }

    private final C5JF A00() {
        return ((C32141Yf) this.A02.A00.get()).A01(EnumC32161Yh.FCM);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0086  */
    @Override // p000X.C4FF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void ARl(FbUserSession fbUserSession) throws Throwable {
        C32291Zb c32291ZbA00;
        TriState triStateValueOf;
        TriState triStateValueOf2;
        String str = "FIREBASE_INIT_OPTIONS_MISSING";
        if (this.A04.compareAndSet(false, true)) {
            C32301Zf c32301ZfA00 = null;
            try {
                c32291ZbA00 = AbstractC32261Yu.A00(new C32251Yt(this.A03));
                if (c32291ZbA00 == null) {
                    try {
                        try {
                            C18960nH.A0E("FcmTokenInitializerImpl", "Cannot get FirebaseOptions");
                        } catch (Throwable th) {
                            th = th;
                            if (c32301ZfA00 != null) {
                                z = true;
                            }
                            triStateValueOf = TriState.valueOf(z);
                            this.A00 = triStateValueOf;
                            if (triStateValueOf == TriState.NO) {
                                str = "FIREBASE_INIT";
                            } else if (c32291ZbA00 != null) {
                                str = "FIREBASE_INIT_FAILED";
                            }
                            A00().A08(str, "init");
                            throw th;
                        }
                    } catch (Exception e) {
                        e = e;
                        C18960nH.A0H("FcmTokenInitializerImpl", "Exception while initializing FirebaseApp", e);
                        triStateValueOf2 = TriState.valueOf(c32301ZfA00 != null);
                        this.A00 = triStateValueOf2;
                        if (triStateValueOf2 == TriState.NO) {
                        }
                        A00().A08(str, "init");
                    }
                }
                c32301ZfA00 = C32301Zf.A00();
                C32301Zf.A01(c32301ZfA00);
                if (AbstractC29281Ij.A0A(c32301ZfA00.A04)) {
                    C18960nH.A0O("FcmTokenInitializerImpl", "Failed to initialize default FirebaseApp: %s", "UnknownFirebaseAppName");
                }
                triStateValueOf2 = TriState.valueOf(true);
            } catch (Exception e2) {
                e = e2;
                c32291ZbA00 = null;
            } catch (Throwable th2) {
                th = th2;
                c32291ZbA00 = null;
                triStateValueOf = TriState.valueOf(z);
                this.A00 = triStateValueOf;
                if (triStateValueOf == TriState.NO) {
                }
                A00().A08(str, "init");
                throw th;
            }
            this.A00 = triStateValueOf2;
            if (triStateValueOf2 == TriState.NO) {
                str = "FIREBASE_INIT";
            } else if (c32291ZbA00 != null) {
                str = "FIREBASE_INIT_FAILED";
            }
            A00().A08(str, "init");
        }
    }

    @Override // p000X.C4FF
    public void BjB() {
    }

    @Override // p000X.C4FF
    public boolean Bn1(FbUserSession fbUserSession, String str) throws Throwable {
        boolean z;
        String strA05;
        C24750yX.A0G(fbUserSession, 0);
        ARl(fbUserSession);
        if (C18N.A1X(C1CO.A08(), 36324325128689140L)) {
            C0K4 c0k4 = ((C5JJ) C5JJ.A02.getValue()).A01;
            QuickPerformanceLogger quickPerformanceLogger = (QuickPerformanceLogger) c0k4.getValue();
            if (quickPerformanceLogger != null) {
                quickPerformanceLogger.markerStart(875307100);
            }
            QuickPerformanceLogger quickPerformanceLogger2 = (QuickPerformanceLogger) c0k4.getValue();
            if (quickPerformanceLogger2 != null) {
                quickPerformanceLogger2.markerPoint(875307100, C46395LzO.A00.A00);
            }
        }
        try {
            A00().A08("ATTEMPT", str);
            FirebaseInstanceId firebaseInstanceId = FirebaseInstanceId.getInstance(C32301Zf.A00());
            if (firebaseInstanceId == null) {
                Context context = this.A03;
                C32301Zf c32301ZfA00 = C32301Zf.A00();
                if (c32301ZfA00.A08.compareAndSet(false, true)) {
                    synchronized (C32301Zf.A09) {
                        try {
                            C32301Zf.A0A.remove(c32301ZfA00.A04);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    Iterator it = c32301ZfA00.A06.iterator();
                    if (it.hasNext()) {
                        it.next();
                        throw AnonymousClass001.A0R("onDeleted");
                    }
                }
                if (!AbstractC32261Yu.A02(context)) {
                    C273418w.A06(this.A01).DBR("FCM", "FirebaseApp Re-initialization failed");
                    throw AnonymousClass001.A0J("FirebaseApp Re-initialization failed");
                }
                firebaseInstanceId = FirebaseInstanceId.getInstance(C32301Zf.A00());
            }
            strA05 = firebaseInstanceId.A05("622912139302", "FCM");
        } catch (Exception e) {
            C5JF c5jfA00 = A00();
            TriState triState = this.A00;
            TriState triState2 = TriState.NO;
            if (triState == triState2) {
                C18960nH.A0F("FcmTokenInitializerImpl", "FirebaseApp cannot be initialized");
                z = true;
            } else {
                z = false;
            }
            StringBuilder sbA0o = AnonymousClass001.A0o(e.getMessage() == null ? "dem" : e.getMessage());
            if (z) {
                sbA0o.append("_PERMANENT");
            }
            c5jfA00.A08(C24750yX.A03(sbA0o), str);
            if (C1CO.A0C(36324325128689140L)) {
                C5JJ c5jj = (C5JJ) C5JJ.A02.getValue();
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                C46392LzL c46392LzL = C46392LzL.A00;
                C0K4 c0k42 = c5jj.A01;
                QuickPerformanceLogger quickPerformanceLogger3 = (QuickPerformanceLogger) c0k42.getValue();
                if (quickPerformanceLogger3 != null) {
                    quickPerformanceLogger3.markerAnnotate(875307100, "error", message);
                }
                QuickPerformanceLogger quickPerformanceLogger4 = (QuickPerformanceLogger) c0k42.getValue();
                if (quickPerformanceLogger4 != null) {
                    quickPerformanceLogger4.markerEnd(875307100, ((AbstractC46396LzQ) c46392LzL).A00);
                }
                Iterator it2 = c5jj.A00.iterator();
                if (it2.hasNext()) {
                    it2.next();
                    throw AnonymousClass001.A0R("onFCMRegistrationFailure");
                }
            }
            if (this.A00 != triState2) {
                return true;
            }
        }
        if (AbstractC29281Ij.A0A(strA05)) {
            throw AnonymousClass001.A0J(AbstractC10760Rg.A0Z("Token is null or empty: ", strA05));
        }
        C32171Yi c32171YiA00 = ((C32141Yf) C273418w.A0D(this.A02)).A00(EnumC32161Yh.FCM);
        c32171YiA00.A0A(fbUserSession, strA05, c32171YiA00.A00());
        NHQ.A02(AbstractC187008qz.A00(), EnumC56826SXo.FB, PushChannelType.A04, AbstractC155687Op.A01);
        A00().A08("SUCCESS", str);
        if (C1CO.A0C(36324325128689140L)) {
            C5JJ c5jj2 = (C5JJ) C5JJ.A02.getValue();
            C46393LzM c46393LzM = C46393LzM.A00;
            QuickPerformanceLogger quickPerformanceLogger5 = (QuickPerformanceLogger) c5jj2.A01.getValue();
            if (quickPerformanceLogger5 != null) {
                quickPerformanceLogger5.markerEnd(875307100, ((AbstractC46396LzQ) c46393LzM).A00);
            }
            Iterator it3 = c5jj2.A00.iterator();
            if (it3.hasNext()) {
                it3.next();
                throw AnonymousClass001.A0R("onFCMRegistrationSuccess");
            }
        }
        return false;
    }

    @Override // p000X.C4FF
    public boolean Cpf(String str) throws IOException {
        C1BN.A0C();
        A00().A02.A04();
        try {
            FirebaseInstanceId firebaseInstanceId = FirebaseInstanceId.getInstance(C32301Zf.A00());
            if (firebaseInstanceId != null) {
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    throw AnonymousClass001.A0H("MAIN_THREAD");
                }
                String strA02 = FirebaseInstanceId.A02();
                C36911ia c36911ia = firebaseInstanceId.A00;
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("iid-operation", "delete");
                bundleA0G.putString("delete", ConstantsKt.CAMERA_ID_BACK);
                C36911ia.A01(C36911ia.A00(bundleA0G, c36911ia, strA02, "*", "*"), firebaseInstanceId, c36911ia);
                firebaseInstanceId.A06();
            }
            A00().A02.A04();
            return false;
        } catch (IOException e) {
            C5JF c5jfA00 = A00();
            e.getMessage();
            c5jfA00.A02.A04();
            return true;
        }
    }
}

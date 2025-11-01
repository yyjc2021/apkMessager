package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.util.TriState;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.BlueService;
import com.facebook.fbservice.service.BlueServiceLogic;
import com.facebook.fbservice.service.IBlueService;
import com.facebook.fbservice.service.ICompletionHandler;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.fury.context.ReqContext;
import com.facebook.fury.context.ReqContextTypeResolver;
import com.google.common.base.Preconditions;
import java.util.concurrent.ExecutorService;
import p000X.AbstractC10760Rg;
import p000X.C0DX;
import p000X.C1ER;

/* renamed from: X.1ER */
/* loaded from: classes2.dex */
public final class C1ER {
    public Handler A00;
    public C4J4 A01;
    public C3CM A03;
    public OWE A05;
    public IBlueService A06;
    public String A07;
    public boolean A08;
    public boolean A0A;
    public final int A0B;
    public final Context A0C;
    public final Bundle A0D;
    public final FbUserSession A0E;
    public final C49Y A0F;
    public final C1EU A0G;
    public final CallerContext A0H;
    public final C0NH A0I;
    public final C1EY A0J;
    public final C1EZ A0K;
    public final C0M4 A0L;
    public final C0M4 A0M;
    public final String A0N;
    public final InterfaceC90234Iy A0O;
    public final ExecutorService A0Q;
    public final C0M4 A0P = new C271818c(16477);
    public boolean A09 = false;
    public C1ES A04 = C1ES.INIT;
    public TriState A02 = TriState.UNSET;

    /* JADX WARN: Removed duplicated region for block: B:48:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1ER(Context context, Bundle bundle, FbUserSession fbUserSession, InterfaceC90234Iy interfaceC90234Iy, CallerContext callerContext, String str, int i) {
        String str2;
        boolean z = false;
        C271818c c271818c = new C271818c(16478);
        ExecutorService executorService = (ExecutorService) C272118f.A01(16414);
        C272118f.A01(66298);
        C1EU c1eu = (C1EU) AbstractC272018e.A08(context, null, 65692);
        C0NH c0nh = (C0NH) C272118f.A01(65727);
        C271918d c271918d = new C271918d(98516);
        C49Y c49y = (C49Y) C28231Dh.A01(context, 65622);
        this.A0C = context;
        this.A0J = new ServiceConnection() { // from class: X.1EY
            public final ReqContext A00;

            public C1EY() {
                ReqContext reqContextA04 = C03H.A04("DefaultBlueServiceOperation", ReqContextTypeResolver.resolveName("blue_service_queue"));
                reqContextA04.close();
                this.A00 = reqContextA04;
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                ReqContext reqContext = this.A00;
                ReqContext reqContextA02 = C03H.A02(reqContext, reqContext.getTag(), ReqContextTypeResolver.resolveName("blue_service_queue"));
                try {
                    C1ER c1er = this.A01;
                    IBlueService iBlueServiceA01 = BlueServiceLogic.A01(iBinder);
                    if (!c1er.A01.A02) {
                        c1er.A06 = iBlueServiceA01;
                        C1ER.A01(c1er);
                    }
                } finally {
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                ReqContext reqContext = this.A00;
                ReqContext reqContextA02 = C03H.A02(reqContext, reqContext.getTag(), ReqContextTypeResolver.resolveName("blue_service_queue"));
                try {
                    C1ER c1er = this.A01;
                    c1er.A06 = null;
                    if (c1er.A04 == C1ES.OPERATION_QUEUED) {
                        c1er.A06(OperationResult.A03(EnumC37701k2.ORCA_SERVICE_IPC_FAILURE, "BlueService disconnected"));
                    }
                } finally {
                }
            }
        };
        this.A0L = c271818c;
        this.A0Q = executorService;
        this.A0K = new C1EZ(this);
        this.A0G = c1eu;
        this.A0I = c0nh;
        this.A0N = str;
        Bundle bundle2 = new Bundle(bundle);
        this.A0D = bundle2;
        this.A0B = i;
        this.A0H = callerContext;
        this.A0O = interfaceC90234Iy;
        this.A01 = new C4J4() { // from class: X.1Ea
            public C28381Ea() {
            }

            @Override // p000X.C4J4
            public void A06() {
                C1ER c1er = this.A00;
                synchronized (c1er) {
                    if (c1er.A04 == C1ES.INIT) {
                        C18960nH.A0H("DefaultBlueServiceOperation", "onDisposeInternal() was called with INIT state", new IllegalStateException());
                    }
                    c1er.A04 = C1ES.COMPLETED;
                    c1er.A07 = null;
                    if (c1er.A08) {
                        try {
                            C1EU c1eu2 = c1er.A0G;
                            C1EY c1ey = c1er.A0J;
                            C24750yX.A0G(c1ey, 0);
                            c1eu2.A00.unbindService(c1ey);
                        } catch (IllegalArgumentException unused) {
                        }
                        c1er.A08 = false;
                    }
                    c1er.A06 = null;
                    OWE owe = c1er.A05;
                    if (owe != null) {
                        owe.DDQ();
                    }
                    c1er.A0K.cancel(false);
                }
            }
        };
        this.A0M = c271918d;
        this.A0F = c49y;
        ViewerContext viewerContextBO8 = (ViewerContext) bundle2.getParcelable("overridden_viewer_context");
        if (viewerContextBO8 != null) {
            str2 = !z ? "VCM Overridden VC" : "overridden VC in param";
        } else {
            viewerContextBO8 = interfaceC90234Iy.BO8();
            if (viewerContextBO8 != null) {
                bundle2.putParcelable("overridden_viewer_context", viewerContextBO8);
                z = true;
                if (!z) {
                }
            } else {
                viewerContextBO8 = interfaceC90234Iy.BO7() != null ? interfaceC90234Iy.BO7() : ViewerContext.A01;
                str2 = "VCM";
            }
        }
        C1Ec.A00(viewerContextBO8.mUserId, ((FbUserSessionImpl) fbUserSession).A02, AbstractC10760Rg.A0Z("FbUserSession propagation mismatch in DefaultBlueServiceOperation between propagated session and ", str2), str);
        this.A0E = ((C19p) C272118f.A01(66011)).A06(viewerContextBO8);
        C17890lF c17890lFA00 = C17890lF.A00();
        C24750yX.A0C(c17890lFA00);
        bundle2.putString("calling_process_name", c17890lFA00.A00);
        C1Ee c1Ee = (C1Ee) AnonymousClass039.A00(context, C1Ee.class);
        if (c1Ee != null) {
            c1Ee.CmF(this.A01);
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 X.1ER) */
    public static synchronized C1EZ A00(C1ER c1er, boolean z) {
        C1EZ c1ez;
        synchronized (c1er) {
            if (c1er.A01.A02) {
                c1ez = c1er.A0K;
            } else {
                C1ES c1es = c1er.A04;
                Preconditions.checkState(c1es == C1ES.INIT, "Incorrect operation state %s", c1es);
                c1er.A04 = C1ES.READY_TO_QUEUE;
                if (Looper.myLooper() != null) {
                    c1er.A00 = new Handler();
                }
                OWE owe = c1er.A05;
                if (owe != null) {
                    owe.ABM();
                }
                A03(c1er, !z);
                c1ez = c1er.A0K;
            }
        }
        return c1ez;
    }

    public static void A01(C1ER c1er) {
        String str = c1er.A0N;
        C02M.A04("DefaultBlueServiceOperation", str, "%s.maybeStartAndRegister(%s)", -1618859090);
        try {
            if (c1er.A04 == C1ES.READY_TO_QUEUE) {
                if (str != null) {
                    boolean z = c1er.A07 == null;
                    if (z) {
                        try {
                            boolean z2 = c1er.A0B == 1;
                            c1er.A07 = c1er.A06.DCW(c1er.A0D, C1CL.A02(c1er.A0E), c1er.A0H, new ICompletionHandler.Stub() { // from class: com.facebook.fbservice.ops.DefaultBlueServiceOperation$3
                                public DefaultBlueServiceOperation$3() {
                                    C0DX.A09(608762445, C0DX.A03(-1826168735));
                                }

                                @Override // com.facebook.fbservice.service.ICompletionHandler
                                public void CIW(OperationResult operationResult) {
                                    int iA03 = C0DX.A03(-2015683598);
                                    this.A00.A06(operationResult);
                                    C0DX.A09(-1744303350, iA03);
                                }

                                @Override // com.facebook.fbservice.service.ICompletionHandler
                                public void CIY(final OperationResult operationResult) {
                                    int iA03 = C0DX.A03(-626413271);
                                    final C1ER c1er2 = this.A00;
                                    if (!c1er2.A01.A02 && !c1er2.A0A) {
                                        C1ER.A02(c1er2, new Runnable() { // from class: X.3Xf
                                            public static final String __redex_internal_original_name = "DefaultBlueServiceOperation$4";

                                            @Override // java.lang.Runnable
                                            public void run() {
                                                C3CM c3cm;
                                                C1ER c1er22 = c1er2;
                                                if (c1er22.A01.A02) {
                                                    return;
                                                }
                                                OperationResult operationResult2 = operationResult;
                                                if (c1er22.A0K.isDone() || (c3cm = c1er22.A03) == null) {
                                                    return;
                                                }
                                                c3cm.A00(operationResult2);
                                            }
                                        }, AbstractC10760Rg.A0Z("ReportProgress-", c1er2.A0N));
                                    }
                                    C0DX.A09(800762246, iA03);
                                }
                            }, str, z2, c1er.A09);
                            if (c1er.A06 == null) {
                                throw new RemoteException("mBlueService is null");
                            }
                            c1er.A04 = C1ES.OPERATION_QUEUED;
                        } catch (RemoteException e) {
                            c1er.A06(OperationResult.A03(EnumC37701k2.ORCA_SERVICE_IPC_FAILURE, AbstractC10760Rg.A1C("BlueService.startOperationWithCompletionHandlerAppInit failed due to ", e)));
                        }
                    } else {
                        Preconditions.checkState(z, "Non-null operation id");
                    }
                } else {
                    Preconditions.checkNotNull(str, "Null operation type");
                }
                throw C0RU.createAndThrow();
            }
            C0NH c0nh = c1er.A0I;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("maybeStartAndRegister called in wrong state. triedBindingLocally=");
            sbA0k.append(c1er.A02);
            sbA0k.append(AbstractC93724aA.A00(225));
            AnonymousClass001.A1H(sbA0k, c1er.A04);
            c0nh.DBI("DefaultBlueServiceOperation_START_AND_REGISTER_CALLED_UNEXPECTINGLY", C18P.A0n(", operationType=", str, sbA0k));
            C02M.A00(-240975518);
        } catch (Throwable th) {
            C02M.A00(1369040460);
            throw th;
        }
    }

    public static void A02(C1ER c1er, Runnable runnable, String str) {
        C02M.A05(str, -95851102);
        try {
            Handler handler = c1er.A00;
            if (handler != null) {
                handler.post(runnable);
            } else {
                c1er.A0Q.execute(runnable);
            }
            C02M.A00(-198252483);
        } catch (Throwable th) {
            C02M.A00(-1116980921);
            throw th;
        }
    }

    public static void A03(C1ER c1er, boolean z) {
        if (c1er.A01.A02 || c1er.A04 != C1ES.READY_TO_QUEUE) {
            return;
        }
        c1er.A0P.get();
        if (z) {
            c1er.A02 = TriState.YES;
            c1er.A06 = (IBlueService) c1er.A0L.get();
            A01(c1er);
            return;
        }
        c1er.A02 = TriState.NO;
        Intent intent = new Intent(c1er.A0C, (Class<?>) BlueService.class);
        String str = c1er.A0N;
        try {
            if (c1er.A0G.A00(intent, c1er.A0J)) {
                c1er.A08 = true;
            } else {
                c1er.A06(OperationResult.A03(EnumC37701k2.ORCA_SERVICE_IPC_FAILURE, "Bind to BlueService failed"));
            }
        } catch (RuntimeException e) {
            throw C18N.A0r(AbstractC10760Rg.A0k("Binding BlueService for `", str, "` threw an exception."), e);
        }
    }

    public synchronized C1EZ A04() {
        C1EZ c1ez;
        if (this.A01.A02) {
            c1ez = this.A0K;
        } else {
            C1ES c1es = this.A04;
            Preconditions.checkState(C18O.A1W(c1es, C1ES.INIT), "Incorrect operation state %s", c1es);
            this.A04 = C1ES.READY_TO_QUEUE;
            this.A00 = AnonymousClass001.A09();
            OWE owe = this.A05;
            if (owe != null) {
                owe.ABM();
            }
            A02(this, new Runnable() { // from class: X.5xr
                public static final String __redex_internal_original_name = "DefaultBlueServiceOperation$2";

                @Override // java.lang.Runnable
                public void run() {
                    C1ER.A03(this.A00, false);
                }
            }, "BindToService(false)");
            c1ez = this.A0K;
        }
        return c1ez;
    }

    public C1ER A05(OWE owe) {
        OWE owe2;
        C1ES c1es = this.A04;
        C1ES c1es2 = C1ES.READY_TO_QUEUE;
        if ((c1es == c1es2 || c1es == C1ES.OPERATION_QUEUED) && (owe2 = this.A05) != null) {
            owe2.DDQ();
        }
        this.A05 = owe;
        C1ES c1es3 = this.A04;
        if (c1es3 == c1es2 || c1es3 == C1ES.OPERATION_QUEUED) {
            owe.ABM();
        }
        return this;
    }

    public void A06(OperationResult operationResult) {
        C4J4 c4j4 = this.A01;
        if (c4j4.A02) {
            return;
        }
        C1ES c1es = this.A04;
        C1ES c1es2 = C1ES.COMPLETED;
        if (c1es != c1es2) {
            this.A04 = c1es2;
            this.A07 = null;
            if (this.A08) {
                try {
                    C1EU c1eu = this.A0G;
                    C1EY c1ey = this.A0J;
                    C24750yX.A0G(c1ey, 0);
                    c1eu.A00.unbindService(c1ey);
                } catch (IllegalArgumentException unused) {
                }
                this.A08 = false;
            }
            if (this.A0A) {
                c4j4.A04();
                return;
            }
            String str = this.A0N;
            A02(this, new L7C(str) { // from class: X.2NP
                public static final String __redex_internal_original_name = "DefaultBlueServiceOperation$5";
                public final /* synthetic */ OperationResult A01;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C2NP(OperationResult operationResult2, String str2) {
                    super("DefaultBlueServiceOperation-Completed", str2);
                    operationResult = operationResult2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    Throwable serviceException;
                    C1ER c1er = this.A00;
                    C4J4 c4j42 = c1er.A01;
                    if (c4j42.A02) {
                        return;
                    }
                    OperationResult operationResult2 = operationResult;
                    OWE owe = c1er.A05;
                    if (owe != null) {
                        owe.DDQ();
                    }
                    if (operationResult2.success) {
                        c1er.A0K.A02(operationResult2);
                    } else {
                        if (c1er.A0B != 1 || (serviceException = operationResult2.errorThrowable) == null) {
                            serviceException = new ServiceException(operationResult2);
                        }
                        C48B c48b = (C48B) AnonymousClass039.A00(c1er.A0C, C48B.class);
                        if (c48b == null) {
                            c1er.A0M.get();
                            if (C64952ws.A00(serviceException)) {
                                c1er.A0F.Cur(AnonymousClass001.A08(BlueServiceOperationFactory.BLUESERVICE_NO_AUTH));
                            }
                        } else if (!c48b.BQw(serviceException)) {
                        }
                        c1er.A0K.setException(serviceException);
                    }
                    c4j42.A04();
                }
            }, AbstractC10760Rg.A0Z("ReportCompleted-", str2));
        }
    }
}

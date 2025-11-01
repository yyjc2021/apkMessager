package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.service.BlueService;
import com.facebook.fbservice.service.IBlueService;
import com.facebook.fbservice.service.ICompletionHandler;
import com.facebook.fbservice.service.OperationResult;
import com.google.common.base.Preconditions;
import java.util.concurrent.ExecutorService;
import p000X.C0DX;
import p000X.NOz;
import p000X.OB7;

/* loaded from: classes9.dex */
public final class NOz {
    public Context A00;
    public Context A01;
    public Bundle A02;
    public Handler A03;
    public FbUserSession A04;
    public InterfaceC90234Iy A05;
    public CallerContext A06;
    public C1BZ A07;
    public NCF A08;
    public NR1 A09;
    public N1H A0A;
    public EnumC46567MFu A0B;
    public OWE A0C;
    public IBlueService A0D;
    public C0M4 A0E;
    public InterfaceC76673fl A0F;
    public String A0G;
    public String A0H;
    public ExecutorService A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;

    private void A00() {
        if (this.A0D.CmD(new ICompletionHandler.Stub() { // from class: com.facebook.fbservice.ops.BlueServiceOperation$1
            {
                C0DX.A09(-1486048397, C0DX.A03(1125336763));
            }

            @Override // com.facebook.fbservice.service.ICompletionHandler
            public void CIW(OperationResult operationResult) {
                int iA03 = C0DX.A03(-1192193289);
                NOz.A05(this.A00, operationResult);
                C0DX.A09(-366974591, iA03);
            }

            @Override // com.facebook.fbservice.service.ICompletionHandler
            public void CIY(OperationResult operationResult) {
                int iA03 = C0DX.A03(2039057230);
                NOz nOz = this.A00;
                if (!nOz.A0M) {
                    OB7 ob7 = new OB7(this, operationResult);
                    Handler handler = nOz.A03;
                    if (handler != null) {
                        handler.post(ob7);
                    } else {
                        nOz.A0I.execute(ob7);
                    }
                }
                C0DX.A09(-1435073109, iA03);
            }
        }, this.A0G)) {
            this.A0N = true;
        } else {
            A05(this, OperationResult.A03(EnumC37701k2.ORCA_SERVICE_IPC_FAILURE, AbstractC10760Rg.A0Z("Unknown operation: ", this.A0G)));
        }
    }

    public static void A01(NOz nOz) {
        if (nOz.A0D != null) {
            A02(nOz);
            return;
        }
        if (nOz.A0K) {
            return;
        }
        nOz.A0E.get();
        if (nOz.A01.bindService(C18N.A0E(nOz.A00, BlueService.class), nOz.A09, 513)) {
            nOz.A0K = true;
        } else {
            A05(nOz, OperationResult.A03(EnumC37701k2.ORCA_SERVICE_IPC_FAILURE, C18M.A00(681)));
        }
    }

    public static void A02(NOz nOz) {
        EnumC37701k2 enumC37701k2;
        String str;
        EnumC46567MFu enumC46567MFu = nOz.A0B;
        if (enumC46567MFu == EnumC46567MFu.READY_TO_QUEUE) {
            Preconditions.checkNotNull(nOz.A0H, "Null operation type");
            Preconditions.checkState(AnonymousClass001.A1T(nOz.A0G), "Non-null operation id");
            Preconditions.checkState(!nOz.A0N, "Registered for completion and haven't yet sent");
            try {
                IBlueService iBlueService = nOz.A0D;
                String str2 = nOz.A0H;
                nOz.A0G = iBlueService.DCV(nOz.A02, C1CL.A02(nOz.A04), nOz.A06, str2, nOz.A0O);
                if (nOz.A0D == null) {
                    throw new RemoteException();
                }
                nOz.A00();
                nOz.A0B = EnumC46567MFu.OPERATION_QUEUED;
                return;
            } catch (RemoteException unused) {
                enumC37701k2 = EnumC37701k2.ORCA_SERVICE_IPC_FAILURE;
                str = "BlueService.<method> or registerCompletionHandler failed";
            }
        } else {
            if (enumC46567MFu != EnumC46567MFu.OPERATION_QUEUED) {
                return;
            }
            Preconditions.checkNotNull(nOz.A0G, "null operation id");
            if (nOz.A0N) {
                return;
            }
            try {
                nOz.A00();
                return;
            } catch (RemoteException unused2) {
                enumC37701k2 = EnumC37701k2.ORCA_SERVICE_IPC_FAILURE;
                str = "BlueService.registerCompletionHandler failed";
            }
        }
        A05(nOz, OperationResult.A03(enumC37701k2, str));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A03(NOz nOz) {
        boolean z;
        EnumC46567MFu enumC46567MFu = nOz.A0B;
        EnumC46567MFu enumC46567MFu2 = EnumC46567MFu.INIT;
        if (enumC46567MFu != enumC46567MFu2) {
            z = enumC46567MFu == EnumC46567MFu.COMPLETED;
        }
        Preconditions.checkState(z);
        nOz.A0B = enumC46567MFu2;
        nOz.A0H = null;
        nOz.A0O = false;
        nOz.A02 = null;
        nOz.A06 = null;
        nOz.A04 = C19p.A07;
        nOz.A0G = null;
        nOz.A0N = false;
        A04(nOz);
        nOz.A0D = null;
    }

    public static void A04(NOz nOz) {
        if (nOz.A0K) {
            try {
                nOz.A01.unbindService(nOz.A09);
            } catch (IllegalArgumentException e) {
                C18960nH.A0M("BlueServiceOperation", "Exception unbinding %s", e, nOz.A0H);
            }
            nOz.A0K = false;
        }
    }

    public static void A05(NOz nOz, OperationResult operationResult) {
        if (!nOz.A0M) {
            OB8 ob8 = new OB8(nOz, operationResult);
            Handler handler = nOz.A03;
            if (handler != null) {
                handler.post(ob8);
                return;
            } else {
                nOz.A0I.execute(ob8);
                return;
            }
        }
        nOz.A0L = true;
        A04(nOz);
        nOz.A0D = null;
        nOz.A08 = null;
        nOz.A0A = null;
        OWE owe = nOz.A0C;
        if (owe != null) {
            owe.DDQ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A06(Bundle bundle, FbUserSession fbUserSession, CallerContext callerContext, String str, boolean z) {
        String strA00;
        OWE owe;
        EnumC46567MFu enumC46567MFu = this.A0B;
        boolean z2 = true;
        Preconditions.checkState(C18O.A1W(enumC46567MFu, EnumC46567MFu.INIT), "Incorrect operation state (state: %s)", enumC46567MFu);
        Preconditions.checkState(AnonymousClass001.A1T(this.A0H), "Initially operationType should be null");
        Preconditions.checkNotNull(str, "non-null operationType");
        this.A0B = EnumC46567MFu.READY_TO_QUEUE;
        this.A0H = str;
        this.A0O = z;
        this.A02 = new Bundle(bundle);
        this.A06 = callerContext;
        if (Looper.myLooper() != null) {
            this.A03 = new Handler();
        }
        ViewerContext viewerContextB40 = (ViewerContext) this.A02.getParcelable("overridden_viewer_context");
        if (viewerContextB40 == null) {
            viewerContextB40 = this.A05.B40();
            if (viewerContextB40 == null) {
                InterfaceC90234Iy interfaceC90234Iy = this.A05;
                viewerContextB40 = interfaceC90234Iy.BO7() != null ? interfaceC90234Iy.BO7() : ViewerContext.A01;
                strA00 = "VCM";
                C1Ec.A00(viewerContextB40.mUserId, ((FbUserSessionImpl) fbUserSession).A02, AbstractC10760Rg.A0Z("FbUserSession propagation mismatch in BlueServiceOperation between propagated session and ", strA00), str);
                this.A04 = C18O.A0C().A06(viewerContextB40);
                Bundle bundle2 = this.A02;
                C17890lF c17890lFA00 = C17890lF.A00();
                C24750yX.A0C(c17890lFA00);
                bundle2.putString("calling_process_name", c17890lFA00.A00);
                owe = this.A0C;
                if (owe != null) {
                    owe.ABM();
                }
                A01(this);
            }
            this.A02.putParcelable("overridden_viewer_context", viewerContextB40);
        } else {
            z2 = false;
        }
        strA00 = z2 ? "VCM Overridden VC" : C18M.A00(1950);
        C1Ec.A00(viewerContextB40.mUserId, ((FbUserSessionImpl) fbUserSession).A02, AbstractC10760Rg.A0Z("FbUserSession propagation mismatch in BlueServiceOperation between propagated session and ", strA00), str);
        this.A04 = C18O.A0C().A06(viewerContextB40);
        Bundle bundle22 = this.A02;
        C17890lF c17890lFA002 = C17890lF.A00();
        C24750yX.A0C(c17890lFA002);
        bundle22.putString("calling_process_name", c17890lFA002.A00);
        owe = this.A0C;
        if (owe != null) {
        }
        A01(this);
    }

    public void A07(OWE owe) {
        OWE owe2;
        EnumC46567MFu enumC46567MFu = this.A0B;
        EnumC46567MFu enumC46567MFu2 = EnumC46567MFu.READY_TO_QUEUE;
        if ((enumC46567MFu == enumC46567MFu2 || enumC46567MFu == EnumC46567MFu.OPERATION_QUEUED) && (owe2 = this.A0C) != null) {
            owe2.DDQ();
        }
        this.A0C = owe;
        EnumC46567MFu enumC46567MFu3 = this.A0B;
        if ((enumC46567MFu3 == enumC46567MFu2 || enumC46567MFu3 == EnumC46567MFu.OPERATION_QUEUED) && owe != null) {
            owe.ABM();
        }
    }
}

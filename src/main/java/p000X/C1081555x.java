package p000X;

import com.facebook.fbservice.service.ServiceException;
import com.facebook.proxygen.TraceFieldType;
import java.io.IOException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.UnknownHostException;

/* renamed from: X.55x */
/* loaded from: classes4.dex */
public final class C1081555x {
    public int A00;
    public final C35291fi A01;
    public final C17890lF A02;
    public final InterfaceC17960lN A03;

    public C1081555x() {
        InterfaceC17960lN interfaceC17960lN = (InterfaceC17960lN) C272118f.A01(131160);
        C35291fi c35291fi = (C35291fi) C272118f.A01(65723);
        C17890lF c17890lF = (C17890lF) AbstractC272018e.A05(66299);
        this.A00 = 0;
        this.A03 = interfaceC17960lN;
        this.A01 = c35291fi;
        this.A02 = c17890lF;
    }

    public void A00(AbstractC1081355v abstractC1081355v) {
        C1BN.A0B();
        C2R7 c2r7 = new C2R7("offline_mode_operation_saved");
        c2r7.A0E("pigeon_reserved_keyword_module", "offline");
        c2r7.A0E(TraceFieldType.RequestID, abstractC1081355v.A05);
        c2r7.A0E("operation_type", abstractC1081355v.A00());
        c2r7.A0D("time_spent_pending_ms", this.A03.now() - abstractC1081355v.A02);
        c2r7.A0C("attempts_number", abstractC1081355v.A00);
        C66342zO.A00(this.A01).A03(c2r7);
    }

    public void A01(AbstractC1081355v abstractC1081355v, Integer num, String str) {
        int i;
        String strA00;
        C1BN.A0B();
        C2R7 c2r7 = new C2R7(str);
        c2r7.A0E("pigeon_reserved_keyword_module", "offline");
        c2r7.A0E(TraceFieldType.RequestID, abstractC1081355v.A05);
        c2r7.A0D("time_spent_pending_ms", this.A03.now() - abstractC1081355v.A02);
        c2r7.A0C("attempts_number", abstractC1081355v.A00);
        c2r7.A0E("operation_type", abstractC1081355v.A00());
        if (num != null) {
            switch (num.intValue()) {
                case 1:
                    i = 94;
                    strA00 = AnonymousClass000.A00(i);
                    break;
                case 2:
                    i = 176;
                    strA00 = AnonymousClass000.A00(i);
                    break;
                default:
                    strA00 = "COLD_START";
                    break;
            }
            c2r7.A0E("trigger", strA00);
        }
        C66342zO.A00(this.A01).A03(c2r7);
    }

    public boolean A02(Throwable th) {
        boolean zEquals;
        if (!this.A02.A05()) {
            return false;
        }
        if (th instanceof C50291OKm) {
            zEquals = ((C50291OKm) th).isRetriable;
        } else {
            if (AbstractC059703u.A01(C79183m8.class, th) != null) {
                return false;
            }
            if (AbstractC059703u.A01(UnknownHostException.class, th) != null || AbstractC059703u.A01(ConnectException.class, th) != null || AbstractC059703u.A01(SocketException.class, th) != null || AbstractC059703u.A01(C38P.class, th) != null || AbstractC059703u.A01(IOException.class, th) != null) {
                return true;
            }
            ServiceException serviceException = (ServiceException) AbstractC059703u.A01(ServiceException.class, th);
            if (serviceException == null) {
                return false;
            }
            zEquals = EnumC37701k2.CONNECTION_FAILURE.equals(serviceException.errorCode);
        }
        return zEquals;
    }
}

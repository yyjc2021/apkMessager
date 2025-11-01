package p000X;

import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.log.gen.LogModel;
import com.facebook.rsys.state.gen.State;
import java.util.Iterator;

/* renamed from: X.8oF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC185678oF implements Runnable {
    public static final String __redex_internal_original_name = "RsysRtcEngine$setActiveCall$1$onAppModel$1";
    public final /* synthetic */ C8RR A00;
    public final /* synthetic */ AbstractC186988qx A01;

    public RunnableC185678oF(C8RR c8rr, AbstractC186988qx abstractC186988qx) {
        this.A00 = c8rr;
        this.A01 = abstractC186988qx;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ad  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        C8LA c8la;
        Object objA05;
        C8RR c8rr = this.A00;
        AbstractC186988qx abstractC186988qx = this.A01;
        C8MU c8mu = c8rr.A0U;
        if (c8mu == null) {
            return;
        }
        C8SF c8sf = c8rr.A0F;
        C8LA c8la2 = c8sf.A00;
        if (c8la2 == null || c8la2.A00.Awk() == null || !C24750yX.areEqual(c8la2.A00.Awk(), c8mu.A02.Awk())) {
            InterfaceC881448s interfaceC881448s = CallModel.CONVERTER;
            C24750yX.A0D(interfaceC881448s);
            if (abstractC186988qx.A05(interfaceC881448s) == null) {
                c8la = null;
                c8sf.A00 = null;
                C8SG c8sg = c8rr.A0H;
                InterfaceC881448s interfaceC881448s2 = State.CONVERTER;
                C24750yX.A0D(interfaceC881448s2);
                objA05 = abstractC186988qx.A05(interfaceC881448s2);
                if (objA05 != null) {
                    throw AnonymousClass001.A0O();
                }
                int i = ((State) objA05).callState;
                if (i == 0) {
                    c8sg.A00.open();
                } else if (i == 1 || i == 2 || i == 3) {
                    c8sg.A00.close();
                } else if (i == 4) {
                }
                Iterator it = c8rr.A0Q.iterator();
                while (it.hasNext()) {
                    ((InterfaceC22105Afn) it.next()).BQY(c8rr.A01, c8la, abstractC186988qx, c8rr.A0L);
                }
                return;
            }
            InterfaceC881448s interfaceC881448s3 = LogModel.CONVERTER;
            C24750yX.A0D(interfaceC881448s3);
            LogModel logModel = (LogModel) abstractC186988qx.A05(interfaceC881448s3);
            String str = logModel == null ? "CallTriggerNotSet" : logModel.callTrigger;
            C8RR c8rr2 = c8sf.A04;
            if (str == null) {
                C24750yX.A0F(str);
            }
            c8la = new C8LA(c8sf.A01, c8sf.A02, c8rr2, c8mu, c8sf.A05, str);
            c8sf.A00 = c8la;
        } else {
            c8la = c8sf.A00;
            if (c8la == null) {
                throw AnonymousClass001.A0O();
            }
        }
        c8la.A01 = abstractC186988qx;
        C8SG c8sg2 = c8rr.A0H;
        InterfaceC881448s interfaceC881448s22 = State.CONVERTER;
        C24750yX.A0D(interfaceC881448s22);
        objA05 = abstractC186988qx.A05(interfaceC881448s22);
        if (objA05 != null) {
        }
    }
}

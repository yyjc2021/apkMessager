package p000X;

import com.facebook.msys.mci.TraceLogger;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import java.io.ByteArrayInputStream;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class Gz2 implements HQL {
    public C105094wT A00;
    public C35784H2a A01;
    public InterfaceC36430HSk A02;
    public Optional A03;

    @Override // p000X.HQL
    public boolean BXD() {
        return this.A01 != null;
    }

    @Override // p000X.HQL
    public /* bridge */ /* synthetic */ Object CjO() {
        C35784H2a c35784H2a = this.A01;
        Preconditions.checkNotNull(c35784H2a);
        return c35784H2a;
    }

    @Override // p000X.HQL
    public void D2d(byte[] bArr) {
        InterfaceC36430HSk interfaceC36430HSk = this.A02;
        C58982lI c58982lI = C58972lH.A02;
        AbstractC30253EFc abstractC30253EFcB82 = interfaceC36430HSk.B82(new C58972lH(new ByteArrayInputStream(bArr)));
        try {
            C5GC.A00(abstractC30253EFcB82);
            abstractC30253EFcB82.A0o();
            Long lA0C = null;
            Boolean boolA09 = null;
            Boolean boolA092 = null;
            String strA0l = null;
            while (true) {
                C58942lE c58942lEA0h = abstractC30253EFcB82.A0h();
                byte b = c58942lEA0h.A00;
                if (b == 0) {
                    break;
                }
                short s = c58942lEA0h.A03;
                if (s != 1) {
                    if (s != 2) {
                        if (s != 3) {
                            if (s == 4 && b == 11) {
                                strA0l = abstractC30253EFcB82.A0l();
                            } else {
                                TIF.A00(abstractC30253EFcB82, b);
                            }
                        } else if (b == 2) {
                            boolA092 = AbstractC30253EFc.A09(abstractC30253EFcB82);
                        } else {
                            TIF.A00(abstractC30253EFcB82, b);
                        }
                    } else if (b == 2) {
                        boolA09 = AbstractC30253EFc.A09(abstractC30253EFcB82);
                    } else {
                        TIF.A00(abstractC30253EFcB82, b);
                    }
                } else if (b == 10) {
                    lA0C = AbstractC30253EFc.A0C(abstractC30253EFcB82);
                } else {
                    TIF.A00(abstractC30253EFcB82, b);
                }
            }
            abstractC30253EFcB82.A0p();
            C35784H2a c35784H2a = new C35784H2a();
            c35784H2a.batchId = lA0C;
            c35784H2a.isSuccess = boolA09;
            c35784H2a.isRetryable = boolA092;
            c35784H2a.errorMessage = strA0l;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A01 = c35784H2a;
            if (this.A03.isPresent()) {
                C35784H2a c35784H2a2 = this.A01;
                if (c35784H2a2 == null || !c35784H2a2.isSuccess.booleanValue()) {
                    this.A00.A03(3, (String) this.A03.get());
                } else {
                    this.A00.A04(3, (String) this.A03.get());
                }
                TraceLogger.processPendingTraces();
            }
        } catch (C79233mE e) {
            C18960nH.A0Q("DrMqttReponseProcessorCallback", e, "setPayload failed");
        }
    }
}

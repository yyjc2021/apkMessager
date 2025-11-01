package p000X;

import com.facebook.payments.dcp.xapp.controller.coro.PurchaseHistoryControllerCoro;
import com.facebook.payments.dcp.xapp.controller.coro.QuoteControllerCoro;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.4vN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C104704vN extends AbstractC22714AqG {
    public final C104494uz A00;
    public final InterfaceC164807mn A01;
    public final C104524v2 A02;
    public final QuoteControllerCoro A03;
    public final C104684vL A04;
    public final C104714vO A05;
    public final PurchaseHistoryControllerCoro A06;
    public final C104694vM A07;
    public final C104724vP A08;
    public final C104734vQ A09;

    public C104704vN(C104494uz c104494uz, InterfaceC164807mn interfaceC164807mn, C104524v2 c104524v2, PurchaseHistoryControllerCoro purchaseHistoryControllerCoro, QuoteControllerCoro quoteControllerCoro, C104694vM c104694vM, C104684vL c104684vL, C104634vF c104634vF, EAO eao) {
        super(c104634vF);
        this.A02 = c104524v2;
        this.A01 = interfaceC164807mn;
        this.A00 = c104494uz;
        this.A03 = quoteControllerCoro;
        this.A04 = c104684vL;
        this.A06 = purchaseHistoryControllerCoro;
        this.A07 = c104694vM;
        this.A05 = new C104714vO(c104494uz, interfaceC164807mn, c104524v2, purchaseHistoryControllerCoro, c104694vM, this, c104634vF, eao);
        this.A08 = new C104724vP(c104524v2, c104634vF, eao);
        C104734vQ c104734vQ = new C104734vQ(c104494uz, c104524v2, purchaseHistoryControllerCoro, c104684vL, this, c104634vF, eao);
        this.A09 = c104734vQ;
        C104744vR c104744vR = c104734vQ.A04;
        C24750yX.A0G(c104744vR, 0);
        super.A00.A02 = c104744vR;
    }

    public final void A06(MI9 mi9, Throwable th) {
        LinkedHashMap linkedHashMapA10;
        int iA00;
        InterfaceC30130E9q interfaceC30130E9q;
        C24750yX.A0G(mi9, 0);
        if (mi9 == MI9.A0T) {
            this.A01.AE6();
            this.A02.A0P(A04(), A05());
        } else {
            this.A01.ATD(mi9.name());
            C104524v2 c104524v2 = this.A02;
            BRR brrA04 = A04();
            String strA05 = A05();
            C152987Dj c152987DjA0D = c104524v2.A0D(brrA04, null);
            if (brrA04 != null) {
                Map mapA0E = brrA04.A0C;
                if (mapA0E == null) {
                    mapA0E = C05A.A0E();
                }
                linkedHashMapA10 = new LinkedHashMap(mapA0E);
            } else {
                linkedHashMapA10 = C18N.A10();
            }
            if (th != null) {
                linkedHashMapA10.put(MJX.A0X.value, th.getMessage());
                StringWriter stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                AbstractC93734aB.A1S(stringWriter, MJX.A08.value, linkedHashMapA10);
            }
            try {
                iA00 = AbstractC93744aC.A00(c104524v2.A02);
            } catch (Throwable unused) {
                iA00 = 8;
            }
            AbstractC93754aD.A1F(MJX.A0E, linkedHashMapA10, iA00);
            C62112rg c62112rgA0A = C18O.A0A(c104524v2.A03, "client_execute_dcpiap_fail");
            if (c62112rgA0A.isSampled()) {
                AbstractC93734aB.A1L(c62112rgA0A, C104524v2.A01(c104524v2));
                c62112rgA0A.A6Z("extra_data", C104524v2.A02(TIA.A01(strA05, brrA04 != null ? brrA04.A07 : null), c152987DjA0D, c62112rgA0A, c104524v2, linkedHashMapA10));
                c62112rgA0A.A7f("error_message", mi9.resultMessage);
                c62112rgA0A.A7f(TraceFieldType.ErrorCode, ConstantsKt.CAMERA_ID_BACK);
                AbstractC93764aE.A0t(c62112rgA0A);
            }
        }
        if (C18N.A1X(C104494uz.A00(), 36314262024364255L)) {
            super.A00.A04 = null;
        }
        C7RR c7rr = super.A00.A04;
        if (c7rr == null || (interfaceC30130E9q = c7rr.A01) == null) {
            return;
        }
        interfaceC30130E9q.CNP(mi9);
    }

    public final void A07(List list, boolean z) {
        this.A08.A06(this.A00, new C27255CrT(this, list, z), list, false);
    }
}

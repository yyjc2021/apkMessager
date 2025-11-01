package p000X;

import com.facebook.proxygen.TraceFieldType;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.LinkedHashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.4vH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C104654vH extends AbstractC22714AqG {
    public final C104494uz A00;
    public final C104524v2 A01;
    public final EAO A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C104654vH(C104494uz c104494uz, C104524v2 c104524v2, C104634vF c104634vF, EAO eao) {
        super(c104634vF);
        C24750yX.A0G(c104494uz, 1);
        this.A00 = c104494uz;
        this.A01 = c104524v2;
        this.A02 = eao;
    }

    public static final void A00(C104654vH c104654vH, OUE oue, String str, Throwable th, List list, long j) {
        int iA00;
        C104524v2 c104524v2 = c104654vH.A01;
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        Integer num = C0RG.A0C;
        C18P.A1I(list, str);
        C24750yX.A0G(num, 4);
        C24750yX.A0G(c104524v2, 0);
        C56332fO c56332fO = new C56332fO(C18O.A0A(c104524v2.A03, "client_fetch_dcpcatalog_fail"), 29);
        C152957Dg c152957DgA0A = c104524v2.A0A(list, jCurrentTimeMillis);
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        try {
            iA00 = AbstractC93744aC.A00(c104524v2.A02);
        } catch (Throwable unused) {
            iA00 = 8;
        }
        AbstractC93754aD.A1F(MJX.A0E, linkedHashMapA10, iA00);
        linkedHashMapA10.put(MJX.A0X.value, th.getMessage());
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        AbstractC93734aB.A1S(stringWriter, MJX.A08.value, linkedHashMapA10);
        if (C0JZ.A00(c56332fO)) {
            c56332fO.A0C("session_id", C104524v2.A01(c104524v2));
            C104524v2.A05(TIA.A00(str), c152957DgA0A, c56332fO, c104524v2, linkedHashMapA10);
            c56332fO.A0C("error_message", AbstractC157537aC.A01(num));
            c56332fO.A0C(TraceFieldType.ErrorCode, String.valueOf(AbstractC157537aC.A00(num)));
            c56332fO.Beo();
        }
        oue.CQ2(new Nv0(1), MI9.A0A, C05A.A0E());
    }
}

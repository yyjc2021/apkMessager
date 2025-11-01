package p000X;

import android.content.Context;
import com.facebook.orca.R;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.HgM, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36972HgM implements C4FQ {
    public void A00(C118825ig c118825ig, String str, String str2, Throwable th, boolean z) {
        Object c36973HgN;
        int iA04 = AbstractC93754aD.A04(str, str2, 1);
        if (th instanceof InterfaceC44547KyT) {
            c36973HgN = th;
        } else {
            c36973HgN = new C36973HgN(str2, c118825ig == null ? null : (String) c118825ig.A01.get(R.id._name_removed__res_0x7f0b0247), th);
        }
        InterfaceC44547KyT interfaceC44547KyT = (InterfaceC44547KyT) c36973HgN;
        Integer num = th instanceof C43276Kc6 ? C0RG.A00 : C0RG.A01;
        C24750yX.A0G(interfaceC44547KyT, 1);
        C24750yX.A0G(num, iA04);
        String strAxA = interfaceC44547KyT.AxA();
        InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C271918d.A00(66216).get()).ACl(strAxA == null ? "unknown_callsite" : strAxA, num == C0RG.A00 ? 36705544 : 36702256);
        List listAby = interfaceC44547KyT.Aby();
        String[] strArr = listAby != null ? (String[]) listAby.toArray(new String[0]) : null;
        String strAn7 = interfaceC44547KyT.An7();
        if (strAn7 == null) {
            strAn7 = "";
        }
        interfaceC09250JqACl.A8c("exception_message", strAn7);
        if (strAxA != null) {
            interfaceC09250JqACl.A8c("bloks_logging_id", strAxA);
        }
        if (strArr != null) {
            interfaceC09250JqACl.A8e("bloks_raw_stack_trace", strArr);
        }
        Throwable thB1Y = interfaceC44547KyT.B1Y();
        if (thB1Y != null) {
            interfaceC09250JqACl.CxF(thB1Y);
        }
        interfaceC09250JqACl.A8c("bloks_category_key", str);
        interfaceC09250JqACl.report();
        if (z || c118825ig == null || !((C1E2) AbstractC272018e.A05(67710)).A02()) {
            return;
        }
        List listAby2 = interfaceC44547KyT.Aby();
        String strAn72 = interfaceC44547KyT.An7();
        if (listAby2 == null || strAn72 == null) {
            return;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        BitSet bitSetA1D = AbstractC93734aB.A1D(iA04);
        mapA0w.put("message", strAn72);
        bitSetA1D.set(1);
        if (!listAby2.isEmpty()) {
            mapA0w.put("bloks_raw_stack_trace", listAby2);
            bitSetA1D.set(0);
        }
        Context context = c118825ig.A00;
        InterfaceC44480KxM interfaceC44480KxM = c118825ig.A02;
        C49943O5c c49943O5c = new C49943O5c(8);
        if (bitSetA1D.nextClearBit(0) < iA04) {
            throw AnonymousClass001.A0P("Missing Required Props");
        }
        AbstractC165637oT.A0s(c49943O5c, "com.bloks.www.bloks.error.report_to_sandbox", mapA0w, mapA0w2).A00(context, interfaceC44480KxM);
    }

    @Override // p000X.C4FQ
    public void CqR(C1HA c1ha, String str, String str2, Throwable th, int i) {
        C24750yX.A0G(c1ha, 0);
        C18P.A1I(str, str2);
        A00(null, str, str2, th, false);
    }
}

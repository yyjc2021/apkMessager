package p000X;

import java.util.HashMap;
import java.util.List;

/* renamed from: X.Inr, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39370Inr extends AbstractC36593Ha4 {
    public final C118825ig A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C39370Inr(C118825ig c118825ig, C40706JOz c40706JOz, C36638Han c36638Han) {
        super(c40706JOz, c36638Han);
        C18Q.A0W(c36638Han, c40706JOz, c118825ig);
        this.A00 = c118825ig;
    }

    @Override // p000X.AbstractC36593Ha4
    public void A00(C36667HbG c36667HbG) {
        C41973Jsq c41973JsqA04;
        int i;
        InterfaceC44371KvZ[] interfaceC44371KvZArr;
        super.A00(c36667HbG);
        C41973Jsq c41973Jsq = (C41973Jsq) c36667HbG.A02;
        if (c41973Jsq != null) {
            HYP hypA04 = HYL.A04(this.A00);
            C2IO.A02("Evaluation Context can only be set from the UI Thread");
            C41973Jsq c41973Jsq2 = hypA04.A07;
            if (c41973Jsq2 == null) {
                c41973JsqA04 = c41973Jsq;
            } else {
                if (c41973Jsq2.A03 == c41973Jsq.A03) {
                    return;
                }
                c41973Jsq2.A02.A03.A00(2);
                c41973JsqA04 = c41973Jsq.A04(c41973Jsq2.A03);
            }
            C40704JOx c40704JOx = hypA04.A0D;
            C2IO.A02("EvaluationContext can only be set from the UI Thread");
            c40704JOx.A00 = c41973JsqA04;
            hypA04.A07 = c41973JsqA04;
            hypA04.A08 = new HashMap(c41973Jsq.A02.A00.A09);
            hypA04.A07.A02.A03.A00(1);
            List list = hypA04.A0F;
            synchronized (list) {
                interfaceC44371KvZArr = (InterfaceC44371KvZ[]) list.toArray(new InterfaceC44371KvZ[0]);
            }
            for (InterfaceC44371KvZ interfaceC44371KvZ : interfaceC44371KvZArr) {
                interfaceC44371KvZ.BwJ(-1, hypA04.A08);
            }
        }
    }
}

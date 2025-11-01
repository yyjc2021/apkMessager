package p000X;

import android.content.Context;
import java.io.File;
import java.util.Map;
import java.util.Set;

/* loaded from: classes8.dex */
public final class JXQ {
    public Context A00;
    public InterfaceC56076RvQ A01;
    public C273418w A02;
    public JVO A03;
    public InterfaceC55716RnH A04;
    public C53917Qif A05;
    public C54044Qmv A06;
    public InterfaceC55825RqL A07;
    public QRt A08;
    public InterfaceC44622Kzg A09;
    public QL7 A0A;
    public String A0B;
    public Map A0C;
    public Set A0D;
    public C0K4 A0E;
    public boolean A0F;
    public boolean A0G;

    public static final void A00(JXQ jxq) {
        QL7 ql7;
        C54044Qmv c54044Qmv;
        if (!jxq.A08.A04() || (ql7 = jxq.A0A) == null || (c54044Qmv = ql7.A0B) == null) {
            return;
        }
        InterfaceC44622Kzg interfaceC44622Kzg = jxq.A09;
        if (interfaceC44622Kzg != null) {
            interfaceC44622Kzg.DIS(c54044Qmv);
            jxq.A01();
            return;
        }
        Context context = jxq.A00;
        String str = jxq.A0B;
        QRt qRt = jxq.A08;
        KHR khr = new KHR(jxq);
        RBA rba = new RBA();
        RBC rbc = new RBC();
        C54584RBt c54584RBt = new C54584RBt(new QYO(), jxq.A07);
        QL7 ql72 = jxq.A0A;
        if (ql72 == null) {
            throw AnonymousClass001.A0O();
        }
        C53917Qif c53917Qif = jxq.A05;
        File file = (File) jxq.A0E.getValue();
        RBX rbx = new RBX(context, jxq.A01, jxq.A04, c53917Qif, new C54548RAj(), khr, rba, rbc, null, qRt, ql72, c54584RBt, file, str, jxq.A0C, 0L, 0L);
        rbx.D31(new KHU(jxq, 4));
        rbx.CiR();
        jxq.A09 = rbx;
        jxq.A06 = c54044Qmv;
    }

    public final void A01() {
        if (!this.A08.A04()) {
            this.A0F = true;
            return;
        }
        this.A0F = false;
        InterfaceC44622Kzg interfaceC44622Kzg = this.A09;
        if (interfaceC44622Kzg != null) {
            interfaceC44622Kzg.ChI();
        }
    }
}

package p000X;

import java.util.Collection;
import java.util.Iterator;

/* renamed from: X.PtE, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52778PtE {
    public C52816Ptu A00;
    public QNL A01;
    public InterfaceC55546RkF A02;
    public String A03;
    public Collection A04;

    public final void A00(String str) {
        try {
            QNL qnl = this.A01;
            C52816Ptu c52816Ptu = this.A00;
            Iterator it = qnl.A00(c52816Ptu).A01("").iterator();
            while (it.hasNext()) {
                c52816Ptu.A00((P12) it.next(), C0RG.A02, null, str, null, null);
            }
        } catch (Throwable unused) {
        }
    }
}

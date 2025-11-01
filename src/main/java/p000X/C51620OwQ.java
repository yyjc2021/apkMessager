package p000X;

import java.util.Queue;

/* renamed from: X.OwQ, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51620OwQ extends AbstractC51389OsH implements InterfaceC55973RtZ {
    public C51617OwN A00;
    public C41761Jn6 A01;
    public C54416R4y A02;
    public boolean A03;

    @Override // p000X.InterfaceC55973RtZ
    public void Axq(InterfaceC55675Rmc interfaceC55675Rmc) {
        Queue queue;
        QN9 qn9 = new QN9(interfaceC55675Rmc, this);
        if (this.A0g && ((queue = this.A0c) == null || queue.isEmpty())) {
            qn9.A00(this.A0T);
            return;
        }
        Queue queueA11 = this.A0c;
        if (queueA11 == null) {
            queueA11 = C18N.A11();
            this.A0c = queueA11;
        }
        queueA11.add(qn9);
    }
}

package p000X;

/* renamed from: X.R7l, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54478R7l implements InterfaceC55698Rmz {
    public final /* synthetic */ C54482R7p A00;

    public C54478R7l(C54482R7p c54482R7p) {
        this.A00 = c54482R7p;
    }

    @Override // p000X.InterfaceC55698Rmz
    public void CaD() {
        C54482R7p c54482R7p = this.A00;
        if (c54482R7p.A0J) {
            QIN qin = c54482R7p.A07;
            QIN.A00(qin);
            if ((qin.A00 & 1) == 0) {
                QIN.A00(qin);
                if ((qin.A00 & 2) == 0) {
                    QIN.A00(qin);
                    if (qin.A00 != 4) {
                        QIN.A00(qin);
                        if (qin.A00 != 8) {
                            QIN.A00(qin);
                            if (qin.A00 != 16) {
                                return;
                            }
                        }
                    }
                    QIN.A00(qin);
                    qin.A00 = 0;
                    return;
                }
            }
            QIN.A00(qin);
            qin.A00 = 0;
            c54482R7p.A0F = false;
            c54482R7p.A01 = new C55160RbY("Failed to start operation. Operation timed out.");
            QMZ qmz = c54482R7p.A03;
            if (qmz != null) {
                qmz.A00();
            }
        }
    }
}

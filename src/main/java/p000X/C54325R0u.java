package p000X;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;

/* renamed from: X.R0u, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54325R0u implements InterfaceC55784RpY {
    public final C6OJ A00 = AbstractC50863Ofy.A0Q();

    @Override // p000X.InterfaceC55784RpY
    public void CgT(InterfaceC56100Rvq interfaceC56100Rvq, C53427QGw c53427QGw, byte[] bArr, int i, int i2) {
        C53730QZt c53730QZtA01;
        C6OJ c6oj = this.A00;
        AbstractC50866Og1.A1E(c6oj, bArr, i2, i);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        while (true) {
            int iA05 = c6oj.A05();
            if (iA05 <= 0) {
                InterfaceC56100Rvq.A00(interfaceC56100Rvq, arrayListA0t);
                return;
            }
            AbstractC116205dI.A07(C18O.A1U(iA05, 8), "Incomplete Mp4Webvtt Top Level box header found.");
            int iA06 = c6oj.A06() - 8;
            if (c6oj.A06() == 1987343459) {
                CharSequence charSequenceA00 = null;
                C53902QiI c53902QiIA00 = null;
                while (iA06 > 0) {
                    AbstractC116205dI.A07(C18O.A1U(iA06, 8), "Incomplete vtt cue box header found.");
                    int iA062 = c6oj.A06();
                    int iA063 = c6oj.A06();
                    int i3 = iA062 - 8;
                    String strA0v = AbstractC50863Ofy.A0v(StandardCharsets.UTF_8, c6oj.A02, c6oj.A01, i3);
                    c6oj.A0Y(i3);
                    iA06 = (iA06 - 8) - i3;
                    if (iA063 == 1937011815) {
                        QOd qOd = new QOd();
                        AbstractC54029QmZ.A04(qOd, strA0v);
                        c53902QiIA00 = qOd.A00();
                    } else if (iA063 == 1885436268) {
                        charSequenceA00 = AbstractC54029QmZ.A00(null, strA0v.trim(), Collections.emptyList());
                    }
                }
                if (charSequenceA00 == null) {
                    charSequenceA00 = "";
                }
                if (c53902QiIA00 != null) {
                    c53902QiIA00.A0G = charSequenceA00;
                    c53902QiIA00.A0D = null;
                    c53730QZtA01 = c53902QiIA00.A01();
                } else {
                    QOd qOd2 = new QOd();
                    qOd2.A0A = charSequenceA00;
                    c53730QZtA01 = qOd2.A00().A01();
                }
                arrayListA0t.add(c53730QZtA01);
            } else {
                c6oj.A0Y(iA06);
            }
        }
    }

    @Override // p000X.InterfaceC55784RpY
    public /* synthetic */ InterfaceC55899Rs1 CgY(byte[] bArr, int i, int i2) {
        return AbstractC52904PvS.A00(this, bArr, i, i2);
    }
}

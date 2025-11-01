package p000X;

import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.PtX, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52797PtX {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public List A04;
    public RK6 A05;
    public QON A06;
    public QOG A07;
    public QSD A08;
    public int A09;

    public RJO A00(QON qon, QOG qog, QSD qsd) {
        int i = this.A01;
        List list = this.A04;
        if (i >= list.size()) {
            throw new AssertionError();
        }
        this.A09++;
        QOG qog2 = this.A07;
        if (qog2 != null && !qog2.A04.AHp().A02(qon.A03)) {
            StringBuilder sbA0n = AnonymousClass001.A0n("network interceptor ");
            sbA0n.append(list.get(i - 1));
            throw AnonymousClass001.A0Q(" must retain the same host and port", sbA0n);
        }
        if (qog2 != null && this.A09 > 1) {
            StringBuilder sbA0n2 = AnonymousClass001.A0n("network interceptor ");
            sbA0n2.append(list.get(i - 1));
            throw AnonymousClass001.A0Q(" must call proceed() exactly once", sbA0n2);
        }
        int i2 = i + 1;
        RK6 rk6 = this.A05;
        int i3 = this.A00;
        int i4 = this.A02;
        int i5 = this.A03;
        C52797PtX c52797PtX = new C52797PtX();
        c52797PtX.A04 = list;
        c52797PtX.A08 = qsd;
        c52797PtX.A07 = qog;
        c52797PtX.A01 = i2;
        c52797PtX.A06 = qon;
        c52797PtX.A05 = rk6;
        c52797PtX.A00 = i3;
        c52797PtX.A02 = i4;
        c52797PtX.A03 = i5;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        InterfaceC55776RpC interfaceC55776RpC = (InterfaceC55776RpC) list.get(i);
        RJO rjoBUO = interfaceC55776RpC.BUO(c52797PtX);
        if (qog != null && i2 < list.size() && c52797PtX.A09 != 1) {
            throw AnonymousClass001.A0Q(" must call proceed() exactly once", AbstractC36438HSt.A0y(interfaceC55776RpC, "network interceptor "));
        }
        if (rjoBUO.A0B != null) {
            return rjoBUO;
        }
        throw AnonymousClass001.A0Q(" returned a response with no body", AbstractC36438HSt.A0y(interfaceC55776RpC, "interceptor "));
    }
}

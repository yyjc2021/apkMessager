package p000X;

import android.graphics.RectF;
import java.util.List;

/* loaded from: classes10.dex */
public final class R6A implements InterfaceC55910RsC {
    public RectF A00;
    public QYK A01;
    public QjH A02;
    public R69 A03;
    public C8F9 A04;
    public C54442R6a A05;

    public static InterfaceC55999Ru2 A00(R6A r6a, InterfaceC55999Ru2 interfaceC55999Ru2) {
        if (r6a.A00 != null) {
            if (r6a.A05 == null) {
                r6a.A05 = new C54442R6a();
            }
            QPw texture = interfaceC55999Ru2.getTexture();
            if (texture != null) {
                C52664PrG c52664PrG = texture.A02;
                int i = c52664PrG.A03;
                int i2 = c52664PrG.A01;
                C54442R6a c54442R6a = r6a.A05;
                c54442R6a.A00 = interfaceC55999Ru2;
                RectF rectF = r6a.A00;
                float f = i;
                float f2 = i2;
                c54442R6a.A00(1.0f, 1.0f, 0.0f, AbstractC36435HSq.A0A(rectF.left, f), AbstractC36435HSq.A0A(rectF.top, f2), AbstractC36435HSq.A0A(rectF.width(), f), AbstractC36435HSq.A0A(r6a.A00.height(), f2));
                return r6a.A05;
            }
        }
        return interfaceC55999Ru2;
    }

    public void A01(QjH qjH, InterfaceC56016RuM interfaceC56016RuM) {
        Object objAwo = interfaceC56016RuM.Awo();
        C8F9 c8f9 = this.A04;
        List list = c8f9.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            InterfaceC56016RuM interfaceC56016RuM2 = (InterfaceC56016RuM) list.get(i);
            if (interfaceC56016RuM2.contains(objAwo) || interfaceC56016RuM2.equals(objAwo)) {
                return;
            }
        }
        c8f9.A01(interfaceC56016RuM);
        if (interfaceC56016RuM instanceof InterfaceC55910RsC) {
            qjH.A03((InterfaceC55910RsC) interfaceC56016RuM);
        }
    }

    public void A02(InterfaceC55999Ru2 interfaceC55999Ru2) {
        InterfaceC55999Ru2 interfaceC55999Ru2A00 = A00(this, interfaceC55999Ru2);
        InterfaceC55992Rtt interfaceC55992RttA01 = this.A02.A01();
        if (this.A03 == null) {
            R69 r69 = new R69(this.A01);
            this.A03 = r69;
            r69.AAP(interfaceC55992RttA01);
        }
        R69 r692 = this.A03;
        List list = this.A04.A00;
        int size = list.size();
        if (size == 0) {
            r692.A03.A00(PhV.A0C);
            return;
        }
        for (int i = 0; i < size; i++) {
            r692.A01(interfaceC55992RttA01, interfaceC55999Ru2A00, (InterfaceC56016RuM) list.get(i), null, null, true, false);
        }
    }

    public void A03(Object obj) {
        C8F9 c8f9 = this.A04;
        List list = c8f9.A00;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            InterfaceC56016RuM interfaceC56016RuM = (InterfaceC56016RuM) list.get(i);
            if (interfaceC56016RuM.contains(obj) || interfaceC56016RuM.equals(obj)) {
                c8f9.A02(interfaceC56016RuM);
                if (interfaceC56016RuM instanceof InterfaceC55910RsC) {
                    InterfaceC55910RsC interfaceC55910RsC = (InterfaceC55910RsC) interfaceC56016RuM;
                    this.A02.A04(interfaceC55910RsC);
                    interfaceC55910RsC.release();
                    return;
                }
                return;
            }
        }
    }

    @Override // p000X.InterfaceC55910RsC
    public void AAP(InterfaceC55992Rtt interfaceC55992Rtt) {
        R69 r69 = this.A03;
        if (r69 != null) {
            r69.AAP(interfaceC55992Rtt);
        }
    }

    @Override // p000X.InterfaceC55910RsC
    public void AO1() {
        R69 r69 = this.A03;
        if (r69 != null) {
            r69.AO1();
        }
    }

    @Override // p000X.InterfaceC55910RsC
    public void BTP(QjH qjH) {
        this.A02 = qjH;
    }

    @Override // p000X.InterfaceC55910RsC
    public void release() {
        C8F9 c8f9 = this.A04;
        List list = c8f9.A00;
        c8f9.A00();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            InterfaceC56016RuM interfaceC56016RuM = (InterfaceC56016RuM) list.get(i);
            if (interfaceC56016RuM instanceof InterfaceC55910RsC) {
                ((InterfaceC55910RsC) interfaceC56016RuM).release();
            }
        }
    }
}

package p000X;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.List;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public class S42 extends S77 {
    public C57329SlT A00;

    @Override // p000X.S77, p000X.InterfaceC60170UCa
    /* renamed from: BtC */
    public void CeB() {
        super.CeB();
        if (this.A00 != null) {
            this.A00 = null;
            A0I();
        }
    }

    @Override // p000X.S77, p000X.InterfaceC60170UCa
    public void CL7(TCs tCs, SUB sub, long j) {
        super.CL7(tCs, sub, j);
        int i = 0;
        if (sub != SUB.A04) {
            if (sub != SUB.A02 || this.A00 == null) {
                return;
            }
            List list = tCs.A03;
            int size = list.size();
            while (i < size) {
                C57329SlT c57329SlTA0Y = AbstractC56225RyY.A0Y(list, i);
                if (!c57329SlTA0Y.A01() || c57329SlTA0Y.equals(this.A00)) {
                    i++;
                }
            }
            return;
        }
        C57329SlT c57329SlT = this.A00;
        if (c57329SlT == null) {
            Function3 function3 = TapGestureDetectorKt.A00;
            List list2 = tCs.A03;
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                C57329SlT c57329SlTA0Y2 = AbstractC56225RyY.A0Y(list2, i2);
                if (c57329SlTA0Y2.A01() || c57329SlTA0Y2.A0E || !c57329SlTA0Y2.A0D) {
                    return;
                }
            }
            C57329SlT c57329SlTA0Y3 = AbstractC56225RyY.A0Y(list2, 0);
            c57329SlTA0Y3.A00();
            this.A00 = c57329SlTA0Y3;
            if (((S77) this).A09) {
                long j2 = c57329SlTA0Y3.A04;
                InterfaceC60160UBq interfaceC60160UBq = ((S77) this).A02;
                if (interfaceC60160UBq != null) {
                    TZ0 tz0 = new TZ0();
                    tz0.A00 = j2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    if (S77.A04(this)) {
                        ((S77) this).A08 = AbstractC42681u7.A02(null, null, new C22389Akp(this, tz0, interfaceC60160UBq, (InterfaceC09350Kg) null, 0), A07(), 3);
                        return;
                    } else {
                        ((S77) this).A04 = tz0;
                        AbstractC56224RyX.A1J(tz0, interfaceC60160UBq, A07(), 4);
                        return;
                    }
                }
                return;
            }
            return;
        }
        List list3 = tCs.A03;
        int size3 = list3.size();
        for (int i3 = 0; i3 < size3; i3++) {
            C57329SlT c57329SlTA0Y4 = AbstractC56225RyY.A0Y(list3, i3);
            if (c57329SlTA0Y4.A01() || !c57329SlTA0Y4.A0E || c57329SlTA0Y4.A0D) {
                long jDFD = TVU.A02(this).A0H.DFD(((UAj) AbstractC57405Smj.A00(TRj.A09, this)).B0b());
                long jA0T = AbstractC56226RyZ.A0T(Math.max(0.0f, AbstractC36439HSu.A01(jDFD) - ((int) (j >> 32))) / 2.0f, Math.max(0.0f, AbstractC56224RyX.A04(jDFD, KeyPairVersion.UINT32MAX) - ((int) (j & KeyPairVersion.UINT32MAX))) / 2.0f);
                int size4 = list3.size();
                while (i < size4) {
                    C57329SlT c57329SlTA0Y5 = AbstractC56225RyY.A0Y(list3, i);
                    if (!c57329SlTA0Y5.A01() && !AbstractC57402Smg.A00(c57329SlTA0Y5, j, jA0T)) {
                        i++;
                    }
                }
                return;
            }
        }
        AbstractC56225RyY.A0Y(list3, 0).A00();
        if (((S77) this).A09) {
            long j3 = c57329SlT.A04;
            InterfaceC60160UBq interfaceC60160UBq2 = ((S77) this).A02;
            if (interfaceC60160UBq2 != null) {
                InterfaceC880948m interfaceC880948m = ((S77) this).A08;
                if (interfaceC880948m == null || !interfaceC880948m.BV1()) {
                    TZ0 tz02 = ((S77) this).A04;
                    if (tz02 != null) {
                        AbstractC42681u7.A02(null, null, new L74(tz02, interfaceC60160UBq2, null, 3), A07(), 3);
                    }
                } else {
                    AbstractC42681u7.A02(null, null, new C29048DmA(this, interfaceC60160UBq2, null, 1, j3), A07(), 3);
                }
                ((S77) this).A04 = null;
            }
            ((S77) this).A07.invoke();
        }
        this.A00 = null;
        return;
        this.A00 = null;
        A0I();
    }
}

package p000X;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TMK {
    public C57247SjZ A00;
    public C57104Sdv A01;
    public Sl3 A02;
    public List A03;
    public List A04;
    public List A05;
    public List A06;
    public boolean A07;
    public boolean A08;

    public static void A00(InterfaceC60179UCj interfaceC60179UCj, TMK tmk, List list, List list2) {
        int iBMh = interfaceC60179UCj.BMh();
        int iB2c = interfaceC60179UCj.B2c();
        C58790Tci c58790Tci = new C58790Tci();
        c58790Tci.A00 = iBMh;
        c58790Tci.A01 = iB2c;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        list.add(c58790Tci);
        list2.addAll(interfaceC60179UCj.Aoi());
        Iterator it = interfaceC60179UCj.Aeb().iterator();
        while (it.hasNext()) {
            A00((InterfaceC60179UCj) it.next(), tmk, list, list2);
        }
    }

    public static void A01(TMK tmk) throws C56839SYc, IOException {
        if (tmk.A08) {
            return;
        }
        tmk.A08 = true;
        Sl3 sl3 = tmk.A02;
        sl3.A02(ByteBuffer.wrap(AbstractC57781Sv3.A00));
        sl3.A00();
        for (C56479S9r c56479S9r : tmk.A05) {
            if (sl3.A00 % 8 != 0) {
                throw new C56839SYc("start not a multiple of 8");
            }
            C1EN c1en = new C1EN();
            int iA00 = c56479S9r.A00(c1en);
            c1en.A08(5);
            c1en.A09(1, (byte) 1);
            c1en.A0A(2, iA00);
            C1EN.A01(c1en, (short) 3);
            C1EN.A00(c1en, 0);
            c1en.A07(c1en.A02());
            ByteBuffer byteBuffer = c1en.A06;
            int iRemaining = byteBuffer.remaining();
            int i = (iRemaining + 4) % 8;
            if (i != 0) {
                iRemaining += 8 - i;
            }
            sl3.A01(iRemaining);
            sl3.A02(byteBuffer);
            sl3.A00();
            if ((iRemaining + 4) % 8 != 0) {
                throw new C56839SYc("bytesWritten not a multiple of 8");
            }
        }
        Iterator it = tmk.A03.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            if (it2.hasNext()) {
                it2.next();
                throw AnonymousClass001.A0R("computeBodyLength");
            }
        }
    }

    public void A02() throws C56839SYc, IOException {
        A01(this);
        if (this.A07) {
            return;
        }
        this.A07 = true;
        Sl3 sl3 = this.A02;
        long j = sl3.A00;
        List list = this.A05;
        List list2 = this.A04;
        List list3 = this.A06;
        C1EN c1en = new C1EN();
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < list.size(); i++) {
            iArr[i] = ((C56479S9r) list.get(i)).A00(c1en);
        }
        c1en.A0D(4, size, 4);
        for (int i2 = size - 1; i2 >= 0; i2--) {
            c1en.A06(iArr[i2]);
        }
        int iA03 = c1en.A03();
        Iterator itA13 = AbstractC56226RyZ.A13(c1en, list2, 24, list2.size());
        while (itA13.hasNext()) {
            ((InterfaceC60100U7w) itA13.next()).DMe(c1en);
        }
        int iA032 = c1en.A03();
        Iterator itA132 = AbstractC56226RyZ.A13(c1en, list3, 24, list3.size());
        while (itA132.hasNext()) {
            ((InterfaceC60100U7w) itA132.next()).DMe(c1en);
        }
        int iA033 = c1en.A03();
        c1en.A08(4);
        c1en.A0A(3, iA033);
        c1en.A0A(2, iA032);
        c1en.A0A(1, iA03);
        int iA02 = c1en.A02();
        c1en.A07(iA02);
        c1en.A07(iA02);
        sl3.A02(c1en.A06);
        int i3 = (int) (sl3.A00 - j);
        if (i3 <= 0) {
            throw new IOException("invalid footer");
        }
        sl3.A01(i3);
        sl3.A02(ByteBuffer.wrap(AbstractC57781Sv3.A00));
    }
}

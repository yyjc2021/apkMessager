package p000X;

import android.util.Base64;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.Tf6, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58924Tf6 implements InterfaceC162207iM {

    /* renamed from: $t */
    public final int f3364$t;
    public final Object A00;
    public final Object A01;

    public C58924Tf6(Object obj, Object obj2, int i) {
        this.f3364$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.InterfaceC162207iM
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
        U8L u8l;
        Throwable thA1I;
        if (this.f3364$t != 0) {
            C5H9 c5h9 = (C5H9) this.A00;
            AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A01;
            C18N.A0V(c5h9.A08).markerEnd(238958771, (short) 2);
            abstractC62992t9.set(interfaceC50532OXf.BAr());
            return;
        }
        if (interfaceC50532OXf == null) {
            u8l = (U8L) this.A00;
            thA1I = ECF.A1I("Empty ACS Config Result");
        } else {
            InterfaceC39441nf interfaceC39441nf = (InterfaceC39441nf) interfaceC50532OXf.BAr();
            if (interfaceC39441nf == null) {
                u8l = (U8L) this.A00;
                thA1I = ECF.A1I("Empty ACS Config Response");
            } else {
                HT4 ht4 = (HT4) interfaceC39441nf;
                C24750yX.A0G(ht4, 0);
                HT4 ht4A0J = C18N.A0J(ht4, SDZ.class, -517901648, 1552741885);
                if (ht4A0J != null && ht4A0J.A0m() != null && ht4A0J.A0t(1904812937) != null && ht4A0J.A0t(-96179731) != null) {
                    String strA0m = ht4A0J.A0m();
                    C24750yX.A0F(strA0m);
                    int intValue = ht4A0J.getIntValue(1517530052);
                    String strA0t = ht4A0J.A0t(1904812937);
                    C24750yX.A0F(strA0t);
                    byte[] bArrDecode = Base64.decode(AbstractC44812L6r.A1Z(strA0t), 8);
                    int intValue2 = ht4A0J.getIntValue(-247213892);
                    int intValue3 = ht4A0J.getIntValue(-1800139609);
                    String strA0t2 = ht4A0J.A0t(-96179731);
                    C24750yX.A0F(strA0t2);
                    long j = 1000 * Long.parseLong(strA0t2);
                    long intValue4 = ht4A0J.getIntValue(141821606) * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                    C57190SiM c57190SiM = new C57190SiM();
                    c57190SiM.A05 = strA0m;
                    c57190SiM.A00 = intValue;
                    c57190SiM.A06 = bArrDecode;
                    c57190SiM.A01 = intValue2;
                    c57190SiM.A02 = intValue3;
                    c57190SiM.A03 = j;
                    c57190SiM.A04 = intValue4;
                    ((U8L) this.A00).CXx(c57190SiM);
                    return;
                }
                u8l = (U8L) this.A00;
                thA1I = ECF.A1I("Empty ACS Server Config");
            }
        }
        ((C59132Tik) u8l).A00.A01.onFailure(thA1I);
    }
}

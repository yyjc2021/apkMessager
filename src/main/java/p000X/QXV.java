package p000X;

import android.util.Log;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QXV {
    public static QXV A0G;
    public static final QLq A0H = new QLq();
    public C4C8 A00;
    public C52328Pkj A01;
    public QWY A02;
    public QWZ A03;
    public C96224f2 A04;
    public C5K5 A05;
    public List A06;
    public AtomicReference A07;
    public AtomicReference A08;
    public AtomicReference A09;
    public AtomicReference A0A;
    public AtomicReference A0B;
    public AtomicReference A0C;
    public AtomicReference A0D;
    public AtomicReference A0E;
    public AtomicReference A0F;

    public static final String A00(List list) {
        try {
            C5I5 c5i5 = C5I4.A03;
            C23500vC c23500vCA01 = AbstractC23840wB.A01(AbstractC21220rI.A00(AbstractC23840wB.A00(String.class)));
            InterfaceC09180Jh interfaceC09180Jh = c23500vCA01.A02;
            List list2 = c23500vCA01.A01;
            InterfaceC24730yV interfaceC24730yV = c23500vCA01.A03;
            int i = c23500vCA01.A00 | 2;
            C18P.A1I(interfaceC09180Jh, list2);
            C23500vC c23500vC = new C23500vC();
            c23500vC.A02 = interfaceC09180Jh;
            c23500vC.A01 = list2;
            c23500vC.A03 = interfaceC24730yV;
            c23500vC.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C47R c47rA02 = AbstractC53813Qbn.A02(c23500vC, C5I7.A00);
            C24750yX.A0K(c47rA02, AbstractC93724aA.A00(97));
            return c5i5.A01(list, c47rA02);
        } catch (C79363mS e) {
            Log.e("FBOutputEventListener", AbstractC10760Rg.A1C("Error encoding array of signals: ", e), e);
            return null;
        }
    }
}

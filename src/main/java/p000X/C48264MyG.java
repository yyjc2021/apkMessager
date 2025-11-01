package p000X;

import android.content.Context;
import com.facebook.fury.context.ReqContext;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* renamed from: X.MyG */
/* loaded from: classes9.dex */
public final class C48264MyG {
    public final C273418w A00 = C273318u.A00(131714);

    public final void A00(Context context, InterfaceC50566OZa interfaceC50566OZa, int i) {
        ReqContext reqContextA04 = C03H.A04("MessengerIXTLauncher", 0);
        try {
            HashMap mapA00 = AbstractC47236Mej.A00(interfaceC50566OZa);
            LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(C03S.A00(mapA00.size()));
            Iterator itA10 = AnonymousClass001.A10(mapA00);
            while (itA10.hasNext()) {
                AbstractC93754aD.A1Q(AbstractC44810L6p.A0z(itA10), linkedHashMapA0s);
            }
            C49033NfO c49033NfO = (C49033NfO) AbstractC272018e.A05(131709);
            synchronized (c49033NfO) {
                ((C48625NCy) C273418w.A0D(c49033NfO.A01)).A00 = interfaceC50566OZa;
            }
            N3I n3i = new N3I(interfaceC50566OZa.AZO());
            n3i.A06.put("trigger", linkedHashMapA0s);
            n3i.A03 = interfaceC50566OZa.BC7();
            n3i.A00 = i;
            C46106LqV c46106LqVA00 = n3i.A00();
            C273418w.A0G(this.A00);
            AbstractC93754aD.A13(context);
            C44827L7j.A05(context, c49033NfO, c46106LqVA00);
            if (reqContextA04 != null) {
                reqContextA04.close();
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(reqContextA04, th);
                throw th2;
            }
        }
    }
}

package p000X;

import com.facebook.common.util.TriState;
import com.facebook.fbavatar.config.AvatarConfigRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.Ja9, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40979Ja9 {
    public C273418w A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public ConcurrentHashMap A07;
    public boolean A08;
    public volatile Set A09;

    public static final void A00(C40979Ja9 c40979Ja9, BTQ btq) {
        AbstractMap abstractMapA10;
        if (btq == null) {
            Iterator itA10 = AnonymousClass001.A10(c40979Ja9.A07);
            while (itA10.hasNext()) {
                ((InterfaceC44507Kxp) AnonymousClass001.A13(itA10).getKey()).CWi(TriState.UNSET, C17700kr.A00);
            }
            return;
        }
        List list = (List) btq.A01;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object obj = ((C36550HYd) it.next()).A01;
            if (obj != null) {
                arrayListA0t.add(obj);
            }
        }
        HashSet hashSetA0x = AnonymousClass001.A0x();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        for (Object obj2 : arrayListA0t) {
            if (hashSetA0x.add(((C22641Ap3) obj2).A08)) {
                arrayListA0t2.add(obj2);
            }
        }
        boolean zA03 = ((C141816kF) C273418w.A0D(c40979Ja9.A02)).A03();
        AbstractMap abstractMap = c40979Ja9.A07;
        if (zA03) {
            abstractMapA10 = C18N.A10();
            Iterator itA102 = AnonymousClass001.A10(abstractMap);
            while (itA102.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA102);
                if (C24750yX.areEqual(entryA13.getValue(), btq.A02)) {
                    AbstractC93754aD.A1P(abstractMapA10, entryA13);
                }
            }
        } else {
            abstractMapA10 = abstractMap;
        }
        Iterator itA12 = AnonymousClass001.A12(abstractMapA10);
        while (itA12.hasNext()) {
            ((InterfaceC44507Kxp) AnonymousClass001.A13(itA12).getKey()).CWi((TriState) btq.A00, arrayListA0t2);
        }
    }

    public final C0BC A01(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        InterfaceC17500kW interfaceC17500kW = ((AvatarConfigRepository) C273418w.A0D(this.A00)).A06;
        Object objA0D = C273418w.A0D(this.A01);
        C07400Ar c07400Ar = new C07400Ar(new C22389Akp(objA0D, threadKey, (InterfaceC09350Kg) null, 34, 42));
        C22390Akq c22390Akq = new C22390Akq(objA0D, null, 4);
        int i = AbstractC07300Ae.A00;
        return C0BB.A01(new C29055DmI(0, null), interfaceC17500kW, new AnonymousClass187(new C18B(c22390Akq, c07400Ar, 2), 1));
    }

    public final void A02() {
        C41700Jm2 c41700Jm2 = (C41700Jm2) C273418w.A0D(this.A04);
        ((J7T) AbstractC29061Hl.A06(c41700Jm2.A00, 115556)).A00(null);
        c41700Jm2.A07.set(false);
        c41700Jm2.A01 = C41700Jm2.A09;
        ((J7T) C273418w.A0D(this.A05)).A00(null);
    }

    public final void A03(InterfaceC44507Kxp interfaceC44507Kxp, ThreadKey threadKey) {
        C24750yX.A0I(interfaceC44507Kxp, threadKey);
        this.A07.put(interfaceC44507Kxp, threadKey);
        C41700Jm2 c41700Jm2 = (C41700Jm2) C273418w.A0D(this.A04);
        C40596JKn c40596JKn = new C40596JKn(this);
        C40597JKo c40597JKo = new C40597JKo(this);
        c41700Jm2.A02 = c40596JKn;
        c41700Jm2.A03 = c40597JKo;
    }

    public final void A04(ThreadKey threadKey, Integer num) {
        C24750yX.A0G(threadKey, 0);
        C273418w.A0G(this.A02);
        if (C141816kF.A02()) {
            ((C41790Jnc) C273418w.A0D(this.A03)).A04(C0RG.A1G, AnonymousClass001.A0K());
            AbstractC42681u7.A02(null, null, new C22390Akq(threadKey, this, null, 3), AbstractC93754aD.A10(), 3);
            return;
        }
        BTQ btq = (BTQ) ((J7T) C273418w.A0D(this.A05)).A03.get();
        if (btq == null || (!C24750yX.areEqual(btq.A02, threadKey) && ((C141816kF) C273418w.A0D(this.A02)).A03())) {
            ((C41700Jm2) C273418w.A0D(this.A04)).A01(threadKey, num, this.A08);
        } else {
            ((C41790Jnc) C273418w.A0D(this.A03)).A02(C37886Hzc.A00);
            A00(this, btq);
        }
    }
}

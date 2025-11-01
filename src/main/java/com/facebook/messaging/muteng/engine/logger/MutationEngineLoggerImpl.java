package com.facebook.messaging.muteng.engine.logger;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p000X.AbstractC065506r;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC42681u7;
import p000X.AbstractC43451vZ;
import p000X.AbstractC93724aA;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C06q;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C1519078v;
import p000X.C18N;
import p000X.C22587Ao6;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C28996Dkm;
import p000X.EnumC25944CKq;
import p000X.InterfaceC09350Kg;

/* loaded from: classes6.dex */
public final class MutationEngineLoggerImpl {
    public final C273418w A00 = AbstractC165607oQ.A0L();

    public static final QuickPerformanceLogger A00(MutationEngineLoggerImpl mutationEngineLoggerImpl) {
        return C273418w.A0C(mutationEngineLoggerImpl.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(MutationEngineLoggerImpl mutationEngineLoggerImpl, InterfaceC09350Kg interfaceC09350Kg, int i) {
        C28996Dkm c28996Dkm;
        if (C28996Dkm.A00(1, interfaceC09350Kg)) {
            c28996Dkm = (C28996Dkm) interfaceC09350Kg;
            int i2 = c28996Dkm.A01;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c28996Dkm.A01 = i2 - Integer.MIN_VALUE;
            } else {
                c28996Dkm = new C28996Dkm(mutationEngineLoggerImpl, interfaceC09350Kg, 1);
            }
        }
        Object obj = c28996Dkm.A03;
        C0AY c0ay = C0AY.A02;
        int i3 = c28996Dkm.A01;
        if (i3 == 0) {
            C0AX.A01(obj);
            long jA02 = AbstractC065506r.A02(C06q.A06, 60);
            c28996Dkm.A02 = mutationEngineLoggerImpl;
            c28996Dkm.A00 = i;
            c28996Dkm.A01 = 1;
            if (AbstractC43451vZ.A02(c28996Dkm, jA02) == c0ay) {
                return c0ay;
            }
        } else {
            if (i3 != 1) {
                throw AnonymousClass001.A0N();
            }
            i = c28996Dkm.A00;
            mutationEngineLoggerImpl = (MutationEngineLoggerImpl) c28996Dkm.A02;
            C0AX.A01(obj);
        }
        if (C273418w.A0C(mutationEngineLoggerImpl.A00).isMarkerOn(935401723, i)) {
            C273418w.A0C(mutationEngineLoggerImpl.A00).markerEnd(935401723, i, (short) 113);
        }
        return C0Es.A00;
    }

    public void A02(C1519078v c1519078v) {
        C24750yX.A0G(c1519078v, 0);
        C273418w.A0C(this.A00).markerPoint(935401723, c1519078v.A07.hashCode(), AbstractC10760Rg.A0i("execution_", "_end", c1519078v.A00));
    }

    public void A03(C1519078v c1519078v) {
        C24750yX.A0G(c1519078v, 0);
        String str = c1519078v.A07;
        int iHashCode = str.hashCode();
        C273418w.A0C(this.A00).markerStartWithCancelPolicy(935401723, false, iHashCode);
        AbstractC42681u7.A02(null, null, new C22587Ao6(this, null, iHashCode, 9), AbstractC93754aD.A10(), 3);
        C273418w.A0C(this.A00).markerAnnotate(935401723, iHashCode, "model_id", str);
        C273418w.A0C(this.A00).markerAnnotate(935401723, iHashCode, "queue_name", c1519078v.A03.value);
        C273418w.A0C(this.A00).markerAnnotate(935401723, iHashCode, AnonymousClass000.A00(31), c1519078v.A00);
        Iterator itA12 = AnonymousClass001.A12(c1519078v.A09);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            C273418w.A0C(this.A00).markerAnnotate(935401723, iHashCode, AbstractC10760Rg.A0Z(AbstractC93724aA.A00(389), AnonymousClass001.A0j(entryA13)), AnonymousClass001.A0i(entryA13));
        }
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(this.A00);
        List list = c1519078v.A08;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(((EnumC25944CKq) it.next()).value);
        }
        quickPerformanceLoggerA0C.markerAnnotate(935401723, iHashCode, AbstractC93724aA.A00(1614), C18N.A1b(arrayListA1R, 0));
    }

    public void A04(C1519078v c1519078v, EnumC25944CKq enumC25944CKq) {
        C24750yX.A0I(c1519078v, enumC25944CKq);
        QuickPerformanceLogger quickPerformanceLoggerA0C = C273418w.A0C(this.A00);
        int iHashCode = c1519078v.A07.hashCode();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("step_");
        sbA0k.append(C24750yX.A04(enumC25944CKq.value));
        sbA0k.append('_');
        sbA0k.append(c1519078v.A00);
        quickPerformanceLoggerA0C.markerPoint(935401723, iHashCode, AnonymousClass001.A0e("_end", sbA0k));
    }
}

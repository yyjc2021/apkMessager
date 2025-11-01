package com.facebook.messaging.muteng.engine;

import com.facebook.messaging.muteng.queue.DefaultMutationEngineQueue;
import com.facebook.messaging.muteng.scheduler.DefaultMutationEngineScheduler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import p000X.AbstractC272018e;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC43061un;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C105254wv;
import p000X.C105274wx;
import p000X.C105284wz;
import p000X.C105304x1;
import p000X.C1519078v;
import p000X.C186458q2;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29007Dkx;
import p000X.C4MP;
import p000X.C8q5;
import p000X.EnumC105264ww;
import p000X.EnumC105334x5;
import p000X.InterfaceC09350Kg;

/* loaded from: classes4.dex */
public final class MutationEngineImpl {
    public boolean A00;
    public final C273418w A02 = C273518x.A00(82740);
    public final C273418w A03 = C273518x.A00(82741);
    public final C273418w A01 = C273518x.A00(81937);

    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0Es A00(C1519078v c1519078v, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        C1519078v c1519078vA00;
        MutationEngineImpl mutationEngineImpl;
        if (C29007Dkx.A03(30, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(this, interfaceC09350Kg, 30);
            }
        }
        Object obj = c29007Dkx.A03;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            c1519078vA00 = C1519078v.A00(c1519078v, EnumC105334x5.A04, null, 0, 1019);
            DefaultMutationEngineQueue defaultMutationEngineQueueA00 = ((C105274wx) C273418w.A0D(this.A02)).A00(c1519078v.A03);
            c29007Dkx.A01 = this;
            c29007Dkx.A02 = c1519078vA00;
            c29007Dkx.A00 = 1;
            defaultMutationEngineQueueA00.A04(c1519078vA00, c29007Dkx);
            mutationEngineImpl = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c1519078vA00 = (C1519078v) c29007Dkx.A02;
            mutationEngineImpl = (MutationEngineImpl) c29007Dkx.A01;
            C0AX.A01(obj);
        }
        C1519078v.A01(mutationEngineImpl.A01, c1519078vA00);
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0Es A01(InterfaceC09350Kg interfaceC09350Kg) {
        C186458q2 c186458q2;
        Iterator it;
        Object obj;
        if (C186458q2.A00(6, interfaceC09350Kg)) {
            c186458q2 = (C186458q2) interfaceC09350Kg;
            int i = c186458q2.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c186458q2.A00 = i - Integer.MIN_VALUE;
            } else {
                c186458q2 = new C186458q2(this, interfaceC09350Kg, 6);
            }
        }
        Object obj2 = c186458q2.A03;
        int i2 = c186458q2.A00;
        if (i2 == 0) {
            if (obj2 instanceof C0AK) {
                C0AX.A01(obj2);
            }
            if (!this.A00) {
                this.A00 = true;
            }
            C105254wv c105254wv = (C105254wv) this.A03.A00.get();
            EnumC105264ww[] enumC105264wwArrValues = EnumC105264ww.values();
            ArrayList arrayList = new ArrayList(enumC105264wwArrValues.length);
            for (EnumC105264ww enumC105264ww : enumC105264wwArrValues) {
                C24750yX.A0G(enumC105264ww, 0);
                Map map = c105254wv.A03;
                Object defaultMutationEngineScheduler = map.get(enumC105264ww);
                if (defaultMutationEngineScheduler == null) {
                    if (enumC105264ww.ordinal() != 0) {
                        throw C18N.A16();
                    }
                    C4MP c4mp = (C4MP) c105254wv.A02.A00.get();
                    DefaultMutationEngineQueue defaultMutationEngineQueueA00 = ((C105274wx) c105254wv.A01.A00.get()).A00(enumC105264ww);
                    C105284wz c105284wz = (C105284wz) c105254wv.A00.A00.get();
                    Map map2 = c105284wz.A02;
                    Object c105304x1 = map2.get(enumC105264ww);
                    if (c105304x1 == null) {
                        C4MP c4mp2 = (C4MP) c105284wz.A01.A00.get();
                        DefaultMutationEngineQueue defaultMutationEngineQueueA002 = ((C105274wx) c105284wz.A00.A00.get()).A00(enumC105264ww);
                        AbstractC272018e.A0F(c4mp2);
                        try {
                            c105304x1 = new C105304x1(defaultMutationEngineQueueA002);
                            AbstractC272018e.A0D();
                            map2.put(enumC105264ww, c105304x1);
                        } catch (Throwable th) {
                            AbstractC272018e.A0D();
                            throw th;
                        }
                    }
                    C105304x1 c105304x12 = (C105304x1) c105304x1;
                    AbstractC272018e.A0F(c4mp);
                    defaultMutationEngineScheduler = new DefaultMutationEngineScheduler(c105304x12, defaultMutationEngineQueueA00);
                    AbstractC272018e.A0D();
                    map.put(enumC105264ww, defaultMutationEngineScheduler);
                }
                arrayList.add(defaultMutationEngineScheduler);
            }
            it = arrayList.iterator();
            obj = arrayList;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            it = (Iterator) c186458q2.A02;
            Object obj3 = c186458q2.A01;
            C0AX.A01(obj2);
            obj = obj3;
        }
        while (it.hasNext()) {
            Object next = it.next();
            c186458q2.A01 = obj;
            c186458q2.A02 = it;
            c186458q2.A00 = 1;
            Integer num = C0RG.A00;
            AbstractC42681u7.A02(null, null, new C8q5(next, null, 13), AbstractC43061un.A01(AbstractC43031uk.A02(num)), 3);
            AbstractC42681u7.A02(null, null, new C8q5(next, null, 14), AbstractC43061un.A01(AbstractC43031uk.A02(num)), 3);
        }
        return C0Es.A00;
    }
}

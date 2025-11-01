package com.facebook.messaging.muteng.queue;

import com.facebook.proxygen.TraceFieldType;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC105354x7;
import p000X.AbstractC12100Xa;
import p000X.AbstractC16250gj;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Am;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C101154nt;
import p000X.C105324x4;
import p000X.C105344x6;
import p000X.C1519078v;
import p000X.C186468q3;
import p000X.C22712AqD;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C29007Dkx;
import p000X.C38171l0;
import p000X.EnumC105264ww;
import p000X.EnumC105334x5;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC12030Wt;

/* loaded from: classes4.dex */
public final class DefaultMutationEngineQueue {
    public final C273418w A00 = C273518x.A00(82873);
    public final C273418w A01 = C273518x.A00(81937);
    public final EnumC105264ww A02;
    public final InterfaceC12030Wt A03;
    public final InterfaceC12030Wt A04;
    public final InterfaceC12030Wt A05;

    public DefaultMutationEngineQueue(EnumC105264ww enumC105264ww) {
        this.A02 = enumC105264ww;
        Integer num = C0RG.A00;
        this.A03 = C0Am.A00(num, 0, 100);
        this.A05 = C0Am.A00(num, 0, 100);
        this.A04 = C0Am.A00(num, 0, 100);
    }

    private C1519078v A00(String str) {
        C105324x4 c105324x4 = (C105324x4) C273418w.A0D(this.A00);
        EnumC105264ww enumC105264ww = this.A02;
        C105344x6 c105344x6 = (C105344x6) C273418w.A0D(c105324x4.A00);
        C24750yX.A0G(str, 0);
        C101154nt c101154ntA00 = AbstractC105354x7.A00(new C38171l0(TraceFieldType.RequestID, str), new C38171l0("queue_name", enumC105264ww.toString()));
        C24750yX.A0F(c101154ntA00);
        return (C1519078v) AbstractC12100Xa.A0V(C105344x6.A00(c101154ntA00, c105344x6));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A01(C1519078v c1519078v, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        DefaultMutationEngineQueue defaultMutationEngineQueue;
        if (C29007Dkx.A03(32, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(this, interfaceC09350Kg, 32);
            }
        }
        Object objA00 = c29007Dkx.A03;
        Object obj = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            String str = c1519078v.A07;
            c29007Dkx.A01 = this;
            c29007Dkx.A02 = c1519078v;
            c29007Dkx.A00 = 1;
            objA00 = A00(str);
            if (objA00 == obj) {
                return obj;
            }
            defaultMutationEngineQueue = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                c1519078v = (C1519078v) c29007Dkx.A02;
                defaultMutationEngineQueue = (DefaultMutationEngineQueue) c29007Dkx.A01;
                C0AX.A01(objA00);
                defaultMutationEngineQueue.A05.DG3(c1519078v);
                defaultMutationEngineQueue.A04.DG3(c1519078v.A07);
                return C0Es.A00;
            }
            c1519078v = (C1519078v) c29007Dkx.A02;
            defaultMutationEngineQueue = (DefaultMutationEngineQueue) c29007Dkx.A01;
            C0AX.A01(objA00);
        }
        C1519078v c1519078v2 = (C1519078v) objA00;
        if (c1519078v2 != null) {
            C105324x4 c105324x4 = (C105324x4) C273418w.A0D(defaultMutationEngineQueue.A00);
            C1519078v c1519078vA00 = C1519078v.A00(c1519078v, EnumC105334x5.A04, null, c1519078v2.A00 + 1, 891);
            c29007Dkx.A01 = defaultMutationEngineQueue;
            c29007Dkx.A02 = c1519078v;
            c29007Dkx.A00 = 2;
            c105324x4.A01(c1519078vA00);
            defaultMutationEngineQueue.A05.DG3(c1519078v);
            defaultMutationEngineQueue.A04.DG3(c1519078v.A07);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A02(EnumC105334x5 enumC105334x5, String str, String str2, InterfaceC09350Kg interfaceC09350Kg) {
        C22712AqD c22712AqD;
        DefaultMutationEngineQueue defaultMutationEngineQueue;
        if (C22712AqD.A02(22, interfaceC09350Kg)) {
            c22712AqD = (C22712AqD) interfaceC09350Kg;
            int i = c22712AqD.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22712AqD.A00 = i - Integer.MIN_VALUE;
            } else {
                c22712AqD = new C22712AqD(this, interfaceC09350Kg, 22);
            }
        }
        Object objA00 = c22712AqD.A04;
        Object obj = C0AY.A02;
        int i2 = c22712AqD.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            c22712AqD.A01 = this;
            c22712AqD.A02 = enumC105334x5;
            c22712AqD.A03 = str2;
            c22712AqD.A00 = 1;
            objA00 = A00(str);
            if (objA00 == obj) {
                return obj;
            }
            defaultMutationEngineQueue = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                Object obj2 = c22712AqD.A01;
                C0AX.A01(objA00);
                return obj2;
            }
            str2 = (String) c22712AqD.A03;
            enumC105334x5 = (EnumC105334x5) c22712AqD.A02;
            defaultMutationEngineQueue = (DefaultMutationEngineQueue) c22712AqD.A01;
            C0AX.A01(objA00);
        }
        C1519078v c1519078v = (C1519078v) objA00;
        if (c1519078v == null) {
            throw AnonymousClass001.A0L("Item not found");
        }
        if (enumC105334x5 == null) {
            enumC105334x5 = c1519078v.A04;
        }
        if (str2 == null) {
            str2 = c1519078v.A06;
        }
        C1519078v c1519078vA00 = C1519078v.A00(c1519078v, enumC105334x5, str2, 0, 1011);
        c22712AqD.A01 = c1519078vA00;
        c22712AqD.A02 = null;
        c22712AqD.A03 = null;
        c22712AqD.A00 = 2;
        defaultMutationEngineQueue.A05(c1519078vA00, c22712AqD);
        return c1519078vA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x004c -> B:12:0x0032). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004e -> B:12:0x0032). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A03(InterfaceC09350Kg interfaceC09350Kg) {
        C186468q3 c186468q3;
        DefaultMutationEngineQueue defaultMutationEngineQueue;
        Iterator it;
        if (C186468q3.A00(3, interfaceC09350Kg)) {
            c186468q3 = (C186468q3) interfaceC09350Kg;
            int i = c186468q3.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c186468q3.A00 = i - Integer.MIN_VALUE;
            } else {
                c186468q3 = new C186468q3(this, interfaceC09350Kg, 3);
            }
        }
        Object objA00 = c186468q3.A04;
        Object obj = C0AY.A02;
        int i2 = c186468q3.A00;
        if (i2 == 0) {
            if (objA00 instanceof C0AK) {
                C0AX.A01(objA00);
            }
            C105324x4 c105324x4 = (C105324x4) this.A00.A00.get();
            EnumC105264ww enumC105264ww = this.A02;
            List listA1H = AbstractC16250gj.A1H(EnumC105334x5.A04, EnumC105334x5.A05, EnumC105334x5.A06);
            c186468q3.A01 = this;
            c186468q3.A00 = 1;
            objA00 = c105324x4.A00(enumC105264ww, listA1H);
            if (objA00 == obj) {
                return obj;
            }
            defaultMutationEngineQueue = this;
        } else if (i2 == 1) {
            defaultMutationEngineQueue = (DefaultMutationEngineQueue) c186468q3.A01;
            C0AX.A01(objA00);
        } else {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            C1519078v c1519078v = (C1519078v) c186468q3.A03;
            it = (Iterator) c186468q3.A02;
            defaultMutationEngineQueue = (DefaultMutationEngineQueue) c186468q3.A01;
            C0AX.A01(objA00);
            defaultMutationEngineQueue.A05.DG3(c1519078v);
            C1519078v.A01(defaultMutationEngineQueue.A01, c1519078v);
            if (it.hasNext()) {
                c1519078v = (C1519078v) it.next();
                if (c1519078v.A04 == EnumC105334x5.A05) {
                    C1519078v c1519078vA00 = C1519078v.A00(c1519078v, EnumC105334x5.A06, null, c1519078v.A00 + 1, 891);
                    c186468q3.A01 = defaultMutationEngineQueue;
                    c186468q3.A02 = it;
                    c186468q3.A03 = c1519078v;
                    c186468q3.A00 = 2;
                    defaultMutationEngineQueue.A05(c1519078vA00, c186468q3);
                }
                defaultMutationEngineQueue.A05.DG3(c1519078v);
                C1519078v.A01(defaultMutationEngineQueue.A01, c1519078v);
                if (it.hasNext()) {
                    return C0Es.A00;
                }
            }
        }
        it = ((List) objA00).iterator();
        if (it.hasNext()) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0Es A04(C1519078v c1519078v, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        DefaultMutationEngineQueue defaultMutationEngineQueue;
        if (C29007Dkx.A03(31, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(this, interfaceC09350Kg, 31);
            }
        }
        Object obj = c29007Dkx.A03;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C105324x4 c105324x4 = (C105324x4) C273418w.A0D(this.A00);
            c29007Dkx.A01 = this;
            c29007Dkx.A02 = c1519078v;
            c29007Dkx.A00 = 1;
            c105324x4.A01(c1519078v);
            defaultMutationEngineQueue = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c1519078v = (C1519078v) c29007Dkx.A02;
            defaultMutationEngineQueue = (DefaultMutationEngineQueue) c29007Dkx.A01;
            C0AX.A01(obj);
        }
        defaultMutationEngineQueue.A03.DG3(c1519078v);
        defaultMutationEngineQueue.A04.DG3(c1519078v.A07);
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C0Es A05(C1519078v c1519078v, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        DefaultMutationEngineQueue defaultMutationEngineQueue;
        if (C29007Dkx.A03(33, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(this, interfaceC09350Kg, 33);
            }
        }
        Object obj = c29007Dkx.A03;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C105324x4 c105324x4 = (C105324x4) C273418w.A0D(this.A00);
            c29007Dkx.A01 = this;
            c29007Dkx.A02 = c1519078v;
            c29007Dkx.A00 = 1;
            c105324x4.A01(c1519078v);
            defaultMutationEngineQueue = this;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c1519078v = (C1519078v) c29007Dkx.A02;
            defaultMutationEngineQueue = (DefaultMutationEngineQueue) c29007Dkx.A01;
            C0AX.A01(obj);
        }
        defaultMutationEngineQueue.A04.DG3(c1519078v.A07);
        return C0Es.A00;
    }
}

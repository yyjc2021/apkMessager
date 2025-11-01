package p000X;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.18B, reason: invalid class name */
/* loaded from: classes.dex */
public final class C18B implements InterfaceC17500kW {

    /* renamed from: $t */
    public final int f77$t;
    public final Object A00;
    public final Object A01;

    public C18B(Function2 function2, InterfaceC17500kW interfaceC17500kW, int i) {
        this.f77$t = i;
        if (i != 0) {
            this.A00 = interfaceC17500kW;
            this.A01 = function2;
        } else {
            this.A01 = interfaceC17500kW;
            this.A00 = function2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0019, code lost:
    
        if (r4 == p000X.C0AY.A02) goto L6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e9  */
    @Override // p000X.InterfaceC17500kW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object collect(InterfaceC17470kT interfaceC17470kT, InterfaceC09350Kg interfaceC09350Kg) throws Throwable {
        C16380gz c16380gz;
        C0M7 c0m7;
        Object objCollect;
        int i;
        C0BN c0bn;
        C18B c18b;
        InterfaceC17470kT interfaceC17470kT2;
        int i2;
        C16330gu c16330gu;
        Object objA00;
        int i3;
        C18B c18b2;
        Object obj;
        switch (this.f77$t) {
            case 0:
                try {
                    if (interfaceC09350Kg instanceof C16380gz) {
                        c16380gz = (C16380gz) interfaceC09350Kg;
                        i2 = c16380gz.label;
                        if ((i2 & Integer.MIN_VALUE) != 0) {
                            int i4 = i2 - Integer.MIN_VALUE;
                            c16380gz.label = i4;
                            c0m7 = i4;
                        }
                        Object obj2 = c16380gz.result;
                        objCollect = C0AY.A02;
                        i = c16380gz.label;
                        if (i != 0) {
                            C0AX.A01(obj2);
                            c0bn = new C0BN();
                            c0bn.element = true;
                            InterfaceC17500kW interfaceC17500kW = (InterfaceC17500kW) this.A01;
                            C271617z c271617z = new C271617z(c0bn, interfaceC17470kT, 0);
                            c16380gz.L$0 = this;
                            c16380gz.L$1 = interfaceC17470kT;
                            c16380gz.L$2 = c0bn;
                            c16380gz.label = 1;
                            if (interfaceC17500kW.collect(c271617z, c16380gz) != objCollect) {
                                c18b = this;
                                interfaceC17470kT2 = interfaceC17470kT;
                            }
                            return objCollect;
                        }
                        if (i == 1) {
                            c0bn = (C0BN) c16380gz.L$2;
                            InterfaceC17470kT interfaceC17470kT3 = (InterfaceC17470kT) c16380gz.L$1;
                            c18b = (C18B) c16380gz.L$0;
                            C0AX.A01(obj2);
                            interfaceC17470kT2 = interfaceC17470kT3;
                        } else {
                            if (i != 2) {
                                throw AnonymousClass001.A0N();
                            }
                            C0M7 c0m72 = (C0M7) c16380gz.L$0;
                            C0AX.A01(obj2);
                            c0m7 = c0m72;
                            break;
                        }
                        if (c0bn.element) {
                            C09030Hz c09030Hz = new C09030Hz(c16380gz.getContext(), interfaceC17470kT2);
                            Function2 function2 = (Function2) c18b.A00;
                            c16380gz.L$0 = c09030Hz;
                            c16380gz.L$1 = null;
                            c16380gz.L$2 = null;
                            c16380gz.label = 2;
                            Object objInvoke = function2.invoke(c09030Hz, c16380gz);
                            c0m7 = c09030Hz;
                            if (objInvoke == objCollect) {
                                return objCollect;
                            }
                        }
                    }
                    if (i != 0) {
                    }
                    if (c0bn.element) {
                    }
                } finally {
                    c0m7.releaseIntercepted();
                }
                c16380gz = new C16380gz(this, interfaceC09350Kg);
                c0m7 = i2;
                Object obj22 = c16380gz.result;
                objCollect = C0AY.A02;
                i = c16380gz.label;
                break;
            case 1:
                if (interfaceC09350Kg instanceof C16330gu) {
                    c16330gu = (C16330gu) interfaceC09350Kg;
                    int i5 = c16330gu.label;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        c16330gu.label = i5 - Integer.MIN_VALUE;
                    }
                    objA00 = c16330gu.result;
                    objCollect = C0AY.A02;
                    i3 = c16330gu.label;
                    if (i3 != 0) {
                        C0AX.A01(objA00);
                        InterfaceC17500kW interfaceC17500kW2 = (InterfaceC17500kW) this.A01;
                        c16330gu.L$0 = this;
                        c16330gu.L$1 = interfaceC17470kT;
                        c16330gu.label = 1;
                        objA00 = C0OE.A00(c16330gu, interfaceC17500kW2, interfaceC17470kT);
                        if (objA00 != objCollect) {
                            c18b2 = this;
                            obj = interfaceC17470kT;
                        }
                        return objCollect;
                    }
                    if (i3 == 1) {
                        Object obj3 = c16330gu.L$1;
                        c18b2 = (C18B) c16330gu.L$0;
                        C0AX.A01(objA00);
                        obj = obj3;
                    } else {
                        if (i3 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA00);
                        break;
                    }
                    if (objA00 != null) {
                        Function3 function3 = (Function3) c18b2.A00;
                        c16330gu.L$0 = null;
                        c16330gu.L$1 = null;
                        c16330gu.label = 2;
                        if (function3.invoke(obj, objA00, c16330gu) == objCollect) {
                            return objCollect;
                        }
                    }
                }
                c16330gu = new C16330gu(this, interfaceC09350Kg);
                objA00 = c16330gu.result;
                objCollect = C0AY.A02;
                i3 = c16330gu.label;
                if (i3 != 0) {
                }
                if (objA00 != null) {
                }
                break;
            default:
                objCollect = ((InterfaceC17500kW) this.A00).collect(new C271617z((Function2) this.A01, interfaceC17470kT, 2), interfaceC09350Kg);
                break;
        }
        return C0Es.A00;
    }

    public C18B(Function3 function3, InterfaceC17500kW interfaceC17500kW) {
        this.f77$t = 1;
        this.A01 = interfaceC17500kW;
        this.A00 = function3;
    }
}

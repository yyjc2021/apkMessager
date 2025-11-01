package p000X;

import androidx.room.util.DBUtil__DBUtil_androidKt;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NOC {
    public LA2 A00;
    public LA2 A01;
    public LA2 A02;
    public LA2 A03;
    public L80 A04;
    public L80 A05;
    public L80 A06;
    public C46920MWj A07;
    public C46920MWj A08;
    public C46920MWj A09;
    public C46920MWj A0A;
    public C79B A0B;

    public NOC() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static Object A00(C79B c79b, InterfaceC09350Kg interfaceC09350Kg, int i) {
        return DBUtil__DBUtil_androidKt.A01(c79b, interfaceC09350Kg, new C50236OHw(i), false, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object A01(C46095Lq4 c46095Lq4, C46115Lqi c46115Lqi, NOC noc, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        C28998Dko c28998Dko;
        Object obj;
        C79B c79b;
        int i;
        if (C28998Dko.A00(6, interfaceC09350Kg)) {
            c28998Dko = (C28998Dko) interfaceC09350Kg;
            int i2 = c28998Dko.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c28998Dko.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c28998Dko = new C28998Dko(noc, interfaceC09350Kg, 6);
            }
        }
        Object obj2 = c28998Dko.A03;
        C0AY c0ay = C0AY.A02;
        int i3 = c28998Dko.A00;
        if (i3 == 0) {
            C0AX.A01(obj2);
            c28998Dko.A01 = noc;
            c28998Dko.A02 = c46095Lq4;
            c28998Dko.A04 = z;
            c28998Dko.A00 = 1;
            obj = c46095Lq4;
            if (noc.A04(c28998Dko, new C46115Lqi[]{c46115Lqi}) == c0ay) {
                return c0ay;
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2 && i3 != 3) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj2);
                return C0Es.A00;
            }
            z = c28998Dko.A04;
            Object obj3 = c28998Dko.A02;
            noc = (NOC) c28998Dko.A01;
            C0AX.A01(obj2);
            obj = obj3;
        }
        C46095Lq4[] c46095Lq4Arr = {(C46095Lq4) obj};
        c28998Dko.A01 = null;
        c28998Dko.A02 = null;
        if (z) {
            c28998Dko.A00 = 2;
            c79b = noc.A0B;
            i = 20;
        } else {
            c28998Dko.A00 = 3;
            c79b = noc.A0B;
            i = 23;
        }
        if (DBUtil__DBUtil_androidKt.A01(c79b, c28998Dko, new C50239OHz(c46095Lq4Arr, noc, i), false, true) == c0ay) {
            return c0ay;
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0070 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x009d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object A02(NOC noc, InterfaceC09350Kg interfaceC09350Kg) {
        C43307Kcp c43307Kcp;
        if (C43307Kcp.A01(21, interfaceC09350Kg)) {
            c43307Kcp = (C43307Kcp) interfaceC09350Kg;
            int i = c43307Kcp.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43307Kcp.A00 = i - Integer.MIN_VALUE;
            } else {
                c43307Kcp = new C43307Kcp(noc, interfaceC09350Kg, 21);
            }
        }
        Object obj = c43307Kcp.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c43307Kcp.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            c43307Kcp.A01 = noc;
            c43307Kcp.A00 = 1;
            if (A00(noc.A0B, c43307Kcp, 13) == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    noc = (NOC) c43307Kcp.A01;
                    C0AX.A01(obj);
                    c43307Kcp.A01 = noc;
                    c43307Kcp.A00 = 3;
                    if (A00(noc.A0B, c43307Kcp, 14) == c0ay) {
                        return c0ay;
                    }
                    c43307Kcp.A01 = noc;
                    c43307Kcp.A00 = 4;
                    if (A00(noc.A0B, c43307Kcp, 16) == c0ay) {
                    }
                    c43307Kcp.A01 = null;
                    c43307Kcp.A00 = 5;
                    if (A00(noc.A0B, c43307Kcp, 12) == c0ay) {
                    }
                    return C0Es.A00;
                }
                if (i2 == 3) {
                    noc = (NOC) c43307Kcp.A01;
                    C0AX.A01(obj);
                    c43307Kcp.A01 = noc;
                    c43307Kcp.A00 = 4;
                    if (A00(noc.A0B, c43307Kcp, 16) == c0ay) {
                        return c0ay;
                    }
                    c43307Kcp.A01 = null;
                    c43307Kcp.A00 = 5;
                    if (A00(noc.A0B, c43307Kcp, 12) == c0ay) {
                    }
                    return C0Es.A00;
                }
                if (i2 != 4) {
                    if (i2 != 5) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                noc = (NOC) c43307Kcp.A01;
                C0AX.A01(obj);
                c43307Kcp.A01 = null;
                c43307Kcp.A00 = 5;
                if (A00(noc.A0B, c43307Kcp, 12) == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            }
            noc = (NOC) c43307Kcp.A01;
            C0AX.A01(obj);
        }
        c43307Kcp.A01 = noc;
        c43307Kcp.A00 = 2;
        if (A00(noc.A0B, c43307Kcp, 17) == c0ay) {
            return c0ay;
        }
        c43307Kcp.A01 = noc;
        c43307Kcp.A00 = 3;
        if (A00(noc.A0B, c43307Kcp, 14) == c0ay) {
        }
        c43307Kcp.A01 = noc;
        c43307Kcp.A00 = 4;
        if (A00(noc.A0B, c43307Kcp, 16) == c0ay) {
        }
        c43307Kcp.A01 = null;
        c43307Kcp.A00 = 5;
        if (A00(noc.A0B, c43307Kcp, 12) == c0ay) {
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ce A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object A03(NOC noc, InterfaceC09350Kg interfaceC09350Kg, C22775ArS[] c22775ArSArr, C23944BRv[] c23944BRvArr, BTO[] btoArr, C46095Lq4[] c46095Lq4Arr, C46115Lqi[] c46115LqiArr) {
        C29000Dkq c29000Dkq;
        C46115Lqi[] c46115LqiArr2;
        Object[] objArrCopyOf;
        Object[] objArrCopyOf2;
        NOC noc2 = noc;
        C23944BRv[] c23944BRvArr2 = c23944BRvArr;
        BTO[] btoArr2 = btoArr;
        C46115Lqi[] c46115LqiArr3 = c46115LqiArr;
        C46095Lq4[] c46095Lq4Arr2 = c46095Lq4Arr;
        if (C29000Dkq.A00(8, interfaceC09350Kg)) {
            c29000Dkq = (C29000Dkq) interfaceC09350Kg;
            int i = c29000Dkq.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29000Dkq.A00 = i - Integer.MIN_VALUE;
            } else {
                c29000Dkq = new C29000Dkq(noc2, interfaceC09350Kg, 8);
            }
        }
        Object obj = c29000Dkq.A06;
        C0AY c0ay = C0AY.A02;
        int i2 = c29000Dkq.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            Object[] objArrCopyOf3 = Arrays.copyOf(c22775ArSArr, c22775ArSArr.length);
            c29000Dkq.A01 = noc2;
            c29000Dkq.A02 = btoArr2;
            c29000Dkq.A03 = c46115LqiArr3;
            c29000Dkq.A04 = c46095Lq4Arr2;
            c29000Dkq.A05 = c23944BRvArr2;
            c29000Dkq.A00 = 1;
            if (objArrCopyOf3 == null) {
                throw new NullPointerException();
            }
            if (DBUtil__DBUtil_androidKt.A01(noc2.A0B, c29000Dkq, new C50239OHz(objArrCopyOf3, noc2, 22), false, true) == c0ay) {
                return c0ay;
            }
        } else if (i2 == 1) {
            c23944BRvArr2 = (C23944BRv[]) c29000Dkq.A05;
            c46095Lq4Arr2 = (C46095Lq4[]) c29000Dkq.A04;
            c46115LqiArr3 = (C46115Lqi[]) c29000Dkq.A03;
            btoArr2 = (BTO[]) c29000Dkq.A02;
            noc2 = (NOC) c29000Dkq.A01;
            C0AX.A01(obj);
        } else if (i2 == 2) {
            c23944BRvArr2 = (C23944BRv[]) c29000Dkq.A04;
            c46095Lq4Arr2 = (C46095Lq4[]) c29000Dkq.A03;
            c46115LqiArr3 = (C46115Lqi[]) c29000Dkq.A02;
            noc2 = (NOC) c29000Dkq.A01;
            C0AX.A01(obj);
            c46115LqiArr2 = (C46115Lqi[]) Arrays.copyOf(c46115LqiArr3, c46115LqiArr3.length);
            c29000Dkq.A01 = noc2;
            c29000Dkq.A02 = c46095Lq4Arr2;
            c29000Dkq.A03 = c23944BRvArr2;
            c29000Dkq.A04 = null;
            c29000Dkq.A00 = 3;
            if (noc2.A04(c29000Dkq, c46115LqiArr2) == c0ay) {
                return c0ay;
            }
            objArrCopyOf = Arrays.copyOf(c46095Lq4Arr2, c46095Lq4Arr2.length);
            c29000Dkq.A01 = noc2;
            c29000Dkq.A02 = c23944BRvArr2;
            c29000Dkq.A03 = null;
            c29000Dkq.A00 = 4;
            if (objArrCopyOf == null) {
            }
        } else {
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 != 5) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                c23944BRvArr2 = (C23944BRv[]) c29000Dkq.A02;
                noc2 = (NOC) c29000Dkq.A01;
                C0AX.A01(obj);
                objArrCopyOf2 = Arrays.copyOf(c23944BRvArr2, c23944BRvArr2.length);
                c29000Dkq.A01 = null;
                c29000Dkq.A02 = null;
                c29000Dkq.A00 = 5;
                if (objArrCopyOf2 != null) {
                    throw new NullPointerException();
                }
                if (DBUtil__DBUtil_androidKt.A01(noc2.A0B, c29000Dkq, new C50239OHz(objArrCopyOf2, noc2, 24), false, true) == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            }
            c23944BRvArr2 = (C23944BRv[]) c29000Dkq.A03;
            c46095Lq4Arr2 = (C46095Lq4[]) c29000Dkq.A02;
            noc2 = (NOC) c29000Dkq.A01;
            C0AX.A01(obj);
            objArrCopyOf = Arrays.copyOf(c46095Lq4Arr2, c46095Lq4Arr2.length);
            c29000Dkq.A01 = noc2;
            c29000Dkq.A02 = c23944BRvArr2;
            c29000Dkq.A03 = null;
            c29000Dkq.A00 = 4;
            if (objArrCopyOf == null) {
                throw new NullPointerException();
            }
            if (DBUtil__DBUtil_androidKt.A01(noc2.A0B, c29000Dkq, new C50239OHz(objArrCopyOf, noc2, 20), false, true) == c0ay) {
                return c0ay;
            }
            objArrCopyOf2 = Arrays.copyOf(c23944BRvArr2, c23944BRvArr2.length);
            c29000Dkq.A01 = null;
            c29000Dkq.A02 = null;
            c29000Dkq.A00 = 5;
            if (objArrCopyOf2 != null) {
            }
        }
        Object[] objArrCopyOf4 = Arrays.copyOf(btoArr2, btoArr2.length);
        c29000Dkq.A01 = noc2;
        c29000Dkq.A02 = c46115LqiArr3;
        c29000Dkq.A03 = c46095Lq4Arr2;
        c29000Dkq.A04 = c23944BRvArr2;
        c29000Dkq.A05 = null;
        c29000Dkq.A00 = 2;
        if (objArrCopyOf4 == null) {
            throw new NullPointerException();
        }
        if (DBUtil__DBUtil_androidKt.A01(noc2.A0B, c29000Dkq, new C50239OHz(objArrCopyOf4, noc2, 21), false, true) == c0ay) {
            return c0ay;
        }
        c46115LqiArr2 = (C46115Lqi[]) Arrays.copyOf(c46115LqiArr3, c46115LqiArr3.length);
        c29000Dkq.A01 = noc2;
        c29000Dkq.A02 = c46095Lq4Arr2;
        c29000Dkq.A03 = c23944BRvArr2;
        c29000Dkq.A04 = null;
        c29000Dkq.A00 = 3;
        if (noc2.A04(c29000Dkq, c46115LqiArr2) == c0ay) {
        }
        objArrCopyOf = Arrays.copyOf(c46095Lq4Arr2, c46095Lq4Arr2.length);
        c29000Dkq.A01 = noc2;
        c29000Dkq.A02 = c23944BRvArr2;
        c29000Dkq.A03 = null;
        c29000Dkq.A00 = 4;
        if (objArrCopyOf == null) {
        }
    }

    public Object A04(InterfaceC09350Kg interfaceC09350Kg, C46115Lqi[] c46115LqiArr) {
        if (c46115LqiArr != null) {
            return DBUtil__DBUtil_androidKt.A01(this.A0B, interfaceC09350Kg, new C50239OHz(c46115LqiArr, this, 25), false, true);
        }
        throw new NullPointerException();
    }
}

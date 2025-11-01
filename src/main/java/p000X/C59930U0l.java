package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.U0l */
/* loaded from: classes11.dex */
public final class C59930U0l extends C0L1 implements Function0 {

    /* renamed from: $t */
    public final int f3467$t;

    /* JADX WARN: Illegal instructions before constructor call */
    public C59930U0l(Object obj, int i) {
        Class cls;
        String str;
        int i2;
        String str2;
        this.f3467$t = i;
        switch (i) {
            case 0:
                cls = S78.class;
                str = "requestFocus()Z";
                i2 = 0;
                str2 = "requestFocus";
                break;
            case 1:
                cls = C57167ShZ.class;
                str = "invalidateNodes()V";
                i2 = 0;
                str2 = "invalidateNodes";
                break;
            default:
                cls = C57197SiU.class;
                str = "doOnQueryFailure()V";
                i2 = 0;
                str2 = "doOnQueryFailure";
                break;
        }
        super(i2, obj, cls, str2, str, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:167:0x00fc, code lost:
    
        r0 = "onFocusEvent called on wrong node";
     */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0112  */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        UAS uas;
        C58647TaK c58647TaK;
        switch (this.f3467$t) {
            case 0:
                return Boolean.valueOf(((S78) this.receiver).A02.CrJ(7));
            case 1:
                C57167ShZ c57167ShZ = (C57167ShZ) this.receiver;
                C56410S5e c56410S5e = ((C58647TaK) c57167ShZ.A02).A04;
                if (c56410S5e == null) {
                    long[] jArr = c57167ShZ.A00.A02;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i = 0;
                        while (true) {
                            long j = jArr[i];
                            if ((AbstractC56224RyX.A0N(j, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                                int iA09 = AbstractC56224RyX.A09(i, length);
                                for (int i2 = 0; i2 < iA09; i2++) {
                                    if ((j & 255) < 128) {
                                        break;
                                    } else {
                                        j >>= 8;
                                    }
                                }
                                if (iA09 == 8) {
                                    if (i != length) {
                                        i++;
                                    }
                                }
                            }
                        }
                    }
                    uas = c57167ShZ.A02;
                    c58647TaK = (C58647TaK) uas;
                    if (c58647TaK.A04 != null || c58647TaK.A05.A0G() == EnumC56820SXi.A05) {
                        ((C58647TaK) uas).A06.AFl();
                    }
                    c57167ShZ.A01.A06();
                    c57167ShZ.A00.A06();
                    c57167ShZ.A04 = false;
                    break;
                } else {
                    if (c56410S5e.A09) {
                        if (c57167ShZ.A01.A05(c56410S5e)) {
                            c56410S5e.A0H();
                        }
                        c56410S5e.A0G();
                        AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) c56410S5e).A03;
                        if (!abstractC58722TbZ.A09) {
                            String str = "visitAncestors called on an unattached node";
                            AbstractC58463THh.A01(str);
                            throw C0RU.createAndThrow();
                        }
                        C58734Tbl c58734TblA02 = TVU.A02(c56410S5e);
                        if (c58734TblA02 != null) {
                            while (true) {
                                if (TV7.A00(c58734TblA02, 5120) != 0) {
                                    while (abstractC58722TbZ != null) {
                                        if ((abstractC58722TbZ.A01 & 5120) != 0 && (abstractC58722TbZ instanceof UCL) && c57167ShZ.A00.A05(abstractC58722TbZ)) {
                                            break;
                                        } else {
                                            abstractC58722TbZ = abstractC58722TbZ.A04;
                                        }
                                    }
                                }
                                c58734TblA02 = c58734TblA02.A0F();
                                if (c58734TblA02 != null) {
                                    TV7 tv7 = c58734TblA02.A0a;
                                    abstractC58722TbZ = tv7 != null ? tv7.A04 : null;
                                }
                            }
                        }
                        long[] jArr2 = c57167ShZ.A00.A02;
                        int length2 = jArr2.length - 2;
                        if (length2 >= 0) {
                            int i3 = 0;
                            while (true) {
                                long j2 = jArr2[i3];
                                if ((((j2 ^ (-1)) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int iA092 = AbstractC56224RyX.A09(i3, length2);
                                    for (int i4 = 0; i4 < iA092; i4++) {
                                        if ((j2 & 255) < 128) {
                                            break;
                                        } else {
                                            j2 >>= 8;
                                        }
                                    }
                                    if (iA092 == 8) {
                                        if (i3 != length2) {
                                            i3++;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    uas = c57167ShZ.A02;
                    c58647TaK = (C58647TaK) uas;
                    if (c58647TaK.A04 != null) {
                        ((C58647TaK) uas).A06.AFl();
                        c57167ShZ.A01.A06();
                        c57167ShZ.A00.A06();
                        c57167ShZ.A04 = false;
                    }
                }
                break;
            default:
                C57197SiU c57197SiU = (C57197SiU) this.receiver;
                synchronized (c57197SiU) {
                    ((C22G) C273418w.A0D(c57197SiU.A05)).A00(c57197SiU.A02, BR0.A03);
                    c57197SiU.A06 = null;
                    break;
                }
        }
        return C0Es.A00;
    }
}

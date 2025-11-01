package p000X;

import androidx.compose.p002ui.unit.Constraints;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes11.dex */
public final class TZQ implements U94, U7P {
    public long A00;
    public long A01;
    public long A02 = System.nanoTime() - AbstractC41546JjO.A00;
    public TDR A03;
    public UAU A04;
    public Constraints A05;
    public Object A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public final int A0C;
    public final TCP A0D;
    public final InterfaceC60163UBt A0E;
    public final Function1 A0F;
    public final /* synthetic */ C57156Sh9 A0G;

    public TZQ(C57156Sh9 c57156Sh9, TCP tcp, InterfaceC60163UBt interfaceC60163UBt, Function1 function1, int i) {
        this.A0G = c57156Sh9;
        this.A0C = i;
        this.A0D = tcp;
        this.A0E = interfaceC60163UBt;
        this.A0F = function1;
    }

    private final void A00() {
        long jNanoTime = System.nanoTime() - AbstractC41546JjO.A00;
        long jA00 = AbstractC41546JjO.A00(jNanoTime, this.A02);
        long j = jA00 >> 1;
        if ((((int) jA00) & 1) != 0) {
            j = j > 9223372036854L ? Long.MAX_VALUE : j < -9223372036854L ? Long.MIN_VALUE : j * 1000000;
        }
        this.A01 = j;
        long j2 = this.A00 - j;
        this.A00 = j2;
        this.A02 = jNanoTime;
        AbstractC57431SnA.A00("compose:lazy:prefetch:available_time_nanos", j2);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x017d A[Catch: all -> 0x02f9, TryCatch #3 {all -> 0x02f9, blocks: (B:62:0x0146, B:64:0x014e, B:66:0x0156, B:69:0x0160, B:71:0x016a, B:72:0x016c, B:87:0x01a5, B:73:0x016e, B:74:0x0175, B:76:0x017d, B:78:0x0187, B:80:0x018b, B:82:0x0190, B:83:0x0192, B:86:0x019e, B:88:0x01b8), top: B:178:0x0146 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A01(U7Q u7q) throws Throwable {
        int i;
        String str;
        List list;
        int i2;
        TZQ tzq;
        List list2;
        int i3 = this.A0C;
        long j = i3;
        AbstractC57431SnA.A00("compose:lazy:prefetch:execute:item", j);
        C57156Sh9 c57156Sh9 = this.A0G;
        UA5 ua5 = (UA5) c57156Sh9.A00.A02.invoke();
        if (!this.A08) {
            int i4 = ((TZF) ua5).A01.A00.A00;
            if (i3 < 0 || i3 >= i4) {
                UAU uau = this.A04;
                if (uau != null) {
                    uau.dispose();
                }
                this.A04 = null;
                this.A03 = null;
            } else {
                Object objAv0 = ua5.Av0(i3);
                Object obj = this.A06;
                if (obj == null || C24750yX.areEqual(objAv0, obj)) {
                    Object objAgP = ua5.AgP(i3);
                    TCP tcp = this.A0D;
                    TCO tco = tcp.A00;
                    if (tcp.A01 != objAgP || tco == null) {
                        C42121sv c42121sv = tcp.A02;
                        Object objA04 = c42121sv.A04(objAgP);
                        if (objA04 == null) {
                            objA04 = new TCO();
                            c42121sv.A0E(objAgP, objA04);
                        }
                        tco = (TCO) objA04;
                        tcp.A01 = objAgP;
                        tcp.A00 = tco;
                    }
                    long jAAh = u7q.AAh();
                    this.A00 = jAAh;
                    this.A02 = System.nanoTime() - AbstractC41546JjO.A00;
                    this.A01 = 0L;
                    AbstractC57431SnA.A00("compose:lazy:prefetch:available_time_nanos", jAAh);
                    if (!AbstractC50864Ofz.A1X(this.A07 ? 1 : 0)) {
                        long j2 = this.A00;
                        long j3 = tco.A01;
                        if (this.A0A) {
                            j3 = 0;
                        }
                        if (j2 > j3) {
                            C0T6.A01("compose:lazy:prefetch:compose", -818524372);
                            try {
                                if (this.A04 != null) {
                                    throw AnonymousClass001.A0L("Request was already composed!");
                                }
                                Function2 function2A01 = c57156Sh9.A00.A01(objAv0, objAgP, i3);
                                this.A06 = objAv0;
                                C58602TZa c58602TZa = c57156Sh9.A02.A00;
                                if (c58602TZa == null) {
                                    throw AnonymousClass001.A0L(AbstractC36434HSp.A00(87));
                                }
                                this.A04 = c58602TZa.A05(objAv0, function2A01);
                                this.A07 = true;
                                C0T6.A00(142788816);
                                A00();
                                long j4 = this.A01;
                                long j5 = tco.A01;
                                if (j5 != 0) {
                                    j4 = (j4 / 4) + ((j5 / 4) * 3);
                                }
                                tco.A01 = j4;
                            } catch (Throwable th) {
                                th = th;
                                i = 711388946;
                                C0T6.A00(i);
                                throw th;
                            }
                        }
                        if (this.A07) {
                        }
                        return true;
                    }
                    if (!this.A0B) {
                        if (this.A00 > 0) {
                            C0T6.A01("compose:lazy:prefetch:resolve-nested", 1009441364);
                            try {
                                UAU uau2 = this.A04;
                                if (uau2 == null) {
                                    throw AnonymousClass001.A0L("Should precompose before resolving nested prefetch states");
                                }
                                C03G c03g = new C03G();
                                uau2.DFu(C59831TyN.A00(c03g, 21));
                                List list3 = (List) c03g.element;
                                this.A03 = list3 != null ? new TDR(this, list3) : null;
                                this.A0B = true;
                                C0T6.A00(869495277);
                            } catch (Throwable th2) {
                                th = th2;
                                i = 1169066411;
                                C0T6.A00(i);
                                throw th;
                            }
                        }
                        return true;
                    }
                    TDR tdr = this.A03;
                    if (tdr != null) {
                        int i5 = tco.A00;
                        boolean z = this.A0A;
                        int i6 = tdr.A01;
                        List list4 = tdr.A03;
                        if (i6 < list4.size()) {
                            if (tdr.A05.A08) {
                                throw AnonymousClass001.A0P("Should not execute nested prefetch on canceled request");
                            }
                            C0T6.A01("compose:lazy:prefetch:update_nested_prefetch_count", 160371783);
                            try {
                                int size = list4.size();
                                for (int i7 = 0; i7 < size; i7++) {
                                    ((TDQ) list4.get(i7)).A02 = i5;
                                }
                                C0T6.A00(-682354259);
                                C0T6.A01("compose:lazy:prefetch:nested", 1651817673);
                                while (tdr.A01 < list4.size()) {
                                    try {
                                        List[] listArr = tdr.A04;
                                        int i8 = tdr.A01;
                                        if (listArr[i8] != null) {
                                            list = listArr[tdr.A01];
                                            C24750yX.A0F(list);
                                            while (tdr.A00 < list.size()) {
                                                U7P u7p = (U7P) list.get(tdr.A00);
                                                if (z && (u7p instanceof TZQ) && (tzq = (TZQ) u7p) != null) {
                                                    tzq.A0A = true;
                                                }
                                                tdr.A02 = true;
                                                if (u7p.ASZ(u7q)) {
                                                    i2 = 1149616221;
                                                } else {
                                                    tdr.A00++;
                                                }
                                            }
                                            tdr.A00 = 0;
                                            tdr.A01++;
                                        } else if (u7q.AAh() <= 0) {
                                            i2 = 312593606;
                                        } else {
                                            TDQ tdq = (TDQ) list4.get(i8);
                                            Function1 function1 = tdq.A04;
                                            if (function1 == null) {
                                                list2 = C17700kr.A00;
                                            } else {
                                                TZS tzs = new TZS(tdq, tdq.A02);
                                                function1.invoke(tzs);
                                                list2 = tzs.A01;
                                                tdq.A01 = list2.size();
                                            }
                                            listArr[i8] = list2;
                                            list = listArr[tdr.A01];
                                            C24750yX.A0F(list);
                                            while (tdr.A00 < list.size()) {
                                            }
                                            tdr.A00 = 0;
                                            tdr.A01++;
                                        }
                                        C0T6.A00(i2);
                                        return true;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        i = -1057103253;
                                        C0T6.A00(i);
                                        throw th;
                                    }
                                }
                                C0T6.A00(1793190300);
                            } catch (Throwable th4) {
                                th = th4;
                                i = 2015475315;
                            }
                        }
                    }
                    TDR tdr2 = this.A03;
                    if (tdr2 != null && tdr2.A02) {
                        A00();
                        AbstractC57431SnA.A00("compose:lazy:prefetch:execute:item", j);
                        TDR tdr3 = this.A03;
                        if (tdr3 != null) {
                            tdr3.A02 = false;
                        }
                    }
                    Constraints constraints = this.A05;
                    if (!this.A09 && constraints != null) {
                        long j6 = this.A00;
                        long j7 = tco.A02;
                        if (this.A0A) {
                            j7 = 0;
                        }
                        if (j6 > j7) {
                            C0T6.A01("compose:lazy:prefetch:measure", 119755413);
                            try {
                                long j8 = constraints.A00;
                                if (this.A08) {
                                    str = "Callers should check whether the request is still valid before calling performMeasure()";
                                } else if (this.A09) {
                                    str = "Request was already measured!";
                                } else {
                                    this.A09 = true;
                                    UAU uau3 = this.A04;
                                    if (uau3 == null) {
                                        throw AnonymousClass001.A0L("performComposition() must be called before performMeasure()");
                                    }
                                    int iB5m = uau3.B5m();
                                    for (int i9 = 0; i9 < iB5m; i9++) {
                                        uau3.CiP(i9, j8);
                                    }
                                    C0T6.A00(601074524);
                                    A00();
                                    long j9 = this.A01;
                                    long j10 = tco.A02;
                                    if (j10 != 0) {
                                        j9 = (j9 / 4) + ((j10 / 4) * 3);
                                    }
                                    tco.A02 = j9;
                                    Function1 function12 = this.A0F;
                                    if (function12 != null) {
                                        function12.invoke(this);
                                    }
                                }
                                throw AnonymousClass001.A0L(str);
                            } catch (Throwable th5) {
                                th = th5;
                                i = 632368825;
                                C0T6.A00(i);
                                throw th;
                            }
                        }
                        return true;
                    }
                    TDR tdr4 = this.A03;
                    if (this.A09 && this.A0B && tdr4 != null) {
                        List list5 = tdr4.A03;
                        int size2 = list5.size();
                        int iMin = Integer.MAX_VALUE;
                        for (int i10 = 0; i10 < size2; i10++) {
                            iMin = Math.min(iMin, ((TDQ) list5.get(i10)).A00);
                        }
                        int i11 = iMin != Integer.MAX_VALUE ? iMin : 0;
                        int i12 = i11;
                        int i13 = tco.A00;
                        if (i13 != -1) {
                            i11 = ((i13 * 3) + i11) / 4;
                        }
                        tco.A00 = i11;
                        List list6 = tdr4.A03;
                        int size3 = list6.size();
                        int iMin2 = Integer.MAX_VALUE;
                        for (int i14 = 0; i14 < size3; i14++) {
                            iMin2 = Math.min(iMin2, ((TDQ) list6.get(i14)).A01);
                        }
                        if ((iMin2 != Integer.MAX_VALUE ? iMin2 : 0) < i12) {
                            tco.A02 = 0L;
                            return false;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // p000X.U7P
    public boolean ASZ(U7Q u7q) throws Throwable {
        boolean zA01;
        if (!this.A0G.A03) {
            return false;
        }
        if (this.A0A) {
            C0T6.A01("compose:lazy:prefetch:execute:urgent", -1980615759);
            try {
                zA01 = A01(u7q);
                C0T6.A00(2113741757);
            } catch (Throwable th) {
                C0T6.A00(519196480);
                throw th;
            }
        } else {
            zA01 = A01(u7q);
        }
        AbstractC57431SnA.A00("compose:lazy:prefetch:execute:item", -1L);
        return zA01;
    }

    @Override // p000X.U94
    public void BiD() {
        this.A0A = true;
    }

    @Override // p000X.U94
    public void cancel() {
        if (this.A08) {
            return;
        }
        this.A08 = true;
        UAU uau = this.A04;
        if (uau != null) {
            uau.dispose();
        }
        this.A04 = null;
        this.A03 = null;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("HandleAndRequestImpl { index = ");
        sbA0k.append(this.A0C);
        sbA0k.append(", constraints = ");
        sbA0k.append(this.A05);
        sbA0k.append(", isComposed = ");
        sbA0k.append(AbstractC50864Ofz.A1X(this.A07 ? 1 : 0));
        sbA0k.append(", isMeasured = ");
        sbA0k.append(this.A09);
        sbA0k.append(", isCanceled = ");
        sbA0k.append(this.A08);
        return AnonymousClass001.A0e(" }", sbA0k);
    }
}

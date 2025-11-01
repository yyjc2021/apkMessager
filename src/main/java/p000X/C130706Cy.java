package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Collections;
import java.util.List;

/* renamed from: X.6Cy */
/* loaded from: classes4.dex */
public final class C130706Cy {
    public final C273418w A00 = C273318u.A00(66180);
    public final C130716Cz A01 = new C130716Cz();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x015d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01a1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x027c A[PHI: r1 r3
      0x027c: PHI (r1v21 int) = (r1v14 int), (r1v25 int) binds: [B:163:0x0205, B:182:0x0263] A[DONT_GENERATE, DONT_INLINE]
      0x027c: PHI (r3v6 X.1dx) = (r3v2 X.1dx), (r3v8 X.1dx) binds: [B:163:0x0205, B:182:0x0263] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Capabilities A00(InterfaceC162797jO interfaceC162797jO, List list) {
        boolean z;
        boolean z2;
        boolean zA00;
        boolean zBooleanValue;
        C34441dx c34441dxA00;
        boolean zA01;
        InterfaceC90164Io interfaceC90164IoA08;
        int i;
        C24750yX.A0G(interfaceC162797jO, 1);
        C1DG c1dg = Capabilities.A01;
        ECS ecs = (ECS) interfaceC162797jO;
        Capabilities capabilitiesA03 = c1dg.A03(new long[]{ecs.mResultSet.getLong(0, 15), ecs.mResultSet.getLong(0, 16), ecs.mResultSet.getLong(0, 96), ecs.mResultSet.getLong(0, 112), ecs.mResultSet.getLong(0, 113)});
        C130716Cz c130716Cz = this.A01;
        ecs.mResultSet.getLong(0, 15);
        ecs.mResultSet.getLong(0, 16);
        ecs.mResultSet.getLong(0, 96);
        ecs.mResultSet.getLong(0, 112);
        ecs.mResultSet.getLong(0, 113);
        C24750yX.A0G(capabilitiesA03, 6);
        capabilitiesA03.equals(c130716Cz.A00.getAndSet(capabilitiesA03));
        C6D1 c6d1 = (C6D1) this.A00.A00.get();
        int integer = ecs.mResultSet.getInteger(0, 1);
        if (16 != integer) {
            z = 15 == integer;
        }
        if (z) {
            c6d1.A01.A00.get();
            if (list.size() != 1) {
                z2 = true;
                zA00 = C6D1.A00(capabilitiesA03, list);
                Boolean nullableBoolean = ecs.mResultSet.getNullableBoolean(0, 79);
                zBooleanValue = nullableBoolean != null ? nullableBoolean.booleanValue() : true;
                List listSingletonList = Collections.singletonList(C1DG.A01(AbstractC84663wf.A02, capabilitiesA03));
                C24750yX.A0C(listSingletonList);
                c34441dxA00 = C1DG.A00(listSingletonList);
                c34441dxA00.A02(capabilitiesA03);
                c6d1.A00.A00.get();
                if (integer != 15) {
                    if (integer == 16) {
                        zA01 = C2W8.A00();
                    }
                    c34441dxA00.A01(25);
                    c34441dxA00.A01(24);
                    if (zA00) {
                        c34441dxA00.A01(76);
                    } else if (zBooleanValue && z2) {
                        long j = ecs.mResultSet.getLong(0, 43);
                        if (j == 1 || j == 8 || j == 16) {
                            c34441dxA00.A01(42);
                        }
                        interfaceC90164IoA08 = C1CO.A08();
                        if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36315602050754444L)) {
                            c34441dxA00.A01(45);
                            c34441dxA00.A01(46);
                        }
                        if (((Boolean) new C186648qN(interfaceC90164IoA08, 5).invoke()).booleanValue()) {
                            c34441dxA00.A00(43);
                        } else {
                            c34441dxA00.A01(43);
                        }
                        i = 115;
                        if (((Boolean) new C186648qN(interfaceC90164IoA08, 6).invoke()).booleanValue()) {
                            c34441dxA00.A00(i);
                        } else {
                            c34441dxA00.A01(115);
                        }
                    }
                    c34441dxA00.A01(18);
                    c34441dxA00.A01(122);
                    c34441dxA00.A01(106);
                    c34441dxA00.A01(172);
                    if (zBooleanValue || !z2) {
                    }
                } else {
                    zA01 = C2W8.A01();
                }
                if (!zA01 || !z2 || ((15 == integer && list.size() == 1 && C24750yX.areEqual(((C5W0) AbstractC12100Xa.A0U(list)).A03, AbstractC272018e.A05(66272))) || (C6D1.A00(capabilitiesA03, list) && C18N.A1X(C1CO.A08(), 36324750330779511L)))) {
                    c34441dxA00.A01(25);
                    c34441dxA00.A01(24);
                }
                if (zA00) {
                }
                c34441dxA00.A01(18);
                c34441dxA00.A01(122);
                c34441dxA00.A01(106);
                c34441dxA00.A01(172);
                if (zBooleanValue) {
                }
                c34441dxA00.A01(42);
                interfaceC90164IoA08 = C1CO.A08();
                if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36315602050754444L)) {
                }
                if (((Boolean) new C186648qN(interfaceC90164IoA08, 5).invoke()).booleanValue()) {
                }
                i = 115;
                if (((Boolean) new C186648qN(interfaceC90164IoA08, 6).invoke()).booleanValue()) {
                }
            } else {
                if (((C5W0) AbstractC12100Xa.A0U(list)).A00() == C2MA.NOT_BLOCKED) {
                    C5W0 c5w0 = (C5W0) AbstractC12100Xa.A0U(list);
                    C24750yX.A0G(c5w0, 0);
                    C2LD c2ldA01 = c5w0.A01();
                    if (c2ldA01 != C2LD.A0K && c2ldA01 != C2LD.A09) {
                        C5W0 c5w02 = (C5W0) AbstractC12100Xa.A0U(list);
                        C24750yX.A0G(c5w02, 0);
                        Capabilities capabilities = c5w02.A04;
                        if (capabilities == null || !capabilities.A00(1)) {
                        }
                        zA00 = C6D1.A00(capabilitiesA03, list);
                        Boolean nullableBoolean2 = ecs.mResultSet.getNullableBoolean(0, 79);
                        if (nullableBoolean2 != null) {
                        }
                        List listSingletonList2 = Collections.singletonList(C1DG.A01(AbstractC84663wf.A02, capabilitiesA03));
                        C24750yX.A0C(listSingletonList2);
                        c34441dxA00 = C1DG.A00(listSingletonList2);
                        c34441dxA00.A02(capabilitiesA03);
                        c6d1.A00.A00.get();
                        if (integer != 15) {
                        }
                        if (!zA01) {
                            c34441dxA00.A01(25);
                            c34441dxA00.A01(24);
                            if (zA00) {
                            }
                            c34441dxA00.A01(18);
                            c34441dxA00.A01(122);
                            c34441dxA00.A01(106);
                            c34441dxA00.A01(172);
                            if (zBooleanValue) {
                            }
                            c34441dxA00.A01(42);
                            interfaceC90164IoA08 = C1CO.A08();
                            if (!((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36315602050754444L)) {
                            }
                            if (((Boolean) new C186648qN(interfaceC90164IoA08, 5).invoke()).booleanValue()) {
                            }
                            i = 115;
                            if (((Boolean) new C186648qN(interfaceC90164IoA08, 6).invoke()).booleanValue()) {
                            }
                        }
                    }
                }
                z2 = false;
                zA00 = C6D1.A00(capabilitiesA03, list);
                Boolean nullableBoolean22 = ecs.mResultSet.getNullableBoolean(0, 79);
                if (nullableBoolean22 != null) {
                }
                List listSingletonList22 = Collections.singletonList(C1DG.A01(AbstractC84663wf.A02, capabilitiesA03));
                C24750yX.A0C(listSingletonList22);
                c34441dxA00 = C1DG.A00(listSingletonList22);
                c34441dxA00.A02(capabilitiesA03);
                c6d1.A00.A00.get();
                if (integer != 15) {
                }
                if (!zA01) {
                }
            }
        } else if (!C24750yX.areEqual(ecs.mResultSet.getNullableBoolean(0, 79), true) || (C6D1.A00(capabilitiesA03, list) && C18N.A1X(C1CO.A08(), 36324750330779511L))) {
            c34441dxA00 = C1DG.A00(C24750yX.A07(capabilitiesA03));
            c34441dxA00.A02(capabilitiesA03);
            c34441dxA00.A01(25);
            c34441dxA00.A01(24);
        } else {
            if (list.size() != 1 || ((integer != 1 && integer != 13 && integer != 15) || ((((C5W0) AbstractC12100Xa.A0U(list)).A01() != C2LD.A06 && ((C5W0) AbstractC12100Xa.A0U(list)).A01() != C2LD.A07) || !C18N.A1V(C1DO.A0A, C1CO.A03(), 72340980275419374L)))) {
                return capabilitiesA03;
            }
            i = 219;
            c34441dxA00 = C1DG.A00(C24750yX.A07(C1DG.A01(capabilitiesA03, c1dg.A02(219))));
            c34441dxA00.A02(capabilitiesA03);
            c34441dxA00.A00(i);
        }
        return new Capabilities(c34441dxA00.A00);
    }
}

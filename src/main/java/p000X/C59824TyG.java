package p000X;

import androidx.compose.foundation.gestures.DragGestureNode;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.TyG, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59824TyG implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3437$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C59824TyG(int i, Object obj, Object obj2, Object obj3) {
        this.f3437$t = i;
        this.A00 = obj3;
        this.A01 = obj2;
        this.A02 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i;
        int i2;
        C58741Tbs c58741Tbs;
        int i3;
        int i4;
        switch (this.f3437$t) {
            case 0:
                C58423TEr c58423TEr = (C58423TEr) this.A00;
                Object obj2 = (InterfaceC60172UCc) this.A01;
                DragGestureNode dragGestureNode = (DragGestureNode) this.A02;
                AbstractC57403Smh.A00((C57329SlT) obj, c58423TEr, 0L);
                float fAyB = TVU.A02((AbstractC58722TbZ) obj2).A0G.AyB();
                long jA0Q = AbstractC56226RyZ.A0Q(fAyB, fAyB);
                float fA01 = AbstractC36439HSu.A01(jA0Q);
                if (fA01 > 0.0f) {
                    float fA03 = AbstractC56224RyX.A03(jA0Q);
                    if (fA03 > 0.0f) {
                        long jA0Q2 = AbstractC56226RyZ.A0Q(c58423TEr.A01.A00(fA01), c58423TEr.A02.A00(fA03));
                        c58423TEr.A00();
                        InterfaceC43091uq interfaceC43091uq = dragGestureNode.A05;
                        if (interfaceC43091uq != null) {
                            Function3 function3 = T8R.A00;
                            float fA012 = AbstractC36439HSu.A01(jA0Q2);
                            if (Float.isNaN(fA012)) {
                                fA012 = 0.0f;
                            }
                            float fA032 = AbstractC56224RyX.A03(jA0Q2);
                            long jA0Q3 = AbstractC56226RyZ.A0Q(fA012, Float.isNaN(fA032) ? 0.0f : fA032);
                            S48 s48 = new S48();
                            s48.A00 = jA0Q3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            interfaceC43091uq.DGA(s48);
                            break;
                        }
                    }
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("maximumVelocity should be a positive value. You specified=");
                StringBuilder sbA10 = AbstractC56225RyY.A10();
                sbA10.append(AbstractC36440HSv.A00(jA0Q));
                AnonymousClass001.A1G(sbA10);
                sbA10.append(AbstractC56224RyX.A03(jA0Q));
                AbstractC58463THh.A01(AnonymousClass001.A0b(AnonymousClass001.A0e(") px/sec", sbA10), sbA0k));
                throw C0RU.createAndThrow();
            case 1:
                TSL tsl = (TSL) this.A01;
                Sep sep = (Sep) this.A02;
                C57121Seq c57121Seq = (C57121Seq) obj;
                TFq tFqA00 = ((AbstractC58737Tbo) tsl.A02).A00();
                C58741Tbs c58741TbsA00 = null;
                C58741Tbs c58741Tbs2 = tFqA00 != null ? tFqA00.A03 : null;
                C58741Tbs c58741TbsA002 = ((sep.A01.Atu() & 1) == 0 || tFqA00 == null) ? null : tFqA00.A00;
                if (c58741Tbs2 != null) {
                    c58741TbsA002 = c58741Tbs2.A00(c58741TbsA002);
                }
                C58741Tbs c58741TbsA003 = ((sep.A01.Atu() & 2) == 0 || tFqA00 == null) ? null : tFqA00.A01;
                if (c58741TbsA002 != null) {
                    c58741TbsA003 = c58741TbsA002.A00(c58741TbsA003);
                }
                if ((sep.A01.Atu() & 4) != 0 && tFqA00 != null) {
                    c58741TbsA00 = tFqA00.A02;
                }
                if (c58741TbsA003 != null) {
                    c58741TbsA00 = c58741TbsA003.A00(c58741TbsA00);
                }
                C0BN c0bn = new C0BN();
                C59557TsM c59557TsM = c57121Seq.A00;
                C59556TsL c59556TsL = new C59556TsL(16);
                C59556TsL.A00(c59556TsL, c59557TsM);
                List list = c59556TsL.A01;
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    TSL tslA00 = ((C58456TGx) list.get(i5)).A00(Integer.MIN_VALUE);
                    if (c0bn.element && (tslA00.A02 instanceof C58741Tbs) && (i = tslA00.A01) == tsl.A01 && (i2 = tslA00.A00) == tsl.A00) {
                        if (c58741TbsA00 == null) {
                            long j = TVs.A05;
                            long j2 = C58567TSv.A01;
                            c58741Tbs = new C58741Tbs(null, null, null, null, null, null, null, null, null, C58555TNz.A00(j), null, null, j2, j2, j);
                        } else {
                            c58741Tbs = c58741TbsA00;
                        }
                        tslA00 = new TSL(c58741Tbs, "", i, i2);
                    }
                    c0bn.element = tsl.equals(tslA00);
                    list.set(i5, new C58456TGx(tslA00.A02, tslA00.A03, tslA00.A01, tslA00.A00));
                }
                c57121Seq.A01 = c59556TsL.A02();
                break;
            case 2:
                C57122Ser c57122Ser = (C57122Ser) this.A00;
                c57122Ser.A00 = null;
                c57122Ser.A01 = null;
                C59904Tzd c59904Tzd = ((C58609TZi) this.A02).A03;
                int i6 = ((C0CN) this.A01).element;
                do {
                    i3 = c59904Tzd.get();
                    i4 = i3;
                    if (((i3 >>> 27) & 15) == i6) {
                        i4 = i3 - 1;
                    }
                } while (!c59904Tzd.compareAndSet(i3, i4));
            default:
                C58626TZz c58626TZz = (C58626TZz) this.A00;
                Object obj3 = this.A01;
                C58631Ta4 c58631Ta4 = (C58631Ta4) this.A02;
                C42121sv c42121sv = c58626TZz.A01;
                if (!c42121sv.A05(obj3)) {
                    c58626TZz.A02.remove(obj3);
                    c42121sv.A0E(obj3, c58631Ta4);
                    return new C58607TZf(c58626TZz, c58631Ta4, obj3);
                }
                StringBuilder sbA0k2 = AnonymousClass001.A0k();
                sbA0k2.append("Key ");
                sbA0k2.append(obj3);
                throw AnonymousClass001.A0M(" was used multiple times ", sbA0k2);
        }
        return C0Es.A00;
    }
}

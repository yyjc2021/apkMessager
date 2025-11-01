package p000X;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.runtime.MutableState;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.SmR, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57387SmR {
    /* JADX WARN: Removed duplicated region for block: B:140:? A[LOOP:2: B:15:0x002a->B:140:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0059 A[PHI: r4
      0x0059: PHI (r4v9 X.TxW) = (r4v8 X.TxW), (r4v8 X.TxW), (r4v11 X.TxW) binds: [B:18:0x0031, B:20:0x0035, B:32:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(C56410S5e c56410S5e, Function1 function1, int i) {
        AbstractC58722TbZ abstractC58722TbZA00;
        int i2;
        String str;
        int i3;
        String str2;
        TV7 tv7;
        AbstractC58722TbZ abstractC58722TbZ = ((AbstractC58722TbZ) c56410S5e).A03;
        if (!abstractC58722TbZ.A09) {
            AbstractC58463THh.A01("visitAncestors called on an unattached node");
            throw C0RU.createAndThrow();
        }
        AbstractC58722TbZ abstractC58722TbZ2 = abstractC58722TbZ.A04;
        C58734Tbl c58734TblA02 = TVU.A02(c56410S5e);
        loop0: while (true) {
            if (c58734TblA02 == null) {
                abstractC58722TbZA00 = null;
                break;
            }
            if (TV7.A00(c58734TblA02, 1024) != 0) {
                while (abstractC58722TbZ2 != null) {
                    if ((abstractC58722TbZ2.A01 & 1024) != 0) {
                        abstractC58722TbZA00 = abstractC58722TbZ2;
                        C59779TxW c59779TxWA0V = null;
                        while (!(abstractC58722TbZA00 instanceof C56410S5e)) {
                            if ((abstractC58722TbZA00.A01 & 1024) != 0 && (abstractC58722TbZA00 instanceof AbstractC56408S5c)) {
                                int i4 = 0;
                                for (AbstractC58722TbZ abstractC58722TbZ3 = ((AbstractC56408S5c) abstractC58722TbZA00).A00; abstractC58722TbZ3 != null; abstractC58722TbZ3 = abstractC58722TbZ3.A02) {
                                    if ((abstractC58722TbZ3.A01 & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            abstractC58722TbZA00 = abstractC58722TbZ3;
                                        } else {
                                            c59779TxWA0V = AbstractC56226RyZ.A0V(c59779TxWA0V);
                                            abstractC58722TbZA00 = AbstractC56225RyY.A0W(c59779TxWA0V, abstractC58722TbZA00);
                                            c59779TxWA0V.A0E(abstractC58722TbZ3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                                if (abstractC58722TbZA00 == null) {
                                    break;
                                }
                            } else {
                                abstractC58722TbZA00 = TVU.A00(c59779TxWA0V);
                                if (abstractC58722TbZA00 == null) {
                                }
                            }
                        }
                        break loop0;
                    }
                    abstractC58722TbZ2 = abstractC58722TbZ2.A04;
                }
            }
            c58734TblA02 = c58734TblA02.A0F();
            abstractC58722TbZ2 = (c58734TblA02 == null || (tv7 = c58734TblA02.A0a) == null) ? null : tv7.A04;
        }
        C56410S5e c56410S5e2 = (C56410S5e) abstractC58722TbZA00;
        if (c56410S5e2 != null) {
            C57099Sdq c57099Sdq = AbstractC57766Suo.A00;
            if (!C24750yX.areEqual(AbstractC57404Smi.A00(c56410S5e2, c57099Sdq), AbstractC57404Smi.A00(c56410S5e, c57099Sdq))) {
                U69 u69 = (U69) AbstractC57404Smi.A00(c56410S5e, AbstractC57766Suo.A00);
                if (u69 != null) {
                    if (i == 5) {
                        i2 = 5;
                    } else if (i == 6) {
                        i2 = 6;
                    } else if (i == 3) {
                        i2 = 3;
                    } else if (i == 4) {
                        i2 = 4;
                    } else if (i == 1) {
                        i2 = 2;
                    } else {
                        if (i != 2) {
                            throw AnonymousClass001.A0P("Unsupported direction for beyond bounds layout");
                        }
                        i2 = 1;
                    }
                    C56427S5z c56427S5z = (C56427S5z) u69;
                    if (MutableState.A00(((TZJ) c56427S5z.A02).A01).A05 <= 0 || !(!MutableState.A00(((TZJ) c56427S5z.A02).A01).A0D.isEmpty()) || !c56427S5z.A09) {
                        return function1.invoke(C56427S5z.A04);
                    }
                    boolean zA01 = C56427S5z.A01(c56427S5z, i2);
                    TZJ tzj = (TZJ) c56427S5z.A02;
                    int iMin = zA01 ? Math.min(MutableState.A00(tzj.A01).A05 - 1, ((TZO) ((InterfaceC60053U5n) AbstractC12100Xa.A0W(MutableState.A00(tzj.A01).A0D))).A01 + tzj.A00) : Math.max(0, tzj.A01.A09.A03.Atu() - tzj.A00);
                    C03G c03g = new C03G();
                    C58319T9l c58319T9l = c56427S5z.A01;
                    C57311Skz c57311Skz = new C57311Skz();
                    c57311Skz.A01 = iMin;
                    c57311Skz.A00 = iMin;
                    if (iMin < 0) {
                        str = "negative start index";
                    } else {
                        if (iMin >= iMin) {
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c58319T9l.A00.A0E(c57311Skz);
                            c03g.element = c57311Skz;
                            LazyListState lazyListState = ((TZJ) c56427S5z.A02).A01;
                            if (MutableState.A00(lazyListState).A0D.isEmpty()) {
                                i3 = 0;
                            } else {
                                MutableState mutableState = lazyListState.A0I;
                                C58709TbL c58709TbL = (C58709TbL) ((InterfaceC60054U5o) mutableState.getValue());
                                EnumC56735STs enumC56735STs = c58709TbL.A09;
                                EnumC56735STs enumC56735STs2 = EnumC56735STs.A03;
                                InterfaceC60141UAh interfaceC60141UAh = c58709TbL.A0B;
                                long height = (interfaceC60141UAh.getHeight() & KeyPairVersion.UINT32MAX) | (interfaceC60141UAh.getWidth() << 32);
                                int i5 = (int) (enumC56735STs == enumC56735STs2 ? height & KeyPairVersion.UINT32MAX : height >> 32);
                                C58709TbL c58709TbL2 = (C58709TbL) ((InterfaceC60054U5o) mutableState.getValue());
                                List list = c58709TbL2.A0D;
                                int size = list.size();
                                int i6 = 0;
                                for (int i7 = 0; i7 < size; i7++) {
                                    i6 += ((TZO) ((InterfaceC60053U5n) list.get(i7))).A05;
                                }
                                int size2 = (i6 / list.size()) + c58709TbL2.A04;
                                if (size2 == 0 || (i3 = i5 / size2) < 1) {
                                    i3 = 1;
                                }
                            }
                            int i8 = i3 * 2;
                            int i9 = MutableState.A00(((TZJ) c56427S5z.A02).A01).A05;
                            if (i8 > i9) {
                                i8 = i9;
                            }
                            Object objInvoke = null;
                            int i10 = 0;
                            while (C56427S5z.A00((C57311Skz) c03g.element, c56427S5z, i2) && i10 < i8) {
                                C57311Skz c57311Skz2 = (C57311Skz) c03g.element;
                                int i11 = c57311Skz2.A01;
                                int i12 = c57311Skz2.A00;
                                if (C56427S5z.A01(c56427S5z, i2)) {
                                    i12++;
                                } else {
                                    i11--;
                                }
                                C58319T9l c58319T9l2 = c56427S5z.A01;
                                C57311Skz c57311Skz3 = new C57311Skz();
                                c57311Skz3.A01 = i11;
                                c57311Skz3.A00 = i12;
                                if (i11 < 0) {
                                    str2 = "negative start index";
                                } else if (i12 >= i11) {
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c58319T9l2.A00.A0E(c57311Skz3);
                                    c56427S5z.A01.A00.A0G(c03g.element);
                                    c03g.element = c57311Skz3;
                                    i10++;
                                    TVU.A02(c56427S5z).AVO();
                                    objInvoke = function1.invoke(new C58682Tau(c56427S5z, c03g, i2));
                                    if (objInvoke != null) {
                                        break;
                                    }
                                } else {
                                    str2 = "end index greater than start";
                                }
                                throw AnonymousClass001.A0L(str2);
                            }
                            c56427S5z.A01.A00.A0G(c03g.element);
                            TVU.A02(c56427S5z).AVO();
                            return objInvoke;
                        }
                        str = "end index greater than start";
                    }
                    throw AnonymousClass001.A0L(str);
                }
            }
        }
        return null;
    }
}

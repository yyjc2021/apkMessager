package p000X;

import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p002ui.unit.Constraints;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.snapshots.Snapshot;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.TyW */
/* loaded from: classes11.dex */
public final class C59840TyW implements C0RO, Function2 {

    /* renamed from: $t */
    public final int f3453$t;
    public final Object A00;
    public final Object A01;

    public C59840TyW(Object obj, Object obj2, int i) {
        this.f3453$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    public static final int A00(UA5 ua5, Object obj, int i) {
        int iAss;
        if (obj != null) {
            TZF tzf = (TZF) ua5;
            int i2 = tzf.A01.A00.A00;
            if (i2 != 0 && ((i >= i2 || !obj.equals(ua5.Av0(i))) && (iAss = tzf.A03.Ass(obj)) != -1)) {
                return iAss;
            }
        }
        return i;
    }

    public static void A01(S4G s4g, AbstractCollection abstractCollection, int i) {
        abstractCollection.add(S4G.A00(s4g, i, s4g.A00));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1001:0x07dd A[LOOP:23: B:993:0x07bd->B:1001:0x07dd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:1006:0x07fa  */
    /* JADX WARN: Removed duplicated region for block: B:1009:0x0804  */
    /* JADX WARN: Removed duplicated region for block: B:1025:0x0836  */
    /* JADX WARN: Removed duplicated region for block: B:1026:0x0838  */
    /* JADX WARN: Removed duplicated region for block: B:1028:0x083c  */
    /* JADX WARN: Removed duplicated region for block: B:1079:0x0930  */
    /* JADX WARN: Removed duplicated region for block: B:1082:0x0935  */
    /* JADX WARN: Removed duplicated region for block: B:1085:0x0943 A[PHI: r7
      0x0943: PHI (r7v20 java.lang.Integer) = (r7v14 java.lang.Integer), (r7v21 java.lang.Integer) binds: [B:1122:0x0a03, B:1084:0x093d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1087:0x094b A[PHI: r0 r7
      0x094b: PHI (r0v153 X.TZO) = (r0v142 X.TZO), (r0v156 X.TZO) binds: [B:1119:0x09fe, B:1086:0x0949] A[DONT_GENERATE, DONT_INLINE]
      0x094b: PHI (r7v19 java.lang.Integer) = (r7v13 java.lang.Integer), (r7v20 java.lang.Integer) binds: [B:1119:0x09fe, B:1086:0x0949] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1090:0x0957  */
    /* JADX WARN: Removed duplicated region for block: B:1092:0x095d  */
    /* JADX WARN: Removed duplicated region for block: B:1115:0x09ea  */
    /* JADX WARN: Removed duplicated region for block: B:1118:0x09f8 A[PHI: r7
      0x09f8: PHI (r7v13 java.lang.Integer) = (r7v12 java.lang.Integer), (r7v14 java.lang.Integer) binds: [B:1117:0x09f2, B:1122:0x0a03] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:1136:0x0a6c  */
    /* JADX WARN: Removed duplicated region for block: B:1137:0x0a6f  */
    /* JADX WARN: Removed duplicated region for block: B:1175:0x05a1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:1209:0x078c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:631:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:635:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:638:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:640:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:648:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:664:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:669:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:679:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:682:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:684:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:685:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:686:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:689:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:692:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:698:0x025e A[Catch: all -> 0x0a7d, TryCatch #0 {all -> 0x0a7d, blocks: (B:696:0x024c, B:698:0x025e, B:699:0x0266), top: B:1149:0x024c }] */
    /* JADX WARN: Removed duplicated region for block: B:711:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:720:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:722:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:736:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:739:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:749:0x0383 A[LOOP:31: B:749:0x0383->B:751:0x038a, LOOP_START, PHI: r3
      0x0383: PHI (r3v6 int) = (r3v5 int), (r3v7 int) binds: [B:748:0x0381, B:751:0x038a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:813:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:866:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:872:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:875:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:885:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:936:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:939:0x06a8  */
    /* JADX WARN: Removed duplicated region for block: B:942:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:945:0x06b9  */
    /* JADX WARN: Removed duplicated region for block: B:948:0x06c4  */
    /* JADX WARN: Removed duplicated region for block: B:954:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:966:0x0713  */
    /* JADX WARN: Removed duplicated region for block: B:981:0x0776  */
    /* JADX WARN: Removed duplicated region for block: B:987:0x07a3  */
    /* JADX WARN: Removed duplicated region for block: B:995:0x07c2  */
    /* JADX WARN: Removed duplicated region for block: B:998:0x07d0  */
    /* JADX WARN: Type inference failed for: r11v11, types: [X.SlW] */
    /* JADX WARN: Type inference failed for: r11v12, types: [X.SlW] */
    /* JADX WARN: Type inference failed for: r11v28, types: [X.S3r, X.SlW, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r31v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r31v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r31v2, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r43v0, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r43v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r43v5, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v32, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34, types: [java.util.AbstractCollection] */
    /* JADX WARN: Type inference failed for: r6v58 */
    /* JADX WARN: Type inference failed for: r6v59 */
    /* JADX WARN: Type inference failed for: r6v60 */
    /* JADX WARN: Type inference failed for: r6v61 */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v30, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r7v32 */
    /* JADX WARN: Type inference failed for: r7v35, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v46 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:874:0x05ad -> B:870:0x05a1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:877:0x05ba -> B:870:0x05a1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:877:0x05ba -> B:871:0x05a4). Please report as a decompilation issue!!! */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        boolean z;
        EnumC56738STv enumC56738STv;
        TZB tzb;
        float f;
        int i;
        boolean z2;
        String str;
        float fBF2;
        Snapshot snapshotA02;
        Function1 function1A07;
        Snapshot snapshotA03;
        int iAtu;
        int iA00;
        C59765TxH c59765TxH;
        C59779TxW c59779TxW;
        List listA0t;
        int i2;
        C066307b c066307b;
        int size;
        int i3;
        int i4;
        int i5;
        String str2;
        int i6;
        int i7;
        float f2;
        ArrayList arrayListA0t;
        boolean z3;
        int i8;
        boolean z4;
        Object objA0t;
        Integer numValueOf;
        TZO tzo;
        List list;
        C58709TbL c58709TbL;
        int i9;
        U7O u7oA00;
        int i10;
        Object obj3;
        int i11;
        String str3;
        int i12;
        int i13;
        int i14;
        InterfaceC60053U5n interfaceC60053U5n;
        float f3;
        Object obj4;
        TZO tzo2;
        int i15;
        Object obj5;
        int i16;
        InterfaceC10960Sg interfaceC10960Sg;
        C11000Sk c11000Sk;
        boolean zAEi;
        Object objA0G;
        switch (this.f3453$t) {
            case 0:
                interfaceC10960Sg = (InterfaceC10960Sg) obj;
                int iA01 = AnonymousClass001.A01(obj2);
                if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA01, AbstractC93754aD.A1U(iA01 & 3, 2))) {
                    SkQ skQ = (SkQ) this.A00;
                    UA5 ua5 = (UA5) skQ.A02.invoke();
                    TD9 td9 = (TD9) this.A01;
                    int iAss = td9.A00;
                    TZF tzf = (TZF) ua5;
                    if (iAss < tzf.A01.A00.A00) {
                        Object objAv0 = ua5.Av0(iAss);
                        Object obj6 = td9.A03;
                        if (C24750yX.areEqual(objAv0, obj6)) {
                            if (iAss == -1) {
                                interfaceC10960Sg.DCf(-1664505826);
                            }
                            c11000Sk = (C11000Sk) interfaceC10960Sg;
                            C11000Sk.A0p(c11000Sk, false);
                            zAEi = interfaceC10960Sg.AEi(td9);
                            objA0G = C11000Sk.A0G(c11000Sk);
                            if (zAEi) {
                            }
                        } else {
                            obj6 = td9.A03;
                            iAss = tzf.A03.Ass(obj6);
                            if (iAss != -1) {
                                td9.A00 = iAss;
                                if (iAss == -1) {
                                    interfaceC10960Sg.DCf(-1664741271);
                                    AbstractC57363Sm3.A00(ua5, interfaceC10960Sg, skQ.A01, obj6, iAss, 0);
                                }
                                c11000Sk = (C11000Sk) interfaceC10960Sg;
                                C11000Sk.A0p(c11000Sk, false);
                                zAEi = interfaceC10960Sg.AEi(td9);
                                objA0G = C11000Sk.A0G(c11000Sk);
                                if (zAEi || objA0G == C10950Sf.A00) {
                                    objA0G = C59831TyN.A00(td9, 16);
                                    C11000Sk.A0n(c11000Sk, objA0G);
                                }
                                TUE.A01(interfaceC10960Sg, obj6, (Function1) objA0G);
                            }
                            interfaceC10960Sg.DCf(-1664505826);
                            c11000Sk = (C11000Sk) interfaceC10960Sg;
                            C11000Sk.A0p(c11000Sk, false);
                            zAEi = interfaceC10960Sg.AEi(td9);
                            objA0G = C11000Sk.A0G(c11000Sk);
                            if (zAEi) {
                                objA0G = C59831TyN.A00(td9, 16);
                                C11000Sk.A0n(c11000Sk, objA0G);
                                TUE.A01(interfaceC10960Sg, obj6, (Function1) objA0G);
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 1:
                SkQ skQ2 = (SkQ) this.A00;
                InterfaceC60058U5s interfaceC60058U5s = (InterfaceC60058U5s) this.A01;
                C58710TbM c58710TbM = new C58710TbM();
                c58710TbM.A02 = skQ2;
                c58710TbM.A04 = (UCF) obj;
                c58710TbM.A03 = (UA5) skQ2.A02.invoke();
                C56373S3s c56373S3s = AbstractC57733SuH.A00;
                c58710TbM.A01 = new C56373S3s(6);
                c58710TbM.A00 = new C56373S3s(6);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                long j = ((Constraints) obj2).A00;
                TZN tzn = (TZN) interfaceC60058U5s;
                LazyListState lazyListState = tzn.A04;
                lazyListState.A0J.getValue();
                if (!lazyListState.A04) {
                    z = c58710TbM.A04.BZ2();
                }
                boolean z5 = tzn.A0B;
                AbstractC57349Slp.A00(z5 ? EnumC56735STs.A03 : EnumC56735STs.A02, j);
                UBB ubb = tzn.A03;
                UCF ucf = c58710TbM.A04;
                EnumC56738STv enumC56738STvAvp = ucf.Avp();
                if (z5) {
                    tzb = (TZB) ubb;
                    enumC56738STv = EnumC56738STv.A02;
                    if (enumC56738STvAvp != enumC56738STv) {
                        f = tzb.A01;
                    }
                    int iCsv = ucf.Csv(f);
                    UCF ucf2 = c58710TbM.A04;
                    int iCsv2 = ucf2.Csv((z5 || ucf2.Avp() == enumC56738STv) ? tzb.A01 : tzb.A02);
                    int iCsv3 = c58710TbM.A04.Csv(tzb.A03);
                    int iCsv4 = c58710TbM.A04.Csv(tzb.A00);
                    int i17 = iCsv3 + iCsv4;
                    int i18 = iCsv + iCsv2;
                    if (z5) {
                        i = i18;
                        boolean z6 = tzn.A0C;
                        z2 = z6;
                        iCsv4 = iCsv2;
                        if (!z6) {
                            iCsv4 = iCsv;
                        }
                    } else {
                        i = i17;
                        boolean z7 = tzn.A0C;
                        z2 = z7;
                        if (!z7) {
                            iCsv4 = iCsv3;
                        }
                    }
                    int i19 = i - iCsv4;
                    long jA07 = TVn.A07(j, -i18, -i17);
                    InterfaceC60162UBs interfaceC60162UBs = (InterfaceC60162UBs) tzn.A09.invoke();
                    TZF tzf2 = (TZF) interfaceC60162UBs;
                    TBV tbv = tzf2.A00;
                    int iA012 = Constraints.A01(jA07);
                    int iA002 = Constraints.A00(jA07);
                    tbv.A01.D0D(iA012);
                    tbv.A00.D0D(iA002);
                    if (z5) {
                        U92 u92 = tzn.A01;
                        if (u92 == null) {
                            str = "null horizontalAlignment when isVertical == false";
                            throw AnonymousClass001.A0L(str);
                        }
                        fBF2 = u92.BF2();
                        int iCsv5 = c58710TbM.A04.Csv(fBF2);
                        int i20 = tzf2.A01.A00.A00;
                        if (!z5) {
                        }
                        if (z2) {
                            if (z5) {
                            }
                        }
                        S4G s4g = new S4G(interfaceC60162UBs, lazyListState, c58710TbM, tzn.A06, tzn.A07, i20, iCsv5, jA07, (iCsv << 32) | (KeyPairVersion.UINT32MAX & iCsv3), z5, z2);
                        snapshotA02 = TUt.A02();
                        if (snapshotA02 != null) {
                        }
                        snapshotA03 = TUt.A03(snapshotA02);
                        TRp tRp = lazyListState.A09;
                        InterfaceC60167UBx interfaceC60167UBx = tRp.A03;
                        iAtu = interfaceC60167UBx.Atu();
                        iA00 = A00(interfaceC60162UBs, tRp.A00, iAtu);
                        if (iAtu != iA00) {
                        }
                        int iAtu2 = tRp.A04.Atu();
                        TUt.A06(snapshotA02, snapshotA03, function1A07);
                        c59765TxH = lazyListState.A0D;
                        c59779TxW = lazyListState.A0B.A00;
                        if (c59779TxW.A00 == 0) {
                            listA0t = AnonymousClass001.A0t();
                            i2 = c59779TxW.A00;
                            if (i2 == 0) {
                            }
                            size = c59765TxH.size();
                            while (i3 < size) {
                            }
                            i4 = c066307b.A00;
                            i5 = c066307b.A01;
                            if (i4 <= i5) {
                            }
                        }
                        if (c58710TbM.A04.BZ2()) {
                        }
                        U93 u93 = tzn.A02;
                        U92 u922 = tzn.A01;
                        TS9 ts9 = lazyListState.A0C;
                        int i21 = tzn.A00;
                        boolean zBZ2 = c58710TbM.A04.BZ2();
                        C58709TbL c58709TbL2 = lazyListState.A01;
                        C4D0 c4d0 = tzn.A0A;
                        MutableState mutableState = lazyListState.A0K;
                        UBC ubc = tzn.A05;
                        if (iCsv4 >= 0) {
                        }
                        throw AnonymousClass001.A0L(str2);
                    }
                    U93 u932 = tzn.A02;
                    if (u932 == null) {
                        str = "null verticalArrangement when isVertical == true";
                        throw AnonymousClass001.A0L(str);
                    }
                    fBF2 = u932.BF2();
                    int iCsv52 = c58710TbM.A04.Csv(fBF2);
                    int i202 = tzf2.A01.A00.A00;
                    int iA003 = !z5 ? Constraints.A00(j) - i17 : Constraints.A01(j) - i18;
                    if (z2 && iA003 <= 0) {
                        if (z5) {
                            iCsv += iA003;
                        } else {
                            iCsv3 += iA003;
                        }
                    }
                    S4G s4g2 = new S4G(interfaceC60162UBs, lazyListState, c58710TbM, tzn.A06, tzn.A07, i202, iCsv52, jA07, (iCsv << 32) | (KeyPairVersion.UINT32MAX & iCsv3), z5, z2);
                    snapshotA02 = TUt.A02();
                    function1A07 = snapshotA02 != null ? snapshotA02.A07() : null;
                    snapshotA03 = TUt.A03(snapshotA02);
                    try {
                        TRp tRp2 = lazyListState.A09;
                        InterfaceC60167UBx interfaceC60167UBx2 = tRp2.A03;
                        iAtu = interfaceC60167UBx2.Atu();
                        iA00 = A00(interfaceC60162UBs, tRp2.A00, iAtu);
                        if (iAtu != iA00) {
                            interfaceC60167UBx2.D0D(iA00);
                            tRp2.A02.A00(iAtu);
                        }
                        int iAtu22 = tRp2.A04.Atu();
                        TUt.A06(snapshotA02, snapshotA03, function1A07);
                        c59765TxH = lazyListState.A0D;
                        c59779TxW = lazyListState.A0B.A00;
                        if (c59779TxW.A00 == 0 || !c59765TxH.isEmpty()) {
                            listA0t = AnonymousClass001.A0t();
                            i2 = c59779TxW.A00;
                            if (i2 == 0) {
                                Object[] objArr = c59779TxW.A01;
                                C57311Skz c57311Skz = (C57311Skz) objArr[0];
                                int i22 = c57311Skz.A01;
                                for (int i23 = 0; i23 < i2; i23++) {
                                    C57311Skz c57311Skz2 = (C57311Skz) objArr[i23];
                                    if (c57311Skz2.A01 < i22) {
                                        i22 = c57311Skz2.A01;
                                    }
                                }
                                if (i22 < 0) {
                                    throw AnonymousClass001.A0L("negative minIndex");
                                }
                                int i24 = c57311Skz.A00;
                                for (int i25 = 0; i25 < i2; i25++) {
                                    C57311Skz c57311Skz3 = (C57311Skz) objArr[i25];
                                    if (c57311Skz3.A00 > i24) {
                                        i24 = c57311Skz3.A00;
                                    }
                                }
                                c066307b = new C066307b(i22, Math.min(i24, tzf2.A01.A00.A00 - 1));
                            } else {
                                c066307b = C066307b.A00;
                            }
                            size = c59765TxH.size();
                            for (i3 = 0; i3 < size; i3++) {
                                C58713TbQ c58713TbQ = (C58713TbQ) ((InterfaceC60059U5t) c59765TxH.get(i3));
                                int iA004 = A00(interfaceC60162UBs, c58713TbQ.A05, c58713TbQ.A00);
                                int i26 = c066307b.A00;
                                if ((iA004 > c066307b.A01 || i26 > iA004) && iA004 >= 0 && iA004 < tzf2.A01.A00.A00) {
                                    AnonymousClass001.A1J(listA0t, iA004);
                                }
                            }
                            i4 = c066307b.A00;
                            i5 = c066307b.A01;
                            if (i4 <= i5) {
                                while (true) {
                                    AnonymousClass001.A1J(listA0t, i4);
                                    if (i4 != i5) {
                                        i4++;
                                    }
                                }
                            }
                        } else {
                            listA0t = C17700kr.A00;
                        }
                        float fA00 = (c58710TbM.A04.BZ2() && z) ? C58620TZt.A00(lazyListState.A0F.A00) : lazyListState.A00;
                        U93 u933 = tzn.A02;
                        U92 u9222 = tzn.A01;
                        TS9 ts92 = lazyListState.A0C;
                        int i212 = tzn.A00;
                        boolean zBZ22 = c58710TbM.A04.BZ2();
                        C58709TbL c58709TbL22 = lazyListState.A01;
                        C4D0 c4d02 = tzn.A0A;
                        MutableState mutableState2 = lazyListState.A0K;
                        UBC ubc2 = tzn.A05;
                        if (iCsv4 >= 0) {
                            str2 = "invalid beforeContentPadding";
                        } else {
                            if (i19 >= 0) {
                                if (i202 <= 0) {
                                    int iA03 = Constraints.A03(jA07);
                                    int iA02 = Constraints.A02(jA07);
                                    ts92.A02(((TZF) s4g2.A01).A03, AnonymousClass001.A0t(), iA03, iA02, zBZ22, z);
                                    if (!zBZ22) {
                                        List list2 = ts92.A04;
                                        if (0 < list2.size()) {
                                            list2.get(0);
                                            throw AnonymousClass001.A0R("getLayer");
                                        }
                                    }
                                    c58709TbL = new C58709TbL(z5 ? EnumC56735STs.A03 : EnumC56735STs.A02, null, UCG.A00(c58710TbM, new C59820TyC(32), TVn.A02(j, iA03 + i18), TVn.A01(j, iA02 + i17)), c58710TbM, C17700kr.A00, c4d02, 0.0f, 0.0f, 0, -iCsv4, iA003 + i19, 0, i19, iCsv52, s4g2.A00, false, false, z2);
                                } else {
                                    if (iA00 >= i202) {
                                        iA00 = i202 - 1;
                                        iAtu22 = 0;
                                    }
                                    int iRound = Math.round(fA00);
                                    int i27 = iAtu22 - iRound;
                                    if (iA00 != 0 || i27 >= 0) {
                                        i6 = iRound;
                                    } else {
                                        i6 = iRound + i27;
                                        i27 = 0;
                                    }
                                    C06E c06e = new C06E();
                                    int i28 = -iCsv4;
                                    int i29 = i28 + (iCsv52 < 0 ? iCsv52 : 0);
                                    int i30 = i27 + i29;
                                    int iMax = 0;
                                    while (i30 < 0 && iA00 > 0) {
                                        iA00--;
                                        TZO tzoA00 = S4G.A00(s4g2, iA00, s4g2.A00);
                                        c06e.add(0, tzoA00);
                                        iMax = Math.max(iMax, tzoA00.A00);
                                        i30 += tzoA00.A03;
                                    }
                                    if (i30 < i29) {
                                        i6 -= i29 - i30;
                                        i30 = i29;
                                    }
                                    int i31 = i30 - i29;
                                    int i32 = iA003 + i19;
                                    int i33 = i32;
                                    if (i33 < 0) {
                                        i33 = 0;
                                    }
                                    int i34 = -i31;
                                    int i35 = iA00;
                                    int i36 = 0;
                                    boolean z8 = false;
                                    while (i36 < c06e.size()) {
                                        if (i34 >= i33) {
                                            c06e.remove(i36);
                                            z8 = true;
                                        } else {
                                            i35++;
                                            i34 += ((TZO) c06e.get(i36)).A03;
                                            i36++;
                                        }
                                    }
                                    while (true) {
                                        int i37 = i35;
                                        if (i37 < i202 && (i34 < i33 || i34 <= 0 || c06e.isEmpty())) {
                                            TZO tzoA002 = S4G.A00(s4g2, i37, s4g2.A00);
                                            int i38 = tzoA002.A03;
                                            i34 += i38;
                                            if (i34 > i29 || i37 == i202 - 1) {
                                                iMax = Math.max(iMax, tzoA002.A00);
                                                c06e.add(tzoA002);
                                            } else {
                                                iA00 = i35 + 1;
                                                i31 -= i38;
                                                z8 = true;
                                            }
                                            i35++;
                                        }
                                    }
                                    if (i34 < iA003) {
                                        int i39 = iA003 - i34;
                                        i31 -= i39;
                                        i34 += i39;
                                        while (i31 < iCsv4 && iA00 > 0) {
                                            iA00--;
                                            TZO tzoA003 = S4G.A00(s4g2, iA00, s4g2.A00);
                                            c06e.add(0, tzoA003);
                                            iMax = Math.max(iMax, tzoA003.A00);
                                            i31 += tzoA003.A03;
                                        }
                                        i7 = i6 + i39;
                                        if (i31 < 0) {
                                            i7 += i31;
                                            i34 += i31;
                                            i31 = 0;
                                        }
                                    } else {
                                        i7 = i6;
                                    }
                                    if (Integer.signum(iRound) == Integer.signum(i7)) {
                                        f2 = i7;
                                        if (Math.abs(iRound) < Math.abs(i7)) {
                                        }
                                        float f4 = fA00 - f2;
                                        float f5 = (zBZ22 || i7 <= i6 || f4 > 0.0f) ? 0.0f : (i7 - i6) + f4;
                                        if (i31 < 0) {
                                            int i40 = -i31;
                                            TZO tzo3 = (TZO) c06e.A0P();
                                            if (iCsv4 > 0 || iCsv52 < 0) {
                                                int size2 = c06e.size();
                                                int i41 = 0;
                                                while (i41 < size2) {
                                                    int i42 = ((TZO) c06e.get(i41)).A03;
                                                    if (i31 != 0 && i42 <= i31 && i41 != AnonymousClass001.A05(c06e)) {
                                                        i31 -= i42;
                                                        i41++;
                                                        tzo3 = (TZO) c06e.get(i41);
                                                    }
                                                }
                                            }
                                            int iMax2 = Math.max(0, iA00 - i212);
                                            int i43 = iA00 - 1;
                                            ?? A0t = 0;
                                            if (iMax2 <= i43) {
                                                A0t = AnonymousClass001.A0t();
                                                while (true) {
                                                    A01(s4g2, A0t, i43);
                                                    if (i43 != iMax2) {
                                                        i43--;
                                                    }
                                                }
                                            }
                                            int iA05 = AnonymousClass001.A05(listA0t);
                                            ArrayList arrayList = A0t;
                                            if (iA05 >= 0) {
                                                while (true) {
                                                    int i44 = iA05 - 1;
                                                    int iA06 = AbstractC93754aD.A06(listA0t, iA05);
                                                    ArrayList arrayListA0t2 = arrayList;
                                                    A0t = arrayList;
                                                    if (iA06 < iMax2) {
                                                        if (arrayList == null) {
                                                            arrayListA0t2 = AnonymousClass001.A0t();
                                                        }
                                                        A01(s4g2, arrayListA0t2, iA06);
                                                        A0t = arrayListA0t2;
                                                    }
                                                    if (i44 >= 0) {
                                                        iA05 = i44;
                                                        arrayList = A0t;
                                                    }
                                                }
                                            }
                                            if (A0t == 0) {
                                                A0t = C17700kr.A00;
                                            }
                                            int size3 = A0t.size();
                                            for (int i45 = 0; i45 < size3; i45++) {
                                                iMax = Math.max(iMax, ((TZO) A0t.get(i45)).A00);
                                            }
                                            int i46 = i202 - 1;
                                            int iMin = Math.min(((TZO) AbstractC12100Xa.A0W(c06e)).A01 + i212, i46);
                                            int i47 = ((TZO) AbstractC12100Xa.A0W(c06e)).A01 + 1;
                                            if (i47 <= iMin) {
                                                arrayListA0t = AnonymousClass001.A0t();
                                                do {
                                                    A01(s4g2, arrayListA0t, i47);
                                                    i16 = i47;
                                                    i47++;
                                                } while (i16 != iMin);
                                            } else {
                                                arrayListA0t = null;
                                            }
                                            int i48 = 0;
                                            if (zBZ22 && c58709TbL22 != null) {
                                                List list3 = c58709TbL22.A0D;
                                                if (!list3.isEmpty()) {
                                                    for (int iA052 = AnonymousClass001.A05(list3); -1 < iA052; iA052--) {
                                                        if (((TZO) ((InterfaceC60053U5n) list3.get(iA052))).A01 > iMin && (iA052 == 0 || ((TZO) ((InterfaceC60053U5n) list3.get(iA052 - 1))).A01 <= iMin)) {
                                                            interfaceC60053U5n = (InterfaceC60053U5n) list3.get(iA052);
                                                            InterfaceC60053U5n interfaceC60053U5n2 = (InterfaceC60053U5n) AbstractC12100Xa.A0W(list3);
                                                            if (interfaceC60053U5n != null) {
                                                                int i49 = ((TZO) interfaceC60053U5n).A01;
                                                                int iMin2 = Math.min(((TZO) interfaceC60053U5n2).A01, i46);
                                                                arrayListA0t = arrayListA0t;
                                                                if (i49 <= iMin2) {
                                                                    if (arrayListA0t == null) {
                                                                        arrayListA0t = AnonymousClass001.A0t();
                                                                    } else {
                                                                        int size4 = arrayListA0t.size();
                                                                        int i50 = 0;
                                                                        while (true) {
                                                                            if (i50 >= size4) {
                                                                                Object obj7 = arrayListA0t.get(i50);
                                                                                if (((TZO) obj7).A01 != i49) {
                                                                                    i50++;
                                                                                } else if (obj7 == null) {
                                                                                }
                                                                            }
                                                                        }
                                                                        if (i49 != iMin2) {
                                                                            i49++;
                                                                            arrayListA0t = arrayListA0t;
                                                                            int size42 = arrayListA0t.size();
                                                                            int i502 = 0;
                                                                            while (true) {
                                                                                if (i502 >= size42) {
                                                                                }
                                                                                i502++;
                                                                            }
                                                                            if (i49 != iMin2) {
                                                                            }
                                                                        }
                                                                    }
                                                                    A01(s4g2, arrayListA0t, i49);
                                                                    if (i49 != iMin2) {
                                                                    }
                                                                }
                                                            }
                                                            TZO tzo4 = (TZO) interfaceC60053U5n2;
                                                            f3 = ((c58709TbL22.A06 - tzo4.A04) - tzo4.A05) - f2;
                                                            if (f3 > 0.0f) {
                                                                int i51 = tzo4.A01 + 1;
                                                                int i52 = 0;
                                                                arrayListA0t = arrayListA0t;
                                                                while (i51 < i202 && i52 < f3) {
                                                                    if (i51 <= iMin) {
                                                                        int size5 = c06e.size();
                                                                        int i53 = 0;
                                                                        while (true) {
                                                                            if (i53 < size5) {
                                                                                obj5 = c06e.get(i53);
                                                                                if (((TZO) obj5).A01 != i51) {
                                                                                    i53++;
                                                                                }
                                                                            } else {
                                                                                obj5 = null;
                                                                            }
                                                                        }
                                                                        tzo2 = (TZO) obj5;
                                                                    } else {
                                                                        if (arrayListA0t != null) {
                                                                            int size6 = arrayListA0t.size();
                                                                            int i54 = 0;
                                                                            while (true) {
                                                                                if (i54 < size6) {
                                                                                    obj4 = arrayListA0t.get(i54);
                                                                                    if (((TZO) obj4).A01 != i51) {
                                                                                        i54++;
                                                                                    }
                                                                                } else {
                                                                                    obj4 = null;
                                                                                }
                                                                            }
                                                                            tzo2 = (TZO) obj4;
                                                                        }
                                                                        arrayListA0t = AnonymousClass001.A0t();
                                                                        A01(s4g2, arrayListA0t, i51);
                                                                        i51++;
                                                                        i15 = ((TZO) AbstractC12100Xa.A0W(arrayListA0t)).A03;
                                                                        i52 += i15;
                                                                        arrayListA0t = arrayListA0t;
                                                                    }
                                                                    if (tzo2 != null) {
                                                                        i51++;
                                                                        i15 = tzo2.A03;
                                                                        i52 += i15;
                                                                        arrayListA0t = arrayListA0t;
                                                                    } else {
                                                                        if (arrayListA0t == null) {
                                                                            arrayListA0t = AnonymousClass001.A0t();
                                                                        }
                                                                        A01(s4g2, arrayListA0t, i51);
                                                                        i51++;
                                                                        i15 = ((TZO) AbstractC12100Xa.A0W(arrayListA0t)).A03;
                                                                        i52 += i15;
                                                                        arrayListA0t = arrayListA0t;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                    interfaceC60053U5n = null;
                                                    InterfaceC60053U5n interfaceC60053U5n22 = (InterfaceC60053U5n) AbstractC12100Xa.A0W(list3);
                                                    if (interfaceC60053U5n != null) {
                                                    }
                                                    TZO tzo42 = (TZO) interfaceC60053U5n22;
                                                    f3 = ((c58709TbL22.A06 - tzo42.A04) - tzo42.A05) - f2;
                                                    if (f3 > 0.0f) {
                                                    }
                                                }
                                            }
                                            if (arrayListA0t != null && ((TZO) AbstractC12100Xa.A0W(arrayListA0t)).A01 > iMin) {
                                                iMin = ((TZO) AbstractC12100Xa.A0W(arrayListA0t)).A01;
                                            }
                                            int size7 = listA0t.size();
                                            ?? A0t2 = arrayListA0t;
                                            while (true) {
                                                int i55 = i48;
                                                if (i55 < size7) {
                                                    int iA062 = AbstractC93754aD.A06(listA0t, i55);
                                                    A0t2 = A0t2;
                                                    if (iA062 > iMin) {
                                                        if (A0t2 == 0) {
                                                            A0t2 = AnonymousClass001.A0t();
                                                        }
                                                        A01(s4g2, A0t2, iA062);
                                                    }
                                                    i48++;
                                                    A0t2 = A0t2;
                                                } else {
                                                    if (A0t2 == 0) {
                                                        A0t2 = C17700kr.A00;
                                                    }
                                                    int size8 = A0t2.size();
                                                    for (int i56 = 0; i56 < size8; i56++) {
                                                        iMax = Math.max(iMax, ((TZO) A0t2.get(i56)).A00);
                                                    }
                                                    if (C24750yX.areEqual(tzo3, c06e.A0P()) && A0t.isEmpty()) {
                                                        z3 = true;
                                                        if (!A0t2.isEmpty()) {
                                                        }
                                                        int i57 = i34;
                                                        if (z5) {
                                                        }
                                                        int iA022 = TVn.A02(jA07, i57);
                                                        if (z5) {
                                                        }
                                                        int iA013 = TVn.A01(jA07, iMax);
                                                        i8 = iA022;
                                                        if (z5) {
                                                        }
                                                        int i58 = 0;
                                                        z4 = false;
                                                        if (i34 < Math.min(i8, iA003)) {
                                                        }
                                                        ArrayList arrayListA0u = AnonymousClass001.A0u(c06e.size() + A0t.size() + A0t2.size());
                                                        if (z4) {
                                                        }
                                                        ts92.A02(((TZF) s4g2.A01).A03, arrayListA0u, iA022, iA013, zBZ22, z);
                                                        if (!zBZ22) {
                                                        }
                                                        TZO tzo5 = (TZO) c06e.A0Q();
                                                        if (tzo5 == null) {
                                                        }
                                                        TZO tzo6 = (TZO) c06e.A0S();
                                                        if (tzo6 == null) {
                                                        }
                                                        ?? c56372S3r = AbstractC57732SuG.A00;
                                                        if (ubc2 != null) {
                                                            objA0t = C17700kr.A00;
                                                            Integer numValueOf2 = null;
                                                            if (z3) {
                                                            }
                                                            if (z3) {
                                                            }
                                                        }
                                                    } else {
                                                        z3 = false;
                                                        int i572 = i34;
                                                        if (z5) {
                                                            i572 = iMax;
                                                        }
                                                        int iA0222 = TVn.A02(jA07, i572);
                                                        if (z5) {
                                                            iMax = i34;
                                                        }
                                                        int iA0132 = TVn.A01(jA07, iMax);
                                                        i8 = iA0222;
                                                        if (z5) {
                                                            i8 = iA0132;
                                                        }
                                                        int i582 = 0;
                                                        z4 = false;
                                                        if (i34 < Math.min(i8, iA003)) {
                                                            z4 = true;
                                                            if (i40 != 0) {
                                                                throw AnonymousClass001.A0P("non-zero itemsScrollOffset");
                                                            }
                                                        }
                                                        ArrayList arrayListA0u2 = AnonymousClass001.A0u(c06e.size() + A0t.size() + A0t2.size());
                                                        if (z4) {
                                                            int size9 = A0t.size();
                                                            int i59 = i40;
                                                            for (int i60 = 0; i60 < size9; i60++) {
                                                                TZO tzo7 = (TZO) A0t.get(i60);
                                                                i59 -= tzo7.A03;
                                                                tzo7.A00(i59, iA0222, iA0132);
                                                                arrayListA0u2.add(tzo7);
                                                            }
                                                            int size10 = c06e.size();
                                                            for (int i61 = 0; i61 < size10; i61++) {
                                                                TZO tzo8 = (TZO) c06e.get(i61);
                                                                tzo8.A00(i40, iA0222, iA0132);
                                                                arrayListA0u2.add(tzo8);
                                                                i40 += tzo8.A03;
                                                            }
                                                            int size11 = A0t2.size();
                                                            while (i582 < size11) {
                                                                TZO tzo9 = (TZO) A0t2.get(i582);
                                                                tzo9.A00(i40, iA0222, iA0132);
                                                                arrayListA0u2.add(tzo9);
                                                                i40 += tzo9.A03;
                                                                i582++;
                                                            }
                                                        } else {
                                                            if (!A0t.isEmpty() || !A0t2.isEmpty()) {
                                                                throw AnonymousClass001.A0L("no extra items");
                                                            }
                                                            int size12 = c06e.size();
                                                            int[] iArr = new int[size12];
                                                            while (i582 < size12) {
                                                                int i62 = i582;
                                                                if (z2) {
                                                                    i62 = (size12 - i582) - 1;
                                                                }
                                                                iArr[i582] = ((TZO) c06e.get(i62)).A05;
                                                                i582++;
                                                            }
                                                            int[] iArr2 = new int[size12];
                                                            if (z5) {
                                                                if (u933 == null) {
                                                                    str3 = "null verticalArrangement when isVertical == true";
                                                                    throw AnonymousClass001.A0L(str3);
                                                                }
                                                                u933.A9V(c58710TbM, iArr, iArr2, i8);
                                                                C09710Mg c066307b2 = new C066307b(0, size12 - 1);
                                                                if (z2) {
                                                                    c066307b2 = new C09710Mg(c066307b2.A01, c066307b2.A00, -c066307b2.A02);
                                                                }
                                                                i12 = c066307b2.A00;
                                                                i13 = c066307b2.A01;
                                                                i14 = c066307b2.A02;
                                                                if (i14 > 0 ? !(i14 >= 0 || i13 > i12) : i12 <= i13) {
                                                                    while (true) {
                                                                        int i63 = iArr2[i12];
                                                                        int i64 = i12;
                                                                        if (z2) {
                                                                            i64 = (size12 - i12) - 1;
                                                                        }
                                                                        TZO tzo10 = (TZO) c06e.get(i64);
                                                                        if (z2) {
                                                                            i63 = (i8 - i63) - tzo10.A05;
                                                                        }
                                                                        tzo10.A00(i63, iA0222, iA0132);
                                                                        arrayListA0u2.add(tzo10);
                                                                        if (i12 == i13) {
                                                                            i12 += i14;
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                if (u9222 == null) {
                                                                    str3 = "null horizontalArrangement when isVertical == false";
                                                                    throw AnonymousClass001.A0L(str3);
                                                                }
                                                                u9222.A9W(c58710TbM, enumC56738STv, iArr, iArr2, i8);
                                                                C09710Mg c066307b22 = new C066307b(0, size12 - 1);
                                                                if (z2) {
                                                                }
                                                                i12 = c066307b22.A00;
                                                                i13 = c066307b22.A01;
                                                                i14 = c066307b22.A02;
                                                                if (i14 > 0) {
                                                                    while (true) {
                                                                        int i632 = iArr2[i12];
                                                                        int i642 = i12;
                                                                        if (z2) {
                                                                        }
                                                                        TZO tzo102 = (TZO) c06e.get(i642);
                                                                        if (z2) {
                                                                        }
                                                                        tzo102.A00(i632, iA0222, iA0132);
                                                                        arrayListA0u2.add(tzo102);
                                                                        if (i12 == i13) {
                                                                        }
                                                                        i12 += i14;
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        ts92.A02(((TZF) s4g2.A01).A03, arrayListA0u2, iA0222, iA0132, zBZ22, z);
                                                        if (!zBZ22) {
                                                            List list4 = ts92.A04;
                                                            if (0 < list4.size()) {
                                                                list4.get(0);
                                                                throw AnonymousClass001.A0R("getLayer");
                                                            }
                                                        }
                                                        TZO tzo52 = (TZO) c06e.A0Q();
                                                        int i65 = tzo52 == null ? tzo52.A01 : 0;
                                                        TZO tzo62 = (TZO) c06e.A0S();
                                                        int i66 = tzo62 == null ? tzo62.A01 : 0;
                                                        ?? c56372S3r2 = AbstractC57732SuG.A00;
                                                        if (ubc2 != null || arrayListA0u2.isEmpty() || (i9 = c56372S3r2.A00) == 0) {
                                                            objA0t = C17700kr.A00;
                                                        } else {
                                                            if (i66 - i65 >= 0) {
                                                                C066307b c066307bA09 = AbstractC066207a.A09(0, i9);
                                                                int i67 = c066307bA09.A00;
                                                                int i68 = c066307bA09.A01;
                                                                int iA014 = -1;
                                                                if (i67 <= i68) {
                                                                    while (c56372S3r2.A01(i67) <= i65) {
                                                                        iA014 = c56372S3r2.A01(i67);
                                                                        if (i67 != i68) {
                                                                            i67++;
                                                                        } else if (iA014 != -1) {
                                                                            c56372S3r2 = new C56372S3r();
                                                                            c56372S3r2.A01 = new int[1];
                                                                            c56372S3r2.A02(iA014);
                                                                        }
                                                                    }
                                                                    if (iA014 != -1) {
                                                                    }
                                                                }
                                                            }
                                                            objA0t = AnonymousClass001.A0t();
                                                            ArrayList arrayListA0m = AbstractC56224RyX.A0m(arrayListA0u2);
                                                            int size13 = arrayListA0u2.size();
                                                            for (int i69 = 0; i69 < size13; i69++) {
                                                                Object obj8 = arrayListA0u2.get(i69);
                                                                int i70 = ((TZO) ((U7O) obj8)).A01;
                                                                int[] iArr3 = c56372S3r2.A01;
                                                                int i71 = c56372S3r2.A00;
                                                                int i72 = 0;
                                                                while (true) {
                                                                    if (i72 >= i71) {
                                                                        break;
                                                                    }
                                                                    if (iArr3[i72] == i70) {
                                                                        arrayListA0m.add(obj8);
                                                                    } else {
                                                                        i72++;
                                                                    }
                                                                }
                                                            }
                                                            int[] iArr4 = c56372S3r2.A01;
                                                            int i73 = c56372S3r2.A00;
                                                            for (int i74 = 0; i74 < i73; i74++) {
                                                                int i75 = iArr4[i74];
                                                                Iterator it = arrayListA0u2.iterator();
                                                                int i76 = 0;
                                                                while (true) {
                                                                    if (!it.hasNext()) {
                                                                        i76 = -1;
                                                                    } else if (((TZO) ((U7O) it.next())).A01 != i75) {
                                                                        i76++;
                                                                    } else if (i76 != -1) {
                                                                        u7oA00 = (U7O) arrayListA0u2.remove(i76);
                                                                    }
                                                                }
                                                                u7oA00 = S4G.A00(s4g2, Integer.valueOf(i75).intValue(), s4g2.A00);
                                                                TZO tzo11 = (TZO) u7oA00;
                                                                int i77 = tzo11.A03;
                                                                if (i76 == -1) {
                                                                    i10 = Integer.MIN_VALUE;
                                                                } else {
                                                                    long jB35 = u7oA00.B35(0);
                                                                    i10 = (int) (tzo11.A0G ? jB35 & KeyPairVersion.UINT32MAX : jB35 >> 32);
                                                                }
                                                                int size14 = arrayListA0m.size();
                                                                int i78 = 0;
                                                                while (true) {
                                                                    if (i78 < size14) {
                                                                        obj3 = arrayListA0m.get(i78);
                                                                        if (((TZO) ((U7O) obj3)).A01 == i75) {
                                                                            i78++;
                                                                        }
                                                                    } else {
                                                                        obj3 = null;
                                                                    }
                                                                }
                                                                U7O u7o = (U7O) obj3;
                                                                if (u7o != null) {
                                                                    long jB352 = u7o.B35(0);
                                                                    i11 = (int) (((TZO) u7o).A0G ? jB352 & KeyPairVersion.UINT32MAX : jB352 >> 32);
                                                                } else {
                                                                    i11 = Integer.MIN_VALUE;
                                                                }
                                                                int iA07 = i28;
                                                                if (i10 != Integer.MIN_VALUE) {
                                                                    iA07 = Math.max(iA07, i10);
                                                                }
                                                                if (i11 != Integer.MIN_VALUE) {
                                                                    iA07 = AbstractC50863Ofy.A07(i11, i77, iA07);
                                                                }
                                                                tzo11.A0H = true;
                                                                tzo11.A00(iA07, iA0222, iA0132);
                                                                objA0t.add(u7oA00);
                                                            }
                                                        }
                                                        Integer numValueOf22 = null;
                                                        if (z3) {
                                                            TZO tzo12 = (TZO) c06e.A0Q();
                                                            numValueOf = tzo12 != null ? Integer.valueOf(tzo12.A01) : null;
                                                            tzo = (TZO) c06e.A0S();
                                                            if (tzo != null) {
                                                            }
                                                            if (i35 < i202) {
                                                            }
                                                        } else {
                                                            TZO tzo13 = (TZO) AbstractC12100Xa.A0V(arrayListA0u2);
                                                            numValueOf = tzo13 != null ? Integer.valueOf(tzo13.A01) : null;
                                                            tzo = (TZO) AbstractC12100Xa.A0X(arrayListA0u2);
                                                            if (tzo != null) {
                                                                numValueOf22 = Integer.valueOf(tzo.A01);
                                                            }
                                                            if (i35 < i202) {
                                                                boolean z9 = i34 > iA003;
                                                                InterfaceC60141UAh interfaceC60141UAhA00 = UCG.A00(c58710TbM, new C59827TyJ(0, mutableState2, arrayListA0u2, objA0t, zBZ22), TVn.A02(j, iA0222 + i18), TVn.A01(j, iA0132 + i17));
                                                                int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
                                                                int iIntValue2 = numValueOf22 != null ? numValueOf22.intValue() : 0;
                                                                if (arrayListA0u2.isEmpty()) {
                                                                    list = C17700kr.A00;
                                                                } else {
                                                                    ArrayList arrayListA0g = AbstractC12100Xa.A0g(objA0t);
                                                                    int size15 = arrayListA0u2.size();
                                                                    for (int i79 = 0; i79 < size15; i79++) {
                                                                        U7O u7o2 = (U7O) arrayListA0u2.get(i79);
                                                                        int i80 = ((TZO) u7o2).A01;
                                                                        if (iIntValue <= i80 && i80 <= iIntValue2) {
                                                                            arrayListA0g.add(u7o2);
                                                                        }
                                                                    }
                                                                    C0VB.A02(arrayListA0g, AbstractC57745SuT.A00);
                                                                    list = arrayListA0g;
                                                                }
                                                                c58709TbL = new C58709TbL(z5 ? EnumC56735STs.A03 : EnumC56735STs.A02, tzo3, interfaceC60141UAhA00, c58710TbM, list, c4d02, f2, f5, i31, i28, i32, i202, i19, iCsv52, s4g2.A00, z9, z8, z2);
                                                            }
                                                        }
                                                        if (z3) {
                                                            tzo = (TZO) c06e.A0S();
                                                            if (tzo != null) {
                                                            }
                                                            if (i35 < i202) {
                                                            }
                                                        } else {
                                                            tzo = (TZO) AbstractC12100Xa.A0X(arrayListA0u2);
                                                            if (tzo != null) {
                                                            }
                                                            if (i35 < i202) {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            str2 = "negative currentFirstItemScrollOffset";
                                        }
                                    }
                                    f2 = fA00;
                                    float f42 = fA00 - f2;
                                    if (zBZ22) {
                                    }
                                    if (i31 < 0) {
                                    }
                                }
                                LazyListState.A01(c58709TbL, lazyListState, c58710TbM.A04.BZ2(), false);
                                return c58709TbL;
                            }
                            str2 = "invalid afterContentPadding";
                        }
                        throw AnonymousClass001.A0L(str2);
                    } catch (Throwable th) {
                        TUt.A06(snapshotA02, snapshotA03, function1A07);
                        throw th;
                    }
                }
                enumC56738STv = EnumC56738STv.A02;
                tzb = (TZB) ubb;
                f = tzb.A02;
                int iCsv6 = ucf.Csv(f);
                UCF ucf22 = c58710TbM.A04;
                int iCsv22 = ucf22.Csv((z5 || ucf22.Avp() == enumC56738STv) ? tzb.A01 : tzb.A02);
                int iCsv32 = c58710TbM.A04.Csv(tzb.A03);
                int iCsv42 = c58710TbM.A04.Csv(tzb.A00);
                int i172 = iCsv32 + iCsv42;
                int i182 = iCsv6 + iCsv22;
                if (z5) {
                }
                int i192 = i - iCsv42;
                long jA072 = TVn.A07(j, -i182, -i172);
                InterfaceC60162UBs interfaceC60162UBs2 = (InterfaceC60162UBs) tzn.A09.invoke();
                TZF tzf22 = (TZF) interfaceC60162UBs2;
                TBV tbv2 = tzf22.A00;
                int iA0122 = Constraints.A01(jA072);
                int iA0022 = Constraints.A00(jA072);
                tbv2.A01.D0D(iA0122);
                tbv2.A00.D0D(iA0022);
                if (z5) {
                }
                break;
            case 2:
                interfaceC10960Sg = (InterfaceC10960Sg) obj;
                int iA015 = AnonymousClass001.A01(obj2);
                if (AbstractC56225RyY.A1P(interfaceC10960Sg, iA015, AbstractC93754aD.A1U(iA015 & 3, 2))) {
                    ((Function3) this.A00).invoke(this.A01, interfaceC10960Sg, 0);
                }
                return C0Es.A00;
            default:
                C51251OoY c51251OoY = (C51251OoY) this.A00;
                Object obj9 = this.A01;
                UUID uuid = (UUID) obj;
                byte[] bArr = (byte[]) obj2;
                C24750yX.A0J(uuid, bArr);
                C52859Puf c52859PufA00 = C51251OoY.A00(c51251OoY, uuid, bArr);
                c51251OoY.A09.put(uuid, c52859PufA00);
                C51251OoY.A02(c52859PufA00, c51251OoY, EnumC39879IwO.A03, uuid, new C55046RYj(obj9, 16), new C55044RYh(obj9, c51251OoY, 5));
                return C0Es.A00;
        }
        interfaceC10960Sg.DB8();
        return C0Es.A00;
    }
}

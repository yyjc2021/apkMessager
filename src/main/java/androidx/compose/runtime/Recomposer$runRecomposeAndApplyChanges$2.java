package androidx.compose.runtime;

import androidx.compose.runtime.Recomposer;
import androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2;
import androidx.compose.runtime.snapshots.Snapshot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import p000X.AbstractC22360AkL;
import p000X.AbstractC56224RyX;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0WC;
import p000X.C14O;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C2JP;
import p000X.C2JQ;
import p000X.C42121sv;
import p000X.C42811uK;
import p000X.C56376S3v;
import p000X.C59780TxX;
import p000X.ECC;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60165UBv;
import p000X.T8O;
import p000X.TBY;
import p000X.TH5;
import redex.C$StoreFenceHelper;

@DebugMetadata(m488c = "androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2", m489f = "Recomposer.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, m490l = {587, 598}, m491m = "invokeSuspend", n = {"parentFrameClock", "toRecompose", "toInsert", "toApply", "toLateApply", "toComplete", "modifiedValues", "modifiedValuesSet", "alreadyComposed", "parentFrameClock", "toRecompose", "toInsert", "toApply", "toLateApply", "toComplete", "modifiedValues", "modifiedValuesSet", "alreadyComposed"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"})
/* loaded from: classes11.dex */
public final class Recomposer$runRecomposeAndApplyChanges$2 extends C0NU implements Function3 {
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public int label;
    public final /* synthetic */ Recomposer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Recomposer$runRecomposeAndApplyChanges$2(Recomposer recomposer, InterfaceC09350Kg interfaceC09350Kg) {
        super(3, interfaceC09350Kg);
        this.this$0 = recomposer;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C2JQ c2jq, C2JQ c2jq2, C2JQ c2jq3, C2JQ c2jq4, Recomposer recomposer, List list, List list2, List list3) {
        C0WC c0wc = Recomposer.A0Q;
        synchronized (recomposer.A0A) {
            list.clear();
            list2.clear();
            int size = list3.size();
            for (int i = 0; i < size; i++) {
                InterfaceC60165UBv interfaceC60165UBv = (InterfaceC60165UBv) list3.get(i);
                interfaceC60165UBv.A3a();
                Recomposer.A02(interfaceC60165UBv, recomposer);
            }
            list3.clear();
            Object[] objArr = c2jq.A03;
            long[] jArr = c2jq.A02;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j = jArr[i2];
                    if ((AbstractC56224RyX.A0N(j, 7) & (-9187201950435737472L)) != -9187201950435737472L) {
                        int iA09 = AbstractC56224RyX.A09(i2, length);
                        for (int i3 = 0; i3 < iA09; i3++) {
                            if ((j & 255) < 128) {
                                InterfaceC60165UBv interfaceC60165UBv2 = (InterfaceC60165UBv) AbstractC56224RyX.A0g(objArr, i2, i3);
                                interfaceC60165UBv2.A3a();
                                Recomposer.A02(interfaceC60165UBv2, recomposer);
                            }
                            j >>= 8;
                        }
                        if (iA09 != 8) {
                            break;
                        } else if (i2 == length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
            c2jq.A06();
            Object[] objArr2 = c2jq2.A03;
            long[] jArr2 = c2jq2.A02;
            int length2 = jArr2.length - 2;
            if (length2 >= 0) {
                int i4 = 0;
                while (true) {
                    long j2 = jArr2[i4];
                    if ((((j2 ^ (-1)) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int iA092 = AbstractC56224RyX.A09(i4, length2);
                        for (int i5 = 0; i5 < iA092; i5++) {
                            if ((j2 & 255) < 128) {
                                ((InterfaceC60165UBv) AbstractC56224RyX.A0g(objArr2, i4, i5)).AEj();
                            }
                            j2 >>= 8;
                        }
                        if (iA092 != 8) {
                            break;
                        } else if (i4 == length2) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
            }
            c2jq2.A06();
            c2jq3.A06();
            Object[] objArr3 = c2jq4.A03;
            long[] jArr3 = c2jq4.A02;
            int length3 = jArr3.length - 2;
            if (length3 >= 0) {
                int i6 = 0;
                while (true) {
                    long j3 = jArr3[i6];
                    if ((((j3 ^ (-1)) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int iA093 = AbstractC56224RyX.A09(i6, length3);
                        for (int i7 = 0; i7 < iA093; i7++) {
                            if ((j3 & 255) < 128) {
                                InterfaceC60165UBv interfaceC60165UBv3 = (InterfaceC60165UBv) AbstractC56224RyX.A0g(objArr3, i6, i7);
                                interfaceC60165UBv3.A3a();
                                Recomposer.A02(interfaceC60165UBv3, recomposer);
                            }
                            j3 >>= 8;
                        }
                        if (iA093 != 8) {
                            break;
                        } else if (i6 == length3) {
                            break;
                        } else {
                            i6++;
                        }
                    }
                }
            }
            c2jq4.A06();
        }
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        Recomposer$runRecomposeAndApplyChanges$2 recomposer$runRecomposeAndApplyChanges$2 = new Recomposer$runRecomposeAndApplyChanges$2(this.this$0, (InterfaceC09350Kg) obj3);
        recomposer$runRecomposeAndApplyChanges$2.L$0 = obj2;
        return recomposer$runRecomposeAndApplyChanges$2.invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:21:0x0089, B:38:0x00fb], limit reached: 97 */
    /* JADX WARN: Path cross not found for [B:58:0x01b4, B:63:0x01c5], limit reached: 97 */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0193 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01dd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v69, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v73, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v4, types: [X.TH5, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v5, types: [X.TH5] */
    /* JADX WARN: Type inference failed for: r11v9, types: [X.S3v, X.TH5] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.util.Set] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:75:0x0211 -> B:53:0x018e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0244 -> B:8:0x003e). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ECC ecc;
        List listA0t;
        List listA0t2;
        ArrayList arrayListA0t;
        C2JQ c2jq;
        C2JQ c2jq2;
        C2JQ c2jq3;
        C59780TxX c59780TxX;
        C2JQ c2jq4;
        Object objA0F;
        int i;
        TH5 th5;
        ?? c56376S3v;
        C0AY c0ay = C0AY.A02;
        int i2 = this.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            ecc = (ECC) this.L$0;
            listA0t = AnonymousClass001.A0t();
            listA0t2 = AnonymousClass001.A0t();
            arrayListA0t = AnonymousClass001.A0t();
            C2JQ c2jq5 = C2JP.A00;
            c2jq = new C2JQ(6);
            c2jq2 = new C2JQ(6);
            c2jq3 = new C2JQ(6);
            c59780TxX = new C59780TxX();
            c59780TxX.A00 = c2jq3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2jq4 = new C2JQ(6);
            synchronized (this.this$0.A0A) {
            }
        } else if (i2 == 1) {
            c2jq4 = (C2JQ) this.L$8;
            ?? r5 = (Set) this.L$7;
            c2jq3 = (C2JQ) this.L$6;
            c2jq2 = (C2JQ) this.L$5;
            c2jq = (C2JQ) this.L$4;
            arrayListA0t = (List) this.L$3;
            listA0t2 = (List) this.L$2;
            listA0t = (List) this.L$1;
            ecc = (ECC) this.L$0;
            C0AX.A01(obj);
            c59780TxX = r5;
            if (Recomposer.A07(this.this$0)) {
            }
            synchronized (this.this$0.A0A) {
            }
        } else {
            if (i2 != 2) {
                throw AnonymousClass001.A0N();
            }
            c2jq4 = (C2JQ) this.L$8;
            ?? r52 = (Set) this.L$7;
            c2jq3 = (C2JQ) this.L$6;
            c2jq2 = (C2JQ) this.L$5;
            c2jq = (C2JQ) this.L$4;
            arrayListA0t = (List) this.L$3;
            listA0t2 = (List) this.L$2;
            listA0t = (List) this.L$1;
            ecc = (ECC) this.L$0;
            C0AX.A01(obj);
            c59780TxX = r52;
            Recomposer recomposer = this.this$0;
            C0WC c0wc = Recomposer.A0Q;
            synchronized (recomposer.A0A) {
                C42121sv c42121sv = recomposer.A02;
                int i3 = c42121sv.A01;
                if (AnonymousClass001.A1N(i3)) {
                    if (i3 == 0) {
                        c56376S3v = T8O.A00;
                        C24750yX.A0K(c56376S3v, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>");
                    } else {
                        c56376S3v = new C56376S3v(16);
                        Object[] objArr = c42121sv.A04;
                        long[] jArr = c42121sv.A02;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i4 = 0;
                            while (true) {
                                long j = jArr[i4];
                                if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int iA06 = 8 - AbstractC56224RyX.A06(i4, length);
                                    int i5 = 0;
                                    while (true) {
                                        int i6 = i5;
                                        if (i6 >= iA06) {
                                            break;
                                        }
                                        if ((255 & j) < 128) {
                                            Object objA0g = AbstractC56224RyX.A0g(objArr, i4, i6);
                                            if (objA0g instanceof C56376S3v) {
                                                C24750yX.A0K(objA0g, "null cannot be cast to non-null type androidx.collection.MutableObjectList<V of androidx.compose.runtime.collection.MultiValueMap>");
                                                C56376S3v c56376S3v2 = (C56376S3v) objA0g;
                                                C24750yX.A0G(c56376S3v2, 0);
                                                int i7 = c56376S3v.A00;
                                                int i8 = c56376S3v2.A00;
                                                if (i8 != 0) {
                                                    int i9 = i7 + i8;
                                                    Object[] objArr2 = c56376S3v.A01;
                                                    if (objArr2.length < i9) {
                                                        C56376S3v.A00(c56376S3v, objArr2, i9);
                                                    }
                                                    C14O.A0P(c56376S3v2.A01, c56376S3v.A01, c56376S3v.A00, 0, c56376S3v2.A00);
                                                    c56376S3v.A00 += c56376S3v2.A00;
                                                }
                                            } else {
                                                C24750yX.A0K(objA0g, "null cannot be cast to non-null type V of androidx.compose.runtime.collection.MultiValueMap");
                                                c56376S3v.A06(objA0g);
                                            }
                                        }
                                        j >>= 8;
                                        i5++;
                                    }
                                    if (iA06 != 8) {
                                        break;
                                    }
                                }
                                if (i4 == length) {
                                    break;
                                }
                                i4++;
                            }
                        }
                    }
                    c42121sv.A0B();
                    TBY tby = recomposer.A06;
                    tby.A01.A0B();
                    tby.A00.A0B();
                    recomposer.A01.A0B();
                    int i10 = c56376S3v.A00;
                    C56376S3v c56376S3v3 = new C56376S3v(i10);
                    for (int i11 = 0; i11 < i10; i11++) {
                        c56376S3v3.A06(C18N.A17(null, recomposer.A03.A04(null)));
                    }
                    recomposer.A03.A0B();
                    th5 = c56376S3v3;
                } else {
                    TH5 th52 = T8O.A00;
                    C24750yX.A0K(th52, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>");
                    th5 = th52;
                }
            }
            for (i = 0; i < th5.A00; i++) {
            }
            synchronized (this.this$0.A0A) {
            }
            Recomposer recomposer2 = this.this$0;
            this.L$0 = ecc;
            this.L$1 = listA0t;
            this.L$2 = listA0t2;
            this.L$3 = arrayListA0t;
            this.L$4 = c2jq;
            this.L$5 = c2jq2;
            this.L$6 = c2jq3;
            this.L$7 = c59780TxX;
            this.L$8 = c2jq4;
            this.label = 1;
            if (!Recomposer.A06(recomposer2)) {
                C42811uK c42811uKA0w = AbstractC22360AkL.A0w(this);
                C42811uK c42811uK = c42811uKA0w;
                synchronized (recomposer2.A0A) {
                    if (!Recomposer.A06(recomposer2)) {
                        recomposer2.A0I = c42811uKA0w;
                        c42811uK = null;
                    }
                }
                if (c42811uK != null) {
                    c42811uK.resumeWith(C0Es.A00);
                }
                objA0F = c42811uKA0w.A0F();
                if (objA0F != c0ay) {
                }
                c59780TxX = c59780TxX;
                if (objA0F == c0ay) {
                    return c0ay;
                }
                if (Recomposer.A07(this.this$0)) {
                    final Recomposer recomposer3 = this.this$0;
                    final C2JQ c2jq6 = c2jq3;
                    final C2JQ c2jq7 = c2jq4;
                    final C2JQ c2jq8 = c2jq;
                    final C2JQ c2jq9 = c2jq2;
                    final List list = listA0t;
                    final List list2 = listA0t2;
                    final ArrayList arrayList = arrayListA0t;
                    final C59780TxX c59780TxX2 = c59780TxX;
                    Function1 function1 = new Function1() { // from class: X.Typ
                        /* JADX WARN: Code restructure failed: missing block: B:214:0x03d0, code lost:
                        
                            r13 = r14.size();
                            r2 = 0;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:215:0x03d5, code lost:
                        
                            if (r2 >= r13) goto L532;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:217:0x03df, code lost:
                        
                            if (((p000X.C03R) r14.get(r2)).second == null) goto L533;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:218:0x03e1, code lost:
                        
                            r2 = r2 + 1;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:219:0x03e4, code lost:
                        
                            r13 = p000X.C18O.A0r(r14);
                            r2 = r14.size();
                            r0 = 0;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:220:0x03ed, code lost:
                        
                            if (r0 >= r2) goto L534;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:221:0x03ef, code lost:
                        
                            r14.get(r0);
                            r0 = r0 + 1;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:222:0x03f5, code lost:
                        
                            monitor-enter(r3);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:223:0x03f6, code lost:
                        
                            p000X.AbstractC11850Vz.A05(r13, r6.A0F);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:224:0x03fb, code lost:
                        
                            monitor-exit(r3);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:225:0x03fc, code lost:
                        
                            r15 = p000X.C18O.A0r(r14);
                            r13 = r14.size();
                            r3 = 0;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:226:0x0405, code lost:
                        
                            if (r3 >= r13) goto L535;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:227:0x0407, code lost:
                        
                            r2 = r14.get(r3);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:228:0x0410, code lost:
                        
                            if (((p000X.C03R) r2).second == null) goto L537;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:229:0x0412, code lost:
                        
                            r15.add(r2);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:230:0x0415, code lost:
                        
                            r3 = r3 + 1;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:231:0x0418, code lost:
                        
                            r14 = r15;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:232:0x041a, code lost:
                        
                            r0 = move-exception;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:245:0x0445, code lost:
                        
                            r14.get(0);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:246:0x044e, code lost:
                        
                            throw p000X.AnonymousClass001.A0R("getAnchor$runtime");
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:274:0x04b6, code lost:
                        
                            r8 = new p000X.S5L(r1, null, true, r2);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:275:0x04bc, code lost:
                        
                            r3 = p000X.C58531TMa.A00(p000X.TWG.A05, r8);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:277:0x04c6, code lost:
                        
                            if (r0.isEmpty() != false) goto L291;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:278:0x04c8, code lost:
                        
                            r6.A00++;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:279:0x04cf, code lost:
                        
                            r10 = r0.size();
                            r2 = r2;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:280:0x04d3, code lost:
                        
                            if (r2 >= r10) goto L497;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:281:0x04d5, code lost:
                        
                            r0.A0C((p000X.InterfaceC60165UBv) r0.get(r2));
                            r2 = r2 + 1;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:282:0x04e5, code lost:
                        
                            r2 = r0.size();
                            r1 = 0;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:283:0x04ea, code lost:
                        
                            if (r1 >= r2) goto L498;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:284:0x04ec, code lost:
                        
                            ((p000X.InterfaceC60165UBv) r0.get(r1)).A90();
                            r1 = r1 + 1;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:285:0x04fa, code lost:
                        
                            r0 = move-exception;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:286:0x04fb, code lost:
                        
                            androidx.compose.runtime.Recomposer.A03(null, r6, r0);
                            androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2.A00(r0, r0, r5, r0, r6, r0, r0, r0);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:288:0x0514, code lost:
                        
                            r0 = move-exception;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:289:0x0515, code lost:
                        
                            r0.clear();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:290:0x051a, code lost:
                        
                            r0.clear();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:293:0x052c, code lost:
                        
                            if (p000X.AnonymousClass001.A1N(r0.A01) == false) goto L316;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:294:0x052e, code lost:
                        
                            r0.A08(r0);
                            r12 = r0.A03;
                            r13 = r0.A02;
                            r11 = r13.length - 2;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:295:0x053c, code lost:
                        
                            if (r11 < 0) goto L315;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:296:0x053e, code lost:
                        
                            r10 = 0;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:297:0x053f, code lost:
                        
                            r0 = r13[r10];
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:299:0x054b, code lost:
                        
                            if ((p000X.AbstractC56224RyX.A0N(r0, 7) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L308;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:300:0x054d, code lost:
                        
                            r14 = p000X.AbstractC56224RyX.A09(r10, r11);
                            r15 = 0;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:301:0x0552, code lost:
                        
                            if (r15 >= r14) goto L507;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:303:0x055c, code lost:
                        
                            if ((r0 & 255) >= 128) goto L509;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:304:0x055e, code lost:
                        
                            ((p000X.InterfaceC60165UBv) p000X.AbstractC56224RyX.A0g(r12, r10, r15)).A98();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:305:0x0567, code lost:
                        
                            r0 = r0 >> 8;
                            r15 = r15 + 1;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:307:0x056f, code lost:
                        
                            if (r14 != 8) goto L505;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:308:0x0571, code lost:
                        
                            if (r10 == r11) goto L506;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:309:0x0573, code lost:
                        
                            r10 = r10 + 1;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:310:0x0576, code lost:
                        
                            r0 = move-exception;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:311:0x0577, code lost:
                        
                            androidx.compose.runtime.Recomposer.A03(null, r6, r0);
                            androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2.A00(r0, r0, r5, r0, r6, r0, r0, r0);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:312:0x058b, code lost:
                        
                            r0.A06();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:313:0x058f, code lost:
                        
                            r0 = move-exception;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:315:0x0591, code lost:
                        
                            r0.A06();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:318:0x059c, code lost:
                        
                            if (p000X.AnonymousClass001.A1N(r0.A01) == false) goto L345;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:319:0x059e, code lost:
                        
                            r12 = r0.A03;
                            r13 = r0.A02;
                            r11 = r13.length - 2;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:320:0x05a7, code lost:
                        
                            if (r11 < 0) goto L335;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:321:0x05a9, code lost:
                        
                            r10 = 0;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:322:0x05aa, code lost:
                        
                            r1 = r13[r10];
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:324:0x05b6, code lost:
                        
                            if ((p000X.AbstractC56224RyX.A0N(r1, 7) & (-9187201950435737472L)) == (-9187201950435737472L)) goto L333;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:325:0x05b8, code lost:
                        
                            r14 = p000X.AbstractC56224RyX.A09(r10, r11);
                            r15 = 0;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:326:0x05bd, code lost:
                        
                            if (r15 >= r14) goto L502;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:328:0x05c7, code lost:
                        
                            if ((r1 & 255) >= 128) goto L504;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:329:0x05c9, code lost:
                        
                            ((p000X.InterfaceC60165UBv) p000X.AbstractC56224RyX.A0g(r12, r10, r15)).AEj();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:330:0x05d2, code lost:
                        
                            r1 = r1 >> 8;
                            r15 = r15 + 1;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:332:0x05da, code lost:
                        
                            if (r14 != 8) goto L500;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:333:0x05dc, code lost:
                        
                            if (r10 == r11) goto L501;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:334:0x05de, code lost:
                        
                            r10 = r10 + 1;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:336:0x05e5, code lost:
                        
                            r0 = move-exception;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:337:0x05e6, code lost:
                        
                            androidx.compose.runtime.Recomposer.A03(null, r6, r0);
                            androidx.compose.runtime.Recomposer$runRecomposeAndApplyChanges$2.A00(r0, r0, r5, r0, r6, r0, r0, r0);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:338:0x05fa, code lost:
                        
                            r0.A06();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:340:0x0600, code lost:
                        
                            r8.A0A();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:341:0x0605, code lost:
                        
                            r0 = move-exception;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:342:0x0606, code lost:
                        
                            r0.A06();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:343:0x060a, code lost:
                        
                            r0.A06();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:344:0x060d, code lost:
                        
                            throw r0;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:346:0x0611, code lost:
                        
                            r8.A0A();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:347:0x0614, code lost:
                        
                            monitor-enter(r7);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:348:0x0615, code lost:
                        
                            androidx.compose.runtime.Recomposer.A01(r6);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:349:0x0618, code lost:
                        
                            monitor-exit(r7);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:350:0x0619, code lost:
                        
                            p000X.TWG.A00().A0D();
                            r0.A06();
                            r5.A06();
                            r6.A0G = null;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:351:0x062a, code lost:
                        
                            r0 = move-exception;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:354:0x062e, code lost:
                        
                            r0 = move-exception;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:356:0x0632, code lost:
                        
                            throw r0;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:357:0x0633, code lost:
                        
                            r0 = move-exception;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:416:0x06d1, code lost:
                        
                            r8.A0A();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:417:0x06d4, code lost:
                        
                            throw r0;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:41:0x00c7, code lost:
                        
                            r1 = p000X.TWG.A00();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:42:0x00cd, code lost:
                        
                            if ((r1 instanceof p000X.S5M) == false) goto L274;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:43:0x00cf, code lost:
                        
                            r8 = new p000X.S5I((p000X.S5M) r1, null, null, true, r2);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:496:0x04b3, code lost:
                        
                            continue;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:557:?, code lost:
                        
                            throw r0;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:562:?, code lost:
                        
                            throw r0;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:563:?, code lost:
                        
                            throw r0;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:567:?, code lost:
                        
                            throw r0;
                         */
                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:136:0x025d  */
                        /* JADX WARN: Removed duplicated region for block: B:78:0x0179  */
                        @Override // kotlin.jvm.functions.Function1
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object invoke(Object obj2) {
                            boolean zA05;
                            C59779TxW c59779TxW;
                            boolean z;
                            C0Es c0Es;
                            boolean z2;
                            ArrayList arrayListA0r;
                            InterfaceC60165UBv interfaceC60165UBv;
                            Set set;
                            boolean zA1N;
                            int i12;
                            int i13;
                            InterfaceC89104Dm interfaceC89104Dm;
                            Object c0ak;
                            Recomposer recomposer4 = recomposer3;
                            C2JQ c2jq10 = c2jq6;
                            C2JQ c2jq11 = c2jq7;
                            List list3 = list;
                            List list4 = list2;
                            C2JQ c2jq12 = c2jq8;
                            List list5 = arrayList;
                            C2JQ c2jq13 = c2jq9;
                            Set set2 = c59780TxX2;
                            synchronized (recomposer4.A0A) {
                                zA05 = Recomposer.A05(recomposer4);
                            }
                            if (zA05) {
                                C0T6.A01("Recomposer:animation", 782949260);
                                try {
                                    C58609TZi c58609TZi = recomposer4.A05;
                                    synchronized (c58609TZi.A04) {
                                        try {
                                            C56376S3v c56376S3v4 = c58609TZi.A00;
                                            c58609TZi.A00 = c58609TZi.A01;
                                            c58609TZi.A01 = c56376S3v4;
                                            C59904Tzd c59904Tzd = c58609TZi.A03;
                                            do {
                                                i12 = c59904Tzd.get();
                                            } while (!c59904Tzd.compareAndSet(i12, ((((i12 >>> 27) & 15) + 1) & 15) << 27));
                                            int i14 = c56376S3v4.A00;
                                            for (i13 = 0; i13 < i14; i13++) {
                                                C57122Ser c57122Ser = (C57122Ser) c56376S3v4.A01(i13);
                                                Function1 function12 = c57122Ser.A00;
                                                if (function12 != null && (interfaceC89104Dm = c57122Ser.A01) != null) {
                                                    try {
                                                        c0ak = function12.invoke(obj2);
                                                    } catch (Throwable th) {
                                                        c0ak = new C0AK(th);
                                                    }
                                                    interfaceC89104Dm.resumeWith(c0ak);
                                                }
                                            }
                                            c56376S3v4.A04();
                                        } finally {
                                        }
                                    }
                                    TUt.A05();
                                    C0T6.A00(-2031735698);
                                } finally {
                                    C0T6.A00(-2031735698);
                                }
                            }
                            C0T6.A01("Recomposer:recompose", 782949260);
                            Recomposer.A07(recomposer4);
                            Object obj3 = recomposer4.A0A;
                            synchronized (obj3) {
                                c59779TxW = recomposer4.A08;
                                Object[] objArr3 = c59779TxW.A01;
                                int i15 = c59779TxW.A00;
                                z = 0;
                                for (int i16 = 0; i16 < i15; i16++) {
                                    list3.add((InterfaceC60165UBv) objArr3[i16]);
                                }
                                c59779TxW.A08();
                                c0Es = C0Es.A00;
                            }
                            c2jq10.A06();
                            c2jq11.A06();
                            loop3: while (true) {
                                if (list3.isEmpty() && list4.isEmpty()) {
                                    break;
                                }
                                try {
                                    int size = list3.size();
                                    for (int i17 = 0; i17 < size; i17++) {
                                        InterfaceC60165UBv interfaceC60165UBv2 = (InterfaceC60165UBv) list3.get(i17);
                                        C58604TZc c58604TZc = (C58604TZc) interfaceC60165UBv2;
                                        C11000Sk c11000Sk = c58604TZc.A06;
                                        if (c11000Sk.A0X || c58604TZc.A00 == 3 || ((set = recomposer4.A0G) != null && set.contains(interfaceC60165UBv2))) {
                                            interfaceC60165UBv = null;
                                        } else {
                                            S5M s5mA00 = TUt.A00(C59831TyN.A00(interfaceC60165UBv2, 33), new C59830TyM(interfaceC60165UBv2, c2jq10, 17));
                                            try {
                                                Snapshot snapshotA00 = C58531TMa.A00(TWG.A05, s5mA00);
                                                try {
                                                    if (c2jq10.A01 != 0) {
                                                        if (c11000Sk.A0X) {
                                                            AbstractC11020Sm.A0H("Preparing a composition while composing is not supported");
                                                            throw C0RU.createAndThrow();
                                                        }
                                                        c11000Sk.A0X = true;
                                                        try {
                                                            Object[] objArr4 = c2jq10.A03;
                                                            long[] jArr2 = c2jq10.A02;
                                                            int length2 = jArr2.length - 2;
                                                            if (length2 >= 0) {
                                                                int i18 = 0;
                                                                while (true) {
                                                                    long j2 = jArr2[i18];
                                                                    if ((AbstractC56224RyX.A0M(j2) & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                        int iA062 = 8 - AbstractC56224RyX.A06(i18, length2);
                                                                        for (int i19 = 0; i19 < iA062; i19++) {
                                                                            if ((255 & j2) < 128) {
                                                                                interfaceC60165UBv2.Clb(AbstractC56224RyX.A0g(objArr4, i18, i19));
                                                                            }
                                                                            j2 >>= 8;
                                                                        }
                                                                        if (iA062 != 8) {
                                                                            break;
                                                                        }
                                                                        if (i18 == length2) {
                                                                            break;
                                                                        }
                                                                        i18++;
                                                                    }
                                                                }
                                                            }
                                                            c11000Sk.A0X = z;
                                                        } catch (Throwable th2) {
                                                            c11000Sk.A0X = z;
                                                            throw th2;
                                                        }
                                                    }
                                                    synchronized (c58604TZc.A0A) {
                                                        try {
                                                            C58604TZc.A01(c58604TZc);
                                                            try {
                                                                C42121sv c42121sv2 = c58604TZc.A01;
                                                                c58604TZc.A01 = AbstractC56237Ryl.A03();
                                                                try {
                                                                    C56397S4r c56397S4r = c11000Sk.A0K;
                                                                    if (c56397S4r.A00.A02 != 0) {
                                                                        AbstractC11020Sm.A0H("Expected applyChanges() to have been called");
                                                                        throw C0RU.createAndThrow();
                                                                    }
                                                                    if (c42121sv2.A01 > 0 || !c11000Sk.A0S.isEmpty()) {
                                                                        C11000Sk.A0h(c42121sv2, c11000Sk, null);
                                                                        zA1N = AnonymousClass001.A1N(c56397S4r.A00.A02);
                                                                        if (!zA1N) {
                                                                        }
                                                                    } else {
                                                                        zA1N = false;
                                                                    }
                                                                    C58604TZc.A02(c58604TZc);
                                                                } catch (Throwable th3) {
                                                                    c58604TZc.A01 = c42121sv2;
                                                                    throw th3;
                                                                }
                                                            } catch (Throwable th4) {
                                                                try {
                                                                    Set set3 = c58604TZc.A0B;
                                                                    if (set3.isEmpty()) {
                                                                        throw th4;
                                                                    }
                                                                    C58611TZk c58611TZk = c58604TZc.A09;
                                                                    try {
                                                                        c58611TZk.A03(c11000Sk.A0x(), set3);
                                                                        c58611TZk.A01();
                                                                        c58611TZk.A00();
                                                                        throw th4;
                                                                    } finally {
                                                                    }
                                                                } catch (Throwable th6) {
                                                                    c58604TZc.A3a();
                                                                    throw th6;
                                                                }
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    Recomposer.A04(s5mA00);
                                                    interfaceC60165UBv = null;
                                                    if (zA1N) {
                                                        interfaceC60165UBv = interfaceC60165UBv2;
                                                    }
                                                } finally {
                                                }
                                            } finally {
                                            }
                                        }
                                        if (interfaceC60165UBv != null) {
                                            list5.add(interfaceC60165UBv);
                                        }
                                        c2jq11.A0C(interfaceC60165UBv2);
                                    }
                                    list3.clear();
                                    if (AnonymousClass001.A1N(c2jq10.A01) || c59779TxW.A00 != 0) {
                                        synchronized (obj3) {
                                            List listA00 = Recomposer.A00(recomposer4);
                                            int size2 = listA00.size();
                                            for (int i20 = z; i20 < size2; i20++) {
                                                InterfaceC60165UBv interfaceC60165UBv3 = (InterfaceC60165UBv) listA00.get(i20);
                                                if (!c2jq11.A05(interfaceC60165UBv3)) {
                                                    C58604TZc c58604TZc2 = (C58604TZc) interfaceC60165UBv3;
                                                    if (set2 instanceof C59780TxX) {
                                                        AbstractC56240Ryp abstractC56240Ryp = ((C59780TxX) set2).A00;
                                                        Object[] objArr5 = abstractC56240Ryp.A03;
                                                        long[] jArr3 = abstractC56240Ryp.A02;
                                                        int length3 = jArr3.length - 2;
                                                        if (length3 >= 0) {
                                                            int i21 = 0;
                                                            while (true) {
                                                                long j3 = jArr3[i21];
                                                                if ((AbstractC56224RyX.A0M(j3) & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                    int iA063 = 8 - AbstractC56224RyX.A06(i21, length3);
                                                                    for (int i22 = 0; i22 < iA063; i22++) {
                                                                        if ((255 & j3) < 128) {
                                                                            Object objA0g2 = AbstractC56224RyX.A0g(objArr5, i21, i22);
                                                                            if (c58604TZc2.A05.A06(objA0g2) || c58604TZc2.A04.A06(objA0g2)) {
                                                                                break;
                                                                            }
                                                                        }
                                                                        j3 >>= 8;
                                                                    }
                                                                    if (iA063 != 8) {
                                                                        break;
                                                                    }
                                                                    if (i21 == length3) {
                                                                        break;
                                                                    }
                                                                    i21++;
                                                                }
                                                            }
                                                        }
                                                        z2 = false;
                                                    } else {
                                                        for (Object obj4 : set2) {
                                                            if (c58604TZc2.A05.A06(obj4) || c58604TZc2.A04.A06(obj4)) {
                                                                z2 = true;
                                                            }
                                                        }
                                                        z2 = false;
                                                    }
                                                    if (z2) {
                                                        list3.add(interfaceC60165UBv3);
                                                    }
                                                }
                                            }
                                            int i23 = c59779TxW.A00;
                                            int i24 = 0;
                                            for (int i25 = 0; i25 < i23; i25++) {
                                                InterfaceC60165UBv interfaceC60165UBv4 = (InterfaceC60165UBv) c59779TxW.A01[i25];
                                                if (!c2jq11.A05(interfaceC60165UBv4) && !list3.contains(interfaceC60165UBv4)) {
                                                    list3.add(interfaceC60165UBv4);
                                                    i24++;
                                                } else if (i24 > 0) {
                                                    Object[] objArr6 = c59779TxW.A01;
                                                    objArr6[i25 - i24] = objArr6[i25];
                                                }
                                            }
                                            int i26 = i23 - i24;
                                            C14O.A0O(c59779TxW.A01, i26, i23);
                                            c59779TxW.A00 = i26;
                                        }
                                    }
                                    if (list3.isEmpty()) {
                                        while (true) {
                                            try {
                                                list4.clear();
                                                synchronized (recomposer4.A0A) {
                                                    List list6 = recomposer4.A0F;
                                                    int size3 = list6.size();
                                                    for (int i27 = 0; i27 < size3; i27++) {
                                                        list6.get(i27);
                                                        list4.add(null);
                                                    }
                                                    list6.clear();
                                                }
                                                if (!list4.isEmpty()) {
                                                    HashMap map = new HashMap(list4.size());
                                                    if (0 < list4.size()) {
                                                        list4.get(0);
                                                        throw AnonymousClass001.A0R("getComposition$runtime");
                                                    }
                                                    Iterator itA10 = AnonymousClass001.A10(map);
                                                    while (itA10.hasNext()) {
                                                        Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                                        InterfaceC60165UBv interfaceC60165UBv5 = (InterfaceC60165UBv) entryA13.getKey();
                                                        List list7 = (List) entryA13.getValue();
                                                        C58604TZc c58604TZc3 = (C58604TZc) interfaceC60165UBv5;
                                                        C11000Sk c11000Sk2 = c58604TZc3.A06;
                                                        if (c11000Sk2.A0X) {
                                                            AbstractC11020Sm.A0H("Check failed");
                                                            throw C0RU.createAndThrow();
                                                        }
                                                        S5M s5mA002 = TUt.A00(C59831TyN.A00(interfaceC60165UBv5, 33), new C59830TyM(interfaceC60165UBv5, c2jq10, 17));
                                                        try {
                                                            Snapshot snapshotA002 = C58531TMa.A00(TWG.A05, s5mA002);
                                                            try {
                                                                Object obj5 = recomposer4.A0A;
                                                                synchronized (obj5) {
                                                                    try {
                                                                        arrayListA0r = C18O.A0r(list7);
                                                                        int size4 = list7.size();
                                                                        for (int i28 = 0; i28 < size4; i28++) {
                                                                            list7.get(i28);
                                                                            AbstractC22356AkH.A1V(null, TGD.A00(recomposer4.A02), arrayListA0r);
                                                                        }
                                                                        int size5 = arrayListA0r.size();
                                                                        int i29 = 0;
                                                                        while (true) {
                                                                            if (i29 >= size5) {
                                                                                break;
                                                                            }
                                                                            if (((C03R) arrayListA0r.get(i29)).second == null) {
                                                                                TBY tby2 = recomposer4.A06;
                                                                                if (tby2.A01.A05(null)) {
                                                                                    ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0r);
                                                                                    Iterator it = arrayListA0r.iterator();
                                                                                    while (it.hasNext()) {
                                                                                        C03R c03r = (C03R) it.next();
                                                                                        if (c03r.second == null) {
                                                                                            C42121sv c42121sv3 = tby2.A01;
                                                                                            TGD.A00(c42121sv3);
                                                                                            if (c42121sv3.A01 == 0) {
                                                                                                tby2.A00.A0B();
                                                                                            }
                                                                                        }
                                                                                        arrayListA1R.add(c03r);
                                                                                    }
                                                                                    arrayListA0r = arrayListA1R;
                                                                                }
                                                                            }
                                                                            i29++;
                                                                        }
                                                                    } catch (Throwable th7) {
                                                                        throw th7;
                                                                    }
                                                                }
                                                                int size6 = arrayListA0r.size();
                                                                int i30 = 0;
                                                                while (true) {
                                                                    if (i30 >= size6) {
                                                                        break;
                                                                    }
                                                                    if (((C03R) arrayListA0r.get(i30)).second != null) {
                                                                        break;
                                                                    }
                                                                    i30++;
                                                                }
                                                                if (0 < arrayListA0r.size()) {
                                                                    arrayListA0r.get(0);
                                                                    throw AnonymousClass001.A0R("getComposition$runtime");
                                                                }
                                                                try {
                                                                    try {
                                                                        TUs tUs = c11000Sk2.A0N;
                                                                        C56397S4r c56397S4r2 = c11000Sk2.A0M;
                                                                        C56397S4r c56397S4r3 = tUs.A06;
                                                                        try {
                                                                            tUs.A06 = c56397S4r2;
                                                                            c56397S4r2.A00.A03(C56387S4g.A00);
                                                                            if (0 < arrayListA0r.size()) {
                                                                                break loop3;
                                                                            }
                                                                            tUs.A06.A00.A03(S4T.A00);
                                                                            tUs.A03 = 0;
                                                                            tUs.A03 = 0;
                                                                            tUs.A06 = c56397S4r3;
                                                                            C11000Sk.A0k(c11000Sk2);
                                                                            Recomposer.A04(s5mA002);
                                                                        } catch (Throwable th8) {
                                                                            tUs.A06 = c56397S4r3;
                                                                            throw th8;
                                                                        }
                                                                    } catch (Throwable th9) {
                                                                        try {
                                                                            Set set4 = c58604TZc3.A0B;
                                                                            if (set4.isEmpty()) {
                                                                                throw th9;
                                                                            }
                                                                            C58611TZk c58611TZk2 = c58604TZc3.A09;
                                                                            try {
                                                                                c58611TZk2.A03(c11000Sk2.A0x(), set4);
                                                                                c58611TZk2.A01();
                                                                                c58611TZk2.A00();
                                                                                throw th9;
                                                                            } finally {
                                                                            }
                                                                        } catch (Throwable th10) {
                                                                            c58604TZc3.A3a();
                                                                            throw th10;
                                                                        }
                                                                    }
                                                                } catch (Throwable th11) {
                                                                    C11000Sk.A0j(c11000Sk2);
                                                                    throw th11;
                                                                }
                                                            } finally {
                                                            }
                                                        } finally {
                                                        }
                                                    }
                                                    Iterator it2 = AbstractC12100Xa.A0m(map.keySet()).iterator();
                                                    while (it2.hasNext()) {
                                                        c2jq12.A0A(it2.next());
                                                    }
                                                }
                                            } catch (Throwable th12) {
                                                Recomposer.A03(null, recomposer4, th12);
                                                Recomposer$runRecomposeAndApplyChanges$2.A00(c2jq12, c2jq13, c2jq10, c2jq11, recomposer4, list3, list4, list5);
                                                return c0Es;
                                            }
                                        }
                                    }
                                    z = 0;
                                } catch (Throwable th13) {
                                    try {
                                        Recomposer.A03(null, recomposer4, th13);
                                        Recomposer$runRecomposeAndApplyChanges$2.A00(c2jq12, c2jq13, c2jq10, c2jq11, recomposer4, list3, list4, list5);
                                        list3.clear();
                                        return c0Es;
                                    } catch (Throwable th14) {
                                        list3.clear();
                                        throw th14;
                                    }
                                }
                            }
                        }
                    };
                    this.L$0 = ecc;
                    this.L$1 = listA0t;
                    this.L$2 = listA0t2;
                    this.L$3 = arrayListA0t;
                    this.L$4 = c2jq;
                    this.L$5 = c2jq2;
                    this.L$6 = c2jq3;
                    this.L$7 = c59780TxX;
                    this.L$8 = c2jq4;
                    this.label = 2;
                    c59780TxX = c59780TxX;
                    if (ecc.DLs(this, function1) == c0ay) {
                        return c0ay;
                    }
                    Recomposer recomposer4 = this.this$0;
                    C0WC c0wc2 = Recomposer.A0Q;
                    synchronized (recomposer4.A0A) {
                    }
                }
                synchronized (this.this$0.A0A) {
                }
            }
            objA0F = C0Es.A00;
            c59780TxX = c59780TxX;
            if (objA0F == c0ay) {
            }
            if (Recomposer.A07(this.this$0)) {
            }
            synchronized (this.this$0.A0A) {
            }
        }
    }
}

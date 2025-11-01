package androidx.compose.runtime;

import androidx.compose.runtime.snapshots.Snapshot;
import java.util.Set;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AbstractC43111us;
import p000X.AbstractC56224RyX;
import p000X.AbstractC56240Ryp;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C0RG;
import p000X.C24750yX;
import p000X.C2JQ;
import p000X.C43251vD;
import p000X.C4CZ;
import p000X.C58531TMa;
import p000X.C59831TyN;
import p000X.C59832TyO;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC17470kT;
import p000X.TUt;
import p000X.TWG;
import p000X.U7Z;

@DebugMetadata(m488c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1", m489f = "SnapshotFlow.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, m490l = {143, 147, 170}, m491m = "invokeSuspend", n = {"$this$flow", "readSet", "readObserver", "appliedChanges", "unregisterApplyObserver", "lastValue", "$this$flow", "readSet", "readObserver", "appliedChanges", "unregisterApplyObserver", "lastValue", "found", "$this$flow", "readSet", "readObserver", "appliedChanges", "unregisterApplyObserver", "lastValue"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"})
/* loaded from: classes11.dex */
public final class SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1 extends C0NU implements Function2 {
    public final /* synthetic */ Function0 $block;
    public int I$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(InterfaceC09350Kg interfaceC09350Kg, Function0 function0) {
        super(2, interfaceC09350Kg);
        this.$block = function0;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1 snapshotStateKt__SnapshotFlowKt$snapshotFlow$1 = new SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(interfaceC09350Kg, this.$block);
        snapshotStateKt__SnapshotFlowKt$snapshotFlow$1.L$0 = obj;
        return snapshotStateKt__SnapshotFlowKt$snapshotFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0110, code lost:
    
        if (r3 != 8) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0117, code lost:
    
        r22 = true;
     */
    /* JADX WARN: Path cross not found for [B:22:0x00a7, B:55:0x012c], limit reached: 96 */
    /* JADX WARN: Path cross not found for [B:28:0x00ca, B:48:0x011c], limit reached: 96 */
    /* JADX WARN: Path cross not found for [B:34:0x00e9, B:43:0x0112], limit reached: 96 */
    /* JADX WARN: Path cross not found for [B:48:0x011c, B:28:0x00ca], limit reached: 96 */
    /* JADX WARN: Path cross not found for [B:55:0x012c, B:22:0x00a7], limit reached: 96 */
    /* JADX WARN: Path cross not found for [B:61:0x014f, B:22:0x00a7], limit reached: 96 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ca A[Catch: all -> 0x017d, TryCatch #4 {all -> 0x017d, blocks: (B:25:0x00c3, B:26:0x00c6, B:28:0x00ca, B:31:0x00d8, B:38:0x00fe, B:41:0x010b, B:44:0x0114, B:49:0x011d, B:52:0x0126, B:22:0x00a7, B:55:0x012c, B:59:0x0146, B:61:0x014f, B:68:0x016e, B:75:0x017c, B:21:0x00a4, B:14:0x0075, B:18:0x008c, B:74:0x0179, B:15:0x007f, B:17:0x0089, B:71:0x0174, B:72:0x0177, B:16:0x0085, B:56:0x0139, B:58:0x0143, B:65:0x0169, B:66:0x016c, B:57:0x013f), top: B:86:0x000f, inners: #1, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x012c A[Catch: all -> 0x017d, TRY_LEAVE, TryCatch #4 {all -> 0x017d, blocks: (B:25:0x00c3, B:26:0x00c6, B:28:0x00ca, B:31:0x00d8, B:38:0x00fe, B:41:0x010b, B:44:0x0114, B:49:0x011d, B:52:0x0126, B:22:0x00a7, B:55:0x012c, B:59:0x0146, B:61:0x014f, B:68:0x016e, B:75:0x017c, B:21:0x00a4, B:14:0x0075, B:18:0x008c, B:74:0x0179, B:15:0x007f, B:17:0x0089, B:71:0x0174, B:72:0x0177, B:16:0x0085, B:56:0x0139, B:58:0x0143, B:65:0x0169, B:66:0x016c, B:57:0x013f), top: B:86:0x000f, inners: #1, #3 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x012a -> B:22:0x00a7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x014d -> B:22:0x00a7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:63:0x0165 -> B:22:0x00a7). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        U7Z u7zA01;
        InterfaceC17470kT interfaceC17470kT;
        C2JQ c2jqA04;
        Function1 function1A00;
        C4CZ c4czA00;
        Snapshot snapshotA00;
        Object objInvoke;
        int i;
        Set set;
        Object objDG8;
        Object objClB = obj;
        C0AY c0ay = C0AY.A02;
        int i2 = this.label;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 == 2) {
                        i = this.I$0;
                        objInvoke = this.L$5;
                        u7zA01 = (U7Z) this.L$4;
                        c4czA00 = (C4CZ) this.L$3;
                        function1A00 = (Function1) this.L$2;
                        c2jqA04 = (C2JQ) this.L$1;
                        interfaceC17470kT = (InterfaceC17470kT) this.L$0;
                        C0AX.A01(objClB);
                        set = (Set) objClB;
                        do {
                            if (i == 0) {
                                Object[] objArr = c2jqA04.A03;
                                long[] jArr = c2jqA04.A02;
                                int length = jArr.length - 2;
                                boolean z = false;
                                if (length >= 0) {
                                    int i3 = 0;
                                    while (true) {
                                        long j = jArr[i3];
                                        if ((AbstractC56224RyX.A0M(j) & (-9187201950435737472L)) != -9187201950435737472L) {
                                            int iA06 = 8 - AbstractC56224RyX.A06(i3, length);
                                            int i4 = 0;
                                            while (true) {
                                                if (i4 < iA06) {
                                                    if ((255 & j) < 128 && set.contains(AbstractC56224RyX.A0g(objArr, i3, i4))) {
                                                        break;
                                                    }
                                                    j >>= 8;
                                                    i4++;
                                                } else {
                                                    break;
                                                }
                                            }
                                        }
                                        if (i3 == length) {
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                i = 0;
                                if (z) {
                                }
                                objDG8 = c4czA00.DG8();
                                if (objDG8 instanceof C43251vD) {
                                    objDG8 = null;
                                }
                                set = (Set) objDG8;
                            }
                            i = 1;
                            objDG8 = c4czA00.DG8();
                            if (objDG8 instanceof C43251vD) {
                            }
                            set = (Set) objDG8;
                        } while (set != null);
                        if (i != 0) {
                            c2jqA04.A06();
                            Snapshot snapshotA05 = TWG.A00().A05(function1A00);
                            Function0 function0 = this.$block;
                            try {
                                try {
                                    Object objInvoke2 = function0.invoke();
                                    snapshotA05.A0A();
                                    if (!C24750yX.areEqual(objInvoke2, objInvoke)) {
                                        this.L$0 = interfaceC17470kT;
                                        this.L$1 = c2jqA04;
                                        this.L$2 = function1A00;
                                        this.L$3 = c4czA00;
                                        this.L$4 = u7zA01;
                                        this.L$5 = objInvoke2;
                                        this.label = 3;
                                        if (interfaceC17470kT.emit(objInvoke2, this) != c0ay) {
                                            objInvoke = objInvoke2;
                                        }
                                        return c0ay;
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                                snapshotA00 = C58531TMa.A00(TWG.A05, snapshotA05);
                            } catch (Throwable th2) {
                                snapshotA05.A0A();
                                throw th2;
                            }
                        }
                    } else if (i2 != 3) {
                        throw AnonymousClass001.A0N();
                    }
                }
                objInvoke = this.L$5;
                u7zA01 = (U7Z) this.L$4;
                c4czA00 = (C4CZ) this.L$3;
                function1A00 = (Function1) this.L$2;
                c2jqA04 = (C2JQ) this.L$1;
                interfaceC17470kT = (InterfaceC17470kT) this.L$0;
                C0AX.A01(objClB);
            } else {
                C0AX.A01(objClB);
                interfaceC17470kT = (InterfaceC17470kT) this.L$0;
                c2jqA04 = AbstractC56240Ryp.A04();
                function1A00 = C59831TyN.A00(c2jqA04, 35);
                c4czA00 = AbstractC43111us.A00(C0RG.A00, Integer.MAX_VALUE);
                u7zA01 = TUt.A01(new C59832TyO(c4czA00, 5));
                Snapshot snapshotA052 = TWG.A00().A05(function1A00);
                Function0 function02 = this.$block;
                try {
                    C58531TMa c58531TMa = TWG.A05;
                    snapshotA00 = C58531TMa.A00(c58531TMa, snapshotA052);
                    try {
                        objInvoke = function02.invoke();
                        snapshotA052.A0A();
                        this.L$0 = interfaceC17470kT;
                        this.L$1 = c2jqA04;
                        this.L$2 = function1A00;
                        this.L$3 = c4czA00;
                        this.L$4 = u7zA01;
                        this.L$5 = objInvoke;
                        this.label = 1;
                        if (interfaceC17470kT.emit(objInvoke, this) == c0ay) {
                            return c0ay;
                        }
                    } finally {
                        c58531TMa.A02(snapshotA00);
                    }
                } catch (Throwable th3) {
                    snapshotA052.A0A();
                    throw th3;
                }
            }
            this.L$0 = interfaceC17470kT;
            this.L$1 = c2jqA04;
            this.L$2 = function1A00;
            this.L$3 = c4czA00;
            this.L$4 = u7zA01;
            this.L$5 = objInvoke;
            this.I$0 = 0;
            this.label = 2;
            objClB = c4czA00.ClB(this);
            if (objClB != c0ay) {
                i = 0;
                set = (Set) objClB;
                do {
                    if (i == 0) {
                    }
                    i = 1;
                    objDG8 = c4czA00.DG8();
                    if (objDG8 instanceof C43251vD) {
                    }
                    set = (Set) objDG8;
                } while (set != null);
                if (i != 0) {
                }
                this.L$0 = interfaceC17470kT;
                this.L$1 = c2jqA04;
                this.L$2 = function1A00;
                this.L$3 = c4czA00;
                this.L$4 = u7zA01;
                this.L$5 = objInvoke;
                this.I$0 = 0;
                this.label = 2;
                objClB = c4czA00.ClB(this);
                if (objClB != c0ay) {
                }
            }
            return c0ay;
        } catch (Throwable th4) {
            u7zA01.dispose();
            throw th4;
        }
    }
}

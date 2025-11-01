package p000X;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

@DebugMetadata(m488c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", m489f = "Combine.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, m490l = {51, 73, 76}, m491m = "invokeSuspend", n = {"latestValues", "resultChannel", "lastReceivedEpoch", "remainingAbsentValues", "currentEpoch", "latestValues", "resultChannel", "lastReceivedEpoch", "remainingAbsentValues", "currentEpoch", "latestValues", "resultChannel", "lastReceivedEpoch", "remainingAbsentValues", "currentEpoch"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1"})
/* renamed from: X.0BG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0BG extends C0NU implements Function2 {
    public final /* synthetic */ Function0 $arrayFactory;
    public final /* synthetic */ InterfaceC17500kW[] $flows;
    public final /* synthetic */ InterfaceC17470kT $this_combineInternal;
    public final /* synthetic */ Function3 $transform;
    public int I$0;
    public int I$1;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BG(InterfaceC09350Kg interfaceC09350Kg, Function0 function0, Function3 function3, InterfaceC17470kT interfaceC17470kT, InterfaceC17500kW[] interfaceC17500kWArr) {
        super(2, interfaceC09350Kg);
        this.$flows = interfaceC17500kWArr;
        this.$arrayFactory = function0;
        this.$transform = function3;
        this.$this_combineInternal = interfaceC17470kT;
    }

    public static /* synthetic */ C43121ut A00(int i) {
        return AbstractC43111us.A00(C0RG.A00, i);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C0BG c0bg = new C0BG(interfaceC09350Kg, this.$arrayFactory, this.$transform, this.$this_combineInternal, this.$flows);
        c0bg.L$0 = obj;
        return c0bg;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C0BG) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0024, code lost:
    
        if (r2 != 0) goto L9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ac A[LOOP:0: B:32:0x00ac->B:52:?, LOOP_START, PHI: r0 r2
      0x00ac: PHI (r0v7 X.0BU) = (r0v6 X.0BU), (r0v14 X.0BU) binds: [B:29:0x00a7, B:52:?] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r2v2 int) = (r2v1 int), (r2v3 int) binds: [B:29:0x00a7, B:52:?] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cf  */
    /* JADX WARN: Type inference failed for: r12v0, types: [X.1uq, X.1ut] */
    /* JADX WARN: Type inference failed for: r12v1, types: [X.4CZ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v2, types: [X.4CZ, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v6, types: [X.4CZ] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00eb -> B:9:0x0024). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x0107 -> B:9:0x0024). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int length;
        Object[] objArr;
        ?? A00;
        int i;
        byte[] bArr;
        Object objClE;
        C0BU c0bu;
        C0AY c0ay = C0AY.A02;
        int i2 = this.label;
        if (i2 == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            C4D0 c4d0 = (C4D0) this.L$0;
            length = this.$flows.length;
            if (length != 0) {
                objArr = new Object[length];
                Arrays.fill(objArr, 0, length, AbstractC07280Ac.A02);
                A00 = A00(length);
                AtomicInteger atomicInteger = new AtomicInteger(length);
                i = 0;
                int i3 = 0;
                do {
                    AbstractC42681u7.A02(null, null, new C0BL(atomicInteger, null, A00, this.$flows, i3), c4d0, 3);
                    i3++;
                } while (i3 < length);
                bArr = new byte[length];
            }
            return C0Es.A00;
        }
        if (i2 == 1) {
            i = this.I$1;
            length = this.I$0;
            bArr = (byte[]) this.L$2;
            C4CZ c4cz = (C4CZ) this.L$1;
            objArr = (Object[]) this.L$0;
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            objClE = ((C43241vC) obj).A03();
            A00 = c4cz;
            c0bu = (C0BU) C43241vC.A00(objClE);
            if (c0bu != null) {
                while (true) {
                    int i4 = c0bu.A00;
                    Object obj2 = objArr[i4];
                    objArr[i4] = c0bu.A01;
                    if (obj2 == AbstractC07280Ac.A02) {
                        length--;
                    }
                    if (bArr[i4] != i) {
                        bArr[i4] = (byte) i;
                        c0bu = (C0BU) C43241vC.A00(A00.DG8());
                        if (c0bu == null) {
                            if (length == 0) {
                            }
                        }
                    } else if (length == 0) {
                        Object objInvoke = this.$arrayFactory.invoke();
                        if (objInvoke == null) {
                            Function3 function3 = this.$transform;
                            InterfaceC17470kT interfaceC17470kT = this.$this_combineInternal;
                            this.L$0 = objArr;
                            this.L$1 = A00;
                            this.L$2 = bArr;
                            this.I$0 = length;
                            this.I$1 = i;
                            this.label = 2;
                            if (function3.invoke(interfaceC17470kT, objArr, this) == c0ay) {
                                return c0ay;
                            }
                        } else {
                            System.arraycopy(objArr, 0, objInvoke, 0, objArr.length);
                            Function3 function32 = this.$transform;
                            InterfaceC17470kT interfaceC17470kT2 = this.$this_combineInternal;
                            this.L$0 = objArr;
                            this.L$1 = A00;
                            this.L$2 = bArr;
                            this.I$0 = length;
                            this.I$1 = i;
                            this.label = 3;
                            if (function32.invoke(interfaceC17470kT2, objInvoke, this) == c0ay) {
                                return c0ay;
                            }
                        }
                    }
                }
            }
            return C0Es.A00;
        }
        if (i2 == 2) {
            i = this.I$1;
            length = this.I$0;
            bArr = (byte[]) this.L$2;
            A00 = (C4CZ) this.L$1;
            objArr = (Object[]) this.L$0;
            A00 = A00;
            if (obj instanceof C0AK) {
            }
        } else {
            if (i2 != 3) {
                throw AnonymousClass001.A0N();
            }
            i = this.I$1;
            length = this.I$0;
            bArr = (byte[]) this.L$2;
            C4CZ c4cz2 = (C4CZ) this.L$1;
            objArr = (Object[]) this.L$0;
            A00 = c4cz2;
        }
        C0AX.A01(obj);
        i = (byte) (i + 1);
        this.L$0 = objArr;
        this.L$1 = A00;
        this.L$2 = bArr;
        this.I$0 = length;
        this.I$1 = i;
        this.label = 1;
        objClE = A00.ClE(this);
        A00 = A00;
        if (objClE == c0ay) {
            return c0ay;
        }
        c0bu = (C0BU) C43241vC.A00(objClE);
        if (c0bu != null) {
        }
        return C0Es.A00;
    }
}

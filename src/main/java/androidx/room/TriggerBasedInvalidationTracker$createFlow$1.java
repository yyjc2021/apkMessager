package androidx.room;

import androidx.room.util.DBUtil__DBUtil_androidKt;
import java.util.ArrayList;
import java.util.Set;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC061004r;
import p000X.AbstractC12100Xa;
import p000X.AbstractC42681u7;
import p000X.AnonymousClass001;
import p000X.C03G;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C186458q2;
import p000X.C20440pp;
import p000X.C79B;
import p000X.C8q5;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC09530Lf;
import p000X.InterfaceC17470kT;

@DebugMetadata(m488c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1", m489f = "InvalidationTracker.kt", i = {0, 1}, m490l = {233, 233, 237}, m491m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
/* loaded from: classes4.dex */
public final class TriggerBasedInvalidationTracker$createFlow$1 extends C0NU implements Function2 {
    public final /* synthetic */ boolean $emitInitialState;
    public final /* synthetic */ String[] $resolvedTableNames;
    public final /* synthetic */ int[] $tableIds;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ TriggerBasedInvalidationTracker this$0;

    /* renamed from: androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2 */
    public final class C00632 implements InterfaceC17470kT {
        public final /* synthetic */ C03G A00;
        public final /* synthetic */ InterfaceC17470kT A01;
        public final /* synthetic */ boolean A02;
        public final /* synthetic */ int[] A03;
        public final /* synthetic */ String[] A04;

        public C00632(C03G c03g, InterfaceC17470kT interfaceC17470kT, int[] iArr, String[] strArr, boolean z) {
            this.A00 = c03g;
            this.A02 = z;
            this.A01 = interfaceC17470kT;
            this.A04 = strArr;
            this.A03 = iArr;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x005d A[RETURN] */
        @Override // p000X.InterfaceC17470kT
        /* renamed from: A00, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object emit(InterfaceC09350Kg interfaceC09350Kg, int[] iArr) {
            C186458q2 c186458q2;
            InterfaceC17470kT interfaceC17470kT;
            Set setA0x;
            C00632 c00632;
            Object obj;
            int i = 0;
            if (C186458q2.A00(0, interfaceC09350Kg)) {
                c186458q2 = (C186458q2) interfaceC09350Kg;
                int i2 = c186458q2.A00;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c186458q2.A00 = i2 - Integer.MIN_VALUE;
                } else {
                    c186458q2 = new C186458q2(this, interfaceC09350Kg, 0);
                }
            }
            Object obj2 = c186458q2.A03;
            C0AY c0ay = C0AY.A02;
            int i3 = c186458q2.A00;
            if (i3 == 0) {
                if (obj2 instanceof C0AK) {
                    C0AX.A01(obj2);
                }
                Object obj3 = this.A00.element;
                if (obj3 == null) {
                    if (this.A02) {
                        interfaceC17470kT = this.A01;
                        setA0x = AbstractC061004r.A0G(this.A04);
                        c186458q2.A01 = this;
                        c186458q2.A02 = iArr;
                        c186458q2.A00 = 1;
                        if (interfaceC17470kT.emit(setA0x, c186458q2) == c0ay) {
                            return c0ay;
                        }
                    }
                    c00632 = this;
                    obj = iArr;
                } else {
                    String[] strArr = this.A04;
                    int[] iArr2 = this.A03;
                    ArrayList arrayList = new ArrayList();
                    int length = strArr.length;
                    int i4 = 0;
                    while (i < length) {
                        String str = strArr[i];
                        int i5 = i4 + 1;
                        int i6 = iArr2[i4];
                        if (((int[]) obj3)[i6] != iArr[i6]) {
                            arrayList.add(str);
                        }
                        i++;
                        i4 = i5;
                    }
                    if (!arrayList.isEmpty()) {
                        interfaceC17470kT = this.A01;
                        setA0x = AbstractC12100Xa.A0x(arrayList);
                        c186458q2.A01 = this;
                        c186458q2.A02 = iArr;
                        c186458q2.A00 = 2;
                        if (interfaceC17470kT.emit(setA0x, c186458q2) == c0ay) {
                        }
                    }
                    c00632 = this;
                    obj = iArr;
                }
            } else {
                if (i3 != 1 && i3 != 2) {
                    throw AnonymousClass001.A0N();
                }
                Object obj4 = c186458q2.A02;
                c00632 = (C00632) c186458q2.A01;
                C0AX.A01(obj2);
                obj = obj4;
            }
            c00632.A00.element = obj;
            return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$createFlow$1(TriggerBasedInvalidationTracker triggerBasedInvalidationTracker, InterfaceC09350Kg interfaceC09350Kg, int[] iArr, String[] strArr, boolean z) {
        super(2, interfaceC09350Kg);
        this.this$0 = triggerBasedInvalidationTracker;
        this.$tableIds = iArr;
        this.$emitInitialState = z;
        this.$resolvedTableNames = strArr;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        TriggerBasedInvalidationTracker$createFlow$1 triggerBasedInvalidationTracker$createFlow$1 = new TriggerBasedInvalidationTracker$createFlow$1(this.this$0, interfaceC09350Kg, this.$tableIds, this.$resolvedTableNames, this.$emitInitialState);
        triggerBasedInvalidationTracker$createFlow$1.L$0 = obj;
        return triggerBasedInvalidationTracker$createFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((TriggerBasedInvalidationTracker$createFlow$1) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007d A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC17470kT interfaceC17470kT;
        C8q5 c8q5;
        ObservedTableVersions observedTableVersions;
        C00632 c00632;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        try {
            if (i == 0) {
                if (obj instanceof C0AK) {
                    C0AX.A01(obj);
                }
                interfaceC17470kT = (InterfaceC17470kT) this.L$0;
                if (this.this$0.A01.A00(this.$tableIds)) {
                    C79B c79b = this.this$0.A03;
                    this.L$0 = interfaceC17470kT;
                    this.label = 1;
                    obj = DBUtil__DBUtil_androidKt.A03(c79b, this, false);
                    if (obj == c0ay) {
                        return c0ay;
                    }
                    c8q5 = new C8q5(this.this$0, null, 1);
                    this.L$0 = interfaceC17470kT;
                    this.label = 2;
                    if (AbstractC42681u7.A00(this, (InterfaceC09530Lf) obj, c8q5) == c0ay) {
                    }
                }
                C03G c03g = new C03G();
                observedTableVersions = this.this$0.A02;
                boolean z = this.$emitInitialState;
                c00632 = new C00632(c03g, interfaceC17470kT, this.$tableIds, this.$resolvedTableNames, z);
                this.L$0 = null;
                this.label = 3;
                if (observedTableVersions.A00(this, c00632) == c0ay) {
                }
            } else if (i == 1) {
                interfaceC17470kT = (InterfaceC17470kT) this.L$0;
                C0AX.A01(obj);
                c8q5 = new C8q5(this.this$0, null, 1);
                this.L$0 = interfaceC17470kT;
                this.label = 2;
                if (AbstractC42681u7.A00(this, (InterfaceC09530Lf) obj, c8q5) == c0ay) {
                    return c0ay;
                }
                C03G c03g2 = new C03G();
                observedTableVersions = this.this$0.A02;
                boolean z2 = this.$emitInitialState;
                c00632 = new C00632(c03g2, interfaceC17470kT, this.$tableIds, this.$resolvedTableNames, z2);
                this.L$0 = null;
                this.label = 3;
                if (observedTableVersions.A00(this, c00632) == c0ay) {
                }
            } else if (i == 2) {
                interfaceC17470kT = (InterfaceC17470kT) this.L$0;
                C0AX.A01(obj);
                C03G c03g22 = new C03G();
                observedTableVersions = this.this$0.A02;
                boolean z22 = this.$emitInitialState;
                c00632 = new C00632(c03g22, interfaceC17470kT, this.$tableIds, this.$resolvedTableNames, z22);
                this.L$0 = null;
                this.label = 3;
                if (observedTableVersions.A00(this, c00632) == c0ay) {
                    return c0ay;
                }
            } else {
                if (i != 3) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
            }
            throw new C20440pp();
        } catch (Throwable th) {
            this.this$0.A01.A01(this.$tableIds);
            throw th;
        }
    }
}

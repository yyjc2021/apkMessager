package androidx.compose.runtime.snapshots;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0PY;
import p000X.C0V6;
import p000X.C59569Tsc;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "androidx.compose.runtime.snapshots.SnapshotIdSet$iterator$1", m489f = "SnapshotIdSet.kt", i = {0, 0, 1, 1, 2, 2}, m490l = {252, 256, 263}, m491m = "invokeSuspend", n = {"$this$sequence", "$this$forEach$iv", "$this$sequence", "index", "$this$sequence", "index"}, s = {"L$0", "L$1", "L$0", "I$0", "L$0", "I$0"})
/* loaded from: classes11.dex */
public final class SnapshotIdSet$iterator$1 extends C0V6 implements Function2 {
    public int I$0;
    public int I$1;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public int label;
    public final /* synthetic */ C59569Tsc this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnapshotIdSet$iterator$1(C59569Tsc c59569Tsc, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.this$0 = c59569Tsc;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        SnapshotIdSet$iterator$1 snapshotIdSet$iterator$1 = new SnapshotIdSet$iterator$1(this.this$0, interfaceC09350Kg);
        snapshotIdSet$iterator$1.L$0 = obj;
        return snapshotIdSet$iterator$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((SnapshotIdSet$iterator$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00be, code lost:
    
        if (r10 >= 64) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0023, code lost:
    
        if (r9 >= 64) goto L41;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c9  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002e -> B:8:0x0021). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0049 -> B:8:0x0021). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0072 -> B:23:0x0084). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0099 -> B:33:0x00bc). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00b0 -> B:33:0x00bc). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0PY c0py;
        long[] jArr;
        int length;
        int i;
        int i2;
        int i3;
        C0AY c0ay = C0AY.A02;
        int i4 = this.label;
        if (i4 == 0) {
            C0AX.A01(obj);
            c0py = (C0PY) this.L$0;
            jArr = this.this$0.A03;
            if (jArr != null) {
                length = jArr.length;
                i = 0;
                if (i < length) {
                }
            }
            if (this.this$0.A01 != 0) {
            }
            if (this.this$0.A02 != 0) {
            }
            return C0Es.A00;
        }
        if (i4 == 1) {
            length = this.I$1;
            i = this.I$0;
            jArr = (long[]) this.L$1;
            c0py = (C0PY) this.L$0;
            C0AX.A01(obj);
            i++;
            if (i < length) {
                Long l = new Long(jArr[i]);
                this.L$0 = c0py;
                this.L$1 = jArr;
                this.I$0 = i;
                this.I$1 = length;
                this.label = 1;
                if (c0py.A00(l, this) == c0ay) {
                    return c0ay;
                }
                i++;
                if (i < length) {
                }
            }
            if (this.this$0.A01 != 0) {
                i2 = 0;
                C59569Tsc c59569Tsc = this.this$0;
                if ((c59569Tsc.A01 & (1 << i2)) != 0) {
                    Long l2 = new Long(c59569Tsc.A00 + i2);
                    this.L$0 = c0py;
                    this.L$1 = null;
                    this.I$0 = i2;
                    this.label = 2;
                    if (c0py.A00(l2, this) == c0ay) {
                        return c0ay;
                    }
                }
                i2++;
            }
            if (this.this$0.A02 != 0) {
                i3 = 0;
                C59569Tsc c59569Tsc2 = this.this$0;
                if ((c59569Tsc2.A02 & (1 << i3)) != 0) {
                    Long l3 = new Long(c59569Tsc2.A00 + i3 + 64);
                    this.L$0 = c0py;
                    this.L$1 = null;
                    this.I$0 = i3;
                    this.label = 3;
                    if (c0py.A00(l3, this) == c0ay) {
                        return c0ay;
                    }
                }
                i3++;
            }
            return C0Es.A00;
        }
        if (i4 == 2) {
            i2 = this.I$0;
            c0py = (C0PY) this.L$0;
            C0AX.A01(obj);
            i2++;
        } else {
            if (i4 != 3) {
                throw AnonymousClass001.A0N();
            }
            i3 = this.I$0;
            c0py = (C0PY) this.L$0;
            C0AX.A01(obj);
            i3++;
        }
    }
}

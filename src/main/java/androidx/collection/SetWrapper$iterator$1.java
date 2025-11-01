package androidx.collection;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC56240Ryp;
import p000X.AnonymousClass001;
import p000X.C0AK;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0PY;
import p000X.C0V6;
import p000X.C81863qz;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "androidx.collection.SetWrapper$iterator$1", m489f = "ScatterSet.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, m490l = {1153}, m491m = "invokeSuspend", n = {"$this$iterator", "elements$iv", "m$iv$iv", "lastIndex$iv$iv", "i$iv$iv", "slot$iv$iv", "bitCount$iv$iv", "j$iv$iv"}, s = {"L$0", "L$1", "L$2", "I$0", "I$1", "J$0", "I$2", "I$3"})
/* loaded from: classes10.dex */
public final class SetWrapper$iterator$1 extends C0V6 implements Function2 {
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ C81863qz this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetWrapper$iterator$1(C81863qz c81863qz, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.this$0 = c81863qz;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        SetWrapper$iterator$1 setWrapper$iterator$1 = new SetWrapper$iterator$1(this.this$0, interfaceC09350Kg);
        setWrapper$iterator$1.L$0 = obj;
        return setWrapper$iterator$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((SetWrapper$iterator$1) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0092  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0039 -> B:8:0x002c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0056 -> B:8:0x002c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0082 -> B:25:0x0090). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0084 -> B:9:0x002f). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0PY c0py;
        Object[] objArr;
        long[] jArr;
        int length;
        int i;
        long j;
        C0AY c0ay = C0AY.A02;
        int i2 = this.label;
        if (i2 == 0) {
            if (obj instanceof C0AK) {
                C0AX.A01(obj);
            }
            c0py = (C0PY) this.L$0;
            AbstractC56240Ryp abstractC56240Ryp = this.this$0.A00;
            objArr = abstractC56240Ryp.A03;
            jArr = abstractC56240Ryp.A02;
            length = jArr.length - 2;
            if (length >= 0) {
                i = 0;
                j = jArr[i];
                if (((((-1) ^ j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                }
                if (i != length) {
                }
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        int i3 = this.I$3;
        int i4 = this.I$2;
        j = this.J$0;
        i = this.I$1;
        length = this.I$0;
        jArr = (long[]) this.L$2;
        objArr = (Object[]) this.L$1;
        c0py = (C0PY) this.L$0;
        if (obj instanceof C0AK) {
            C0AX.A01(obj);
        }
        j >>= 8;
        i3++;
        if (i3 < i4) {
            if (i4 == 8) {
                if (i != length) {
                    i++;
                    j = jArr[i];
                    if (((((-1) ^ j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        i4 = 8 - (((i - length) ^ (-1)) >>> 31);
                        i3 = 0;
                        if (i3 < i4) {
                            if ((255 & j) < 128) {
                                Object obj2 = objArr[(i << 3) + i3];
                                this.L$0 = c0py;
                                this.L$1 = objArr;
                                this.L$2 = jArr;
                                this.I$0 = length;
                                this.I$1 = i;
                                this.J$0 = j;
                                this.I$2 = i4;
                                this.I$3 = i3;
                                this.label = 1;
                                if (c0py.A00(obj2, this) == c0ay) {
                                    return c0ay;
                                }
                            }
                            j >>= 8;
                            i3++;
                            if (i3 < i4) {
                            }
                        }
                    }
                    if (i != length) {
                    }
                }
            }
            return C0Es.A00;
        }
    }
}

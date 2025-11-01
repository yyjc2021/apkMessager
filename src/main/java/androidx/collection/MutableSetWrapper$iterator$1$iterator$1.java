package androidx.collection;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0PY;
import p000X.C0V6;
import p000X.C18P;
import p000X.C2JQ;
import p000X.C56377S3w;
import p000X.InterfaceC09350Kg;
import p000X.RXW;

@DebugMetadata(m488c = "androidx.collection.MutableSetWrapper$iterator$1$iterator$1", m489f = "ScatterSet.kt", i = {0, 0, 0, 0, 0, 0, 0}, m490l = {1188}, m491m = "invokeSuspend", n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, s = {"L$0", "L$3", "I$0", "I$1", "J$0", "I$2", "I$3"})
/* loaded from: classes10.dex */
public final class MutableSetWrapper$iterator$1$iterator$1 extends C0V6 implements Function2 {
    public int I$0;
    public int I$1;
    public int I$2;
    public int I$3;
    public long J$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ C56377S3w this$0;
    public final /* synthetic */ RXW this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutableSetWrapper$iterator$1$iterator$1(C56377S3w c56377S3w, RXW rxw, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.this$0 = c56377S3w;
        this.this$1 = rxw;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        MutableSetWrapper$iterator$1$iterator$1 mutableSetWrapper$iterator$1$iterator$1 = new MutableSetWrapper$iterator$1$iterator$1(this.this$0, this.this$1, interfaceC09350Kg);
        mutableSetWrapper$iterator$1$iterator$1.L$0 = obj;
        return mutableSetWrapper$iterator$1$iterator$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MutableSetWrapper$iterator$1$iterator$1) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x005c -> B:6:0x0028). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0083 -> B:21:0x0093). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0085 -> B:7:0x002d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:9:0x0037 -> B:6:0x0028). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0PY c0py;
        C56377S3w c56377S3w;
        RXW rxw;
        long[] jArr;
        int length;
        int i;
        long j;
        C0AY c0ay = C0AY.A02;
        int i2 = this.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            c0py = (C0PY) this.L$0;
            c56377S3w = this.this$0;
            C2JQ c2jq = c56377S3w.A00;
            rxw = this.this$1;
            jArr = c2jq.A02;
            length = jArr.length - 2;
            if (length >= 0) {
                i = 0;
                j = jArr[i];
                if ((C18P.A0C(j) & j & (-9187201950435737472L)) != -9187201950435737472L) {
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
        jArr = (long[]) this.L$3;
        c56377S3w = (C56377S3w) this.L$2;
        rxw = (RXW) this.L$1;
        c0py = (C0PY) this.L$0;
        C0AX.A01(obj);
        j >>= 8;
        i3++;
        if (i3 < i4) {
            if (i4 == 8) {
                if (i != length) {
                    i++;
                    j = jArr[i];
                    if ((C18P.A0C(j) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                        i4 = 8 - (((i - length) ^ (-1)) >>> 31);
                        i3 = 0;
                        if (i3 < i4) {
                            if ((j & 255) < 128) {
                                int i5 = (i << 3) + i3;
                                rxw.A00 = i5;
                                Object obj2 = c56377S3w.A00.A03[i5];
                                this.L$0 = c0py;
                                this.L$1 = rxw;
                                this.L$2 = c56377S3w;
                                this.L$3 = jArr;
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

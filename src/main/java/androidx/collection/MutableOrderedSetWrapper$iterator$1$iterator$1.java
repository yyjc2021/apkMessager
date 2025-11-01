package androidx.collection;

import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0PY;
import p000X.C0V6;
import p000X.C51394OsQ;
import p000X.C51395OsR;
import p000X.InterfaceC09350Kg;
import p000X.RXW;

@DebugMetadata(m488c = "androidx.collection.MutableOrderedSetWrapper$iterator$1$iterator$1", m489f = "OrderedScatterSet.kt", i = {0, 0, 0}, m490l = {1489}, m491m = "invokeSuspend", n = {"$this$iterator", "nodes$iv", "previousNode$iv"}, s = {"L$0", "L$3", "I$0"})
/* loaded from: classes10.dex */
public final class MutableOrderedSetWrapper$iterator$1$iterator$1 extends C0V6 implements Function2 {
    public int I$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ C51395OsR this$0;
    public final /* synthetic */ RXW this$1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MutableOrderedSetWrapper$iterator$1$iterator$1(C51395OsR c51395OsR, RXW rxw, InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.this$0 = c51395OsR;
        this.this$1 = rxw;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        MutableOrderedSetWrapper$iterator$1$iterator$1 mutableOrderedSetWrapper$iterator$1$iterator$1 = new MutableOrderedSetWrapper$iterator$1$iterator$1(this.this$0, this.this$1, interfaceC09350Kg);
        mutableOrderedSetWrapper$iterator$1$iterator$1.L$0 = obj;
        return mutableOrderedSetWrapper$iterator$1$iterator$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MutableOrderedSetWrapper$iterator$1$iterator$1) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        C0PY c0py;
        C51395OsR c51395OsR;
        RXW rxw;
        long[] jArr;
        int i;
        C0AY c0ay = C0AY.A02;
        int i2 = this.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            c0py = (C0PY) this.L$0;
            c51395OsR = this.this$0;
            C51394OsQ c51394OsQ = c51395OsR.A00;
            rxw = this.this$1;
            jArr = c51394OsQ.A05;
            i = c51394OsQ.A03;
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            i = this.I$0;
            jArr = (long[]) this.L$3;
            c51395OsR = (C51395OsR) this.L$2;
            rxw = (RXW) this.L$1;
            c0py = (C0PY) this.L$0;
            C0AX.A01(obj);
        }
        while (i != Integer.MAX_VALUE) {
            int i3 = (int) ((jArr[i] >> 31) & 2147483647L);
            rxw.A00 = i;
            Object obj2 = c51395OsR.A00.A06[i];
            this.L$0 = c0py;
            this.L$1 = rxw;
            this.L$2 = c51395OsR;
            this.L$3 = jArr;
            this.I$0 = i3;
            this.label = 1;
            if (c0py.A00(obj2, this) == c0ay) {
                return c0ay;
            }
            i = i3;
        }
        return C0Es.A00;
    }
}

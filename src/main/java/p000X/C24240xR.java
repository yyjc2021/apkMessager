package p000X;

import com.mapbox.mapboxsdk.C0424R;
import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

@DebugMetadata(m488c = "kotlin.collections.SlidingWindowKt$windowedIterator$1", m489f = "SlidingWindow.kt", i = {0, 0, 0, 2, 2, 3, 3}, m490l = {34, C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures, 49, 55, 58}, m491m = "invokeSuspend", n = {"$this$iterator", "buffer", "gap", "$this$iterator", "buffer", "$this$iterator", "buffer"}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$0", "L$1"})
/* renamed from: X.0xR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C24240xR extends C0V6 implements Function2 {
    public final /* synthetic */ Iterator $iterator;
    public final /* synthetic */ boolean $partialWindows;
    public final /* synthetic */ boolean $reuseBuffer;
    public final /* synthetic */ int $size;
    public final /* synthetic */ int $step;
    public int I$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C24240xR(Iterator it, InterfaceC09350Kg interfaceC09350Kg, int i, int i2, boolean z, boolean z2) {
        super(2, interfaceC09350Kg);
        this.$size = i;
        this.$step = i2;
        this.$iterator = it;
        this.$reuseBuffer = z;
        this.$partialWindows = z2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C24240xR c24240xR = new C24240xR(this.$iterator, interfaceC09350Kg, this.$size, this.$step, this.$reuseBuffer, this.$partialWindows);
        c24240xR.L$0 = obj;
        return c24240xR;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C24240xR) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0151 A[PHI: r2 r5
      0x0151: PHI (r2v6 X.0PY) = (r2v4 X.0PY), (r2v7 X.0PY) binds: [B:69:0x014f, B:79:0x0178] A[DONT_GENERATE, DONT_INLINE]
      0x0151: PHI (r5v7 X.0vB) = (r5v3 X.0vB), (r5v8 X.0vB) binds: [B:69:0x014f, B:79:0x0178] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01b6 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x005f -> B:28:0x0073). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x011b -> B:63:0x0132). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:76:0x016a -> B:79:0x0178). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0PY c0py;
        int i;
        C23490vB c23490vB;
        Iterator it;
        AbstractCollection abstractCollectionA0u;
        Iterator it2;
        int i2;
        C0AY c0ayA00;
        Object[] array;
        C0AY c0ay = C0AY.A02;
        int i3 = this.label;
        if (i3 == 0) {
            C0AX.A01(obj);
            c0py = (C0PY) this.L$0;
            int i4 = this.$size;
            int i5 = i4;
            if (i4 > 1024) {
                i5 = 1024;
            }
            i = this.$step - i4;
            if (i < 0) {
                c23490vB = new C23490vB();
                c23490vB.A03 = new Object[i5];
                c23490vB.A00 = i5;
                c23490vB.A01 = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                it = this.$iterator;
                while (it.hasNext()) {
                }
                if (this.$partialWindows) {
                }
                return C0Es.A00;
            }
            abstractCollectionA0u = AnonymousClass001.A0u(i5);
            it2 = this.$iterator;
            i2 = 0;
            while (it2.hasNext()) {
            }
            if (!abstractCollectionA0u.isEmpty()) {
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
                c0ayA00 = c0py.A00(abstractCollectionA0u, this);
                if (c0ayA00 == c0ay) {
                }
            }
            return C0Es.A00;
        }
        if (i3 == 1) {
            i = this.I$0;
            it2 = (Iterator) this.L$2;
            abstractCollectionA0u = (AbstractCollection) this.L$1;
            c0py = (C0PY) this.L$0;
            C0AX.A01(obj);
            i2 = i;
            if (this.$reuseBuffer) {
                abstractCollectionA0u = AnonymousClass001.A0u(this.$size);
            } else {
                abstractCollectionA0u.clear();
            }
            while (it2.hasNext()) {
                Object next = it2.next();
                if (i2 > 0) {
                    i2--;
                } else {
                    abstractCollectionA0u.add(next);
                    if (abstractCollectionA0u.size() == this.$size) {
                        this.L$0 = c0py;
                        this.L$1 = abstractCollectionA0u;
                        this.L$2 = it2;
                        this.I$0 = i;
                        this.label = 1;
                        if (c0py.A00(abstractCollectionA0u, this) == c0ay) {
                            return c0ay;
                        }
                        i2 = i;
                        if (this.$reuseBuffer) {
                        }
                        while (it2.hasNext()) {
                        }
                    }
                }
            }
            if (!abstractCollectionA0u.isEmpty() && (this.$partialWindows || abstractCollectionA0u.size() == this.$size)) {
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.label = 2;
                c0ayA00 = c0py.A00(abstractCollectionA0u, this);
                if (c0ayA00 == c0ay) {
                }
            }
            return C0Es.A00;
        }
        if (i3 != 2) {
            if (i3 == 3) {
                it = (Iterator) this.L$2;
                c23490vB = (C23490vB) this.L$1;
                c0py = (C0PY) this.L$0;
                C0AX.A01(obj);
                c23490vB.A09(this.$step);
                while (it.hasNext()) {
                    Object next2 = it.next();
                    if (c23490vB.size() == c23490vB.A00) {
                        throw AnonymousClass001.A0P("ring buffer is full");
                    }
                    c23490vB.A03[(c23490vB.A02 + c23490vB.size()) % c23490vB.A00] = next2;
                    c23490vB.A01 = c23490vB.size() + 1;
                    if (c23490vB.size() == c23490vB.A00) {
                        int size = c23490vB.size();
                        int i6 = this.$size;
                        if (size >= i6) {
                            Object objA0v = this.$reuseBuffer ? c23490vB : AnonymousClass001.A0v(c23490vB);
                            this.L$0 = c0py;
                            this.L$1 = c23490vB;
                            this.L$2 = it;
                            this.label = 3;
                            if (c0py.A00(objA0v, this) == c0ay) {
                                return c0ay;
                            }
                            c23490vB.A09(this.$step);
                            while (it.hasNext()) {
                            }
                        } else {
                            int i7 = c23490vB.A00;
                            int i8 = i7 + (i7 >> 1) + 1;
                            if (i8 > i6) {
                                i8 = i6;
                            }
                            if (c23490vB.A02 == 0) {
                                array = Arrays.copyOf(c23490vB.A03, i8);
                                C24750yX.A0C(array);
                            } else {
                                array = c23490vB.toArray(new Object[i8]);
                            }
                            int size2 = c23490vB.size();
                            c23490vB = new C23490vB();
                            c23490vB.A03 = array;
                            if (size2 < 0) {
                                throw AbstractC10760Rg.A03("ring buffer filled size should not be negative but it is ", size2);
                            }
                            int length = array.length;
                            if (size2 > length) {
                                throw AnonymousClass001.A0L(AbstractC10760Rg.A0C(size2, length, "ring buffer filled size: ", " cannot be larger than the buffer size: "));
                            }
                            c23490vB.A00 = length;
                            c23490vB.A01 = size2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        }
                    }
                }
                if (this.$partialWindows) {
                    if (c23490vB.size() <= this.$step) {
                    }
                }
                return C0Es.A00;
            }
            if (i3 == 4) {
                c23490vB = (C23490vB) this.L$1;
                c0py = (C0PY) this.L$0;
                C0AX.A01(obj);
                c23490vB.A09(this.$step);
                if (c23490vB.size() <= this.$step) {
                    Object objA0v2 = this.$reuseBuffer ? c23490vB : AnonymousClass001.A0v(c23490vB);
                    this.L$0 = c0py;
                    this.L$1 = c23490vB;
                    this.L$2 = null;
                    this.label = 4;
                    if (c0py.A00(objA0v2, this) == c0ay) {
                        return c0ay;
                    }
                    c23490vB.A09(this.$step);
                    if (c23490vB.size() <= this.$step) {
                        if (!c23490vB.isEmpty()) {
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.label = 5;
                            c0ayA00 = c0py.A00(c23490vB, this);
                            if (c0ayA00 == c0ay) {
                                return c0ay;
                            }
                        }
                        return C0Es.A00;
                    }
                }
            } else if (i3 != 5) {
                throw AnonymousClass001.A0N();
            }
        }
        C0AX.A01(obj);
        return C0Es.A00;
    }
}

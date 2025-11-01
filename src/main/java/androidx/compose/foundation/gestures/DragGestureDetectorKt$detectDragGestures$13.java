package androidx.compose.foundation.gestures;

import androidx.compose.p002ui.input.pointer.C0002x1c3886a3;
import java.util.List;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165627oS;
import p000X.AbstractC22353AkE;
import p000X.AbstractC56225RyY;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0V6;
import p000X.C10700Qz;
import p000X.C57244SjW;
import p000X.C57329SlT;
import p000X.C58570TUn;
import p000X.EnumC56735STs;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60174UCe;
import p000X.S6O;
import p000X.SUB;
import p000X.TCs;
import p000X.TVU;
import p000X.UAj;
import redex.C$StoreFenceHelper;

@DebugMetadata(m488c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGestures$13", m489f = "DragGestureDetector.kt", i = {0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7}, m490l = {249, 255, 1105, 1142, 282, 1181, 1219, 1231}, m491m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "initialDown", "awaitTouchSlop", "$this$awaitEachGesture", "down", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w_u24default$iv", "pointer$iv", "touchSlopDetector$iv", "touchSlop$iv", "$this$awaitEachGesture", "down", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w_u24default$iv", "pointer$iv", "touchSlopDetector$iv", "dragEvent$iv", "touchSlop$iv", "$this$awaitEachGesture", "down", "drag", "$this$awaitEachGesture", "down", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w$iv", "pointer$iv", "touchSlopDetector$iv", "touchSlop$iv", "$this$awaitEachGesture", "down", "$this$awaitPointerSlopOrCancellation_u2d6ksA65w$iv", "pointer$iv", "touchSlopDetector$iv", "dragEvent$iv", "touchSlop$iv", "$this$drag_u2dVnAYq1g$iv", "orientation$iv", "$this$awaitDragOrUp_u2djO51t88$iv$iv", "pointer$iv$iv"}, s = {"L$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "L$4", "L$5", "F$0", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "F$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$4", "L$5", "F$0", "L$0", "L$1", "L$2", "L$4", "L$5", "L$6", "F$0", "L$0", "L$2", "L$3", "L$4"})
/* loaded from: classes11.dex */
public final class DragGestureDetectorKt$detectDragGestures$13 extends C0V6 implements Function2 {
    public final /* synthetic */ Function2 $onDrag;
    public final /* synthetic */ Function0 $onDragCancel;
    public final /* synthetic */ Function1 $onDragEnd;
    public final /* synthetic */ Function3 $onDragStart;
    public final /* synthetic */ EnumC56735STs $orientationLock;
    public final /* synthetic */ C10700Qz $overSlop;
    public final /* synthetic */ Function0 $shouldAwaitTouchSlop;
    public float F$0;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public boolean Z$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragGestureDetectorKt$detectDragGestures$13(EnumC56735STs enumC56735STs, InterfaceC09350Kg interfaceC09350Kg, Function0 function0, Function0 function02, Function1 function1, Function2 function2, Function3 function3, C10700Qz c10700Qz) {
        super(2, interfaceC09350Kg);
        this.$shouldAwaitTouchSlop = function0;
        this.$overSlop = c10700Qz;
        this.$orientationLock = enumC56735STs;
        this.$onDragStart = function3;
        this.$onDrag = function2;
        this.$onDragCancel = function02;
        this.$onDragEnd = function1;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Function0 function0 = this.$shouldAwaitTouchSlop;
        C10700Qz c10700Qz = this.$overSlop;
        EnumC56735STs enumC56735STs = this.$orientationLock;
        Function3 function3 = this.$onDragStart;
        DragGestureDetectorKt$detectDragGestures$13 dragGestureDetectorKt$detectDragGestures$13 = new DragGestureDetectorKt$detectDragGestures$13(enumC56735STs, interfaceC09350Kg, function0, this.$onDragCancel, this.$onDragEnd, this.$onDrag, function3, c10700Qz);
        dragGestureDetectorKt$detectDragGestures$13.L$0 = obj;
        return dragGestureDetectorKt$detectDragGestures$13;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((DragGestureDetectorKt$detectDragGestures$13) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x02a8, code lost:
    
        if (r2 == 0.0f) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0316, code lost:
    
        if (r8 == r15) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0481, code lost:
    
        if (r11.A01() == false) goto L194;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x003e, code lost:
    
        if (r11 != null) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01a3, code lost:
    
        if (r11 == null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ff, code lost:
    
        if (androidx.compose.foundation.gestures.DragGestureDetectorKt.A00(((androidx.compose.p002ui.input.pointer.C0002x1c3886a3) r7).A04.A01, r0) == false) goto L88;
     */
    /* JADX WARN: Path cross not found for [B:103:0x0269, B:114:0x028d], limit reached: 215 */
    /* JADX WARN: Path cross not found for [B:105:0x026e, B:114:0x028d], limit reached: 215 */
    /* JADX WARN: Path cross not found for [B:170:0x03ff, B:177:0x0418], limit reached: 215 */
    /* JADX WARN: Path cross not found for [B:60:0x0177, B:75:0x01a7], limit reached: 215 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x03b2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x043f  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0260 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0168 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03f0 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0129 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x022d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:113:0x0288 -> B:89:0x0211). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:118:0x02a8 -> B:89:0x0211). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:129:0x02cf -> B:88:0x0209). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:132:0x0302 -> B:7:0x0035). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:189:0x0483 -> B:10:0x003d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:194:0x048f -> B:153:0x0395). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:195:0x0492 -> B:43:0x010c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x00a8 -> B:16:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00e2 -> B:10:0x003d). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:70:0x0195 -> B:43:0x010c). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        float fBKU;
        C57329SlT c57329SlT;
        C57244SjW c57244SjW;
        C10700Qz c10700Qz;
        C10700Qz c10700Qz2;
        InterfaceC60174UCe interfaceC60174UCe;
        InterfaceC60174UCe interfaceC60174UCe2;
        C57329SlT c57329SlT2;
        Object objAAj;
        boolean zA1a;
        int size;
        Object obj2;
        long jA00;
        Object obj3;
        Object obj4;
        Function2 function2;
        float fBKU2;
        C57244SjW c57244SjW2;
        C10700Qz c10700Qz3;
        C10700Qz c10700Qz4;
        Object objAAj2;
        Object objAAj3;
        int size2;
        int i;
        Object obj5;
        C57329SlT c57329SlT3;
        Object obj6;
        Object obj7;
        boolean z;
        long j;
        Object obj8;
        int size3;
        int i2;
        int size4;
        int i3;
        int size5;
        int i4;
        Object objA02 = obj;
        C0AY c0ay = C0AY.A02;
        int i5 = 0;
        switch (this.label) {
            case 0:
                C0AX.A01(objA02);
                interfaceC60174UCe = (InterfaceC60174UCe) this.L$0;
                SUB sub = SUB.A03;
                this.L$0 = interfaceC60174UCe;
                this.label = 1;
                objA02 = TapGestureDetectorKt.A02(interfaceC60174UCe, sub, this, false);
                break;
            case 1:
                interfaceC60174UCe = (InterfaceC60174UCe) this.L$0;
                C0AX.A01(objA02);
                c57329SlT = (C57329SlT) objA02;
                zA1a = AbstractC165627oS.A1a(this.$shouldAwaitTouchSlop);
                if (!zA1a) {
                    c57329SlT.A00();
                }
                this.L$0 = interfaceC60174UCe;
                this.L$1 = c57329SlT;
                this.Z$0 = zA1a;
                this.label = 2;
                objA02 = TapGestureDetectorKt.A02(interfaceC60174UCe, SUB.A04, this, false);
                if (objA02 == c0ay) {
                    return c0ay;
                }
                c57329SlT2 = (C57329SlT) objA02;
                c10700Qz2 = this.$overSlop;
                c10700Qz2.element = 0L;
                if (!zA1a) {
                    long j2 = c57329SlT2.A02;
                    int i6 = c57329SlT2.A01;
                    EnumC56735STs enumC56735STs = this.$orientationLock;
                    S6O s6o = ((C0002x1c3886a3) interfaceC60174UCe).A04;
                    if (DragGestureDetectorKt.A00(s6o.A01, j2)) {
                        c57329SlT = null;
                    } else {
                        UAj uAj = TVU.A02(s6o).A0G;
                        boolean zA1P = AnonymousClass001.A1P(i6, 2);
                        fBKU = uAj.BKU();
                        if (zA1P) {
                            fBKU *= DragGestureDetectorKt.A00;
                        }
                        c10700Qz = new C10700Qz();
                        c10700Qz.element = j2;
                        c57244SjW = new C57244SjW();
                        c57244SjW.A01 = enumC56735STs;
                        c57244SjW.A00 = 0L;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        interfaceC60174UCe2 = interfaceC60174UCe;
                        this.L$0 = interfaceC60174UCe2;
                        this.L$1 = c57329SlT2;
                        this.L$2 = interfaceC60174UCe;
                        this.L$3 = c10700Qz2;
                        this.L$4 = c10700Qz;
                        this.L$5 = c57244SjW;
                        this.L$6 = null;
                        this.F$0 = fBKU;
                        this.label = 3;
                        objAAj = interfaceC60174UCe.AAj(SUB.A04, this);
                        if (objAAj == c0ay) {
                            return c0ay;
                        }
                        List list = ((TCs) objAAj).A03;
                        size = list.size();
                        while (true) {
                            if (i5 < size) {
                                obj2 = list.get(i5);
                                if (((C57329SlT) obj2).A02 != c10700Qz.element) {
                                    i5++;
                                }
                            } else {
                                obj2 = null;
                            }
                        }
                        c57329SlT = (C57329SlT) obj2;
                        if (c57329SlT != null && !c57329SlT.A01()) {
                            if (c57329SlT.A0E || c57329SlT.A0D) {
                                jA00 = c57244SjW.A00(c57329SlT, fBKU);
                                if ((jA00 & 9223372034707292159L) != 9205357640488583168L) {
                                    SUB sub2 = SUB.A02;
                                    this.L$0 = interfaceC60174UCe2;
                                    this.L$1 = c57329SlT2;
                                    this.L$2 = interfaceC60174UCe;
                                    this.L$3 = c10700Qz2;
                                    this.L$4 = c10700Qz;
                                    this.L$5 = c57244SjW;
                                    this.L$6 = c57329SlT;
                                    this.F$0 = fBKU;
                                    this.label = 4;
                                    if (interfaceC60174UCe.AAj(sub2, this) == c0ay) {
                                        return c0ay;
                                    }
                                    break;
                                } else {
                                    c57329SlT.A00();
                                    c10700Qz2.element = jA00;
                                    if (c57329SlT.A01()) {
                                        interfaceC60174UCe = interfaceC60174UCe2;
                                        this.$onDragStart.invoke(c57329SlT2, c57329SlT, new C58570TUn(this.$overSlop.element));
                                        this.$onDrag.invoke(c57329SlT, new C58570TUn(this.$overSlop.element));
                                        j = c57329SlT.A02;
                                        function2 = this.$onDrag;
                                        obj4 = null;
                                        break;
                                    } else {
                                        c57244SjW.A00 = 0L;
                                    }
                                }
                            } else {
                                int size6 = list.size();
                                int i7 = 0;
                                while (true) {
                                    if (i7 < size6) {
                                        obj3 = list.get(i7);
                                        if (!((C57329SlT) obj3).A0D) {
                                            i7++;
                                        }
                                    } else {
                                        obj3 = null;
                                    }
                                }
                                C57329SlT c57329SlT4 = (C57329SlT) obj3;
                                if (c57329SlT4 != null) {
                                    c10700Qz.element = c57329SlT4.A02;
                                }
                            }
                            i5 = 0;
                            this.L$0 = interfaceC60174UCe2;
                            this.L$1 = c57329SlT2;
                            this.L$2 = interfaceC60174UCe;
                            this.L$3 = c10700Qz2;
                            this.L$4 = c10700Qz;
                            this.L$5 = c57244SjW;
                            this.L$6 = null;
                            this.F$0 = fBKU;
                            this.label = 3;
                            objAAj = interfaceC60174UCe.AAj(SUB.A04, this);
                            if (objAAj == c0ay) {
                            }
                            List list2 = ((TCs) objAAj).A03;
                            size = list2.size();
                            while (true) {
                                if (i5 < size) {
                                }
                                i5++;
                            }
                            c57329SlT = (C57329SlT) obj2;
                            if (c57329SlT != null) {
                                if (c57329SlT.A0E) {
                                }
                                jA00 = c57244SjW.A00(c57329SlT, fBKU);
                                if ((jA00 & 9223372034707292159L) != 9205357640488583168L) {
                                }
                            }
                        }
                        interfaceC60174UCe = interfaceC60174UCe2;
                        c57329SlT = null;
                    }
                }
                List list3 = ((C0002x1c3886a3) interfaceC60174UCe).A04.A01.A03;
                size5 = list3.size();
                i4 = 0;
                while (i4 < size5) {
                    if (AbstractC56225RyY.A0Y(list3, i4).A0D) {
                        SUB sub3 = SUB.A02;
                        this.L$0 = interfaceC60174UCe;
                        this.L$1 = c57329SlT2;
                        this.L$2 = c57329SlT;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.label = 5;
                        objAAj3 = interfaceC60174UCe.AAj(sub3, this);
                        if (objAAj3 == c0ay) {
                            return c0ay;
                        }
                        List list4 = ((TCs) objAAj3).A03;
                        size3 = list4.size();
                        i2 = 0;
                        while (true) {
                            if (i2 < size3) {
                                if (AbstractC56225RyY.A0Y(list4, i2).A01()) {
                                    int size7 = list4.size();
                                    for (int i8 = 0; i8 < size7; i8++) {
                                        if (!AbstractC56225RyY.A0Y(list4, i8).A0D) {
                                        }
                                    }
                                } else {
                                    i2++;
                                }
                            }
                        }
                        size4 = list4.size();
                        for (i3 = 0; i3 < size4; i3++) {
                            if (AbstractC56225RyY.A0Y(list4, i3).A0D) {
                                C57329SlT c57329SlT5 = (C57329SlT) AbstractC12100Xa.A0V(list4);
                                long jA01 = C58570TUn.A01(c57329SlT5 != null ? c57329SlT5.A04 : 0L, c57329SlT2.A04);
                                long j3 = c57329SlT2.A02;
                                int i9 = c57329SlT2.A01;
                                EnumC56735STs enumC56735STs2 = this.$orientationLock;
                                c10700Qz4 = this.$overSlop;
                                S6O s6o2 = ((C0002x1c3886a3) interfaceC60174UCe).A04;
                                if (!DragGestureDetectorKt.A00(s6o2.A01, j3)) {
                                    UAj uAj2 = TVU.A02(s6o2).A0G;
                                    boolean zA1P2 = AnonymousClass001.A1P(i9, 2);
                                    fBKU2 = uAj2.BKU();
                                    if (zA1P2) {
                                        fBKU2 *= DragGestureDetectorKt.A00;
                                    }
                                    c10700Qz3 = new C10700Qz();
                                    c10700Qz3.element = j3;
                                    c57244SjW2 = new C57244SjW();
                                    c57244SjW2.A01 = enumC56735STs2;
                                    c57244SjW2.A00 = jA01;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    interfaceC60174UCe2 = interfaceC60174UCe;
                                    this.L$0 = interfaceC60174UCe2;
                                    this.L$1 = c57329SlT2;
                                    this.L$2 = interfaceC60174UCe;
                                    this.L$3 = c10700Qz4;
                                    this.L$4 = c10700Qz3;
                                    this.L$5 = c57244SjW2;
                                    this.L$6 = null;
                                    this.F$0 = fBKU2;
                                    this.label = 6;
                                    objAAj2 = interfaceC60174UCe.AAj(SUB.A04, this);
                                    if (objAAj2 == c0ay) {
                                        return c0ay;
                                    }
                                    List list5 = ((TCs) objAAj2).A03;
                                    size2 = list5.size();
                                    i = 0;
                                    while (true) {
                                        if (i >= size2) {
                                            obj5 = list5.get(i);
                                            if (((C57329SlT) obj5).A02 != c10700Qz3.element) {
                                                i++;
                                            }
                                        } else {
                                            obj5 = null;
                                        }
                                    }
                                    c57329SlT = (C57329SlT) obj5;
                                    if (c57329SlT != null && !c57329SlT.A01()) {
                                        if (c57329SlT.A0E || c57329SlT.A0D) {
                                            if ((c57244SjW2.A00(c57329SlT, fBKU2) & 9223372034707292159L) != 9205357640488583168L) {
                                                SUB sub4 = SUB.A02;
                                                this.L$0 = interfaceC60174UCe2;
                                                this.L$1 = c57329SlT2;
                                                this.L$2 = interfaceC60174UCe;
                                                this.L$3 = c10700Qz4;
                                                this.L$4 = c10700Qz3;
                                                this.L$5 = c57244SjW2;
                                                this.L$6 = c57329SlT;
                                                this.F$0 = fBKU2;
                                                this.label = 7;
                                                if (interfaceC60174UCe.AAj(sub4, this) != c0ay) {
                                                    c57329SlT3 = c57329SlT2;
                                                    c57329SlT2 = c57329SlT3;
                                                    if (c57329SlT.A01()) {
                                                        interfaceC60174UCe = interfaceC60174UCe2;
                                                    }
                                                }
                                                return c0ay;
                                            }
                                            c57329SlT.A00();
                                            long jA012 = C58570TUn.A01(c57329SlT.A04, c57329SlT.A05);
                                            boolean zA01 = c57329SlT.A01();
                                            if (zA01) {
                                                jA012 = 0;
                                            }
                                            c10700Qz4.element = jA012;
                                            if (zA01) {
                                                interfaceC60174UCe = interfaceC60174UCe2;
                                                this.$onDragStart.invoke(c57329SlT2, c57329SlT, new C58570TUn(this.$overSlop.element));
                                                this.$onDrag.invoke(c57329SlT, new C58570TUn(this.$overSlop.element));
                                                j = c57329SlT.A02;
                                                function2 = this.$onDrag;
                                                obj4 = null;
                                            } else {
                                                c57244SjW2.A00 = 0L;
                                            }
                                        } else {
                                            int size8 = list5.size();
                                            int i10 = 0;
                                            while (true) {
                                                if (i10 < size8) {
                                                    obj6 = list5.get(i10);
                                                    if (!((C57329SlT) obj6).A0D) {
                                                        i10++;
                                                    }
                                                } else {
                                                    obj6 = null;
                                                }
                                            }
                                            C57329SlT c57329SlT6 = (C57329SlT) obj6;
                                            if (c57329SlT6 != null) {
                                                c10700Qz3.element = c57329SlT6.A02;
                                            }
                                        }
                                        this.L$0 = interfaceC60174UCe2;
                                        this.L$1 = c57329SlT2;
                                        this.L$2 = interfaceC60174UCe;
                                        this.L$3 = c10700Qz4;
                                        this.L$4 = c10700Qz3;
                                        this.L$5 = c57244SjW2;
                                        this.L$6 = null;
                                        this.F$0 = fBKU2;
                                        this.label = 6;
                                        objAAj2 = interfaceC60174UCe.AAj(SUB.A04, this);
                                        if (objAAj2 == c0ay) {
                                        }
                                        List list52 = ((TCs) objAAj2).A03;
                                        size2 = list52.size();
                                        i = 0;
                                        while (true) {
                                            if (i >= size2) {
                                            }
                                            i++;
                                        }
                                        c57329SlT = (C57329SlT) obj5;
                                        if (c57329SlT != null) {
                                            if (c57329SlT.A0E) {
                                            }
                                            if ((c57244SjW2.A00(c57329SlT, fBKU2) & 9223372034707292159L) != 9205357640488583168L) {
                                            }
                                        }
                                    }
                                    interfaceC60174UCe = interfaceC60174UCe2;
                                }
                                c57329SlT = null;
                                List list32 = ((C0002x1c3886a3) interfaceC60174UCe).A04.A01.A03;
                                size5 = list32.size();
                                i4 = 0;
                                while (i4 < size5) {
                                }
                            }
                        }
                        break;
                    } else {
                        i4++;
                    }
                }
                return C0Es.A00;
            case 2:
                zA1a = this.Z$0;
                c57329SlT = (C57329SlT) this.L$1;
                interfaceC60174UCe = (InterfaceC60174UCe) this.L$0;
                C0AX.A01(objA02);
                c57329SlT2 = (C57329SlT) objA02;
                c10700Qz2 = this.$overSlop;
                c10700Qz2.element = 0L;
                if (!zA1a) {
                }
                List list322 = ((C0002x1c3886a3) interfaceC60174UCe).A04.A01.A03;
                size5 = list322.size();
                i4 = 0;
                while (i4 < size5) {
                }
                return C0Es.A00;
            case 3:
                fBKU = this.F$0;
                c57244SjW = (C57244SjW) this.L$5;
                c10700Qz = (C10700Qz) this.L$4;
                c10700Qz2 = (C10700Qz) this.L$3;
                interfaceC60174UCe = (InterfaceC60174UCe) this.L$2;
                C57329SlT c57329SlT7 = (C57329SlT) this.L$1;
                interfaceC60174UCe2 = (InterfaceC60174UCe) this.L$0;
                C0AX.A01(objA02);
                objAAj = objA02;
                c57329SlT2 = c57329SlT7;
                List list22 = ((TCs) objAAj).A03;
                size = list22.size();
                while (true) {
                    if (i5 < size) {
                    }
                    i5++;
                }
                c57329SlT = (C57329SlT) obj2;
                if (c57329SlT != null) {
                }
                interfaceC60174UCe = interfaceC60174UCe2;
                c57329SlT = null;
                List list3222 = ((C0002x1c3886a3) interfaceC60174UCe).A04.A01.A03;
                size5 = list3222.size();
                i4 = 0;
                while (i4 < size5) {
                }
                return C0Es.A00;
            case 4:
                fBKU = this.F$0;
                c57329SlT = (C57329SlT) this.L$6;
                c57244SjW = (C57244SjW) this.L$5;
                c10700Qz = (C10700Qz) this.L$4;
                c10700Qz2 = (C10700Qz) this.L$3;
                interfaceC60174UCe = (InterfaceC60174UCe) this.L$2;
                C57329SlT c57329SlT8 = (C57329SlT) this.L$1;
                interfaceC60174UCe2 = (InterfaceC60174UCe) this.L$0;
                C0AX.A01(objA02);
                c57329SlT2 = c57329SlT8;
                break;
            case 5:
                c57329SlT = (C57329SlT) this.L$2;
                C57329SlT c57329SlT9 = (C57329SlT) this.L$1;
                interfaceC60174UCe = (InterfaceC60174UCe) this.L$0;
                C0AX.A01(objA02);
                objAAj3 = objA02;
                c57329SlT2 = c57329SlT9;
                List list42 = ((TCs) objAAj3).A03;
                size3 = list42.size();
                i2 = 0;
                while (true) {
                    if (i2 < size3) {
                    }
                    i2++;
                }
                size4 = list42.size();
                while (i3 < size4) {
                }
                break;
            case 6:
                fBKU2 = this.F$0;
                c57244SjW2 = (C57244SjW) this.L$5;
                c10700Qz3 = (C10700Qz) this.L$4;
                c10700Qz4 = (C10700Qz) this.L$3;
                interfaceC60174UCe = (InterfaceC60174UCe) this.L$2;
                C57329SlT c57329SlT10 = (C57329SlT) this.L$1;
                interfaceC60174UCe2 = (InterfaceC60174UCe) this.L$0;
                C0AX.A01(objA02);
                objAAj2 = objA02;
                c57329SlT2 = c57329SlT10;
                List list522 = ((TCs) objAAj2).A03;
                size2 = list522.size();
                i = 0;
                while (true) {
                    if (i >= size2) {
                    }
                    i++;
                }
                c57329SlT = (C57329SlT) obj5;
                if (c57329SlT != null) {
                }
                interfaceC60174UCe = interfaceC60174UCe2;
                c57329SlT = null;
                List list32222 = ((C0002x1c3886a3) interfaceC60174UCe).A04.A01.A03;
                size5 = list32222.size();
                i4 = 0;
                while (i4 < size5) {
                }
                return C0Es.A00;
            case 7:
                fBKU2 = this.F$0;
                c57329SlT = (C57329SlT) this.L$6;
                c57244SjW2 = (C57244SjW) this.L$5;
                c10700Qz3 = (C10700Qz) this.L$4;
                c10700Qz4 = (C10700Qz) this.L$3;
                interfaceC60174UCe = (InterfaceC60174UCe) this.L$2;
                c57329SlT3 = (C57329SlT) this.L$1;
                interfaceC60174UCe2 = (InterfaceC60174UCe) this.L$0;
                C0AX.A01(objA02);
                c57329SlT2 = c57329SlT3;
                if (c57329SlT.A01()) {
                }
                this.L$0 = interfaceC60174UCe2;
                this.L$1 = c57329SlT2;
                this.L$2 = interfaceC60174UCe;
                this.L$3 = c10700Qz4;
                this.L$4 = c10700Qz3;
                this.L$5 = c57244SjW2;
                this.L$6 = null;
                this.F$0 = fBKU2;
                this.label = 6;
                objAAj2 = interfaceC60174UCe.AAj(SUB.A04, this);
                if (objAAj2 == c0ay) {
                }
                List list5222 = ((TCs) objAAj2).A03;
                size2 = list5222.size();
                i = 0;
                while (true) {
                    if (i >= size2) {
                    }
                    i++;
                }
                c57329SlT = (C57329SlT) obj5;
                if (c57329SlT != null) {
                }
                interfaceC60174UCe = interfaceC60174UCe2;
                c57329SlT = null;
                List list322222 = ((C0002x1c3886a3) interfaceC60174UCe).A04.A01.A03;
                size5 = list322222.size();
                i4 = 0;
                while (i4 < size5) {
                }
                return C0Es.A00;
            case 8:
                C10700Qz c10700Qz5 = (C10700Qz) this.L$4;
                interfaceC60174UCe = (InterfaceC60174UCe) this.L$3;
                obj4 = this.L$2;
                function2 = (Function2) this.L$1;
                InterfaceC60174UCe interfaceC60174UCe3 = (InterfaceC60174UCe) this.L$0;
                C0AX.A01(objA02);
                List list6 = ((TCs) objA02).A03;
                int size9 = list6.size();
                int i11 = 0;
                while (true) {
                    if (i11 < size9) {
                        obj7 = list6.get(i11);
                        if (((C57329SlT) obj7).A02 != c10700Qz5.element) {
                            i11++;
                        }
                    } else {
                        obj7 = null;
                    }
                }
                C57329SlT c57329SlT11 = (C57329SlT) obj7;
                if (c57329SlT11 != null) {
                    if (c57329SlT11.A0E) {
                        z = true;
                        if (!c57329SlT11.A0D) {
                            int size10 = list6.size();
                            int i12 = 0;
                            while (true) {
                                if (i12 < size10) {
                                    obj8 = list6.get(i12);
                                    if (!((C57329SlT) obj8).A0D) {
                                        i12++;
                                    }
                                } else {
                                    obj8 = null;
                                }
                            }
                            C57329SlT c57329SlT12 = (C57329SlT) obj8;
                            if (c57329SlT12 != null) {
                                c10700Qz5.element = c57329SlT12.A02;
                                this.L$0 = interfaceC60174UCe3;
                                this.L$1 = function2;
                                this.L$2 = obj4;
                                this.L$3 = interfaceC60174UCe;
                                this.L$4 = c10700Qz5;
                                this.L$5 = null;
                                this.L$6 = null;
                                this.label = 8;
                                objA02 = interfaceC60174UCe.AAj(SUB.A04, this);
                                if (objA02 == c0ay) {
                                    return c0ay;
                                }
                                List list62 = ((TCs) objA02).A03;
                                int size92 = list62.size();
                                int i112 = 0;
                                while (true) {
                                    if (i112 < size92) {
                                    }
                                    i112++;
                                }
                                C57329SlT c57329SlT112 = (C57329SlT) obj7;
                                if (c57329SlT112 != null) {
                                }
                            }
                            if (!c57329SlT112.A01()) {
                                if (z) {
                                    this.$onDragEnd.invoke(c57329SlT112);
                                } else {
                                    function2.invoke(c57329SlT112, new C58570TUn(C58570TUn.A01(c57329SlT112.A04, c57329SlT112.A05)));
                                    c57329SlT112.A00();
                                    j = c57329SlT112.A02;
                                    interfaceC60174UCe = interfaceC60174UCe3;
                                    c10700Qz5 = new C10700Qz();
                                    c10700Qz5.element = j;
                                    interfaceC60174UCe3 = interfaceC60174UCe;
                                    this.L$0 = interfaceC60174UCe3;
                                    this.L$1 = function2;
                                    this.L$2 = obj4;
                                    this.L$3 = interfaceC60174UCe;
                                    this.L$4 = c10700Qz5;
                                    this.L$5 = null;
                                    this.L$6 = null;
                                    this.label = 8;
                                    objA02 = interfaceC60174UCe.AAj(SUB.A04, this);
                                    if (objA02 == c0ay) {
                                    }
                                    List list622 = ((TCs) objA02).A03;
                                    int size922 = list622.size();
                                    int i1122 = 0;
                                    while (true) {
                                        if (i1122 < size922) {
                                        }
                                        i1122++;
                                    }
                                    C57329SlT c57329SlT1122 = (C57329SlT) obj7;
                                    if (c57329SlT1122 != null) {
                                    }
                                }
                            }
                        }
                    }
                    z = false;
                    long jA013 = C58570TUn.A01(c57329SlT1122.A04, c57329SlT1122.A05);
                    break;
                } else {
                    this.$onDragCancel.invoke();
                }
                return C0Es.A00;
            default:
                throw AnonymousClass001.A0N();
        }
    }
}

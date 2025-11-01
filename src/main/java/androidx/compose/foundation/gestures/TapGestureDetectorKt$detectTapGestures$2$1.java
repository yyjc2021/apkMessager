package androidx.compose.foundation.gestures;

import androidx.compose.p002ui.input.pointer.C0002x1c3886a3;
import dalvik.annotation.optimization.NeverInline;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import p000X.AbstractC22353AkE;
import p000X.AbstractC42681u7;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C0V6;
import p000X.C18N;
import p000X.C22389Akp;
import p000X.C24750yX;
import p000X.C44832L7p;
import p000X.C4D0;
import p000X.C57329SlT;
import p000X.C58570TUn;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC60174UCe;
import p000X.InterfaceC880948m;
import p000X.L74;
import p000X.S4B;
import p000X.S4C;
import p000X.S4D;
import p000X.SUB;
import p000X.SZ2;
import p000X.TVU;

@DebugMetadata(m488c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapGestures$2$1", m489f = "TapGestureDetector.kt", i = {0, 1, 1, 2, 2, 2, 3, 4, 4, 4, 5, 5, 6, 6, 6, 6, 7}, m490l = {105, 116, 119, 122, 149, 167, 169, 180}, m491m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "resetJob", "$this$awaitEachGesture", "down", "resetJob", "resetJob", "$this$awaitEachGesture", "upOrCancel", "cancelOrReleaseJob", "resetJob", "upOrCancel", "$this$awaitEachGesture", "resetJob", "upOrCancel", "secondDown", "resetJob"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0"})
/* loaded from: classes11.dex */
public final class TapGestureDetectorKt$detectTapGestures$2$1 extends C0V6 implements Function2 {
    public final /* synthetic */ C4D0 $$this$coroutineScope;
    public final /* synthetic */ Function1 $onDoubleTap;
    public final /* synthetic */ Function1 $onLongPress;
    public final /* synthetic */ Function3 $onPress;
    public final /* synthetic */ Function1 $onTap;
    public final /* synthetic */ PressGestureScopeImpl $pressScope;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public TapGestureDetectorKt$detectTapGestures$2$1(PressGestureScopeImpl pressGestureScopeImpl, InterfaceC09350Kg interfaceC09350Kg, Function1 function1, Function1 function12, Function1 function13, Function3 function3, C4D0 c4d0) {
        super(2, interfaceC09350Kg);
        this.$$this$coroutineScope = c4d0;
        this.$onPress = function3;
        this.$onLongPress = function1;
        this.$onDoubleTap = function12;
        this.$onTap = function13;
        this.$pressScope = pressGestureScopeImpl;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C4D0 c4d0 = this.$$this$coroutineScope;
        Function3 function3 = this.$onPress;
        TapGestureDetectorKt$detectTapGestures$2$1 tapGestureDetectorKt$detectTapGestures$2$1 = new TapGestureDetectorKt$detectTapGestures$2$1(this.$pressScope, interfaceC09350Kg, this.$onLongPress, this.$onDoubleTap, this.$onTap, function3, c4d0);
        tapGestureDetectorKt$detectTapGestures$2$1.L$0 = obj;
        return tapGestureDetectorKt$detectTapGestures$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((TapGestureDetectorKt$detectTapGestures$2$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f8  */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC880948m interfaceC880948mA02;
        C57329SlT c57329SlT;
        InterfaceC880948m interfaceC880948mA022;
        C57329SlT c57329SlT2;
        InterfaceC60174UCe interfaceC60174UCe;
        Object objA04;
        C57329SlT c57329SlT3;
        SZ2 sz2;
        Function1 function1;
        long j;
        SZ2 sz22;
        C57329SlT c57329SlT4;
        Function3 function3;
        Function1 function12;
        Object objA00 = obj;
        C0AY c0ay = C0AY.A02;
        switch (this.label) {
            case 0:
                C0AX.A01(objA00);
                interfaceC60174UCe = (InterfaceC60174UCe) this.L$0;
                this.L$0 = interfaceC60174UCe;
                this.label = 1;
                objA00 = TapGestureDetectorKt.A02(interfaceC60174UCe, SUB.A04, this, true);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                c57329SlT3 = (C57329SlT) objA00;
                c57329SlT3.A00();
                C4D0 c4d0 = this.$$this$coroutineScope;
                Function3 function32 = TapGestureDetectorKt.A00;
                Integer num = C0RG.A0N;
                interfaceC880948mA02 = AbstractC42681u7.A02(num, null, new C44832L7p(this.$pressScope, null, 17), c4d0, 1);
                function3 = this.$onPress;
                if (function3 != TapGestureDetectorKt.A00) {
                    TapGestureDetectorKt.A04(num, new C22389Akp(this.$pressScope, c57329SlT3, (InterfaceC09350Kg) null, function3, 8), this.$$this$coroutineScope, interfaceC880948mA02);
                }
                function12 = this.$onLongPress;
                this.L$0 = interfaceC60174UCe;
                if (function12 == null) {
                    this.L$1 = c57329SlT3;
                    this.L$2 = interfaceC880948mA02;
                    this.label = 3;
                    objA00 = TapGestureDetectorKt.A00(interfaceC60174UCe, SUB.A04, this);
                    if (objA00 == c0ay) {
                        return c0ay;
                    }
                    sz2 = (SZ2) objA00;
                    if (!C24750yX.areEqual(sz2, S4D.A00)) {
                        this.$onLongPress.invoke(new C58570TUn(c57329SlT3.A04));
                        this.L$0 = interfaceC880948mA02;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 4;
                        if (TapGestureDetectorKt.A03(interfaceC60174UCe, this) == c0ay) {
                            return c0ay;
                        }
                        TapGestureDetectorKt.A04(C0RG.A0N, new C44832L7p(this.$pressScope, null, 12), this.$$this$coroutineScope, interfaceC880948mA02);
                        return C0Es.A00;
                    }
                    if (sz2 instanceof S4B) {
                        c57329SlT = ((S4B) sz2).A00;
                        if (c57329SlT != null) {
                        }
                        TapGestureDetectorKt.A04(C0RG.A0N, new C44832L7p(this.$pressScope, null, 13), this.$$this$coroutineScope, interfaceC880948mA02);
                        return C0Es.A00;
                    }
                    if (!(sz2 instanceof S4C)) {
                        throw C18N.A16();
                    }
                    TapGestureDetectorKt.A04(C0RG.A0N, new C44832L7p(this.$pressScope, null, 13), this.$$this$coroutineScope, interfaceC880948mA02);
                    return C0Es.A00;
                }
                this.L$1 = interfaceC880948mA02;
                this.label = 2;
                objA00 = TapGestureDetectorKt.A01(interfaceC60174UCe, SUB.A04, this);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                c57329SlT = (C57329SlT) objA00;
                if (c57329SlT != null) {
                    c57329SlT.A00();
                    objA04 = TapGestureDetectorKt.A04(C0RG.A0N, new C44832L7p(this.$pressScope, null, 14), this.$$this$coroutineScope, interfaceC880948mA02);
                    if (this.$onDoubleTap != null) {
                        this.L$0 = interfaceC60174UCe;
                        this.L$1 = c57329SlT;
                        this.L$2 = objA04;
                        this.label = 5;
                        objA00 = interfaceC60174UCe.DLw(this, new TapGestureDetectorKt$awaitSecondDown$2(c57329SlT, null), TVU.A02(((C0002x1c3886a3) interfaceC60174UCe).A04).A0G.AkS());
                        if (objA00 == c0ay) {
                            return c0ay;
                        }
                        c57329SlT2 = (C57329SlT) objA00;
                        if (c57329SlT2 != null) {
                            C4D0 c4d02 = this.$$this$coroutineScope;
                            Function3 function33 = TapGestureDetectorKt.A00;
                            Integer num2 = C0RG.A0N;
                            interfaceC880948mA022 = AbstractC42681u7.A02(num2, null, new L74(this.$pressScope, objA04, null, 11), c4d02, 1);
                            Function3 function34 = this.$onPress;
                            if (function34 != TapGestureDetectorKt.A00) {
                                TapGestureDetectorKt.A04(num2, new C22389Akp(this.$pressScope, c57329SlT2, (InterfaceC09350Kg) null, function34, 9), this.$$this$coroutineScope, interfaceC880948mA022);
                            }
                            if (this.$onLongPress == null) {
                                this.L$0 = interfaceC880948mA022;
                                this.L$1 = c57329SlT;
                                this.L$2 = null;
                                this.label = 6;
                                objA00 = TapGestureDetectorKt.A01(interfaceC60174UCe, SUB.A04, this);
                                if (objA00 == c0ay) {
                                    return c0ay;
                                }
                                c57329SlT4 = (C57329SlT) objA00;
                                if (c57329SlT4 != null) {
                                    c57329SlT4.A00();
                                    TapGestureDetectorKt.A04(C0RG.A0N, new C44832L7p(this.$pressScope, null, 15), this.$$this$coroutineScope, interfaceC880948mA022);
                                    function1 = this.$onDoubleTap;
                                    j = c57329SlT4.A04;
                                    function1.invoke(new C58570TUn(j));
                                    return C0Es.A00;
                                }
                                TapGestureDetectorKt.A04(C0RG.A0N, new C44832L7p(this.$pressScope, null, 16), this.$$this$coroutineScope, interfaceC880948mA022);
                            } else {
                                this.L$0 = interfaceC60174UCe;
                                this.L$1 = interfaceC880948mA022;
                                this.L$2 = c57329SlT;
                                this.L$3 = c57329SlT2;
                                this.label = 7;
                                objA00 = TapGestureDetectorKt.A00(interfaceC60174UCe, SUB.A04, this);
                                if (objA00 == c0ay) {
                                    return c0ay;
                                }
                                sz22 = (SZ2) objA00;
                                if (!C24750yX.areEqual(sz22, S4D.A00)) {
                                    this.$onLongPress.invoke(new C58570TUn(c57329SlT2.A04));
                                    this.L$0 = interfaceC880948mA022;
                                    this.L$1 = null;
                                    this.L$2 = null;
                                    this.L$3 = null;
                                    this.label = 8;
                                    if (TapGestureDetectorKt.A03(interfaceC60174UCe, this) == c0ay) {
                                        return c0ay;
                                    }
                                    TapGestureDetectorKt.A04(C0RG.A0N, new C44832L7p(this.$pressScope, null, 18), this.$$this$coroutineScope, interfaceC880948mA022);
                                    return C0Es.A00;
                                }
                                if (sz22 instanceof S4B) {
                                    c57329SlT4 = ((S4B) sz22).A00;
                                } else {
                                    if (!(sz22 instanceof S4C)) {
                                        throw C18N.A16();
                                    }
                                    c57329SlT4 = null;
                                }
                                if (c57329SlT4 != null) {
                                }
                            }
                        }
                    }
                    function1 = this.$onTap;
                    if (function1 != null) {
                        j = c57329SlT.A04;
                        function1.invoke(new C58570TUn(j));
                    }
                    return C0Es.A00;
                }
                TapGestureDetectorKt.A04(C0RG.A0N, new C44832L7p(this.$pressScope, null, 13), this.$$this$coroutineScope, interfaceC880948mA02);
                return C0Es.A00;
            case 1:
                interfaceC60174UCe = (InterfaceC60174UCe) this.L$0;
                C0AX.A01(objA00);
                c57329SlT3 = (C57329SlT) objA00;
                c57329SlT3.A00();
                C4D0 c4d03 = this.$$this$coroutineScope;
                Function3 function322 = TapGestureDetectorKt.A00;
                Integer num3 = C0RG.A0N;
                interfaceC880948mA02 = AbstractC42681u7.A02(num3, null, new C44832L7p(this.$pressScope, null, 17), c4d03, 1);
                function3 = this.$onPress;
                if (function3 != TapGestureDetectorKt.A00) {
                }
                function12 = this.$onLongPress;
                this.L$0 = interfaceC60174UCe;
                if (function12 == null) {
                }
                break;
            case 2:
                interfaceC880948mA02 = (InterfaceC880948m) this.L$1;
                interfaceC60174UCe = (InterfaceC60174UCe) this.L$0;
                C0AX.A01(objA00);
                c57329SlT = (C57329SlT) objA00;
                if (c57329SlT != null) {
                }
                TapGestureDetectorKt.A04(C0RG.A0N, new C44832L7p(this.$pressScope, null, 13), this.$$this$coroutineScope, interfaceC880948mA02);
                return C0Es.A00;
            case 3:
                interfaceC880948mA02 = (InterfaceC880948m) this.L$2;
                c57329SlT3 = (C57329SlT) this.L$1;
                interfaceC60174UCe = (InterfaceC60174UCe) this.L$0;
                C0AX.A01(objA00);
                sz2 = (SZ2) objA00;
                if (!C24750yX.areEqual(sz2, S4D.A00)) {
                }
                break;
            case 4:
                interfaceC880948mA02 = (InterfaceC880948m) this.L$0;
                C0AX.A01(objA00);
                TapGestureDetectorKt.A04(C0RG.A0N, new C44832L7p(this.$pressScope, null, 12), this.$$this$coroutineScope, interfaceC880948mA02);
                return C0Es.A00;
            case 5:
                objA04 = this.L$2;
                c57329SlT = (C57329SlT) this.L$1;
                interfaceC60174UCe = (InterfaceC60174UCe) this.L$0;
                C0AX.A01(objA00);
                c57329SlT2 = (C57329SlT) objA00;
                if (c57329SlT2 != null) {
                }
                function1 = this.$onTap;
                if (function1 != null) {
                }
                return C0Es.A00;
            case 6:
                c57329SlT = (C57329SlT) this.L$1;
                interfaceC880948mA022 = (InterfaceC880948m) this.L$0;
                C0AX.A01(objA00);
                c57329SlT4 = (C57329SlT) objA00;
                if (c57329SlT4 != null) {
                }
                break;
            case 7:
                c57329SlT2 = (C57329SlT) this.L$3;
                c57329SlT = (C57329SlT) this.L$2;
                interfaceC880948mA022 = (InterfaceC880948m) this.L$1;
                interfaceC60174UCe = (InterfaceC60174UCe) this.L$0;
                C0AX.A01(objA00);
                sz22 = (SZ2) objA00;
                if (!C24750yX.areEqual(sz22, S4D.A00)) {
                }
                break;
            case 8:
                interfaceC880948mA022 = (InterfaceC880948m) this.L$0;
                C0AX.A01(objA00);
                TapGestureDetectorKt.A04(C0RG.A0N, new C44832L7p(this.$pressScope, null, 18), this.$$this$coroutineScope, interfaceC880948mA022);
                return C0Es.A00;
            default:
                throw AnonymousClass001.A0N();
        }
    }
}

package p000X;

import androidx.compose.foundation.gestures.ForEachGestureKt;
import androidx.compose.p002ui.input.pointer.C0002x1c3886a3;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class U0V extends C0V6 implements Function2 {

    /* renamed from: $t */
    public final int f3464$t;
    public int A00;
    public Object A01;
    public Object A02;
    public final Object A03;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U0V(InterfaceC09350Kg interfaceC09350Kg, Function0 function0) {
        super(2, interfaceC09350Kg);
        this.f3464$t = 1;
        this.A03 = function0;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        U0V u0v;
        switch (this.f3464$t) {
            case 0:
                u0v = new U0V(this.A03, this.A01, interfaceC09350Kg, 0);
                break;
            case 1:
                U0V u0v2 = new U0V(interfaceC09350Kg, (Function0) this.A03);
                u0v2.A01 = obj;
                return u0v2;
            default:
                u0v = new U0V(this.A03, this.A01, interfaceC09350Kg, 2);
                break;
        }
        u0v.A02 = obj;
        return u0v;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((U0V) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:190:0x008f, code lost:
    
        if (androidx.compose.foundation.gestures.ForEachGestureKt.A00(r2, p000X.SUB.A02, r13) == r10) goto L150;
     */
    /* JADX WARN: Path cross not found for [B:161:0x0100, B:159:0x00fb], limit reached: 100 */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0046 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0099 A[Catch: CancellationException -> 0x00bb, TRY_ENTER, TryCatch #0 {CancellationException -> 0x00bb, blocks: (B:139:0x0099, B:144:0x00b0, B:142:0x00a9, B:143:0x00ad), top: B:188:0x0082 }] */
    /* JADX WARN: Removed duplicated region for block: B:150:0x00d2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0142 A[LOOP:1: B:154:0x00eb->B:177:0x0142, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0145 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:180:0x0161 -> B:110:0x0019). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        InterfaceC60174UCe interfaceC60174UCe;
        C0PY c0py;
        Object objInvoke;
        InterfaceC60174UCe interfaceC60174UCe2;
        int size;
        int i;
        C03G c03g;
        boolean z;
        Object obj2;
        switch (this.f3464$t) {
            case 0:
                C0AY c0ay = C0AY.A02;
                int i2 = this.A00;
                try {
                } catch (CancellationException e) {
                    if (!AbstractC42901uW.A04((InterfaceC09530Lf) this.A01)) {
                        throw e;
                    }
                    this.A02 = interfaceC60174UCe;
                    this.A00 = 3;
                    break;
                }
                if (i2 != 0) {
                    interfaceC60174UCe = (InterfaceC60174UCe) this.A02;
                    if (i2 == 1) {
                        C0AX.A01(obj);
                        this.A02 = interfaceC60174UCe;
                        this.A00 = 2;
                        if (ForEachGestureKt.A00(interfaceC60174UCe, SUB.A02, this) == c0ay) {
                            return c0ay;
                        }
                    } else if (i2 != 2) {
                        C0AX.A01(obj);
                    } else {
                        C0AX.A01(obj);
                    }
                } else {
                    C0AX.A01(obj);
                    interfaceC60174UCe = (InterfaceC60174UCe) this.A02;
                }
                if (AbstractC42901uW.A04((InterfaceC09530Lf) this.A01)) {
                    Function2 function2 = (Function2) this.A03;
                    this.A02 = interfaceC60174UCe;
                    this.A00 = 1;
                    if (function2.invoke(interfaceC60174UCe, this) == c0ay) {
                        return c0ay;
                    }
                    this.A02 = interfaceC60174UCe;
                    this.A00 = 2;
                    if (ForEachGestureKt.A00(interfaceC60174UCe, SUB.A02, this) == c0ay) {
                    }
                    if (AbstractC42901uW.A04((InterfaceC09530Lf) this.A01)) {
                    }
                }
                break;
            case 1:
                C0AY c0ay2 = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C0AX.A01(obj);
                    c0py = (C0PY) this.A01;
                } else {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    Object obj3 = this.A02;
                    c0py = (C0PY) this.A01;
                    C0AX.A01(obj);
                    if (obj3 != null) {
                    }
                }
                do {
                    objInvoke = ((Function0) this.A03).invoke();
                    if (objInvoke == null) {
                        break;
                    } else {
                        this.A01 = c0py;
                        this.A02 = objInvoke;
                        this.A00 = 1;
                    }
                } while (c0py.A00(objInvoke, this) != c0ay2);
                return c0ay2;
            default:
                C0AY c0ay3 = C0AY.A02;
                int i4 = this.A00;
                if (i4 == 0) {
                    C0AX.A01(obj);
                    interfaceC60174UCe2 = (InterfaceC60174UCe) this.A02;
                    SUB sub = (SUB) this.A03;
                    this.A02 = interfaceC60174UCe2;
                    this.A00 = 1;
                    obj = interfaceC60174UCe2.AAj(sub, this);
                    if (obj == c0ay3) {
                    }
                    TCs tCs = (TCs) obj;
                    List list = tCs.A03;
                    size = list.size();
                    i = 0;
                    while (true) {
                        if (i < size) {
                        }
                        i++;
                    }
                    c03g.element = obj2;
                } else if (i4 == 1) {
                    interfaceC60174UCe2 = (InterfaceC60174UCe) this.A02;
                    C0AX.A01(obj);
                    TCs tCs2 = (TCs) obj;
                    List list2 = tCs2.A03;
                    size = list2.size();
                    i = 0;
                    while (true) {
                        if (i < size) {
                        }
                        i++;
                    }
                    c03g.element = obj2;
                } else {
                    if (i4 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    interfaceC60174UCe2 = (InterfaceC60174UCe) this.A02;
                    C0AX.A01(obj);
                    List list3 = ((TCs) obj).A03;
                    int size2 = list3.size();
                    for (int i5 = 0; i5 < size2; i5++) {
                        if (AbstractC56225RyY.A0Y(list3, i5).A01()) {
                            c03g = (C03G) this.A01;
                            obj2 = S4C.A00;
                            c03g.element = obj2;
                            break;
                        }
                    }
                    SUB sub2 = (SUB) this.A03;
                    this.A02 = interfaceC60174UCe2;
                    this.A00 = 1;
                    obj = interfaceC60174UCe2.AAj(sub2, this);
                    if (obj == c0ay3) {
                        return c0ay3;
                    }
                    TCs tCs22 = (TCs) obj;
                    List list22 = tCs22.A03;
                    size = list22.size();
                    i = 0;
                    while (true) {
                        if (i < size) {
                            C57329SlT c57329SlTA0Y = AbstractC56225RyY.A0Y(list22, i);
                            if (!c57329SlTA0Y.A01() && c57329SlTA0Y.A0E) {
                                z = true;
                                if (c57329SlTA0Y.A0D) {
                                }
                                if (z) {
                                    i++;
                                } else if (AnonymousClass001.A1P(tCs22.A01, 2)) {
                                    c03g = (C03G) this.A01;
                                    obj2 = S4D.A00;
                                } else {
                                    int size3 = list22.size();
                                    for (int i6 = 0; i6 < size3; i6++) {
                                        C57329SlT c57329SlTA0Y2 = AbstractC56225RyY.A0Y(list22, i6);
                                        if (!c57329SlTA0Y2.A01() && !AbstractC57402Smg.A00(c57329SlTA0Y2, ((C0002x1c3886a3) interfaceC60174UCe2).A04.A00, interfaceC60174UCe2.AnP())) {
                                        }
                                    }
                                    SUB sub3 = SUB.A02;
                                    this.A02 = interfaceC60174UCe2;
                                    this.A00 = 2;
                                    obj = interfaceC60174UCe2.AAj(sub3, this);
                                    if (obj == c0ay3) {
                                        return c0ay3;
                                    }
                                }
                            }
                            z = false;
                            if (z) {
                            }
                        } else {
                            c03g = (C03G) this.A01;
                            C57329SlT c57329SlTA0Y3 = AbstractC56225RyY.A0Y(list22, 0);
                            S4B s4b = new S4B();
                            s4b.A00 = c57329SlTA0Y3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            obj2 = s4b;
                        }
                    }
                    c03g.element = obj2;
                }
                break;
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U0V(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f3464$t = i;
        this.A03 = obj;
        this.A01 = obj2;
    }
}

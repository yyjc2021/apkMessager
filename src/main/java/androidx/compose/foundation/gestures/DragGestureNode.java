package androidx.compose.foundation.gestures;

import androidx.compose.p002ui.input.pointer.SuspendingPointerInputModifierNode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC42681u7;
import p000X.AbstractC56408S5c;
import p000X.AbstractC57763Sul;
import p000X.AbstractC58722TbZ;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0RG;
import p000X.C22372AkY;
import p000X.C22389Akp;
import p000X.C22460Am0;
import p000X.C22613AoX;
import p000X.C24750yX;
import p000X.C29009Dkz;
import p000X.C29047Dm9;
import p000X.C43330KdX;
import p000X.C4D0;
import p000X.C58594TYs;
import p000X.C58595TYt;
import p000X.C58598TYw;
import p000X.C58679Tar;
import p000X.EnumC39729Ity;
import p000X.EnumC56735STs;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC43091uq;
import p000X.InterfaceC60160UBq;
import p000X.InterfaceC60170UCa;
import p000X.K2D;
import p000X.S47;
import p000X.S48;
import p000X.S49;
import p000X.S4A;
import p000X.S6O;
import p000X.SUB;
import p000X.T8R;
import p000X.TCs;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class DragGestureNode extends AbstractC56408S5c implements InterfaceC60170UCa {
    public long A00;
    public EnumC56735STs A01;
    public InterfaceC60160UBq A02;
    public Function1 A03;
    public Function1 A04;
    public InterfaceC43091uq A05;
    public boolean A06;
    public boolean A07;
    public C58598TYw A08;
    public SuspendingPointerInputModifierNode A09;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A01(S47 s47, DragGestureNode dragGestureNode, InterfaceC09350Kg interfaceC09350Kg) {
        C22613AoX c22613AoX;
        InterfaceC60160UBq interfaceC60160UBq;
        C58598TYw c58598TYw;
        if (C22613AoX.A03(0, interfaceC09350Kg)) {
            c22613AoX = (C22613AoX) interfaceC09350Kg;
            int i = c22613AoX.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22613AoX.A00 = i - Integer.MIN_VALUE;
            } else {
                c22613AoX = new C22613AoX(dragGestureNode, interfaceC09350Kg, 0);
            }
        }
        Object obj = c22613AoX.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c22613AoX.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C58598TYw c58598TYw2 = dragGestureNode.A08;
            if (c58598TYw2 != null && (interfaceC60160UBq = dragGestureNode.A02) != null) {
                C58594TYs c58594TYs = new C58594TYs();
                c58594TYs.A00 = c58598TYw2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c22613AoX.A01 = s47;
                c22613AoX.A00 = 1;
                if (interfaceC60160UBq.AQJ(c58594TYs, c22613AoX) == c0ay) {
                    return c0ay;
                }
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                c58598TYw = (C58598TYw) c22613AoX.A02;
                s47 = (S47) c22613AoX.A01;
                C0AX.A01(obj);
                dragGestureNode.A08 = c58598TYw;
                long j = s47.A00;
                if (!(dragGestureNode instanceof S4A)) {
                    S49 s49 = (S49) dragGestureNode;
                    if (((AbstractC58722TbZ) s49).A09 && !C24750yX.areEqual(s49.A02, T8R.A00)) {
                        AbstractC42681u7.A02(C0RG.A0N, null, new C29047Dm9(s49, null, 0, j), s49.A07(), 1);
                    }
                }
                return C0Es.A00;
            }
            s47 = (S47) c22613AoX.A01;
            C0AX.A01(obj);
        }
        c58598TYw = new C58598TYw();
        InterfaceC60160UBq interfaceC60160UBq2 = dragGestureNode.A02;
        if (interfaceC60160UBq2 != null) {
            c22613AoX.A01 = s47;
            c22613AoX.A02 = c58598TYw;
            c22613AoX.A00 = 2;
            if (interfaceC60160UBq2.AQJ(c58598TYw, c22613AoX) == c0ay) {
                return c0ay;
            }
        }
        dragGestureNode.A08 = c58598TYw;
        long j2 = s47.A00;
        if (!(dragGestureNode instanceof S4A)) {
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A03(S48 s48, DragGestureNode dragGestureNode, InterfaceC09350Kg interfaceC09350Kg) {
        C22460Am0 c22460Am0;
        if (C22460Am0.A02(1, interfaceC09350Kg)) {
            c22460Am0 = (C22460Am0) interfaceC09350Kg;
            int i = c22460Am0.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c22460Am0.A00 = i - Integer.MIN_VALUE;
            } else {
                c22460Am0 = new C22460Am0(dragGestureNode, interfaceC09350Kg, 1);
            }
        }
        Object obj = c22460Am0.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c22460Am0.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C58598TYw c58598TYw = dragGestureNode.A08;
            if (c58598TYw != null) {
                InterfaceC60160UBq interfaceC60160UBq = dragGestureNode.A02;
                if (interfaceC60160UBq != null) {
                    C58595TYt c58595TYt = new C58595TYt();
                    c58595TYt.A00 = c58598TYw;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c22460Am0.A01 = s48;
                    c22460Am0.A00 = 1;
                    if (interfaceC60160UBq.AQJ(c58595TYt, c22460Am0) == c0ay) {
                        return c0ay;
                    }
                }
            }
            dragGestureNode.A0I(s48.A00);
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        s48 = (S48) c22460Am0.A01;
        C0AX.A01(obj);
        dragGestureNode.A08 = null;
        dragGestureNode.A0I(s48.A00);
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A04(DragGestureNode dragGestureNode, InterfaceC09350Kg interfaceC09350Kg) {
        C29009Dkz c29009Dkz;
        if (C29009Dkz.A03(1, interfaceC09350Kg)) {
            c29009Dkz = (C29009Dkz) interfaceC09350Kg;
            int i = c29009Dkz.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29009Dkz.A00 = i - Integer.MIN_VALUE;
            } else {
                c29009Dkz = new C29009Dkz(dragGestureNode, interfaceC09350Kg, 1);
            }
        }
        Object obj = c29009Dkz.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29009Dkz.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            C58598TYw c58598TYw = dragGestureNode.A08;
            if (c58598TYw != null) {
                InterfaceC60160UBq interfaceC60160UBq = dragGestureNode.A02;
                if (interfaceC60160UBq != null) {
                    C58594TYs c58594TYs = new C58594TYs();
                    c58594TYs.A00 = c58598TYw;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c29009Dkz.A00 = 1;
                    if (interfaceC60160UBq.AQJ(c58594TYs, c29009Dkz) == c0ay) {
                        return c0ay;
                    }
                }
            }
            dragGestureNode.A0I(0L);
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        dragGestureNode.A08 = null;
        dragGestureNode.A0I(0L);
        return C0Es.A00;
    }

    public static final void A05(DragGestureNode dragGestureNode) {
        C58598TYw c58598TYw = dragGestureNode.A08;
        if (c58598TYw != null) {
            InterfaceC60160UBq interfaceC60160UBq = dragGestureNode.A02;
            if (interfaceC60160UBq != null) {
                C58594TYs c58594TYs = new C58594TYs();
                c58594TYs.A00 = c58598TYw;
                AbstractC56408S5c.A02(interfaceC60160UBq, c58594TYs);
            }
            dragGestureNode.A08 = null;
        }
    }

    private void A0I(long j) {
        if (this instanceof S4A) {
            S4A s4a = (S4A) this;
            C4D0 c4d0 = (C4D0) s4a.A08.A02.invoke();
            if (c4d0 == null) {
                throw AnonymousClass001.A0P("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
            }
            AbstractC42681u7.A02(null, null, new C43330KdX(s4a, null, 0, j), c4d0, 3);
            return;
        }
        S49 s49 = (S49) this;
        if (!((AbstractC58722TbZ) s49).A09 || C24750yX.areEqual(s49.A03, T8R.A01)) {
            return;
        }
        AbstractC42681u7.A02(C0RG.A0N, null, new C29047Dm9(s49, null, 1, j), s49.A07(), 1);
    }

    public Object A0H(InterfaceC09350Kg interfaceC09350Kg, Function2 function2) throws Throwable {
        Object objA07;
        if (this instanceof S4A) {
            ScrollingLogic scrollingLogic = ((S4A) this).A07;
            objA07 = scrollingLogic.A05(EnumC39729Ity.A03, interfaceC09350Kg, new C22389Akp(scrollingLogic, function2, null, 5));
        } else {
            S49 s49 = (S49) this;
            K2D k2d = (K2D) s49.A00;
            objA07 = k2d.A01.A07(EnumC39729Ity.A03, interfaceC09350Kg, new C22372AkY(k2d, new C22389Akp(s49, function2, (InterfaceC09350Kg) null, 4, 42), null, 40));
        }
        return objA07 != C0AY.A02 ? C0Es.A00 : objA07;
    }

    public final void A0J(EnumC56735STs enumC56735STs, InterfaceC60160UBq interfaceC60160UBq, Function1 function1, boolean z, boolean z2) {
        this.A04 = function1;
        if (this.A06 != z) {
            this.A06 = z;
            if (!z) {
                A05(this);
                SuspendingPointerInputModifierNode suspendingPointerInputModifierNode = this.A09;
                if (suspendingPointerInputModifierNode != null) {
                    A0G(suspendingPointerInputModifierNode);
                }
                this.A09 = null;
            }
            z2 = true;
        }
        if (!C24750yX.areEqual(this.A02, interfaceC60160UBq)) {
            A05(this);
            this.A02 = interfaceC60160UBq;
        }
        if (this.A01 != enumC56735STs) {
            this.A01 = enumC56735STs;
        } else if (!z2) {
            return;
        }
        SuspendingPointerInputModifierNode suspendingPointerInputModifierNode2 = this.A09;
        if (suspendingPointerInputModifierNode2 != null) {
            suspendingPointerInputModifierNode2.Cs2();
        }
    }

    @Override // p000X.InterfaceC60170UCa
    public /* synthetic */ boolean BUQ() {
        return false;
    }

    @Override // p000X.InterfaceC60170UCa
    /* renamed from: BtC */
    public void CeB() {
        SuspendingPointerInputModifierNode suspendingPointerInputModifierNode = this.A09;
        if (suspendingPointerInputModifierNode != null) {
            suspendingPointerInputModifierNode.CeB();
        }
    }

    public void CL7(TCs tCs, SUB sub, long j) {
        if (this.A06 && this.A09 == null) {
            C58679Tar c58679Tar = new C58679Tar(this, 2);
            TCs tCs2 = AbstractC57763Sul.A00;
            S6O s6o = new S6O(c58679Tar, null);
            A0F(s6o);
            this.A09 = s6o;
        }
        SuspendingPointerInputModifierNode suspendingPointerInputModifierNode = this.A09;
        if (suspendingPointerInputModifierNode != null) {
            suspendingPointerInputModifierNode.CL7(tCs, sub, j);
        }
    }

    @Override // p000X.InterfaceC60170UCa
    public /* synthetic */ boolean D7G() {
        return false;
    }
}

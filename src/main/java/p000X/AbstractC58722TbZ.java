package p000X;

import androidx.compose.foundation.HoverableNode;
import androidx.compose.foundation.gestures.DragGestureNode;
import androidx.compose.foundation.gestures.MouseWheelScrollingLogic;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.ScrollableNestedScrollConnection;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.p002ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.p002ui.input.nestedscroll.NestedScrollNode;
import androidx.compose.p002ui.platform.AndroidComposeView;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.TbZ */
/* loaded from: classes11.dex */
public abstract class AbstractC58722TbZ implements U6A {
    public int A01;
    public AbstractC58722TbZ A02;
    public AbstractC58722TbZ A04;
    public S7C A05;
    public C58728Tbf A06;
    public Function0 A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public C4D0 A0B;
    public boolean A0C;
    public boolean A0D;
    public AbstractC58722TbZ A03 = this;
    public int A00 = -1;

    public static void A06(TS6 ts6, InterfaceC60094U7o interfaceC60094U7o, C0RO c0ro) {
        interfaceC60094U7o.Cvk(ts6, new TGV(null, c0ro));
    }

    public final C4D0 A07() {
        C4D0 c4d0 = this.A0B;
        if (c4d0 != null) {
            return c4d0;
        }
        C43081up c43081upA02 = AbstractC42831uN.A02(((AndroidComposeView) TVU.A05(this)).A06.plus(new C2tq((InterfaceC880948m) ((AndroidComposeView) TVU.A05(this)).A06.get(InterfaceC880948m.A00))));
        this.A0B = c43081upA02;
        return c43081upA02;
    }

    public void A08() {
        String str;
        if (this.A09) {
            str = "node attached multiple times";
        } else {
            if (this.A05 != null) {
                this.A09 = true;
                this.A0C = true;
                return;
            }
            str = "attach invoked on a node without a coordinator";
        }
        AbstractC58463THh.A01(str);
        throw C0RU.createAndThrow();
    }

    public void A09() {
        String str;
        if (!this.A09) {
            str = "Cannot detach a node that is not attached";
        } else if (this.A0C) {
            str = "Must run runAttachLifecycle() before markAsDetached()";
        } else {
            if (!this.A0D) {
                this.A09 = false;
                C4D0 c4d0 = this.A0B;
                if (c4d0 != null) {
                    AbstractC42831uN.A04(new C56436S6k(), c4d0);
                    this.A0B = null;
                    return;
                }
                return;
            }
            str = "Must run runDetachLifecycle() before markAsDetached()";
        }
        AbstractC58463THh.A01(str);
        throw C0RU.createAndThrow();
    }

    public void A0A() {
        if (!this.A09) {
            AbstractC58463THh.A01("reset() called on an unattached node");
            throw C0RU.createAndThrow();
        }
        if (this instanceof C56410S5e) {
            C56410S5e c56410S5e = (C56410S5e) this;
            if (c56410S5e.A0G().BXj()) {
                ((AndroidComposeView) TVU.A05(c56410S5e)).A0a.AFW(8, true, true);
                return;
            }
            return;
        }
        if (!(this instanceof S78)) {
            if (this instanceof S43) {
                S43.A00((S43) this);
            }
        } else {
            S78 s78 = (S78) this;
            InterfaceC60088U7i interfaceC60088U7i = s78.A04;
            if (interfaceC60088U7i != null) {
                interfaceC60088U7i.release();
            }
            s78.A04 = null;
        }
    }

    public void A0B() {
        String str;
        if (!this.A09) {
            str = "Must run markAsAttached() prior to runAttachLifecycle";
        } else {
            if (this.A0C) {
                this.A0C = false;
                if (this instanceof C56407S5b) {
                    ((C56407S5b) this).A00 = true;
                } else if (this instanceof S61) {
                    S61.A01((S61) this, true);
                } else if (this instanceof NestedScrollNode) {
                    NestedScrollNode nestedScrollNode = (NestedScrollNode) this;
                    NestedScrollDispatcher nestedScrollDispatcher = nestedScrollNode.A01;
                    nestedScrollDispatcher.A01 = nestedScrollNode;
                    nestedScrollDispatcher.A00 = null;
                    nestedScrollNode.A02 = null;
                    nestedScrollDispatcher.A02 = new C56252Rz4(nestedScrollNode, 2);
                    nestedScrollDispatcher.A03 = nestedScrollNode.A07();
                } else if (this instanceof C56418S5m) {
                    AbstractC42681u7.A02(null, null, new L74(this, (InterfaceC09350Kg) null, 13), A07(), 3);
                } else if (this instanceof C56414S5i) {
                    C56414S5i c56414S5i = (C56414S5i) this;
                    c56414S5i.A00.A01 = c56414S5i;
                } else if (this instanceof C56413S5h) {
                    AbstractC42681u7.A02(null, null, new C44832L7p(this, null, 3), A07(), 3);
                } else if (this instanceof S74) {
                    AbstractC57411Smp.A00(this, new C50368OOe(this, 34));
                } else if (this instanceof S4A) {
                    S4A s4a = (S4A) this;
                    S4A.A00(s4a);
                    MouseWheelScrollingLogic mouseWheelScrollingLogic = s4a.A04;
                    if (mouseWheelScrollingLogic != null) {
                        mouseWheelScrollingLogic.A03 = TVU.A02(s4a).A0H;
                    }
                } else if (this instanceof S75) {
                    S75 s75 = (S75) this;
                    s75.A0C = S75.A01(s75);
                    S75.A00(s75);
                    if (s75.A06 == null) {
                        InterfaceC60138UAd interfaceC60138UAd = s75.A07;
                        U7J u7j = s75.A0D ? s75.A00 : s75.A01;
                        InterfaceC60047U5h interfaceC60047U5h = s75.A04;
                        EnumC56735STs enumC56735STs = s75.A05;
                        boolean z = s75.A0A;
                        boolean z2 = s75.A0C;
                        InterfaceC60160UBq interfaceC60160UBq = s75.A08;
                        UBN ubn = s75.A03;
                        Function1 function1 = ScrollableKt.A03;
                        S4A s4a2 = new S4A();
                        ((DragGestureNode) s4a2).A01 = enumC56735STs;
                        ((DragGestureNode) s4a2).A04 = function1;
                        ((DragGestureNode) s4a2).A06 = z;
                        ((DragGestureNode) s4a2).A02 = interfaceC60160UBq;
                        ((DragGestureNode) s4a2).A03 = C59831TyN.A00(s4a2, 5);
                        ((DragGestureNode) s4a2).A00 = 0L;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        s4a2.A00 = u7j;
                        s4a2.A03 = interfaceC60047U5h;
                        NestedScrollDispatcher nestedScrollDispatcher2 = new NestedScrollDispatcher();
                        s4a2.A08 = nestedScrollDispatcher2;
                        S6J s6j = new S6J();
                        s6j.A00 = S6J.A02;
                        s6j.A01 = z;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        s4a2.A0F(s6j);
                        s4a2.A05 = s6j;
                        TYS tys = new TYS(ScrollableKt.A02);
                        TYJ tyj = new TYJ();
                        tyj.A00 = tys;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        UE2 ue2 = ScrollableKt.A01;
                        C58591TYo c58591TYo = new C58591TYo();
                        c58591TYo.A01 = tyj;
                        c58591TYo.A02 = ue2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        s4a2.A02 = c58591TYo;
                        U7J u7j2 = s4a2.A00;
                        InterfaceC60047U5h interfaceC60047U5h2 = s4a2.A03;
                        if (interfaceC60047U5h2 == null) {
                            interfaceC60047U5h2 = c58591TYo;
                        }
                        C59819TyB c59819TyBA00 = C59819TyB.A00(s4a2, 13);
                        ScrollingLogic scrollingLogic = new ScrollingLogic();
                        scrollingLogic.A06 = interfaceC60138UAd;
                        scrollingLogic.A01 = u7j2;
                        scrollingLogic.A02 = interfaceC60047U5h2;
                        scrollingLogic.A04 = enumC56735STs;
                        scrollingLogic.A0C = z2;
                        scrollingLogic.A08 = nestedScrollDispatcher2;
                        scrollingLogic.A03 = s4a2;
                        scrollingLogic.A09 = c59819TyBA00;
                        scrollingLogic.A00 = 1;
                        scrollingLogic.A05 = ScrollableKt.A00;
                        scrollingLogic.A07 = new C58586TYi(scrollingLogic);
                        scrollingLogic.A0A = C59831TyN.A00(scrollingLogic, 7);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        s4a2.A07 = scrollingLogic;
                        ScrollableNestedScrollConnection scrollableNestedScrollConnection = new ScrollableNestedScrollConnection();
                        scrollableNestedScrollConnection.A00 = scrollingLogic;
                        scrollableNestedScrollConnection.A01 = z;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        s4a2.A06 = scrollableNestedScrollConnection;
                        C56417S5l c56417S5l = new C56417S5l();
                        c56417S5l.A03 = enumC56735STs;
                        c56417S5l.A04 = scrollingLogic;
                        c56417S5l.A08 = z2;
                        c56417S5l.A02 = ubn;
                        c56417S5l.A01 = new TEO();
                        c56417S5l.A00 = 0L;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        s4a2.A0F(c56417S5l);
                        s4a2.A01 = c56417S5l;
                        NestedScrollNode nestedScrollNode2 = new NestedScrollNode();
                        nestedScrollNode2.A00 = scrollableNestedScrollConnection;
                        nestedScrollNode2.A01 = nestedScrollDispatcher2;
                        nestedScrollNode2.A03 = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        s4a2.A0F(nestedScrollNode2);
                        C56410S5e c56410S5e = new C56410S5e();
                        c56410S5e.A01 = null;
                        c56410S5e.A00 = 2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        s4a2.A0F(c56410S5e);
                        C56419S5n c56419S5n = new C56419S5n();
                        c56419S5n.A00 = c56417S5l;
                        s4a2.A0F(c56419S5n);
                        C59831TyN c59831TyNA00 = C59831TyN.A00(s4a2, 6);
                        S6K s6k = new S6K();
                        s6k.A01 = c59831TyNA00;
                        s6k.A00 = S6K.A02;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        s4a2.A0F(s6k);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        s75.A0F(s4a2);
                        s75.A06 = s4a2;
                    }
                } else if (this instanceof S77) {
                    S77 s77 = (S77) this;
                    s77.CIA();
                    if (!s77.A0A) {
                        S77.A03(s77);
                    }
                    if (s77.A09) {
                        s77.A0F(s77.A0G);
                    }
                }
                this.A0D = true;
                return;
            }
            str = "Must run runAttachLifecycle() only once after markAsAttached()";
        }
        AbstractC58463THh.A01(str);
        throw C0RU.createAndThrow();
    }

    public void A0C() {
        String str;
        if (!this.A09) {
            str = "node detached multiple times";
        } else if (this.A05 == null) {
            str = "detach invoked on a node without a coordinator";
        } else {
            if (this.A0D) {
                this.A0D = false;
                Function0 function0 = this.A07;
                if (function0 != null) {
                    function0.invoke();
                }
                if (this instanceof S5t) {
                    ((S5t) this).A03 = false;
                    return;
                }
                if (this instanceof C56407S5b) {
                    ((C56407S5b) this).A00 = false;
                    return;
                }
                if (this instanceof S61) {
                    S61.A00((S61) this);
                    return;
                }
                if (this instanceof S6O) {
                    ((S6O) this).Cs2();
                    return;
                }
                if (this instanceof S6C) {
                    S6C.A01((S6C) this);
                    return;
                }
                if (this instanceof NestedScrollNode) {
                    NestedScrollNode nestedScrollNode = (NestedScrollNode) this;
                    C03G c03g = new C03G();
                    AbstractC58545TNe.A01(nestedScrollNode, U3P.A00(c03g, 14));
                    NestedScrollNode nestedScrollNode2 = (NestedScrollNode) ((InterfaceC60171UCb) c03g.element);
                    nestedScrollNode.A02 = nestedScrollNode2;
                    NestedScrollDispatcher nestedScrollDispatcher = nestedScrollNode.A01;
                    nestedScrollDispatcher.A00 = nestedScrollNode2;
                    if (nestedScrollDispatcher.A01 == nestedScrollNode) {
                        nestedScrollDispatcher.A01 = null;
                        return;
                    }
                    return;
                }
                if (this instanceof C56410S5e) {
                    C56410S5e c56410S5e = (C56410S5e) this;
                    int iA00 = C56410S5e.A00(c56410S5e);
                    if (iA00 != 0 && iA00 != 2) {
                        if (iA00 != 1 && iA00 != 3) {
                            throw C18N.A16();
                        }
                        return;
                    }
                    UAS uas = ((AndroidComposeView) TVU.A05(c56410S5e)).A0a;
                    uas.AFW(8, true, false);
                    C57167ShZ c57167ShZ = ((C58647TaK) uas).A03;
                    if (c57167ShZ.A04) {
                        return;
                    }
                    c57167ShZ.A03.CmU(new C59930U0l(c57167ShZ, 1));
                    c57167ShZ.A04 = true;
                    return;
                }
                if (this instanceof S6M) {
                    ((S6M) this).A01 = null;
                    return;
                }
                if (this instanceof C56418S5m) {
                    C56418S5m c56418S5m = (C56418S5m) this;
                    C56360S3e c56360S3e = c56418S5m.A05;
                    if (c56360S3e != null) {
                        c56418S5m.A06 = null;
                        AbstractC57407Sml.A00(c56418S5m);
                        TBX tbx = c56360S3e.A02;
                        S3Z s3z = (S3Z) tbx.A01.get(c56418S5m);
                        if (s3z != null) {
                            s3z.A00();
                            Map map = tbx.A01;
                            Object obj = map.get(c56418S5m);
                            if (obj != null) {
                                tbx.A00.remove(obj);
                            }
                            map.remove(c56418S5m);
                            c56360S3e.A04.add(s3z);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (this instanceof C56414S5i) {
                    TS9 ts9 = ((C56414S5i) this).A00;
                    TS9.A01(ts9);
                    ts9.A00 = null;
                    return;
                }
                if (this instanceof HoverableNode) {
                    HoverableNode.A02((HoverableNode) this);
                    return;
                }
                if (this instanceof DragGestureNode) {
                    DragGestureNode dragGestureNode = (DragGestureNode) this;
                    dragGestureNode.A07 = false;
                    DragGestureNode.A05(dragGestureNode);
                    dragGestureNode.A00 = 0L;
                    return;
                }
                if (this instanceof S75) {
                    S75 s75 = (S75) this;
                    U6A u6a = s75.A09;
                    if (u6a != null) {
                        s75.A0G(u6a);
                        return;
                    }
                    return;
                }
                if (this instanceof S77) {
                    S77 s77 = (S77) this;
                    s77.A0H();
                    if (s77.A03 == null) {
                        s77.A02 = null;
                    }
                    U6A u6a2 = s77.A06;
                    if (u6a2 != null) {
                        s77.A0G(u6a2);
                    }
                    s77.A06 = null;
                    return;
                }
                return;
            }
            str = "Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()";
        }
        AbstractC58463THh.A01(str);
        throw C0RU.createAndThrow();
    }

    public void A0D(AbstractC58722TbZ abstractC58722TbZ) {
        if (!(this instanceof AbstractC56408S5c)) {
            this.A03 = abstractC58722TbZ;
            return;
        }
        AbstractC56408S5c abstractC56408S5c = (AbstractC56408S5c) this;
        abstractC56408S5c.A03 = abstractC58722TbZ;
        for (AbstractC58722TbZ abstractC58722TbZ2 = abstractC56408S5c.A00; abstractC58722TbZ2 != null; abstractC58722TbZ2 = abstractC58722TbZ2.A02) {
            abstractC58722TbZ2.A0D(abstractC58722TbZ);
        }
    }

    public void A0E(S7C s7c) {
        if (!(this instanceof AbstractC56408S5c)) {
            this.A05 = s7c;
            return;
        }
        AbstractC56408S5c abstractC56408S5c = (AbstractC56408S5c) this;
        abstractC56408S5c.A05 = s7c;
        for (AbstractC58722TbZ abstractC58722TbZ = abstractC56408S5c.A00; abstractC58722TbZ != null; abstractC58722TbZ = abstractC58722TbZ.A02) {
            abstractC58722TbZ.A0E(s7c);
        }
    }
}

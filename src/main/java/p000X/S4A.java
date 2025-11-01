package p000X;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.compose.foundation.gestures.DragGestureNode;
import androidx.compose.foundation.gestures.MouseWheelScrollingLogic;
import androidx.compose.foundation.gestures.ScrollableKt;
import androidx.compose.foundation.gestures.ScrollableNestedScrollConnection;
import androidx.compose.foundation.gestures.ScrollingLogic;
import androidx.compose.p002ui.input.nestedscroll.NestedScrollDispatcher;
import com.facebook.privacy.e2ee.KeyPairVersion;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S4A extends DragGestureNode implements InterfaceC50573Oao, UCR, InterfaceC60048U5i, UCP {
    public U7J A00;
    public C56417S5l A01;
    public C58591TYo A02;
    public InterfaceC60047U5h A03;
    public MouseWheelScrollingLogic A04;
    public S6J A05;
    public ScrollableNestedScrollConnection A06;
    public ScrollingLogic A07;
    public NestedScrollDispatcher A08;
    public Function2 A09;
    public Function2 A0A;

    public static final void A00(S4A s4a) {
        if (((AbstractC58722TbZ) s4a).A09) {
            InterfaceC60178UCi interfaceC60178UCi = TVU.A02(s4a).A0H;
            C58591TYo c58591TYo = s4a.A02;
            TYS tys = new TYS(interfaceC60178UCi);
            TYJ tyj = new TYJ();
            tyj.A00 = tys;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c58591TYo.A01 = tyj;
        }
    }

    public final void A0K(U7J u7j, UBN ubn, InterfaceC60047U5h interfaceC60047U5h, EnumC56735STs enumC56735STs, InterfaceC60138UAd interfaceC60138UAd, InterfaceC60160UBq interfaceC60160UBq, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        if (((DragGestureNode) this).A06 != z) {
            this.A06.A01 = z;
            this.A05.A01 = z;
            z3 = true;
        } else {
            z3 = false;
        }
        InterfaceC60047U5h interfaceC60047U5h2 = interfaceC60047U5h == null ? this.A02 : interfaceC60047U5h;
        ScrollingLogic scrollingLogic = this.A07;
        NestedScrollDispatcher nestedScrollDispatcher = this.A08;
        boolean z5 = true;
        if (C24750yX.areEqual(scrollingLogic.A06, interfaceC60138UAd)) {
            z4 = false;
        } else {
            scrollingLogic.A06 = interfaceC60138UAd;
            z4 = true;
        }
        scrollingLogic.A01 = u7j;
        EnumC56735STs enumC56735STs2 = scrollingLogic.A04;
        if (enumC56735STs2 != enumC56735STs) {
            scrollingLogic.A04 = enumC56735STs;
            enumC56735STs2 = enumC56735STs;
            z4 = true;
        }
        if (scrollingLogic.A0C != z2) {
            scrollingLogic.A0C = z2;
        } else {
            z5 = z4;
        }
        scrollingLogic.A02 = interfaceC60047U5h2;
        scrollingLogic.A08 = nestedScrollDispatcher;
        C56417S5l c56417S5l = this.A01;
        c56417S5l.A03 = enumC56735STs;
        c56417S5l.A08 = z2;
        c56417S5l.A02 = ubn;
        this.A00 = u7j;
        this.A03 = interfaceC60047U5h;
        Function1 function1 = ScrollableKt.A03;
        EnumC56735STs enumC56735STs3 = EnumC56735STs.A03;
        if (enumC56735STs2 != enumC56735STs3) {
            enumC56735STs3 = EnumC56735STs.A02;
        }
        A0J(enumC56735STs3, interfaceC60160UBq, function1, z, z5);
        if (z3) {
            this.A09 = null;
            this.A0A = null;
            AbstractC57412Smq.A00(this);
        }
    }

    @Override // p000X.InterfaceC50573Oao
    public void A9D(InterfaceC60094U7o interfaceC60094U7o) {
        if (((DragGestureNode) this).A06 && (this.A09 == null || this.A0A == null)) {
            this.A09 = new C59832TyO(this, 0);
            this.A0A = new C43330KdX(this, null, 4);
        }
        Function2 function2 = this.A09;
        if (function2 != null) {
            AbstractC58722TbZ.A06(AbstractC58316T9g.A0J, interfaceC60094U7o, function2);
        }
        Function2 function22 = this.A0A;
        if (function22 != null) {
            interfaceC60094U7o.Cvk(AbstractC58316T9g.A0K, function22);
        }
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BDp() {
        return false;
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BDv() {
        return false;
    }

    @Override // p000X.InterfaceC50573Oao
    public /* synthetic */ boolean BYF() {
        return true;
    }

    @Override // p000X.UCR
    public boolean CAo(KeyEvent keyEvent) {
        long jA0T;
        if (!((DragGestureNode) this).A06) {
            return false;
        }
        if (((keyEvent.getKeyCode() << 32) != AbstractC58314T9b.A0B && (keyEvent.getKeyCode() << 32) != AbstractC58314T9b.A0C) || keyEvent.getAction() != 0 || keyEvent.isCtrlPressed()) {
            return false;
        }
        boolean zA1W = C18O.A1W(this.A07.A04, EnumC56735STs.A03);
        long j = this.A01.A00;
        if (zA1W) {
            float f = (int) (j & KeyPairVersion.UINT32MAX);
            if (!AnonymousClass001.A1O(((keyEvent.getKeyCode() << 32) > AbstractC58314T9b.A0C ? 1 : ((keyEvent.getKeyCode() << 32) == AbstractC58314T9b.A0C ? 0 : -1)))) {
                f = -f;
            }
            jA0T = (AbstractC56224RyX.A0H(0.0f) << 32) | (KeyPairVersion.UINT32MAX & AbstractC56224RyX.A0H(f));
        } else {
            float f2 = (int) (j >> 32);
            if (!AnonymousClass001.A1O(((keyEvent.getKeyCode() << 32) > AbstractC58314T9b.A0C ? 1 : ((keyEvent.getKeyCode() << 32) == AbstractC58314T9b.A0C ? 0 : -1)))) {
                f2 = -f2;
            }
            jA0T = AbstractC56226RyZ.A0T(f2, 0.0f);
        }
        AbstractC42681u7.A02(null, null, new C43330KdX(this, null, 2, jA0T), A07(), 3);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0164  */
    @Override // androidx.compose.foundation.gestures.DragGestureNode, p000X.InterfaceC60170UCa
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CL7(TCs tCs, SUB sub, long j) {
        boolean z;
        List list = tCs.A03;
        int size = list.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (AbstractC165627oS.A1Z(list.get(i), ((DragGestureNode) this).A04)) {
                super.CL7(tCs, sub, j);
                break;
            }
            i++;
        }
        if (((DragGestureNode) this).A06) {
            if (sub == SUB.A03 && tCs.A00 == 6) {
                MouseWheelScrollingLogic mouseWheelScrollingLogic = this.A04;
                if (mouseWheelScrollingLogic == null) {
                    ScrollingLogic scrollingLogic = this.A07;
                    if (!((AbstractC58722TbZ) this).A03.A09) {
                        AbstractC58463THh.A01("Cannot get View because the Modifier node is not currently attached.");
                        throw C0RU.createAndThrow();
                    }
                    Object objA00 = TIq.A00(TVU.A02(this));
                    C24750yX.A0K(objA00, C18M.A00(0));
                    ViewConfiguration viewConfiguration = ViewConfiguration.get(((View) objA00).getContext());
                    C58587TYj c58587TYj = new C58587TYj();
                    c58587TYj.A00 = viewConfiguration;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C43343Kdn c43343Kdn = new C43343Kdn(this, 0);
                    InterfaceC60178UCi interfaceC60178UCi = TVU.A02(this).A0H;
                    mouseWheelScrollingLogic = new MouseWheelScrollingLogic();
                    mouseWheelScrollingLogic.A02 = scrollingLogic;
                    mouseWheelScrollingLogic.A01 = c58587TYj;
                    mouseWheelScrollingLogic.A04 = c43343Kdn;
                    mouseWheelScrollingLogic.A03 = interfaceC60178UCi;
                    mouseWheelScrollingLogic.A06 = AbstractC43111us.A00(C0RG.A00, Integer.MAX_VALUE);
                    mouseWheelScrollingLogic.A00 = new TBU();
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A04 = mouseWheelScrollingLogic;
                }
                C4D0 c4d0A07 = A07();
                if (mouseWheelScrollingLogic.A05 == null) {
                    mouseWheelScrollingLogic.A05 = AbstractC42681u7.A02(null, null, new L74(mouseWheelScrollingLogic, (InterfaceC09350Kg) null, 9), c4d0A07, 3);
                }
            }
            MouseWheelScrollingLogic mouseWheelScrollingLogic2 = this.A04;
            if (mouseWheelScrollingLogic2 != null && sub == SUB.A04 && tCs.A00 == 6) {
                int size2 = list.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    if (AbstractC56225RyY.A0Y(list, i2).A01()) {
                        return;
                    }
                }
                C58587TYj c58587TYj2 = (C58587TYj) mouseWheelScrollingLogic2.A01;
                float f = -c58587TYj2.A00.getScaledVerticalScrollFactor();
                float f2 = -c58587TYj2.A00.getScaledHorizontalScrollFactor();
                C58570TUn c58570TUn = new C58570TUn(0L);
                int size3 = list.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    c58570TUn = new C58570TUn(C58570TUn.A02(c58570TUn.A00, AbstractC56225RyY.A0Y(list, i3).A07));
                }
                long j2 = c58570TUn.A00;
                long jA0S = AbstractC56226RyZ.A0S(AbstractC36439HSu.A01(j2) * f2, AbstractC56224RyX.A04(j2, KeyPairVersion.UINT32MAX) * f);
                ScrollingLogic scrollingLogic2 = mouseWheelScrollingLogic2.A02;
                float fA01 = scrollingLogic2.A01(scrollingLogic2.A03(jA0S));
                if (fA01 != 0.0f) {
                    InterfaceC60138UAd interfaceC60138UAd = scrollingLogic2.A06;
                    if (fA01 > 0.0f ? interfaceC60138UAd.Adq() : interfaceC60138UAd.Adp()) {
                        InterfaceC43091uq interfaceC43091uq = mouseWheelScrollingLogic2.A06;
                        long j3 = ((C57329SlT) AbstractC12100Xa.A0U(list)).A08;
                        C57333SlX c57333SlX = new C57333SlX();
                        c57333SlX.A01 = jA0S;
                        c57333SlX.A00 = j3;
                        c57333SlX.A02 = false;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        z = !(interfaceC43091uq.DGA(c57333SlX) instanceof C43251vD);
                    } else {
                        z = mouseWheelScrollingLogic2.A07;
                    }
                }
                if (z) {
                    int size4 = list.size();
                    for (int i4 = 0; i4 < size4; i4++) {
                        AbstractC56225RyY.A0Y(list, i4).A00();
                    }
                }
            }
        }
    }
}

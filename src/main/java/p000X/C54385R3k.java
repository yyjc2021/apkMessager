package p000X;

import android.graphics.Point;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.draggableview.DraggableViewContainer;
import com.facebook.messaging.model.threadkey.ThreadKey;
import java.util.Iterator;

/* renamed from: X.R3k, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54385R3k implements InterfaceC22196AhU {
    public Point A00;
    public final FbUserSession A01;
    public final ThreadKey A02;
    public final boolean A03;
    public final /* synthetic */ C144316oc A04;

    public C54385R3k(FbUserSession fbUserSession, ThreadKey threadKey, C144316oc c144316oc) {
        C24750yX.A0G(threadKey, 3);
        this.A04 = c144316oc;
        this.A01 = fbUserSession;
        this.A02 = threadKey;
        this.A00 = new Point(0, 0);
        int i = C144316oc.A18;
        this.A03 = AbstractC165617oR.A0A(c144316oc.A0L).orientation == 2;
    }

    @Override // p000X.InterfaceC22196AhU
    public void AOD(float f, float f2) {
        this.A00 = new Point((int) f, (int) f2);
    }

    @Override // p000X.InterfaceC22196AhU
    public void AOE(float f, float f2) {
        Point point = this.A00;
        int i = (int) f;
        if (point.x == i && point.y == ((int) f2)) {
            return;
        }
        C144316oc c144316oc = this.A04;
        int i2 = C144316oc.A18;
        C27574Cxs c27574Cxs = (C27574Cxs) C273418w.A0D(c144316oc.A0U);
        String strValueOf = String.valueOf(this.A02.A0x());
        DraggableViewContainer draggableViewContainer = c144316oc.A05;
        c27574Cxs.A00(strValueOf, C144316oc.A04(draggableViewContainer != null ? draggableViewContainer.A0B : null), null, this.A03);
        this.A00 = new Point(i, (int) f2);
    }

    @Override // p000X.InterfaceC22196AhU
    public void AOF() {
        C144316oc c144316oc = this.A04;
        int i = C144316oc.A18;
        C52794PtU c52794PtU = c144316oc.A0D;
        if (c52794PtU != null) {
            P1A p1aA00 = QlV.A00(c52794PtU.A03.A03, null, null, 0L);
            C1731786q c1731786q = (C1731786q) c144316oc.A10.getValue();
            if (c1731786q != null) {
                c1731786q.A02(p1aA00);
            }
        }
        C27574Cxs c27574Cxs = (C27574Cxs) C273418w.A0D(c144316oc.A0U);
        String strValueOf = String.valueOf(this.A02.A0x());
        DraggableViewContainer draggableViewContainer = c144316oc.A05;
        c27574Cxs.A00(strValueOf, C144316oc.A04(draggableViewContainer != null ? draggableViewContainer.A0B : null), "long", this.A03);
    }

    @Override // p000X.InterfaceC22196AhU
    public void AOH() {
        C144316oc c144316oc = this.A04;
        int i = C144316oc.A18;
        C53898QiE c53898QiE = c144316oc.A0E;
        if (c53898QiE != null) {
            C130476Cb c130476Cb = c53898QiE.A00;
            C130476Cb c130476Cb2 = new C130476Cb(c130476Cb.A00, c130476Cb.A03, c130476Cb.A02, !c130476Cb.A01);
            c53898QiE.A00 = c130476Cb2;
            C61Y c61y = c53898QiE.A01;
            if (c61y != null) {
                c61y.A00(c130476Cb2);
            }
            Iterator it = c53898QiE.A05.iterator();
            while (it.hasNext()) {
                C144316oc.A07(((C144366oi) it.next()).A00, c53898QiE.A00.A01);
            }
        }
        C27574Cxs c27574Cxs = (C27574Cxs) C273418w.A0D(c144316oc.A0U);
        String strValueOf = String.valueOf(this.A02.A0x());
        DraggableViewContainer draggableViewContainer = c144316oc.A05;
        c27574Cxs.A00(strValueOf, C144316oc.A04(draggableViewContainer != null ? draggableViewContainer.A0B : null), "short", this.A03);
    }
}

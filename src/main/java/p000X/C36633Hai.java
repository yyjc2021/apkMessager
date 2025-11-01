package p000X;

import com.facebook.rendercore.RenderTreeNode;
import java.util.List;

/* renamed from: X.Hai */
/* loaded from: classes8.dex */
public final class C36633Hai extends C42131sw {
    public C41973Jsq A00;

    private final C41973Jsq A01() {
        C118825ig c118825ig;
        C2IB c2ib = this.A02;
        if (c2ib == null) {
            return null;
        }
        Object obj = c2ib.A03;
        if (!(obj instanceof C118825ig) || (c118825ig = (C118825ig) obj) == null) {
            return null;
        }
        HYP hypA04 = HYL.A04(c118825ig);
        C2IO.A02("Evaluation Context can only be gotten from the UI Thread");
        return hypA04.A07;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x002e A[LOOP:0: B:53:0x002c->B:54:0x002e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0059 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean A03(C2IB c2ib, RenderTreeNode renderTreeNode, C41973Jsq c41973Jsq) throws Throwable {
        boolean z;
        boolean zA03;
        int iA00;
        int i;
        AbstractC89014Dc abstractC89014Dc = renderTreeNode.A07;
        long jA0M = abstractC89014Dc.A0M();
        c2ib.A02(jA0M);
        boolean zA0O = A0O(renderTreeNode);
        C50372Jt c50372Jt = (C50372Jt) this.A05.A06(jA0M);
        boolean z2 = false;
        if (c50372Jt != null || !zA0O) {
            z = false;
            if (c50372Jt != null) {
                zA03 = true;
                if (c50372Jt.A01.A00() == renderTreeNode.A00()) {
                }
            }
            iA00 = renderTreeNode.A00();
            for (i = 0; i < iA00; i++) {
                zA03 |= A03(c2ib, (RenderTreeNode) ((List) renderTreeNode.A09.getValue()).get(i), c41973Jsq);
            }
            if (c50372Jt != null) {
                return z;
            }
            if (!zA0O) {
                A0H(c50372Jt.A01.A07.A0M());
                return false;
            }
            Object obj = c50372Jt.A04;
            RenderTreeNode renderTreeNode2 = c50372Jt.A01;
            AbstractC89014Dc abstractC89014Dc2 = renderTreeNode2.A07;
            Object obj2 = renderTreeNode2.A08;
            c50372Jt.A01 = renderTreeNode;
            abstractC89014Dc.A0B();
            C20Z c20z = this.A01;
            if (c20z != null) {
                c20z.A03();
            }
            if (zA03 || A0P(abstractC89014Dc2, abstractC89014Dc, obj2, renderTreeNode.A08)) {
                z2 = true;
                try {
                    AbstractC36438HSt.A1V(AbstractC10760Rg.A0Z(C18M.A00(880), abstractC89014Dc.A09()));
                    C24750yX.A0K(abstractC89014Dc2, "null cannot be cast to non-null type com.facebook.rendercore.RenderUnit<kotlin.Any>");
                    A0I(C2JP.A00(), c50372Jt, abstractC89014Dc, abstractC89014Dc2, obj, obj2, renderTreeNode.A08);
                    AbstractC36438HSt.A11();
                } catch (Throwable th) {
                    AbstractC36438HSt.A11();
                    throw th;
                }
            } else if (!c50372Jt.A02) {
                A0L(c50372Jt);
            }
            c50372Jt.A02 = true;
            AbstractC36438HSt.A1V(AbstractC10760Rg.A0Z(C18M.A00(879), abstractC89014Dc.A09()));
            A0K(this.A01, c50372Jt, renderTreeNode);
            AbstractC36438HSt.A11();
            C20Z c20z2 = this.A01;
            if (c20z2 != null) {
                c20z2.A02();
            }
            c50372Jt.A01.A07.A0A();
            return z2;
        }
        A0N(renderTreeNode);
        z = true;
        zA03 = false;
        iA00 = renderTreeNode.A00();
        while (i < iA00) {
        }
        if (c50372Jt != null) {
        }
    }

    @Override // p000X.C42131sw
    public C50372Jt A0B(RenderTreeNode renderTreeNode, Object obj) {
        C24750yX.A0G(renderTreeNode, 0);
        C24750yX.A0G(obj, 1);
        C38986Idk c38986Idk = new C38986Idk(renderTreeNode, obj);
        c38986Idk.A00 = -1;
        return c38986Idk;
    }

    @Override // p000X.C42131sw
    public void A0I(AbstractC56240Ryp abstractC56240Ryp, C50372Jt c50372Jt, AbstractC89014Dc abstractC89014Dc, AbstractC89014Dc abstractC89014Dc2, Object obj, Object obj2, Object obj3) {
        C41973Jsq c41973JsqA01 = this.A00;
        if (c41973JsqA01 == null && (c41973JsqA01 = A01()) == null) {
            super.A0I(abstractC56240Ryp, c50372Jt, abstractC89014Dc, abstractC89014Dc2, obj, obj2, obj3);
            return;
        }
        Object objA06 = this.A05.A06(abstractC89014Dc.A0M());
        C24750yX.A0K(objA06, "null cannot be cast to non-null type com.instagram.common.bloks.signals.BloksMountItem");
        C38986Idk c38986Idk = (C38986Idk) objA06;
        C40886JWp c40886JWpA00 = c38986Idk.A00();
        C36538HXr c36538HXr = HYU.A03;
        Object objA01 = c36538HXr.A01();
        c36538HXr.A02(c40886JWpA00);
        try {
            super.A0I(abstractC56240Ryp, c50372Jt, abstractC89014Dc, abstractC89014Dc2, obj, obj2, obj3);
            c36538HXr.A02(objA01);
            c38986Idk.A02 = c40886JWpA00.A03.A01();
            c38986Idk.A01 = c40886JWpA00.A01;
            c38986Idk.A00 = c41973JsqA01.A00;
        } catch (Throwable th) {
            c36538HXr.A02(objA01);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0022 A[Catch: all -> 0x0047, TryCatch #0 {all -> 0x0047, blocks: (B:33:0x001c, B:35:0x0022, B:37:0x002b, B:38:0x0041), top: B:44:0x001c }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0041 A[Catch: all -> 0x0047, TRY_LEAVE, TryCatch #0 {all -> 0x0047, blocks: (B:33:0x001c, B:35:0x0022, B:37:0x002b, B:38:0x0041), top: B:44:0x001c }] */
    @Override // p000X.C42131sw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0M(C2IB c2ib) {
        C118825ig c118825ig;
        C41973Jsq c41973Jsq;
        Object obj = c2ib.A03;
        try {
            if (obj instanceof C118825ig) {
                c118825ig = (C118825ig) obj;
                if (c118825ig != null) {
                    HYP hypA04 = HYL.A04(c118825ig);
                    C2IO.A02("Evaluation Context can only be gotten from the UI Thread");
                    c41973Jsq = hypA04.A07;
                }
                this.A00 = c41973Jsq;
                if (HYL.A0A(c118825ig)) {
                    super.A0M(c2ib);
                } else {
                    RenderTreeNode renderTreeNode = c2ib.A02;
                    int iA00 = renderTreeNode.A00();
                    for (int i = 0; i < iA00; i++) {
                        A03(c2ib, (RenderTreeNode) ((List) renderTreeNode.A09.getValue()).get(i), this.A00);
                    }
                }
                return;
            }
            c118825ig = null;
            if (HYL.A0A(c118825ig)) {
            }
            return;
        } finally {
            this.A00 = null;
        }
        c41973Jsq = null;
        this.A00 = c41973Jsq;
    }

    @Override // p000X.C42131sw
    public void A0N(RenderTreeNode renderTreeNode) {
        C24750yX.A0G(renderTreeNode, 0);
        C41973Jsq c41973JsqA01 = this.A00;
        if (c41973JsqA01 == null && (c41973JsqA01 = A01()) == null) {
            super.A0N(renderTreeNode);
            return;
        }
        C40886JWp c40886JWp = new C40886JWp(c41973JsqA01.A00);
        C36538HXr c36538HXr = HYU.A03;
        Object objA01 = c36538HXr.A01();
        c36538HXr.A02(c40886JWp);
        try {
            super.A0N(renderTreeNode);
            c36538HXr.A02(objA01);
            Object objA06 = this.A05.A06(renderTreeNode.A07.A0M());
            C24750yX.A0K(objA06, "null cannot be cast to non-null type com.instagram.common.bloks.signals.BloksMountItem");
            C38986Idk c38986Idk = (C38986Idk) objA06;
            c38986Idk.A02 = c40886JWp.A03.A01();
            c38986Idk.A01 = c40886JWp.A01;
            c38986Idk.A00 = c41973JsqA01.A00;
        } catch (Throwable th) {
            c36538HXr.A02(objA01);
            throw th;
        }
    }

    @Override // p000X.C42131sw
    public boolean A0P(AbstractC89014Dc abstractC89014Dc, AbstractC89014Dc abstractC89014Dc2, Object obj, Object obj2) {
        C41973Jsq c41973JsqA01 = this.A00;
        if (c41973JsqA01 == null && (c41973JsqA01 = A01()) == null) {
            return super.A0P(abstractC89014Dc, abstractC89014Dc2, obj, obj2);
        }
        if (abstractC89014Dc == abstractC89014Dc2 && AbstractC36679HbS.A00(obj, obj2)) {
            Object objA06 = this.A05.A06(abstractC89014Dc2.A0M());
            C24750yX.A0K(objA06, "null cannot be cast to non-null type com.instagram.common.bloks.signals.BloksMountItem");
            C38986Idk c38986Idk = (C38986Idk) objA06;
            if (c41973JsqA01.A00 == c38986Idk.A00 || JGF.A00(c41973JsqA01, c38986Idk.A02)) {
                return false;
            }
        }
        return true;
    }
}

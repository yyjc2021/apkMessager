package p000X;

import android.view.View;
import com.facebook.rendercore.RenderTreeNode;

/* renamed from: X.Jk3 */
/* loaded from: classes8.dex */
public final class C41587Jk3 {
    public final AnonymousClass033 A00 = new AnonymousClass033(10);
    public final C118825ig A01;

    public C41587Jk3(C118825ig c118825ig) {
        this.A01 = c118825ig;
    }

    public static final boolean A00(C88974Cx c88974Cx, C36825Hdu c36825Hdu, C36825Hdu c36825Hdu2, C41973Jsq c41973Jsq) {
        C38985Idj c38985Idj;
        C38986Idk c38986Idk;
        if (AbstractC40851qU.A01.Bc3()) {
            HY0.A00();
            AbstractC40851qU.A01("itemNeedsRemount");
        }
        try {
            C36667HbG c36667HbGA02 = c36825Hdu.A00.A02();
            if (c36667HbGA02 != null) {
                Object obj = c36667HbGA02.A03.get(c36825Hdu2.A01);
                if ((obj instanceof C38985Idj) && (c38985Idj = (C38985Idj) obj) != null) {
                    Object obj2 = c36667HbGA02.A02;
                    if (JGF.A00(c41973Jsq.A04(obj2 instanceof J7S ? (J7S) obj2 : null), c38985Idj.A05)) {
                        C2IB c2ib = c36667HbGA02.A01;
                        View view = c88974Cx.A0I;
                        C24750yX.A0K(view, "null cannot be cast to non-null type com.instagram.common.bloks.BloksRenderTreeHostView");
                        C36590Ha1 c36590Ha1 = (C36590Ha1) view;
                        RenderTreeNode[] renderTreeNodeArr = c2ib.A05;
                        int length = renderTreeNodeArr.length;
                        for (int i = 1; i < length; i++) {
                            RenderTreeNode renderTreeNode = renderTreeNodeArr[i];
                            C36633Hai c36633Hai = c36590Ha1.A00;
                            C24750yX.A0G(renderTreeNode, 0);
                            Object objA06 = c36633Hai.A05.A06(renderTreeNode.A07.A0M());
                            if (!(objA06 instanceof C38986Idk) || (c38986Idk = (C38986Idk) objA06) == null || c41973Jsq.A00 == c38986Idk.A00 || JGF.A00(c41973Jsq, c38986Idk.A02)) {
                            }
                        }
                        if (AbstractC40851qU.A01.Bc3()) {
                            AbstractC40851qU.A00();
                        }
                        return false;
                    }
                }
            }
            if (AbstractC40851qU.A01.Bc3()) {
                AbstractC40851qU.A00();
            }
            return true;
        } catch (Throwable th) {
            AbstractC36438HSt.A11();
            throw th;
        }
    }
}

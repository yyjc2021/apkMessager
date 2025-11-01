package p000X;

import android.content.Context;
import android.graphics.Point;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.draggableview.DraggableViewContainer;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.6oi */
/* loaded from: classes4.dex */
public final class C144366oi {
    public final /* synthetic */ C144316oc A00;

    public C144366oi(C144316oc c144316oc) {
        this.A00 = c144316oc;
    }

    public void A00(boolean z) {
        C144316oc c144316oc = this.A00;
        int i = C144316oc.A18;
        DraggableViewContainer draggableViewContainer = c144316oc.A05;
        if (draggableViewContainer != null) {
            if (z) {
                C144316oc.A02(c144316oc);
                FbUserSession fbUserSession = c144316oc.A0P;
                float fAkJ = (float) ((MobileConfigUnsafeContext) C1CO.A08()).AkJ(37165477294703256L);
                int iA00 = C144316oc.A00(c144316oc);
                if (iA00 > 0) {
                    float f = iA00;
                    int i2 = (int) (f / fAkJ);
                    Context context = c144316oc.A0L;
                    int iA03 = AbstractC81593qX.A03(C18N.A0F(context));
                    int iA04 = AbstractC81593qX.A04(C18N.A0F(context), 2.0f);
                    C3Iq c3Iq = c144316oc.A0C;
                    if (c3Iq != null) {
                        C145246qI c145246qI = (C145246qI) C273418w.A0D(c3Iq.A08);
                        ThreadKey threadKey = c3Iq.A01;
                        if (threadKey == null) {
                            throw AnonymousClass001.A0O();
                        }
                        LithoView lithoViewA05 = c145246qI.A05(new C54512R8v(fbUserSession, threadKey, c3Iq));
                        c144316oc.A07 = lithoViewA05;
                        lithoViewA05.setLayoutParams(new FrameLayout.LayoutParams(iA00, i2));
                        c144316oc.A0y.add(lithoViewA05);
                    }
                    C53898QiE c53898QiE = c144316oc.A0E;
                    Integer num = (c53898QiE == null || !c53898QiE.A04) ? C0RG.A0C : C0RG.A00;
                    Point point = new Point((int) ((draggableViewContainer.getWidth() / 2.0f) - (f / 2.0f)), (int) (72.0f * C18N.A0F(context).getDisplayMetrics().density));
                    LithoView lithoView = c144316oc.A07;
                    if (lithoView == null) {
                        throw AnonymousClass001.A0O();
                    }
                    DraggableViewContainer.A03(point, lithoView, null, draggableViewContainer, num, iA00, i2, iA03, iA04, iA03, AbstractC81593qX.A04(C18N.A0F(context), 56.0f), true);
                }
            } else {
                draggableViewContainer.removeView(c144316oc.A07);
            }
        }
        C144316oc.A07(c144316oc, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(boolean z) {
        C144316oc c144316oc = this.A00;
        int i = C144316oc.A18;
        DraggableViewContainer draggableViewContainer = c144316oc.A05;
        if (draggableViewContainer != null) {
            draggableViewContainer.A0E = z;
            LithoView lithoView = c144316oc.A07;
            if (lithoView != null) {
                lithoView.animate().cancel();
                if (!z) {
                    Integer num = C0RG.A0C;
                    C24750yX.A0G(num, 0);
                    draggableViewContainer.A09 = null;
                    DraggableViewContainer.A06(draggableViewContainer, num, true, true);
                    return;
                }
                draggableViewContainer.A09 = new Point((int) ((draggableViewContainer.getWidth() / 2.0f) - (lithoView.getWidth() / 2.0f)), (int) (72.0f * C18N.A0F(c144316oc.A0L).getDisplayMetrics().density));
                DraggableViewContainer.A06(draggableViewContainer, C0RG.A00, true, true);
            } else if (!z) {
                return;
            }
        }
        C144316oc.A07(c144316oc, false);
    }
}

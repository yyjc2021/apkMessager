package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.6iO */
/* loaded from: classes4.dex */
public final class C140856iO extends AEU {
    public Context A00;
    public C1Ae A01;
    public C140846iN A02;

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ JO0 A03(ViewGroup viewGroup) {
        Context context = this.A00;
        C24750yX.A0G(context, 1);
        C9SQ c9sq = new C9SQ(context);
        c9sq.setOrientation(1);
        c9sq.A00 = AnonymousClass001.A0t();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C7LJ(c9sq);
    }

    @Override // p000X.AEU
    public /* bridge */ /* synthetic */ void A04(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC22304AjR interfaceC22304AjR, JO0 jo0, InterfaceC187018r0 interfaceC187018r0) {
        boolean zA0U = C24750yX.A0U(fbUserSession, jo0);
        C24750yX.A0G(interfaceC22304AjR, 2);
        C118265hN c118265hNBG0 = interfaceC22304AjR.BG0();
        if (c118265hNBG0 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ImmutableList immutableListA0z = c118265hNBG0.A0z();
        if (immutableListA0z == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (immutableListA0z.isEmpty()) {
            throw C18N.A0k();
        }
        View view = jo0.A00;
        C24750yX.A0K(view, "null cannot be cast to non-null type com.facebook.messaging.xma.vstacked.VStackedAttachmentContainer");
        C9SQ c9sq = (C9SQ) view;
        int childCount = c9sq.getChildCount();
        int size = immutableListA0z.size();
        for (int i = size; i < childCount; i++) {
            c9sq.getChildAt(i).setVisibility(8);
        }
        for (int i2 = 0; i2 < size; i2++) {
            InterfaceC22305AjS interfaceC22305AjS = (InterfaceC22305AjS) immutableListA0z.get(i2);
            InterfaceC163777l0 interfaceC163777l0A00 = this.A02.A00(interfaceC22305AjS);
            C24750yX.A0K(interfaceC163777l0A00, "null cannot be cast to non-null type com.facebook.messaging.xma.SubattachmentStyleRenderer");
            InterfaceC163787l1 interfaceC163787l1 = (InterfaceC163787l1) interfaceC163777l0A00;
            if (i2 >= c9sq.getChildCount() || interfaceC163787l1 != c9sq.A00.get(i2)) {
                List list = c9sq.A00;
                if (list.size() > i2) {
                    View childAt = c9sq.getChildAt(i2);
                    C24750yX.A0C(childAt);
                    Object obj = list.get(i2);
                    C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.xma.SimpleStyleRenderer<*>");
                    ((AEU) obj).Csm(childAt);
                    list.remove(i2);
                    c9sq.removeViewAt(i2);
                }
                View viewBGc = interfaceC163787l1.BGc(c9sq);
                C181488gO c181488gO = super.A00;
                if (c181488gO == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C24750yX.A0F(interfaceC22305AjS);
                interfaceC163787l1.ABx(viewBGc, fbUserSession, interfaceC187048r6, interfaceC22305AjS, c181488gO, interfaceC187018r0);
                C24750yX.A0G(viewBGc, 2);
                c9sq.A00.add(i2, interfaceC163787l1);
                c9sq.addView(viewBGc, i2);
            } else {
                View childAt2 = c9sq.getChildAt(i2);
                C24750yX.A0C(childAt2);
                C181488gO c181488gO2 = super.A00;
                if (c181488gO2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C24750yX.A0F(interfaceC22305AjS);
                interfaceC163787l1.ABx(childAt2, fbUserSession, interfaceC187048r6, interfaceC22305AjS, c181488gO2, interfaceC187018r0);
                c9sq.getChildAt(i2).setVisibility(zA0U ? 1 : 0);
            }
        }
    }
}

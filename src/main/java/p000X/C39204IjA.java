package p000X;

import android.content.res.Resources;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.xma.hscroll.HScrollAttachmentContainer;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.tiles.UserTileView;
import com.facebook.widget.CustomFrameLayout;

/* renamed from: X.IjA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39204IjA extends CustomFrameLayout implements InterfaceC162927jc {
    public int A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public InterfaceC22325Ajm A06;
    public C181488gO A07;
    public C40786JSg A08;
    public C181358gA A09;
    public C6TL A0A;
    public HScrollAttachmentContainer A0B;
    public UserTileView A0C;

    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(C39204IjA c39204IjA, C181488gO c181488gO) throws Resources.NotFoundException {
        int iA0E;
        int dimensionPixelSize;
        if (c181488gO == null || !c181488gO.A0a) {
            UserTileView userTileView = c39204IjA.A0C;
            C24750yX.A0F(userTileView);
            ViewGroup.MarginLayoutParams marginLayoutParamsA0V = AbstractC36438HSt.A0V(userTileView);
            if (c181488gO != null) {
                C24750yX.A0F(C273418w.A0D(c39204IjA.A02));
                iA0E = (c181488gO.A0a || C8ZE.A00(c181488gO.A0F)) ? AbstractC36438HSt.A0E(c39204IjA) : AbstractC36437HSs.A0H(marginLayoutParamsA0V, ((ViewGroup.LayoutParams) marginLayoutParamsA0V).width);
                dimensionPixelSize = c39204IjA.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f190091);
            }
        } else {
            Resources resources = c39204IjA.getResources();
            iA0E = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19002a);
            dimensionPixelSize = resources.getDimensionPixelOffset(C01882._name_removed__res_0x7f190009);
        }
        HScrollAttachmentContainer hScrollAttachmentContainer = c39204IjA.A0B;
        C24750yX.A0F(hScrollAttachmentContainer);
        C39247IkO c39247IkO = hScrollAttachmentContainer.A05;
        if (c39247IkO != null) {
            ViewGroup.LayoutParams layoutParams = c39247IkO.getLayoutParams();
            C24750yX.A0K(layoutParams, AbstractC165597oP.A00(0));
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = iA0E;
            marginLayoutParams.rightMargin = dimensionPixelSize;
            C39247IkO c39247IkO2 = hScrollAttachmentContainer.A05;
            if (c39247IkO2 != null) {
                c39247IkO2.setLayoutParams(marginLayoutParams);
                return;
            }
        }
        C24750yX.A0O("viewPager");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC162927jc
    public /* bridge */ /* synthetic */ C181488gO AiX() {
        C181488gO c181488gO = this.A07;
        C24750yX.A0F(c181488gO);
        return c181488gO;
    }
}

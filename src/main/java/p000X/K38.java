package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.business.inboxads.common.InboxAdsData;
import com.facebook.messaging.business.inboxads.mediaviewer.InboxAdsMediaViewerGalleryFragment;
import com.facebook.messaging.xma.hscroll.HScrollAttachmentContainer;
import com.facebook.orca.R;
import com.facebook.user.tiles.UserTileView;

/* loaded from: classes8.dex */
public final class K38 implements InterfaceC12370Yv {

    /* renamed from: $t */
    public final int f2350$t;
    public final Object A00;
    public final Object A01;

    public K38(Object obj, Object obj2, int i) {
        this.f2350$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ4(int i) {
        if (this.f2350$t != 0) {
            ((HScrollAttachmentContainer) this.A01).A08 = AnonymousClass001.A1N(i);
        }
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ5(int i, float f, int i2) {
        if (this.f2350$t != 0) {
            HScrollAttachmentContainer hScrollAttachmentContainer = (HScrollAttachmentContainer) this.A01;
            if (hScrollAttachmentContainer.A08) {
                hScrollAttachmentContainer.invalidate();
            }
            C40682JNz c40682JNz = hScrollAttachmentContainer.A02;
            if (c40682JNz != null) {
                C39204IjA c39204IjA = c40682JNz.A00;
                UserTileView userTileView = c39204IjA.A0C;
                C24750yX.A0F(userTileView);
                if (userTileView.getVisibility() == 8 || i != 0) {
                    return;
                }
                userTileView.setVisibility(((float) i2) >= AbstractC36435HSq.A04(userTileView) * 2.0f ? 4 : c39204IjA.A00);
            }
        }
    }

    @Override // p000X.InterfaceC12370Yv
    public void CJ6(int i) {
        C181488gO c181488gO;
        if (this.f2350$t != 0) {
            HScrollAttachmentContainer hScrollAttachmentContainer = (HScrollAttachmentContainer) this.A01;
            J8R j8r = hScrollAttachmentContainer.A04;
            if (j8r == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            FbUserSession fbUserSession = (FbUserSession) this.A00;
            String str = hScrollAttachmentContainer.A07;
            if (str == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            j8r.A01(fbUserSession, (InterfaceC22305AjS) AbstractC93744aC.A0g(hScrollAttachmentContainer.A0U().A0A, i), str, i);
            C40682JNz c40682JNz = hScrollAttachmentContainer.A02;
            if (c40682JNz == null || (c181488gO = c40682JNz.A00.A07) == null) {
                return;
            }
            c181488gO.A06.A01(i);
            return;
        }
        InboxAdsMediaViewerGalleryFragment inboxAdsMediaViewerGalleryFragment = (InboxAdsMediaViewerGalleryFragment) this.A00;
        View view = inboxAdsMediaViewerGalleryFragment.mView;
        if (view != null) {
            CallerContext callerContext = InboxAdsMediaViewerGalleryFragment.A06;
            AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b00ce).setVisibility(0);
        }
        CallerContext callerContext2 = InboxAdsMediaViewerGalleryFragment.A06;
        C36831iR c36831iR = inboxAdsMediaViewerGalleryFragment.A05;
        AnonymousClass066.A00(inboxAdsMediaViewerGalleryFragment.A00);
        InboxAdsData inboxAdsData = inboxAdsMediaViewerGalleryFragment.A01;
        String str2 = inboxAdsData.A0F;
        int i2 = AbstractC121995on.A00(inboxAdsData).A01;
        C24750yX.A0G(str2, 1);
        C62112rg c62112rgA0A = C18O.A0A(C36831iR.A00(c36831iR), "inbox_ad_media_viewer_swipe");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("ad_position", String.valueOf(i2));
            c62112rgA0A.A7f("client_token", str2);
            c62112rgA0A.A7f("item_id", String.valueOf(i));
            c62112rgA0A.Beo();
        }
        C39241IkE c39241IkE = (C39241IkE) ((View) this.A01).findViewWithTag(AbstractC10760Rg.A0Z("InboxAdsMediaViewerGalleryPagerTag", Integer.toString(i)));
        if (c39241IkE != null) {
            AbstractC07540Bh.A02(c39241IkE, R.id._name_removed__res_0x7f0b1735).setVisibility(0);
            if (c39241IkE.A07 == C0RG.A0C) {
                C39241IkE.A00(c39241IkE.A00, c39241IkE, c39241IkE.A06, c39241IkE.A03.A0G);
            }
        }
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.stickers.model.StickerTag;
import com.facebook.xapp.messaging.composer.sticker.event.StickerTagClickEvent;
import com.facebook.xapp.messaging.composer.sticker.event.StickerTagsImpressionEvent;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BzV, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25617BzV extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;
    public C89744Gn A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A04;

    public C25617BzV() {
        super("StickerTagsSectionComponent");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        C89744Gn c89744Gn2;
        int i = c89744Gn.A01;
        if (i == 239257522) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq = c1gf.A01;
            C41681s6 c41681s6 = c1gf.A00;
            StickerTag stickerTag = (StickerTag) ((C2QO) obj).A01;
            FbUserSession fbUserSession = ((C25617BzV) c4aq).A00;
            C24750yX.A0I(c41681s6, fbUserSession);
            C24750yX.A0G(stickerTag, 2);
            C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
            anonymousClass273A01.A1P(C01882._name_removed__res_0x7f19001f);
            C29Y c29y = C29X.A02;
            C29X c29xA0W = AbstractC22360AkL.A0W(null, new C22393Akt(21, c41681s6, stickerTag), 2);
            C24929Bni c24929Bni = new C24929Bni();
            c24929Bni.A00 = fbUserSession;
            c24929Bni.A02 = stickerTag;
            c24929Bni.A01 = c29xA0W;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return AbstractC22354AkF.A0d(AbstractC22352AkD.A0S(c24929Bni, anonymousClass273A01), c2q5A0X);
        }
        if (i == 1807440369) {
            C1GF c1gf2 = c89744Gn.A00;
            C4AQ c4aq2 = c1gf2.A01;
            C44101wk c44101wk = (C44101wk) c1gf2.A00;
            String str = (String) c89744Gn.A03[0];
            C25617BzV c25617BzV = (C25617BzV) c4aq2;
            String str2 = c25617BzV.A03;
            String str3 = c25617BzV.A02;
            C24750yX.A0G(c44101wk, 0);
            if (c44101wk.A0V() != null && (c89744Gn2 = ((C25617BzV) c44101wk.A0V()).A01) != null && str != null) {
                if (str2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (str3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                StickerTagClickEvent stickerTagClickEvent = new StickerTagClickEvent();
                stickerTagClickEvent.A00 = str;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C170877yM.A00(c89744Gn2, stickerTagClickEvent);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0X(C45201yg c45201yg, C44101wk c44101wk, int i, int i2, int i3, long j, boolean z, boolean z2) {
        C89744Gn c89744Gn;
        List list = this.A04;
        String str = this.A03;
        String str2 = this.A02;
        C24750yX.A0G(c44101wk, 0);
        if (!z || list == null || list.isEmpty() || c44101wk.A0V() == null || (c89744Gn = ((C25617BzV) c44101wk.A0V()).A01) == null) {
            return;
        }
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (str2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        StickerTagsImpressionEvent stickerTagsImpressionEvent = new StickerTagsImpressionEvent();
        stickerTagsImpressionEvent.A00 = C18N.A0d(list);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C170877yM.A00(c89744Gn, stickerTagsImpressionEvent);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        List list = this.A04;
        C45131yY c45131yYA0N = AbstractC22355AkG.A0N(c44101wk, 0);
        C2Q1 c2q1A0U = AbstractC22353AkE.A0U(c44101wk, list);
        c2q1A0U.A05(AbstractC90174Ip.A0C(c44101wk, C25617BzV.class, "StickerTagsSectionComponent"));
        c45131yYA0N.A00(c2q1A0U);
        C45141yZ c45141yZ = c45131yYA0N.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25617BzV c25617BzV = (C25617BzV) abstractC874845h;
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c25617BzV.A00;
                if (fbUserSession == null) {
                    if (fbUserSession2 != null) {
                        return false;
                    }
                }
                String str = this.A02;
                String str2 = c25617BzV.A02;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
                String str3 = this.A03;
                String str4 = c25617BzV.A03;
                if (str3 != null) {
                    if (!str3.equals(str4)) {
                        return false;
                    }
                } else if (str4 != null) {
                    return false;
                }
                List list = this.A04;
                List list2 = c25617BzV.A04;
                if (list != null) {
                    if (!list.equals(list2)) {
                        return false;
                    }
                } else if (list2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.p116ui.emoji.model.Emoji;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BzY, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25620BzY extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.COLOR)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC77103i2 A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A04;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A05;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A06;

    public C25620BzY() {
        super("ComposerEmojiCategorySectionComponent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        C9MB c9mb;
        if (c89744Gn.A01 != 239257522) {
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        Emoji emoji = (Emoji) ((C2QO) obj).A01;
        C25620BzY c25620BzY = (C25620BzY) c4aq;
        FbUserSession fbUserSession = c25620BzY.A01;
        InterfaceC77103i2 interfaceC77103i2 = c25620BzY.A03;
        boolean z = c25620BzY.A06;
        int i = c25620BzY.A00;
        Integer num = c25620BzY.A04;
        C89744Gn c89744Gn2 = c25620BzY.A02;
        AbstractC93764aE.A13(c41681s6, fbUserSession, interfaceC77103i2);
        C24750yX.A0G(emoji, 7);
        C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
        if (interfaceC77103i2.BRp(emoji)) {
            C29Y c29y = C29X.A02;
            C24750yX.A0G(c29y, 9);
            C25087BqG c25087BqG = new C25087BqG();
            c25087BqG.A05 = emoji;
            c25087BqG.A04 = interfaceC77103i2;
            c25087BqG.A01 = fbUserSession;
            c25087BqG.A08 = z;
            c25087BqG.A00 = i;
            c25087BqG.A06 = num;
            c25087BqG.A07 = null;
            c25087BqG.A02 = c89744Gn2;
            c25087BqG.A03 = c29y;
            c9mb = c25087BqG;
        } else {
            C29Y c29y2 = C29X.A02;
            C24750yX.A0G(c29y2, 9);
            C9MB c9mb2 = new C9MB();
            c9mb2.A00 = fbUserSession;
            c9mb2.A04 = emoji;
            c9mb2.A03 = interfaceC77103i2;
            c9mb2.A07 = z;
            c9mb2.A05 = num;
            c9mb2.A06 = null;
            c9mb2.A01 = c89744Gn2;
            c9mb2.A02 = c29y2;
            c9mb = c9mb2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC22354AkF.A0d(c9mb, c2q5A0X);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0d(C44101wk c44101wk) {
        List list = this.A05;
        C24750yX.A0I(c44101wk, list);
        AbstractC90174Ip.A0L(c44101wk, C0RG.A0C, null, list.isEmpty());
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        List list = this.A05;
        AbstractC93754aD.A1K(c44101wk, list);
        AbstractC90174Ip.A0L(c44101wk, C0RG.A0C, null, list.isEmpty());
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C2Q1 c2q1A0U = AbstractC22353AkE.A0U(c44101wk, list);
        c2q1A0U.A05(AbstractC90174Ip.A0C(c44101wk, C25620BzY.class, "ComposerEmojiCategorySectionComponent"));
        c45131yYA0W.A00(c2q1A0U);
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25620BzY c25620BzY = (C25620BzY) abstractC874845h;
                C89744Gn c89744Gn = this.A02;
                C89744Gn c89744Gn2 = c25620BzY.A02;
                if (c89744Gn != null) {
                    if (c89744Gn.isEquivalentTo(c89744Gn2)) {
                    }
                } else if (c89744Gn2 != null) {
                    return false;
                }
                Integer num = this.A04;
                Integer num2 = c25620BzY.A04;
                if (num != null) {
                    if (!num.equals(num2)) {
                        return false;
                    }
                } else if (num2 != null) {
                    return false;
                }
                InterfaceC77103i2 interfaceC77103i2 = this.A03;
                InterfaceC77103i2 interfaceC77103i22 = c25620BzY.A03;
                if (interfaceC77103i2 != null) {
                    if (!interfaceC77103i2.equals(interfaceC77103i22)) {
                        return false;
                    }
                } else if (interfaceC77103i22 != null) {
                    return false;
                }
                List list = this.A05;
                List list2 = c25620BzY.A05;
                if (list != null) {
                    if (!list.equals(list2)) {
                        return false;
                    }
                } else if (list2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A01;
                FbUserSession fbUserSession2 = c25620BzY.A01;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A06 != c25620BzY.A06 || this.A00 != c25620BzY.A00) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}

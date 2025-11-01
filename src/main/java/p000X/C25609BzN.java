package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BzN */
/* loaded from: classes6.dex */
public final class C25609BzN extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Drawable A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Drawable A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30099E8l A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A04;

    public C25609BzN() {
        super("AvatarQuickReactionsPickerSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        Object obj2;
        Object obj3;
        int i = c89744Gn.A01;
        if (i == 851046848) {
            C82803sj c82803sj = (C82803sj) obj;
            BWR bwr = (BWR) c82803sj.A01;
            BWR bwr2 = (BWR) c82803sj.A00;
            C18P.A1I(bwr, bwr2);
            obj2 = bwr.sticker;
            obj3 = bwr2.sticker;
        } else {
            if (i != 947264300) {
                if (i != 1463818325) {
                    return null;
                }
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                BWR bwr3 = (BWR) ((C2QO) obj).A01;
                C25609BzN c25609BzN = (C25609BzN) c4aq;
                InterfaceC30099E8l interfaceC30099E8l = c25609BzN.A03;
                Drawable drawable = c25609BzN.A01;
                Drawable drawable2 = c25609BzN.A02;
                int i2 = c25609BzN.A00;
                C24750yX.A0G(c41681s6, 0);
                C18Q.A0W(interfaceC30099E8l, drawable, drawable2);
                C24750yX.A0G(bwr3, 6);
                C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
                AnonymousClass273 anonymousClass273A00 = AbstractC474926y.A00(c41681s6);
                anonymousClass273A00.A2V();
                C24978BoV c24978BoV = new C24978BoV();
                c24978BoV.A03 = bwr3;
                c24978BoV.A02 = interfaceC30099E8l;
                c24978BoV.A00 = drawable;
                c24978BoV.A01 = drawable2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                anonymousClass273A00.A2P(c24978BoV);
                anonymousClass273A00.A0z(6.0f);
                c2q5A0X.A03(anonymousClass273A00);
                c2q5A0X.A00(i2);
                return new C2Q6(c2q5A0X);
            }
            C2QD c2qd = (C2QD) obj;
            BWR bwr4 = (BWR) c2qd.A01;
            BWR bwr5 = (BWR) c2qd.A00;
            C18P.A1I(bwr4, bwr5);
            obj2 = bwr4.sticker.f1127id;
            obj3 = bwr5.sticker.f1127id;
        }
        return Boolean.valueOf(C24750yX.areEqual(obj2, obj3));
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        List list = this.A04;
        C18O.A1K(c44101wk, 0, list);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C2Pu c2PuA0W = null;
        if (!list.isEmpty()) {
            C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
            C2IM c2imA05 = C2IK.A05(c44101wk, 0);
            c2imA05.A34(c44101wk.A0P(2132018994));
            c2imA05.A2o(-7829368);
            C29Y c29y = C29X.A02;
            AbstractC49322Fi.A00(c2imA05, AbstractC22362AkN.A0I(null, 20.0d, 0));
            c2PuA0W = AbstractC22358AkJ.A0W(c2imA05.A2N(), c51502PvA00);
        }
        c45131yYA0W.A01(c2PuA0W);
        return AbstractC22363AkO.A0R(c45131yYA0W, c44101wk, AbstractC22353AkE.A0U(c44101wk, list), C25609BzN.class, "AvatarQuickReactionsPickerSection");
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L52;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25609BzN c25609BzN = (C25609BzN) abstractC874845h;
                Drawable drawable = this.A01;
                Drawable drawable2 = c25609BzN.A01;
                if (drawable == null) {
                    if (drawable2 != null) {
                        return false;
                    }
                }
                Drawable drawable3 = this.A02;
                Drawable drawable4 = c25609BzN.A02;
                if (drawable3 != null) {
                    if (!drawable3.equals(drawable4)) {
                        return false;
                    }
                } else if (drawable4 != null) {
                    return false;
                }
                List list = this.A04;
                List list2 = c25609BzN.A04;
                if (list != null) {
                    if (!list.equals(list2)) {
                        return false;
                    }
                } else if (list2 != null) {
                    return false;
                }
                InterfaceC30099E8l interfaceC30099E8l = this.A03;
                InterfaceC30099E8l interfaceC30099E8l2 = c25609BzN.A03;
                if (interfaceC30099E8l != null) {
                    if (!interfaceC30099E8l.equals(interfaceC30099E8l2)) {
                        return false;
                    }
                } else if (interfaceC30099E8l2 != null) {
                    return false;
                }
                if (this.A00 != c25609BzN.A00) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.emoji.model.Emoji;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.BwT, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25429BwT extends AbstractC63432tz {
    public static final AbstractC89334Eq A0I;
    public static final ReactionsSet A0J;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public AbstractC89334Eq A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;

    @Comparable(type = 15)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC874845h A05;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C52082Sn A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44603KzN A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public E7X A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public E9O A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ReactionsSet A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC82773sf A0B;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0E;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public HashSet A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0H;

    static {
        C18170lm c18170lm = C18170lm.A00;
        A0J = new ReactionsSet(c18170lm, c18170lm);
        A0I = new EOw(1);
    }

    public C25429BwT() {
        super("EmojiPickerCollectionComponent");
        this.A0A = A0J;
        this.A02 = 0;
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        AbstractC874845h abstractC874845h;
        int i = c89744Gn.A01;
        if (i != -1365100522) {
            abstractC874845h = null;
            if (i == -1048037474) {
                C1GB.A04(c89744Gn, obj);
                return null;
            }
            if (i == 1357096896) {
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                C89744Gn c89744Gn2 = ((C26740Cin) obj).A00;
                C25429BwT c25429BwT = (C25429BwT) c4aq;
                FbUserSession fbUserSession = c25429BwT.A04;
                MigColorScheme migColorScheme = c25429BwT.A0C;
                boolean z = c25429BwT.A0G;
                InterfaceC82773sf interfaceC82773sf = c25429BwT.A0B;
                String str = c25429BwT.A0E;
                C24750yX.A0G(c41681s6, 0);
                C18P.A1I(fbUserSession, migColorScheme);
                C24750yX.A0G(c89744Gn2, 6);
                if (z) {
                    C480129k c480129kA05 = C29h.A05(c41681s6);
                    c480129kA05.A2P(fbUserSession);
                    DQ7 dq7 = new DQ7(c41681s6, c89744Gn2, str);
                    C29h c29h = c480129kA05.A01;
                    c29h.A05 = dq7;
                    c29h.A06 = interfaceC82773sf;
                    AbstractC22356AkH.A1I(c480129kA05, migColorScheme);
                    c29h.A00 = 3;
                    c29h.A0C = false;
                    c480129kA05.A0P();
                    AbstractC165617oR.A1C(c480129kA05, EnumC45451zD.A05);
                    return c480129kA05.A2N();
                }
            }
        } else {
            C27094Col c27094Col = (C27094Col) obj;
            C1GF c1gf2 = c89744Gn.A00;
            C4AQ c4aq2 = c1gf2.A01;
            C41681s6 c41681s62 = c1gf2.A00;
            C44101wk c44101wk = c27094Col.A00;
            String str2 = c27094Col.A01;
            C25429BwT c25429BwT2 = (C25429BwT) c4aq2;
            FbUserSession fbUserSession2 = c25429BwT2.A04;
            abstractC874845h = c25429BwT2.A05;
            E7X e7x = c25429BwT2.A08;
            int i2 = c25429BwT2.A01;
            MigColorScheme migColorScheme2 = c25429BwT2.A0C;
            E9O e9o = c25429BwT2.A09;
            ReactionsSet reactionsSet = c25429BwT2.A0A;
            int i3 = c25429BwT2.A02;
            HashSet hashSet = c25429BwT2.A0F;
            Integer num = c25429BwT2.A0D;
            C24750yX.A0G(c41681s62, 0);
            AbstractC93764aE.A0j(1, fbUserSession2, abstractC874845h, e7x);
            AbstractC165617oR.A1W(migColorScheme2, 5, c44101wk);
            C24750yX.A0G(str2, 13);
            if (!AbstractC29281Ij.A09(str2)) {
                Collection collectionA00 = ((C209409xW) C272118f.A01(69521)).A00(str2);
                if (collectionA00.isEmpty()) {
                    C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
                    String strA08 = AbstractC480029j.A08(new C479229a(c41681s62), 2132026163);
                    String strA082 = AbstractC480029j.A08(new C479229a(c41681s62), 2132026163);
                    C24596BiL c24596BiL = new C24596BiL();
                    c24596BiL.A00 = fbUserSession2;
                    c24596BiL.A03 = strA08;
                    c24596BiL.A04 = strA082;
                    c24596BiL.A02 = migColorScheme2;
                    c24596BiL.A05 = false;
                    c24596BiL.A01 = null;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return AbstractC22358AkJ.A0W(c24596BiL, c51502PvA00);
                }
                if (hashSet != null) {
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    for (Object obj2 : collectionA00) {
                        if (!hashSet.contains(((Emoji) obj2).A00())) {
                            arrayListA0t.add(obj2);
                        }
                    }
                    collectionA00 = AbstractC12100Xa.A0x(arrayListA0t);
                }
                List listA9E = i3 != 0 ? ((InterfaceC77103i2) C272118f.A01(66287)).A9E(AbstractC12100Xa.A0m(collectionA00), i3) : AbstractC12100Xa.A0m(collectionA00);
                C25636Bzo c25636Bzo = new C25636Bzo();
                C41731sB c41731sB = c44101wk.A0E;
                c25636Bzo.A01 = fbUserSession2;
                c25636Bzo.A0B = AbstractC26368CcK.A00(CL1.A03, reactionsSet, listA9E);
                c25636Bzo.A05 = reactionsSet;
                c25636Bzo.A09 = c41731sB.A0C(2132026164);
                c25636Bzo.A0A = c41731sB.A0C(2132026164);
                c25636Bzo.A02 = e7x;
                c25636Bzo.A0D = true;
                c25636Bzo.A00 = i2;
                c25636Bzo.A08 = num;
                c25636Bzo.A06 = migColorScheme2;
                c25636Bzo.A03 = e9o;
                c25636Bzo.A0C = false;
                return c25636Bzo;
            }
        }
        return abstractC874845h;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        FbUserSession fbUserSession = this.A04;
        InterfaceC44603KzN interfaceC44603KzN = this.A07;
        int i = this.A00;
        boolean z = this.A0G;
        C52082Sn c52082Sn = this.A06;
        AbstractC89334Eq abstractC89334Eq = this.A03;
        boolean z2 = this.A0H;
        boolean zA1a = AbstractC22361AkM.A1a(c41681s6, fbUserSession, interfaceC44603KzN);
        if (z) {
            ((C209409xW) C272118f.A01(69521)).A01(fbUserSession);
        }
        BWW bwwA05 = C25483BxL.A05(c41681s6);
        bwwA05.A01.A0A = interfaceC44603KzN;
        bwwA05.A01.A07 = c41681s6.A0D(C25429BwT.class, "EmojiPickerCollectionComponent", 1357096896);
        C89744Gn c89744GnA0D = c41681s6.A0D(C25429BwT.class, "EmojiPickerCollectionComponent", -1365100522);
        C25483BxL c25483BxL = bwwA05.A01;
        c25483BxL.A08 = c89744GnA0D;
        c25483BxL.A09 = c52082Sn;
        c25483BxL.A0B = zA1a;
        c25483BxL.A00 = i;
        bwwA05.A0b(100.0f);
        bwwA05.A0q(100.0f);
        c25483BxL.A0C = z2;
        if (z || abstractC89334Eq != null) {
            c25483BxL.A01 = new C22964Aub(zA1a ? 1 : 0, abstractC89334Eq, z);
        }
        bwwA05.A0D();
        C25483BxL c25483BxL2 = bwwA05.A01;
        C24750yX.A0C(c25483BxL2);
        return c25483BxL2;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A0F, this.A0C, this.A05, this.A0D, this.A06, this.A04, Integer.valueOf(this.A00), C18N.A0g(), Boolean.valueOf(this.A0G), Integer.valueOf(this.A01), this.A08, this.A03, Boolean.valueOf(this.A0H), this.A07, this.A0B, this.A0E, this.A0A, Integer.valueOf(this.A02), this.A09};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C25429BwT c25429BwT = (C25429BwT) super.makeShallowCopy();
        AbstractC874845h abstractC874845h = c25429BwT.A05;
        c25429BwT.A05 = abstractC874845h != null ? abstractC874845h.A0k(false) : null;
        return c25429BwT;
    }
}

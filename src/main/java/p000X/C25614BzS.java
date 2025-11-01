package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.BzS, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25614BzS extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30105E8r A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22041Aed A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30138E9y A08;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0B;

    public C25614BzS() {
        super("EmojiCustomizationSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        if (c89744Gn.A01 != 1463818325) {
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        Emoji emoji = (Emoji) ((C2QO) obj).A01;
        C25614BzS c25614BzS = (C25614BzS) c4aq;
        InterfaceC30138E9y interfaceC30138E9y = c25614BzS.A08;
        Drawable drawable = c25614BzS.A02;
        InterfaceC30105E8r interfaceC30105E8r = c25614BzS.A06;
        int i = c25614BzS.A00;
        InterfaceC22041Aed interfaceC22041Aed = c25614BzS.A07;
        String str = c25614BzS.A0A;
        Drawable drawable2 = c25614BzS.A03;
        int i2 = c25614BzS.A01;
        FbUserSession fbUserSession = c25614BzS.A04;
        MigColorScheme migColorScheme = c25614BzS.A05;
        boolean z = c25614BzS.A0B;
        C24750yX.A0I(c41681s6, interfaceC30138E9y);
        C18O.A1N(interfaceC30105E8r, 3, interfaceC22041Aed);
        C18O.A1Q(drawable2, 7, fbUserSession);
        AbstractC165617oR.A1W(migColorScheme, 10, emoji);
        C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
        boolean zAreEqual = C24750yX.areEqual(emoji.A00(), str);
        C24799Blc c24799Blc = new C24799Blc();
        c24799Blc.A00 = drawable;
        c24799Blc.A08 = zAreEqual;
        c24799Blc.A01 = drawable2;
        c24799Blc.A06 = interfaceC22041Aed;
        c24799Blc.A07 = interfaceC30138E9y;
        c24799Blc.A05 = interfaceC30105E8r;
        c24799Blc.A02 = fbUserSession;
        c24799Blc.A03 = migColorScheme;
        c24799Blc.A04 = emoji;
        c24799Blc.A09 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2q5A0X.A00 = new C24893Bn8(c24799Blc, i);
        c2q5A0X.A00(i2);
        return new C2Q6(c2q5A0X);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C2Pu c2PuA0W;
        InterfaceC30138E9y interfaceC30138E9y = this.A08;
        Drawable drawable = this.A02;
        InterfaceC30105E8r interfaceC30105E8r = this.A06;
        ImmutableList immutableList = this.A09;
        int i = this.A00;
        InterfaceC22041Aed interfaceC22041Aed = this.A07;
        String str = this.A0A;
        Drawable drawable2 = this.A03;
        int i2 = this.A01;
        FbUserSession fbUserSession = this.A04;
        MigColorScheme migColorScheme = this.A05;
        boolean z = this.A0B;
        C24750yX.A0G(c44101wk, 0);
        AbstractC93764aE.A0k(1, interfaceC30138E9y, interfaceC30105E8r, immutableList);
        AbstractC165617oR.A1U(interfaceC22041Aed, 6, drawable2);
        AbstractC165617oR.A1V(fbUserSession, 10, migColorScheme);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            EmojiSet emojiSet = (EmojiSet) c4ggA0e.next();
            int i3 = emojiSet.A02;
            C51502Pv c51502Pv = null;
            if (i3 != 0) {
                C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
                C2IM c2imA05 = C2IK.A05(c44101wk, 0);
                c2imA05.A34(c44101wk.A0C.getString(i3));
                c2imA05.A2o(-7829368);
                C29Y c29y = C29X.A02;
                AbstractC49322Fi.A00(c2imA05, AbstractC22362AkN.A0I(null, 20.0d, 0));
                c2imA05.A2D(true);
                c2PuA0W = AbstractC22358AkJ.A0W(c2imA05.A2N(), c51502PvA00);
            } else {
                c2PuA0W = null;
            }
            c45131yYA0W.A01(c2PuA0W);
            if (emojiSet.A03.A00 == EnumC681738u.A0B && drawable != null) {
                C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
                boolean zAreEqual = C24750yX.areEqual(str, "");
                C24799Blc c24799Blc = new C24799Blc();
                c24799Blc.A00 = drawable;
                c24799Blc.A08 = zAreEqual;
                c24799Blc.A01 = drawable2;
                c24799Blc.A06 = interfaceC22041Aed;
                c24799Blc.A07 = interfaceC30138E9y;
                c24799Blc.A05 = interfaceC30105E8r;
                c24799Blc.A02 = fbUserSession;
                c24799Blc.A03 = migColorScheme;
                c24799Blc.A04 = null;
                c24799Blc.A09 = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c51502PvA002.A05(new C24893Bn8(c24799Blc, i));
                c51502PvA002.A01.A04 = Integer.valueOf(i2);
                c51502Pv = c51502PvA002;
            }
            c45131yYA0W.A00(c51502Pv);
            C2Q1 c2q1A00 = C2Q0.A00(c44101wk);
            c2q1A00.A06(emojiSet.A03.A01);
            c2q1A00.A05(AbstractC90174Ip.A07(c44101wk, C25614BzS.class, "EmojiCustomizationSection"));
            c45131yYA0W.A01(c2q1A00.A01());
        }
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25614BzS c25614BzS = (C25614BzS) abstractC874845h;
                MigColorScheme migColorScheme = this.A05;
                MigColorScheme migColorScheme2 = c25614BzS.A05;
                if (migColorScheme != null) {
                    if (migColorScheme.equals(migColorScheme2)) {
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                InterfaceC30138E9y interfaceC30138E9y = this.A08;
                InterfaceC30138E9y interfaceC30138E9y2 = c25614BzS.A08;
                if (interfaceC30138E9y != null) {
                    if (!interfaceC30138E9y.equals(interfaceC30138E9y2)) {
                        return false;
                    }
                } else if (interfaceC30138E9y2 != null) {
                    return false;
                }
                Drawable drawable = this.A02;
                Drawable drawable2 = c25614BzS.A02;
                if (drawable != null) {
                    if (!drawable.equals(drawable2)) {
                        return false;
                    }
                } else if (drawable2 != null) {
                    return false;
                }
                InterfaceC30105E8r interfaceC30105E8r = this.A06;
                InterfaceC30105E8r interfaceC30105E8r2 = c25614BzS.A06;
                if (interfaceC30105E8r != null) {
                    if (!interfaceC30105E8r.equals(interfaceC30105E8r2)) {
                        return false;
                    }
                } else if (interfaceC30105E8r2 != null) {
                    return false;
                }
                ImmutableList immutableList = this.A09;
                ImmutableList immutableList2 = c25614BzS.A09;
                if (immutableList != null) {
                    if (!immutableList.equals(immutableList2)) {
                        return false;
                    }
                } else if (immutableList2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A04;
                FbUserSession fbUserSession2 = c25614BzS.A04;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A00 == c25614BzS.A00) {
                    InterfaceC22041Aed interfaceC22041Aed = this.A07;
                    InterfaceC22041Aed interfaceC22041Aed2 = c25614BzS.A07;
                    if (interfaceC22041Aed != null) {
                        if (!interfaceC22041Aed.equals(interfaceC22041Aed2)) {
                            return false;
                        }
                    } else if (interfaceC22041Aed2 != null) {
                        return false;
                    }
                    String str = this.A0A;
                    String str2 = c25614BzS.A0A;
                    if (str != null) {
                        if (!str.equals(str2)) {
                            return false;
                        }
                    } else if (str2 != null) {
                        return false;
                    }
                    Drawable drawable3 = this.A03;
                    Drawable drawable4 = c25614BzS.A03;
                    if (drawable3 != null) {
                        if (!drawable3.equals(drawable4)) {
                            return false;
                        }
                    } else if (drawable4 != null) {
                        return false;
                    }
                    if (this.A0B != c25614BzS.A0B || this.A01 != c25614BzS.A01) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}

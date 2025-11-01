package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.p116ui.emoji.model.Emoji;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.Bzh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25629Bzh extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Drawable A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Drawable A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A04;

    @Comparable(type = 15)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public AbstractC874845h A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Emoji A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC30099E8l A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C23881BPi A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A09;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0A;

    public C25629Bzh() {
        super("QuickReactionsPickerSectionWithAvatar");
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        C25555ByV c25555ByV = (C25555ByV) abstractC64162vT;
        C25555ByV c25555ByV2 = (C25555ByV) abstractC64162vT2;
        c25555ByV2.A01 = c25555ByV.A01;
        c25555ByV2.A00 = c25555ByV.A00;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        C25555ByV c25555ByV = (C25555ByV) super.A03;
        Emoji emoji = this.A06;
        C23881BPi c23881BPi = this.A08;
        FbUserSession fbUserSession = this.A04;
        AbstractC93764aE.A0j(0, c44101wk, c23881BPi, fbUserSession);
        C17700kr c17700kr = C17700kr.A00;
        D4G.A00(fbUserSession, c23881BPi.A00, new C28366DWl(C273518x.A00(284), c44101wk, emoji, c23881BPi), c17700kr);
        c25555ByV.A00 = c17700kr;
        c25555ByV.A01 = true;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0c(C44101wk c44101wk) {
        C24750yX.A0G(c44101wk, 0);
        AbstractC90174Ip.A0I(c44101wk, 1);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C25555ByV c25555ByV = (C25555ByV) super.A03;
        FbUserSession fbUserSession = this.A04;
        InterfaceC30099E8l interfaceC30099E8l = this.A07;
        int i = this.A00;
        Drawable drawable = this.A03;
        Drawable drawable2 = this.A02;
        int i2 = this.A01;
        AbstractC874845h abstractC874845h = this.A05;
        boolean z = this.A0A;
        String str = this.A09;
        List list = c25555ByV.A00;
        boolean z2 = c25555ByV.A01;
        C24750yX.A0G(c44101wk, 0);
        AbstractC165637oT.A11(1, fbUserSession, interfaceC30099E8l, drawable);
        C24750yX.A0G(drawable2, 5);
        C18O.A1Q(abstractC874845h, 7, str);
        C45131yY c45131yYA0N = AbstractC22355AkG.A0N(list, 10);
        if (z2) {
            int i3 = 1;
            do {
                C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
                BZJ bzjA05 = C25379Bvf.A05(c44101wk);
                bzjA05.A2R(EnumC25909CJh.A04);
                C27773D3j.A00(bzjA05, i3);
                C29Y c29y = C29X.A02;
                AbstractC22361AkM.A1D(bzjA05, AbstractC22362AkN.A0P(null, 6.0d, 0), C0RG.A00, C28u.CENTER, 1);
                bzjA05.A1J(i);
                bzjA05.A19(i);
                c51502PvA00.A05(bzjA05.A2N());
                c51502PvA00.A01.A04 = Integer.valueOf(i2);
                AbstractC22354AkF.A1P(c45131yYA0N, c51502PvA00);
                i3++;
            } while (i3 < 13);
        } else if (!list.isEmpty()) {
            if (!str.equals("")) {
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj : list) {
                    BWR bwr = (BWR) obj;
                    if (C24750yX.areEqual(bwr.sticker.emoji.A00(), str) || AbstractC18130li.A0V(bwr.sticker.label, str, false)) {
                        arrayListA0t.add(obj);
                    }
                }
                list = arrayListA0t;
            }
            if (!list.isEmpty()) {
                C25609BzN c25609BzN = new C25609BzN();
                c25609BzN.A03 = interfaceC30099E8l;
                c25609BzN.A01 = drawable;
                c25609BzN.A02 = drawable2;
                c25609BzN.A04 = list;
                c25609BzN.A00 = i2;
                c45131yYA0N.A01(c25609BzN);
            }
        }
        if (!z) {
            C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
            C2IM c2imA05 = C2IK.A05(c44101wk, 0);
            c2imA05.A34(c44101wk.A0P(2132022073));
            c2imA05.A2o(-7829368);
            C29Y c29y2 = C29X.A02;
            AbstractC49322Fi.A00(c2imA05, AbstractC22362AkN.A0I(null, 20.0d, 0));
            AbstractC22360AkL.A1F(c2imA05.A2N(), c45131yYA0N, c51502PvA002);
        }
        return AbstractC22356AkH.A0O(c45131yYA0N, abstractC874845h);
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C25555ByV();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        C25629Bzh c25629Bzh = (C25629Bzh) super.A0k(z);
        AbstractC874845h abstractC874845h = c25629Bzh.A05;
        c25629Bzh.A05 = abstractC874845h != null ? abstractC874845h.A0k(false) : null;
        if (!z) {
            ((AbstractC874845h) c25629Bzh).A03 = new C25555ByV();
        }
        return c25629Bzh;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25629Bzh c25629Bzh = (C25629Bzh) abstractC874845h;
                C23881BPi c23881BPi = this.A08;
                C23881BPi c23881BPi2 = c25629Bzh.A08;
                if (c23881BPi != null) {
                    if (c23881BPi.equals(c23881BPi2)) {
                    }
                } else if (c23881BPi2 != null) {
                    return false;
                }
                AbstractC874845h abstractC874845h2 = this.A05;
                if (abstractC874845h2 != null) {
                    if (!abstractC874845h2.A0m(c25629Bzh.A05, abstractC874845h2.A0B)) {
                        return false;
                    }
                } else if (c25629Bzh.A05 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A04;
                FbUserSession fbUserSession2 = c25629Bzh.A04;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A00 == c25629Bzh.A00) {
                    InterfaceC30099E8l interfaceC30099E8l = this.A07;
                    InterfaceC30099E8l interfaceC30099E8l2 = c25629Bzh.A07;
                    if (interfaceC30099E8l != null) {
                        if (!interfaceC30099E8l.equals(interfaceC30099E8l2)) {
                            return false;
                        }
                    } else if (interfaceC30099E8l2 != null) {
                        return false;
                    }
                    Drawable drawable = this.A02;
                    Drawable drawable2 = c25629Bzh.A02;
                    if (drawable != null) {
                        if (!drawable.equals(drawable2)) {
                            return false;
                        }
                    } else if (drawable2 != null) {
                        return false;
                    }
                    if (this.A0A == c25629Bzh.A0A) {
                        String str = this.A09;
                        String str2 = c25629Bzh.A09;
                        if (str != null) {
                            if (!str.equals(str2)) {
                                return false;
                            }
                        } else if (str2 != null) {
                            return false;
                        }
                        Emoji emoji = this.A06;
                        Emoji emoji2 = c25629Bzh.A06;
                        if (emoji != null) {
                            if (!emoji.equals(emoji2)) {
                                return false;
                            }
                        } else if (emoji2 != null) {
                            return false;
                        }
                        Drawable drawable3 = this.A03;
                        Drawable drawable4 = c25629Bzh.A03;
                        if (drawable3 != null) {
                            if (!drawable3.equals(drawable4)) {
                                return false;
                            }
                        } else if (drawable4 != null) {
                            return false;
                        }
                        if (this.A01 != c25629Bzh.A01) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}

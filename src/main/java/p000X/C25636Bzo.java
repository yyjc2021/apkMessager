package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bzo */
/* loaded from: classes6.dex */
public final class C25636Bzo extends AbstractC874845h {
    public static final ReactionsSet A0F;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public E7X A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public E9O A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C26992Cmu A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ReactionsSet A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ThreadThemeInfo A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.STRING)
    public String A0A;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0E;

    static {
        C18170lm c18170lm = C18170lm.A00;
        A0F = new ReactionsSet(c18170lm, c18170lm);
    }

    public C25636Bzo() {
        super("EmojiPickerCategorySection");
        this.A05 = A0F;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x002f  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        C24808Bll c24808Bll;
        boolean zAreEqual;
        switch (c89744Gn.A01) {
            case -230625247:
                C4AQ c4aq = c89744Gn.A00.A01;
                Object[] objArr = c89744Gn.A03;
                Emoji emoji = (Emoji) objArr[0];
                CL1 cl1 = (CL1) objArr[1];
                C25636Bzo c25636Bzo = (C25636Bzo) c4aq;
                E7X e7x = c25636Bzo.A02;
                boolean z = c25636Bzo.A0D;
                AbstractC22361AkM.A0y(1, e7x, emoji, cl1);
                e7x.C2l(cl1, emoji, null, z);
                return null;
            case 851046848:
                C82803sj c82803sj = (C82803sj) obj;
                CTJ ctj = (CTJ) c82803sj.A01;
                CTJ ctj2 = (CTJ) c82803sj.A00;
                C18P.A1I(ctj, ctj2);
                if (!C24750yX.areEqual(ctj.A01, ctj2.A01) || ctj.A02 != ctj2.A02) {
                    zAreEqual = false;
                    break;
                } else {
                    zAreEqual = true;
                    if (ctj.A00 != ctj2.A00) {
                    }
                }
                break;
            case 947264300:
                C2QD c2qd = (C2QD) obj;
                CTJ ctj3 = (CTJ) c2qd.A01;
                CTJ ctj4 = (CTJ) c2qd.A00;
                C18P.A1I(ctj3, ctj4);
                zAreEqual = C24750yX.areEqual(ctj3.A01, ctj4.A01);
                break;
            case 1463818325:
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq2 = c1gf.A01;
                C41681s6 c41681s6 = c1gf.A00;
                CTJ ctj5 = (CTJ) ((C2QO) obj).A01;
                C25636Bzo c25636Bzo2 = (C25636Bzo) c4aq2;
                FbUserSession fbUserSession = c25636Bzo2.A01;
                int i = c25636Bzo2.A00;
                MigColorScheme migColorScheme = c25636Bzo2.A06;
                E7X e7x2 = c25636Bzo2.A02;
                E9O e9o = c25636Bzo2.A03;
                ReactionsSet reactionsSet = c25636Bzo2.A05;
                boolean z2 = c25636Bzo2.A0D;
                ThreadThemeInfo threadThemeInfo = c25636Bzo2.A07;
                Integer num = c25636Bzo2.A08;
                boolean z3 = c25636Bzo2.A0C;
                C24750yX.A0G(c41681s6, 0);
                AbstractC93764aE.A0k(1, fbUserSession, migColorScheme, e7x2);
                C24750yX.A0G(ctj5, 12);
                Context contextA00 = C41681s6.A00(c41681s6);
                C271918d c271918dA0J = AbstractC22352AkD.A0J(contextA00, 100106);
                C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
                Emoji emoji2 = ctj5.A01;
                if (C24750yX.areEqual(emoji2.A00(), "HOTLIKE")) {
                    c271918dA0J.get();
                    boolean z4 = ctj5.A02;
                    int iA00 = C126735xu.A00(contextA00, threadThemeInfo);
                    C29Y c29y = C29X.A02;
                    C29X c29xA0P = AbstractC22361AkM.A0P(null, new C22400Al0(7, ctj5, e7x2, z2));
                    C24494Bgh c24494Bgh = new C24494Bgh();
                    c24494Bgh.A01 = fbUserSession;
                    c24494Bgh.A04 = z4;
                    c24494Bgh.A00 = iA00;
                    c24494Bgh.A03 = migColorScheme;
                    c24494Bgh.A02 = c29xA0P;
                    c24808Bll = c24494Bgh;
                } else {
                    boolean z5 = ctj5.A02;
                    C29Y c29y2 = C29X.A02;
                    C29X c29xA0W = AbstractC22360AkL.A0W(C61692qy.A01(null, C0RG.A0u, true, 2), new C22400Al0(8, ctj5, e7x2, z2), 2);
                    C24808Bll c24808Bll2 = new C24808Bll();
                    c24808Bll2.A00 = fbUserSession;
                    c24808Bll2.A06 = emoji2;
                    c24808Bll2.A0A = z5;
                    c24808Bll2.A05 = migColorScheme;
                    c24808Bll2.A02 = e7x2;
                    c24808Bll2.A07 = num;
                    c24808Bll2.A03 = e9o;
                    c24808Bll2.A09 = z2;
                    c24808Bll2.A04 = reactionsSet;
                    c24808Bll2.A01 = c29xA0W;
                    c24808Bll2.A08 = z3;
                    c24808Bll = c24808Bll2;
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                anonymousClass273A01.A1J(i);
                anonymousClass273A01.A2V();
                return AbstractC22354AkF.A0d(AbstractC22352AkD.A0S(c24808Bll, anonymousClass273A01), c2q5A0X);
            default:
                return null;
        }
        return Boolean.valueOf(zAreEqual);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A01;
        List list = this.A0B;
        String str = this.A09;
        String str2 = this.A0A;
        MigColorScheme migColorScheme = this.A06;
        boolean z = this.A0E;
        C26992Cmu c26992Cmu = this.A04;
        C24750yX.A0G(c44101wk, 0);
        AbstractC22363AkO.A1U(fbUserSession, list, str, str2);
        C45131yY c45131yYA0N = AbstractC22355AkG.A0N(migColorScheme, 5);
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        C24596BiL c24596BiL = new C24596BiL();
        c24596BiL.A00 = fbUserSession;
        c24596BiL.A03 = str;
        c24596BiL.A04 = str2;
        c24596BiL.A02 = migColorScheme;
        c24596BiL.A05 = z;
        c24596BiL.A01 = c26992Cmu;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22360AkL.A1F(c24596BiL, c45131yYA0N, c51502PvA00);
        return AbstractC22363AkO.A0R(c45131yYA0N, c44101wk, AbstractC22353AkE.A0U(c44101wk, list), C25636Bzo.class, "EmojiPickerCategorySection");
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25636Bzo c25636Bzo = (C25636Bzo) abstractC874845h;
                MigColorScheme migColorScheme = this.A06;
                MigColorScheme migColorScheme2 = c25636Bzo.A06;
                if (migColorScheme != null) {
                    if (migColorScheme.equals(migColorScheme2)) {
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                C26992Cmu c26992Cmu = this.A04;
                C26992Cmu c26992Cmu2 = c25636Bzo.A04;
                if (c26992Cmu != null) {
                    if (!c26992Cmu.equals(c26992Cmu2)) {
                        return false;
                    }
                } else if (c26992Cmu2 != null) {
                    return false;
                }
                List list = this.A0B;
                List list2 = c25636Bzo.A0B;
                if (list != null) {
                    if (!list.equals(list2)) {
                        return false;
                    }
                } else if (list2 != null) {
                    return false;
                }
                Integer num = this.A08;
                Integer num2 = c25636Bzo.A08;
                if (num != null) {
                    if (!num.equals(num2)) {
                        return false;
                    }
                } else if (num2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A01;
                FbUserSession fbUserSession2 = c25636Bzo.A01;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A0C == c25636Bzo.A0C && this.A0D == c25636Bzo.A0D && this.A00 == c25636Bzo.A00) {
                    E7X e7x = this.A02;
                    E7X e7x2 = c25636Bzo.A02;
                    if (e7x != null) {
                        if (!e7x.equals(e7x2)) {
                            return false;
                        }
                    } else if (e7x2 != null) {
                        return false;
                    }
                    ReactionsSet reactionsSet = this.A05;
                    ReactionsSet reactionsSet2 = c25636Bzo.A05;
                    if (reactionsSet != null) {
                        if (!reactionsSet.equals(reactionsSet2)) {
                            return false;
                        }
                    } else if (reactionsSet2 != null) {
                        return false;
                    }
                    if (this.A0E == c25636Bzo.A0E) {
                        E9O e9o = this.A03;
                        E9O e9o2 = c25636Bzo.A03;
                        if (e9o != null) {
                            if (!e9o.equals(e9o2)) {
                                return false;
                            }
                        } else if (e9o2 != null) {
                            return false;
                        }
                        ThreadThemeInfo threadThemeInfo = this.A07;
                        ThreadThemeInfo threadThemeInfo2 = c25636Bzo.A07;
                        if (threadThemeInfo != null) {
                            if (!threadThemeInfo.equals(threadThemeInfo2)) {
                                return false;
                            }
                        } else if (threadThemeInfo2 != null) {
                            return false;
                        }
                        String str = this.A09;
                        String str2 = c25636Bzo.A09;
                        if (str != null) {
                            if (!str.equals(str2)) {
                                return false;
                            }
                        } else if (str2 != null) {
                            return false;
                        }
                        String str3 = this.A0A;
                        String str4 = c25636Bzo.A0A;
                        if (str3 != null) {
                            if (!str3.equals(str4)) {
                                return false;
                            }
                        } else if (str4 != null) {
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

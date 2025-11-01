package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.reactions.model.ReactionSet;
import com.google.common.collect.ImmutableList;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Qf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197129Qf extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22207Ahi A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C206599qz A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC22056Aes A04;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A05;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Set A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Function1 A07;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A08;

    public C197129Qf() {
        super("ReactionsPickerSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        if (c89744Gn.A01 != 1463818325) {
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        Reaction reaction = (Reaction) ((C2QO) obj).A01;
        boolean zA1b = AbstractC165617oR.A1b(c89744Gn.A03, 0);
        C197129Qf c197129Qf = (C197129Qf) c4aq;
        Set set = c197129Qf.A06;
        int i = c197129Qf.A00;
        InterfaceC22056Aes interfaceC22056Aes = c197129Qf.A04;
        FbUserSession fbUserSession = c197129Qf.A01;
        String strA0O = c41681s6.A0O();
        InterfaceC22207Ahi interfaceC22207Ahi = c197129Qf.A02;
        C9h2 c9h2 = new C9h2();
        c9h2.A01 = strA0O;
        c9h2.A00 = interfaceC22207Ahi;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Drawable c64x = (Drawable) c41681s6.A0N(c9h2, strA0O, 0);
        if (c64x == null) {
            InterfaceC22207Ahi interfaceC22207Ahi2 = c197129Qf.A02;
            C24750yX.A0G(interfaceC22207Ahi2, 1);
            c64x = new C64X(0.0f, interfaceC22207Ahi2.B8m(C41681s6.A00(c41681s6)));
            c41681s6.A0U(c9h2, c64x, strA0O, 0);
        }
        String strA0O2 = c41681s6.A0O();
        InterfaceC22207Ahi interfaceC22207Ahi3 = c197129Qf.A02;
        C9h3 c9h3 = new C9h3();
        c9h3.A01 = strA0O2;
        c9h3.A00 = interfaceC22207Ahi3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Drawable drawable = (Drawable) c41681s6.A0N(c9h3, strA0O2, 1);
        Drawable drawable2 = drawable;
        if (drawable == null) {
            InterfaceC22207Ahi interfaceC22207Ahi4 = c197129Qf.A02;
            C24750yX.A0G(interfaceC22207Ahi4, 1);
            Context contextA00 = C41681s6.A00(c41681s6);
            C64X c64x2 = new C64X(0.0f, interfaceC22207Ahi4.B8m(contextA00));
            C64X c64x3 = new C64X(30.0f, interfaceC22207Ahi4.BCm(contextA00));
            int iA00 = C0CS.A00(contextA00, 8.0f);
            LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{c64x2, c64x3});
            layerDrawable.setLayerInset(1, iA00, iA00, iA00, iA00);
            c41681s6.A0U(c9h3, layerDrawable, strA0O2, 1);
            drawable2 = layerDrawable;
        }
        AbstractC93764aE.A0k(1, set, interfaceC22056Aes, fbUserSession);
        C24750yX.A0G(reaction, 7);
        InterfaceC22184AhD interfaceC22184AhD = (InterfaceC22184AhD) C1C7.A02(null, fbUserSession, 66588);
        C2IP c2ip = (C2IP) C272118f.A01(66289);
        Drawable drawableB8Z = interfaceC22184AhD.B8Z(C41681s6.A00(c41681s6), fbUserSession, reaction);
        if (drawableB8Z == null && (drawableB8Z = c2ip.Alc(reaction.A01, AbstractC143086mX.A00)) == null) {
            return C2Q6.A02.A00();
        }
        String str = reaction.A01;
        boolean zContains = set.contains(str);
        if (zA1b) {
            zContains = false;
        }
        C2Q5 c2q5 = new C2Q5();
        int iA01 = c41681s6.A0E.A01(40.0f);
        C29Y c29y = C29X.A02;
        c2q5.A00 = new C24893Bn8(new C25030BpL(drawableB8Z, c64x, drawable2, AbstractC165637oT.A0T(AbstractC165637oT.A0U(null, AbstractC18140lj.A0Y(AbstractC480029j.A08(new C479229a(c41681s6), zContains ? 2132032797 : 2132022047), "#", str), 0), C0RG.A1G, C187128rE.A00(interfaceC22056Aes, reaction, 10)), iA01, zContains), i);
        return new C2Q6(c2q5);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0f(C44101wk c44101wk, int i, int i2, int i3, int i4, int i5) {
        C206599qz c206599qz = this.A03;
        if (c206599qz == null || i3 - i2 >= 20) {
            return;
        }
        C23132Axj c23132Axj = c206599qz.A00.A05;
        if (c23132Axj == null) {
            C24750yX.A0O("reactionsViewModel");
            throw C0RU.createAndThrow();
        }
        AbstractC42681u7.A02(null, AbstractC43031uk.A03(C0RG.A0C), new C36563HYq(c23132Axj, null, 25), ViewModelKt.getViewModelScope(c23132Axj), 2);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A01;
        ImmutableList immutableList = this.A05;
        boolean z = this.A08;
        InterfaceC22207Ahi interfaceC22207Ahi = this.A02;
        Function1 function1 = this.A07;
        AbstractC93764aE.A13(c44101wk, fbUserSession, immutableList);
        C18P.A1K(interfaceC22207Ahi, function1);
        C45131yY c45131yY = new C45131yY();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            ReactionSet reactionSet = (ReactionSet) c4ggA0e.next();
            if ((z && !reactionSet.A03.A01.isEmpty()) || reactionSet.A03.A00 != EnumC681738u.A0A) {
                C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
                C479929i c479929i = new C479929i();
                String strA0t = C18N.A0t(c44101wk.A0C, reactionSet.A02);
                EnumC681738u enumC681738u = reactionSet.A03.A00;
                boolean zA1W = C18O.A1W(enumC681738u, EnumC681738u.A08);
                C9L8 c9l8 = new C9L8();
                c9l8.A00 = interfaceC22207Ahi;
                c9l8.A01 = strA0t;
                c9l8.A03 = zA1W;
                c9l8.A02 = function1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C195549Kb c195549Kb = new C195549Kb();
                c195549Kb.A01 = c479929i;
                c195549Kb.A02 = c9l8;
                c195549Kb.A00 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c51502PvA00.A05(c195549Kb);
                c51502PvA00.A03();
                c45131yY.A00(c51502PvA00);
                C2Q1 c2q1A00 = C2Q0.A00(c44101wk);
                c2q1A00.A06(reactionSet.A03.A01);
                c2q1A00.A05(AbstractC90174Ip.A05(C1GE.A02, c44101wk, C197129Qf.class, "ReactionsPickerSection", AbstractC93744aC.A1a(enumC681738u == EnumC681738u.A0A), 1463818325));
                c45131yY.A00(c2q1A00);
            }
        }
        C45141yZ c45141yZ = c45131yY.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C197129Qf c197129Qf = (C197129Qf) abstractC874845h;
                InterfaceC22207Ahi interfaceC22207Ahi = this.A02;
                InterfaceC22207Ahi interfaceC22207Ahi2 = c197129Qf.A02;
                if (interfaceC22207Ahi != null) {
                    if (interfaceC22207Ahi.equals(interfaceC22207Ahi2)) {
                    }
                } else if (interfaceC22207Ahi2 != null) {
                    return false;
                }
                Function1 function1 = this.A07;
                Function1 function12 = c197129Qf.A07;
                if (function1 != null) {
                    if (!function1.equals(function12)) {
                        return false;
                    }
                } else if (function12 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A01;
                FbUserSession fbUserSession2 = c197129Qf.A01;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A00 == c197129Qf.A00) {
                    C206599qz c206599qz = this.A03;
                    C206599qz c206599qz2 = c197129Qf.A03;
                    if (c206599qz != null) {
                        if (!c206599qz.equals(c206599qz2)) {
                            return false;
                        }
                    } else if (c206599qz2 != null) {
                        return false;
                    }
                    InterfaceC22056Aes interfaceC22056Aes = this.A04;
                    InterfaceC22056Aes interfaceC22056Aes2 = c197129Qf.A04;
                    if (interfaceC22056Aes != null) {
                        if (!interfaceC22056Aes.equals(interfaceC22056Aes2)) {
                            return false;
                        }
                    } else if (interfaceC22056Aes2 != null) {
                        return false;
                    }
                    ImmutableList immutableList = this.A05;
                    ImmutableList immutableList2 = c197129Qf.A05;
                    if (immutableList != null) {
                        if (!immutableList.equals(immutableList2)) {
                            return false;
                        }
                    } else if (immutableList2 != null) {
                        return false;
                    }
                    Set set = this.A06;
                    Set set2 = c197129Qf.A06;
                    if (set != null) {
                        if (!set.equals(set2)) {
                            return false;
                        }
                    } else if (set2 != null) {
                        return false;
                    }
                    if (this.A08 != c197129Qf.A08) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}

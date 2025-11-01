package p000X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class IXP extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.DIMEN_SIZE)
    public int A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Typeface A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public JNQ A06;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public JNR A07;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A08;

    public IXP() {
        super("ReactionListItemSection");
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A05;
        JNQ jnq = this.A06;
        int i = this.A00;
        int i2 = this.A01;
        int i3 = this.A02;
        int i4 = this.A03;
        ImmutableList immutableList = this.A08;
        Typeface typeface = this.A04;
        JNR jnr = this.A07;
        boolean zA1a = AbstractC22361AkM.A1a(c44101wk, fbUserSession, jnq);
        C24750yX.A0G(immutableList, 8);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        C51542Pz c51542PzA05 = C51532Py.A05(c44101wk);
        c51542PzA05.A2R(0);
        c51542PzA05.A2Q(0);
        c51542PzA05.A00.A02 = zA1a ? 1 : 0;
        c51502PvA00.A04(c51542PzA05);
        c45131yYA0W.A00(c51502PvA00);
        IXY ixy = new IXY();
        ixy.A05 = fbUserSession;
        ixy.A00 = i;
        ixy.A01 = i2;
        ixy.A02 = i3;
        ixy.A06 = jnq;
        ixy.A04 = typeface;
        ixy.A03 = i4;
        ixy.A08 = immutableList;
        ixy.A07 = jnr;
        c45131yYA0W.A01(ixy);
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                IXP ixp = (IXP) abstractC874845h;
                JNQ jnq = this.A06;
                JNQ jnq2 = ixp.A06;
                if (jnq != null) {
                    if (jnq.equals(jnq2)) {
                    }
                } else if (jnq2 != null) {
                    return false;
                }
                if (this.A00 == ixp.A00 && this.A01 == ixp.A01) {
                    FbUserSession fbUserSession = this.A05;
                    FbUserSession fbUserSession2 = ixp.A05;
                    if (fbUserSession != null) {
                        if (!fbUserSession.equals(fbUserSession2)) {
                            return false;
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    if (this.A02 == ixp.A02 && this.A03 == ixp.A03) {
                        Typeface typeface = this.A04;
                        Typeface typeface2 = ixp.A04;
                        if (typeface != null) {
                            if (!typeface.equals(typeface2)) {
                                return false;
                            }
                        } else if (typeface2 != null) {
                            return false;
                        }
                        ImmutableList immutableList = this.A08;
                        ImmutableList immutableList2 = ixp.A08;
                        if (immutableList != null) {
                            if (!immutableList.equals(immutableList2)) {
                                return false;
                            }
                        } else if (immutableList2 != null) {
                            return false;
                        }
                        JNR jnr = this.A07;
                        JNR jnr2 = ixp.A07;
                        if (jnr != null) {
                            if (!jnr.equals(jnr2)) {
                                return false;
                            }
                        } else if (jnr2 != null) {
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

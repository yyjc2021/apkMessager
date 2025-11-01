package p000X;

import android.graphics.Typeface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.msys.thread.reactions.reactors.fragment.MessageReactorsFragment;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.facebook.xapp.messaging.reactions.reactors.model.Reactor;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class IXY extends AbstractC874845h {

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

    public IXY() {
        super("ReactionListItemDiffSection");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0141  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        boolean zAreEqual;
        int i = c89744Gn.A01;
        if (i == 947264300) {
            C2QD c2qd = (C2QD) obj;
            BTR btr = (BTR) c2qd.A01;
            BTR btr2 = (BTR) c2qd.A00;
            if (btr == null) {
                zAreEqual = true;
                if (btr2 != null) {
                    zAreEqual = false;
                }
            } else if (btr2 != null) {
                zAreEqual = C24750yX.areEqual(((Reactor) btr.A00).A00, ((Reactor) btr2.A00).A00);
            }
            return Boolean.valueOf(zAreEqual);
        }
        if (i != 1463818325) {
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        BTR btr3 = (BTR) ((C2QO) obj).A01;
        IXY ixy = (IXY) c4aq;
        FbUserSession fbUserSession = ixy.A05;
        JNQ jnq = ixy.A06;
        int i2 = ixy.A00;
        int i3 = ixy.A01;
        int i4 = ixy.A02;
        int i5 = ixy.A03;
        Typeface typeface = ixy.A04;
        JNR jnr = ixy.A07;
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, fbUserSession);
        C24750yX.A0G(jnq, 2);
        C24750yX.A0G(btr3, 10);
        C2Q5 c2q5 = new C2Q5();
        IUT iut = new IUT();
        IJF ijf = new IJF(iut, c41681s6, 0, 0);
        ijf.A03 = new String[]{"emojiCircleSize", "emojiHorizontalPadding", "emojiTopPadding", "fbUserSession", "isViewer", "itemPrimaryTextColor", "itemSecondaryTextColor", "listItemVerticalPadding", "name", "reaction", "reactorNameTextSize", TraceFieldType.Uri};
        BitSet bitSetA1D = AbstractC93734aB.A1D(12);
        ijf.A02 = bitSetA1D;
        ijf.A01 = iut;
        ijf.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        iut.A07 = fbUserSession;
        bitSetA1D.set(3);
        Reactor reactor = (Reactor) btr3.A00;
        iut.A0C = reactor.A03;
        bitSetA1D.set(4);
        AbstractC165607oQ.A1O(c41681s6);
        MessageReactorsFragment messageReactorsFragment = jnq.A00;
        ThreadViewColorScheme threadViewColorScheme = messageReactorsFragment.A03;
        if (threadViewColorScheme != null) {
            ijf.A01.A02 = threadViewColorScheme.A0E.B7S();
            ijf.A02.set(5);
            ThreadViewColorScheme threadViewColorScheme2 = messageReactorsFragment.A03;
            if (threadViewColorScheme2 != null) {
                ijf.A01.A03 = threadViewColorScheme2.A0E.BCT();
                ijf.A02.set(6);
                Reaction reaction = new Reaction(btr3.A01, C0RG.A00);
                IUT iut2 = ijf.A01;
                iut2.A09 = reaction;
                BitSet bitSet = ijf.A02;
                bitSet.set(9);
                iut2.A00 = i2;
                bitSet.set(0);
                iut2.A01 = i3;
                bitSet.set(zA0Q ? 1 : 0);
                bitSet.set(2);
                iut2.A04 = i4;
                bitSet.set(7);
                iut2.A0A = reactor.A01;
                bitSet.set(8);
                iut2.A0B = reactor.A02;
                bitSet.set(11);
                iut2.A05 = i5;
                bitSet.set(10);
                iut2.A06 = typeface;
                iut2.A08 = jnr;
                AbstractC88894Cm.A05(bitSet, ijf.A03, 12);
                ijf.A0D();
                return AbstractC22354AkF.A0d(ijf.A01, c2q5);
            }
        }
        C24750yX.A0O("threadColorScheme");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        ImmutableList immutableList = this.A08;
        AbstractC93754aD.A1K(c44101wk, immutableList);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C2Q1 c2q1A0U = AbstractC22353AkE.A0U(c44101wk, immutableList);
        c2q1A0U.A05(AbstractC90174Ip.A07(c44101wk, IXY.class, "ReactionListItemDiffSection"));
        c2q1A0U.A04(AbstractC90174Ip.A0A(c44101wk, IXY.class, "ReactionListItemDiffSection"));
        c45131yYA0W.A01(c2q1A0U.A01());
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                IXY ixy = (IXY) abstractC874845h;
                JNQ jnq = this.A06;
                JNQ jnq2 = ixy.A06;
                if (jnq != null) {
                    if (jnq.equals(jnq2)) {
                    }
                } else if (jnq2 != null) {
                    return false;
                }
                if (this.A00 == ixy.A00 && this.A01 == ixy.A01) {
                    FbUserSession fbUserSession = this.A05;
                    FbUserSession fbUserSession2 = ixy.A05;
                    if (fbUserSession != null) {
                        if (!fbUserSession.equals(fbUserSession2)) {
                            return false;
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    if (this.A02 == ixy.A02 && this.A03 == ixy.A03) {
                        Typeface typeface = this.A04;
                        Typeface typeface2 = ixy.A04;
                        if (typeface != null) {
                            if (!typeface.equals(typeface2)) {
                                return false;
                            }
                        } else if (typeface2 != null) {
                            return false;
                        }
                        ImmutableList immutableList = this.A08;
                        ImmutableList immutableList2 = ixy.A08;
                        if (immutableList != null) {
                            if (!immutableList.equals(immutableList2)) {
                                return false;
                            }
                        } else if (immutableList2 != null) {
                            return false;
                        }
                        JNR jnr = this.A07;
                        JNR jnr2 = ixy.A07;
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

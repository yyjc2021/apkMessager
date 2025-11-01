package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.emoji.model.EmojiSet;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import java.util.List;

/* renamed from: X.Bz9, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25595Bz9 extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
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

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public List A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0A;

    public C25595Bz9() {
        super("EmojiPickerGroupSection");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x009d  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C45141yZ A0i(C44101wk c44101wk) {
        ReactionsSet reactionsSet;
        boolean z;
        FbUserSession fbUserSession = this.A01;
        List list = this.A09;
        int i = this.A00;
        E7X e7x = this.A02;
        MigColorScheme migColorScheme = this.A06;
        E9O e9o = this.A03;
        ReactionsSet reactionsSet2 = this.A05;
        C26992Cmu c26992Cmu = this.A04;
        ThreadThemeInfo threadThemeInfo = this.A07;
        Integer num = this.A08;
        boolean z2 = this.A0A;
        AbstractC93764aE.A13(c44101wk, fbUserSession, list);
        C18P.A1K(e7x, migColorScheme);
        C45141yZ c45141yZ = new C45141yZ();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            EmojiSet emojiSet = (EmojiSet) obj;
            if (emojiSet.A00()) {
                C18170lm c18170lm = C18170lm.A00;
                reactionsSet = new ReactionsSet(c18170lm, c18170lm);
            } else {
                reactionsSet = reactionsSet2;
            }
            int iOrdinal = emojiSet.A03.A00.ordinal();
            CL1 cl1 = iOrdinal != 10 ? iOrdinal != 0 ? CL1.A03 : CL1.A02 : CL1.A04;
            C25636Bzo c25636Bzo = new C25636Bzo();
            C41731sB c41731sB = c44101wk.A0E;
            c25636Bzo.A01 = fbUserSession;
            c25636Bzo.A0B = AbstractC26368CcK.A00(cl1, reactionsSet, emojiSet.A03.A01);
            c25636Bzo.A05 = reactionsSet2;
            int i4 = emojiSet.A02;
            c25636Bzo.A09 = c41731sB.A0C(i4);
            c25636Bzo.A0A = c41731sB.A0C(emojiSet.A00);
            c25636Bzo.A04 = c26992Cmu;
            if (emojiSet.A03.A00 == EnumC681738u.A08) {
                z = true;
                if (i4 != 2132026167) {
                    z = false;
                }
            }
            c25636Bzo.A0E = z;
            c25636Bzo.A00 = i;
            c25636Bzo.A02 = e7x;
            ((AbstractC874845h) c25636Bzo).A07 = AbstractC10760Rg.A0V("category", i2);
            c25636Bzo.A06 = migColorScheme;
            c25636Bzo.A07 = threadThemeInfo;
            c25636Bzo.A08 = num;
            c25636Bzo.A03 = e9o;
            c25636Bzo.A0C = z2;
            c45141yZ.A00.add(c25636Bzo);
            i2 = i3;
        }
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25595Bz9 c25595Bz9 = (C25595Bz9) abstractC874845h;
                MigColorScheme migColorScheme = this.A06;
                MigColorScheme migColorScheme2 = c25595Bz9.A06;
                if (migColorScheme != null) {
                    if (migColorScheme.equals(migColorScheme2)) {
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                C26992Cmu c26992Cmu = this.A04;
                C26992Cmu c26992Cmu2 = c25595Bz9.A04;
                if (c26992Cmu != null) {
                    if (!c26992Cmu.equals(c26992Cmu2)) {
                        return false;
                    }
                } else if (c26992Cmu2 != null) {
                    return false;
                }
                List list = this.A09;
                List list2 = c25595Bz9.A09;
                if (list != null) {
                    if (!list.equals(list2)) {
                        return false;
                    }
                } else if (list2 != null) {
                    return false;
                }
                Integer num = this.A08;
                Integer num2 = c25595Bz9.A08;
                if (num != null) {
                    if (!num.equals(num2)) {
                        return false;
                    }
                } else if (num2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A01;
                FbUserSession fbUserSession2 = c25595Bz9.A01;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A0A == c25595Bz9.A0A && this.A00 == c25595Bz9.A00) {
                    E7X e7x = this.A02;
                    E7X e7x2 = c25595Bz9.A02;
                    if (e7x != null) {
                        if (!e7x.equals(e7x2)) {
                            return false;
                        }
                    } else if (e7x2 != null) {
                        return false;
                    }
                    ReactionsSet reactionsSet = this.A05;
                    ReactionsSet reactionsSet2 = c25595Bz9.A05;
                    if (reactionsSet != null) {
                        if (!reactionsSet.equals(reactionsSet2)) {
                            return false;
                        }
                    } else if (reactionsSet2 != null) {
                        return false;
                    }
                    E9O e9o = this.A03;
                    E9O e9o2 = c25595Bz9.A03;
                    if (e9o != null) {
                        if (!e9o.equals(e9o2)) {
                            return false;
                        }
                    } else if (e9o2 != null) {
                        return false;
                    }
                    ThreadThemeInfo threadThemeInfo = this.A07;
                    ThreadThemeInfo threadThemeInfo2 = c25595Bz9.A07;
                    if (threadThemeInfo != null) {
                        if (!threadThemeInfo.equals(threadThemeInfo2)) {
                            return false;
                        }
                    } else if (threadThemeInfo2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}

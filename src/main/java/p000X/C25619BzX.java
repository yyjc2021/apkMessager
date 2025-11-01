package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.BzX, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25619BzX extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27533Cwp A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadCustomization A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadThemeInfo A05;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A06;

    public C25619BzX() {
        super("ThreadCustomizationPickerEmojiSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        int i = c89744Gn.A01;
        if (i == -230625247) {
            C4AQ c4aq = c89744Gn.A00.A01;
            Emoji emoji = (Emoji) AbstractC22354AkF.A0v(c89744Gn);
            C27533Cwp c27533Cwp = ((C25619BzX) c4aq).A02;
            C24750yX.A0G(c27533Cwp, 1);
            C27596CyH c27596CyH = c27533Cwp.A00.A09;
            if (c27596CyH != null) {
                c27596CyH.A00(emoji, null);
                return null;
            }
        } else if (i == 1463818325) {
            C1GF c1gf = c89744Gn.A00;
            C4AQ c4aq2 = c1gf.A01;
            C44101wk c44101wk = (C44101wk) c1gf.A00;
            Emoji emoji2 = (Emoji) ((C2QO) obj).A01;
            C25619BzX c25619BzX = (C25619BzX) c4aq2;
            FbUserSession fbUserSession = c25619BzX.A01;
            int i2 = c25619BzX.A00;
            ThreadCustomization threadCustomization = c25619BzX.A03;
            MigColorScheme migColorScheme = c25619BzX.A04;
            C24750yX.A0G(c44101wk, 0);
            AbstractC22361AkM.A0y(1, fbUserSession, migColorScheme, emoji2);
            String str = threadCustomization != null ? threadCustomization.A02 : null;
            C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
            Bu4 bu4 = new Bu4();
            BXM bxm = new BXM(bu4, c44101wk, 0, 0);
            bxm.A03 = new String[]{"colorScheme", "emoji", "fbUserSession", "isSelected"};
            BitSet bitSetA1D = AbstractC93734aB.A1D(4);
            bxm.A02 = bitSetA1D;
            bxm.A01 = bu4;
            bxm.A00 = c44101wk;
            bitSetA1D.clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            bu4.A00 = fbUserSession;
            bitSetA1D.set(2);
            bu4.A02 = emoji2;
            bitSetA1D.set(1);
            bxm.A01.A03 = C24750yX.areEqual(emoji2.A00(), str);
            bxm.A02.set(3);
            bxm.A1a(AbstractC90174Ip.A0F(c44101wk, C25619BzX.class, "ThreadCustomizationPickerEmojiSection", new Object[]{emoji2}, -230625247));
            bxm.A01.A01 = migColorScheme;
            BitSet bitSet = bxm.A02;
            bitSet.set(0);
            AbstractC88894Cm.A05(bitSet, bxm.A03, 4);
            bxm.A0D();
            Bu4 bu42 = bxm.A01;
            C24750yX.A0C(bu42);
            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
            anonymousClass273A01.A1J(i2);
            anonymousClass273A01.A2V();
            return AbstractC22354AkF.A0d(AbstractC22352AkD.A0S(bu42, anonymousClass273A01), c2q5A0X);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC90174Ip
    public void A0c(C44101wk c44101wk) {
        String str;
        ImmutableList immutableList = this.A06;
        ThreadCustomization threadCustomization = this.A03;
        C24750yX.A0I(c44101wk, immutableList);
        if (threadCustomization == null || (str = threadCustomization.A02) == null || str.length() == 0) {
            return;
        }
        int size = immutableList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            if (C24750yX.areEqual(((Emoji) immutableList.get(i2)).A00(), str)) {
                i = i2;
                break;
            }
            i2++;
        }
        AbstractC90174Ip.A0I(c44101wk, i);
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A01;
        int i = this.A00;
        ThreadCustomization threadCustomization = this.A03;
        ThreadThemeInfo threadThemeInfo = this.A05;
        MigColorScheme migColorScheme = this.A04;
        ImmutableList immutableList = this.A06;
        C18O.A1K(c44101wk, 0, fbUserSession);
        AbstractC93754aD.A1M(migColorScheme, immutableList);
        Context contextA00 = C41681s6.A00(c44101wk);
        C273318u.A05(contextA00, 100106);
        String str = threadCustomization != null ? threadCustomization.A02 : null;
        int iA00 = C126735xu.A00(contextA00, threadThemeInfo);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        Bu5 bu5 = new Bu5();
        BXN bxn = new BXN(bu5, c44101wk, 0, 0);
        bxn.A03 = new String[]{"colorScheme", "fbUserSession", "isSelected", "threadColor"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(4);
        bxn.A02 = bitSetA1D;
        bxn.A01 = bu5;
        bxn.A00 = c44101wk;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bu5.A01 = fbUserSession;
        bitSetA1D.set(1);
        bu5.A03 = str == null || str.length() == 0;
        bitSetA1D.set(2);
        bu5.A00 = iA00;
        bitSetA1D.set(3);
        bu5.A02 = migColorScheme;
        bitSetA1D.set(0);
        bxn.A1a(AbstractC90174Ip.A0F(c44101wk, C25619BzX.class, "ThreadCustomizationPickerEmojiSection", new Object[]{null}, -230625247));
        AbstractC88894Cm.A05(bxn.A02, bxn.A03, 4);
        bxn.A0D();
        Bu5 bu52 = bxn.A01;
        C24750yX.A0C(bu52);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
        anonymousClass273A01.A1J(i);
        anonymousClass273A01.A2V();
        c51502PvA00.A05(AbstractC22352AkD.A0S(bu52, anonymousClass273A01));
        c45131yYA0W.A00(c51502PvA00);
        return AbstractC22362AkN.A0h(c45131yYA0W, c44101wk, AbstractC22353AkE.A0U(c44101wk, immutableList), C25619BzX.class, "ThreadCustomizationPickerEmojiSection");
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25619BzX c25619BzX = (C25619BzX) abstractC874845h;
                MigColorScheme migColorScheme = this.A04;
                MigColorScheme migColorScheme2 = c25619BzX.A04;
                if (migColorScheme != null) {
                    if (migColorScheme.equals(migColorScheme2)) {
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                ImmutableList immutableList = this.A06;
                ImmutableList immutableList2 = c25619BzX.A06;
                if (immutableList != null) {
                    if (!immutableList.equals(immutableList2)) {
                        return false;
                    }
                } else if (immutableList2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A01;
                FbUserSession fbUserSession2 = c25619BzX.A01;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A00 == c25619BzX.A00) {
                    C27533Cwp c27533Cwp = this.A02;
                    C27533Cwp c27533Cwp2 = c25619BzX.A02;
                    if (c27533Cwp != null) {
                        if (!c27533Cwp.equals(c27533Cwp2)) {
                            return false;
                        }
                    } else if (c27533Cwp2 != null) {
                        return false;
                    }
                    ThreadCustomization threadCustomization = this.A03;
                    ThreadCustomization threadCustomization2 = c25619BzX.A03;
                    if (threadCustomization != null) {
                        if (!threadCustomization.equals(threadCustomization2)) {
                            return false;
                        }
                    } else if (threadCustomization2 != null) {
                        return false;
                    }
                    ThreadThemeInfo threadThemeInfo = this.A05;
                    ThreadThemeInfo threadThemeInfo2 = c25619BzX.A05;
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

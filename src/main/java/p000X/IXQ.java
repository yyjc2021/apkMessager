package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.composer.quickreply.logging.type.QuickReplyLoggingType;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;

/* loaded from: classes8.dex */
public final class IXQ extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0X0 A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C0Js A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C95F A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C30405ELp A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC165037nE A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A08;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A09;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0A;

    public IXQ() {
        super("QuickReplyListSection");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A07;
        ImmutableList immutableList = this.A08;
        C0X0 c0x0 = this.A00;
        ThreadKey threadKey = this.A05;
        InterfaceC165037nE interfaceC165037nE = this.A06;
        boolean z = this.A0A;
        C95F c95f = this.A03;
        C30405ELp c30405ELp = this.A04;
        String str = this.A09;
        C0Js c0Js = this.A02;
        C24750yX.A0G(c44101wk, 0);
        C18Q.A0W(fbUserSession, migColorScheme, immutableList);
        C24750yX.A0G(interfaceC165037nE, 6);
        C24750yX.A0G(c95f, 9);
        C24750yX.A0G(c30405ELp, 10);
        C24750yX.A0G(c0Js, 12);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        int size = immutableList.size();
        for (int i = 0; i < size; i++) {
            QuickReplyItem quickReplyItem = (QuickReplyItem) immutableList.get(i);
            C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
            C26u c26uA00 = C26D.A00(c44101wk);
            C36578HZm c36578HZm = new C36578HZm(c44101wk, new C36577HZl());
            C36577HZl c36577HZl = c36578HZm.A01;
            c36577HZl.A02 = fbUserSession;
            BitSet bitSet = c36578HZm.A02;
            bitSet.set(3);
            c36577HZl.A0A = migColorScheme;
            bitSet.set(1);
            c36577HZl.A07 = quickReplyItem;
            bitSet.set(5);
            c36577HZl.A09 = interfaceC165037nE;
            bitSet.set(7);
            c36577HZl.A04 = c95f;
            bitSet.set(10);
            c36577HZl.A06 = c30405ELp;
            bitSet.set(12);
            c36577HZl.A08 = threadKey;
            bitSet.set(13);
            c36577HZl.A01 = c0x0;
            bitSet.set(4);
            c36577HZl.A00 = i;
            bitSet.set(9);
            c36577HZl.A0D = false;
            bitSet.set(6);
            c36577HZl.A0C = z;
            bitSet.set(2);
            c36577HZl.A05 = QuickReplyLoggingType.A04;
            bitSet.set(11);
            c36577HZl.A03 = c0Js;
            bitSet.set(8);
            c36577HZl.A0B = str;
            bitSet.set(0);
            AbstractC165627oS.A1F(c36578HZm, bitSet, c36578HZm.A03, 14);
            c26uA00.A2P(c36577HZl);
            c26uA00.A0x(4.0f);
            c51502PvA00.A05(c26uA00.A00);
            c45131yYA0W.A00(c51502PvA00);
        }
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                IXQ ixq = (IXQ) abstractC874845h;
                String str = this.A09;
                String str2 = ixq.A09;
                if (str != null) {
                    if (str.equals(str2)) {
                    }
                } else if (str2 != null) {
                    return false;
                }
                MigColorScheme migColorScheme = this.A07;
                MigColorScheme migColorScheme2 = ixq.A07;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                if (this.A0A == ixq.A0A) {
                    FbUserSession fbUserSession = this.A01;
                    FbUserSession fbUserSession2 = ixq.A01;
                    if (fbUserSession != null) {
                        if (!fbUserSession.equals(fbUserSession2)) {
                            return false;
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    C0X0 c0x0 = this.A00;
                    C0X0 c0x02 = ixq.A00;
                    if (c0x0 != null) {
                        if (!c0x0.equals(c0x02)) {
                            return false;
                        }
                    } else if (c0x02 != null) {
                        return false;
                    }
                    ImmutableList immutableList = this.A08;
                    ImmutableList immutableList2 = ixq.A08;
                    if (immutableList != null) {
                        if (!immutableList.equals(immutableList2)) {
                            return false;
                        }
                    } else if (immutableList2 != null) {
                        return false;
                    }
                    InterfaceC165037nE interfaceC165037nE = this.A06;
                    InterfaceC165037nE interfaceC165037nE2 = ixq.A06;
                    if (interfaceC165037nE != null) {
                        if (!interfaceC165037nE.equals(interfaceC165037nE2)) {
                            return false;
                        }
                    } else if (interfaceC165037nE2 != null) {
                        return false;
                    }
                    C0Js c0Js = this.A02;
                    C0Js c0Js2 = ixq.A02;
                    if (c0Js != null) {
                        if (!c0Js.equals(c0Js2)) {
                            return false;
                        }
                    } else if (c0Js2 != null) {
                        return false;
                    }
                    C95F c95f = this.A03;
                    C95F c95f2 = ixq.A03;
                    if (c95f != null) {
                        if (!c95f.equals(c95f2)) {
                            return false;
                        }
                    } else if (c95f2 != null) {
                        return false;
                    }
                    C30405ELp c30405ELp = this.A04;
                    C30405ELp c30405ELp2 = ixq.A04;
                    if (c30405ELp != null) {
                        if (!c30405ELp.equals(c30405ELp2)) {
                            return false;
                        }
                    } else if (c30405ELp2 != null) {
                        return false;
                    }
                    ThreadKey threadKey = this.A05;
                    ThreadKey threadKey2 = ixq.A05;
                    if (threadKey != null) {
                        if (!threadKey.equals(threadKey2)) {
                            return false;
                        }
                    } else if (threadKey2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.BzW, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25618BzW extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27772D3i A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CXl A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadThemeInfo A04;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A05;

    public C25618BzW() {
        super("ThemeCustomizationPickerRichSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        if (c89744Gn.A01 != 1463818325) {
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) ((C2QO) obj).A01;
        C25618BzW c25618BzW = (C25618BzW) c4aq;
        ThreadKey threadKey = c25618BzW.A02;
        int i = c25618BzW.A00;
        CXl cXl = c25618BzW.A03;
        C27772D3i c27772D3i = c25618BzW.A01;
        ThreadThemeInfo threadThemeInfo2 = c25618BzW.A04;
        int iA0A = AbstractC165627oS.A0A(c41681s6, cXl, 0);
        C24750yX.A0G(c27772D3i, 4);
        C24750yX.A0G(threadThemeInfo, 6);
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
        C25341Bv3 c25341Bv3 = new C25341Bv3();
        C24036BYj c24036BYj = new C24036BYj(c25341Bv3, c41681s6, 0, 0);
        String[] strArr = {"fbUserSession", "isSelected", "themePickerProps", "themePreviewLauncher", "threadKey", "threadThemeInfo"};
        c24036BYj.A03 = strArr;
        BitSet bitSetA1D = AbstractC93734aB.A1D(6);
        c24036BYj.A02 = bitSetA1D;
        c24036BYj.A01 = c25341Bv3;
        c24036BYj.A00 = c41681s6;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25341Bv3.A00 = fbUserSessionA09;
        bitSetA1D.set(0);
        c25341Bv3.A04 = threadThemeInfo;
        bitSetA1D.set(5);
        c25341Bv3.A03 = cXl;
        bitSetA1D.set(iA0A);
        c25341Bv3.A01 = c27772D3i;
        bitSetA1D.set(2);
        c25341Bv3.A02 = threadKey;
        bitSetA1D.set(4);
        boolean z = false;
        if (threadThemeInfo2 != null && threadThemeInfo2.A0S == threadThemeInfo.A0S) {
            z = true;
        }
        c25341Bv3.A05 = z;
        AbstractC93744aC.A1G(c24036BYj, bitSetA1D, strArr, 1, 6);
        c2q5A0X.A00 = c24036BYj.A01;
        c2q5A0X.A00(i);
        return new C2Q6(c2q5A0X);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0c(C44101wk c44101wk) {
        ThreadThemeInfo threadThemeInfo = this.A04;
        ImmutableList immutableList = this.A05;
        AbstractC93754aD.A1K(c44101wk, immutableList);
        if (threadThemeInfo != null) {
            Iterator<E> it = immutableList.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                if (threadThemeInfo.A0S == ((ThreadThemeInfo) next).A0S) {
                    AbstractC90174Ip.A0I(c44101wk, i);
                }
                i = i2;
            }
        }
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        ImmutableList immutableList = this.A05;
        C27772D3i c27772D3i = this.A01;
        C24750yX.A0I(c44101wk, immutableList);
        C45131yY c45131yYA0N = AbstractC22355AkG.A0N(c27772D3i, 2);
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        c51502PvA00.A03();
        C27772D3i.A00(c44101wk, c51502PvA00, c27772D3i, 2132021292);
        c45131yYA0N.A00(c51502PvA00);
        return AbstractC22362AkN.A0h(c45131yYA0N, c44101wk, AbstractC22353AkE.A0U(c44101wk, immutableList), C25618BzW.class, "ThemeCustomizationPickerRichSection");
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25618BzW c25618BzW = (C25618BzW) abstractC874845h;
                ThreadThemeInfo threadThemeInfo = this.A04;
                ThreadThemeInfo threadThemeInfo2 = c25618BzW.A04;
                if (threadThemeInfo != null) {
                    if (threadThemeInfo.equals(threadThemeInfo2)) {
                    }
                } else if (threadThemeInfo2 != null) {
                    return false;
                }
                if (this.A00 == c25618BzW.A00) {
                    C27772D3i c27772D3i = this.A01;
                    C27772D3i c27772D3i2 = c25618BzW.A01;
                    if (c27772D3i != null) {
                        if (!c27772D3i.equals(c27772D3i2)) {
                            return false;
                        }
                    } else if (c27772D3i2 != null) {
                        return false;
                    }
                    CXl cXl = this.A03;
                    CXl cXl2 = c25618BzW.A03;
                    if (cXl != null) {
                        if (!cXl.equals(cXl2)) {
                            return false;
                        }
                    } else if (cXl2 != null) {
                        return false;
                    }
                    ImmutableList immutableList = this.A05;
                    ImmutableList immutableList2 = c25618BzW.A05;
                    if (immutableList != null) {
                        if (!immutableList.equals(immutableList2)) {
                            return false;
                        }
                    } else if (immutableList2 != null) {
                        return false;
                    }
                    ThreadKey threadKey = this.A02;
                    ThreadKey threadKey2 = c25618BzW.A02;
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

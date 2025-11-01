package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.BzZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25621BzZ extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.DRAWABLE)
    public Drawable A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27772D3i A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CXl A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadThemeInfo A06;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A07;

    public C25621BzZ() {
        super("ThemeCustomizationPickerColorSection");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0042  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        boolean z;
        if (c89744Gn.A01 != 1463818325) {
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        ThreadThemeInfo threadThemeInfo = (ThreadThemeInfo) ((C2QO) obj).A01;
        C25621BzZ c25621BzZ = (C25621BzZ) c4aq;
        ThreadThemeInfo threadThemeInfo2 = c25621BzZ.A06;
        int i = c25621BzZ.A00;
        Drawable drawable = c25621BzZ.A01;
        Drawable drawable2 = c25621BzZ.A02;
        CXl cXl = c25621BzZ.A05;
        ThreadKey threadKey = c25621BzZ.A04;
        AbstractC93764aE.A0k(0, c41681s6, drawable, drawable2);
        C18O.A1P(cXl, 5, threadThemeInfo);
        FbUserSession fbUserSessionA09 = AbstractC93764aE.A09(c41681s6);
        C2Q5 c2q5A0X = AbstractC22352AkD.A0X();
        if (threadThemeInfo2 != null) {
            z = threadThemeInfo2.A0S == threadThemeInfo.A0S;
        }
        C24750yX.A0G(fbUserSessionA09, 5);
        C24712BkD c24712BkD = new C24712BkD();
        c24712BkD.A06 = z;
        c24712BkD.A00 = drawable;
        c24712BkD.A01 = drawable2;
        c24712BkD.A05 = threadThemeInfo;
        c24712BkD.A02 = fbUserSessionA09;
        c24712BkD.A04 = cXl;
        c24712BkD.A03 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC22354AkF.A0d(new C24893Bn8(c24712BkD, i), c2q5A0X);
    }

    @Override // p000X.AbstractC90174Ip
    public void A0c(C44101wk c44101wk) {
        ThreadThemeInfo threadThemeInfo = this.A06;
        ImmutableList immutableList = this.A07;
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
                    return;
                }
                i = i2;
            }
        }
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        ImmutableList immutableList = this.A07;
        C27772D3i c27772D3i = this.A03;
        C24750yX.A0I(c44101wk, immutableList);
        C45131yY c45131yYA0N = AbstractC22355AkG.A0N(c27772D3i, 2);
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        c51502PvA00.A03();
        C27772D3i.A00(c44101wk, c51502PvA00, c27772D3i, 2132021291);
        c45131yYA0N.A00(c51502PvA00);
        return AbstractC22362AkN.A0h(c45131yYA0N, c44101wk, AbstractC22353AkE.A0U(c44101wk, immutableList), C25621BzZ.class, "ThemeCustomizationPickerColorSection");
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25621BzZ c25621BzZ = (C25621BzZ) abstractC874845h;
                ThreadThemeInfo threadThemeInfo = this.A06;
                ThreadThemeInfo threadThemeInfo2 = c25621BzZ.A06;
                if (threadThemeInfo != null) {
                    if (threadThemeInfo.equals(threadThemeInfo2)) {
                    }
                } else if (threadThemeInfo2 != null) {
                    return false;
                }
                if (this.A00 == c25621BzZ.A00) {
                    Drawable drawable = this.A01;
                    Drawable drawable2 = c25621BzZ.A01;
                    if (drawable != null) {
                        if (!drawable.equals(drawable2)) {
                            return false;
                        }
                    } else if (drawable2 != null) {
                        return false;
                    }
                    Drawable drawable3 = this.A02;
                    Drawable drawable4 = c25621BzZ.A02;
                    if (drawable3 != null) {
                        if (!drawable3.equals(drawable4)) {
                            return false;
                        }
                    } else if (drawable4 != null) {
                        return false;
                    }
                    C27772D3i c27772D3i = this.A03;
                    C27772D3i c27772D3i2 = c25621BzZ.A03;
                    if (c27772D3i != null) {
                        if (!c27772D3i.equals(c27772D3i2)) {
                            return false;
                        }
                    } else if (c27772D3i2 != null) {
                        return false;
                    }
                    CXl cXl = this.A05;
                    CXl cXl2 = c25621BzZ.A05;
                    if (cXl != null) {
                        if (!cXl.equals(cXl2)) {
                            return false;
                        }
                    } else if (cXl2 != null) {
                        return false;
                    }
                    ImmutableList immutableList = this.A07;
                    ImmutableList immutableList2 = c25621BzZ.A07;
                    if (immutableList != null) {
                        if (!immutableList.equals(immutableList2)) {
                            return false;
                        }
                    } else if (immutableList2 != null) {
                        return false;
                    }
                    ThreadKey threadKey = this.A04;
                    ThreadKey threadKey2 = c25621BzZ.A04;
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

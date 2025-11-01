package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bz8 */
/* loaded from: classes6.dex */
public final class C25594Bz8 extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public Drawable A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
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
    public CYO A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadThemeInfo A07;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A08;

    public C25594Bz8() {
        super("ThreadCustomizationPickerThemeGroupSection");
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        String strA0O = c44101wk.A0O();
        ImmutableList immutableList = this.A08;
        CYI cyi = new CYI();
        cyi.A01 = strA0O;
        cyi.A00 = immutableList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ImmutableList immutableListA01 = (ImmutableList) c44101wk.A0N(cyi, strA0O, 1);
        if (immutableListA01 == null) {
            ImmutableList immutableList2 = this.A08;
            C24750yX.A0G(immutableList2, 0);
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator<E> it = immutableList2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                String strBLV = ((ThreadThemeInfo) next).BLV();
                if (AbstractC22355AkG.A1Y(C0RG.A0C, strBLV) || AbstractC22355AkG.A1Y(C0RG.A0N, strBLV)) {
                    builder.add(next);
                }
            }
            immutableListA01 = C1C4.A01(builder);
            c44101wk.A0U(cyi, immutableListA01, strA0O, 1);
        }
        String strA0O2 = c44101wk.A0O();
        ImmutableList immutableList3 = this.A08;
        CYH cyh = new CYH();
        cyh.A01 = strA0O2;
        cyh.A00 = immutableList3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ImmutableList immutableListA012 = (ImmutableList) c44101wk.A0N(cyh, strA0O2, 0);
        if (immutableListA012 == null) {
            ImmutableList immutableList4 = this.A08;
            C24750yX.A0G(immutableList4, 0);
            ImmutableList.Builder builder2 = ImmutableList.builder();
            Iterator<E> it2 = immutableList4.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                if (AbstractC22355AkG.A1Y(C0RG.A01, ((ThreadThemeInfo) next2).BLV())) {
                    builder2.add(next2);
                }
            }
            immutableListA012 = C1C4.A01(builder2);
            c44101wk.A0U(cyh, immutableListA012, strA0O2, 0);
        }
        ThreadThemeInfo threadThemeInfo = this.A07;
        CYO cyo = this.A06;
        Drawable drawable = this.A01;
        Drawable drawable2 = this.A02;
        CXl cXl = this.A05;
        C27772D3i c27772D3i = this.A03;
        int i = this.A00;
        ThreadKey threadKey = this.A04;
        C24750yX.A0G(cyo, 4);
        AbstractC93764aE.A14(drawable, drawable2, cXl);
        C24750yX.A0G(c27772D3i, 8);
        C45141yZ c45141yZ = new C45141yZ();
        if (!immutableListA01.isEmpty()) {
            C25618BzW c25618BzW = new C25618BzW();
            c25618BzW.A04 = threadThemeInfo;
            c25618BzW.A02 = threadKey;
            c25618BzW.A00 = i;
            c25618BzW.A03 = cXl;
            c25618BzW.A01 = c27772D3i;
            c25618BzW.A05 = immutableListA01;
            c45141yZ.A00.add(c25618BzW);
        }
        if (!immutableListA012.isEmpty()) {
            C25621BzZ c25621BzZ = new C25621BzZ();
            c25621BzZ.A06 = threadThemeInfo;
            c25621BzZ.A00 = cyo.A01;
            c25621BzZ.A01 = drawable;
            c25621BzZ.A02 = drawable2;
            c25621BzZ.A05 = cXl;
            c25621BzZ.A07 = immutableListA012;
            c25621BzZ.A03 = c27772D3i;
            c25621BzZ.A04 = threadKey;
            c45141yZ.A00.add(c25621BzZ.A0k(false));
        }
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25594Bz8 c25594Bz8 = (C25594Bz8) abstractC874845h;
                ThreadThemeInfo threadThemeInfo = this.A07;
                ThreadThemeInfo threadThemeInfo2 = c25594Bz8.A07;
                if (threadThemeInfo != null) {
                    if (threadThemeInfo.equals(threadThemeInfo2)) {
                    }
                } else if (threadThemeInfo2 != null) {
                    return false;
                }
                if (this.A00 == c25594Bz8.A00) {
                    Drawable drawable = this.A01;
                    Drawable drawable2 = c25594Bz8.A01;
                    if (drawable != null) {
                        if (!drawable.equals(drawable2)) {
                            return false;
                        }
                    } else if (drawable2 != null) {
                        return false;
                    }
                    CYO cyo = this.A06;
                    CYO cyo2 = c25594Bz8.A06;
                    if (cyo != null) {
                        if (!cyo.equals(cyo2)) {
                            return false;
                        }
                    } else if (cyo2 != null) {
                        return false;
                    }
                    Drawable drawable3 = this.A02;
                    Drawable drawable4 = c25594Bz8.A02;
                    if (drawable3 != null) {
                        if (!drawable3.equals(drawable4)) {
                            return false;
                        }
                    } else if (drawable4 != null) {
                        return false;
                    }
                    C27772D3i c27772D3i = this.A03;
                    C27772D3i c27772D3i2 = c25594Bz8.A03;
                    if (c27772D3i != null) {
                        if (!c27772D3i.equals(c27772D3i2)) {
                            return false;
                        }
                    } else if (c27772D3i2 != null) {
                        return false;
                    }
                    CXl cXl = this.A05;
                    CXl cXl2 = c25594Bz8.A05;
                    if (cXl != null) {
                        if (!cXl.equals(cXl2)) {
                            return false;
                        }
                    } else if (cXl2 != null) {
                        return false;
                    }
                    ImmutableList immutableList = this.A08;
                    ImmutableList immutableList2 = c25594Bz8.A08;
                    if (immutableList != null) {
                        if (!immutableList.equals(immutableList2)) {
                            return false;
                        }
                    } else if (immutableList2 != null) {
                        return false;
                    }
                    ThreadKey threadKey = this.A04;
                    ThreadKey threadKey2 = c25594Bz8.A04;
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

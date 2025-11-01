package p000X;

import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.BzB */
/* loaded from: classes6.dex */
public final class C25597BzB extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27772D3i A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27644CzF A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public CXl A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadThemeInfo A04;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0C;

    public C25597BzB() {
        super("ThreadCustomizationPickerCustomThemeGroupSection");
        this.A07 = false;
        this.A08 = false;
        this.A0A = false;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        C2Pu c2PuA0W;
        Integer num;
        String strA0O = c44101wk.A0O();
        ImmutableList immutableList = this.A05;
        ThreadThemeInfo threadThemeInfo = this.A04;
        CYS cys = new CYS();
        cys.A02 = strA0O;
        cys.A01 = immutableList;
        cys.A00 = threadThemeInfo;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Iterable iterableA01 = (ImmutableCollection) c44101wk.A0N(cys, strA0O, 1);
        if (iterableA01 == null) {
            ImmutableList immutableList2 = this.A05;
            ThreadThemeInfo threadThemeInfo2 = this.A04;
            C24750yX.A0G(immutableList2, 0);
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator<E> it = immutableList2.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                ThreadThemeInfo threadThemeInfo3 = (ThreadThemeInfo) next;
                String strBLV = threadThemeInfo3.BLV();
                if (AbstractC22355AkG.A1Y(C0RG.A0C, strBLV) || AbstractC22355AkG.A1Y(C0RG.A0N, strBLV)) {
                    if (threadThemeInfo2 == null || threadThemeInfo3.A0S != threadThemeInfo2.A0S) {
                        builder.add(next);
                    }
                }
            }
            iterableA01 = C1C4.A01(builder);
            c44101wk.A0U(cys, iterableA01, strA0O, 1);
        }
        String strA0O2 = c44101wk.A0O();
        ImmutableList immutableList3 = this.A05;
        ThreadThemeInfo threadThemeInfo4 = this.A04;
        CYQ cyq = new CYQ();
        cyq.A02 = strA0O2;
        cyq.A01 = immutableList3;
        cyq.A00 = threadThemeInfo4;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Iterable iterableA012 = (ImmutableCollection) c44101wk.A0N(cyq, strA0O2, 0);
        if (iterableA012 == null) {
            ImmutableList immutableList4 = this.A05;
            ThreadThemeInfo threadThemeInfo5 = this.A04;
            C24750yX.A0G(immutableList4, 0);
            ImmutableList.Builder builder2 = ImmutableList.builder();
            Iterator<E> it2 = immutableList4.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                ThreadThemeInfo threadThemeInfo6 = (ThreadThemeInfo) next2;
                if (AbstractC22355AkG.A1Y(C0RG.A01, threadThemeInfo6.BLV()) && (threadThemeInfo5 == null || threadThemeInfo6.A0S != threadThemeInfo5.A0S)) {
                    if (threadThemeInfo6.A0S != 1445431836365195L) {
                        builder2.add(next2);
                    }
                }
            }
            iterableA012 = C1C4.A01(builder2);
            c44101wk.A0U(cyq, iterableA012, strA0O2, 0);
        }
        String strA0O3 = c44101wk.A0O();
        ImmutableList immutableList5 = this.A05;
        ThreadThemeInfo threadThemeInfo7 = this.A04;
        boolean z = this.A09;
        CYU cyu = new CYU();
        cyu.A02 = strA0O3;
        cyu.A01 = immutableList5;
        cyu.A00 = threadThemeInfo7;
        cyu.A03 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ImmutableCollection immutableCollectionBuild = (ImmutableCollection) c44101wk.A0N(cyu, strA0O3, 2);
        if (immutableCollectionBuild == null) {
            ImmutableList immutableList6 = this.A05;
            ThreadThemeInfo threadThemeInfo8 = this.A04;
            boolean z2 = this.A09;
            C24750yX.A0G(immutableList6, 0);
            if (z2) {
                immutableCollectionBuild = ImmutableList.m410of();
            } else {
                ImmutableList.Builder builder3 = ImmutableList.builder();
                Iterator<E> it3 = immutableList6.iterator();
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    ThreadThemeInfo threadThemeInfo9 = (ThreadThemeInfo) next3;
                    String strBLV2 = threadThemeInfo9.BLV();
                    if (AbstractC22355AkG.A1Y(C0RG.A01, strBLV2) || AbstractC22355AkG.A1Y(C0RG.A0C, strBLV2) || AbstractC22355AkG.A1Y(C0RG.A0N, strBLV2) || AbstractC22355AkG.A1Y(C0RG.A15, strBLV2) || AbstractC22355AkG.A1Y(C0RG.A1G, strBLV2)) {
                        if (threadThemeInfo8 != null) {
                            long j = threadThemeInfo9.A0S;
                            if (j == threadThemeInfo8.A0S && j != 1445431836365195L) {
                                builder3.add(next3);
                            }
                        }
                    }
                }
                immutableCollectionBuild = builder3.build();
            }
            C24750yX.A0C(immutableCollectionBuild);
            c44101wk.A0U(cyu, immutableCollectionBuild, strA0O3, 2);
        }
        String strA0O4 = c44101wk.A0O();
        ImmutableList immutableList7 = this.A05;
        ThreadThemeInfo threadThemeInfo10 = this.A04;
        CYR cyr = new CYR();
        cyr.A02 = strA0O4;
        cyr.A01 = immutableList7;
        cyr.A00 = threadThemeInfo10;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Collection collectionA01 = (ImmutableCollection) c44101wk.A0N(cyr, strA0O4, 3);
        if (collectionA01 == null) {
            ImmutableList immutableList8 = this.A05;
            ThreadThemeInfo threadThemeInfo11 = this.A04;
            C24750yX.A0G(immutableList8, 0);
            ImmutableList.Builder builder4 = ImmutableList.builder();
            Iterator<E> it4 = immutableList8.iterator();
            while (it4.hasNext()) {
                Object next4 = it4.next();
                ThreadThemeInfo threadThemeInfo12 = (ThreadThemeInfo) next4;
                String strBLV3 = threadThemeInfo12.BLV();
                if (AbstractC22355AkG.A1Y(C0RG.A15, strBLV3) || AbstractC22355AkG.A1Y(C0RG.A1G, strBLV3)) {
                    if (threadThemeInfo11 == null || threadThemeInfo12.A0S != threadThemeInfo11.A0S) {
                        builder4.add(next4);
                    }
                }
            }
            collectionA01 = C1C4.A01(builder4);
            c44101wk.A0U(cyr, collectionA01, strA0O4, 3);
        }
        ThreadThemeInfo threadThemeInfo13 = this.A04;
        CXl cXl = this.A03;
        C27772D3i c27772D3i = this.A00;
        ThreadKey threadKey = this.A01;
        C27644CzF c27644CzF = this.A02;
        boolean z3 = this.A0B;
        boolean z4 = this.A0C;
        String str = this.A06;
        boolean z5 = this.A08;
        boolean z6 = this.A0A;
        boolean z7 = this.A07;
        AbstractC22360AkL.A1P(cXl, c27772D3i);
        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) AbstractC12100Xa.A0e(iterableA012, AbstractC12100Xa.A0e(iterableA01, (threadKey == null || !z3) ? AbstractC12100Xa.A0e(collectionA01, immutableCollectionBuild) : AbstractC12100Xa.A0e(immutableCollectionBuild, collectionA01))));
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C25613BzR c25613BzR = null;
        if (threadKey != null) {
            if (z3) {
                if (!z6) {
                    num = C0RG.A01;
                    builderA0x.add((Object) new BTI((ThreadThemeInfo) null, num));
                }
            } else if (z6) {
                num = C0RG.A0C;
                builderA0x.add((Object) new BTI((ThreadThemeInfo) null, num));
            }
        }
        C24750yX.A0F(immutableListCopyOf);
        Iterator<E> it5 = immutableListCopyOf.iterator();
        while (it5.hasNext()) {
            builderA0x.add((Object) new BTI((ThreadThemeInfo) it5.next(), C0RG.A00));
        }
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        if (z3 && z6) {
            C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
            C24922Bnb c24922Bnb = new C24922Bnb();
            c24922Bnb.A00 = c27772D3i;
            c24922Bnb.A01 = c27644CzF;
            c24922Bnb.A02 = cXl;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2PuA0W = AbstractC22358AkJ.A0W(c24922Bnb, c51502PvA00);
        } else {
            c2PuA0W = null;
        }
        c45131yYA0W.A01(c2PuA0W);
        if (!immutableListCopyOf.isEmpty()) {
            c25613BzR = new C25613BzR();
            c25613BzR.A05 = builderA0x.build();
            c25613BzR.A04 = threadThemeInfo13;
            c25613BzR.A01 = threadKey;
            c25613BzR.A03 = cXl;
            c25613BzR.A00 = c27772D3i;
            c25613BzR.A02 = c27644CzF;
            c25613BzR.A09 = z4;
            c25613BzR.A06 = str;
            c25613BzR.A08 = z5;
            c25613BzR.A07 = z7;
        }
        return AbstractC22356AkH.A0O(c45131yYA0W, c25613BzR);
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25597BzB c25597BzB = (C25597BzB) abstractC874845h;
                String str = this.A06;
                String str2 = c25597BzB.A06;
                if (str != null) {
                    if (str.equals(str2)) {
                    }
                } else if (str2 != null) {
                    return false;
                }
                ThreadThemeInfo threadThemeInfo = this.A04;
                ThreadThemeInfo threadThemeInfo2 = c25597BzB.A04;
                if (threadThemeInfo != null) {
                    if (!threadThemeInfo.equals(threadThemeInfo2)) {
                        return false;
                    }
                } else if (threadThemeInfo2 != null) {
                    return false;
                }
                C27644CzF c27644CzF = this.A02;
                C27644CzF c27644CzF2 = c25597BzB.A02;
                if (c27644CzF != null) {
                    if (!c27644CzF.equals(c27644CzF2)) {
                        return false;
                    }
                } else if (c27644CzF2 != null) {
                    return false;
                }
                if (this.A07 == c25597BzB.A07 && this.A08 == c25597BzB.A08 && this.A09 == c25597BzB.A09 && this.A0A == c25597BzB.A0A && this.A0B == c25597BzB.A0B && this.A0C == c25597BzB.A0C) {
                    C27772D3i c27772D3i = this.A00;
                    C27772D3i c27772D3i2 = c25597BzB.A00;
                    if (c27772D3i != null) {
                        if (!c27772D3i.equals(c27772D3i2)) {
                            return false;
                        }
                    } else if (c27772D3i2 != null) {
                        return false;
                    }
                    CXl cXl = this.A03;
                    CXl cXl2 = c25597BzB.A03;
                    if (cXl != null) {
                        if (!cXl.equals(cXl2)) {
                            return false;
                        }
                    } else if (cXl2 != null) {
                        return false;
                    }
                    ImmutableList immutableList = this.A05;
                    ImmutableList immutableList2 = c25597BzB.A05;
                    if (immutableList != null) {
                        if (!immutableList.equals(immutableList2)) {
                            return false;
                        }
                    } else if (immutableList2 != null) {
                        return false;
                    }
                    ThreadKey threadKey = this.A01;
                    ThreadKey threadKey2 = c25597BzB.A01;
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

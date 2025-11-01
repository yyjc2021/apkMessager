package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.BzA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25596BzA extends AbstractC874845h {

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C27533Cwp A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadThemeInfo A05;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A06;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableMap A08;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A09;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0A;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0B;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0C;

    public C25596BzA() {
        super("ThreadCustomizationPickerThemeGroupSection");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C45141yZ A0i(C44101wk c44101wk) {
        C25635Bzn c25635Bzn;
        ImmutableList immutableList = this.A07;
        ImmutableList immutableList2 = this.A06;
        MigColorScheme migColorScheme = this.A04;
        int i = this.A00;
        int i2 = this.A01;
        ThreadThemeInfo threadThemeInfo = this.A05;
        ImmutableMap immutableMap = this.A08;
        boolean z = this.A0C;
        boolean z2 = this.A0B;
        boolean z3 = this.A09;
        boolean z4 = this.A0A;
        C27533Cwp c27533Cwp = this.A03;
        FbUserSession fbUserSession = this.A02;
        C24750yX.A0G(c44101wk, 0);
        C18Q.A0W(immutableList, immutableList2, migColorScheme);
        AbstractC165617oR.A1W(immutableMap, 7, c27533Cwp);
        C45131yY c45131yYA0N = AbstractC22355AkG.A0N(fbUserSession, 13);
        C25634Bzm c25634Bzm = null;
        if (immutableList.isEmpty()) {
            c25635Bzn = null;
        } else {
            c25635Bzn = new C25635Bzn();
            c25635Bzn.A01 = fbUserSession;
            c25635Bzn.A05 = immutableList;
            c25635Bzn.A03 = migColorScheme;
            int i3 = i2;
            if (z2) {
                i3 = 3;
            }
            c25635Bzn.A00 = i3;
            if (z) {
                boolean z5 = z2 ? false : true;
                c25635Bzn.A0A = z5;
                c25635Bzn.A04 = threadThemeInfo;
                c25635Bzn.A06 = immutableMap;
                c25635Bzn.A02 = c27533Cwp;
                c25635Bzn.A09 = z2;
                c25635Bzn.A07 = z3;
                c25635Bzn.A08 = z4;
            }
        }
        c45131yYA0N.A01(c25635Bzn);
        if (!immutableList2.isEmpty()) {
            c25634Bzm = new C25634Bzm();
            c25634Bzm.A02 = fbUserSession;
            c25634Bzm.A06 = immutableList2;
            c25634Bzm.A04 = migColorScheme;
            c25634Bzm.A00 = i;
            c25634Bzm.A01 = z2 ? 3 : i2;
            c25634Bzm.A09 = z && !z2;
            c25634Bzm.A05 = threadThemeInfo;
            c25634Bzm.A03 = c27533Cwp;
            c25634Bzm.A08 = z2;
            c25634Bzm.A07 = z3;
        }
        return AbstractC22356AkH.A0O(c45131yYA0N, c25634Bzm);
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C25596BzA c25596BzA = (C25596BzA) abstractC874845h;
                ImmutableList immutableList = this.A06;
                ImmutableList immutableList2 = c25596BzA.A06;
                if (immutableList != null) {
                    if (immutableList.equals(immutableList2)) {
                    }
                } else if (immutableList2 != null) {
                    return false;
                }
                MigColorScheme migColorScheme = this.A04;
                MigColorScheme migColorScheme2 = c25596BzA.A04;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A02;
                FbUserSession fbUserSession2 = c25596BzA.A02;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                if (this.A09 == c25596BzA.A09 && this.A0A == c25596BzA.A0A && this.A0B == c25596BzA.A0B && this.A00 == c25596BzA.A00) {
                    C27533Cwp c27533Cwp = this.A03;
                    C27533Cwp c27533Cwp2 = c25596BzA.A03;
                    if (c27533Cwp != null) {
                        if (!c27533Cwp.equals(c27533Cwp2)) {
                            return false;
                        }
                    } else if (c27533Cwp2 != null) {
                        return false;
                    }
                    if (this.A01 == c25596BzA.A01 && this.A0C == c25596BzA.A0C) {
                        ImmutableList immutableList3 = this.A07;
                        ImmutableList immutableList4 = c25596BzA.A07;
                        if (immutableList3 != null) {
                            if (!immutableList3.equals(immutableList4)) {
                                return false;
                            }
                        } else if (immutableList4 != null) {
                            return false;
                        }
                        ImmutableMap immutableMap = this.A08;
                        ImmutableMap immutableMap2 = c25596BzA.A08;
                        if (immutableMap != null) {
                            if (!immutableMap.equals(immutableMap2)) {
                                return false;
                            }
                        } else if (immutableMap2 != null) {
                            return false;
                        }
                        ThreadThemeInfo threadThemeInfo = this.A05;
                        ThreadThemeInfo threadThemeInfo2 = c25596BzA.A05;
                        if (threadThemeInfo != null) {
                            if (!threadThemeInfo.equals(threadThemeInfo2)) {
                                return false;
                            }
                        } else if (threadThemeInfo2 != null) {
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

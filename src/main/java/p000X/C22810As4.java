package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuNavigateRow;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuOptionsRow;
import com.facebook.messaging.composer.platformmenu.row.PlatformMenuRow;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.As4, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22810As4 extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C136926bK A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C22802Aru A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A03;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A04;

    public C22810As4() {
        super("PlatformMenuSection");
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        C1GB c22812As6;
        if (c89744Gn.A01 != 1463818325) {
            return null;
        }
        C1GF c1gf = c89744Gn.A00;
        C4AQ c4aq = c1gf.A01;
        C41681s6 c41681s6 = c1gf.A00;
        PlatformMenuRow platformMenuRow = (PlatformMenuRow) ((C2QO) obj).A01;
        C22810As4 c22810As4 = (C22810As4) c4aq;
        FbUserSession fbUserSession = c22810As4.A00;
        MigColorScheme migColorScheme = c22810As4.A03;
        C136926bK c136926bK = c22810As4.A01;
        C24750yX.A0G(c41681s6, 0);
        AbstractC22363AkO.A1U(fbUserSession, migColorScheme, c136926bK, platformMenuRow);
        if (platformMenuRow instanceof PlatformMenuNavigateRow) {
            c22812As6 = new C24908BnN(c136926bK, (PlatformMenuNavigateRow) platformMenuRow, migColorScheme);
        } else {
            if (!(platformMenuRow instanceof PlatformMenuOptionsRow)) {
                throw AbstractC10760Rg.A04("Row type is not supported: ", AnonymousClass001.A0X(platformMenuRow));
            }
            c22812As6 = new C22812As6(fbUserSession, c136926bK, (PlatformMenuOptionsRow) platformMenuRow, migColorScheme);
        }
        return AbstractC22354AkF.A0d(c22812As6, AbstractC22352AkD.A0X());
    }

    @Override // p000X.AbstractC90174Ip
    public void A0f(C44101wk c44101wk, int i, int i2, int i3, int i4, int i5) {
        C22802Aru c22802Aru = this.A02;
        C24750yX.A0G(c22802Aru, 6);
        c22802Aru.A00.A00 = i4;
    }

    @Override // p000X.AbstractC90174Ip
    public C45141yZ A0i(C44101wk c44101wk) {
        ImmutableList immutableList = this.A04;
        C24750yX.A0I(c44101wk, immutableList);
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C2Q1 c2q1A0U = AbstractC22353AkE.A0U(c44101wk, immutableList);
        c2q1A0U.A05(AbstractC90174Ip.A07(c44101wk, C22810As4.class, "PlatformMenuSection"));
        c45131yYA0W.A00(c2q1A0U);
        C45141yZ c45141yZ = c45131yYA0W.A00;
        C24750yX.A0C(c45141yZ);
        return c45141yZ;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001c, code lost:
    
        if (r1.equals(r0) == false) goto L12;
     */
    @Override // p000X.AbstractC874845h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C22810As4 c22810As4 = (C22810As4) abstractC874845h;
                MigColorScheme migColorScheme = this.A03;
                MigColorScheme migColorScheme2 = c22810As4.A03;
                if (migColorScheme == null) {
                    if (migColorScheme2 != null) {
                        return false;
                    }
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c22810As4.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                C22802Aru c22802Aru = this.A02;
                C22802Aru c22802Aru2 = c22810As4.A02;
                if (c22802Aru != null) {
                    if (!c22802Aru.equals(c22802Aru2)) {
                        return false;
                    }
                } else if (c22802Aru2 != null) {
                    return false;
                }
                C136926bK c136926bK = this.A01;
                C136926bK c136926bK2 = c22810As4.A01;
                if (c136926bK != null) {
                    if (!c136926bK.equals(c136926bK2)) {
                        return false;
                    }
                } else if (c136926bK2 != null) {
                    return false;
                }
                ImmutableList immutableList = this.A04;
                ImmutableList immutableList2 = c22810As4.A04;
                if (immutableList != null) {
                    if (!immutableList.equals(immutableList2)) {
                        return false;
                    }
                } else if (immutableList2 != null) {
                    return false;
                }
            }
            return false;
        }
        return true;
    }
}

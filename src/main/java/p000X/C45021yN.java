package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableList;

/* renamed from: X.1yN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C45021yN extends AbstractC874845h {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C44791xx A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C44941yE A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C43981wX A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C45051yQ A04;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C4KC A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EnumC28201Db A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A07;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC875945w A08;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A09;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public String A0A;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0B;

    public C45021yN() {
        super("InboxSection");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00d6  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C45141yZ A0i(C44101wk c44101wk) {
        FbUserSession fbUserSession = this.A00;
        ImmutableList immutableList = this.A09;
        C4KC c4kc = this.A05;
        C44791xx c44791xx = this.A01;
        C44941yE c44941yE = this.A02;
        EnumC28201Db enumC28201Db = this.A06;
        C45051yQ c45051yQ = this.A04;
        C43981wX c43981wX = this.A03;
        MigColorScheme migColorScheme = this.A07;
        InterfaceC875945w interfaceC875945w = this.A08;
        boolean z = this.A0B;
        String str = this.A0A;
        C24750yX.A0G(c44101wk, 0);
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(immutableList, 2);
        C24750yX.A0G(c4kc, 3);
        C24750yX.A0G(c44941yE, 5);
        C24750yX.A0G(enumC28201Db, 6);
        C24750yX.A0G(c45051yQ, 7);
        C24750yX.A0G(c43981wX, 8);
        C24750yX.A0G(migColorScheme, 9);
        C24750yX.A0G(interfaceC875945w, 10);
        C271918d c271918d = new C271918d(67980);
        C271918d c271918d2 = new C271918d(67987);
        C45131yY c45131yY = new C45131yY();
        if (!immutableList.isEmpty()) {
            c45131yY.A00.A00.add(new C51492Pt());
            c271918d.get();
            Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24750yX.A0C(contextA00);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(contextA00, null, 65552);
            FbUserSession fbUserSession2 = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342156605514194353L)) {
                C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
                c51502PvA00.A05(c45051yQ.A00(c44101wk, enumC28201Db, migColorScheme, z));
                ((C4DK) c51502PvA00).A00.A07 = "searchBarSection";
                c45131yY.A01(c51502PvA00.A01());
            }
            if (c43981wX.A00 == null) {
                c271918d2.get();
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324952193980445L)) {
                    C51502Pv c51502PvA002 = C2Pu.A00(c44101wk);
                    c51502PvA002.A05(new C51522Px(c43981wX));
                    c45131yY.A01(c51502PvA002.A01());
                }
            }
        }
        C45151ya c45151ya = new C45151ya();
        c45151ya.A02 = c44941yE;
        c45151ya.A09 = immutableList;
        c45151ya.A06 = migColorScheme;
        c45151ya.A00 = fbUserSession;
        c45151ya.A03 = c4kc;
        c45151ya.A01 = c44791xx;
        c45151ya.A08 = str;
        c45151ya.A07 = interfaceC875945w;
        ((AbstractC874845h) c45151ya).A07 = "inboxUnitItems";
        C45141yZ c45141yZ = c45131yY.A00;
        c45141yZ.A00.add(c45151ya);
        return c45141yZ;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C45021yN c45021yN = (C45021yN) abstractC874845h;
                MigColorScheme migColorScheme = this.A07;
                MigColorScheme migColorScheme2 = c45021yN.A07;
                if (migColorScheme != null) {
                    if (migColorScheme.equals(migColorScheme2)) {
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                String str = this.A0A;
                String str2 = c45021yN.A0A;
                if (str != null) {
                    if (!str.equals(str2)) {
                        return false;
                    }
                } else if (str2 != null) {
                    return false;
                }
                if (this.A0B == c45021yN.A0B) {
                    FbUserSession fbUserSession = this.A00;
                    FbUserSession fbUserSession2 = c45021yN.A00;
                    if (fbUserSession != null) {
                        if (!fbUserSession.equals(fbUserSession2)) {
                            return false;
                        }
                    } else if (fbUserSession2 != null) {
                        return false;
                    }
                    C44791xx c44791xx = this.A01;
                    C44791xx c44791xx2 = c45021yN.A01;
                    if (c44791xx != null) {
                        if (!c44791xx.equals(c44791xx2)) {
                            return false;
                        }
                    } else if (c44791xx2 != null) {
                        return false;
                    }
                    C44941yE c44941yE = this.A02;
                    C44941yE c44941yE2 = c45021yN.A02;
                    if (c44941yE != null) {
                        if (!c44941yE.equals(c44941yE2)) {
                            return false;
                        }
                    } else if (c44941yE2 != null) {
                        return false;
                    }
                    ImmutableList immutableList = this.A09;
                    ImmutableList immutableList2 = c45021yN.A09;
                    if (immutableList != null) {
                        if (!immutableList.equals(immutableList2)) {
                            return false;
                        }
                    } else if (immutableList2 != null) {
                        return false;
                    }
                    C4KC c4kc = this.A05;
                    C4KC c4kc2 = c45021yN.A05;
                    if (c4kc != null) {
                        if (!c4kc.equals(c4kc2)) {
                            return false;
                        }
                    } else if (c4kc2 != null) {
                        return false;
                    }
                    InterfaceC875945w interfaceC875945w = this.A08;
                    InterfaceC875945w interfaceC875945w2 = c45021yN.A08;
                    if (interfaceC875945w != null) {
                        if (!interfaceC875945w.equals(interfaceC875945w2)) {
                            return false;
                        }
                    } else if (interfaceC875945w2 != null) {
                        return false;
                    }
                    C43981wX c43981wX = this.A03;
                    C43981wX c43981wX2 = c45021yN.A03;
                    if (c43981wX != null) {
                        if (!c43981wX.equals(c43981wX2)) {
                            return false;
                        }
                    } else if (c43981wX2 != null) {
                        return false;
                    }
                    C45051yQ c45051yQ = this.A04;
                    C45051yQ c45051yQ2 = c45021yN.A04;
                    if (c45051yQ != null) {
                        if (!c45051yQ.equals(c45051yQ2)) {
                            return false;
                        }
                    } else if (c45051yQ2 != null) {
                        return false;
                    }
                    EnumC28201Db enumC28201Db = this.A06;
                    EnumC28201Db enumC28201Db2 = c45021yN.A06;
                    if (enumC28201Db != null) {
                        if (!enumC28201Db.equals(enumC28201Db2)) {
                            return false;
                        }
                    } else if (enumC28201Db2 != null) {
                        return false;
                    }
                }
            }
            return false;
        }
        return true;
    }
}

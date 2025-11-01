package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.presence.unifiedpresence.UnifiedPresenceViewLoggerItem;
import com.facebook.presence.api.model.Note;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.EDr */
/* loaded from: classes7.dex */
public final class C30220EDr implements C4M3 {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final FbUserSession A04;

    public C30220EDr(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A04 = fbUserSession;
        this.A03 = ECG.A0G();
        this.A00 = C273318u.A00(81982);
        this.A01 = C273518x.A00(16618);
        this.A02 = C273518x.A00(16658);
    }

    public static C2L6 A00(EnumC32461FLd enumC32461FLd, EJ2 ej2, C38941mF c38941mF) {
        C2L6 c2l6 = new C2L6(c38941mF);
        StringBuilder sb = new StringBuilder();
        sb.append(enumC32461FLd.unitId);
        sb.append(':');
        sb.append(ej2.A04);
        c2l6.A0r("id", sb.toString());
        return c2l6;
    }

    public static final C2L6 A01(EJ2 ej2) {
        EnumC32461FLd enumC32461FLd = ej2.A05;
        EnumC32461FLd enumC32461FLd2 = EnumC32461FLd.A03;
        if (enumC32461FLd != enumC32461FLd2) {
            throw C18N.A0k();
        }
        C2L6 c2l6A00 = A00(enumC32461FLd, ej2, C38941mF.A00);
        c2l6A00.A0n("rp", ej2.A02);
        c2l6A00.A0n(MDo.__redex_internal_original_name, 0);
        A03(enumC32461FLd, ej2, c2l6A00, enumC32461FLd2);
        c2l6A00.A0r("mt", ej2.A08);
        c2l6A00.A0r("mst", ej2.A07);
        return c2l6A00;
    }

    public static final C2L6 A02(EJ2 ej2) {
        EnumC32461FLd enumC32461FLd = ej2.A05;
        EnumC32461FLd enumC32461FLd2 = EnumC32461FLd.A02;
        if (enumC32461FLd != enumC32461FLd2 && enumC32461FLd != EnumC32461FLd.A05) {
            throw C18N.A0k();
        }
        C38941mF c38941mF = C38941mF.A00;
        C2L6 c2l6A00 = A00(enumC32461FLd, ej2, c38941mF);
        int i = ej2.A02;
        c2l6A00.A0n("rp", i);
        c2l6A00.A0n("anrp", i);
        A03(enumC32461FLd, ej2, c2l6A00, enumC32461FLd2);
        UnifiedPresenceViewLoggerItem unifiedPresenceViewLoggerItem = ej2.A06;
        if (unifiedPresenceViewLoggerItem != null) {
            c2l6A00.A0r("as", unifiedPresenceViewLoggerItem.A04);
            c2l6A00.A0r("an", unifiedPresenceViewLoggerItem.A05 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
            Long l = unifiedPresenceViewLoggerItem.A02;
            if (l != null) {
                c2l6A00.A0r("lat", String.valueOf(l));
            }
            Note note = unifiedPresenceViewLoggerItem.A00;
            if (note != null) {
                c2l6A00.A0r("item_type", "26");
                C2L6 c2l6A0w = AbstractC93734aB.A0w(c38941mF);
                c2l6A0w.A0o("note_id", note.A05);
                c2l6A00.A0r("note", c2l6A0w.toString());
            }
        }
        return c2l6A00;
    }

    public static void A03(EnumC32461FLd enumC32461FLd, EJ2 ej2, C2L6 c2l6, Object obj) {
        c2l6.A0r("st", obj.toString());
        c2l6.A0r("src", "CONTACTS_M4");
        c2l6.A0r("u", enumC32461FLd.analyticsTag);
        c2l6.A0n("up", ej2.A03);
        c2l6.A0r("ulg", AbstractC33053FjA.A00(ej2));
    }

    public final void A04(FbUserSession fbUserSession, EJ2 ej2) {
        C24750yX.A0I(fbUserSession, ej2);
        AbstractC62122ri abstractC62122riA0G = ECF.A0G(C30491EPw.A00(ECH.A08(this.A03)), "inbox2_click");
        ((C1SJ) C273418w.A0D(this.A01)).A0C(fbUserSession, "active_now_friends_tab");
        ((C35221fa) C273418w.A0D(this.A02)).A07(C18M.A00(77), "active_now_friends_tab");
        if (abstractC62122riA0G.A0C()) {
            ECJ.A0t(abstractC62122riA0G, A02(ej2), "i");
        }
    }

    @Override // p000X.C4M3
    public void Bhg(Collection collection) {
        C24750yX.A0G(collection, 0);
        if (collection.isEmpty()) {
            return;
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            C51802Rf c51802Rf = (C51802Rf) it.next();
            InterfaceC88884Cl interfaceC88884Cl = c51802Rf.A05;
            if (interfaceC88884Cl != null) {
                if (!mapA0w.containsKey(((EJ2) interfaceC88884Cl).A05)) {
                    InterfaceC88884Cl interfaceC88884Cl2 = c51802Rf.A05;
                    if (interfaceC88884Cl2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    mapA0w.put(((EJ2) interfaceC88884Cl2).A05, AnonymousClass001.A0t());
                }
                InterfaceC88884Cl interfaceC88884Cl3 = c51802Rf.A05;
                if (interfaceC88884Cl3 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Object obj = mapA0w.get(((EJ2) interfaceC88884Cl3).A05);
                if (obj == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ((AbstractCollection) obj).add(c51802Rf);
            }
        }
        Iterator itA0t = C18O.A0t(mapA0w);
        while (itA0t.hasNext()) {
            EnumC32461FLd enumC32461FLd = (EnumC32461FLd) itA0t.next();
            AbstractCollection abstractCollection = (AbstractCollection) mapA0w.get(enumC32461FLd);
            if (abstractCollection != null) {
                int iOrdinal = enumC32461FLd.ordinal();
                if (iOrdinal == 3 || iOrdinal == 0) {
                    FbUserSession fbUserSession = this.A04;
                    AbstractC62122ri abstractC62122riA0G = ECF.A0G(C30491EPw.A00(ECH.A08(this.A03)), "inbox2_vpv");
                    if (abstractC62122riA0G.A0C()) {
                        C77173i9 c77173i9A0i = ECG.A0i();
                        Iterator itA0z = C18N.A0z(abstractCollection);
                        while (itA0z.hasNext()) {
                            C51802Rf c51802Rf2 = (C51802Rf) C18N.A0o(itA0z);
                            InterfaceC88884Cl interfaceC88884Cl4 = c51802Rf2.A05;
                            if (interfaceC88884Cl4 != null) {
                                C2L6 c2l6A02 = A02((EJ2) interfaceC88884Cl4);
                                c2l6A02.A0n(MDo.__redex_internal_original_name, c51802Rf2.A01);
                                c2l6A02.A0o("t", AbstractC93734aB.A07(c51802Rf2.A02));
                                c77173i9A0i.A0h(c2l6A02);
                            }
                        }
                        ECJ.A0t(abstractC62122riA0G, c77173i9A0i, "is");
                    }
                    Iterator itA0z2 = C18N.A0z(abstractCollection);
                    while (itA0z2.hasNext()) {
                        C51802Rf c51802Rf3 = (C51802Rf) C18N.A0o(itA0z2);
                        if (c51802Rf3.A05 != null) {
                            C81393qD c81393qD = (C81393qD) C273418w.A0D(this.A00);
                            InterfaceC88884Cl interfaceC88884Cl5 = c51802Rf3.A05;
                            if (interfaceC88884Cl5 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            EJ2 ej2 = (EJ2) interfaceC88884Cl5;
                            long j = ej2.A04;
                            String str = ej2.A09;
                            if (ECJ.A1R(c81393qD)) {
                                C273418w.A0G(c81393qD.A01);
                                C1BN.A0A();
                                C81393qD.A02(fbUserSession, c81393qD, "tab", "an", str, C18N.A08(C1CO.A08(), 36597038374325885L), 1, 3, j);
                            }
                        }
                    }
                } else if (iOrdinal == 1) {
                    FbUserSession fbUserSession2 = this.A04;
                    AbstractC62122ri abstractC62122riA0G2 = ECF.A0G(C30491EPw.A00(ECH.A08(this.A03)), "inbox2_vpv");
                    if (abstractC62122riA0G2.A0C()) {
                        C77173i9 c77173i9A0i2 = ECG.A0i();
                        Iterator itA0z3 = C18N.A0z(abstractCollection);
                        while (itA0z3.hasNext()) {
                            C51802Rf c51802Rf4 = (C51802Rf) C18N.A0o(itA0z3);
                            InterfaceC88884Cl interfaceC88884Cl6 = c51802Rf4.A05;
                            if (interfaceC88884Cl6 != null) {
                                C2L6 c2l6A01 = A01((EJ2) interfaceC88884Cl6);
                                c2l6A01.A0o("t", AbstractC93734aB.A07(c51802Rf4.A02));
                                c77173i9A0i2.A0h(c2l6A01);
                            }
                        }
                        ECJ.A0t(abstractC62122riA0G2, c77173i9A0i2, "is");
                    }
                    Iterator itA0z4 = C18N.A0z(abstractCollection);
                    while (itA0z4.hasNext()) {
                        C51802Rf c51802Rf5 = (C51802Rf) C18N.A0o(itA0z4);
                        if (c51802Rf5.A05 != null) {
                            C81393qD c81393qD2 = (C81393qD) C273418w.A0D(this.A00);
                            InterfaceC88884Cl interfaceC88884Cl7 = c51802Rf5.A05;
                            if (interfaceC88884Cl7 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            EJ2 ej22 = (EJ2) interfaceC88884Cl7;
                            long j2 = ej22.A04;
                            String str2 = ej22.A09;
                            if (ECJ.A1R(c81393qD2)) {
                                C273418w.A0G(c81393qD2.A01);
                                C1BN.A0A();
                                C81393qD.A02(fbUserSession2, c81393qD2, "tab", "story", str2, C18N.A08(C1CO.A08(), 36597038374325885L), 1, 3, j2);
                            }
                        }
                    }
                } else if (iOrdinal == 2) {
                    AbstractC62122ri abstractC62122riA0G3 = ECF.A0G(C30491EPw.A00(ECH.A08(this.A03)), "inbox2_vpv");
                    if (abstractC62122riA0G3.A0C()) {
                        C38941mF c38941mF = C38941mF.A00;
                        C77173i9 c77173i9 = new C77173i9(c38941mF);
                        Iterator itA0z5 = C18N.A0z(abstractCollection);
                        while (itA0z5.hasNext()) {
                            C51802Rf c51802Rf6 = (C51802Rf) C18N.A0o(itA0z5);
                            InterfaceC88884Cl interfaceC88884Cl8 = c51802Rf6.A05;
                            if (interfaceC88884Cl8 != null) {
                                EJ2 ej23 = (EJ2) interfaceC88884Cl8;
                                EnumC32461FLd enumC32461FLd2 = ej23.A05;
                                if (enumC32461FLd2 != EnumC32461FLd.A04) {
                                    throw C18N.A0k();
                                }
                                C2L6 c2l6A00 = A00(enumC32461FLd2, ej23, c38941mF);
                                c2l6A00.A0n("rp", ej23.A02);
                                A03(enumC32461FLd2, ej23, c2l6A00, EnumC32461FLd.A02);
                                UnifiedPresenceViewLoggerItem unifiedPresenceViewLoggerItem = ej23.A06;
                                if (unifiedPresenceViewLoggerItem != null) {
                                    c2l6A00.A0r("as", unifiedPresenceViewLoggerItem.A04);
                                    Long l = unifiedPresenceViewLoggerItem.A02;
                                    if (l != null) {
                                        c2l6A00.A0r("lat", String.valueOf(l));
                                    }
                                }
                                c2l6A00.A0n(MDo.__redex_internal_original_name, c51802Rf6.A01);
                                c2l6A00.A0o("t", AbstractC93734aB.A07(c51802Rf6.A02));
                                c77173i9.A0h(c2l6A00);
                            }
                        }
                        ECJ.A0t(abstractC62122riA0G3, c77173i9, "is");
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
        }
    }
}

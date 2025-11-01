package com.facebook.messaging.inboxsubtabs.plugins.subtabs.itemviewbinder;

import android.content.Context;
import android.os.SystemClock;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.inboxsubtabs.plugins.subtabs.itemviewbinder.InboxSubtabsItemViewBinderImplementation;
import com.facebook.messaging.lockchat.auth.AuthLockChatState;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.quicklog.MarkerEditor;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC63092tJ;
import p000X.AbstractC90674Kz;
import p000X.AbstractC93724aA;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.AnonymousClass489;
import p000X.C02M;
import p000X.C0K4;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C120585mG;
import p000X.C120595mH;
import p000X.C120615mJ;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C24Z;
import p000X.C25498Bxa;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2KS;
import p000X.C2QT;
import p000X.C2RD;
import p000X.C2RU;
import p000X.C35331fn;
import p000X.C35401fu;
import p000X.C35701gQ;
import p000X.C40121p0;
import p000X.C41681s6;
import p000X.C57162hE;
import p000X.C57292hS;
import p000X.C61812rB;
import p000X.E8T;
import p000X.EnumC28201Db;
import p000X.EnumC35341fo;
import p000X.EnumC81693qi;
import p000X.InterfaceC877646s;
import p000X.InterfaceC90164Io;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class InboxSubtabsItemViewBinderImplementation {
    public C120595mH A00;
    public EnumC28201Db A01;
    public E8T A02;
    public final Context A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C41681s6 A0E;
    public final C57162hE A0F;
    public final C35401fu A0G;
    public final EnumC35341fo A0H;
    public final C0K4 A0I;
    public final AbstractC90674Kz A0J;

    public InboxSubtabsItemViewBinderImplementation(FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C41681s6 c41681s6, EnumC35341fo enumC35341fo) {
        C24750yX.A0G(c41681s6, 1);
        C24750yX.A0G(abstractC90674Kz, 2);
        this.A0E = c41681s6;
        this.A0J = abstractC90674Kz;
        this.A04 = fbUserSession;
        this.A0H = enumC35341fo;
        Context context = c41681s6.A0C;
        C24750yX.A0C(context);
        this.A03 = context;
        this.A08 = C273518x.A00(67225);
        this.A09 = C273518x.A00(67226);
        this.A0B = C273518x.A00(67227);
        this.A0A = C273518x.A00(163937);
        this.A05 = C273518x.A00(99854);
        this.A06 = C273318u.A00(67731);
        this.A0C = C273318u.A00(82949);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 69566);
        this.A01 = EnumC28201Db.A02;
        this.A0F = new C57162hE();
        this.A0D = C273518x.A00(16426);
        this.A0I = AnonymousClass016.A01(new C61812rB(this, 0));
        this.A0G = (C35401fu) abstractC90674Kz.A00(69568);
    }

    public static final int A00(InboxSubtabsItemViewBinderImplementation inboxSubtabsItemViewBinderImplementation, EnumC28201Db enumC28201Db) {
        int iIndexOf = ((C120585mG) C273418w.A0D(inboxSubtabsItemViewBinderImplementation.A07)).A00(inboxSubtabsItemViewBinderImplementation.A0H).indexOf(enumC28201Db);
        if (iIndexOf == -1) {
            return 0;
        }
        return iIndexOf;
    }

    public static final void A01(FbUserSession fbUserSession, C35401fu c35401fu, InboxSubtabsItemViewBinderImplementation inboxSubtabsItemViewBinderImplementation, EnumC28201Db enumC28201Db) {
        EnumC81693qi enumC81693qi;
        C0M4 c0m4 = inboxSubtabsItemViewBinderImplementation.A0B.A00;
        ((AbstractC63092tJ) c0m4.get()).A0O("thread_type_filter_changed");
        C2RU c2ru = (C2RU) c0m4.get();
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(enumC28201Db, 1);
        EnumC28201Db enumC28201Db2 = EnumC28201Db.A07;
        if (enumC28201Db == enumC28201Db2 || enumC28201Db == EnumC28201Db.A0A || enumC28201Db == EnumC28201Db.A02) {
            c2ru.A09(283647363);
            c2ru.A0D(AbstractC63092tJ.A04(c2ru).currentMonotonicTimestamp());
            c2ru.A0V("filter", enumC28201Db.toString());
            if (enumC28201Db == EnumC28201Db.A02) {
                c2ru.A0a(true, "thread_list_rendered");
            } else if (enumC28201Db == EnumC28201Db.A0A) {
                c2ru.A0Q("thread_list", 1, System.currentTimeMillis() - SystemClock.elapsedRealtime());
            } else if (enumC28201Db == enumC28201Db2) {
                c2ru.A0Q("thread_list", EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1, 0L);
                boolean zA1Z = C18P.A1Z(((C40121p0) C273418w.A0D(c2ru.A04)).A01);
                c2ru.A0X("selective_sync_remediation_enabled", zA1Z);
                if (zA1Z) {
                    c2ru.A0a(false, AbstractC93724aA.A00(101));
                }
                if (C18N.A1X(C273418w.A09(c2ru.A02), 36320257796030607L)) {
                    c2ru.A0Q("chats_you_should_join_list", 122, System.currentTimeMillis() - SystemClock.elapsedRealtime());
                }
            }
            c2ru.A00 = enumC28201Db;
            c2ru.A01 = false;
        }
        if (enumC28201Db == enumC28201Db2) {
            C0M4 c0m42 = inboxSubtabsItemViewBinderImplementation.A0A.A00;
            ((MobileConfigUnsafeContext) C1CO.A09(c0m42)).Bfl(36320257797341334L);
            ((MobileConfigUnsafeContext) C1CO.A09(c0m42)).Bfl(36320257797734554L);
        }
        AnonymousClass489 anonymousClass489 = c35401fu.A00;
        if (anonymousClass489 == null) {
            throw AnonymousClass001.A0P("setCallback() was not called.");
        }
        anonymousClass489.AEW(enumC28201Db);
        C2RD c2rd = (C2RD) C273418w.A0D(inboxSubtabsItemViewBinderImplementation.A08);
        C273418w.A0G(c2rd.A01);
        if (!C35701gQ.A00(fbUserSession, enumC28201Db)) {
            C2RD.A05(fbUserSession, c2rd, enumC28201Db, null, 1);
            return;
        }
        C2KS c2ks = C2KS.A0J;
        int iOrdinal = enumC28201Db.ordinal();
        if (iOrdinal != 0) {
            switch (iOrdinal) {
                case 8:
                    enumC81693qi = EnumC81693qi.A0t;
                    break;
                case 17:
                    enumC81693qi = EnumC81693qi.A0o;
                    break;
                case 18:
                    enumC81693qi = EnumC81693qi.A0r;
                    break;
                case 19:
                    enumC81693qi = EnumC81693qi.A0q;
                    break;
                case 20:
                    enumC81693qi = EnumC81693qi.A0s;
                    break;
                case 21:
                    enumC81693qi = EnumC81693qi.A0p;
                    break;
                default:
                    enumC81693qi = null;
                    break;
            }
        } else {
            enumC81693qi = EnumC81693qi.A0n;
        }
        C2RD.A03(null, enumC81693qi, c2ks, enumC28201Db, null, Long.valueOf(C2RD.A00(enumC28201Db)), null);
    }

    public static final void A02(InboxSubtabsItemViewBinderImplementation inboxSubtabsItemViewBinderImplementation, EnumC28201Db enumC28201Db) {
        String str;
        int iA00 = A00(inboxSubtabsItemViewBinderImplementation, enumC28201Db);
        C25498Bxa.A06(inboxSubtabsItemViewBinderImplementation.A0E, inboxSubtabsItemViewBinderImplementation.A0F, iA00);
        C120595mH c120595mH = inboxSubtabsItemViewBinderImplementation.A00;
        if (c120595mH == null) {
            str = "segmentedController";
        } else {
            c120595mH.A00(iA00);
            E8T e8t = inboxSubtabsItemViewBinderImplementation.A02;
            if (e8t != null) {
                e8t.CZ9(iA00);
                return;
            }
            str = "tabSelectedListener";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C120615mJ A03(InterfaceC877646s interfaceC877646s, MigColorScheme migColorScheme) {
        boolean z;
        C02M.A05("InboxSubtabsItemViewBinderImplementation.createComponent", -1044390120);
        try {
            C57292hS c57292hS = (C57292hS) interfaceC877646s;
            EnumC28201Db enumC28201Db = c57292hS.A00;
            this.A01 = enumC28201Db;
            FbUserSession fbUserSession = this.A04;
            final InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
            if (C18N.A1X(interfaceC90164IoA08, 36322070270855716L)) {
                ((AuthLockChatState) C273418w.A0D(this.A05)).A02.set(enumC28201Db == EnumC28201Db.A0D ? C24Z.A02 : C24Z.A04);
            }
            A00(this, enumC28201Db);
            this.A00 = new C120595mH();
            this.A02 = new E8T() { // from class: X.5mI
                @Override // p000X.E8T
                public final void CZ9(int i) {
                    EnumC28201Db enumC28201Db2;
                    InboxSubtabsItemViewBinderImplementation inboxSubtabsItemViewBinderImplementation = this.A00;
                    try {
                        enumC28201Db2 = (EnumC28201Db) ((C120585mG) C273418w.A0D(inboxSubtabsItemViewBinderImplementation.A07)).A00(inboxSubtabsItemViewBinderImplementation.A0H).get(i);
                    } catch (IndexOutOfBoundsException unused) {
                        enumC28201Db2 = EnumC28201Db.A02;
                    }
                    C30591Op c30591Op = (C30591Op) C273418w.A0D(inboxSubtabsItemViewBinderImplementation.A09);
                    FbUserSession fbUserSession2 = inboxSubtabsItemViewBinderImplementation.A04;
                    C24750yX.A0G(enumC28201Db2, 1);
                    C0M4 c0m4 = c30591Op.A01.A00;
                    C18N.A0W(c0m4).markerStart(283652050);
                    MarkerEditor markerEditorWithMarker = C18N.A0W(c0m4).withMarker(283652050);
                    C0M4 c0m42 = c30591Op.A00.A00;
                    markerEditorWithMarker.annotate(C18M.A00(752), ((C35701gQ) c0m42.get()).A02(fbUserSession2));
                    markerEditorWithMarker.annotate(C18M.A00(751), enumC28201Db2.name());
                    markerEditorWithMarker.annotate(C18M.A00(840), ((C35701gQ) c0m42.get()).A04(fbUserSession2));
                    markerEditorWithMarker.markerEditingCompleted();
                    if (C18N.A1X(interfaceC90164IoA08, 36322070270855716L)) {
                        if (enumC28201Db2 == EnumC28201Db.A0D) {
                            C35401fu c35401fu = inboxSubtabsItemViewBinderImplementation.A0G;
                            EnumC28201Db enumC28201Db3 = inboxSubtabsItemViewBinderImplementation.A01;
                            C02M.A05("InboxSubtabsItemViewBinderImplementation.handleLockedChat", -729515451);
                            try {
                                C0M4 c0m43 = inboxSubtabsItemViewBinderImplementation.A0C.A00;
                                c0m43.get();
                                if (C140996id.A02(fbUserSession2)) {
                                    c0m43.get();
                                    C140996id.A00(inboxSubtabsItemViewBinderImplementation.A03, new C22368AkU(34, fbUserSession2, enumC28201Db2, inboxSubtabsItemViewBinderImplementation, c35401fu), new C29691Dwk(6, inboxSubtabsItemViewBinderImplementation, enumC28201Db3));
                                    C02M.A00(-1319710347);
                                    return;
                                }
                                C02M.A00(-1094341177);
                            } catch (Throwable th) {
                                C02M.A00(-1090205117);
                                throw th;
                            }
                        } else {
                            ((AuthLockChatState) C273418w.A0D(inboxSubtabsItemViewBinderImplementation.A05)).A00.set(false);
                        }
                        inboxSubtabsItemViewBinderImplementation.A01 = enumC28201Db2;
                    }
                    InboxSubtabsItemViewBinderImplementation.A01(fbUserSession2, inboxSubtabsItemViewBinderImplementation.A0G, inboxSubtabsItemViewBinderImplementation, enumC28201Db2);
                }
            };
            boolean zA1S = AnonymousClass001.A1S(c57292hS.A01.A00(C2QT.A01));
            int iA00 = A00(this, enumC28201Db);
            C57162hE c57162hE = this.A0F;
            E8T e8t = this.A02;
            if (e8t == null) {
                C24750yX.A0O("tabSelectedListener");
            } else {
                C35401fu c35401fu = this.A0G;
                C120595mH c120595mH = this.A00;
                if (c120595mH != null) {
                    C0M4 c0m4 = this.A0A.A00;
                    boolean zA1X = C18N.A1X(C1CO.A04(c0m4), 72343230838023938L);
                    boolean zA1X2 = C18N.A1X(C1CO.A04(c0m4), 72343230837958401L);
                    EnumC35341fo enumC35341fo = this.A0H;
                    C35331fn c35331fn = (C35331fn) AbstractC29061Hl.A06(fbUserSession, 69567);
                    AbstractC272018e.A05(69569);
                    if (!C18N.A1X(C1CO.A08(), 36326395302992967L)) {
                        z = c35331fn.A01;
                    }
                    C18O.A1O(c57162hE, 4, c35401fu);
                    C120615mJ c120615mJ = new C120615mJ();
                    c120615mJ.A01 = fbUserSession;
                    c120615mJ.A00 = iA00;
                    c120615mJ.A07 = migColorScheme;
                    c120615mJ.A02 = c57162hE;
                    c120615mJ.A08 = e8t;
                    c120615mJ.A04 = c35401fu;
                    c120615mJ.A03 = c120595mH;
                    c120615mJ.A09 = zA1S;
                    c120615mJ.A0A = zA1X;
                    c120615mJ.A0B = zA1X2;
                    c120615mJ.A06 = enumC35341fo;
                    c120615mJ.A0C = z;
                    c120615mJ.A05 = c57292hS;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C02M.A00(-1481821917);
                    return c120615mJ;
                }
                C24750yX.A0O("segmentedController");
            }
            throw C0RU.createAndThrow();
        } catch (Throwable th) {
            C02M.A00(-1036752791);
            throw th;
        }
    }
}

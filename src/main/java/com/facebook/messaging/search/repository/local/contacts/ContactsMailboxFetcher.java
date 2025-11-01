package com.facebook.messaging.search.repository.local.contacts;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC43061un;
import p000X.AbstractC62092re;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C03R;
import p000X.C0AV;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C1070651d;
import p000X.C1070751e;
import p000X.C118565i9;
import p000X.C122985qg;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CL;
import p000X.C1CO;
import p000X.C22556Anb;
import p000X.C273418w;
import p000X.C29006Dkw;
import p000X.C30269EFx;
import p000X.C41321rL;
import p000X.C42811uK;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC162467im;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes4.dex */
public final class ContactsMailboxFetcher implements InterfaceC162467im {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public static final Object A00(ContactsMailboxFetcher contactsMailboxFetcher, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        C118565i9 c118565i9 = (C118565i9) C273418w.A0D(contactsMailboxFetcher.A03);
        FbUserSession fbUserSession = contactsMailboxFetcher.A00;
        boolean zA00 = c118565i9.A00(fbUserSession);
        C273418w.A0G(contactsMailboxFetcher.A04);
        boolean zA1X = C18N.A1X(AbstractC93734aB.A0o(fbUserSession, 0), 72341444133133219L);
        C273418w.A0G(contactsMailboxFetcher.A04);
        int i = 0;
        int iA08 = C18N.A08(C1CO.A03(), 72622919110034634L);
        if (iA08 != 1) {
            i = -1000;
            if (iA08 != 2) {
                i = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            }
        }
        C273418w.A0D(contactsMailboxFetcher.A04);
        boolean zA1X2 = C18N.A1X(C1CO.A05(fbUserSession), 72343054744757714L);
        C273418w.A0G(contactsMailboxFetcher.A04);
        boolean zA1X3 = C18N.A1X(C1CO.A03(), 72343054745085399L);
        C1070651d c1070651d = (C1070651d) C273418w.A0D(contactsMailboxFetcher.A01);
        boolean zA06 = ((C41321rL) C273418w.A0D(contactsMailboxFetcher.A04)).A06();
        Long l = new Long(AbstractC93734aB.A09(C1CL.A02(fbUserSession).mUserId));
        C30269EFx c30269EFx = new C30269EFx(0, contactsMailboxFetcher, c42811uK, zA00);
        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c1070651d, 0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rA0P);
        int iA00 = AbstractC62092re.A00(c30269EFx, c1070751eA07, "loadSearchableContacts");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rA0P, new C122985qg(c1070751eA07, c1070651d, l, iA00, i, zA06, zA1X2, zA00, zA1X, z, zA1X3), false), iA00);
        return c42811uK.A0F();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(InterfaceC09350Kg interfaceC09350Kg) {
        C29006Dkw c29006Dkw;
        if (C29006Dkw.A02(49, interfaceC09350Kg)) {
            c29006Dkw = (C29006Dkw) interfaceC09350Kg;
            int i = c29006Dkw.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006Dkw.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006Dkw = new C29006Dkw(this, interfaceC09350Kg, 49);
            }
        }
        Object objA00 = c29006Dkw.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006Dkw.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            c29006Dkw.A00 = 1;
            objA00 = A00(this, c29006Dkw, true);
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        C03R c03r = (C03R) objA00;
        if (c03r != null) {
            return c03r.first;
        }
        return null;
    }

    @Override // p000X.InterfaceC162467im
    public void ATK(Function1 function1) {
        AbstractC42681u7.A02(null, null, new C22556Anb(function1, this, (InterfaceC09350Kg) null, 17), AbstractC43061un.A02(AbstractC43031uk.A02(C0RG.A00)), 3);
    }
}

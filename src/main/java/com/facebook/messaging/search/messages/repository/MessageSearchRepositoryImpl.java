package com.facebook.messaging.search.messages.repository;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC34228GDo;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0PP;
import p000X.C0RU;
import p000X.C0WC;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C29007Dkx;
import p000X.C41331rM;
import p000X.GnA;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC36409HRj;
import p000X.InterfaceC43091uq;

/* loaded from: classes7.dex */
public final class MessageSearchRepositoryImpl extends AbstractC34228GDo {
    public FbUserSession A00;
    public ThreadSummary A01;
    public C41331rM A02;
    public InterfaceC36409HRj A03;
    public InterfaceC36409HRj A04;
    public Integer A05;
    public String A06;

    /* JADX WARN: Removed duplicated region for block: B:65:0x0077  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(InterfaceC36409HRj interfaceC36409HRj, MessageSearchRepositoryImpl messageSearchRepositoryImpl, InterfaceC09350Kg interfaceC09350Kg) {
        C29007Dkx c29007Dkx;
        C0WC c0wc;
        InterfaceC36409HRj interfaceC36409HRj2;
        if (C29007Dkx.A03(39, interfaceC09350Kg)) {
            c29007Dkx = (C29007Dkx) interfaceC09350Kg;
            int i = c29007Dkx.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29007Dkx.A00 = i - Integer.MIN_VALUE;
            } else {
                c29007Dkx = new C29007Dkx(messageSearchRepositoryImpl, interfaceC09350Kg, 39);
            }
        }
        Object objClB = c29007Dkx.A03;
        C0AY c0ay = C0AY.A02;
        int i2 = c29007Dkx.A00;
        if (i2 == 0) {
            C0AX.A01(objClB);
            c0wc = messageSearchRepositoryImpl.A09;
            InterfaceC43091uq interfaceC43091uqAzu = interfaceC36409HRj.Azu();
            C29007Dkx.A00(messageSearchRepositoryImpl, c0wc, c29007Dkx, 1);
            objClB = interfaceC43091uqAzu.ClB(c29007Dkx);
            if (objClB == c0ay) {
                return c0ay;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            c0wc = (C0WC) c29007Dkx.A02;
            messageSearchRepositoryImpl = (MessageSearchRepositoryImpl) c29007Dkx.A01;
            C0AX.A01(objClB);
        }
        c0wc.D60(objClB);
        AbstractC22355AkG.A1W(messageSearchRepositoryImpl.A08, false);
        C0WC c0wc2 = messageSearchRepositoryImpl.A07;
        int iIntValue = messageSearchRepositoryImpl.A05.intValue();
        boolean zAr5 = true;
        if (iIntValue == 1) {
            interfaceC36409HRj2 = messageSearchRepositoryImpl.A03;
        } else {
            if (iIntValue != 0) {
                if (iIntValue != 2) {
                    throw C18N.A16();
                }
                interfaceC36409HRj2 = messageSearchRepositoryImpl.A04;
                if (interfaceC36409HRj2 != null) {
                }
                AbstractC22355AkG.A1W(c0wc2, zAr5);
                return C0Es.A00;
            }
            interfaceC36409HRj2 = messageSearchRepositoryImpl.A04;
            if (interfaceC36409HRj2 == null) {
                C24750yX.A0O("serverMessageSearchDatasource");
                throw C0RU.createAndThrow();
            }
        }
        zAr5 = interfaceC36409HRj2.Ar5();
        AbstractC22355AkG.A1W(c0wc2, zAr5);
        return C0Es.A00;
    }

    public static final Object A01(MessageSearchRepositoryImpl messageSearchRepositoryImpl, InterfaceC09350Kg interfaceC09350Kg) {
        boolean z;
        if (messageSearchRepositoryImpl.A04 != null) {
            z = true;
        } else {
            ThreadSummary threadSummary = messageSearchRepositoryImpl.A01;
            if (!threadSummary.A2M) {
                String strA0n = AbstractC93744aC.A0n(threadSummary.A0i);
                C0PP c0ppA15 = AbstractC22357AkI.A15(interfaceC09350Kg);
                C41331rM.A07(messageSearchRepositoryImpl.A00, new GnA(c0ppA15, messageSearchRepositoryImpl, 1), new Long(Long.parseLong(strA0n)));
                return c0ppA15.A00();
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }
}

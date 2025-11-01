package com.facebook.messaging.threadview.plugins.readstatus.decoration;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import p000X.AbstractC88894Cm;
import p000X.AbstractC90674Kz;
import p000X.C177558Vo;
import p000X.C181488gO;
import p000X.C18N;
import p000X.C196839Pc;
import p000X.C1CO;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C26D;
import p000X.C26T;
import p000X.C26u;
import p000X.C272118f;
import p000X.C41681s6;
import p000X.C8VZ;
import p000X.C9J5;
import p000X.C9OT;
import p000X.InterfaceC187048r6;

/* loaded from: classes5.dex */
public abstract class MessageReadStateDecoration {
    public static final C26T A00(FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C1GB c1gb, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO, boolean z) {
        C1GB c9ot;
        C24750yX.A0G(c1gb, 1);
        C24750yX.A0G(abstractC90674Kz, 2);
        C24750yX.A0G(c181488gO, 3);
        C24750yX.A0G(interfaceC187048r6, 4);
        C24750yX.A0G(fbUserSession, 6);
        C8VZ c8vz = (C8VZ) c181488gO.A04.A00(C8VZ.class);
        ImmutableList immutableListM410of = c8vz != null ? c8vz.A00 : ImmutableList.m410of();
        Message message = c181488gO.A03;
        if (ThreadKey.A0q(message.A0V)) {
            c9ot = new C177558Vo(fbUserSession, abstractC90674Kz, interfaceC187048r6, message, immutableListM410of);
        } else {
            C272118f.A01(67706);
            int iA08 = C18N.A08(C1CO.A08(), 36598640395424366L);
            if (iA08 > 0) {
                C24750yX.A0F(immutableListM410of);
                int size = immutableListM410of.size();
                if (size > iA08) {
                    size = iA08;
                }
                c9ot = new C9OT(fbUserSession, abstractC90674Kz, interfaceC187048r6, message, immutableListM410of, size, z);
            } else {
                C9J5 c9j5A05 = C196839Pc.A05(c41681s6);
                C196839Pc c196839Pc = c9j5A05.A01;
                c196839Pc.A00 = fbUserSession;
                BitSet bitSet = c9j5A05.A02;
                bitSet.set(0);
                c196839Pc.A01 = abstractC90674Kz;
                bitSet.set(4);
                c196839Pc.A03 = message;
                bitSet.set(1);
                c196839Pc.A04 = immutableListM410of;
                bitSet.set(2);
                c196839Pc.A02 = interfaceC187048r6;
                bitSet.set(5);
                c196839Pc.A05 = z;
                bitSet.set(3);
                AbstractC88894Cm.A05(bitSet, c9j5A05.A03, 6);
                c9j5A05.A0D();
                c9ot = c9j5A05.A01;
                C24750yX.A0F(c9ot);
            }
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A2P(c1gb);
        c26uA01.A2P(c9ot);
        return c26uA01.A00;
    }

    public static final boolean A01(FbUserSession fbUserSession, C181488gO c181488gO) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c181488gO, 1);
        if (c181488gO.A0U) {
            C272118f.A01(67706);
            C8VZ c8vz = (C8VZ) c181488gO.A04.A00(C8VZ.class);
            if (c8vz != null && !c8vz.A00.isEmpty()) {
                return true;
            }
        }
        return false;
    }
}

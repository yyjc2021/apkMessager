package com.facebook.messaging.search.repository.local.threads;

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
import p000X.C122965qe;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CL;
import p000X.C1CO;
import p000X.C22556Anb;
import p000X.C23000AvB;
import p000X.C273418w;
import p000X.C30269EFx;
import p000X.C42811uK;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC162477in;
import p000X.InterfaceExecutorC879147r;

/* loaded from: classes4.dex */
public final class ThreadsMailboxFetcher implements InterfaceC162477in {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;

    public static final Object A00(ThreadsMailboxFetcher threadsMailboxFetcher, InterfaceC09350Kg interfaceC09350Kg, boolean z) {
        String str = C42811uK.__redex_internal_original_name;
        C42811uK c42811uK = new C42811uK(1, C0AV.A02(interfaceC09350Kg));
        c42811uK.A0G();
        C118565i9 c118565i9 = (C118565i9) C273418w.A0D(threadsMailboxFetcher.A03);
        FbUserSession fbUserSession = threadsMailboxFetcher.A00;
        boolean zA00 = c118565i9.A00(fbUserSession);
        C273418w.A0D(threadsMailboxFetcher.A04);
        boolean zA1X = C18N.A1X(C1CO.A05(fbUserSession), 72343054744954325L);
        C273418w.A0G(threadsMailboxFetcher.A04);
        int i = 0;
        int iA08 = C18N.A08(AbstractC93734aB.A0o(fbUserSession, 0), 72622919110034634L);
        if (iA08 != 1) {
            i = -1000;
            if (iA08 != 2) {
                i = SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            }
        }
        C1070651d c1070651d = (C1070651d) C273418w.A0D(threadsMailboxFetcher.A01);
        Long l = new Long(AbstractC93734aB.A09(C1CL.A02(fbUserSession).mUserId));
        C30269EFx c30269EFx = new C30269EFx(1, threadsMailboxFetcher, c42811uK, zA00);
        InterfaceExecutorC879147r interfaceExecutorC879147rARm = c1070651d.mMailboxApiHandleMetaProvider.ARm(0);
        C1070751e c1070751eA07 = AbstractC62092re.A07(interfaceExecutorC879147rARm);
        int iA00 = AbstractC62092re.A00(c30269EFx, c1070751eA07, "loadSearchableThreads");
        C18N.A1U(C18P.A1V(c1070751eA07, interfaceExecutorC879147rARm, new C122965qe(c1070751eA07, c1070651d, l, iA00, i, zA00, z, zA1X), false), iA00);
        return c42811uK.A0F();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(InterfaceC09350Kg interfaceC09350Kg) {
        C23000AvB c23000AvB;
        if (C23000AvB.A01(0, interfaceC09350Kg)) {
            c23000AvB = (C23000AvB) interfaceC09350Kg;
            int i = c23000AvB.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c23000AvB.A00 = i - Integer.MIN_VALUE;
            } else {
                c23000AvB = new C23000AvB(this, interfaceC09350Kg, 0);
            }
        }
        Object objA00 = c23000AvB.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c23000AvB.A00;
        if (i2 == 0) {
            C0AX.A01(objA00);
            c23000AvB.A00 = 1;
            objA00 = A00(this, c23000AvB, true);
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

    @Override // p000X.InterfaceC162477in
    public void ATK(Function1 function1) {
        AbstractC42681u7.A02(null, null, new C22556Anb(function1, this, (InterfaceC09350Kg) null, 19), AbstractC43061un.A02(AbstractC43031uk.A02(C0RG.A00)), 3);
    }
}

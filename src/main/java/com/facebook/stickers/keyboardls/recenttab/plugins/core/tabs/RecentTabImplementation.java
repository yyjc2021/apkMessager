package com.facebook.stickers.keyboardls.recenttab.plugins.core.tabs;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC272018e;
import p000X.AbstractC36435HSq;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.C0M4;
import p000X.C139266fc;
import p000X.C143486nD;
import p000X.C18O;
import p000X.C1C7;
import p000X.C1E6;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C273418w;
import p000X.C2AA;
import p000X.C39059IfV;
import p000X.C42676KGu;
import p000X.C43844KmG;
import p000X.C4K3;
import p000X.C4MP;
import p000X.C58434TFg;
import p000X.C84783ws;
import p000X.I78;
import p000X.InterfaceC44608KzS;
import p000X.KJ7;
import p000X.KJX;
import p000X.TEn;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class RecentTabImplementation {
    public C0M4 A00;
    public C0M4 A01;
    public Capabilities A02;

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C58434TFg A00(Context context, FbUserSession fbUserSession, InterfaceC44608KzS interfaceC44608KzS, RecentTabImplementation recentTabImplementation) {
        boolean z;
        TEn tEn;
        ImmutableList immutableListM410of;
        Capabilities capabilities = recentTabImplementation.A02;
        if (capabilities != null) {
            z = capabilities.A00(149) ? false : true;
        }
        C143486nD c143486nD = (C143486nD) C1C7.A04(fbUserSession, 115602);
        synchronized (c143486nD) {
            C1E6.A0E(KJX.A01(c143486nD, 26), C2AA.A02(new KJ7((Function1) C43844KmG.A00, 12), AbstractC93744aC.A0T(c143486nD.A02, C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(I78.class, null, "FetchViolatingGeneratedStickers", null, "fbandroid", null, 1540982834, 0, 1493138625L, 1493138625L, false, true))), (C4K3) C273418w.A0D(c143486nD.A03)), c143486nD.A04);
        }
        ImmutableList immutableListA06 = ((C139266fc) C1C7.A04(fbUserSession, 66663)).A06(z, true);
        if (immutableListA06 == null || immutableListA06.isEmpty()) {
            tEn = new TEn();
            immutableListM410of = ImmutableList.m410of();
        } else {
            C4MP c4mpA0t = AbstractC36435HSq.A0t(recentTabImplementation.A00);
            String string = context.getString(2132031468);
            AbstractC272018e.A0F(c4mpA0t);
            try {
                C39059IfV c39059IfV = new C39059IfV();
                c39059IfV.A03 = C271818c.A00(68452);
                c39059IfV.A04 = C271918d.A00(69471);
                c39059IfV.A07 = new C42676KGu(c39059IfV);
                c39059IfV.A02 = fbUserSession;
                c39059IfV.A08 = string;
                c39059IfV.A06 = interfaceC44608KzS;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                tEn = new TEn();
                immutableListM410of = ImmutableList.m411of((Object) c39059IfV);
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
        tEn.A00(immutableListM410of);
        tEn.A00 = 3;
        return new C58434TFg(tEn);
    }
}

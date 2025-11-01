package com.facebook.zero.sdk.fb4a;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.google.common.collect.ImmutableSet;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import p000X.AbstractC272018e;
import p000X.AbstractC41861sQ;
import p000X.AbstractC57702Stc;
import p000X.C0M4;
import p000X.C18N;
import p000X.C18O;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C1O0;
import p000X.C1O3;
import p000X.C1O4;
import p000X.C24750yX;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C30421Nt;
import p000X.C30441Nv;
import p000X.C30451Nw;
import p000X.C30461Ny;
import p000X.C30471Nz;
import p000X.C41771sF;
import p000X.C4BJ;
import p000X.C57704Ste;
import p000X.C58412TDu;
import p000X.C59286Tla;
import p000X.C59287Tlb;
import p000X.C59344Tmg;
import p000X.C59351Tmn;
import p000X.C61612qq;
import p000X.InterfaceC78003jp;
import p000X.InterfaceC90234Iy;
import p000X.SO0;
import p000X.SO1;
import p000X.TCA;
import p000X.TD6;
import p000X.TL3;
import p000X.TLF;
import p000X.TLR;
import p000X.TM3;

/* loaded from: classes2.dex */
public final class ZeroSDKServiceProvider {
    public InterfaceC78003jp A00;
    public boolean A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final C0M4 A06;
    public final C30421Nt A07;
    public final Queue A08;
    public final C0M4 A09;
    public final C0M4 A0A;

    public ZeroSDKServiceProvider() {
        C30421Nt c30421Nt = new C30421Nt();
        this.A07 = c30421Nt;
        C271818c c271818c = new C271818c(16583);
        this.A09 = c271818c;
        C271818c c271818c2 = new C271818c(68604);
        this.A06 = c271818c2;
        this.A05 = new C271918d(FbInjector.A00(), 16826);
        this.A0A = new C271818c(16702);
        this.A02 = new C271818c(132737);
        this.A04 = new C271818c(49266);
        this.A03 = new C271818c(49240);
        this.A01 = false;
        this.A08 = new ArrayDeque();
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        c271818c2.get();
        if (C30451Nw.A00(fbUserSessionA06)) {
            return;
        }
        c271818c2.get();
        C24750yX.A0G(fbUserSessionA06, 0);
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36317255612510396L);
        C30461Ny c30461Ny = (C30461Ny) c271818c.get();
        if (!zAc4) {
            this.A00 = c30461Ny.A00(fbUserSessionA06, c30421Nt);
            return;
        }
        C30441Nv c30441Nv = new C30441Nv();
        TD6 td6 = null;
        TLR tlr = null;
        TL3 tl3 = null;
        C1O0 c1o0 = new C1O0();
        boolean z = false;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        boolean zA1X = false;
        InterfaceC78003jp interfaceC78003jpA00 = null;
        C59286Tla c59286Tla = null;
        C0M4 c0m4 = c30461Ny.A09;
        c0m4.get();
        boolean zAc42 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36312844681156531L);
        c30461Ny.A00 = zAc42;
        if (zAc42) {
            td6 = new TD6(null, null, false, false);
            z2 = true;
        }
        c0m4.get();
        boolean zAc43 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342155974153935049L);
        c30461Ny.A01 = zAc43;
        if (zAc43) {
            tl3 = new TL3();
            z4 = true;
        }
        c0m4.get();
        boolean zA01 = C30451Nw.A01(fbUserSessionA06);
        c30461Ny.A02 = zA01;
        if (zA01) {
            C30471Nz c30471NzA06 = ((C61612qq) c30461Ny.A05.get()).A06(((C4BJ) c30461Ny.A03.get()).BLl());
            c59286Tla = new C59286Tla();
            c1o0 = C59344Tmg.A00((TCA) c30461Ny.A04.get(), (C57704Ste) c30461Ny.A06.get(), c30471NzA06, new C1O3());
            z3 = true;
            zA1X = C18N.A1X(C1CO.A09(c0m4), 36313609185402338L);
        }
        if (((C4BJ) ((C1O4) c30461Ny.A07.get()).A00.get()).BYw()) {
            c0m4.get();
            if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342156360700992606L)) {
                tlr = new TLR();
                z = true;
            }
            interfaceC78003jpA00 = AbstractC57702Stc.A00(null, c30421Nt, new C59287Tlb(null, null, null, c59286Tla), new C58412TDu(td6, new TLF(), tlr, tl3, c1o0, z, z2, z3, z4, zA1X), (TM3) c30461Ny.A08.get(), c30441Nv);
            this.A00 = interfaceC78003jpA00;
            this.A01 = true;
        }
        c0m4.get();
        if (c30461Ny.A02 || c30461Ny.A00 || c30461Ny.A01) {
            interfaceC78003jpA00 = AbstractC57702Stc.A00(null, c30421Nt, new C59287Tlb(null, null, null, c59286Tla), new C58412TDu(td6, new TLF(), tlr, tl3, c1o0, z, z2, z3, z4, zA1X), (TM3) c30461Ny.A08.get(), c30441Nv);
        }
        this.A00 = interfaceC78003jpA00;
        this.A01 = true;
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r3v0 com.facebook.zero.sdk.fb4a.ZeroSDKServiceProvider) */
    public static synchronized void A00(FbUserSession fbUserSession, ZeroSDKServiceProvider zeroSDKServiceProvider) {
        synchronized (zeroSDKServiceProvider) {
            InterfaceC78003jp interfaceC78003jp = zeroSDKServiceProvider.A00;
            if (interfaceC78003jp != null) {
                interfaceC78003jp.AGf();
            }
            zeroSDKServiceProvider.A00 = ((C30461Ny) zeroSDKServiceProvider.A09.get()).A00(fbUserSession, zeroSDKServiceProvider.A07);
            zeroSDKServiceProvider.A01 = false;
        }
    }

    public static void A01(FbUserSession fbUserSession, ZeroSDKServiceProvider zeroSDKServiceProvider, boolean z) {
        InterfaceC78003jp interfaceC78003jp;
        synchronized (zeroSDKServiceProvider) {
            interfaceC78003jp = zeroSDKServiceProvider.A00;
        }
        if (interfaceC78003jp != null) {
            zeroSDKServiceProvider.A06.get();
            if (C30451Nw.A01(fbUserSession) && ((C58412TDu) interfaceC78003jp.getState()).A0A) {
                return;
            }
            C0M4 c0m4 = zeroSDKServiceProvider.A0A;
            ImmutableSet immutableSetA0F = ((C41771sF) c0m4.get()).A0F();
            C24750yX.A0G(immutableSetA0F, 0);
            C59351Tmn c59351Tmn = new C59351Tmn();
            Iterator<E> it = immutableSetA0F.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                c59351Tmn.A01(it.next());
            }
            C30441Nv c30441NvA02 = AbstractC41861sQ.A02(((C41771sF) c0m4.get()).A0E(fbUserSession));
            C30441Nv c30441NvA022 = AbstractC41861sQ.A02(((C41771sF) c0m4.get()).A0E(fbUserSession));
            interfaceC78003jp.AOu(z ? new SO0(c30441NvA02, c30441NvA022, c59351Tmn) : new SO1(c30441NvA02, c30441NvA022, c59351Tmn));
        }
    }

    public void A02() {
        boolean z;
        if (this.A01) {
            FbUserSession fbUserSessionA02 = C18O.A0C().A02();
            synchronized (this) {
                if (this.A01) {
                    A00(fbUserSessionA02, this);
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                A01(fbUserSessionA02, this, false);
                if (this.A00 != null) {
                    Iterator it = this.A08.iterator();
                    while (it.hasNext()) {
                        this.A00.AOu(it.next());
                    }
                }
            }
            this.A08.clear();
        }
    }
}

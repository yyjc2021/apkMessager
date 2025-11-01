package com.meta.wearable.acdc.sdk.device.common;

import com.facebook.wearable.datax.Connection;
import com.meta.common.monad.railway.Result;
import com.meta.wearable.acdc.sdk.auth.ConstellationAuthentication;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC10760Rg;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36441HSw;
import p000X.AbstractC40531JHy;
import p000X.AbstractC42006Jte;
import p000X.AbstractC42362K4q;
import p000X.AbstractC42681u7;
import p000X.AnonymousClass001;
import p000X.BT8;
import p000X.BTI;
import p000X.C08Q;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0RG;
import p000X.C0WC;
import p000X.C0WF;
import p000X.C18P;
import p000X.C1GT;
import p000X.C29049DmB;
import p000X.C39705ItX;
import p000X.C40530JHx;
import p000X.C41798Jnl;
import p000X.C41877Jqx;
import p000X.C43303Kcl;
import p000X.C43346Kdu;
import p000X.C43768Kkq;
import p000X.C43977KoU;
import p000X.C48M;
import p000X.C4D0;
import p000X.C51173OlY;
import p000X.C53999QlK;
import p000X.C54038Qmm;
import p000X.EnumC39827IvY;
import p000X.IFF;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC12090Wz;
import p000X.InterfaceC44399Kw2;
import p000X.InterfaceC44400Kw3;
import p000X.InterfaceC44499Kxg;
import p000X.InterfaceC44567Kyn;
import p000X.InterfaceC880948m;
import p000X.JY5;
import p000X.Q92;
import p000X.Q98;

/* loaded from: classes8.dex */
public final class LinkConnectionJob implements InterfaceC44399Kw2 {
    public static final long A0P = TimeUnit.SECONDS.toMillis(10);
    public C54038Qmm A00;
    public ConstellationAuthentication A01;
    public Function1 A02;
    public final int A03;
    public final IFF A04;
    public final C53999QlK A05;
    public final C53999QlK A06;
    public final Connection A07;
    public final C41877Jqx A08;
    public final InterfaceC44499Kxg A09;
    public final EnumC39827IvY A0A;
    public final JY5 A0B;
    public final InterfaceC44400Kw3 A0C;
    public final C41798Jnl A0D;
    public final String A0E;
    public final AtomicReference A0F;
    public final AtomicReference A0G;
    public final Function1 A0H;
    public final Function1 A0I;
    public final C08Q A0J;
    public final C0WC A0K;
    public final C48M A0L;
    public final C40530JHx A0M;
    public final AtomicBoolean A0N;
    public final InterfaceC880948m A0O;

    public LinkConnectionJob(IFF iff, C53999QlK c53999QlK, C41877Jqx c41877Jqx, InterfaceC44499Kxg interfaceC44499Kxg, EnumC39827IvY enumC39827IvY, C40530JHx c40530JHx, JY5 jy5, InterfaceC44400Kw3 interfaceC44400Kw3, C41798Jnl c41798Jnl, String str, AtomicReference atomicReference, AtomicReference atomicReference2, Function1 function1, Function1 function12, C08Q c08q, C4D0 c4d0, C0WC c0wc, InterfaceC12090Wz interfaceC12090Wz, C0WF c0wf, C48M c48m, int i) {
        C18P.A1I(str, iff);
        this.A04 = iff;
        this.A0A = enumC39827IvY;
        this.A03 = i;
        this.A0D = c41798Jnl;
        this.A0M = c40530JHx;
        this.A09 = interfaceC44499Kxg;
        this.A0L = c48m;
        this.A0G = atomicReference;
        this.A05 = c53999QlK;
        this.A0F = atomicReference2;
        this.A0K = c0wc;
        this.A0H = function1;
        this.A0C = interfaceC44400Kw3;
        this.A0I = function12;
        this.A0J = c08q;
        this.A0B = jy5;
        this.A08 = c41877Jqx;
        String strA0Z = AnonymousClass001.A0Z(enumC39827IvY, ": ", AnonymousClass001.A0n(str));
        this.A0E = strA0Z;
        this.A0N = AbstractC36435HSq.A1K(false);
        C53999QlK c53999QlK2 = new C53999QlK(Q98.A00(), AbstractC10760Rg.A0Z(strA0Z, ": Pipeline"), 0, 14);
        this.A06 = c53999QlK2;
        Q92 q92 = Connection.Companion;
        Connection connection = new Connection(new C43346Kdu(c53999QlK2, 20));
        c53999QlK2.A04 = new C51173OlY(this, 10);
        c53999QlK2.A02 = AbstractC36435HSq.A1L(this, 80);
        c53999QlK2.A03 = AbstractC36435HSq.A1L(this, 81);
        this.A07 = connection;
        this.A02 = C43977KoU.A00;
        this.A0O = AbstractC42681u7.A02(null, null, new C29049DmB(interfaceC12090Wz, (InterfaceC09350Kg) null, this, c0wf, 44), c4d0, 3);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object A00(LinkConnectionJob linkConnectionJob, InterfaceC44567Kyn interfaceC44567Kyn, UUID uuid, InterfaceC09350Kg interfaceC09350Kg) {
        C43303Kcl c43303Kcl;
        Object obj;
        if (C43303Kcl.A00(0, interfaceC09350Kg)) {
            c43303Kcl = (C43303Kcl) interfaceC09350Kg;
            int i = c43303Kcl.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c43303Kcl.A00 = i - Integer.MIN_VALUE;
            } else {
                c43303Kcl = new C43303Kcl(linkConnectionJob, interfaceC09350Kg, 0);
            }
        }
        Object objAHi = c43303Kcl.A02;
        Object obj2 = C0AY.A02;
        int i2 = c43303Kcl.A00;
        if (i2 == 0) {
            C0AX.A01(objAHi);
            C39705ItX c39705ItX = C39705ItX.A00;
            String str = linkConnectionJob.A0E;
            StringBuilder sbA0w = AbstractC36438HSt.A0w();
            sbA0w.append(uuid);
            AbstractC42362K4q.A05(c39705ItX, "] Connecting to socket...", str, sbA0w);
            c43303Kcl.A01 = interfaceC44567Kyn;
            c43303Kcl.A00 = 1;
            objAHi = interfaceC44567Kyn.AHi(c43303Kcl);
            obj = interfaceC44567Kyn;
            if (objAHi == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw AnonymousClass001.A0N();
            }
            Object obj3 = c43303Kcl.A01;
            C0AX.A01(objAHi);
            obj = obj3;
        }
        return ((Result) objAHi).A04(new C43768Kkq(obj, 47), new C43768Kkq(obj, 48));
    }

    public static final void A01(BT8 bt8, LinkConnectionJob linkConnectionJob) {
        C53999QlK c53999QlK = linkConnectionJob.A06;
        c53999QlK.A03();
        c53999QlK.A04();
        linkConnectionJob.A07.reset();
        C54038Qmm c54038Qmm = linkConnectionJob.A00;
        if (c54038Qmm != null) {
            c54038Qmm.A05();
        }
        linkConnectionJob.A00 = null;
        ConstellationAuthentication constellationAuthentication = linkConnectionJob.A01;
        if (constellationAuthentication != null) {
            constellationAuthentication.detach();
        }
        linkConnectionJob.A01 = null;
        linkConnectionJob.A02.invoke(((BTI) linkConnectionJob.A0H.invoke(new BTI(bt8, EnumC39827IvY.A03))).A00);
        linkConnectionJob.A0B.A01(bt8, linkConnectionJob.A0A, C0RG.A00);
        C0WC c0wc = linkConnectionJob.A0K;
        AbstractC36441HSw.A0o(c0wc);
        AbstractC40531JHy.A00(linkConnectionJob.A0L);
        c0wc.D60(null);
    }

    public static final void A02(BT8 bt8, LinkConnectionJob linkConnectionJob, InterfaceC44567Kyn interfaceC44567Kyn, InterfaceC09350Kg interfaceC09350Kg) {
        C1GT.A00(linkConnectionJob.A0G, linkConnectionJob.A0A, EnumC39827IvY.A03);
        C53999QlK c53999QlK = linkConnectionJob.A06;
        c53999QlK.A0D.compareAndSet(true, false);
        c53999QlK.A0E.compareAndSet(true, false);
        interfaceC44567Kyn.close();
        interfaceC09350Kg.resumeWith(AbstractC42006Jte.A01(bt8));
    }

    @Override // p000X.InterfaceC44399Kw2
    public boolean AP5() {
        boolean zCompareAndSet = this.A0N.compareAndSet(false, true);
        if (zCompareAndSet) {
            this.A0O.ADv(null);
        }
        return zCompareAndSet;
    }
}

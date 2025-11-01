package com.facebook.messaging.contactstab.plugins.loader.montage;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.TimeUnit;
import p000X.AnonymousClass643;
import p000X.AnonymousClass644;
import p000X.AnonymousClass647;
import p000X.AnonymousClass648;
import p000X.C0RU;
import p000X.C24750yX;
import p000X.C27306CsM;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C30219EDq;
import p000X.C33746Fuv;
import p000X.EDU;
import p000X.EDV;
import p000X.EDW;
import p000X.EnumC476227t;
import p000X.GL5;
import p000X.HP2;
import p000X.InterfaceC36283HMj;

/* loaded from: classes7.dex */
public final class ContactsTabMontageLoader {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public EDU A06;
    public EDW A07;
    public C33746Fuv A08;
    public AnonymousClass644 A09;
    public C30219EDq A0A;
    public boolean A0B;
    public HP2 A0C;

    private final HP2 A00() {
        if (this.A0C == null) {
            synchronized (this) {
                this.A0C = (HP2) C273318u.A05(this.A00, 98306);
            }
        }
        HP2 hp2 = this.A0C;
        if (hp2 != null) {
            return hp2;
        }
        C24750yX.A0O("montageListFetcher");
        throw C0RU.createAndThrow();
    }

    public final void A01() {
        HP2 hp2A00 = A00();
        EnumC476227t enumC476227t = EnumC476227t.A03;
        hp2A00.DC7(this.A01, this.A0A, enumC476227t);
    }

    public final void A02() {
        ((AnonymousClass647) C273418w.A0D(this.A02)).A03(this.A0B);
        ((AnonymousClass643) C273418w.A0D(this.A04)).A07(this.A0B);
        C27306CsM c27306CsM = (C27306CsM) C273418w.A0D(this.A03);
        if (C27306CsM.A00(c27306CsM).isMarkerOn(5513647)) {
            c27306CsM.A04.set(false);
            C27306CsM.A00(c27306CsM).markerPoint(5513647, "montage_fetch_start", C273418w.A01(c27306CsM.A02) - c27306CsM.A00, TimeUnit.MILLISECONDS);
        }
        HP2 hp2A00 = A00();
        EnumC476227t enumC476227t = EnumC476227t.A03;
        this.A09 = hp2A00.DC7(this.A01, this.A0A, enumC476227t);
        EDV edv = new EDV(this.A06);
        AnonymousClass644 anonymousClass644 = this.A09;
        String str = "currentMontageData";
        if (anonymousClass644 != null) {
            edv.A07 = anonymousClass644;
            this.A06 = EDU.A00(edv, "montageListResult");
            ((AnonymousClass648) C273418w.A0D(this.A05)).A01 = true;
            C33746Fuv c33746Fuv = this.A08;
            AnonymousClass644 anonymousClass6442 = this.A09;
            if (anonymousClass6442 != null) {
                EDW edw = this.A07;
                if (edw != null) {
                    EDV edv2 = c33746Fuv.A00.A04;
                    edv2.A07 = anonymousClass6442;
                    EDV.A00(edv2, "montageListResult");
                    edv2.A03 = edw;
                    EDV.A00(edv2, "montageLoaderState");
                }
                GL5 gl5 = c33746Fuv.A00;
                InterfaceC36283HMj interfaceC36283HMj = gl5.A00;
                if (interfaceC36283HMj != null) {
                    interfaceC36283HMj.CQY(new EDU(gl5.A04));
                    ((AnonymousClass647) C273418w.A0D(this.A02)).A01();
                    this.A0B = false;
                    return;
                }
                str = "callback";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final void A03() {
        String str;
        ((AnonymousClass647) C273418w.A0D(this.A02)).A02("left_surface");
        ((AnonymousClass643) C273418w.A0D(this.A04)).A03();
        ((AnonymousClass648) C273418w.A0D(this.A05)).A01 = false;
        C33746Fuv c33746Fuv = this.A08;
        AnonymousClass644 anonymousClass644 = this.A09;
        if (anonymousClass644 == null) {
            str = "currentMontageData";
        } else {
            EDW edw = this.A07;
            if (edw != null) {
                EDV edv = c33746Fuv.A00.A04;
                edv.A07 = anonymousClass644;
                EDV.A00(edv, "montageListResult");
                edv.A03 = edw;
                EDV.A00(edv, "montageLoaderState");
            }
            GL5 gl5 = c33746Fuv.A00;
            InterfaceC36283HMj interfaceC36283HMj = gl5.A00;
            if (interfaceC36283HMj != null) {
                interfaceC36283HMj.CQY(new EDU(gl5.A04));
                C27306CsM c27306CsM = (C27306CsM) C273418w.A0D(this.A03);
                if (C27306CsM.A00(c27306CsM).isMarkerOn(5513647)) {
                    C27306CsM.A00(c27306CsM).markerEnd(5513647, (short) 4);
                    return;
                }
                return;
            }
            str = "callback";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}

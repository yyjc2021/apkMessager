package com.meta.analytics.dsp.correlation.p126fb.impl;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;
import p000X.C1DO;
import p000X.C1PG;
import p000X.C1PL;
import p000X.C1PM;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C48442Bl;
import p000X.C4LJ;
import p000X.C62302s0;
import p000X.InterfaceC883149n;
import p000X.InterfaceC89954Hn;
import p000X.InterfaceC90244Iz;

/* loaded from: classes2.dex */
public final class FbDspCorrelationManagerImpl implements InterfaceC89954Hn, C4LJ, InterfaceC90244Iz, InterfaceC883149n {
    public final C273418w A00;
    public final C273418w A01;
    public final C1PM A02;
    public final C62302s0 A03;
    public final C1PL A04;

    public FbDspCorrelationManagerImpl() {
        int iAxU;
        C273418w c273418wA00 = C273518x.A00(66150);
        this.A01 = c273418wA00;
        this.A00 = C273518x.A00(65725);
        C62302s0 c62302s0 = new C62302s0(this, 38);
        this.A03 = c62302s0;
        C1PG c1pg = (C1PG) c273418wA00.A00.get();
        if (c1pg.A02) {
            iAxU = c1pg.A00;
        } else {
            iAxU = (int) ((MobileConfigUnsafeContext) c1pg.A0C).AxU(C1DO.A09, 36600594605348334L);
            c1pg.A00 = iAxU;
            c1pg.A02 = true;
        }
        C1PL c1pl = new C1PL(iAxU);
        this.A04 = c1pl;
        this.A02 = new C1PM(c1pl, c62302s0);
    }

    @Override // p000X.InterfaceC89954Hn
    public void A84(C48442Bl c48442Bl) {
        if (((C1PG) C273418w.A0D(this.A01)).A00()) {
            C1PM c1pm = this.A02;
            c1pm.A01++;
            c1pm.A00 = 0;
        }
    }

    @Override // p000X.InterfaceC90244Iz
    @NeverInline
    public String Agm() {
        return ((C1PG) this.A01.A00.get()).A00() ? this.A02.Agm() : "disabled_correlation_id";
    }

    @Override // p000X.C4LJ
    public /* bridge */ /* synthetic */ Integer AnA() {
        return 1;
    }

    @Override // p000X.InterfaceC883149n
    public String AwP() {
        return "FbDspCorrelationManager";
    }

    @Override // p000X.C4LJ
    public void CGq(C48442Bl c48442Bl) {
        boolean zAcD;
        C24750yX.A0G(c48442Bl, 0);
        C1PG c1pg = (C1PG) this.A01.A00.get();
        if (c1pg.A09) {
            zAcD = c1pg.A08;
        } else {
            zAcD = ((MobileConfigUnsafeContext) c1pg.A0C).AcD(C1DO.A09, 36319119628450748L);
            c1pg.A08 = zAcD;
            c1pg.A09 = true;
        }
        if (zAcD) {
            c48442Bl.A06(Agm(), "correlation_id");
        }
    }

    @Override // p000X.InterfaceC883149n
    public void CGr(String str, String str2, Map map) {
        if (((C1PG) this.A01.A00.get()).A00()) {
            C1PM c1pm = this.A02;
            c1pm.A01++;
            c1pm.A00 = 0;
        }
    }
}

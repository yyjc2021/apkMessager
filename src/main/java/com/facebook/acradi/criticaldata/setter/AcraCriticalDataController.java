package com.facebook.acradi.criticaldata.setter;

import android.content.Context;
import com.facebook.acra.criticaldata.CriticalAppData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.util.TriState;
import com.facebook.inject.FbInjector;
import p000X.AbstractC272018e;
import p000X.C1QO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.InterfaceC12750aj;
import p000X.InterfaceC93294Yp;

/* loaded from: classes4.dex */
public final class AcraCriticalDataController implements InterfaceC93294Yp {
    public final Context A00;
    public final TriState A01;
    public final C273418w A02;
    public final InterfaceC12750aj A03;
    public final InterfaceC12750aj A04;

    public AcraCriticalDataController() {
        this.A00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        this.A03 = new InterfaceC12750aj() { // from class: X.5ZC
            @Override // p000X.InterfaceC12750aj
            public /* bridge */ /* synthetic */ Object get() {
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession = C19p.A07;
                return ((FbUserSessionImpl) C1BN.A06(interfaceC90234Iy)).A00;
            }
        };
        this.A04 = new InterfaceC12750aj() { // from class: X.5ZD
            @Override // p000X.InterfaceC12750aj
            public /* bridge */ /* synthetic */ Object get() {
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
                FbUserSession fbUserSession = C19p.A07;
                return ((FbUserSessionImpl) C1BN.A06(interfaceC90234Iy)).A01;
            }
        };
        this.A01 = (TriState) AbstractC272018e.A05(66263);
        this.A02 = C273518x.A00(114698);
    }

    @Override // p000X.InterfaceC93294Yp
    public void Bu4(FbUserSession fbUserSession, C1QO c1qo) {
        Context context = this.A00;
        C24750yX.A0B(context);
        CriticalAppData.setDeviceId(context, c1qo.A01);
    }
}

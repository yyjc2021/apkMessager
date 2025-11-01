package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.5qM */
/* loaded from: classes4.dex */
public final class C122835qM {
    public FbUserSession A00;
    public C273418w A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;

    public final void A00() {
        C122855qP c122855qP = (C122855qP) this.A01.A00.get();
        Integer num = c122855qP.A06;
        Integer num2 = C0RG.A00;
        if (num != num2 && (c122855qP.A06 != C0RG.A01 || !c122855qP.A04.A00())) {
            c122855qP.A06 = num2;
            C122915qV c122915qV = (C122915qV) C273418w.A0D(c122855qP.A03);
            C122915qV.A01(c122915qV).markerStart(628361321, 999);
            C122915qV.A01(c122915qV).markerAnnotate(628361321, 999, "cache_operation", "load_contacts");
            C122915qV.A01(c122915qV).markerPoint(628361321, 999, "load_from_msys_start");
            C122915qV.A01(c122915qV).markerAnnotate(628361321, 999, "logger_version", 0);
            C122915qV.A00(c122915qV).now();
            ((InterfaceC162467im) C273418w.A0D(c122855qP.A02)).ATK(new C22540AnK(c122855qP, 16));
        }
        C122925qY c122925qY = (C122925qY) this.A06.A00.get();
        if (c122925qY.A06 != num2) {
            if (c122925qY.A06 == C0RG.A01 && c122925qY.A04.A00()) {
                return;
            }
            c122925qY.A06 = num2;
            C122915qV c122915qV2 = (C122915qV) C273418w.A0D(c122925qY.A01);
            C122915qV.A01(c122915qV2).markerStart(628361321, 998);
            C122915qV.A01(c122915qV2).markerAnnotate(628361321, 998, "cache_operation", "load_threads");
            C122915qV.A01(c122915qV2).markerPoint(628361321, 998, "load_from_msys_start");
            C122915qV.A01(c122915qV2).markerAnnotate(628361321, 998, "logger_version", 0);
            C122915qV.A00(c122915qV2).now();
            ((InterfaceC162477in) C273418w.A0D(c122925qY.A03)).ATK(new C22540AnK(c122925qY, 17));
        }
    }
}

package p000X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Handler;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.inject.FbInjector;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* renamed from: X.ISi, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C38616ISi extends AbstractC63432tz {

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC44453Kwv A01;

    public C38616ISi() {
        super("NTButtonImplComponent");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        C2CD c2cdA01;
        int i = c89744Gn.A01;
        if (i == -1048037474) {
            C1GB.A04(c89744Gn, obj);
            return null;
        }
        if (i == -152552510) {
            C38915IcL c38915IcL = (C38915IcL) ((KEL) c89744Gn.A03[0]);
            C40789JSj c40789JSj = (C40789JSj) AbstractC42032JuC.A07(c38915IcL.A02, c38915IcL.A03);
            C37872HzM c37872HzM = c40789JSj.A02.A01;
            if (!c37872HzM.A01) {
                c37872HzM.A05.A00(HXC.ON_SCHEDULE_CLEAR_CONTROLLER);
                Handler handler = C37872HzM.A03;
                Runnable runnableC42915KQt = c37872HzM.A00;
                if (runnableC42915KQt == null) {
                    runnableC42915KQt = new RunnableC42915KQt(c37872HzM);
                    c37872HzM.A00 = runnableC42915KQt;
                }
                handler.postDelayed(runnableC42915KQt, 80L);
                c37872HzM.A01 = true;
            }
            Hz6 hz6 = c40789JSj.A02;
            hz6.A01.A03();
            hz6.A03(hz6.A00);
            return null;
        }
        if (i == 964652487) {
            C38915IcL c38915IcL2 = (C38915IcL) ((KEL) c89744Gn.A03[0]);
            C118825ig c118825ig = c38915IcL2.A03;
            L02 l02 = c38915IcL2.A02;
            C40789JSj c40789JSj2 = (C40789JSj) AbstractC42032JuC.A07(l02, c118825ig);
            String str = c38915IcL2.A05;
            C127185yz c127185yzA01 = C38915IcL.A01(l02, c118825ig);
            c38915IcL2.A01.get();
            CallerContext callerContextA00 = C38915IcL.A00(null, c38915IcL2);
            String str2 = c40789JSj2.A03;
            Handler handler2 = C42033JuD.A00;
            if (!AbstractC57752iI.A00(str2, str) || !AbstractC57752iI.A00(c40789JSj2.A00, c127185yzA01)) {
                C37855Hyu c37855Hyu = (C37855Hyu) AbstractC272018e.A07(FbInjector.A00(), 114913);
                if (str == null || str.isEmpty()) {
                    c2cdA01 = C2CD.A01(str);
                } else {
                    Uri uri = Uri.parse(str);
                    c2cdA01 = uri == null ? null : AbstractC36440HSv.A0M(uri);
                }
                ((AbstractC41776JnM) c37855Hyu).A02 = c2cdA01;
                ((AbstractC41776JnM) c37855Hyu).A01 = callerContextA00;
                ((AbstractC41776JnM) c37855Hyu).A04 = true;
                c40789JSj2.A01 = c37855Hyu.A04();
                c40789JSj2.A03 = str;
                c40789JSj2.A00 = c127185yzA01;
            }
            HWS hws = ((HWN) c40789JSj2.A02.A01).A00;
            C0CO.A02(hws);
            hws.A00 = c127185yzA01;
            HWU hwu = hws.A05;
            Drawable drawable = HWT.A00;
            Drawable drawableAkZ = hwu.AkZ();
            if (c127185yzA01 == null || c127185yzA01.A04 != C0RG.A00) {
                if (drawableAkZ instanceof HVG) {
                    Drawable drawable2 = HWT.A00;
                    hwu.CyY(((C111655Li) drawableAkZ).A03(drawable2));
                    drawable2.setCallback(null);
                }
            } else if (drawableAkZ instanceof HVG) {
                HVG hvg = (HVG) drawableAkZ;
                HWT.A04(hvg, c127185yzA01);
                hvg.A00 = c127185yzA01.A03;
                hvg.invalidateSelf();
            } else {
                hwu.CyY(HWT.A03(hwu.CyY(HWT.A00), c127185yzA01));
            }
            for (int i2 = 0; i2 < ((HTi) hws.A03).A04.length; i2++) {
                InterfaceC111635Lg interfaceC111635LgA01 = HWS.A01(hws, i2);
                C127185yz c127185yz = hws.A00;
                Resources resources = hws.A01;
                while (true) {
                    Object objAkZ = interfaceC111635LgA01.AkZ();
                    if (objAkZ == interfaceC111635LgA01 || !(objAkZ instanceof InterfaceC111635Lg)) {
                        break;
                    }
                    interfaceC111635LgA01 = (InterfaceC111635Lg) objAkZ;
                }
                Drawable drawableAkZ2 = interfaceC111635LgA01.AkZ();
                if (c127185yz == null || c127185yz.A04 != C0RG.A01) {
                    if (drawableAkZ2 instanceof InterfaceC44597KzH) {
                        InterfaceC44597KzH interfaceC44597KzH = (InterfaceC44597KzH) drawableAkZ2;
                        interfaceC44597KzH.CxJ(false);
                        interfaceC44597KzH.D3p(0.0f);
                        interfaceC44597KzH.Cwh(0, 0.0f);
                        interfaceC44597KzH.D2T(0.0f);
                        interfaceC44597KzH.D4G(false);
                        interfaceC44597KzH.D44();
                    }
                } else if (drawableAkZ2 instanceof InterfaceC44597KzH) {
                    HWT.A04((InterfaceC44597KzH) drawableAkZ2, c127185yz);
                } else if (drawableAkZ2 != 0) {
                    interfaceC111635LgA01.CyY(HWT.A00);
                    interfaceC111635LgA01.CyY(HWT.A00(resources, drawableAkZ2, c127185yz));
                }
            }
            Hz6 hz62 = c40789JSj2.A02;
            C37872HzM c37872HzM2 = hz62.A01;
            HWS hws2 = ((HWN) c37872HzM2).A00;
            hz62.A03(hws2 == null ? null : hws2.A05);
            c37872HzM2.A02();
            Hz6 hz63 = c40789JSj2.A02;
            InterfaceC44505Kxn interfaceC44505Kxn = c40789JSj2.A01;
            if (interfaceC44505Kxn != null) {
                C37872HzM c37872HzM3 = hz63.A01;
                if (c37872HzM3.A06()) {
                    InterfaceC44505Kxn interfaceC44505Kxn2 = ((HWN) c37872HzM3).A01;
                    InterfaceC90034Hy interfaceC90034Hy = ((AbstractC37853Hys) interfaceC44505Kxn).A01;
                    if (interfaceC90034Hy != null && (interfaceC44505Kxn2 instanceof AbstractC37853Hys) && AbstractC54002ao.A01(interfaceC90034Hy, ((AbstractC37853Hys) interfaceC44505Kxn2).A01)) {
                        if (c37872HzM3.A01) {
                            C37872HzM.A03.removeCallbacks(c37872HzM3.A00);
                            c37872HzM3.A01 = false;
                            return null;
                        }
                    }
                }
            }
            hz63.A01.A05(interfaceC44505Kxn);
            return null;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        C1GB c1gb = this.A00;
        InterfaceC44453Kwv interfaceC44453Kwv = this.A01;
        C2GO c2goA0e = AbstractC165607oQ.A0e(c1gb, c41681s6);
        if (interfaceC44453Kwv != null) {
            interfaceC44453Kwv.Cj1(new KEN(c41681s6, c2goA0e, 4));
        }
        return c2goA0e.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A01, this.A00};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C38616ISi c38616ISi = (C38616ISi) super.makeShallowCopy();
        c38616ISi.A00 = AbstractC93754aD.A0R(c38616ISi.A00);
        return c38616ISi;
    }
}

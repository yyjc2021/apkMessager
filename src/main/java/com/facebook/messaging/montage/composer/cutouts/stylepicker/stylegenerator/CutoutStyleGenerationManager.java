package com.facebook.messaging.montage.composer.cutouts.stylepicker.stylegenerator;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import java.util.Map;
import p000X.AbstractC22353AkE;
import p000X.AnonymousClass001;
import p000X.BSP;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C22561Ang;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C29004Dku;
import p000X.C2D2;
import p000X.C4D0;
import p000X.EnumC25919CJr;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC880948m;
import p000X.N22;

/* loaded from: classes6.dex */
public final class CutoutStyleGenerationManager implements CallerContextable {
    public CallerContext A00;
    public C273418w A01;
    public Map A02;
    public boolean A03;
    public InterfaceC880948m A04;
    public InterfaceC880948m A05;

    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(InterfaceC09350Kg interfaceC09350Kg) {
        C29004Dku c29004DkuA00;
        CutoutStyleGenerationManager cutoutStyleGenerationManager;
        if (C29004Dku.A02(10, interfaceC09350Kg)) {
            c29004DkuA00 = (C29004Dku) interfaceC09350Kg;
            int i = c29004DkuA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29004DkuA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29004DkuA00 = C29004Dku.A00(this, interfaceC09350Kg, 10);
            }
        }
        Object obj = c29004DkuA00.A02;
        C0AY c0ay = C0AY.A02;
        int i2 = c29004DkuA00.A00;
        if (i2 == 0) {
            C0AX.A01(obj);
            InterfaceC880948m interfaceC880948m = this.A05;
            if (interfaceC880948m != null) {
                c29004DkuA00.A01 = this;
                c29004DkuA00.A00 = 1;
                if (interfaceC880948m.Bcs(c29004DkuA00) == c0ay) {
                    return c0ay;
                }
            }
            cutoutStyleGenerationManager = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw AnonymousClass001.A0N();
                }
                cutoutStyleGenerationManager = (CutoutStyleGenerationManager) c29004DkuA00.A01;
                C0AX.A01(obj);
                return cutoutStyleGenerationManager.A02;
            }
            cutoutStyleGenerationManager = (CutoutStyleGenerationManager) c29004DkuA00.A01;
            C0AX.A01(obj);
        }
        InterfaceC880948m interfaceC880948m2 = cutoutStyleGenerationManager.A04;
        if (interfaceC880948m2 != null) {
            c29004DkuA00.A01 = cutoutStyleGenerationManager;
            c29004DkuA00.A00 = 2;
            if (interfaceC880948m2.Bcs(c29004DkuA00) == c0ay) {
                return c0ay;
            }
        }
        return cutoutStyleGenerationManager.A02;
    }

    public final void A01(C2D2 c2d2, N22 n22, BSP bsp, C4D0 c4d0) {
        C24750yX.A0G(n22, 4);
        InterfaceC880948m interfaceC880948m = this.A05;
        if (interfaceC880948m != null) {
            interfaceC880948m.ADv(null);
        }
        this.A05 = AbstractC22353AkE.A16(AbstractC22353AkE.A14(), new C22561Ang(this, n22, bsp, c2d2, (InterfaceC09350Kg) null, 48), c4d0);
    }

    public final void A02(N22 n22, BSP bsp, C4D0 c4d0) {
        C24750yX.A0G(n22, 4);
        Object obj = this.A02.get(EnumC25919CJr.A02);
        if (obj != null) {
            InterfaceC880948m interfaceC880948m = this.A04;
            if (interfaceC880948m != null) {
                interfaceC880948m.ADv(null);
            }
            this.A04 = AbstractC22353AkE.A16(AbstractC22353AkE.A14(), new C22561Ang(this, n22, bsp, obj, (InterfaceC09350Kg) null, 49), c4d0);
        }
    }
}

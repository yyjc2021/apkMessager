package p000X;

import android.graphics.ColorSpace;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.459, reason: invalid class name */
/* loaded from: classes3.dex */
public class AnonymousClass459 implements InterfaceC75693dT {
    public final InterfaceC90384Js A00;
    public final InterfaceC75693dT A01 = new InterfaceC75693dT() { // from class: X.2E3
        @Override // p000X.InterfaceC75693dT
        public C4LQ AMc(C2C8 c2c8, C2CF c2cf, InterfaceC75343ct interfaceC75343ct, int i) throws IOException {
            C2CF.A03(c2cf);
            C2Da c2Da = c2cf.A07;
            AnonymousClass459 anonymousClass459 = this.A00;
            boolean zBooleanValue = ((Boolean) anonymousClass459.A00.get()).booleanValue();
            ColorSpace colorSpace = c2c8.A04;
            if (zBooleanValue && colorSpace == null) {
                C2CF.A03(c2cf);
                colorSpace = c2cf.A06;
            }
            if (c2Da == C2E0.A07) {
                return anonymousClass459.A02(colorSpace, c2c8, c2cf, interfaceC75343ct, i);
            }
            if (c2Da == C2E0.A04 || c2Da == C2E0.A09) {
                return AnonymousClass459.A01(c2Da, c2c8, anonymousClass459, c2cf, interfaceC75343ct, i);
            }
            if (c2Da == C2E0.A01) {
                return null;
            }
            if (c2Da != C2Da.A02) {
                return anonymousClass459.A03(c2c8, c2cf);
            }
            throw new C79453mb(c2cf);
        }
    };
    public final C4EU A02;
    public final Map A03;

    public AnonymousClass459(InterfaceC90384Js interfaceC90384Js, C4EU c4eu, Map map) {
        this.A02 = c4eu;
        this.A03 = map;
        this.A00 = interfaceC90384Js;
    }

    public static C4LQ A01(C2Da c2Da, C2C8 c2c8, AnonymousClass459 anonymousClass459, C2CF c2cf, InterfaceC75343ct interfaceC75343ct, int i) throws IOException {
        C2CF.A03(c2cf);
        if (c2cf.A05 != -1) {
            C2CF.A03(c2cf);
            if (c2cf.A01 != -1) {
                Map map = anonymousClass459.A03;
                if (map != null) {
                    InterfaceC75693dT interfaceC75693dT = (InterfaceC75693dT) map.get(c2Da);
                    if (!c2c8.A09 && interfaceC75693dT != null) {
                        return interfaceC75693dT.AMc(c2c8, c2cf, interfaceC75343ct, i);
                    }
                }
                return anonymousClass459.A03(c2c8, c2cf);
            }
        }
        C79453mb c79453mb = new C79453mb(AbstractC10760Rg.A0Z(c2Da.A01, " image width or height is incorrect"));
        c79453mb.encodedImage = c2cf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        throw c79453mb;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2D5 A02(ColorSpace colorSpace, C2C8 c2c8, C2CF c2cf, InterfaceC75343ct interfaceC75343ct, int i) {
        boolean z;
        C2D2 c2d2AN1 = this.A02.AN1(c2c8.A03, colorSpace, c2cf, i);
        try {
            C5K8 c5k8 = c2c8.A05;
            boolean zA00 = AbstractC54842cR.A00(c2d2AN1, c5k8);
            C0CO.A02(c2d2AN1);
            C2CF.A03(c2cf);
            int i2 = c2cf.A02;
            C2CF.A03(c2cf);
            C2D5 c2d5A01 = AbstractC54852cS.A01(c2d2AN1, interfaceC75343ct, i2, c2cf.A00);
            if (zA00) {
                z = c5k8 != null;
            }
            c2d5A01.Ck4("is_rounded", Boolean.valueOf(z));
            return c2d5A01;
        } finally {
            C2D2.A04(c2d2AN1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C2D5 A03(C2C8 c2c8, C2CF c2cf) {
        boolean z;
        C2D2 c2d2AMw = this.A02.AMw(c2c8.A03, c2c8.A04, c2cf);
        try {
            C5K8 c5k8 = c2c8.A05;
            boolean zA00 = AbstractC54842cR.A00(c2d2AMw, c5k8);
            C0CO.A02(c2d2AMw);
            InterfaceC75343ct interfaceC75343ct = C54572by.A03;
            C2CF.A03(c2cf);
            int i = c2cf.A02;
            C2CF.A03(c2cf);
            C2D5 c2d5A01 = AbstractC54852cS.A01(c2d2AMw, interfaceC75343ct, i, c2cf.A00);
            if (zA00) {
                z = c5k8 != null;
            }
            c2d5A01.Ck4("is_rounded", Boolean.valueOf(z));
            return c2d5A01;
        } finally {
            C2D2.A04(c2d2AMw);
        }
    }

    @Override // p000X.InterfaceC75693dT
    public C4LQ AMc(C2C8 c2c8, C2CF c2cf, InterfaceC75343ct interfaceC75343ct, int i) throws IOException {
        InputStream inputStreamA06;
        InterfaceC75693dT interfaceC75693dT = c2c8.A06;
        if (interfaceC75693dT == null) {
            C2CF.A03(c2cf);
            C2Da c2DaA00 = c2cf.A07;
            if ((c2DaA00 == null || c2DaA00 == C2Da.A02) && (inputStreamA06 = c2cf.A06()) != null) {
                c2DaA00 = C2E4.A03.A00(inputStreamA06);
                c2cf.A07 = c2DaA00;
            }
            Map map = this.A03;
            if (map == null || (interfaceC75693dT = (InterfaceC75693dT) map.get(c2DaA00)) == null) {
                interfaceC75693dT = this.A01;
            }
        }
        return interfaceC75693dT.AMc(c2c8, c2cf, interfaceC75343ct, i);
    }
}

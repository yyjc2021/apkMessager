package p000X;

import androidx.compose.foundation.layout.AspectRatioElement;
import com.facebook.tigon.tigonhuc.HucClient;
import kotlin.jvm.functions.Function1;

/* renamed from: X.TNm */
/* loaded from: classes11.dex */
public abstract class AbstractC58550TNm {
    public static final void A00(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, CAX cax, int i, int i2) {
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(1194068347);
        int iA07 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, cax) | i : i;
        int i3 = i2 & 2;
        if (i3 != 0) {
            iA07 |= 48;
        } else if ((i & 48) == 0) {
            iA07 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc2);
        }
        if ((iA07 & 19) == 18 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            THC thcA00 = AbstractC57725Su3.A00(interfaceC10960Sg, ((C46929MWs) TUZ.A04((C11000Sk) interfaceC10960Sg, AbstractC57788SvA.A00)).A00(cax.A01), 0);
            UCC uccDEr = ucc2.DEr(TUN.A02);
            float f = cax.A00;
            Function1 function1 = AbstractC57772Suu.A00;
            AspectRatioElement aspectRatioElement = new AspectRatioElement();
            aspectRatioElement.A00 = f;
            aspectRatioElement.A01 = function1;
            if (f <= 0.0f) {
                StringBuilder sbA0n = AnonymousClass001.A0n("aspectRatio ");
                sbA0n.append(f);
                throw AnonymousClass001.A0L(AnonymousClass001.A0e(" must be > 0", sbA0n));
            }
            AbstractC57353Slt.A00(interfaceC10960Sg, null, AbstractC56225RyY.A0X(uccDEr, aspectRatioElement), null, thcA00, null, null, 0.0f, 48, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59991U3d(cax, i, ucc2, i2, 0));
        }
    }

    public static final void A01(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, CAZ caz, int i, int i2) {
        UCC ucc2 = ucc;
        interfaceC10960Sg.DCg(984727651);
        int iA07 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, caz) | i : i;
        int i3 = i2 & 2;
        if (i3 != 0) {
            iA07 |= 48;
        } else if ((i & 48) == 0) {
            iA07 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc2);
        }
        if ((iA07 & 19) == 18 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            AbstractC57353Slt.A00(interfaceC10960Sg, null, ucc2, null, AbstractC57725Su3.A00(interfaceC10960Sg, ((C46929MWs) TUZ.A04((C11000Sk) interfaceC10960Sg, AbstractC57788SvA.A00)).A00(caz.A00), 0), null, null, 0.0f, ((iA07 << 3) & 896) | 48, HucClient.BODY_UPLOAD_TIMEOUT_SECONDS);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59991U3d(caz, i, ucc2, i2, 1));
        }
    }

    public static final void A02(InterfaceC10960Sg interfaceC10960Sg, UCC ucc, AbstractC26053CPw abstractC26053CPw, int i, int i2) {
        UCC ucc2 = ucc;
        C24750yX.A0G(abstractC26053CPw, 0);
        interfaceC10960Sg.DCg(510767846);
        int iA07 = (i2 & 1) != 0 ? i | 6 : (i & 6) == 0 ? AbstractC56226RyZ.A07(interfaceC10960Sg, abstractC26053CPw) | i : i;
        int i3 = i2 & 2;
        if (i3 != 0) {
            iA07 |= 48;
        } else if ((i & 48) == 0) {
            iA07 |= AbstractC56226RyZ.A0C(interfaceC10960Sg, ucc);
        }
        if ((iA07 & 19) == 18 && interfaceC10960Sg.BEM()) {
            interfaceC10960Sg.DB8();
        } else {
            if (i3 != 0) {
                ucc2 = UCC.A00;
            }
            if (abstractC26053CPw instanceof CAZ) {
                interfaceC10960Sg.DCf(91986027);
                A01(interfaceC10960Sg, ucc2, (CAZ) abstractC26053CPw, iA07 & 112, 0);
            } else {
                if (!(abstractC26053CPw instanceof CAX)) {
                    interfaceC10960Sg.DCf(91992143);
                    C11000Sk.A0p((C11000Sk) interfaceC10960Sg, false);
                    throw AnonymousClass001.A0L("Unsupported imageData type provided");
                }
                interfaceC10960Sg.DCf(91988884);
                A00(interfaceC10960Sg, ucc2, (CAX) abstractC26053CPw, iA07 & 112, 0);
            }
            C11000Sk.A0p((C11000Sk) interfaceC10960Sg, false);
        }
        U61 u61ARR = interfaceC10960Sg.ARR();
        if (u61ARR != null) {
            C58610TZj.A00(u61ARR, new C59991U3d(abstractC26053CPw, i, ucc2, i2, 2));
        }
    }
}

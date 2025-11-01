package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.privacy.e2ee.KeyPairVersion;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public abstract class THC {
    public AbstractC57097Sdo A01;
    public U9C A02;
    public boolean A04;
    public float A00 = 1.0f;
    public EnumC56738STv A03 = EnumC56738STv.A02;
    public final Function1 A05 = U3P.A00(this, 13);

    public long A01() {
        if ((this instanceof C56434S6h) || (this instanceof C56433S6g)) {
            return 9205357640488583168L;
        }
        if (this instanceof S6i) {
            return ((TMv) ((S6i) this).A02.getValue()).A00;
        }
        if (this instanceof C56431S6e) {
            return 9205357640488583168L;
        }
        return AbstractC57430Sn9.A00(((C56432S6f) this).A02);
    }

    public void A02(InterfaceC60177UCh interfaceC60177UCh) {
        if ((this instanceof C56434S6h) || (this instanceof C56433S6g)) {
            return;
        }
        if (this instanceof C56431S6e) {
            C56431S6e c56431S6e = (C56431S6e) this;
            long j = c56431S6e.A01;
            AbstractC57400Sme.A00(c56431S6e.A02, interfaceC60177UCh, c56431S6e.A00, 86, j, 0L);
            return;
        }
        C56432S6f c56432S6f = (C56432S6f) this;
        UBE ube = c56432S6f.A05;
        long j2 = c56432S6f.A03;
        long jBEG = interfaceC60177UCh.BEG();
        long jA0Q = AbstractC56225RyY.A0Q(Math.round(AbstractC36439HSu.A01(jBEG)), Math.round(AbstractC56224RyX.A04(jBEG, KeyPairVersion.UINT32MAX)));
        float f = c56432S6f.A00;
        interfaceC60177UCh.APj(c56432S6f.A04, ube, C56430S6d.A00, f, c56432S6f.A01, j2, jA0Q);
    }

    public void A03(EnumC56738STv enumC56738STv) {
        if (this instanceof S6i) {
            C24750yX.A0G(enumC56738STv, 0);
            int i = 0;
            Drawable drawable = ((S6i) this).A00;
            int iOrdinal = enumC56738STv.ordinal();
            if (iOrdinal != 0) {
                i = 1;
                if (iOrdinal != 1) {
                    throw C18N.A16();
                }
            }
            drawable.setLayoutDirection(i);
        }
    }

    public boolean A04(float f) {
        if (!(this instanceof S6i)) {
            if (this instanceof C56431S6e) {
                ((C56431S6e) this).A00 = f;
                return true;
            }
            if (!(this instanceof C56432S6f)) {
                return false;
            }
            ((C56432S6f) this).A00 = f;
            return true;
        }
        Drawable drawable = ((S6i) this).A00;
        int iA01 = C09670Ly.A01(f * 255.0f);
        if (iA01 < 0) {
            iA01 = 0;
        } else if (iA01 > 255) {
            iA01 = 255;
        }
        drawable.setAlpha(iA01);
        return true;
    }

    public boolean A05(AbstractC57097Sdo abstractC57097Sdo) {
        if (this instanceof S6i) {
            ((S6i) this).A00.setColorFilter(abstractC57097Sdo != null ? abstractC57097Sdo.A00 : null);
            return true;
        }
        if (this instanceof C56431S6e) {
            ((C56431S6e) this).A02 = abstractC57097Sdo;
            return true;
        }
        if (!(this instanceof C56432S6f)) {
            return false;
        }
        ((C56432S6f) this).A04 = abstractC57097Sdo;
        return true;
    }
}

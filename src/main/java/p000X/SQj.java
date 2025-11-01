package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.text.DecimalFormat;
import java.util.List;

/* loaded from: classes11.dex */
public abstract class SQj extends TDM {
    public int A04;
    public int A05;
    public InterfaceC60107U8h A06;
    public List A07;
    public float[] A0B = new float[0];
    public float A03 = 1.0f;
    public boolean A0A = false;
    public boolean A09 = true;
    public boolean A08 = true;
    public float A00 = 0.0f;
    public float A01 = 0.0f;
    public float A02 = 0.0f;

    public SQj() {
        super.A00 = TUO.A01(10.0f);
        super.A01 = TUO.A01(5.0f);
        super.A02 = TUO.A01(5.0f);
        this.A07 = AnonymousClass001.A0t();
    }

    public InterfaceC60107U8h A00() {
        InterfaceC60107U8h interfaceC60107U8h = this.A06;
        if (interfaceC60107U8h != null && (!(interfaceC60107U8h instanceof C59355Tmr) || ((C59355Tmr) interfaceC60107U8h).A00 == this.A04)) {
            return interfaceC60107U8h;
        }
        int i = this.A04;
        C59355Tmr c59355Tmr = new C59355Tmr();
        c59355Tmr.A00 = i;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 == 0) {
                stringBuffer.append(".");
            }
            stringBuffer.append(ConstantsKt.CAMERA_ID_FRONT);
        }
        c59355Tmr.A01 = new DecimalFormat(AbstractC10760Rg.A0Z("###,###,###,##0", stringBuffer.toString()));
        this.A06 = c59355Tmr;
        return c59355Tmr;
    }

    public String A01() {
        String strApb;
        String str = "";
        int i = 0;
        while (true) {
            int length = this.A0B.length;
            if (i >= length) {
                return str;
            }
            if (i < 0 || i >= length) {
                strApb = "";
            } else {
                strApb = A00().Apb(this.A0B[i]);
                if (strApb != null) {
                }
                i++;
            }
            if (str.length() < strApb.length()) {
                str = strApb;
            }
            i++;
        }
    }

    public void A02(float f, float f2) {
        if (!(this instanceof SQg)) {
            float f3 = f - 0.0f;
            float f4 = f2 + 0.0f;
            if (AbstractC165607oQ.A01(f4, f3) == 0.0f) {
                f4 += 1.0f;
                f3 -= 1.0f;
            }
            this.A01 = f3;
            this.A00 = f4;
            this.A02 = AbstractC165607oQ.A01(f4, f3);
            return;
        }
        float fA01 = AbstractC165607oQ.A01(f2, f);
        if (fA01 == 0.0f) {
            f2 += 1.0f;
            f -= 1.0f;
        }
        float f5 = (fA01 / 100.0f) * 10.0f;
        float f6 = f - f5;
        this.A01 = f6;
        float f7 = f2 + f5;
        this.A00 = f7;
        this.A02 = AbstractC165607oQ.A01(f7, f6);
    }
}

package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.text.DecimalFormat;

/* renamed from: X.SjT, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57241SjT {
    public DecimalFormat A00;

    public void A00(int i) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 == 0) {
                stringBuffer.append(".");
            }
            stringBuffer.append(ConstantsKt.CAMERA_ID_FRONT);
        }
        this.A00 = new DecimalFormat(AbstractC10760Rg.A0Z("###,###,###,##0", stringBuffer.toString()));
    }
}

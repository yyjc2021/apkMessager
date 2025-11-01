package p000X;

import com.facebook.common.build.BuildConstants;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;

/* renamed from: X.1LI */
/* loaded from: classes2.dex */
public final class C1LI {
    public final C0M4 A02 = new C271918d(131144);
    public final C0M4 A01 = new C271818c(131140);
    public final C0M4 A00 = new C271818c(65933);

    public int A00() {
        this.A00.get();
        return BuildConstants.A01();
    }

    public String A01() {
        String strAZO = ((C0L4) this.A02.get()).AZO();
        return strAZO.isEmpty() ? ConstantsKt.CAMERA_ID_FRONT : strAZO;
    }

    public String A02() {
        C02P c02p = C02P.A0D;
        C0M4 c0m4 = this.A01;
        if (c02p.equals(((C02S) c0m4.get()).A02)) {
            return "FacebookForAndroid";
        }
        if (C02P.A0Q.equals(((C02S) c0m4.get()).A02)) {
            return "MessengerForAndroid";
        }
        throw AnonymousClass001.A0q("Unsupported product");
    }
}

package p000X;

import android.content.Context;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.2k4 */
/* loaded from: classes2.dex */
public final class C58672k4 {
    public InterfaceC76673fl A00;
    public final Context A01 = (Context) AbstractC272018e.A08(null, null, 66026);
    public final C02S A02 = (C02S) C272118f.A01(131140);

    public C58672k4(C45U c45u) {
        this.A00 = c45u.BBz();
    }

    public static String A00(C58672k4 c58672k4) {
        String str = (String) AbstractC272018e.A08(null, c58672k4.A00, 66270);
        if (str == null || str.equals(ConstantsKt.CAMERA_ID_FRONT)) {
            throw new RuntimeException() { // from class: X.3ml
            };
        }
        return AbstractC10760Rg.A0k("omnistore_", str, "_v01");
    }

    @NeverInline
    public void A01() {
        Context context = this.A01;
        context.deleteDatabase(AbstractC10760Rg.A0Z(A00(this), ".db"));
        context.deleteDatabase(AbstractC10760Rg.A0Z(A00(this), "_status.dat"));
    }
}

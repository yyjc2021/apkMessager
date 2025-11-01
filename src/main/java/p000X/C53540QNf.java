package p000X;

import java.util.Map;
import org.json.JSONArray;

/* renamed from: X.QNf */
/* loaded from: classes10.dex */
public final class C53540QNf {
    public long A00;
    public InterfaceC56076RvQ A01;
    public Map A02;

    public static final void A00(C53540QNf c53540QNf, String str) {
        InterfaceC56076RvQ interfaceC56076RvQ = c53540QNf.A01;
        Q8G.A00(interfaceC56076RvQ, null, str, c53540QNf.A02, InterfaceC56076RvQ.A00(interfaceC56076RvQ, c53540QNf.A00));
    }

    public final void A01(AbstractC52295Pk9 abstractC52295Pk9) {
        C24750yX.A0G(abstractC52295Pk9, 0);
        Map map = this.A02;
        Integer[] numArr = {Integer.valueOf(abstractC52295Pk9.A00().value)};
        JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
        jSONArrayA12.put(numArr[0].intValue());
        map.put("media_accuracy_error_codes", C24750yX.A03(jSONArrayA12));
        AbstractC93734aB.A1S(abstractC52295Pk9, "media_accuracy_error_description", map);
        A00(this, "media_upload_media_accuracy_validation_error");
    }
}

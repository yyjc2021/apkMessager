package p000X;

import org.json.JSONException;

/* loaded from: classes7.dex */
public final class EZX extends EEM {
    public EZX() {
        super(AnonymousClass001.A15());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* bridge */ /* synthetic */ void A09(HM1 hm1) throws JSONException {
        EEM eem = (EEM) hm1;
        try {
            if (eem == null) {
                AbstractC93734aB.A1Z("content", this.A00);
            } else {
                this.A00.put("content", eem.A00);
            }
        } catch (JSONException unused) {
        }
    }
}

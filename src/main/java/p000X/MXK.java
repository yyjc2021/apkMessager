package p000X;

import com.google.common.collect.ImmutableMap;
import java.util.HashMap;

/* loaded from: classes9.dex */
public final class MXK {
    public InterfaceC76673fl A00;
    public N3U A01;
    public NMC A02;

    public void A00(String str) {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        builderA0O.put("attempt_count", str);
        builderA0O.put("request_code_used_prefill_phone_number", "");
        builderA0O.put("request_code_used_prefill_country_code", "");
        N3U.A00(this.A01, "request_code_submit", builderA0O.build());
        HashMap mapA0q = AbstractC44811L6q.A0q("attempt_count", str);
        mapA0q.put("used_prefill_phone_number", "");
        mapA0q.put("used_prefill_country_code", "");
        this.A02.A05("request_code", "phone_confirmation_request_code_ok_click", mapA0q);
    }
}

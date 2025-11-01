package p000X;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class O0G implements InterfaceC50483OUu {
    public Map A00;
    public final /* synthetic */ O0K A01;

    public O0G(O0K o0k, Map map) {
        this.A01 = o0k;
        this.A00 = map;
    }

    @Override // p000X.InterfaceC50483OUu
    public JSONObject DF8() {
        return new JSONObject(this.A00);
    }
}

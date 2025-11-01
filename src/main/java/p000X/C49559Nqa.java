package p000X;

import android.content.Context;
import android.os.Bundle;
import java.util.Map;

/* renamed from: X.Nqa, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49559Nqa implements OWS {
    public C46893MVa A00;
    public InterfaceC76673fl A01;

    @Override // p000X.OWS
    public String Az0() {
        return "COPY_LINK";
    }

    @Override // p000X.OWS
    public void BQS(Context context, Bundle bundle, Map map) {
        if (map.containsKey("url") && (map.get("url") instanceof String)) {
            Object obj = map.get("url");
            C46893MVa c46893MVa = this.A00;
            C24750yX.A0G(obj, 0);
            C18N.A1C(c46893MVa.A01, obj, 1);
        }
    }
}

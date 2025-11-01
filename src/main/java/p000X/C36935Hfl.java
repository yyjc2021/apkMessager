package p000X;

import android.util.Pair;
import java.util.List;

/* renamed from: X.Hfl, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36935Hfl {
    public List A00;

    public static Pair A00(InterfaceC44583Kz3 interfaceC44583Kz3) {
        Integer numCgt = interfaceC44583Kz3.Cgt();
        if (numCgt != C0RG.A0j) {
            AbstractC36971HgL.A02(AbstractC10760Rg.A0Z("Expected string while parsing string-encoded component payload, got ", AbstractC69153Eo.A00(numCgt)), "BloksComponentQueryPayload");
            return null;
        }
        String strDDh = interfaceC44583Kz3.Cgu().DDh();
        return AbstractC36435HSq.A0e(strDDh, AbstractC36936Hfm.A00(AbstractC36439HSu.A0g(strDDh)));
    }
}

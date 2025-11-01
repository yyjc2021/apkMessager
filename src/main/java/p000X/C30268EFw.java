package p000X;

import java.util.Map;
import java.util.Set;

/* renamed from: X.EFw, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30268EFw implements InterfaceC76223ei {
    public final /* synthetic */ C30237EEj A00;

    public C30268EFw(C30237EEj c30237EEj) {
        this.A00 = c30237EEj;
    }

    @Override // p000X.InterfaceC76223ei
    public void CXC(Set set) {
        C24750yX.A0G(set, 0);
        C30237EEj c30237EEj = this.A00;
        C32831Fcy c32831Fcy = c30237EEj.A0M;
        if (c32831Fcy == null) {
            C24750yX.A0O("param");
            throw C0RU.createAndThrow();
        }
        String str = c32831Fcy.A02;
        if (set.contains("load_status_for_query")) {
            C30237EEj.A09(c30237EEj, str);
        } else if (set.contains("MetaAITypeaheadStatusForQuery")) {
            C30237EEj.A0A(c30237EEj, str);
        } else if (set.contains("load_status_for_filtered_query")) {
            C30237EEj.A08(c30237EEj, str);
        }
    }

    @Override // p000X.InterfaceC76223ei
    public /* synthetic */ void CXD(Set set, Map map) {
    }
}

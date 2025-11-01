package p000X;

import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes8.dex */
public final class K4E implements InterfaceC44414KwI {
    public final /* synthetic */ C41916Jrg A00;
    public final /* synthetic */ Function1 A01;

    public K4E(C41916Jrg c41916Jrg, Function1 function1) {
        this.A00 = c41916Jrg;
        this.A01 = function1;
    }

    @Override // p000X.InterfaceC44414KwI
    public void BnD() {
        this.A01.invoke(C39535Iqc.A00);
    }

    @Override // p000X.InterfaceC44414KwI
    public void BnE() throws JSONException {
        C41916Jrg.A02(EnumC40075Izp.A0Y, this.A00);
        this.A01.invoke(C39536Iqd.A00);
    }
}

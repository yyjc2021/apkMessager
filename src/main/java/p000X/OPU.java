package p000X;

import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class OPU extends C0RQ implements Function1 {
    public static final OPU A00 = new OPU();

    public OPU() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Map.Entry entry = (Map.Entry) obj;
        StringBuilder sbA13 = ECI.A13(entry);
        sbA13.append('\"');
        sbA13.append(AnonymousClass001.A0j(entry));
        sbA13.append("\":\"");
        sbA13.append(AnonymousClass001.A0i(entry));
        return AnonymousClass001.A0g(sbA13, '\"');
    }
}

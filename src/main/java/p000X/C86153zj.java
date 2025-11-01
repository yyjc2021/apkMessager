package p000X;

import com.google.common.collect.ImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import java.util.regex.Pattern;

/* renamed from: X.3zj */
/* loaded from: classes3.dex */
public final class C86153zj {
    public final C32051Xu A00 = (C32051Xu) C272118f.A01(98449);

    @NeverInline
    public C86153zj() {
    }

    @NeverInline
    public static Pattern A00(C86153zj c86153zj, String str) {
        return Pattern.compile(AbstractC10760Rg.A0k(Pattern.quote(c86153zj.A00.A01().AqX().toString()), "/(me|\\d+)", Pattern.quote(AbstractC10760Rg.A0Z("/", str))));
    }

    public static void A01(InterfaceC76523fT interfaceC76523fT, ImmutableMap.Builder builder) {
        builder.put(interfaceC76523fT.AZK().appendEncodedPath("method/logging.clientevent").build().toString(), "log");
        builder.put(interfaceC76523fT.AZK().toString(), "api");
        builder.put(interfaceC76523fT.AqX().toString(), "graph");
    }
}

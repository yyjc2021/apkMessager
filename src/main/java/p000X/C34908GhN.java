package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.platform.opengraph.server.PublishOpenGraphActionMethod$Params;
import com.facebook.platform.server.protocol.ProxiedAppMethodParams;
import java.util.ArrayList;

/* renamed from: X.GhN */
/* loaded from: classes7.dex */
public final class C34908GhN implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "PublishOpenGraphActionMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        PublishOpenGraphActionMethod$Params publishOpenGraphActionMethod$Params = (PublishOpenGraphActionMethod$Params) obj;
        C24750yX.A0G(publishOpenGraphActionMethod$Params, 0);
        String str = publishOpenGraphActionMethod$Params.A00;
        if (str == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (publishOpenGraphActionMethod$Params.A05 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (((ProxiedAppMethodParams) publishOpenGraphActionMethod$Params).A01 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (((ProxiedAppMethodParams) publishOpenGraphActionMethod$Params).A00 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        publishOpenGraphActionMethod$Params.A00(arrayListA0t);
        return new C864740u(C0RG.A01, "graphOpenGraphActionPublish", "POST", StringFormatUtil.formatStrLocaleSafe("me/%s", str), arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        C24750yX.A0G(c867842a, 1);
        if (c867842a.A01().A0G("id") == null) {
            return "";
        }
        AbstractC38141kx abstractC38141kxA0G = c867842a.A01().A0G("id");
        C24750yX.A0K(abstractC38141kxA0G, "null cannot be cast to non-null type com.fasterxml.jackson.databind.JsonNode");
        String strA0L = abstractC38141kxA0G.A0L();
        C24750yX.A0C(strA0L);
        return strA0L;
    }
}

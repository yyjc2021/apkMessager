package p000X;

import com.facebook.contacts.server.DeleteContactParams;
import java.util.ArrayList;

/* renamed from: X.8Mr */
/* loaded from: classes5.dex */
public final class C176658Mr implements InterfaceC93664a3 {
    public static final String __redex_internal_original_name = "DeleteContactMethod";

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ C864740u BAG(Object obj) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        return new C864740u(C0RG.A01, "deleteContact", "DELETE", ((DeleteContactParams) obj).A00.mGraphApiWriteId, arrayListA0t);
    }

    @Override // p000X.InterfaceC93664a3
    public /* bridge */ /* synthetic */ Object BAm(C867842a c867842a, Object obj) {
        c867842a.A03();
        return null;
    }
}

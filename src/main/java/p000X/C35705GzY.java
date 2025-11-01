package p000X;

import android.content.Context;
import android.net.Uri;

/* renamed from: X.GzY */
/* loaded from: classes7.dex */
public final class C35705GzY implements InterfaceC15950gF {
    @Override // p000X.InterfaceC15950gF
    public boolean Bd4(Context context, Uri uri) {
        C24750yX.A0I(uri, context);
        return new C15450fI(new C16070gR("android.intent.action.VIEW", 0, ECH.A04("extra_mdotme_source", "messenger_link_handler"))).Bd4(context, uri);
    }
}

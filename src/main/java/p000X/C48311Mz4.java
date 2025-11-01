package p000X;

import android.content.Context;
import java.util.HashMap;
import java.util.List;
import kotlin.Deprecated;

@Deprecated(message = "")
/* renamed from: X.Mz4 */
/* loaded from: classes9.dex */
public final class C48311Mz4 {
    public final Context A00 = C18N.A0D();
    public final HashMap ssoCredentialsEnvelopeMap = AnonymousClass001.A0w();

    @Deprecated(message = "")
    public C48311Mz4() {
    }

    @Deprecated(message = "")
    public final C57E A00(C56Y c56y) {
        List list;
        C58F c58f;
        if (!this.ssoCredentialsEnvelopeMap.containsKey(c56y) || (list = (List) this.ssoCredentialsEnvelopeMap.get(c56y)) == null || list.isEmpty() || (c58f = (C58F) AbstractC12100Xa.A0a(list, 0)) == null) {
            return null;
        }
        return c58f.A01;
    }
}

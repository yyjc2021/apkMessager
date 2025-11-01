package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import java.util.Iterator;

/* renamed from: X.Gf0, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34769Gf0 implements HMM {
    public String A00;

    @Override // p000X.HMM
    public Intent ACc(Context context, Bundle bundle) {
        try {
            String strReplaceAll = this.A00;
            Iterator itA0z = AnonymousClass001.A0z(bundle);
            while (itA0z.hasNext()) {
                String strA0h = AnonymousClass001.A0h(itA0z);
                String strA0k = AbstractC10760Rg.A0k("<", strA0h, ">");
                Object obj = bundle.get(strA0h);
                String string = obj == null ? null : obj.toString();
                if (string != null) {
                    strReplaceAll = strReplaceAll.replaceAll(strA0k, string);
                }
            }
            Intent intentA0C = AbstractC93734aB.A0C();
            intentA0C.setData(C0C4.A02(new AnonymousClass154(), strReplaceAll));
            return intentA0C;
        } catch (Exception e) {
            C18960nH.A0M("UriIntentBuilder", "MappedUriIntentBuilder.buildIntent failed: mUriTemplate=%s parameters=%s", e, this.A00, bundle, e);
            return null;
        }
    }
}

package p000X;

import android.content.Context;
import android.net.Uri;
import redex.C$StoreFenceHelper;

/* renamed from: X.FkU, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC33131FkU {
    public static final void A00(Context context, String str, String str2) {
        Uri uriA0G = AbstractC93734aB.A0G(AbstractC10760Rg.A0Z("smsto:", Uri.encode(str)));
        C35708Gzb c35708Gzb = new C35708Gzb();
        c35708Gzb.A00 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C24750yX.A0F(c35708Gzb.DJr(context, uriA0G));
        if (context.getPackageManager() == null) {
            throw AnonymousClass001.A0O();
        }
        if (!AbstractC165607oQ.A1a(r1.queryIntentActivities(r2, 65536))) {
            new C14550dm(c35708Gzb).Bd4(context, uriA0G);
        }
    }
}

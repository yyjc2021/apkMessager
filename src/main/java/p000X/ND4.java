package p000X;

import android.content.Context;
import android.content.res.Resources;
import java.util.HashSet;

/* loaded from: classes9.dex */
public final class ND4 {
    public final Resources A00;
    public final Context A01;

    public ND4() {
        Context contextA0D = C18N.A0D();
        this.A01 = contextA0D;
        this.A00 = contextA0D.getResources();
    }

    public static final N3O A00(ND4 nd4) throws Resources.NotFoundException {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        Resources resources = nd4.A00;
        return new N3O(AbstractC57470So1.A00(AbstractC93744aC.A0k(resources, 2132023021)), null, null, null, null, AbstractC93744aC.A0k(resources, 2132023022), null, null, null, null, null, null, AbstractC93744aC.A0k(resources, 2132023025), null, null, hashSetA0x);
    }
}

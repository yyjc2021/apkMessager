package p000X;

import android.location.Location;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mpe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47869Mpe {
    public List A00;

    public static C47869Mpe A00(Location location) {
        if (location == null) {
            throw AnonymousClass001.A0R("location can't be null");
        }
        ArrayList arrayListA15 = ECG.A15(location);
        C47869Mpe c47869Mpe = new C47869Mpe();
        c47869Mpe.A00 = Collections.unmodifiableList(arrayListA15);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c47869Mpe;
    }
}

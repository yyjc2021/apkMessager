package p000X;

import com.google.android.gms.common.api.Status;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* loaded from: classes9.dex */
public final class NDC {
    public static final Status A02 = new Status(8, "The connection to Google Play services was lost");
    public final Set A01 = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
    public final C47864MpZ A00 = new C47864MpZ(this);
}

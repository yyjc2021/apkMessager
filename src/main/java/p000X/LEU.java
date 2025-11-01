package p000X;

import android.content.ComponentName;
import java.util.List;

/* loaded from: classes9.dex */
public final class LEU {
    public final ComponentName A00;
    public final List A01;
    public final boolean A02;

    public LEU(ComponentName componentName, List list, boolean z) {
        this.A01 = list;
        this.A00 = componentName;
        this.A02 = z;
        if (list.isEmpty()) {
            throw AnonymousClass001.A0L("credentialOptions should not be empty");
        }
    }
}

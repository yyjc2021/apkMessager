package p000X;

import androidx.fragment.app.Fragment;

/* renamed from: X.JGk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40491JGk {
    public static final C39645IsZ A00(Fragment fragment) {
        C39645IsZ c39645IsZ;
        Fragment fragmentA0c = AbstractC36437HSs.A0c(fragment);
        if (!(fragmentA0c instanceof C39645IsZ) || (c39645IsZ = (C39645IsZ) fragmentA0c) == null) {
            throw AnonymousClass001.A0P("Parent fragment must be InspirationLauncherFragment");
        }
        return c39645IsZ;
    }
}

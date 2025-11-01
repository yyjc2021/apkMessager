package p000X;

import androidx.fragment.app.Fragment;

/* renamed from: X.JGn, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40494JGn {
    public static final C39647Isb A00(Fragment fragment) {
        C39647Isb c39647Isb;
        Fragment fragment2 = fragment.mParentFragment;
        if (!(fragment2 instanceof C39647Isb) || (c39647Isb = (C39647Isb) fragment2) == null) {
            throw AnonymousClass001.A0P("Parent fragment must be EditLauncherFragment");
        }
        return c39647Isb;
    }
}

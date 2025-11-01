package p000X;

import androidx.fragment.app.Fragment;

/* renamed from: X.JGj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40490JGj {
    public static final C39644IsY A00(Fragment fragment) {
        C39644IsY c39644IsY;
        Fragment fragment2 = fragment.mParentFragment;
        if (!(fragment2 instanceof C39644IsY) || (c39644IsY = (C39644IsY) fragment2) == null) {
            throw AnonymousClass001.A0P("Parent fragment must be CreationLaunchFragment");
        }
        return c39644IsY;
    }
}

package p000X;

import androidx.fragment.app.Fragment;

/* loaded from: classes8.dex */
public abstract class JHW {
    public static final C39638IsS A00(Fragment fragment) {
        C39638IsS c39638IsS;
        Fragment fragmentA0c = AbstractC36437HSs.A0c(fragment);
        if (!(fragmentA0c instanceof C39638IsS) || (c39638IsS = (C39638IsS) fragmentA0c) == null) {
            throw AnonymousClass001.A0P("Parent fragment must be NuxLauncherFragment");
        }
        return c39638IsS;
    }
}

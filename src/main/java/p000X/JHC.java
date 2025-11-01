package p000X;

import androidx.fragment.app.Fragment;

/* loaded from: classes8.dex */
public abstract class JHC {
    public static final C39639IsT A00(Fragment fragment) {
        C39639IsT c39639IsT;
        Fragment fragmentA0c = AbstractC36437HSs.A0c(fragment);
        if (!(fragmentA0c instanceof C39639IsT) || (c39639IsT = (C39639IsT) fragmentA0c) == null) {
            throw AnonymousClass001.A0P("Parent fragment must be PromptPiecePreviewLauncherFragment");
        }
        return c39639IsT;
    }
}

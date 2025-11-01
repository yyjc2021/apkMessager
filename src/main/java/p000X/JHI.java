package p000X;

import androidx.fragment.app.Fragment;

/* loaded from: classes8.dex */
public abstract class JHI {
    public static final C39635IsP A00(Fragment fragment) {
        C39635IsP c39635IsP;
        Fragment fragmentA0c = AbstractC36437HSs.A0c(fragment);
        if (!(fragmentA0c instanceof C39635IsP) || (c39635IsP = (C39635IsP) fragmentA0c) == null) {
            throw AnonymousClass001.A0P("Parent fragment must be DeterministicThreadAskMetaAiFragment");
        }
        return c39635IsP;
    }
}

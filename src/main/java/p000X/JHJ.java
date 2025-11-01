package p000X;

import androidx.fragment.app.Fragment;

/* loaded from: classes8.dex */
public abstract class JHJ {
    public static final C39641IsV A00(Fragment fragment) {
        C39641IsV c39641IsV;
        Fragment fragmentA0c = AbstractC36437HSs.A0c(fragment);
        if (!(fragmentA0c instanceof C39641IsV) || (c39641IsV = (C39641IsV) fragmentA0c) == null) {
            throw AnonymousClass001.A0P("Parent fragment must be ThreadPromptSheetFragment");
        }
        return c39641IsV;
    }
}

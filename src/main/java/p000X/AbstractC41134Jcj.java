package p000X;

import androidx.fragment.app.Fragment;
import com.meta.metaai.aistudio.home.model.AiStudioHomeParams;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Jcj, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41134Jcj {
    @NeverInline
    public static final C39640IsU A00(Fragment fragment) {
        C39640IsU c39640IsU;
        Fragment fragmentA0c = AbstractC36437HSs.A0c(fragment);
        if (!(fragmentA0c instanceof C39640IsU) || (c39640IsU = (C39640IsU) fragmentA0c) == null) {
            throw AnonymousClass001.A0P("Parent fragment must be AiStudioHomeLauncherFragment");
        }
        return c39640IsU;
    }

    public static AiStudioHomeParams A01(Fragment fragment) {
        return (AiStudioHomeParams) A00(fragment).A03.getValue();
    }
}

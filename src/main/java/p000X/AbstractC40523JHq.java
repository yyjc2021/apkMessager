package p000X;

import androidx.fragment.app.Fragment;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.JHq, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40523JHq {
    @NeverInline
    public static final C39652Isg A00(Fragment fragment) {
        C39652Isg c39652Isg;
        Fragment fragmentA0c = AbstractC36437HSs.A0c(fragment);
        if (!(fragmentA0c instanceof C39652Isg) || (c39652Isg = (C39652Isg) fragmentA0c) == null) {
            throw AnonymousClass001.A0P("Parent fragment must be WriteWithAIFragment");
        }
        return c39652Isg;
    }
}

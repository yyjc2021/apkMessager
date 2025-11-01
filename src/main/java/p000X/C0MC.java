package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.util.Set;

/* renamed from: X.0MC */
/* loaded from: classes.dex */
public abstract class C0MC {
    @NeverInline
    public static final C0GJ A04(Set set) {
        C0GJ c0gj = (C0GJ) set;
        c0gj.backing.A06();
        return c0gj.size() <= 0 ? C0GJ.A00 : c0gj;
    }
}

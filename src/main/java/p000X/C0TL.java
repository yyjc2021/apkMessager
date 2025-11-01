package p000X;

import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.0TL, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0TL {
    public final int A00;
    public final ColorStateList A01;
    public final Configuration A02;

    @NeverInline
    public C0TL(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
        this.A01 = colorStateList;
        this.A02 = configuration;
        this.A00 = AnonymousClass001.A00(theme);
    }
}

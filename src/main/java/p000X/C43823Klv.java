package p000X;

import android.graphics.drawable.Drawable;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Klv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43823Klv extends C0RQ implements Function1 {
    public static final C43823Klv A00 = new C43823Klv();

    public C43823Klv() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Object obj2 = (C7n7) obj;
        C24750yX.A0G(obj2, 0);
        if (!(obj2 instanceof Drawable)) {
            return "";
        }
        Drawable drawable = (Drawable) obj2;
        int iA01 = AbstractC22355AkG.A01(drawable);
        return C18N.A0x(Locale.US, "%dx%d", Arrays.copyOf(AnonymousClass001.A1a(Integer.valueOf(iA01), AbstractC36437HSs.A0C(drawable)), 2));
    }
}

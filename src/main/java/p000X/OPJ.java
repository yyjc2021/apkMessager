package p000X;

import android.content.res.Resources;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class OPJ extends C0RQ implements Function1 {
    public static final OPJ A00 = new OPJ();

    public OPJ() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Resources resources = (Resources) obj;
        C24750yX.A0G(resources, 0);
        return Boolean.valueOf(AnonymousClass001.A1P(resources.getConfiguration().uiMode & 48, 32));
    }
}

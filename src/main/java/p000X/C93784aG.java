package p000X;

import android.content.Context;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* renamed from: X.4aG */
/* loaded from: classes4.dex */
public final class C93784aG {
    public static final C23061AwO A00(Context context, E8Q e8q, MigColorScheme migColorScheme, List list) {
        C24750yX.A0G(migColorScheme, 1);
        C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
        AbstractC93754aD.A13(context);
        c23061AwO.A0Q(e8q, C0RG.A00, list, null);
        return c23061AwO;
    }

    public static final C23061AwO A01(Context context, E8Q e8q, MigColorScheme migColorScheme, List list, int i) {
        C24750yX.A0I(context, migColorScheme);
        int size = list.size();
        ArrayList arrayListA0u = AnonymousClass001.A0u(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayListA0u.add(Boolean.valueOf(AnonymousClass001.A1P(i2, i)));
        }
        C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
        AbstractC93754aD.A13(context);
        c23061AwO.A0Q(e8q, C0RG.A01, list, arrayListA0u);
        return c23061AwO;
    }

    public static final C23061AwO A02(Context context, MigColorScheme migColorScheme) {
        C24750yX.A0I(context, migColorScheme);
        return new C23061AwO(context, migColorScheme);
    }

    @Deprecated(message = "Use builder(Context, MigColorScheme)", replaceWith = @ReplaceWith(expression = "builder(context, colorScheme", imports = {}))
    public static final C37893Hzj A03(Context context, MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 1);
        return new C37893Hzj(new C5ER(context), migColorScheme.Ajy());
    }

    @NeverInline
    public final C23061AwO A04(Context context) {
        C24750yX.A0G(context, 0);
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
        C24750yX.A0I(context, migColorSchemeA0Y);
        return new C23061AwO(context, migColorSchemeA0Y);
    }

    @Deprecated(message = "Use builder(Context)", replaceWith = @ReplaceWith(expression = "builder(context)", imports = {}))
    public final C37893Hzj A05(Context context) {
        C24750yX.A0G(context, 0);
        return A03(context, AbstractC93754aD.A0Y(context));
    }
}

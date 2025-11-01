package p000X;

import android.content.Context;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.CaR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26256CaR {
    @NeverInline
    public static final String A00(Context context, EnumC25989CMj enumC25989CMj, String str) {
        return (enumC25989CMj == EnumC25989CMj.IS_PARODY_AND_ACKNOWLEDGED && str.startsWith(C18N.A0t(context, 2132034759))) ? AbstractC18130li.A0H(str, AbstractC10760Rg.A0Z(C18N.A0t(context, 2132034759), " \u2022 "), str) : str;
    }
}

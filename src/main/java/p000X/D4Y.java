package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class D4Y {
    public final Context A00;
    public final FbUserSession A01;
    public final C80113nm A02;
    public final C0X0 A03;
    public final MigColorScheme A04;

    public D4Y(Context context, C0X0 c0x0, FbUserSession fbUserSession, MigColorScheme migColorScheme, C80113nm c80113nm) {
        C18Q.A0W(context, fbUserSession, c80113nm);
        C24750yX.A0G(migColorScheme, 5);
        this.A00 = context;
        this.A01 = fbUserSession;
        this.A02 = c80113nm;
        this.A03 = c0x0;
        this.A04 = migColorScheme;
    }

    public static void A00(Context context, ImmutableList.Builder builder, int i, int i2) {
        String string = context.getString(i);
        C24750yX.A0C(string);
        builder.add((Object) new DQY(i2, string));
    }

    public final void A01(Function0 function0, Function1 function1, boolean z) {
        int i;
        int i2;
        C28211DQj c28211DQj = new C28211DQj(1, function1, this, z);
        C32799FcA c32799FcAA00 = AbstractC26520Cet.A00(this.A03);
        c32799FcAA00.A04 = this.A04;
        Context context = this.A00;
        ImmutableList.Builder builder = ImmutableList.builder();
        if (z) {
            A00(context, builder, 2132019659, 89);
            A00(context, builder, 2132019660, 90);
            i = 91;
            i2 = 2132019661;
        } else {
            A00(context, builder, 2132019654, 85);
            A00(context, builder, 2132019655, 86);
            A00(context, builder, 2132019656, 87);
            i = 88;
            i2 = 2132019657;
        }
        A00(context, builder, i2, i);
        A00(context, builder, 2132034768, 92);
        c32799FcAA00.A05 = C1C4.A01(builder);
        c32799FcAA00.A03 = c28211DQj;
        c32799FcAA00.A06 = context.getString(2132034767);
        c32799FcAA00.A00 = new GUU(function0, 8);
        new D5Q(c32799FcAA00).A03();
    }
}

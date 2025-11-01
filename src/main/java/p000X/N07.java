package p000X;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class N07 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ MMR A01;
    public final /* synthetic */ Function0 A02;
    public final /* synthetic */ Function1 A03;

    public N07(Context context, MMR mmr, Function0 function0, Function1 function1) {
        this.A00 = context;
        this.A01 = mmr;
        this.A02 = function0;
        this.A03 = function1;
    }

    public void A00(Throwable th) {
        String message = th.getMessage();
        if (message == null) {
            message = "Unknown error";
        }
        this.A03.invoke(message);
        NBY.A01.A02("BwPayPalLoginCookieController", "Error fetching PayPal login token", th, new Object[0]);
    }
}

package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes9.dex */
public final class MWO {
    public Context A00;

    public M8F A00(Handler handler, C33511cA c33511cA, C4H9 c4h9, InterfaceC881648u interfaceC881648u) {
        Preconditions.checkNotNull(c4h9);
        Preconditions.checkNotNull(interfaceC881648u);
        Context context = this.A00;
        HashSet hashSetA0x = AnonymousClass001.A0x();
        HashSet hashSetA0x2 = AnonymousClass001.A0x();
        C06A c06aA0E = ECF.A0E(0);
        C06A c06aA0E2 = ECF.A0E(0);
        GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.A00;
        L7I l7i = AbstractC47626MlV.A00;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        Looper mainLooper = context.getMainLooper();
        context.getPackageName();
        String strA0Y = AnonymousClass001.A0Y(context);
        C1ZW.A03(c4h9, "Listener must not be null");
        arrayListA0t.add(c4h9);
        C1ZW.A03(interfaceC881648u, "Listener must not be null");
        arrayListA0t2.add(interfaceC881648u);
        C1ZW.A03(c33511cA, "Api must not be null");
        AbstractC44815L6u.A1J(c33511cA, null, c06aA0E2, hashSetA0x2, hashSetA0x);
        if (handler != null) {
            mainLooper = handler.getLooper();
        }
        return AbstractC47419Mho.A00(context, mainLooper, googleApiAvailability, l7i, strA0Y, arrayListA0t, arrayListA0t2, c06aA0E, c06aA0E2, hashSetA0x, hashSetA0x2);
    }
}

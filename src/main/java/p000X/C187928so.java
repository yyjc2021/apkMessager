package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.sync.SyncInitializer;
import java.util.ArrayList;
import java.util.Arrays;

/* renamed from: X.8so, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C187928so implements InterfaceC09600Lq {

    /* renamed from: $t */
    public final int f543$t;
    public final Object A00;

    public C187928so(Object obj, int i) {
        this.f543$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC09600Lq
    public ArrayList Aty() {
        return this.f543$t != 0 ? AnonymousClass001.A0v(Arrays.asList(new IntentFilter(C18M.A00(67)))) : AbstractC16250gj.A1D(new IntentFilter("android.intent.action.SCREEN_ON"), new IntentFilter("android.intent.action.SCREEN_OFF"));
    }

    @Override // p000X.InterfaceC09600Lq
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        if (this.f543$t != 0) {
            SyncInitializer syncInitializer = (SyncInitializer) this.A00;
            C96584fj.A00(EnumC96604fl.NORMAL, syncInitializer.A00, "onLocaleChange", syncInitializer.A0B);
            return;
        }
        C24750yX.A0G(intent, 1);
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode == -2128145023) {
                if (action.equals("android.intent.action.SCREEN_OFF")) {
                    C8GY c8gy = (C8GY) this.A00;
                    C8GY.A01(c8gy.A00, c8gy, true);
                    return;
                }
                return;
            }
            if (iHashCode == -1454123155 && action.equals("android.intent.action.SCREEN_ON")) {
                C8GY c8gy2 = (C8GY) this.A00;
                C8GY.A01(c8gy2.A00, c8gy2, false);
            }
        }
    }
}

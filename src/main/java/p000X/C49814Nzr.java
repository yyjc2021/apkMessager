package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.ArrayList;

/* renamed from: X.Nzr */
/* loaded from: classes9.dex */
public final class C49814Nzr implements InterfaceC09600Lq {
    public final /* synthetic */ C95524de A00;

    public C49814Nzr(C95524de c95524de) {
        this.A00 = c95524de;
    }

    @Override // p000X.InterfaceC09600Lq
    public ArrayList Aty() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        arrayListA0t.add(new IntentFilter("com.facebook.fixie.action.FOA_FOREGROUND_EVENT"));
        arrayListA0t.add(new IntentFilter("com.facebook.fixie.action.FOA_BACKGROUND_EVENT"));
        return arrayListA0t;
    }

    @Override // p000X.InterfaceC09600Lq
    public void CO9(Context context, Intent intent, C0NL c0nl) {
        C95524de c95524de = this.A00;
        String stringExtra = intent.getStringExtra(AbstractC93724aA.A00(679));
        if ("com.facebook.orca".equals(stringExtra)) {
            return;
        }
        if (!AnonymousClass001.A1W("com.facebook.fixie.action.FOA_FOREGROUND_EVENT", intent)) {
            if (AnonymousClass001.A1W("com.facebook.fixie.action.FOA_BACKGROUND_EVENT", intent) && C95524de.A03(c95524de)) {
                C95524de.A02(c95524de);
                return;
            }
            return;
        }
        if (AbstractC44811L6q.A1Z(AbstractC93724aA.A00(566), intent) && C95524de.A04(c95524de)) {
            int intExtra = intent.getIntExtra(AbstractC93724aA.A00(768), -1);
            int intExtra2 = intent.getIntExtra(AbstractC93724aA.A00(767), -1);
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("memory boost for ");
            sbA0k.append(stringExtra);
            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            sbA0k.append(intExtra);
            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
            C00B.A00(AbstractC93734aB.A1A(sbA0k, intExtra2));
        }
    }
}

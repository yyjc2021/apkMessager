package p000X;

import android.os.Bundle;

/* renamed from: X.CaJ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26248CaJ {
    public static final B4J A00(C2ON c2on, boolean z, boolean z2, boolean z3, boolean z4) {
        B4J b4j = new B4J();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putBoolean("AiBotPickerBloksFragment.finish_activity_on_close", z);
        if (c2on != null) {
            AbstractC22364AkP.A0n(bundleA0G, c2on);
        }
        bundleA0G.putSerializable("AiBotPickerBloksFragment.force_dark_mode", Boolean.valueOf(z2));
        bundleA0G.putSerializable("AiBotPickerBloksFragment.is_tab_experience", Boolean.valueOf(z3));
        bundleA0G.putSerializable("AiBotPickerBloksFragment.is_launched_from_immersive_picker", Boolean.valueOf(z4));
        b4j.setArguments(bundleA0G);
        return b4j;
    }
}

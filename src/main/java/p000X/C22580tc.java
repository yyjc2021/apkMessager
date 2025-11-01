package p000X;

import android.content.Context;
import com.facebook.appperf.messagequeue.apps.M4aMessageQueueDoctorInitializer;
import java.io.File;

/* renamed from: X.0tc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C22580tc implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f15$t;
    public final Object A00;

    public C22580tc(Object obj, int i) {
        this.f15$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC12750aj
    public final Object get() {
        if (this.f15$t == 0) {
            return ((M4aMessageQueueDoctorInitializer) this.A00).A0B();
        }
        Context context = ((C056102c) this.A00).A04;
        String strA00 = AbstractC056202d.A00();
        if (strA00 == null) {
            strA00 = "default";
        }
        return new File(context.getDir("light_prefs", 0), strA00);
    }
}

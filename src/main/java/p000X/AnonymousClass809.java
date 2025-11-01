package p000X;

import android.content.Context;
import android.media.AudioManager;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.809 */
/* loaded from: classes5.dex */
public final class AnonymousClass809 {
    public final C273418w A00;
    public final C273418w A01;
    public final Context A02;
    public final C1Ae A03;

    public AnonymousClass809(C1Ae c1Ae) {
        this.A03 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        Context context = (Context) AbstractC272018e.A09(interfaceC76673fl, 66026);
        this.A02 = context;
        this.A00 = C27791Ba.A00(context, 131211);
        this.A01 = C273318u.A03(interfaceC76673fl, 98373);
    }

    @NeverInline
    public boolean A00() {
        return ((C51032No) this.A01.A00.get()).A00() && ((AudioManager) this.A00.A00.get()).getStreamVolume(1) > 0;
    }
}

package p000X;

import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import com.facebook.inject.FbInjector;

/* renamed from: X.4xx */
/* loaded from: classes4.dex */
public final class C105724xx {
    public int A00;
    public int A01;
    public final C0M4 A02;
    public final C0M4 A03;
    public final C105734xy A04;
    public final AudioManager A05;

    /* JADX WARN: Type inference failed for: r0v8, types: [X.4xy] */
    public C105724xx() {
        C18U c18u = FbInjector.A00;
        C24750yX.A0C(c18u);
        this.A02 = c18u;
        this.A03 = C273518x.A00(66885);
        C273418w c273418wA00 = C273318u.A00(16418);
        this.A01 = -1;
        this.A00 = -1;
        Object systemService = FbInjector.A02.getSystemService("audio");
        C24750yX.A0K(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.A05 = (AudioManager) systemService;
        final Handler handler = (Handler) c273418wA00.A00.get();
        this.A04 = new ContentObserver(handler) { // from class: X.4xy
            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                super.onChange(z);
                C105724xx c105724xx = this;
                int i = c105724xx.A00;
                C105724xx.A00(c105724xx);
                Integer num = C0RG.A0N;
                int i2 = c105724xx.A00;
                if (i < i2) {
                    num = C0RG.A00;
                } else if (i > i2) {
                    num = i2 == 0 ? C0RG.A0C : C0RG.A01;
                }
                if (num != num) {
                    C4GG it = ((C131276Fw) c105724xx.A03.get()).A0B().iterator();
                    C24750yX.A0C(it);
                    while (it.hasNext()) {
                        C167327sI c167327sIA04 = ((C167227rv) it.next()).A04();
                        if (c167327sIA04 != null) {
                            C24750yX.A0G(num, 0);
                            c167327sIA04.A0p.post(new AT4(c167327sIA04, num));
                        }
                    }
                }
            }
        };
        A00(this);
    }

    public static final void A00(C105724xx c105724xx) {
        AudioManager audioManager = c105724xx.A05;
        c105724xx.A01 = audioManager.getStreamVolume(3);
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        int i = streamMaxVolume == 0 ? 0 : (c105724xx.A01 * 100) / streamMaxVolume;
        c105724xx.A00 = i;
        C105744xz c105744xz = C105744xz.A02;
        Boolean boolValueOf = Boolean.valueOf(i <= 0);
        synchronized (c105744xz) {
            C105744xz.A00 = boolValueOf;
        }
    }
}

package p000X;

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.4eG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C95844eG extends AbstractC23570vN {
    public final Context A00;
    public final Handler A01;
    public final AtomicInteger A02;
    public final AtomicInteger A03;
    public final boolean A04;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C95844eG(C0LY c0ly) {
        boolean z;
        super(c0ly);
        this.A03 = new AtomicInteger(-1);
        this.A02 = new AtomicInteger(-1);
        this.A00 = ((C0K2) c0ly).A01;
        this.A01 = c0ly.Aav();
        if (AbstractC93734aB.A0T(this) != null) {
            AbstractC93764aE.A0g();
            z = C18N.A1X(C1CO.A08(), 36316787467497117L);
        }
        this.A04 = z;
    }

    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "AsyncAudioService";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        if (this.A04) {
            try {
                Context context = this.A00;
                AudioManager audioManager = (AudioManager) context.getSystemService("audio");
                if (audioManager != null) {
                    C152627By c152627By = new C152627By(this.A01);
                    c152627By.A00 = audioManager;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    context.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, c152627By);
                    AbstractC057302p.A01(new C50886OgN(this, 2));
                    AbstractC057302p.A00(context, "audio");
                }
            } catch (Throwable unused) {
            }
        }
    }
}

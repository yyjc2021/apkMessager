package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.push.fbpushtoken.UnregisterPushTokenParams;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OFU implements Runnable {
    public static final String __redex_internal_original_name = "FacebookPushServerRegistrar$2";
    public final /* synthetic */ EnumC32161Yh A00;
    public final /* synthetic */ C5JA A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ AtomicBoolean A04;

    public OFU(EnumC32161Yh enumC32161Yh, C5JA c5ja, String str, String str2, AtomicBoolean atomicBoolean) {
        this.A01 = c5ja;
        this.A03 = str;
        this.A02 = str2;
        this.A00 = enumC32161Yh;
        this.A04 = atomicBoolean;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.A03;
        UnregisterPushTokenParams unregisterPushTokenParams = new UnregisterPushTokenParams();
        unregisterPushTokenParams.A00 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        try {
            C5JA c5ja = this.A01;
            C1UK c1uk = (C1UK) c5ja.A0A.get();
            if (AnonymousClass001.A1U(AbstractC44810L6p.A0c(CallerContext.A09(C5JA.class, this.A02), AbstractC44810L6p.A0F(c5ja.A08), c1uk, unregisterPushTokenParams))) {
                ((C5J9) c5ja.A02.get()).A02(AbstractC47341MgV.A00(C0RG.A0C), str, this.A00.name());
                return;
            }
        } catch (Exception e) {
            C18960nH.A0H(AbstractC93724aA.A00(20), "Failed to run unregister method: ", e);
        }
        ((C5J9) this.A01.A02.get()).A02(AbstractC47341MgV.A00(C0RG.A0N), str, this.A00.name());
        this.A04.set(false);
    }
}

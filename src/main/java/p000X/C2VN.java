package p000X;

import com.facebook.msys.mca.Mailbox;

/* renamed from: X.2VN, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2VN extends AbstractRunnableC50869Og6 {
    public static final String __redex_internal_original_name = "Mailbox$5";
    public final /* synthetic */ Mailbox A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2VN(Mailbox mailbox) {
        super("setMailboxStateActive");
        this.A00 = mailbox;
    }

    @Override // java.lang.Runnable
    public void run() {
        C02M.A05("Mailbox.setStateActive.run", -1477820383);
        try {
            this.A00.setStateNative(0);
            C02M.A00(-1635939220);
        } catch (Throwable th) {
            C02M.A00(-898812772);
            throw th;
        }
    }
}

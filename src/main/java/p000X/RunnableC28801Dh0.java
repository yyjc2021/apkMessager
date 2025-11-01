package p000X;

import android.content.Context;

/* renamed from: X.Dh0, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28801Dh0 implements Runnable {
    public static final String __redex_internal_original_name = "EncryptedBackupsDeveloperOptions$showAlert$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C27382Cty A01;
    public final /* synthetic */ CharSequence A02;

    public RunnableC28801Dh0(Context context, C27382Cty c27382Cty, CharSequence charSequence) {
        this.A01 = c27382Cty;
        this.A00 = context;
        this.A02 = charSequence;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C23061AwO c23061AwOA04 = ((C93784aG) C273418w.A0D(this.A01.A0A)).A04(this.A00);
        c23061AwOA04.A0J(this.A02);
        c23061AwOA04.A04();
        c23061AwOA04.A0F(DialogInterfaceOnClickListenerC27903DCr.A00, "ok");
        c23061AwOA04.A03();
    }
}

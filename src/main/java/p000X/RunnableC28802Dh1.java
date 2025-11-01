package p000X;

import android.content.Context;

/* renamed from: X.Dh1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28802Dh1 implements Runnable {
    public static final String __redex_internal_original_name = "EncryptedBackupsDeveloperOptions$showResultInDialog$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C23229AzN A01;
    public final /* synthetic */ C27382Cty A02;

    public RunnableC28802Dh1(Context context, C23229AzN c23229AzN, C27382Cty c27382Cty) {
        this.A02 = c27382Cty;
        this.A00 = context;
        this.A01 = c23229AzN;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C93784aG c93784aG = (C93784aG) C273418w.A0D(this.A02.A0A);
        Context context = this.A00;
        C23061AwO c23061AwOA04 = c93784aG.A04(context);
        C23229AzN c23229AzN = this.A01;
        String str = c23229AzN.A00;
        String str2 = c23229AzN.A01;
        if (str2 == null) {
            str2 = "local";
        }
        c23061AwOA04.A0J(AbstractC10760Rg.A0x("recovery code:", str, " source:", str2));
        c23061AwOA04.A04();
        DDE.A00(c23061AwOA04, "copy", context, c23229AzN, 15);
        c23061AwOA04.A0E(DialogInterfaceOnClickListenerC27904DCs.A00, "ok");
        c23061AwOA04.A03();
    }
}

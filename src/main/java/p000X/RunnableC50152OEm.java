package p000X;

import android.content.Context;

/* renamed from: X.OEm, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50152OEm implements Runnable {
    public static final String __redex_internal_original_name = "MessageReactionMutationsHelper$handleSupportedException$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ MY7 A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public RunnableC50152OEm(Context context, MY7 my7, String str, String str2) {
        this.A01 = my7;
        this.A00 = context;
        this.A03 = str;
        this.A02 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C93784aG c93784aG = (C93784aG) C273418w.A0D(this.A01.A03);
        Context context = this.A00;
        C23061AwO c23061AwOA04 = c93784aG.A04(context);
        c23061AwOA04.A0P(this.A03);
        c23061AwOA04.A0J(this.A02);
        c23061AwOA04.A0G(DialogInterfaceOnClickListenerC48747NQt.A00, context.getString(2132021612));
        c23061AwOA04.A04();
        c23061AwOA04.A03();
    }
}

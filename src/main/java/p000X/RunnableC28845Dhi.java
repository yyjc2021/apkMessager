package p000X;

import android.content.res.Resources;

/* renamed from: X.Dhi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28845Dhi implements Runnable {
    public static final String __redex_internal_original_name = "SelectAvatarImageFragment$handleErrorState$1";
    public final /* synthetic */ HT8 A00;
    public final /* synthetic */ B5Y A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public RunnableC28845Dhi(HT8 ht8, B5Y b5y, String str, String str2) {
        this.A00 = ht8;
        this.A02 = str;
        this.A03 = str2;
        this.A01 = b5y;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        HT8 ht8 = this.A00;
        ht8.A0J(this.A02);
        ht8.A0P(this.A03);
        ht8.A04();
        ht8.A0F(DialogInterfaceOnClickListenerC27874DBo.A00, AbstractC93744aC.A05(this.A01).getString(2132018346));
        AbstractC22355AkG.A17(ht8);
    }
}

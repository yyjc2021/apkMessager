package p000X;

import android.content.Context;

/* loaded from: classes8.dex */
public final class KZY implements Runnable {
    public static final String __redex_internal_original_name = "ZeroNativeTemplateDialogController$10";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ L6X A01;
    public final /* synthetic */ C42024Ju1 A02;
    public final /* synthetic */ I7U A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ boolean A05;

    public KZY(Context context, L6X l6x, C42024Ju1 c42024Ju1, I7U i7u, String str, boolean z) {
        this.A02 = c42024Ju1;
        this.A00 = context;
        this.A03 = i7u;
        this.A05 = z;
        this.A01 = l6x;
        this.A04 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context = this.A00;
        C38393IJq c38393IJqA05 = C38677IUs.A05(AbstractC22352AkD.A0L(context));
        c38393IJqA05.A2P(AbstractC36438HSt.A0g(C18N.A0J((HT4) this.A03.A0O(I7T.class, -1812184760), I7S.class, -422593238, -476973279)));
        C38677IUs c38677IUsA2N = c38393IJqA05.A2N();
        C42024Ju1 c42024Ju1 = this.A02;
        boolean z = this.A05;
        L6X l6x = this.A01;
        C42024Ju1.A00(context, new DialogInterfaceOnCancelListenerC42078Jv7(l6x, c42024Ju1, 3), c38677IUsA2N, c42024Ju1, z);
        c42024Ju1.A07 = this.A04;
        if (l6x != null) {
            l6x.ARE(l6x.AuE());
        }
    }
}

package p000X;

import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;

/* renamed from: X.DiI, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28881DiI implements Runnable {
    public static final String __redex_internal_original_name = "UgcImmersiveEmbeddedThreadViewCreator$maybeCreateTextModeThread$1$runnable$1";
    public final /* synthetic */ ThreadKey A00;
    public final /* synthetic */ CZL A01;
    public final /* synthetic */ C34251de A02;
    public final /* synthetic */ Integer A03;
    public final /* synthetic */ boolean A04;

    public RunnableC28881DiI(ThreadKey threadKey, CZL czl, C34251de c34251de, Integer num, boolean z) {
        this.A01 = czl;
        this.A03 = num;
        this.A02 = c34251de;
        this.A00 = threadKey;
        this.A04 = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ad, code lost:
    
        if (r4 != false) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        CUR cur;
        boolean z;
        CZL czl = this.A01;
        if (!czl.A0B) {
            return;
        }
        C273418w.A0G(czl.A06);
        boolean zA1X = C18N.A1X(C1CO.A05(czl.A05), 72340211484922396L);
        C0X0 c0x0 = czl.A03;
        if (zA1X) {
            if (c0x0.A1S()) {
                return;
            }
            C0A7 c0a7 = new C0A7(c0x0);
            c0a7.A0F(R.anim._name_removed__res_0x7f010056, R.anim._name_removed__res_0x7f010057, R.anim._name_removed__res_0x7f010056, R.anim._name_removed__res_0x7f010057);
            int iIntValue = this.A03.intValue();
            C34251de c34251de = this.A02;
            C24750yX.A0K(c34251de, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
            c0a7.A0P(c34251de, iIntValue);
            c0a7.A06();
            czl.A0D = true;
            czl.A0C = true;
            cur = czl.A08;
            z = cur.A02.A0E;
            if (z) {
                zA1Z = this.A00.A14() ? false : AbstractC93754aD.A1Z(C273418w.A09(czl.A06), 36325471886072340L);
            }
            if (this.A04) {
                return;
            }
            if (!z || zA1Z) {
                AbstractC167517se.A02(cur.A04, FocusTextEvent.A03);
                return;
            }
            return;
        }
        C0A7 c0a72 = new C0A7(c0x0);
        c0a72.A0F(R.anim._name_removed__res_0x7f010056, R.anim._name_removed__res_0x7f010057, R.anim._name_removed__res_0x7f010056, R.anim._name_removed__res_0x7f010057);
        int iIntValue2 = this.A03.intValue();
        C34251de c34251de2 = this.A02;
        C24750yX.A0K(c34251de2, "null cannot be cast to non-null type androidx.fragment.app.Fragment");
        c0a72.A0P(c34251de2, iIntValue2);
        c0a72.A07();
        czl.A0D = true;
        czl.A0C = true;
        cur = czl.A08;
        z = cur.A02.A0E;
        AbstractC22357AkI.A0O(czl.A07).A08();
        if (this.A04) {
        }
    }
}

package p000X;

import android.content.res.Resources;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;

/* renamed from: X.8sd */
/* loaded from: classes5.dex */
public final class C187818sd implements C4KZ {

    /* renamed from: $t */
    public final int f535$t;
    public final Object A00;

    public C187818sd(Object obj, int i) {
        this.f535$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4KZ
    public void CRb() throws Resources.NotFoundException {
        int i = this.f535$t;
        Object obj = this.A00;
        switch (i) {
            case 0:
                C136036Zi c136036Zi = (C136036Zi) obj;
                if (c136036Zi.A0A) {
                    C136036Zi.A00(c136036Zi.A04, c136036Zi);
                    break;
                }
                break;
            case 1:
                C136016Zg c136016Zg = (C136016Zg) obj;
                if (c136016Zg.A08) {
                    C136016Zg.A02(c136016Zg);
                    break;
                }
                break;
            case 2:
                C136026Zh c136026Zh = (C136026Zh) obj;
                if (c136026Zh.A03) {
                    C136026Zh.A00(c136026Zh);
                    break;
                }
                break;
            case 3:
                UnopenedContentPillController unopenedContentPillController = (UnopenedContentPillController) obj;
                if (unopenedContentPillController.isVisible) {
                    unopenedContentPillController.show(unopenedContentPillController.unreadMessagesCollection);
                    break;
                }
                break;
            default:
                C136046Zj c136046Zj = (C136046Zj) obj;
                if (c136046Zj.A05) {
                    C136046Zj.A00(c136046Zj);
                    break;
                }
                break;
        }
    }
}

package p000X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.montageads.models.MontageAdsMediaInfo;
import com.facebook.messaging.business.montageads.models.SingleMontageAd;

/* renamed from: X.GjK, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35027GjK implements HQX {
    public int A00;
    public Context A01;
    public View A02;
    public FbUserSession A03;
    public C34107G5o A04;
    public float A05;
    public int A06;
    public int A07;
    public SingleMontageAd A08;
    public G5U A09;
    public boolean A0A;

    /* JADX WARN: Multi-variable type inference failed */
    private void A00(boolean z) {
        int i = z ? 0 : this.A07;
        int i2 = GQL.A01((GQL) C28231Dh.A01(this.A01, 101258)).A00 - i;
        float f = z ? 0.9f : this.A05;
        View view = this.A02;
        view.getLayoutParams().height = i2;
        view.setY(i);
        view.requestLayout();
        MontageAdsMediaInfo montageAdsMediaInfo = (MontageAdsMediaInfo) this.A08.A04.get(this.A06);
        view.setBackground(z ? new ColorDrawable(montageAdsMediaInfo.A00) : new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, montageAdsMediaInfo.A00}));
        view.setAlpha(f);
    }

    @Override // p000X.HQX
    public void BrI() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0045  */
    @Override // p000X.HQX
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Brn(C62082rd c62082rd, SingleMontageAd singleMontageAd, int i) {
        int i2;
        float f;
        this.A08 = singleMontageAd;
        this.A06 = i;
        Context context = this.A01;
        GQL gql = (GQL) C28231Dh.A01(context, 101258);
        FbUserSession fbUserSession = this.A03;
        View view = this.A02;
        this.A09 = gql.A03((View) view.getParent(), fbUserSession, this.A08, this.A06);
        if (!TextUtils.isEmpty(this.A08.A09)) {
            G5U g5u = this.A09;
            if (g5u.A08) {
                i2 = g5u.A03;
                this.A07 = i2;
                f = 1.0f;
            } else {
                if (((MontageAdsMediaInfo) this.A08.A04.get(this.A06)).A03 == null) {
                    view.setVisibility(8);
                    return;
                }
                GQL gql2 = (GQL) C28231Dh.A01(context, 101258);
                i2 = GQL.A01(gql2).A00 - gql2.A02;
                this.A07 = i2;
                f = 0.5f;
            }
        }
        this.A05 = f;
        this.A07 = i2 - this.A00;
        A00(false);
    }

    @Override // p000X.HQX
    public void CG1() {
    }

    @Override // p000X.HQX
    public void CKL(boolean z) {
        boolean z2 = this.A0A;
        boolean z3 = this.A04.A01;
        if (z2 != z3) {
            this.A0A = z3;
            A00(z3);
        }
    }
}

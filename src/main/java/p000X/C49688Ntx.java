package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import com.facebook.payments.cart.model.SimpleCartScreenConfig;
import com.facebook.widget.loadingindicator.LoadingIndicatorView;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Ntx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49688Ntx implements OYP {
    public final /* synthetic */ C45150LTe A00;

    public C49688Ntx(C45150LTe c45150LTe) {
        this.A00 = c45150LTe;
    }

    @Override // p000X.OYP
    public void Bx1() throws Resources.NotFoundException {
        C45150LTe.A04(this.A00);
    }

    @Override // p000X.OYP
    public void Bx2(SimpleCartScreenConfig simpleCartScreenConfig) {
        C45150LTe c45150LTe = this.A00;
        c45150LTe.A09 = simpleCartScreenConfig;
        if (!c45150LTe.A03.BRC()) {
            LoadingIndicatorView.A01(c45150LTe.A0C, C0RG.A0C, false);
        }
        C45150LTe.A05(c45150LTe);
    }

    @Override // p000X.OYP
    public void CSG() throws Resources.NotFoundException {
        C45150LTe.A04(this.A00);
    }

    @Override // p000X.OYP
    public void CSH(ImmutableList immutableList) {
        C45150LTe c45150LTe = this.A00;
        c45150LTe.A0D = immutableList;
        if (!c45150LTe.A03.BRC()) {
            LoadingIndicatorView.A01(c45150LTe.A0C, C0RG.A0C, false);
        }
        C45150LTe.A05(c45150LTe);
    }

    @Override // p000X.OYP
    public void Clk(Intent intent) {
        C45150LTe c45150LTe = this.A00;
        ND0 nd0 = c45150LTe.A04;
        AnonymousClass066.A00(c45150LTe.A02);
        C10E c10eA02 = nd0.A01.A02();
        Context context = nd0.A00;
        c10eA02.A0B(context, intent);
        Activity activityA07 = AbstractC44812L6r.A07(context);
        if (activityA07 != null) {
            activityA07.finish();
        }
    }
}

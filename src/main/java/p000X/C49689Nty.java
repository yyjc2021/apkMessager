package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.facebook.payments.cart.model.SimpleCartScreenConfig;
import com.facebook.widget.loadingindicator.LoadingIndicatorView;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Nty, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49689Nty implements OYP {
    public final /* synthetic */ LTF A00;

    public C49689Nty(LTF ltf) {
        this.A00 = ltf;
    }

    @Override // p000X.OYP
    public void Bx1() {
    }

    @Override // p000X.OYP
    public void Bx2(SimpleCartScreenConfig simpleCartScreenConfig) {
        LTF ltf = this.A00;
        ltf.A08 = simpleCartScreenConfig;
        LTF.A02(ltf);
        LTF.A01(ltf);
        if (ltf.A02.BRC()) {
            return;
        }
        LoadingIndicatorView.A01(ltf.A0B, C0RG.A0C, false);
    }

    @Override // p000X.OYP
    public void CSG() {
    }

    @Override // p000X.OYP
    public void CSH(ImmutableList immutableList) {
    }

    @Override // p000X.OYP
    public void Clk(Intent intent) {
        LTF ltf = this.A00;
        ND0 nd0 = ltf.A03;
        AnonymousClass066.A00(ltf.A01);
        C10E c10eA02 = nd0.A01.A02();
        Context context = nd0.A00;
        c10eA02.A0B(context, intent);
        Activity activityA07 = AbstractC44812L6r.A07(context);
        if (activityA07 != null) {
            activityA07.finish();
        }
    }
}

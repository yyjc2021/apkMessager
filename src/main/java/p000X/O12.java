package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;

/* loaded from: classes9.dex */
public final class O12 implements OV0 {

    /* renamed from: $t */
    public final int f2974$t;
    public final Object A00;
    public final Object A01;

    public O12(Object obj, Object obj2, int i) {
        this.f2974$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.OV0
    public void onBackPressed() {
        View.OnClickListener onClickListener;
        View view;
        Activity activity;
        switch (this.f2974$t) {
            case 0:
                activity = (Activity) this.A01;
                AbstractC1072652a.A00(activity);
                activity.onBackPressed();
                return;
            case 1:
            case 4:
            case 5:
            default:
                activity = (Activity) this.A01;
                activity.onBackPressed();
                return;
            case 2:
            case 3:
                activity = (Activity) this.A01;
                if (activity == null) {
                    return;
                }
                activity.onBackPressed();
                return;
            case 6:
                onClickListener = (View.OnClickListener) this.A00;
                view = new View((Context) this.A01);
                break;
            case 7:
                onClickListener = (View.OnClickListener) this.A00;
                view = ((C42691KHj) this.A01).A04;
                break;
        }
        onClickListener.onClick(view);
    }
}

package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import androidx.fragment.app.FragmentActivity;
import java.io.PrintWriter;

/* renamed from: X.0Wj */
/* loaded from: classes.dex */
public abstract class AbstractC11930Wj extends AbstractC09160Jf {
    public final Activity A00;
    public final Context A01;
    public final Handler A02;
    public final C0X0 A03;

    public abstract Object A04();

    public void A06(Intent intent, int i, Bundle bundle) {
        C24750yX.A0G(intent, 1);
        if (i != -1) {
            throw AnonymousClass001.A0P("Starting activity with a requestCode requires a FragmentActivity host");
        }
        this.A01.startActivity(intent, bundle);
    }

    public AbstractC11930Wj(Context context, Handler handler) {
        this.A00 = context instanceof Activity ? (Activity) context : null;
        this.A01 = context;
        this.A02 = handler;
        this.A03 = new C07K();
    }

    public LayoutInflater A03() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.A01);
        C24750yX.A0C(layoutInflaterFrom);
        return layoutInflaterFrom;
    }

    public void A05() {
    }

    public void A07(PrintWriter printWriter, String[] strArr) {
    }

    public boolean A08(String str) {
        return false;
    }

    public AbstractC11930Wj(FragmentActivity fragmentActivity) {
        Handler handler = new Handler();
        this.A00 = fragmentActivity;
        this.A01 = fragmentActivity;
        this.A02 = handler;
        this.A03 = new C07K();
    }
}

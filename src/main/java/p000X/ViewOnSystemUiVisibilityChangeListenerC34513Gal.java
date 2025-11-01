package p000X;

import android.view.View;
import com.facebook.base.activity.FbFragmentActivity;
import java.util.Iterator;

/* renamed from: X.Gal, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnSystemUiVisibilityChangeListenerC34513Gal implements View.OnSystemUiVisibilityChangeListener {

    /* renamed from: $t */
    public final int f1798$t;
    public final Object A00;

    public ViewOnSystemUiVisibilityChangeListenerC34513Gal(Object obj, int i) {
        this.f1798$t = i;
        this.A00 = obj;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public void onSystemUiVisibilityChange(int i) {
        if (this.f1798$t != 0) {
            FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) this.A00;
            if (i == 0) {
                fbFragmentActivity.getWindow().getDecorView().setSystemUiVisibility(5894);
                return;
            }
            return;
        }
        C30371EKd c30371EKd = (C30371EKd) this.A00;
        c30371EKd.A01 = AnonymousClass001.A1O(i & 2);
        Iterator it = c30371EKd.A03.iterator();
        while (it.hasNext()) {
            ((InterfaceC36298HMz) it.next()).CGi();
        }
    }
}

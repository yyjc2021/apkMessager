package p000X;

import android.widget.LinearLayout;
import java.util.LinkedHashMap;

/* renamed from: X.2yi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C65942yi extends LinearLayout {
    public C3MY A00;
    public C65952yj A01;
    public C65952yj A02;
    public LinkedHashMap A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    public final void A00() {
        this.A03.clear();
        C3MY c3my = new C3MY();
        this.A00 = c3my;
        this.A02.setText(c3my.A03(this.A04));
        if (getChildCount() > 2) {
            removeViewsInLayout(2, getChildCount() - 2);
        }
    }
}

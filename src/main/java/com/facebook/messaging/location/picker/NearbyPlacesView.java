package com.facebook.messaging.location.picker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStub;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import p000X.AbstractC07540Bh;
import p000X.C37506Hs1;
import p000X.C43961wV;
import p000X.InterfaceC55677Rme;
import p000X.QHZ;

/* loaded from: classes10.dex */
public class NearbyPlacesView extends CustomFrameLayout {
    public View A00;
    public RecyclerView A01;
    public InterfaceC55677Rme A02;
    public InterfaceC55677Rme A03;
    public C37506Hs1 A04;
    public QHZ A05;
    public C43961wV A06;

    public NearbyPlacesView(Context context) {
        super(context);
        A00();
    }

    private void A00() {
        A0T(C01932._name_removed__res_0x7f1e052d);
        this.A00 = AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0cc8);
        this.A01 = (RecyclerView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b0f53);
        this.A06 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b07d9));
    }

    public NearbyPlacesView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00();
    }

    public NearbyPlacesView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00();
    }
}

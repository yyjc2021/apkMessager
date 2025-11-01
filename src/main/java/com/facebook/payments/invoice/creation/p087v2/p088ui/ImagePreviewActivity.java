package com.facebook.payments.invoice.creation.p087v2.p088ui;

import android.os.Bundle;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import java.util.ArrayList;
import p000X.AbstractC36968HgI;
import p000X.AbstractC882949k;
import p000X.C37492Hrn;
import p000X.C51555OvN;
import p000X.K07;

/* loaded from: classes8.dex */
public class ImagePreviewActivity extends FbFragmentActivity {
    public int A00;
    public ImageView A01;
    public ImageView A02;
    public RecyclerView A03;
    public AbstractC36968HgI A04;
    public ArrayList A05;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        setContentView(C01932._name_removed__res_0x7f1e0299);
        this.A02 = (ImageView) A2e(R.id._name_removed__res_0x7f0b0d83);
        this.A01 = (ImageView) A2e(R.id._name_removed__res_0x7f0b0d84);
        K07.A01(this.A02, this, 20);
        K07.A01(this.A01, this, 21);
        RecyclerView recyclerView = (RecyclerView) A2e(R.id._name_removed__res_0x7f0b12c6);
        this.A03 = recyclerView;
        ArrayList arrayList = this.A05;
        if (arrayList != null) {
            C37492Hrn c37492Hrn = new C37492Hrn();
            c37492Hrn.A00 = arrayList;
            recyclerView.A19(c37492Hrn);
        }
        RecyclerView recyclerView2 = this.A03;
        recyclerView2.A0Y = true;
        C51555OvN c51555OvN = new C51555OvN();
        this.A04 = c51555OvN;
        c51555OvN.A04(recyclerView2);
        AbstractC882949k abstractC882949k = this.A03.A0K;
        if (abstractC882949k != null) {
            abstractC882949k.A1T(this.A00);
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A34(Bundle bundle) {
        super.A34(bundle);
        this.A05 = getIntent().getParcelableArrayListExtra("imageList");
        this.A00 = getIntent().getIntExtra("imagePos", 0);
    }
}

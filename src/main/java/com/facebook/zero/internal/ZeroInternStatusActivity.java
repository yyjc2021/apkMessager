package com.facebook.zero.internal;

import android.os.Bundle;
import androidx.viewpager.widget.ViewPager;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C37442Hqj;
import p000X.C667230a;
import p000X.EGU;
import p000X.InterfaceC12750aj;

/* loaded from: classes8.dex */
public class ZeroInternStatusActivity extends FbFragmentActivity {
    public ViewPager A00;
    public InterfaceC12750aj A01;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A01 = new EGU((Object) this, 44);
        setContentView(C01932._name_removed__res_0x7f1e0826);
        int i = 0;
        String[] strArr = {"normal", "dialtone"};
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int i2 = 0;
        do {
            String str = strArr[i2];
            C667230a c667230a = new C667230a();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("zero_token_type", str);
            c667230a.setArguments(bundleA0G);
            arrayListA0t.add(c667230a);
            i2++;
        } while (i2 < 2);
        ViewPager viewPager = (ViewPager) findViewById(R.id._name_removed__res_0x7f0b108c);
        this.A00 = viewPager;
        viewPager.A0T(new C37442Hqj(BH4(), this, arrayListA0t));
        InterfaceC12750aj interfaceC12750aj = this.A01;
        Preconditions.checkNotNull(interfaceC12750aj);
        Object obj = interfaceC12750aj.get();
        while (!strArr[i].equals(obj)) {
            i++;
            if (i >= 2) {
                return;
            }
        }
        this.A00.A0M(i);
    }
}

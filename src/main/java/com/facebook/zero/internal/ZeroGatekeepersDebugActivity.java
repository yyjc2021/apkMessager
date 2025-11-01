package com.facebook.zero.internal;

import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.widget.TextView;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.common.util.TriState;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C1A9;
import p000X.C271918d;
import p000X.C40701JOt;
import p000X.C50194OGc;

/* loaded from: classes2.dex */
public class ZeroGatekeepersDebugActivity extends FbFragmentActivity {
    public C0M4 A00;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = C271918d.A00(115233);
        setContentView(C01932._name_removed__res_0x7f1e0824);
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b18cd);
        C0M4 c0m4 = this.A00;
        Preconditions.checkNotNull(c0m4);
        C40701JOt c40701JOt = (C40701JOt) c0m4.get();
        TreeMap treeMap = new TreeMap();
        C0M4 c0m42 = c40701JOt.A00;
        treeMap.put("fb_app_zero_rating", ((C1A9) c0m42.get()).A03(22));
        treeMap.put("fb4a_allow_carrier_signal_on_wifi", ((C1A9) c0m42.get()).A03(21));
        TreeSet treeSet = new TreeSet(new C50194OGc(17));
        treeSet.addAll(treeMap.entrySet());
        Preconditions.checkNotNull(viewFindViewById);
        TextView textView = (TextView) viewFindViewById;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            Object key = entryA13.getKey();
            Object value = entryA13.getValue();
            sbA0k.append(StringFormatUtil.formatStrLocaleSafe("<font color=\"#%s\">%s</font>", value == TriState.YES ? "008000" : value == TriState.NO ? "e83c3c" : "000000", key));
            sbA0k.append("<br/>");
        }
        String string = sbA0k.toString();
        if (string == null) {
            string = "";
        }
        textView.setText(Html.fromHtml(string));
    }
}

package com.facebook.googleplay;

import android.content.Intent;
import android.net.Uri;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import java.util.Iterator;
import java.util.Set;
import p000X.AbstractC272018e;
import p000X.AbstractC29281Ij;
import p000X.AbstractServiceC44822L7e;
import p000X.AnonymousClass001;
import p000X.ECF;
import p000X.HMR;

/* loaded from: classes7.dex */
public class GooglePlayInstallRefererService extends AbstractServiceC44822L7e {
    public Set A00;

    public GooglePlayInstallRefererService() {
        super("GooglePlayInstallRefererService");
    }

    @Override // p000X.AbstractServiceC44822L7e
    public void A08() {
        this.A00 = AbstractC272018e.A0B(this, 362);
    }

    @Override // p000X.AbstractServiceC44822L7e
    public void A09(Intent intent) {
        if (intent != null) {
            String stringExtra = intent.getStringExtra("referrer");
            if (AbstractC29281Ij.A0A(stringExtra)) {
                return;
            }
            Uri uriBuild = new Uri.Builder().encodedQuery(Uri.decode(stringExtra)).build();
            ImmutableMap.Builder builderA15 = ECF.A15();
            Iterator<String> it = uriBuild.getQueryParameterNames().iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                String queryParameter = uriBuild.getQueryParameter(strA0h);
                if (queryParameter != null) {
                    builderA15.put(strA0h, queryParameter);
                }
            }
            ImmutableMap immutableMapBuild = builderA15.build();
            Set set = this.A00;
            Preconditions.checkNotNull(set);
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                ((HMR) it2.next()).CjL(immutableMapBuild);
            }
        }
    }
}

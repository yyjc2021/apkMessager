package com.facebook.messaging.dma.intenthandler;

import android.os.Bundle;
import com.facebook.base.activity.FbFragmentActivity;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000X.AbstractC165637oT;
import p000X.AbstractC22356AkH;
import p000X.AbstractC40364JBh;
import p000X.AbstractC48942Ndm;
import p000X.AnonymousClass001;
import p000X.BT6;
import p000X.BTE;
import p000X.C05A;
import p000X.C18N;
import p000X.C48944Ndo;
import p000X.HXU;
import p000X.HYA;
import p000X.LFO;

/* loaded from: classes9.dex */
public final class MsplitContactImportLauncherActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        Bundle bundleA0B = AbstractC22356AkH.A0B(this);
        String strValueOf = String.valueOf(bundleA0B != null ? bundleA0B.get("nonce") : null);
        Bundle bundleA0B2 = AbstractC22356AkH.A0B(this);
        Map mapA0D = C05A.A0D(C18N.A17("nonce", strValueOf), C18N.A17("zippy_db_id", String.valueOf(bundleA0B2 != null ? bundleA0B2.get("msplit_zippy_id") : null)));
        LinkedHashMap linkedHashMapA10 = C18N.A10();
        if (AbstractC165637oT.A09(linkedHashMapA10, mapA0D) < 0) {
            throw AnonymousClass001.A0P("Missing required params");
        }
        LinkedHashMap linkedHashMapA102 = C18N.A10();
        Iterator itA10 = AnonymousClass001.A10(linkedHashMapA10);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            AbstractC165637oT.A1R(entryA13.getKey(), linkedHashMapA102, entryA13, AbstractC48942Ndm.A00);
        }
        C48944Ndo c48944Ndo = new C48944Ndo(true, "com.bloks.www.messenger.msplit.import_contact.bottom_sheet", null, C05A.A0A(linkedHashMapA10), linkedHashMapA102, 719983200, 0L, true);
        HYA hyaA00 = AbstractC40364JBh.A00(this, null, true);
        HXU.A00(this);
        c48944Ndo.A01(this, new LFO(new BTE((BT6) null, (String) null, (String) null, (List) null, true), null, null, null, null, false), hyaA00);
        finish();
    }
}

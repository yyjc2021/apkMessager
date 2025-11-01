package com.facebook.messaging.payments.plugins.invoicecreation.banner;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.HashMap;
import p000X.AbstractC104534v3;
import p000X.AbstractC165637oT;
import p000X.AbstractC22363AkO;
import p000X.AbstractC44810L6p;
import p000X.AbstractC44811L6q;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C18O;
import p000X.C271818c;
import p000X.C45090LOh;
import p000X.C62112rg;
import p000X.EnumC56835SXy;
import p000X.MKI;

/* loaded from: classes9.dex */
public final class InvoiceCreationBanner {
    public ListenableFuture A00;
    public final C0M4 A01 = C271818c.A00(115351);

    public static void A00(FbUserSession fbUserSession, ThreadKey threadKey, InvoiceCreationBanner invoiceCreationBanner, String str, String str2, String str3) {
        HashMap mapA0w = AnonymousClass001.A0w();
        if (str3 != null) {
            mapA0w.put("flow_step", str3);
        }
        invoiceCreationBanner.A01.get();
        long jA0w = threadKey.A0w();
        AbstractC165637oT.A11(0, fbUserSession, str, str2);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "user_click_p2mthreadbanner_atomic");
        C45090LOh c45090LOh = new C45090LOh();
        AbstractC44810L6p.A1B(c45090LOh, str);
        Long lValueOf = Long.valueOf(jA0w);
        c45090LOh.A06("thread_id", lValueOf);
        c45090LOh.A06("seller_id", lValueOf);
        c45090LOh.A07("target_name", str2);
        c45090LOh.A01(MKI.MESSENGER, "app_platform");
        c45090LOh.A07("country", "TH");
        c62112rgA0A.isSampled();
        AbstractC93734aB.A1L(c62112rgA0A, AbstractC104534v3.A01());
        AbstractC22363AkO.A15(EnumC56835SXy.A0L, c45090LOh, c62112rgA0A);
        AbstractC44811L6q.A0y(c62112rgA0A, mapA0w);
    }
}

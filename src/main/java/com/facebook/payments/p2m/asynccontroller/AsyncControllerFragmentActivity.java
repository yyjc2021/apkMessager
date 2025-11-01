package com.facebook.payments.p2m.asynccontroller;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.google.gson.Gson;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;
import p000X.AbstractC165637oT;
import p000X.AbstractC18180ln;
import p000X.AbstractC22361AkM;
import p000X.AbstractC44889LAi;
import p000X.AbstractC76793hO;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C05A;
import p000X.C0RU;
import p000X.C18N;
import p000X.C34594Gc5;
import p000X.C49944O5d;
import p000X.DialogInterfaceC37358Hog;
import p000X.HT8;
import p000X.LAo;
import p000X.MEF;

/* loaded from: classes9.dex */
public final class AsyncControllerFragmentActivity extends FbFragmentActivity {
    public DialogInterfaceC37358Hog A00;
    public FbUserSession A01;

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        this.A01 = fbUserSessionA0B;
        if (fbUserSessionA0B == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        LAo lAoA00 = AbstractC44889LAi.A00(this, fbUserSessionA0B);
        String stringExtra = getIntent().getStringExtra("action_type");
        if (stringExtra != null) {
            String stringExtra2 = getIntent().getStringExtra("entry_point");
            String stringExtra3 = getIntent().getStringExtra("target_id");
            Long lA0g = stringExtra3 != null ? AbstractC18180ln.A0g(stringExtra3) : null;
            Gson gson = new Gson();
            String stringExtra4 = getIntent().getStringExtra("extra_data");
            Map mapA0E = C05A.A0E();
            if (stringExtra4 != null) {
                mapA0E = (Map) gson.A07(stringExtra4, new MEF().type);
            }
            C49944O5d c49944O5d = new C49944O5d(this, 2);
            lAoA00.A01().A00(new C34594Gc5(this, 3));
            String strA0t = C18N.A0t(this, 2132023201);
            DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = this.A00;
            if (dialogInterfaceC37358HogA0L == null) {
                HT8 ht8 = new HT8(this);
                ht8.A0K(false);
                ht8.A0J(strA0t);
                dialogInterfaceC37358HogA0L = ht8.A0L();
                this.A00 = dialogInterfaceC37358HogA0L;
            }
            if (dialogInterfaceC37358HogA0L != null) {
                try {
                    dialogInterfaceC37358HogA0L.show();
                } catch (Exception unused) {
                }
            }
            HashMap mapA0w = AnonymousClass001.A0w();
            HashMap mapA0w2 = AnonymousClass001.A0w();
            BitSet bitSetA1D = AbstractC93734aB.A1D(1);
            mapA0w.put("action_type", stringExtra);
            bitSetA1D.set(0);
            if (mapA0E != null && !mapA0E.isEmpty()) {
                mapA0w.put("extra_data", mapA0E);
            }
            if (lA0g != null) {
                AbstractC93734aB.A1T("target_id", mapA0w, lA0g.longValue());
            }
            if (stringExtra2 != null) {
                mapA0w.put("entry_point", stringExtra2);
            }
            if (bitSetA1D.nextClearBit(0) < 1) {
                throw AnonymousClass001.A0P("Missing Required Props");
            }
            AbstractC165637oT.A0s(c49944O5d, AbstractC76793hO.A00(60), mapA0w, mapA0w2).A00(this, lAoA00);
        }
    }
}

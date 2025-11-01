package p000X;

import android.os.Bundle;

/* renamed from: X.CeE, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26479CeE {
    public static final void A00(InterfaceC875145m interfaceC875145m, BQR bqr) {
        C24750yX.A0G(interfaceC875145m, 2);
        B57 b57 = new B57();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("prompt_response_id", bqr.A04);
        bundleA0G.putString("prompt_response_text", bqr.A03);
        bundleA0G.putString("prompt_author_name", bqr.A06);
        bundleA0G.putString("prompt_author_profile_pic_url", bqr.A05);
        b57.setArguments(bundleA0G);
        interfaceC875145m.DA5(b57, B57.__redex_internal_original_name);
    }
}

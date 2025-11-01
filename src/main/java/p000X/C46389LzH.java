package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.bwpclientauthmanager.AuthenticationActivity;
import com.facebook.bwpclientauthmanager.SingleEntryPointAuthenticationActivity;

/* renamed from: X.LzH */
/* loaded from: classes9.dex */
public final class C46389LzH extends AbstractC27805D5f {
    public final /* synthetic */ SingleEntryPointAuthenticationActivity A00;
    public final /* synthetic */ SingleEntryPointAuthenticationActivity A01;
    public final /* synthetic */ String A02;

    public C46389LzH(SingleEntryPointAuthenticationActivity singleEntryPointAuthenticationActivity, SingleEntryPointAuthenticationActivity singleEntryPointAuthenticationActivity2, String str) {
        this.A01 = singleEntryPointAuthenticationActivity;
        this.A02 = str;
        this.A00 = singleEntryPointAuthenticationActivity2;
    }

    @Override // p000X.AbstractC27805D5f
    public void A02() {
        SingleEntryPointAuthenticationActivity singleEntryPointAuthenticationActivity = this.A01;
        String str = this.A02;
        C24750yX.A0F(str);
        C24750yX.A0G(str, 0);
        Intent intentA0E = C18N.A0E(singleEntryPointAuthenticationActivity, AuthenticationActivity.class);
        Bundle bundle = new Bundle(0);
        bundle.putString("entry_point", "universal_link");
        bundle.putString("experience_id", str);
        intentA0E.putExtra("iab_session_params", bundle);
        AbstractC10200Or.A09(singleEntryPointAuthenticationActivity, intentA0E);
    }

    @Override // p000X.AbstractC27805D5f
    public void A04() {
        NN8.A01(this.A00, C0RG.A00);
    }

    @Override // p000X.AbstractC27805D5f
    public void A06() {
        NN8.A01(this.A00, C0RG.A01);
    }
}

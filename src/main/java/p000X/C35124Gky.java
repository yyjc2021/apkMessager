package p000X;

import android.os.Bundle;
import com.facebook.messaging.graph.contactmanagement.AllContactsActivity;
import com.facebook.orca.R;

/* renamed from: X.Gky, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35124Gky implements InterfaceC36344HOv {
    public final /* synthetic */ AllContactsActivity A00;

    public C35124Gky(AllContactsActivity allContactsActivity) {
        this.A00 = allContactsActivity;
    }

    @Override // p000X.InterfaceC36344HOv
    public void ARw() {
        C0A7 c0a7A0F = AbstractC22357AkI.A0F(this.A00);
        C34291di c34291di = new C34291di();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putInt(C18M.A00(1380), 2132032672);
        bundleA0G.putString("thread_nav_trigger", "icon_contact_search");
        c34291di.setArguments(bundleA0G);
        String strA00 = C18M.A00(2101);
        c0a7A0F.A0S(c34291di, strA00, R.id._name_removed__res_0x7f0b08fa);
        c0a7A0F.A0X(strA00);
        c0a7A0F.A06();
    }

    @Override // p000X.InterfaceC36344HOv
    public void ASn() {
        super/*com.facebook.base.activity.FbFragmentActivity*/.onBackPressed();
    }
}

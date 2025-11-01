package p000X;

import android.os.Bundle;
import android.view.View;

/* renamed from: X.DEo, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ViewOnClickListenerC27915DEo implements View.OnClickListener {
    public final /* synthetic */ String A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ boolean A02;
    public final /* synthetic */ boolean A03;

    public ViewOnClickListenerC27915DEo(String str, String str2, boolean z, boolean z2) {
        this.A01 = str;
        this.A00 = str2;
        this.A02 = z;
        this.A03 = z2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int iA05 = C0DX.A05(1035270213);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        String str = this.A01;
        String str2 = this.A00;
        boolean z = this.A02;
        boolean z2 = this.A03;
        C24750yX.A0G(interfaceC875145mA00, 0);
        if (interfaceC875145mA00.Baj()) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putString("other_participant_name", str);
            bundleA0G.putString(AbstractC93724aA.A00(139), str2);
            bundleA0G.putBoolean("is_calling_permitted", z);
            bundleA0G.putBoolean("is_current_user_seller", z2);
            C25703C6a c25703C6a = new C25703C6a();
            c25703C6a.setArguments(bundleA0G);
            interfaceC875145mA00.DA5(c25703C6a, "marketplace_calling_fragment_content_tag");
        }
        C0DX.A0B(-1723088885, iA05);
    }
}

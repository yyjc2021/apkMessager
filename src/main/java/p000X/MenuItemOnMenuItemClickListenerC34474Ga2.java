package p000X;

import android.content.Context;
import android.view.MenuItem;
import com.facebook.messaging.threadlist.multiselect.plugins.folder.multiselectmenuitem.MultiSelectMenuItemImplementation;
import com.facebook.messaging.users.displayname.ChangeDisplayNameSettingsActivity;

/* renamed from: X.Ga2 */
/* loaded from: classes7.dex */
public final class MenuItemOnMenuItemClickListenerC34474Ga2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: $t */
    public final int f1779$t;
    public final Object A00;

    public MenuItemOnMenuItemClickListenerC34474Ga2(Object obj, int i) {
        this.f1779$t = i;
        this.A00 = obj;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        switch (this.f1779$t) {
            case 0:
                EW4 ew4 = (EW4) this.A00;
                EW4.A0A(ew4, true);
                EW4.A07(ew4);
                break;
            case 1:
                EW4 ew42 = (EW4) this.A00;
                C52W c52w = (C52W) ew42.A0W.get();
                N3P n3p = new N3P();
                n3p.A00(ew42.requireContext());
                ECK.A1S(n3p, c52w, FN1.A0i);
                break;
            case 2:
                EW4.A06((EW4) this.A00);
                break;
            case 3:
                MultiSelectMenuItemImplementation multiSelectMenuItemImplementation = (MultiSelectMenuItemImplementation) this.A00;
                EnumC28011By enumC28011By = multiSelectMenuItemImplementation.A02;
                C24750yX.A0G(enumC28011By, 1);
                B0O b0o = new B0O();
                AbstractC22352AkD.A1A(EnumC81693qi.A1e, b0o);
                C30440ENe.A02(b0o, enumC28011By);
                AbstractC35411fv.A02(multiSelectMenuItemImplementation.A00, true);
                break;
            case 4:
                C32765FbB c32765FbB = (C32765FbB) this.A00;
                GPW.A01((GPW) C273418w.A0D(c32765FbB.A03), "launch_edit_profile_picture_flow");
                C34141G8s c34141G8s = c32765FbB.A04;
                if (c34141G8s != null) {
                    c34141G8s.A00();
                    break;
                }
                break;
            default:
                C32765FbB c32765FbB2 = (C32765FbB) this.A00;
                GPW.A01((GPW) C273418w.A0D(c32765FbB2.A03), "launch_edit_name_flow");
                Context context = c32765FbB2.A00;
                AbstractC22359AkK.A16(context, C18N.A0E(context, ChangeDisplayNameSettingsActivity.class));
                break;
        }
        return true;
    }
}

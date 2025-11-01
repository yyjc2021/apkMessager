package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewStub;
import android.view.inputmethod.InputMethodManager;
import android.widget.LinearLayout;
import com.facebook.messaging.rtc.incall.impl.active.drawer.p064ui.sheet.DrawerBehavior;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;

/* renamed from: X.8zX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C191348zX extends LinearLayout {
    public View A00;
    public LinearLayout A01;
    public C43961wV A02;
    public final View.OnClickListener A03;
    public final InterfaceC22286Aj6 A04;
    public final DrawerBehavior A05;
    public final boolean A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C191348zX(Context context, InterfaceC22286Aj6 interfaceC22286Aj6, DrawerBehavior drawerBehavior) {
        super(context, null);
        C24750yX.A0G(context, 1);
        this.A05 = drawerBehavior;
        this.A06 = true;
        this.A04 = interfaceC22286Aj6;
        this.A03 = A8B.A00(this, 35);
        View.inflate(context, C01932._name_removed__res_0x7f1e0043, this);
        setOrientation(1);
        if (this.A06) {
            setBackgroundResource(C01903.active_drawer_sheet_background);
        }
        View viewRequireViewById = requireViewById(R.id._name_removed__res_0x7f0b0723);
        C24750yX.A0C(viewRequireViewById);
        Drawable drawable = context.getDrawable(C01903.active_drawer_sheet_drag_bar_background);
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(context, 66204);
        viewRequireViewById.setBackground(drawable);
        viewRequireViewById.setBackgroundTintList(ColorStateList.valueOf(migColorScheme.Aqs()));
        viewRequireViewById.setOnClickListener(this.A03);
        viewRequireViewById.setContentDescription(getResources().getString(2132021856));
        this.A00 = viewRequireViewById;
        LinearLayout linearLayout = (LinearLayout) requireViewById(R.id._name_removed__res_0x7f0b0724);
        this.A01 = linearLayout;
        InterfaceC22286Aj6 interfaceC22286Aj62 = this.A04;
        if (interfaceC22286Aj62 != null && (interfaceC22286Aj62 instanceof C9R8) && linearLayout != null) {
            linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        }
        View viewRequireViewById2 = requireViewById(R.id._name_removed__res_0x7f0b0728);
        if (viewRequireViewById2 == null) {
            C24750yX.A0K(viewRequireViewById2, "null cannot be cast to non-null type android.view.ViewStub");
            throw C0RU.createAndThrow();
        }
        this.A02 = C43961wV.A00((ViewStub) viewRequireViewById2);
        C2KC.A01(viewRequireViewById, C0RG.A01);
    }

    public InterfaceC22286Aj6 A00() {
        return this instanceof C176098Jy ? ((C176098Jy) this).A00.A02 : this instanceof C9RD ? ((C9RD) this).A00.A00 : this.A04;
    }

    public final void A01() {
        DrawerBehavior drawerBehavior = this.A05;
        if (drawerBehavior.A0C) {
            drawerBehavior.A05(0);
            Object systemService = getContext().getSystemService("input_method");
            C24750yX.A0K(systemService, AbstractC22351AkC.A00(3));
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (getWindowToken() != null) {
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            }
        }
    }
}

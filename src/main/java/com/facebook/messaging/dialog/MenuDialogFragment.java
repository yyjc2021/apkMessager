package com.facebook.messaging.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import p000X.AbstractC272018e;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0X0;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C21250AEf;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C4GG;
import p000X.C93784aG;
import p000X.DialogInterfaceC37358Hog;
import p000X.InterfaceC21950Ad9;

/* loaded from: classes4.dex */
public class MenuDialogFragment extends AbstractC48312Ay {
    public float A00 = -1.0f;
    public DialogInterface.OnDismissListener A01;
    public InterfaceC21950Ad9 A02;
    public MenuDialogParams A03;
    public C93784aG A04;

    public static MenuDialogFragment A06(MenuDialogParams menuDialogParams) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("menu_dialog_params", menuDialogParams);
        MenuDialogFragment menuDialogFragment = new MenuDialogFragment();
        menuDialogFragment.setArguments(bundleA0G);
        return menuDialogFragment;
    }

    @Override // p000X.C09Z
    public void A0x(C0X0 c0x0, String str) {
        try {
            super.A0x(c0x0, str);
        } catch (IllegalStateException e) {
            C18960nH.A0H("MenuDialogFragment", "show() called at a bad point in the lifecycle", e);
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            bundle2.setClassLoader(MenuDialogParams.class.getClassLoader());
            this.A03 = (MenuDialogParams) bundle2.getParcelable("menu_dialog_params");
        }
        MenuDialogParams menuDialogParams = this.A03;
        Preconditions.checkNotNull(menuDialogParams);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C4GG it = menuDialogParams.A01.iterator();
        while (it.hasNext()) {
            MenuDialogItem menuDialogItem = (MenuDialogItem) it.next();
            int i = menuDialogItem.A03;
            arrayListA0t.add(i == 0 ? menuDialogItem.A06.toString() : getString(i));
        }
        Context context = getContext();
        C21250AEf c21250AEf = new C21250AEf(this, menuDialogParams);
        C24750yX.A0G(context, 0);
        C23061AwO c23061AwOA00 = C93784aG.A00(context, c21250AEf, AbstractC93754aD.A0Y(context), arrayListA0t);
        int i2 = menuDialogParams.A00;
        String str = menuDialogParams.A03;
        if (i2 == 0) {
            Preconditions.checkNotNull(str);
            c23061AwOA00.A0P(str);
        } else {
            c23061AwOA00.A0M(i2);
        }
        DialogInterfaceC37358Hog dialogInterfaceC37358HogA03 = c23061AwOA00.A03();
        if (this.A00 != -1.0f && dialogInterfaceC37358HogA03.getWindow() != null) {
            dialogInterfaceC37358HogA03.getWindow().setDimAmount(this.A00);
        }
        return dialogInterfaceC37358HogA03;
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        DialogInterface.OnDismissListener onDismissListener = this.A01;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1688429571);
        super.onCreate(bundle);
        this.A04 = (C93784aG) AbstractC272018e.A05(68401);
        C0DX.A08(1390236135, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1923843647);
        super.onPause();
        MenuDialogParams menuDialogParams = this.A03;
        if (menuDialogParams != null && menuDialogParams.A04) {
            A10();
        }
        C0DX.A08(-465342384, iA02);
    }
}

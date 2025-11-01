package com.facebook.messaging.business.informationidentify.p031ui;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import p000X.AbstractC44814L6t;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93744aC;
import p000X.C0M4;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C47752Mnb;
import p000X.DialogInterfaceOnClickListenerC48749NQv;
import p000X.ECF;

/* loaded from: classes9.dex */
public class PIICancelFormConfirmationDialogFragment extends AbstractC48312Ay {
    public C47752Mnb A00;
    public C0M4 A01;
    public final C0M4 A02 = AbstractC44814L6t.A0J(this);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        this.A01 = C271918d.A00(68401);
        Bundle bundle2 = this.mArguments;
        String string = bundle2 != null ? bundle2.getString("business_name") : "";
        Resources resourcesA05 = AbstractC93744aC.A05(this);
        this.A01.get();
        Context context = getContext();
        MigColorScheme migColorSchemeA0v = ECF.A0v(this.A02);
        C24750yX.A0I(context, migColorSchemeA0v);
        C23061AwO c23061AwO = new C23061AwO(context, migColorSchemeA0v);
        c23061AwO.A0P(resourcesA05.getString(2132030488));
        c23061AwO.A0J(AbstractC93744aC.A0l(resourcesA05, string, 2132030485));
        DialogInterfaceOnClickListenerC48749NQv.A02(c23061AwO, this, 18, 2132030487);
        c23061AwO.A0B(DialogInterfaceOnClickListenerC48749NQv.A01(this, 19), 2132030486);
        return c23061AwO.A0L();
    }
}

package com.facebook.messaging.groups.create.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0A8;
import p000X.C0X0;
import p000X.C18N;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.DDE;
import p000X.InterfaceC30069E7g;

/* loaded from: classes6.dex */
public final class CreateGroupWithoutBlockersDialog extends AbstractC48312Ay {
    public InterfaceC30069E7g A00;
    public ArrayList A01;

    public static final void A06(C0X0 c0x0, InterfaceC30069E7g interfaceC30069E7g, ImmutableList immutableList) {
        C24750yX.A0G(c0x0, 0);
        if (C0A8.A01(c0x0) && c0x0.A0a("CreateGroupWithoutBlockersDialog") == null) {
            ArrayList<? extends Parcelable> arrayListA0v = AnonymousClass001.A0v(immutableList);
            CreateGroupWithoutBlockersDialog createGroupWithoutBlockersDialog = new CreateGroupWithoutBlockersDialog();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelableArrayList("blocker", arrayListA0v);
            createGroupWithoutBlockersDialog.setArguments(bundleA0G);
            createGroupWithoutBlockersDialog.A00 = interfaceC30069E7g;
            createGroupWithoutBlockersDialog.A0x(c0x0, "CreateGroupWithoutBlockersDialog");
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        String strA0e;
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A01 = bundle2.getParcelableArrayList("blocker");
        }
        ArrayList arrayList = this.A01;
        if (arrayList == null) {
            throw AnonymousClass001.A0O();
        }
        C23061AwO c23061AwOA0V = AbstractC22355AkG.A0V(this, AbstractC22358AkJ.A0l());
        int size = arrayList.size();
        Context contextRequireContext = requireContext();
        String strA0l = size == 1 ? AbstractC93744aC.A0l(contextRequireContext.getResources(), ((User) arrayList.get(0)).A0a.A03(), 2132023297) : contextRequireContext.getResources().getString(2132023295);
        C24750yX.A0C(strA0l);
        c23061AwOA0V.A0P(strA0l);
        if (arrayList.size() == 1) {
            strA0e = AbstractC93744aC.A0l(AbstractC93744aC.A05(this), ((User) arrayList.get(0)).A0a.A03(), 2132023296);
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            for (int i = 0; i < arrayList.size() && i < 3; i++) {
                sbA0k.append(((User) arrayList.get(i)).A0a.A03());
                sbA0k.append("\n");
            }
            if (arrayList.size() > 3) {
                sbA0k.append("\u2026");
                sbA0k.append("\n");
            }
            strA0e = AnonymousClass001.A0e(AbstractC93744aC.A05(this).getString(2132023294), sbA0k);
        }
        C24750yX.A0C(strA0e);
        c23061AwOA0V.A0J(strA0e);
        DDE.A01(c23061AwOA0V, arrayList, this, 22, 2132021117);
        c23061AwOA0V.A0B(null, 2132019730);
        c23061AwOA0V.A0K(false);
        return c23061AwOA0V.A0L();
    }
}

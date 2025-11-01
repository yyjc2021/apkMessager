package com.facebook.messaging.locationsharing.dialog;

import android.app.Dialog;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$style.C01942;
import java.util.Calendar;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93734aB;
import p000X.C0A8;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C0X0;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27791Ba;
import p000X.C33857Fx0;
import p000X.C5Z2;
import p000X.DialogC39080Ifr;
import p000X.H5T;

/* loaded from: classes7.dex */
public final class LocationSharingReminderEditTimeDialogFragment extends AbstractC48312Ay {
    public C33857Fx0 A00;
    public Calendar A01;
    public FbUserSession A02;
    public final C273418w A03 = AbstractC93734aB.A0d();
    public final C273418w A05 = C273318u.A00(99906);
    public final C273418w A04 = C27791Ba.A01(this, 49309);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        String str;
        C5Z2 c5z2 = new C5Z2(getContext(), C01942._name_removed__res_0x7f1f04e3);
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            Calendar calendar = this.A01;
            if (calendar != null) {
                return new DialogC39080Ifr(c5z2, fbUserSession, new H5T(c5z2, this), getString(2132021612), calendar);
            }
            str = "potentialTime";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public final void A1R(C0X0 c0x0) {
        C24750yX.A0G(c0x0, 0);
        if (C0A8.A01(c0x0)) {
            super.A0x(c0x0, "edit_event_reminder_time");
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-835423424);
        super.onCreate(bundle);
        this.A02 = C18P.A0L(this);
        Calendar calendar = Calendar.getInstance();
        this.A01 = calendar;
        if (calendar == null) {
            C24750yX.A0O("potentialTime");
            throw C0RU.createAndThrow();
        }
        calendar.add(10, 1);
        C0DX.A08(1659832796, iA02);
    }
}

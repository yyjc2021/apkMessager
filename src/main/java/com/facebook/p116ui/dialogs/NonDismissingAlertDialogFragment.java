package com.facebook.p116ui.dialogs;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.Button;
import com.facebook.messaging.groups.threadactions.AdminActionDialogFragment;
import com.facebook.user.model.UserKey;
import java.io.Serializable;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC44809L6o;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C37893Hzj;
import p000X.C41642Jky;
import p000X.C93784aG;
import p000X.DialogC37024HhJ;
import p000X.ECF;
import p000X.FLU;
import p000X.GUR;
import p000X.GUS;
import p000X.ViewOnClickListenerC34508Gag;

/* loaded from: classes7.dex */
public abstract class NonDismissingAlertDialogFragment extends AbstractC48312Ay {
    public C37893Hzj A00;

    /* JADX WARN: Removed duplicated region for block: B:72:0x0079  */
    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Dialog A0y(Bundle bundle) {
        boolean z;
        AdminActionDialogFragment adminActionDialogFragment = (AdminActionDialogFragment) this;
        Bundle bundle2 = adminActionDialogFragment.mArguments;
        if (bundle2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        adminActionDialogFragment.A04 = AbstractC22355AkG.A0T(bundle2);
        adminActionDialogFragment.A05 = ECF.A0o(bundle2, "thread_summary");
        adminActionDialogFragment.A07 = (UserKey) bundle2.getParcelable("user_key");
        String string = bundle2.getString("title_text");
        String string2 = bundle2.getString("body_text");
        String string3 = bundle2.getString(AbstractC44809L6o.A00(47));
        String string4 = bundle2.getString("middle_option_button_text");
        String string5 = bundle2.getString("cancel_button_text");
        Serializable serializable = bundle2.getSerializable("middle_option_type");
        adminActionDialogFragment.A09 = bundle2.getString("operation_type");
        adminActionDialogFragment.A08 = bundle2.getString("loading_text");
        boolean z2 = bundle2.getBoolean("show_cancel_button", true);
        adminActionDialogFragment.A00 = bundle2.getLong("msys_participant_pk");
        if (adminActionDialogFragment.A04 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (adminActionDialogFragment.A07 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        if (string != null) {
            z = string.length() == 0;
        }
        String strA00 = AnonymousClass000.A00(4);
        if (z) {
            throw AnonymousClass001.A0L(strA00);
        }
        if (string2 == null || string2.length() == 0) {
            throw AnonymousClass001.A0L(strA00);
        }
        if (string3 == null || string3.length() == 0) {
            throw AnonymousClass001.A0L(strA00);
        }
        String str = adminActionDialogFragment.A09;
        if (str == null || str.length() == 0) {
            throw AnonymousClass001.A0L(strA00);
        }
        String str2 = adminActionDialogFragment.A08;
        if (str2 == null || str2.length() == 0) {
            throw AnonymousClass001.A0L(strA00);
        }
        AbstractC22358AkJ.A0l();
        Context context = adminActionDialogFragment.getContext();
        if (context == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        C37893Hzj c37893HzjA03 = C93784aG.A03(context, AbstractC93754aD.A0Y(context));
        c37893HzjA03.A0B(string);
        c37893HzjA03.A0A(string2);
        c37893HzjA03.A06(new GUR(serializable, adminActionDialogFragment, 4), string4);
        FLU flu = FLU.A04;
        c37893HzjA03.A08(GUS.A00(adminActionDialogFragment, serializable == flu ? 33 : 36), string3);
        if (z2) {
            int i = serializable == flu ? 36 : 33;
            if (string5 == null) {
                c37893HzjA03.A0D(GUS.A00(adminActionDialogFragment, i), 2132021593);
            } else {
                c37893HzjA03.A07(GUS.A00(adminActionDialogFragment, i), string5);
            }
        }
        this.A00 = c37893HzjA03;
        return c37893HzjA03.A00();
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onStart() {
        int i;
        int iA02 = C0DX.A02(1972845333);
        super.onStart();
        DialogC37024HhJ dialogC37024HhJ = (DialogC37024HhJ) this.mDialog;
        if (dialogC37024HhJ == null) {
            i = 185066577;
        } else {
            Button button = dialogC37024HhJ.A00.A0J;
            if (button != null) {
                ViewOnClickListenerC34508Gag.A00(button, this, dialogC37024HhJ, 55);
            }
            C41642Jky c41642Jky = dialogC37024HhJ.A00;
            Button button2 = c41642Jky.A0I;
            if (button2 != null) {
                ViewOnClickListenerC34508Gag.A00(button2, this, dialogC37024HhJ, 56);
            }
            Button button3 = c41642Jky.A0H;
            if (button3 != null) {
                ViewOnClickListenerC34508Gag.A00(button3, this, dialogC37024HhJ, 57);
            }
            i = 1300291389;
        }
        C0DX.A08(i, iA02);
    }
}

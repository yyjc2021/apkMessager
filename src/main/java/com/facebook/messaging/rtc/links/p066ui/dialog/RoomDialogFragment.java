package com.facebook.messaging.rtc.links.p066ui.dialog;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.rtc.links.join.JoinVideoChatActivity;
import com.facebook.messaging.rtc.links.join.p065ui.JoinVideoChatData;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.enums.EnumEntries;
import p000X.AbstractC165597oP;
import p000X.AbstractC165627oS;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC48312Ay;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18O;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C25091BqK;
import p000X.C273418w;
import p000X.C33878FxS;
import p000X.C41681s6;
import p000X.C78343kV;
import p000X.C8JM;
import p000X.DialogC39082Ift;
import p000X.ECF;
import p000X.EnumC32453FKv;
import p000X.GL7;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC21975AdY;
import p000X.K61;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class RoomDialogFragment extends AbstractC48312Ay implements InterfaceC21975AdY {
    public FbUserSession A00;
    public C33878FxS A01;
    public DialogC39082Ift A02;
    public final C273418w A03 = AbstractC22354AkF.A0V(this);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        super.A0y(bundle);
        this.A00 = C18P.A0L(this);
        Bundle bundle2 = this.mArguments;
        if (bundle2 == null) {
            throw AnonymousClass001.A0O();
        }
        int i = bundle2.getInt("dialog_title_key");
        int i2 = bundle2.getInt("dialog_message_key");
        int i3 = bundle2.getInt("dialog_image_resid_key");
        int i4 = bundle2.getInt("dialog_placeholder_image_resid_key");
        int i5 = bundle2.getInt("dialog_primary_btn_resid_key");
        EnumEntries enumEntries = EnumC32453FKv.A01;
        int i6 = bundle2.getInt("dialog_primary_btn_type_key");
        EnumC32453FKv enumC32453FKv = EnumC32453FKv.A04;
        if (i6 >= 0) {
            EnumC32453FKv[] enumC32453FKvArr = EnumC32453FKv.A00;
            if (i6 < enumC32453FKvArr.length) {
                enumC32453FKv = enumC32453FKvArr[i6];
            }
        }
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(ECF.A09(this));
        DialogC39082Ift dialogC39082Ift = new DialogC39082Ift(ECF.A09(this), 0);
        this.A02 = dialogC39082Ift;
        dialogC39082Ift.A09(K61.A00);
        DialogC39082Ift dialogC39082Ift2 = this.A02;
        C24750yX.A0F(dialogC39082Ift2);
        dialogC39082Ift2.A0B(true);
        DialogC39082Ift dialogC39082Ift3 = this.A02;
        C24750yX.A0F(dialogC39082Ift3);
        dialogC39082Ift3.setCancelable(false);
        DialogC39082Ift dialogC39082Ift4 = this.A02;
        C24750yX.A0F(dialogC39082Ift4);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            throw AnonymousClass001.A0O();
        }
        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A03);
        float f = C25091BqK.A09;
        C18O.A1Q(enumC32453FKv, 5, migColorSchemeA0o);
        C25091BqK c25091BqK = new C25091BqK();
        c25091BqK.A05 = fbUserSession;
        c25091BqK.A04 = i;
        c25091BqK.A03 = i2;
        c25091BqK.A01 = i3;
        c25091BqK.A06 = enumC32453FKv;
        c25091BqK.A00 = i5;
        c25091BqK.A02 = i4;
        c25091BqK.A07 = this;
        c25091BqK.A08 = migColorSchemeA0o;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        dialogC39082Ift4.setContentView(LithoView.A03(c25091BqK, c41681s6A0L));
        DialogC39082Ift dialogC39082Ift5 = this.A02;
        C24750yX.A0F(dialogC39082Ift5);
        return dialogC39082Ift5;
    }

    public void A1R(EnumC32453FKv enumC32453FKv) {
        String str;
        C24750yX.A0G(enumC32453FKv, 0);
        DialogC39082Ift dialogC39082Ift = this.A02;
        if (dialogC39082Ift != null) {
            dialogC39082Ift.A04();
        }
        A0z();
        C33878FxS c33878FxS = this.A01;
        if (c33878FxS != null) {
            EnumC32453FKv enumC32453FKv2 = EnumC32453FKv.A05;
            JoinVideoChatActivity joinVideoChatActivity = c33878FxS.A00;
            if (enumC32453FKv != enumC32453FKv2) {
                joinVideoChatActivity.finish();
                return;
            }
            joinVideoChatActivity.A07 = false;
            C8JM c8jm = joinVideoChatActivity.A01;
            if (c8jm == null) {
                str = "analyticsLogger";
            } else {
                JoinVideoChatData joinVideoChatData = joinVideoChatActivity.A03;
                if (joinVideoChatData == null) {
                    str = "joinVideoChatData";
                } else {
                    String str2 = joinVideoChatData.A08;
                    GL7 gl7 = joinVideoChatActivity.A04;
                    if (gl7 != null) {
                        String strA02 = gl7.A02();
                        C8JM.A09(c8jm, "room_join_retry", str2, strA02);
                        C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", AbstractC165597oP.A00(317), "room_join_retry", str2, strA02);
                        JoinVideoChatActivity.A1A(joinVideoChatActivity);
                        return;
                    }
                    str = "wakeupInfraDelegate";
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC21975AdY
    public void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        C33878FxS c33878FxS = this.A01;
        if (c33878FxS != null) {
            c33878FxS.A00.finish();
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(705065573);
        super.onCreate(bundle);
        C0DX.A08(-979498988, iA02);
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        DialogC39082Ift dialogC39082Ift = this.A02;
        if (dialogC39082Ift != null) {
            dialogC39082Ift.A04();
        }
        super.onDismiss(dialogInterface);
    }
}

package com.facebook.messaging.rtc.links.blocked;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22361AkM;
import p000X.AbstractC29061Hl;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass066;
import p000X.C06D;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C18P;
import p000X.C1GB;
import p000X.C24750yX;
import p000X.C25403Bw3;
import p000X.C273318u;
import p000X.C28199DPx;
import p000X.C41681s6;
import p000X.C5V;
import p000X.DialogC39082Ift;
import p000X.E86;
import p000X.InterfaceC21880Abz;
import p000X.InterfaceC21975AdY;
import p000X.K61;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class JoiningCallWithBlockedUserDialogFragment extends AbstractC48312Ay implements InterfaceC21975AdY {
    public C0M4 A00;
    public LithoView A01;
    public E86 A02;
    public E86 A03;
    public C5V A04;

    public JoiningCallWithBlockedUserDialogFragment() {
        C273318u.A02(this, 66203);
        this.A03 = new C28199DPx(this);
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        AnonymousClass066.A00(this.A01);
        DialogC39082Ift dialogC39082Ift = new DialogC39082Ift(requireContext(), 0);
        dialogC39082Ift.A09(K61.A00);
        dialogC39082Ift.A0L = true;
        dialogC39082Ift.A0B(false);
        dialogC39082Ift.setCancelable(true);
        dialogC39082Ift.setCanceledOnTouchOutside(false);
        LithoView lithoView = this.A01;
        if (lithoView != null) {
            dialogC39082Ift.setContentView(lithoView);
        }
        return dialogC39082Ift;
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        LithoView lithoView;
        C24750yX.A0G(interfaceC21880Abz, 0);
        if (this.A01 == null || getContext() == null || (lithoView = this.A01) == null) {
            return;
        }
        C41681s6 c41681s6 = lithoView.A0A;
        C25403Bw3 c25403Bw3 = new C25403Bw3();
        if (c41681s6 != null) {
            if (c41681s6.A02 != null) {
                c25403Bw3.A01 = c41681s6.A0O();
            }
            c25403Bw3.mBuilderContextName = C1GB.getBuilderContextName(c41681s6.A0C);
            AbstractC93734aB.A1D(5).clear();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AnonymousClass066.A00(null);
        } else {
            C06D.A02(c41681s6);
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C09Z, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        C24750yX.A0G(dialogInterface, 0);
        E86 e86 = this.A02;
        if (e86 != null) {
            e86.onCancel();
        }
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws Resources.NotFoundException, NumberFormatException {
        int iA02 = C0DX.A02(-619922571);
        super.onCreate(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = AbstractC29061Hl.A02(fbUserSessionA0L, 68187);
        this.A01 = AbstractC22361AkM.A0G(this);
        Context contextA02 = AbstractC22354AkF.A02(this, 147977);
        C24750yX.A0G(fbUserSessionA0L, 1);
        C5V c5v = new C5V("JoiningCallWithBlockedUserPresenter");
        c5v.A01 = fbUserSessionA0L;
        c5v.A00 = contextA02;
        c5v.A02 = C273318u.A01(contextA02, 68627);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = c5v;
        c5v.A0Z(this);
        C0DX.A08(1295040787, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1577749217);
        C5V c5v = this.A04;
        if (c5v != null) {
            c5v.A0X();
        }
        super.onDestroy();
        C0DX.A08(293755754, iA02);
    }
}

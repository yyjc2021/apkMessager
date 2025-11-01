package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.NQj, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class DialogInterfaceOnClickListenerC48742NQj implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f2803$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final boolean A04;

    public DialogInterfaceOnClickListenerC48742NQj(int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        this.f2803$t = i;
        this.A00 = obj4;
        this.A03 = obj3;
        this.A01 = obj2;
        this.A04 = z;
        this.A02 = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        if (this.f2803$t != 0) {
            ((N1b) this.A03).A01("ax_not_enabled_attempt_enable");
            ((Context) this.A02).startActivity((this.A04 ? AnonymousClass001.A08("android.settings.ACCESSIBILITY_SETTINGS") : AbstractC93734aB.A0D(C0C4.A04("https://play.google.com/store/apps/details?id=com.google.android.marvin.talkback"))).addFlags(268435456));
        } else {
            NOl.A01((FbUserSession) this.A01, (NOl) this.A00, (C28051Cd) this.A02, (C46455M2k) this.A03, this.A04);
            dialogInterface.dismiss();
        }
    }
}

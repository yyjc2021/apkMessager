package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.User;

/* loaded from: classes5.dex */
public final class AOS implements C4LW {
    public final /* synthetic */ View A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ C273418w A03;
    public final /* synthetic */ C273418w A04;
    public final /* synthetic */ C41681s6 A05;
    public final /* synthetic */ ThreadKey A06;
    public final /* synthetic */ User A07;

    public AOS(View view, C0X0 c0x0, FbUserSession fbUserSession, C273418w c273418w, C273418w c273418w2, C41681s6 c41681s6, ThreadKey threadKey, User user) {
        this.A02 = fbUserSession;
        this.A06 = threadKey;
        this.A05 = c41681s6;
        this.A07 = user;
        this.A01 = c0x0;
        this.A00 = view;
        this.A03 = c273418w;
        this.A04 = c273418w2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        FbUserSession fbUserSession = this.A02;
        C8VI c8vi = (C8VI) C273418w.A0D(this.A04);
        Context contextA00 = C41681s6.A00(this.A05);
        User user = this.A07;
        C8V9.A05(contextA00, this.A01, fbUserSession, this.A06, c8vi, user);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        C183368jz c183368jz = (C183368jz) obj;
        if (c183368jz != null) {
            EnumC183358jy enumC183358jy = c183368jz.A00;
            EnumC183358jy enumC183358jy2 = EnumC183358jy.EXCLUDED_FROM_EXPERIMENT;
            if (enumC183358jy != enumC183358jy2) {
                ((MobileConfigUnsafeContext) C273418w.A09(this.A03)).Bfl(36317805368325082L);
            }
            if (enumC183358jy != EnumC183358jy.CONTROL_GROUP && enumC183358jy != enumC183358jy2) {
                Intent intentPutExtra = AbstractC93744aC.A04(new Intent().setAction("com.facebook.orca.notify.SECURE_VIEW"), "fb-messenger-sametask://threadsettings").putExtra("thread_key_for_settings", this.A06);
                C24750yX.A0C(intentPutExtra);
                AbstractC10200Or.A09(this.A05.A0C, intentPutExtra);
                return;
            }
        }
        FbUserSession fbUserSession = this.A02;
        C8VI c8vi = (C8VI) C273418w.A0D(this.A04);
        Context contextA00 = C41681s6.A00(this.A05);
        User user = this.A07;
        C8V9.A05(contextA00, this.A01, fbUserSession, this.A06, c8vi, user);
    }
}

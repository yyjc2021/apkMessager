package com.facebook.messaging.blocking;

import android.app.Dialog;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.google.common.base.Preconditions;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93744aC;
import p000X.C0M4;
import p000X.C23061AwO;
import p000X.C271818c;
import p000X.C27801Bb;
import p000X.ECF;
import p000X.ECH;
import p000X.ECJ;
import p000X.GTR;
import p000X.InterfaceC36272HLy;

/* loaded from: classes7.dex */
public class GroupCreateAskToUnblockDialog extends AbstractC48312Ay {
    public FbUserSession A00;
    public C0M4 A01;
    public InterfaceC36272HLy A02;
    public User A03;
    public final C0M4 A05 = ECF.A0V(this, 82473);
    public final C0M4 A04 = C271818c.A00(16424);

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) {
        this.A00 = ECJ.A09(this);
        this.A01 = new C27801Bb(this, 49309);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A03 = (User) bundle2.getParcelable("blockee");
        }
        Preconditions.checkNotNull(this.A03);
        String strA03 = this.A03.A0a.A03();
        String str = this.A03.A17;
        String strA0l = AbstractC93744aC.A0l(AbstractC93744aC.A05(this), strA03, 2132023293);
        String strA0l2 = AbstractC93744aC.A0l(AbstractC93744aC.A05(this), strA03, 2132023292);
        C23061AwO c23061AwOA04 = ECH.A0U().A04(getContext());
        c23061AwOA04.A0P(strA0l);
        c23061AwOA04.A0J(strA0l2);
        c23061AwOA04.A0D(new GTR(str, this, 0), 2132034778);
        c23061AwOA04.A0B(null, 2132019730);
        c23061AwOA04.A0K(false);
        return c23061AwOA04.A0L();
    }
}

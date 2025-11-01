package com.facebook.friending.messenger;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import java.util.ArrayList;
import p000X.AbstractC165627oS;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22360AkL;
import p000X.AnonymousClass001;
import p000X.C0RU;
import p000X.C18O;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C93784aG;
import p000X.DBY;
import p000X.DialogInterfaceC37358Hog;
import p000X.ECE;

/* loaded from: classes6.dex */
public final class MessengerQPMoreDetailsActivity extends FbFragmentActivity {
    public DialogInterfaceC37358Hog A01;
    public FbUserSession A02;
    public C93784aG A03;
    public String[] A04 = new String[0];
    public int A00 = 2;
    public final C273418w A05 = AbstractC22354AkF.A0C();

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        String str;
        super.A31(bundle);
        this.A02 = AbstractC22360AkL.A0J(this, this.A05);
        this.A03 = AbstractC22358AkJ.A0l();
        String stringExtra = getIntent().getStringExtra(ECE.A00(206));
        long longExtra = getIntent().getLongExtra("target_user_id", 0L);
        this.A00 = getIntent().getIntExtra("entry_point", 2);
        if (stringExtra == null || longExtra == 0) {
            return;
        }
        FbUserSession fbUserSession = this.A02;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            AbstractC165627oS.A1A(this, arrayListA0t, 2132035312);
            AbstractC165627oS.A1A(this, arrayListA0t, 2132021541);
            AbstractC165627oS.A1A(this, arrayListA0t, 2132019753);
            this.A04 = (String[]) arrayListA0t.toArray(new String[0]);
            C93784aG c93784aG = this.A03;
            if (c93784aG != null) {
                C23061AwO c23061AwOA04 = c93784aG.A04(this);
                c23061AwOA04.A0P(C18O.A0f(this, stringExtra, 2132027028));
                c23061AwOA04.A0N(new DBY(0, longExtra, this, fbUserSession, this), this.A04);
                DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwOA04.A0L();
                this.A01 = dialogInterfaceC37358HogA0L;
                dialogInterfaceC37358HogA0L.show();
                return;
            }
            str = "migAlertDialogBuilderFactory";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}

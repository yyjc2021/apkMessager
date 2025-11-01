package com.facebook.messaging.msys.thread.aibot.reminders.contextmenu;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.contextmenu.fragment.AbstractContextMenuFragment;
import java.util.List;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22361AkM;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.BS0;
import p000X.C0DX;
import p000X.C0LR;
import p000X.C143036mS;
import p000X.C18P;
import p000X.C22382Aki;
import p000X.C24750yX;
import p000X.C26948CmC;
import p000X.C45761zk;
import p000X.C9ZB;
import p000X.EnumC34131dQ;

/* loaded from: classes6.dex */
public final class AiBotRemindersContextMenuFragment extends AbstractContextMenuFragment implements C0LR {
    public FbUserSession A00;
    public C143036mS A01;
    public C26948CmC A02;

    public static final List A06(AiBotRemindersContextMenuFragment aiBotRemindersContextMenuFragment) {
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        return C24750yX.A07(new BS0((C9ZB) null, (Integer) null, (Integer) null, AbstractC22356AkH.A0i(EnumC34131dQ.A0I, c45761zkA0O), AbstractC93744aC.A05(aiBotRemindersContextMenuFragment).getString(2132026724), (String) null, new C22382Aki(aiBotRemindersContextMenuFragment, 3), 46));
    }

    public static final List A08(AiBotRemindersContextMenuFragment aiBotRemindersContextMenuFragment) {
        C45761zk c45761zkA0O = AbstractC93754aD.A0O();
        return C24750yX.A07(new BS0((C9ZB) null, (Integer) null, (Integer) null, AbstractC22356AkH.A0i(EnumC34131dQ.A2H, c45761zkA0O), AbstractC93744aC.A05(aiBotRemindersContextMenuFragment).getString(2132020875), (String) null, new C22382Aki(aiBotRemindersContextMenuFragment, 5), 46));
    }

    @Override // com.facebook.xapp.messaging.contextmenu.fragment.AbstractContextMenuFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(1955146399);
        super.onCreate(bundle);
        this.A01 = AbstractC22361AkM.A0S(this);
        this.A00 = C18P.A0L(this);
        C0DX.A08(-868302608, iA02);
    }
}

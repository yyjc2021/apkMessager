package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.DeleteMessagesParams;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.collect.SingletonImmutableSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Fds */
/* loaded from: classes7.dex */
public final class C32878Fds {
    public DialogInterfaceC37358Hog A00;
    public LL8 A01;
    public C1Ae A02;

    public final void A00(Context context, FbUserSession fbUserSession, InterfaceC36372HPx interfaceC36372HPx, ThreadKey threadKey, String str, String str2, boolean z) {
        Resources resources = context.getResources();
        NOz nOz = (NOz) AbstractC272018e.A07(context, 132404);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(context, 82473);
        if (z) {
            GDQ gdq = (GDQ) c271918dA0J.get();
            C24750yX.A0F(resources);
            nOz.A07(gdq.A03(context, AbstractC93744aC.A0k(resources, threadKey.A06 == C2M9.A0J ? 2132033589 : 2132025861)));
        }
        nOz.A0A = new C30626EYl(resources, fbUserSession, interfaceC36372HPx, this, 0);
        SingletonImmutableSet singletonImmutableSet = new SingletonImmutableSet(str);
        ImmutableSet singletonImmutableSet2 = str2 != null ? new SingletonImmutableSet(str2) : RegularImmutableSet.A05;
        C24750yX.A0F(singletonImmutableSet2);
        Bundle bundleA0G = C18N.A0G();
        Integer num = C0RG.A00;
        DeleteMessagesParams deleteMessagesParams = new DeleteMessagesParams();
        deleteMessagesParams.A01 = singletonImmutableSet;
        deleteMessagesParams.A02 = singletonImmutableSet2;
        deleteMessagesParams.A03 = num;
        deleteMessagesParams.A00 = threadKey;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bundleA0G.putParcelable("DeleteMessagesParams", deleteMessagesParams);
        nOz.A06(bundleA0G, fbUserSession, null, "delete_messages", false);
    }
}

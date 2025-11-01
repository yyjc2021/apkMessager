package com.facebook.messaging.communitymessaging.plugins.helperbot.rowsupplier;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.C181248fy;
import p000X.C197419Rp;
import p000X.C24750yX;
import p000X.C8Y2;
import p000X.C8Y3;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class HelperBotResponsesFooterRowSupplier {
    public Context A00;
    public FbUserSession A01;
    public C181248fy A02;

    public final ImmutableList A00() {
        ImmutableList immutableListM411of;
        ImmutableList immutableListM414of = ImmutableList.m414of((Object) "What can I do with a community?", (Object) "How do I get my members to chat?", (Object) "How do I moderate here?", (Object) "I have other questions.");
        C24750yX.A0C(immutableListM414of);
        if (immutableListM414of.isEmpty()) {
            immutableListM411of = ImmutableList.m410of();
        } else {
            ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListM414of);
            Iterator<E> it = immutableListM414of.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                C8Y3 c8y3 = new C8Y3();
                c8y3.A02 = C8Y2.TEXT;
                c8y3.A0B = strA0h;
                c8y3.A0A = strA0h;
                arrayListA1R.add(new QuickReplyItem(c8y3));
            }
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA1R);
            C24750yX.A0F(immutableListCopyOf);
            C24750yX.A0G(immutableListCopyOf, 1);
            C197419Rp c197419Rp = new C197419Rp();
            c197419Rp.A00 = immutableListCopyOf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            immutableListM411of = ImmutableList.m411of((Object) c197419Rp);
        }
        C24750yX.A0C(immutableListM411of);
        return immutableListM411of;
    }
}

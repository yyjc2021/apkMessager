package com.facebook.messaging.composer.quickreply.plugins.quickreplydataloader.fandom;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import java.util.List;
import p000X.AbstractC16250gj;
import p000X.AbstractC93754aD;
import p000X.C137476cL;
import p000X.C273418w;
import p000X.C8Y2;
import p000X.C8Y3;

/* loaded from: classes4.dex */
public final class FandomQuickReplyDataLoaderPluginImplementation {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C137476cL A03;

    public static final List A00() {
        Resources resourcesA0E = AbstractC93754aD.A0E();
        C8Y3 c8y3 = new C8Y3();
        c8y3.A0B = resourcesA0E.getString(2132021197);
        c8y3.A02 = C8Y2.PROMPT;
        QuickReplyItem quickReplyItem = new QuickReplyItem(c8y3);
        C8Y3 c8y32 = new C8Y3();
        c8y32.A0B = resourcesA0E.getString(2132021196);
        c8y32.A02 = C8Y2.POLL;
        return AbstractC16250gj.A1H(quickReplyItem, new QuickReplyItem(c8y32));
    }
}

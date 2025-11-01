package com.facebook.messaging.communitymessaging.plugins.channelcreation.chat.channeleditingoperation;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import p000X.C22732Aqe;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C27348Ct8;
import p000X.C34820Gfu;
import p000X.DGL;
import p000X.E9M;
import p000X.GDQ;

/* loaded from: classes6.dex */
public final class ChatChannelCreationImplementation {
    public Context A00;
    public LifecycleOwner A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public E9M A05;
    public boolean A06;

    public static final void A00(LiveData liveData, C27348Ct8 c27348Ct8, ChatChannelCreationImplementation chatChannelCreationImplementation) {
        Context context = chatChannelCreationImplementation.A00;
        C34820Gfu c34820GfuA01 = ((GDQ) C273318u.A05(context, 82473)).A01(context, 2132021125);
        c34820GfuA01.ABM();
        DGL.A00(chatChannelCreationImplementation.A01, liveData, new C22732Aqe(24, c34820GfuA01, chatChannelCreationImplementation, c27348Ct8), 31);
    }
}

package com.facebook.messaging.pinnedmessages.plugins.production.contextmenu;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.google.common.util.concurrent.ListenableFuture;
import p000X.AbstractC93734aB;
import p000X.C06T;
import p000X.C18O;
import p000X.C1O9;
import p000X.C1OB;
import p000X.C1OF;
import p000X.C22667ApT;
import p000X.C273418w;
import p000X.C27576Cxu;
import p000X.C31259Ejf;
import p000X.C32907FeZ;
import p000X.C33864FxD;
import p000X.C35961H8z;
import p000X.C54182bI;
import p000X.C84803wu;
import p000X.C8VX;
import p000X.C8VY;
import p000X.C99824lL;
import p000X.ECI;

/* loaded from: classes7.dex */
public final class PinMessageV2ContextMenuItemPluginImplementation {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public Message A0B;
    public C33864FxD A0C;

    public static final void A00(View view, ThreadKey threadKey, ThreadSummary threadSummary, PinMessageV2ContextMenuItemPluginImplementation pinMessageV2ContextMenuItemPluginImplementation, String str) throws NumberFormatException {
        FbUserSession fbUserSession = pinMessageV2ContextMenuItemPluginImplementation.A01;
        if (((C54182bI) C273418w.A0D(pinMessageV2ContextMenuItemPluginImplementation.A03)).A00(threadSummary.A0i)) {
            ((C27576Cxu) C273418w.A0D(pinMessageV2ContextMenuItemPluginImplementation.A07)).A00(fbUserSession, threadKey, str);
            return;
        }
        C32907FeZ c32907FeZ = (C32907FeZ) C273418w.A0D(pinMessageV2ContextMenuItemPluginImplementation.A08);
        C22667ApT c22667ApT = new C22667ApT(11, view, pinMessageV2ContextMenuItemPluginImplementation, threadSummary);
        C8VX c8vx = c32907FeZ.A03;
        c8vx.A02.put(str, C8VY.A03);
        ((C1OF) C273418w.A0D(c8vx.A01)).A09(c8vx.A00, threadKey, "PendingPinMessageV2Cache");
        C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, C18O.A0g(threadKey), "thread_id");
        C06T.A00(c06tA0Q, str, "message_id");
        C1OB c1obA02 = C1O9.A02(c32907FeZ.A01);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        GraphQlQueryParamSet.A00(c06tA0Q, graphQlQueryParamSetA0U, "input");
        ListenableFuture listenableFutureA0p = ECI.A0p(c1obA02, C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C31259Ejf.class, "MessengerPinMessage", null, "input", "fbandroid", -2117124256, 128, 2072850697L, 2072850697L, false, true)), 415192073395620L);
        C273418w.A0J(c32907FeZ.A02, new C35961H8z(c22667ApT, threadKey, c32907FeZ, str, 6), listenableFutureA0p);
    }
}

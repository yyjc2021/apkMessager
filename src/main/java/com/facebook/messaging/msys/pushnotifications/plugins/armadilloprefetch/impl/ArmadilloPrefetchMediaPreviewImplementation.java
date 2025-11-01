package com.facebook.messaging.msys.pushnotifications.plugins.armadilloprefetch.impl;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.notify.type.MessagingNotification;
import com.facebook.messaging.notify.type.NewMessageNotification;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import p000X.C0RG;
import p000X.C123085qr;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C2N6;
import p000X.EnumC83273tb;

/* loaded from: classes3.dex */
public final class ArmadilloPrefetchMediaPreviewImplementation {
    public C273418w A00;

    public static final void A00(FbUserSession fbUserSession, ArmadilloPrefetchMediaPreviewImplementation armadilloPrefetchMediaPreviewImplementation, NewMessageNotification newMessageNotification) {
        Message message;
        if (((MessagingNotification) newMessageNotification).A02 != EnumC83273tb.A3T || (message = newMessageNotification.A0I) == null) {
            return;
        }
        ImmutableList immutableList = message.A10;
        C24750yX.A0C(immutableList);
        if (immutableList.isEmpty()) {
            return;
        }
        C123085qr c123085qr = (C123085qr) C273418w.A0D(armadilloPrefetchMediaPreviewImplementation.A00);
        CallerContext callerContextA0B = CallerContext.A0B("ArmadilloPrefetchMediaPreviewImplementation");
        Integer num = C0RG.A0u;
        C2N6.A07(callerContextA0B, "callerContext");
        C2N6.A07(num, Property.SYMBOL_Z_ORDER_SOURCE);
        C123085qr.A04(fbUserSession, callerContextA0B, c123085qr, message, num, false, true);
    }
}

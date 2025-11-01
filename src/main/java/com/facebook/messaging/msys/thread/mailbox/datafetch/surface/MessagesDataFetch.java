package com.facebook.messaging.msys.thread.mailbox.datafetch.surface;

import android.content.Context;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.model.threadkey.ThreadKey;
import p000X.AbstractC93764aE;
import p000X.C120185lX;
import p000X.C1279360w;
import p000X.C24750yX;
import p000X.C4XT;
import p000X.EnumC680238d;
import p000X.FE1;
import p000X.InterfaceC164817mo;
import p000X.SLj;

/* loaded from: classes7.dex */
public final class MessagesDataFetch extends C4XT {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ViewerContext A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ThreadKey A01;
    public FE1 A02;
    public C1279360w A03;

    public static MessagesDataFetch create(C1279360w c1279360w, FE1 fe1) {
        MessagesDataFetch messagesDataFetch = new MessagesDataFetch();
        messagesDataFetch.A03 = c1279360w;
        messagesDataFetch.A01 = fe1.A01;
        messagesDataFetch.A00 = fe1.A00;
        messagesDataFetch.A02 = fe1;
        return messagesDataFetch;
    }

    @Override // p000X.C4XT
    public InterfaceC164817mo A01() {
        C1279360w c1279360w = this.A03;
        ThreadKey threadKey = this.A01;
        ViewerContext viewerContext = this.A00;
        AbstractC93764aE.A13(c1279360w, threadKey, viewerContext);
        C120185lX c120185lX = C120185lX.A00;
        Context context = c1279360w.A00;
        C24750yX.A0C(context);
        return new SLj(c1279360w, c120185lX.A01(context, viewerContext, threadKey));
    }
}

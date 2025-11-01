package com.facebook.messaging.publicchats.plugins.threadlist.clickhandler.unjoined;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import p000X.AbstractC10740Re;
import p000X.C0K4;
import p000X.C273418w;
import p000X.C29B;
import p000X.C35331fn;
import p000X.EnumC28201Db;
import p000X.EnumC35341fo;
import p000X.InterfaceC88804Cb;
import p000X.Pj8;

/* loaded from: classes2.dex */
public final class UnjoinedPublicChannelClickHandlerImplementation {
    public Context A00;
    public AbstractC10740Re A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public InterfaceC88804Cb A08;
    public C29B A09;
    public C0K4 A0A;

    public static final Pj8 A00(UnjoinedPublicChannelClickHandlerImplementation unjoinedPublicChannelClickHandlerImplementation) {
        C29B c29b = unjoinedPublicChannelClickHandlerImplementation.A09;
        return (c29b.A01.A2F && (c29b.A02 == EnumC35341fo.A0F || ((C35331fn) C273418w.A0D(unjoinedPublicChannelClickHandlerImplementation.A06)).A00 == EnumC28201Db.A07)) ? Pj8.A0i : Pj8.A0Y;
    }
}

package com.facebook.stickers.keyboardls.generatedtab.plugins.core.tabs;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import p000X.C18Q;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C39058IfU;
import p000X.C42675KGt;
import p000X.C58434TFg;
import p000X.InterfaceC44608KzS;
import p000X.TEn;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class GeneratedTabImplementation {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public InterfaceC44608KzS A03;

    public static final C58434TFg A00(Context context, FbUserSession fbUserSession, GeneratedTabImplementation generatedTabImplementation, InterfaceC44608KzS interfaceC44608KzS) {
        C273418w.A0G(generatedTabImplementation.A02);
        String string = context.getString(2132023146);
        C18Q.A0W(fbUserSession, string, interfaceC44608KzS);
        C39058IfU c39058IfU = new C39058IfU();
        c39058IfU.A03 = fbUserSession;
        c39058IfU.A0A = string;
        c39058IfU.A07 = interfaceC44608KzS;
        c39058IfU.A00 = context;
        c39058IfU.A04 = C273318u.A00(83238);
        c39058IfU.A06 = C273318u.A00(69471);
        c39058IfU.A05 = C273518x.A00(68452);
        c39058IfU.A08 = new C42675KGt(c39058IfU);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        TEn tEn = new TEn();
        tEn.A00(ImmutableList.m411of((Object) c39058IfU));
        tEn.A00 = 7;
        return new C58434TFg(tEn);
    }
}

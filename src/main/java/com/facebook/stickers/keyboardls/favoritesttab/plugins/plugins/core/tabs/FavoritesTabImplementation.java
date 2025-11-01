package com.facebook.stickers.keyboardls.favoritesttab.plugins.plugins.core.tabs;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import p000X.AbstractC272018e;
import p000X.C147156tk;
import p000X.C18Q;
import p000X.C273418w;
import p000X.C39061IfX;
import p000X.C4MP;
import p000X.C58434TFg;
import p000X.InterfaceC44608KzS;
import p000X.TEn;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class FavoritesTabImplementation {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public InterfaceC44608KzS A03;

    /* JADX WARN: Finally extract failed */
    public static final C58434TFg A00(Context context, FbUserSession fbUserSession, FavoritesTabImplementation favoritesTabImplementation, InterfaceC44608KzS interfaceC44608KzS) {
        C4MP c4mp = (C4MP) C273418w.A0D(favoritesTabImplementation.A02);
        String string = context.getString(2132031468);
        AbstractC272018e.A0F(c4mp);
        try {
            C18Q.A0W(fbUserSession, string, interfaceC44608KzS);
            C39061IfX c39061IfX = new C39061IfX();
            c39061IfX.A01 = fbUserSession;
            c39061IfX.A05 = string;
            c39061IfX.A02 = interfaceC44608KzS;
            c39061IfX.A00 = context;
            c39061IfX.A04 = new C147156tk(context, null, false);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            TEn tEn = new TEn();
            tEn.A00(ImmutableList.m411of((Object) c39061IfX));
            tEn.A00 = 6;
            return new C58434TFg(tEn);
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}

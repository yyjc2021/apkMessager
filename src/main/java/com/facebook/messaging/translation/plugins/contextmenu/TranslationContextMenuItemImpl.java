package com.facebook.messaging.translation.plugins.contextmenu;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC198739aD;
import p000X.C183648ka;
import p000X.C197479Rv;
import p000X.C273418w;
import p000X.C33901cz;
import p000X.C9YH;
import p000X.FN2;
import p000X.InterfaceC187048r6;
import p000X.InterfaceC36394HQt;

/* loaded from: classes7.dex */
public final class TranslationContextMenuItemImpl {
    public static final int A08 = FN2.A0t.f1747id;
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public InterfaceC187048r6 A03;
    public Message A04;
    public ThreadSummary A05;
    public InterfaceC36394HQt A06;
    public C33901cz A07;

    public static final C9YH A00(TranslationContextMenuItemImpl translationContextMenuItemImpl) {
        C183648ka c183648ka;
        C33901cz c33901cz = translationContextMenuItemImpl.A07;
        AbstractC198739aD abstractC198739aD = (c33901cz == null || (c183648ka = (C183648ka) c33901cz.A01(C183648ka.class)) == null) ? null : c183648ka.A00;
        if (abstractC198739aD instanceof C197479Rv) {
            return (C9YH) ((C197479Rv) abstractC198739aD).A00.get(translationContextMenuItemImpl.A04.A1f);
        }
        return null;
    }
}

package com.facebook.messaging.reactions.plugins.reactionsactionsdrawer.themed;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.dialog.MenuDialogParams;
import com.facebook.messaging.model.threads.ThreadSummary;
import p000X.AbstractC272018e;
import p000X.C18N;
import p000X.C18P;
import p000X.C195849Lf;
import p000X.C1CO;
import p000X.C1DO;
import p000X.C205909pl;
import p000X.C22449Alp;
import p000X.InterfaceC187048r6;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class ThemedReactionsActionDrawerPresenter {
    public Context A00;
    public FbUserSession A01;
    public LithoView A02;
    public MenuDialogParams A03;
    public ThreadSummary A04;
    public C205909pl A05;

    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C195849Lf A00(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, ThemedReactionsActionDrawerPresenter themedReactionsActionDrawerPresenter) {
        boolean z;
        ThreadSummary threadSummary;
        AbstractC272018e.A05(68485);
        if (!C18N.A1V(C1DO.A07, C1CO.A0A(fbUserSession), 2342159457373990000L) || (threadSummary = themedReactionsActionDrawerPresenter.A04) == null) {
            z = false;
        } else {
            z = true;
            if (!threadSummary.A2L) {
            }
        }
        MenuDialogParams menuDialogParams = themedReactionsActionDrawerPresenter.A03;
        C205909pl c205909pl = themedReactionsActionDrawerPresenter.A05;
        C22449Alp c22449Alp = new C22449Alp(6, fbUserSession, themedReactionsActionDrawerPresenter);
        C18P.A1K(c205909pl, fbUserSession);
        C195849Lf c195849Lf = new C195849Lf();
        c195849Lf.A01 = interfaceC187048r6;
        c195849Lf.A02 = menuDialogParams;
        c195849Lf.A05 = z;
        c195849Lf.A03 = c205909pl;
        c195849Lf.A00 = fbUserSession;
        c195849Lf.A04 = c22449Alp;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195849Lf;
    }
}

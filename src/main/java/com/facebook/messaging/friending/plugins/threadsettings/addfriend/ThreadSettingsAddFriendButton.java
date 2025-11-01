package com.facebook.messaging.friending.plugins.threadsettings.addfriend;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import p000X.AbstractC22358AkJ;
import p000X.C0X0;
import p000X.C18O;
import p000X.C1CQ;
import p000X.C209469xc;
import p000X.C22583Ao2;
import p000X.C26971CmZ;
import p000X.C273418w;
import p000X.C2KN;
import p000X.C2KO;
import p000X.C5TV;
import p000X.EnumC34141dR;
import p000X.Pj5;
import p000X.ViewOnClickListenerC34508Gag;

/* loaded from: classes7.dex */
public final class ThreadSettingsAddFriendButton {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C5TV A07;
    public ThreadSummary A08;
    public User A09;

    /* JADX WARN: Removed duplicated region for block: B:43:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C209469xc A00() {
        C1CQ c1cq;
        int i;
        C1CQ c1cq2;
        User user = this.A09;
        if (user == null || (c1cq = user.A0e) == null) {
            c1cq = C1CQ.UNKNOWN;
        }
        C1CQ c1cq3 = C1CQ.UNKNOWN;
        if (c1cq == c1cq3 && (c1cq2 = ((C26971CmZ) C273418w.A0D(this.A05)).A00) != null) {
            c1cq = c1cq2;
        }
        if (user != null && c1cq.equals(C1CQ.INCOMING_REQUEST)) {
            ((C22583Ao2) C273418w.A0D(this.A04)).A00(Pj5.A04, AbstractC22358AkJ.A0B(user));
        }
        ((C22583Ao2) C273418w.A0D(this.A04)).A07(C2KN.A0X, C2KO.A1E, c1cq);
        ViewOnClickListenerC34508Gag viewOnClickListenerC34508Gag = new ViewOnClickListenerC34508Gag(c1cq, this, 23);
        int iOrdinal = c1cq.ordinal();
        EnumC34141dR enumC34141dR = (iOrdinal == 3 || iOrdinal == 2) ? EnumC34141dR.A1g : iOrdinal != 4 ? EnumC34141dR.A1f : EnumC34141dR.A1d;
        if (C1CQ.CAN_REQUEST == c1cq) {
            i = 2132034142;
        } else if (C1CQ.INCOMING_REQUEST == c1cq) {
            i = 2132034151;
        } else if (C1CQ.ARE_FRIENDS == c1cq) {
            i = 2132034148;
        } else {
            i = 2132034145;
            if (C1CQ.OUTGOING_REQUEST != c1cq) {
            }
        }
        boolean z = true;
        boolean zA1W = C18O.A1W(user != null ? user.A0e : null, C1CQ.INCOMING_REQUEST);
        if (user != null && user.A0e == c1cq3) {
            z = false;
        }
        return new C209469xc(null, viewOnClickListenerC34508Gag, enumC34141dR, i, i, z, false, zA1W);
    }
}

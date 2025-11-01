package com.facebook.messaging.friending.plugins.friendrequestinboxunit.itemsprocessor;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function1;
import p000X.C18N;
import p000X.C273418w;
import p000X.C37601jo;
import p000X.C477828k;
import p000X.InterfaceC17960lN;

/* loaded from: classes2.dex */
public final class FriendRequestItemProcessor {
    public FbUserSession A00;
    public InterfaceC17960lN A01;
    public C273418w A02;
    public C273418w A03;
    public C477828k A04;
    public Function1 A05;
    public Function1 A06;

    public static final int A00(FriendRequestItemProcessor friendRequestItemProcessor, int i, int i2, int i3) {
        C37601jo c37601jo = (C37601jo) C273418w.A0D(friendRequestItemProcessor.A03);
        FbUserSession fbUserSession = friendRequestItemProcessor.A00;
        boolean zA1X = C18N.A1X(C37601jo.A00(c37601jo), 36322985102495384L);
        int iA02 = ((C37601jo) C273418w.A0D(friendRequestItemProcessor.A03)).A02(fbUserSession) + i3;
        return zA1X ? Math.max(iA02 + i, i2 + 1) : iA02;
    }
}

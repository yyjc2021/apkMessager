package com.facebook.messaging.friending.plugins.friendrequestinboxviewbinders.hscrollitemviewbinder;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;
import p000X.C0X0;
import p000X.C18O;
import p000X.C18P;
import p000X.C21D;
import p000X.C24750yX;
import p000X.C24821Bly;
import p000X.C273418w;
import p000X.C27565Cxi;
import p000X.C27809D5j;
import p000X.C3RZ;
import p000X.C477828k;
import p000X.C673733r;
import p000X.D0X;
import p000X.DN1;
import p000X.InterfaceC875145m;
import p000X.InterfaceC877646s;
import p000X.InterfaceC88804Cb;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public final class FriendRequestHScrollItemViewBinderImplementation {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public InterfaceC875145m A03;
    public C273418w A04;
    public C27565Cxi A05;
    public C27809D5j A06;
    public D0X A07;
    public DN1 A08;
    public C3RZ A09;
    public C477828k A0A;
    public C21D A0B;
    public InterfaceC88804Cb A0C;
    public Function0 A0D;
    public Function0 A0E;

    public final C24821Bly A00(InterfaceC877646s interfaceC877646s, MigColorScheme migColorScheme) {
        C673733r c673733r = (C673733r) interfaceC877646s;
        ImmutableList immutableList = c673733r.A03;
        Function0 function0 = immutableList.isEmpty() ? this.A0E : this.A0D;
        ImmutableList immutableList2 = c673733r.A03;
        boolean z = (!immutableList2.isEmpty() && c673733r.A01 > immutableList2.size()) || c673733r.A00 > c673733r.A02.size();
        FbUserSession fbUserSession = this.A02;
        ImmutableList immutableList3 = c673733r.A02;
        C21D c21d = this.A0B;
        C477828k c477828k = this.A0A;
        C27809D5j c27809D5j = this.A06;
        DN1 dn1 = this.A08;
        C3RZ c3rz = this.A09;
        C24750yX.A0H(fbUserSession, 1, immutableList3);
        C18P.A1K(c21d, c477828k);
        C24750yX.A0G(c27809D5j, 6);
        C18O.A1Q(dn1, 8, c3rz);
        C24750yX.A0G(function0, 11);
        C24821Bly c24821Bly = new C24821Bly();
        c24821Bly.A01 = fbUserSession;
        c24821Bly.A08 = immutableList3;
        c24821Bly.A09 = immutableList;
        c24821Bly.A05 = c21d;
        c24821Bly.A04 = c477828k;
        c24821Bly.A03 = c27809D5j;
        c24821Bly.A07 = migColorScheme;
        c24821Bly.A02 = dn1;
        c24821Bly.A06 = c3rz;
        c24821Bly.A0B = z;
        c24821Bly.A0A = function0;
        c24821Bly.A00 = 15;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24821Bly;
    }
}

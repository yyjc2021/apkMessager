package com.facebook.messaging.friending.plugins.pymkinboxviewbinders.hscrollitemviewbinder;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import p000X.AbstractC165617oR;
import p000X.AbstractC165637oT;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22359AkK;
import p000X.C0X0;
import p000X.C18N;
import p000X.C21D;
import p000X.C24750yX;
import p000X.C24834BmB;
import p000X.C26894ClJ;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C27518Cwa;
import p000X.C27809D5j;
import p000X.C29E;
import p000X.C37601jo;
import p000X.C44751xt;
import p000X.C44791xx;
import p000X.C58462jc;
import p000X.InterfaceC875145m;
import p000X.InterfaceC877646s;
import p000X.InterfaceC88804Cb;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class PeopleYouMayKnowHscrollViewBinderImplementation {
    public Context A00;
    public C0X0 A01;
    public FbUserSession A02;
    public InterfaceC875145m A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C27809D5j A07;
    public C27518Cwa A08;
    public C26894ClJ A09;
    public C44791xx A0A;
    public C44751xt A0B;
    public InterfaceC88804Cb A0C;
    public Function0 A0D;
    public Function1 A0E;

    public final C24834BmB A00(InterfaceC877646s interfaceC877646s, MigColorScheme migColorScheme) {
        C58462jc c58462jc;
        boolean z = AbstractC22359AkK.A04(((C21D) C273418w.A0D(this.A04)).A01) > C18N.A08(C37601jo.A00((C37601jo) C272118f.A01(66943)), 36604460076506301L) || ((c58462jc = ((C21D) C273418w.A0D(this.A04)).A00) != null && AbstractC22353AkE.A1Y(c58462jc));
        C44791xx c44791xx = this.A0A;
        if (c44791xx != null) {
            c44791xx.A03(interfaceC877646s);
        }
        ImmutableList immutableList = ((C29E) interfaceC877646s).A00;
        FbUserSession fbUserSession = this.A02;
        C21D c21d = (C21D) C273418w.A0D(this.A04);
        C27809D5j c27809D5j = this.A07;
        InterfaceC88804Cb interfaceC88804Cb = this.A0C;
        C44751xt c44751xt = this.A0B;
        Function0 function0 = this.A0D;
        Function1 function1 = this.A0E;
        C26894ClJ c26894ClJ = this.A09;
        AbstractC165637oT.A11(1, fbUserSession, immutableList, c21d);
        C24750yX.A0G(c27809D5j, 5);
        AbstractC165617oR.A1V(function1, 9, function0);
        C24834BmB c24834BmB = new C24834BmB();
        c24834BmB.A01 = fbUserSession;
        c24834BmB.A09 = immutableList;
        c24834BmB.A08 = migColorScheme;
        c24834BmB.A04 = c21d;
        c24834BmB.A02 = c27809D5j;
        c24834BmB.A07 = interfaceC88804Cb;
        c24834BmB.A05 = c44791xx;
        c24834BmB.A06 = c44751xt;
        c24834BmB.A0B = function1;
        c24834BmB.A0C = z;
        c24834BmB.A0A = function0;
        c24834BmB.A03 = c26894ClJ;
        c24834BmB.A00 = 15;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c24834BmB;
    }
}

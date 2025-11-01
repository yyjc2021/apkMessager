package com.facebook.xapp.messaging.aibot.psi.event;

import java.util.List;
import p000X.BTO;
import p000X.C18P;
import p000X.InterfaceC872644c;

/* loaded from: classes8.dex */
public final class OnPSIQueryResultShared implements InterfaceC872644c {
    public final long A00;
    public final BTO A01;
    public final CharSequence A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final boolean A06;
    public final boolean A07;

    public OnPSIQueryResultShared(BTO bto, CharSequence charSequence, String str, String str2, String str3, long j, boolean z, boolean z2) {
        C18P.A1J(str, bto);
        this.A04 = str;
        this.A02 = charSequence;
        this.A01 = bto;
        this.A00 = j;
        this.A03 = str2;
        this.A05 = str3;
        this.A07 = z;
        this.A06 = z2;
    }

    @Override // p000X.InterfaceC89144Dq
    public String A3X() {
        return "com.facebook.xapp.messaging.aibot.psi.event.OnPSIQueryResultShared";
    }

    @Override // p000X.InterfaceC872644c
    public List B4S() {
        return null;
    }
}

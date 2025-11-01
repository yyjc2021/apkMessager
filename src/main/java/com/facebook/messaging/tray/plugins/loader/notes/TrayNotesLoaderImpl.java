package com.facebook.messaging.tray.plugins.loader.notes;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.RegularImmutableMap;
import p000X.AbstractC29061Hl;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27791Ba;
import p000X.C3HV;

/* loaded from: classes2.dex */
public final class TrayNotesLoaderImpl {
    public C3HV A00;
    public ImmutableMap A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final Context A07;

    public TrayNotesLoaderImpl(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 2);
        this.A02 = fbUserSession;
        this.A07 = context;
        this.A04 = C27791Ba.A00(context, 83315);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 67406);
        this.A03 = C273518x.A00(68262);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 68268);
        ImmutableMap immutableMap = RegularImmutableMap.A03;
        C24750yX.A0C(immutableMap);
        this.A01 = immutableMap;
    }
}

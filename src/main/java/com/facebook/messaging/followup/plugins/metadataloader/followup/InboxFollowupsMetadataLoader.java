package com.facebook.messaging.followup.plugins.metadataloader.followup;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.util.Map;
import p000X.AnonymousClass288;
import p000X.AnonymousClass289;
import p000X.C273418w;
import p000X.C3UW;
import p000X.InterfaceC89254Ef;

/* loaded from: classes2.dex */
public final class InboxFollowupsMetadataLoader {
    public static final AnonymousClass289 A07;
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C3UW A04;
    public InterfaceC89254Ef A05;
    public Map A06;

    static {
        Parcelable.Creator creator = HeterogeneousMap.CREATOR;
        A07 = new AnonymousClass289(AnonymousClass288.class, "InboxFollowupsMetadataLoader");
    }
}

package com.facebook.messaging.communitymessaging.plugins.communitydeprecationnotice.communitydeprecationnoticeitemsupplier;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicReference;
import p000X.AbstractC066106z;
import p000X.AnonymousClass001;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C35611gH;
import p000X.C35641gK;
import p000X.C9HF;
import p000X.SIT;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class CommunityDeprecationNoticeItemSupplierImplementation {
    public final long A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C35611gH A04;
    public final AtomicReference A05;
    public final Context A06;
    public final C35641gK A07;
    public final String A08;

    public CommunityDeprecationNoticeItemSupplierImplementation(Context context, FbUserSession fbUserSession, C35611gH c35611gH, C35641gK c35641gK) {
        C18O.A1M(context, 1, c35611gH);
        this.A06 = context;
        this.A07 = c35641gK;
        this.A01 = fbUserSession;
        this.A04 = c35611gH;
        ThreadKey threadKey = c35641gK.A02;
        if (threadKey == null) {
            throw AnonymousClass001.A0O();
        }
        this.A00 = threadKey.A0w();
        this.A08 = c35641gK.A05;
        this.A03 = C273518x.A00(16414);
        this.A02 = C273318u.A01(context, 49455);
        this.A05 = new AtomicReference();
    }

    public static final String A00(CommunityDeprecationNoticeItemSupplierImplementation communityDeprecationNoticeItemSupplierImplementation) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("community_deprecation_notice_");
        sbA0k.append(communityDeprecationNoticeItemSupplierImplementation.A00);
        sbA0k.append('_');
        return AnonymousClass001.A0b(AbstractC066106z.A00(), sbA0k);
    }

    public final ImmutableList A01() {
        ImmutableList immutableListM410of;
        C9HF c9hf = (C9HF) this.A05.get();
        if (c9hf != null) {
            long j = this.A00;
            String str = this.A08;
            SIT sit = new SIT(null, SIT.A03);
            sit.A01 = c9hf;
            sit.A00 = j;
            sit.A02 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            immutableListM410of = ImmutableList.m411of((Object) sit);
        } else {
            immutableListM410of = ImmutableList.m410of();
        }
        C24750yX.A0F(immutableListM410of);
        return immutableListM410of;
    }
}

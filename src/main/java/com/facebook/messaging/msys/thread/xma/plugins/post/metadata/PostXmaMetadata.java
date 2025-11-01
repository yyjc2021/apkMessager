package com.facebook.messaging.msys.thread.xma.plugins.post.metadata;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;
import p000X.AbstractC061004r;
import p000X.C24750yX;
import p000X.C6DJ;

/* loaded from: classes4.dex */
public final class PostXmaMetadata {
    public final int A00;
    public final int A01;
    public final Context A02;
    public final C6DJ A03;
    public final FbUserSession A04;
    public static final Set A06 = AbstractC061004r.A0G(new Integer[]{5, 7});
    public static final Set A05 = AbstractC061004r.A0G(new Integer[]{4, 6});

    @NeverInline
    public PostXmaMetadata(Context context, FbUserSession fbUserSession, C6DJ c6dj, int i, int i2) {
        C24750yX.A0G(context, 4);
        this.A03 = c6dj;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = context;
        this.A04 = fbUserSession;
    }

    @NeverInline
    public static final boolean A00(int i) {
        Set set = A06;
        Integer numValueOf = Integer.valueOf(i);
        return (set.contains(numValueOf) || A05.contains(numValueOf) || i == 0) ? false : true;
    }
}

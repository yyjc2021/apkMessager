package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.677, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass677 implements OXY {
    public int A00;
    public int A01;

    @Override // p000X.OXY
    public ImmutableMap And(FbUserSession fbUserSession) {
        ImmutableMap immutableMapM424of = ImmutableMap.m424of((Object) "MeTabBadgeCountInfo", (Object) AbstractC18280lx.A0n(AbstractC10760Rg.A0s("\n        |  switchAccount:\t", "\n        |  smsTakeover:\t", "\n        |  unreadRequests:\t", this.A00, 0, this.A01)));
        C24750yX.A0C(immutableMapM424of);
        return immutableMapM424of;
    }

    @Override // p000X.OXY
    public ImmutableMap Ane() {
        return null;
    }

    @Override // p000X.OXY
    public String getName() {
        return "MeTabBadgeCount";
    }
}

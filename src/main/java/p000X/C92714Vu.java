package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableMap;

/* renamed from: X.4Vu */
/* loaded from: classes3.dex */
public final class C92714Vu implements OXY {
    public final C273418w A05 = C18N.A0L();
    public final C273418w A04 = C273518x.A00(16661);
    public final C273418w A03 = C273518x.A00(131160);
    public long A01 = -1;
    public String A02 = "no_trigger";
    public int A00 = -1;

    @Override // p000X.OXY
    public ImmutableMap And(FbUserSession fbUserSession) {
        StringBuilder sb = new StringBuilder("\n");
        sb.append("  ");
        sb.append("launchFromDiodeTimestamp: ");
        sb.append(this.A01);
        sb.append('\n');
        sb.append("  ");
        sb.append("trigger: ");
        sb.append(this.A02);
        sb.append('\n');
        sb.append("  ");
        sb.append("inboxCountFromDiode: ");
        sb.append(this.A00);
        sb.append('\n');
        return ImmutableMap.m424of((Object) "LaunchFromDiodeInfo", (Object) sb.toString());
    }

    @Override // p000X.OXY
    public ImmutableMap Ane() {
        return null;
    }

    @Override // p000X.OXY
    public String getName() {
        return "LaunchFromDiodeInfo";
    }
}

package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.presence.DefaultPresenceManager;
import com.facebook.presence.model.PresenceList;
import com.google.common.collect.ImmutableList;

/* renamed from: X.56J */
/* loaded from: classes4.dex */
public final class C56J implements InterfaceC88694Bl {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ DefaultPresenceManager A01;
    public final /* synthetic */ PresenceList A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ boolean A04;

    public C56J(FbUserSession fbUserSession, DefaultPresenceManager defaultPresenceManager, PresenceList presenceList, String str, boolean z) {
        this.A01 = defaultPresenceManager;
        this.A02 = presenceList;
        this.A03 = str;
        this.A04 = z;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC88694Bl
    public void Ch7() {
        C02M.A05("PresenceManager:onPresenceReceived", -1755913045);
        DefaultPresenceManager defaultPresenceManager = this.A01;
        C1YJ c1yj = defaultPresenceManager.A0h;
        c1yj.A04 = ((InterfaceC17960lN) defaultPresenceManager.A0M.A00.get()).now();
        ImmutableList immutableListM410of = ImmutableList.m410of();
        PresenceList presenceList = this.A02;
        if (presenceList != null) {
            immutableListM410of = presenceList.A00;
        }
        String strA00 = AbstractC83433u5.A00(DefaultPresenceManager.A06(defaultPresenceManager).A00());
        AnonymousClass214 anonymousClass214A02 = DefaultPresenceManager.A02(defaultPresenceManager);
        String str = this.A03;
        boolean z = this.A04;
        anonymousClass214A02.A02("DefaultPresenceManager", "[presence] Presence map received. topicName=%s fullList=%b size=%d transportType=%s", str, Boolean.valueOf(z), Integer.valueOf(immutableListM410of.size()), strA00);
        defaultPresenceManager.A00 = EnumC32091Xz.A04;
        if (z) {
            if (str == null || !str.equals("/t_p")) {
                DefaultPresenceManager.A0H(defaultPresenceManager);
            } else {
                defaultPresenceManager.A0Y(EnumC32091Xz.A06);
                DefaultPresenceManager.A0G(defaultPresenceManager);
            }
            c1yj.A02 = c1yj.A04;
            c1yj.A00 = immutableListM410of.size();
        }
        DefaultPresenceManager.A0E(this.A00, defaultPresenceManager, immutableListM410of, z);
    }
}

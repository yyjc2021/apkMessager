package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableMap;

/* loaded from: classes7.dex */
public final class H8T implements C4LW {

    /* renamed from: $t */
    public final int f2039$t;
    public final int A00;
    public final int A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public H8T(Object obj, Object obj2, Object obj3, int i, int i2, int i3) {
        this.f2039$t = i3;
        this.A03 = obj3;
        this.A00 = i;
        this.A04 = obj2;
        this.A02 = obj;
        this.A01 = i2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        if (this.f2039$t == 0) {
            C18960nH.A0I(F2j.__redex_internal_original_name, "Failed to fetch user from UserCache", th);
            F2j.A0A((F2j) this.A02, (User) this.A04, this.A00, this.A01, false);
            return;
        }
        GL7 gl7 = (GL7) this.A04;
        C273418w.A0G(gl7.A01);
        C273418w.A0G(gl7.A01);
        int i = this.A00;
        C03R c03rA17 = C18N.A17("retryCount", Integer.valueOf(i));
        int i2 = this.A01;
        C05A.A0D(AbstractC22356AkH.A1b("retryInterval", Integer.valueOf(i2), c03rA17));
        GL7.A00((FbUserSession) this.A02, gl7, th, i, i2);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        boolean z;
        if (this.f2039$t == 0) {
            User user = (User) obj;
            if (user != null) {
                F2j f2j = (F2j) this.A02;
                if (f2j.getHost() != null) {
                    F2j.A0A(f2j, (User) this.A04, this.A00, this.A01, C136906bI.A00(f2j.getChildFragmentManager(), new C35002Giu(this, 1), user));
                    return;
                }
                return;
            }
            return;
        }
        if (!AnonymousClass001.A0K().equals(obj)) {
            GL7 gl7 = (GL7) this.A04;
            C273418w.A0G(gl7.A01);
            C273418w.A0G(gl7.A01);
            C03R c03rA17 = C18N.A17("result", String.valueOf(obj));
            int i = this.A00;
            C03R c03rA0y = C18O.A0y("retryCount", i);
            int i2 = this.A01;
            C05A.A0D(c03rA17, c03rA0y, C18N.A17("retryInterval", Integer.valueOf(i2)));
            GL7.A00((FbUserSession) this.A02, gl7, null, i, i2);
            return;
        }
        InterfaceC22230Ai8 interfaceC22230Ai8 = (InterfaceC22230Ai8) this.A03;
        int i3 = this.A00;
        interfaceC22230Ai8.Bip("wakeup_infra", AbstractC10760Rg.A0V("retryCount:", i3));
        GL7 gl72 = (GL7) this.A04;
        C273418w.A0G(gl72.A01);
        C273418w.A0G(gl72.A01);
        C03S.A01(C18O.A0y("retryCount", i3));
        C8JM c8jm = (C8JM) AbstractC29061Hl.A04(gl72.A00, (AnonymousClass473) this.A02, 68187);
        String str = gl72.A07.A08;
        C62112rg c62112rgA02 = AbstractC187008qz.A02();
        if (c62112rgA02.isSampled()) {
            AbstractC165637oT.A1B(c62112rgA02, "rtc_infra_wakeup_done");
            z = true;
            C49W c49w = c8jm.A09;
            if (c49w.BV1()) {
                C40531pn c40531pn = (C40531pn) c49w;
                AbstractC165647oU.A10(c62112rgA02, c40531pn);
                AbstractC165637oT.A1A(c62112rgA02, c40531pn);
            }
            C8JM.A04(c62112rgA02, c8jm);
            String strA02 = C8JM.A02(c8jm);
            if (strA02 != null) {
                c62112rgA02.A7f("links_link_url", strA02);
            }
            c62112rgA02.A7f("funnel_session_id", c8jm.A08.A02());
            c62112rgA02.A6X("client_mono_time_ms", Long.valueOf(C8JM.A01(c8jm).now()));
        } else {
            z = false;
        }
        if (str != null) {
            if (z) {
                c62112rgA02.A7f("links_link_url", str);
                c62112rgA02.A6Z("event_details", ImmutableMap.m424of((Object) AbstractC56223RyW.A00(187), (Object) String.valueOf(i3)));
                c62112rgA02.Beo();
            }
        } else if (z) {
            c62112rgA02.A6Z("event_details", ImmutableMap.m424of((Object) AbstractC56223RyW.A00(187), (Object) String.valueOf(i3)));
            c62112rgA02.Beo();
        }
        C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s.", "rtc_infra_wakeup_done");
        GL7.A01(gl72);
        throw C0RU.createAndThrow();
    }
}

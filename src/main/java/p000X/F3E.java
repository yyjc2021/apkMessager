package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.links.api.VideoChatLink;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class F3E extends C8r3 {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public AbstractC89654Ge A07;

    public static final void A00(F3E f3e) {
        G45 g45;
        String strA00;
        ImmutableList immutableListBuild;
        User user;
        VideoChatLink videoChatLink = AbstractC165627oS.A0j(f3e.A05).A01;
        String strA01 = (videoChatLink == null || (user = videoChatLink.A06) == null) ? null : ((C2NL) C273418w.A0D(f3e.A06)).A01(user);
        if (f3e.A0U().isPresent()) {
            C35282GpP c35282GpP = (C35282GpP) f3e.A0U().get();
            g45 = new G45();
            C2N6.A06(c35282GpP);
            g45.A03 = c35282GpP.A03;
            g45.A04 = c35282GpP.A04;
            g45.A00 = c35282GpP.A00;
            g45.A01 = c35282GpP.A01;
            g45.A02 = c35282GpP.A02;
        } else {
            g45 = new G45();
        }
        if (f3e.A0V().isPresent()) {
            C34309GHn c34309GHn = (C34309GHn) C273418w.A0D(f3e.A03);
            Resources resourcesA0F = C18N.A0F(((InterfaceC36420HSa) f3e.A0V().get()).getContext());
            String string = null;
            if (AbstractC165627oS.A0j(f3e.A05).A01 != null) {
                VideoChatLink videoChatLink2 = AbstractC165627oS.A0j(f3e.A05).A01;
                C24750yX.A0F(videoChatLink2);
                String str = videoChatLink2.A0E;
                VideoChatLink videoChatLink3 = AbstractC165627oS.A0j(f3e.A05).A01;
                C24750yX.A0F(videoChatLink3);
                String str2 = videoChatLink3.A0M;
                if (str != null) {
                    string = (((C53532a3) C273418w.A0D(f3e.A04)).A01() ? ECK.A1E(str2, str, ' ') : ECK.A1E(str, str2, ' ')).toString();
                } else if (str2 != null) {
                    string = str2;
                }
            }
            AbstractC165627oS.A0j(f3e.A05).A0G();
            strA00 = C34309GHn.A00(resourcesA0F, c34309GHn, string, strA01);
        } else {
            strA00 = null;
        }
        g45.A01 = strA00;
        if (f3e.A0V().isPresent()) {
            ImmutableList.Builder builder = ImmutableList.builder();
            if (strA01 != null && strA01.length() != 0) {
                builder.add((Object) C18O.A0f(((InterfaceC36420HSa) f3e.A0V().get()).getContext(), strA01, 2132032199));
            }
            String strA09 = AbstractC165627oS.A0j(f3e.A05).A09();
            if (strA09 != null && strA09.length() != 0) {
                builder.add((Object) strA09);
            }
            immutableListBuild = builder.build();
        } else {
            immutableListBuild = ImmutableList.m410of();
        }
        C24750yX.A0C(immutableListBuild);
        g45.A00 = immutableListBuild;
        g45.A02 = AbstractC165627oS.A0j(f3e.A05).A09();
        g45.A03 = AbstractC165627oS.A0j(f3e.A05).A0F();
        g45.A04 = !(AbstractC165627oS.A0j(f3e.A05).A01 == null ? false : r0.A0S);
        boolean z = AbstractC165627oS.A0j(f3e.A05).A01 == null;
        C35282GpP c35282GpP2 = new C35282GpP();
        c35282GpP2.A03 = g45.A03;
        c35282GpP2.A04 = g45.A04;
        c35282GpP2.A05 = z;
        ImmutableList immutableList = g45.A00;
        C2N6.A07(immutableList, "subtitles");
        c35282GpP2.A00 = immutableList;
        c35282GpP2.A01 = g45.A01;
        c35282GpP2.A02 = g45.A02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        f3e.A0a(c35282GpP2);
    }

    @Override // p000X.C8r3
    public void A0W() {
        C8JM c8jm = (C8JM) C273418w.A0D(this.A02);
        String strA09 = AbstractC165627oS.A0j(this.A05).A09();
        C8JM.A07(c8jm, "close_meetup_scrim", strA09);
        C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s. Link: %s.", "close_meetup_scrim", strA09);
        AbstractC165627oS.A0j(this.A05).A0D(this.A07);
    }

    @Override // p000X.C8r3
    public /* bridge */ /* synthetic */ void A0Y(InterfaceC21975AdY interfaceC21975AdY) {
        C24750yX.A0G(interfaceC21975AdY, 0);
        C8JM c8jm = (C8JM) C273418w.A0D(this.A02);
        String strA09 = AbstractC165627oS.A0j(this.A05).A09();
        C8JM.A09(c8jm, "open_meetup_scrim", strA09, "call_controls_meetups_drawer");
        C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s. Link: %s.", "open_meetup_scrim", strA09);
        AbstractC165627oS.A0j(this.A05).A0C(this.A07);
        A00(this);
    }
}

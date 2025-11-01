package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.moderatorcontrols.ModeratorControlsImplementation;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.8MN */
/* loaded from: classes5.dex */
public final class C8MN {
    public long A00;
    public C8MO A01;
    public boolean A02;
    public boolean A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C8MP A0G;
    public final Set A0H;
    public final FbUserSession A0I;

    public C8MN(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A0I = fbUserSession;
        this.A01 = new C8MO();
        this.A0H = new CopyOnWriteArraySet();
        this.A0G = new C8MP(this);
        this.A0C = AbstractC29061Hl.A02(fbUserSession, 66876);
        this.A0D = C273318u.A00(66399);
        this.A0B = AbstractC29061Hl.A02(fbUserSession, 66079);
        this.A0E = C273518x.A00(16426);
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 65713);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 65971);
        this.A0F = AbstractC29061Hl.A02(fbUserSession, 68187);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 66419);
        this.A06 = AbstractC29061Hl.A02(fbUserSession, 65781);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 68124);
        this.A0A = C273318u.A00(66519);
        this.A00 = -1L;
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 68177);
    }

    public static String A00(C8MN c8mn) {
        C8MO c8mo = c8mn.A01;
        Set set = c8mo.A04;
        Boolean bool = c8mo.A01;
        Set set2 = c8mo.A05;
        EnumC198569Zn enumC198569Zn = c8mo.A00;
        Set set3 = c8mo.A08;
        C8JZ c8jz = new C8JZ(enumC198569Zn, c8mn.A03 ? bool : null, set2);
        if (set3 == null) {
            set3 = RegularImmutableSet.A05;
        }
        if (set == null) {
            set = RegularImmutableSet.A05;
        }
        return ((C175928Jc) c8mn.A0D.A00.get()).A00(new C175918Jb(c8jz, new C175908Ja(set3, set)));
    }

    public static final void A01(C8MN c8mn) {
        if (c8mn.A03) {
            ((C201009gD) C273418w.A0D(c8mn.A0C)).A00(EnumC175938Jd.A0E, A00(c8mn));
        }
    }

    public static final void A02(C8MN c8mn, String str) {
        ((InterfaceC22124Ag8) ((C8oM) C273418w.A0D(c8mn.A0A)).A01.getValue()).B1R(Long.valueOf(c8mn.A00)).AHB(str);
    }

    public static final boolean A03(C8MN c8mn) {
        C0M4 c0m4 = c8mn.A08.A00;
        if (((C49W) c0m4.get()).B7d().A01) {
            return ((C40531pn) ((C49W) c0m4.get())).A0Q || C8R2.A0N(C8QN.A01(((C40561pr) c8mn.A07.A00.get()).A01())).length > 2;
        }
        return false;
    }

    public void A04() {
        C9Z8 c9z8;
        int i;
        boolean zA1Y = C18O.A1Y(this.A01.A01, true);
        boolean z = !zA1Y;
        C191188zH.A03(AbstractC165627oS.A0l(this.A09), "CALL_UI", !zA1Y ? "SCREEN_SHARE_MODERATOR_ENABLE" : "SCREEN_SHARE_MODERATOR_DISABLE", null);
        this.A01.A01 = Boolean.valueOf(z);
        for (C1919492q c1919492q : this.A0H) {
            if (z) {
                c9z8 = C9Z8.A15;
                i = 2132026955;
            } else {
                c9z8 = C9Z8.A14;
                i = 2132026954;
            }
            ModeratorControlsImplementation moderatorControlsImplementation = c1919492q.A01;
            C273418w.A0E(moderatorControlsImplementation.A08).execute(new RunnableC21620ATs(c9z8, moderatorControlsImplementation, i));
        }
        A01(this);
    }

    @NeverInline
    public void A05(ImmutableSet immutableSet, Long l) {
        this.A00 = AbstractC93754aD.A0A(l);
        C8MO c8mo = this.A01;
        c8mo.A00 = EnumC198569Zn.SOFT_MUTE;
        c8mo.A05 = immutableSet;
        A01(this);
        C8MO c8mo2 = this.A01;
        c8mo2.A00 = null;
        c8mo2.A05 = RegularImmutableSet.A05;
        A02(this, "remote_mute_request_sent");
    }

    public final boolean A06() {
        return A03(this) && C18O.A1Y(this.A01.A02, true);
    }
}

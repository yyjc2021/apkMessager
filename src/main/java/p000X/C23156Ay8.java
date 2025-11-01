package p000X;

import androidx.lifecycle.ViewModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.models.AiThreadIdentifier;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.text.event.FocusTextEvent;
import com.facebook.xapp.messaging.threadview.surface.key.SurfaceKey;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ay8 */
/* loaded from: classes6.dex */
public final class C23156Ay8 extends ViewModel implements InterfaceC30163EAx {
    public C2ON A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public AiThreadIdentifier A07;
    public C34781ei A08;
    public EnumC28021Bz A09;
    public SurfaceKey A0A;
    public C23154Ay6 A0B;
    public InterfaceC43091uq A0C;
    public InterfaceC17500kW A0D;
    public C0WC A0E;
    public C0WC A0F;
    public C0WC A0G;
    public C0WC A0H;
    public C0WF A0I;
    public C0WF A0J;
    public C0WF A0K;
    public boolean A0L;
    public boolean A0M;

    public static BQS A00(B6C b6c) {
        return (BQS) ((C23156Ay8) b6c.viewModel$delegate.getValue()).A0E.getValue();
    }

    public static BQS A01(C23156Ay8 c23156Ay8) {
        return (BQS) c23156Ay8.A0E.getValue();
    }

    public static C23924BRb A02(C23156Ay8 c23156Ay8) {
        return ((BQS) c23156Ay8.A0E.getValue()).A01;
    }

    public static String A03(C23156Ay8 c23156Ay8) {
        return String.valueOf(c23156Ay8.A07.A01);
    }

    public static final String A04(C23156Ay8 c23156Ay8) {
        C23924BRb c23924BRbA02 = A02(c23156Ay8);
        if (c23924BRbA02 != null) {
            return c23924BRbA02.A0I;
        }
        return null;
    }

    public static final String A05(C23156Ay8 c23156Ay8) {
        C23924BRb c23924BRbA02 = A02(c23156Ay8);
        if (c23924BRbA02 != null) {
            return c23924BRbA02.A0H;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A06(C23156Ay8 c23156Ay8) {
        boolean z;
        c23156Ay8.A0L = false;
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(c23156Ay8.A05);
        C2ON c2on = c23156Ay8.A00;
        String strA04 = A04(c23156Ay8);
        String strA03 = A03(c23156Ay8);
        String strA05 = A05(c23156Ay8);
        String str = ((AiBotImmersiveRepository) C273418w.A0D(c23156Ay8.A04)).A06;
        C23924BRb c23924BRbA02 = A02(c23156Ay8);
        if (c23924BRbA02 != null) {
            z = c23924BRbA02.A0e;
        }
        C23924BRb c23924BRbA022 = A02(c23156Ay8);
        boolean z2 = c23924BRbA022 != null && c23924BRbA022.A00();
        long jA02 = C27862DAx.A02(strA04);
        long jA01 = C27862DAx.A01(strA03);
        if (strA03 == null) {
            strA05 = null;
        }
        C27862DAx.A05(c2on, c27862DAxA0N, Long.valueOf(jA02), Long.valueOf(jA01), "immersive_voice_connection_initiated", strA05, str, C27862DAx.A04(true, z, z2), C05A.A0E(), 0);
        C0WC c0wc = c23156Ay8.A0H;
        while (!c0wc.AH4(c0wc.getValue(), COB.A03)) {
        }
    }

    public static final void A07(C23156Ay8 c23156Ay8, ComposerEvent composerEvent) {
        InterfaceC43091uq interfaceC43091uq = c23156Ay8.A0C;
        BUu bUu = new BUu();
        bUu.A00 = composerEvent;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC43091uq.DGA(bUu);
    }

    public static final boolean A08(C23156Ay8 c23156Ay8, C23924BRb c23924BRb) {
        return c23924BRb != null && c23924BRb.A0f && c23156Ay8.A08.A1I(c23156Ay8.A01, c23924BRb.A0B);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A09() {
        boolean z;
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(this.A05);
        C2ON c2on = this.A00;
        String strA04 = A04(this);
        String strA03 = A03(this);
        String strA05 = A05(this);
        String str = ((AiBotImmersiveRepository) C273418w.A0D(this.A04)).A06;
        EnumC28021Bz enumC28021Bz = this.A09;
        int i = 2;
        if (!AbstractC18130li.A0V(enumC28021Bz.name(), "AI_HOME", false) && enumC28021Bz != EnumC28021Bz.A09) {
            if (enumC28021Bz == EnumC28021Bz.A2V) {
                i = 6;
            } else {
                i = 999;
                if (enumC28021Bz == EnumC28021Bz.A2g) {
                    i = 9;
                }
            }
        }
        boolean z2 = A01(this).A07;
        C23924BRb c23924BRbA02 = A02(this);
        if (c23924BRbA02 != null) {
            z = c23924BRbA02.A0e;
        }
        boolean zA1Y = AbstractC22360AkL.A1Y(A02(this), 1);
        long jA02 = C27862DAx.A02(strA04);
        long jA01 = C27862DAx.A01(strA03);
        if (strA03 == null) {
            strA05 = null;
        }
        C27862DAx.A05(c2on, c27862DAxA0N, Long.valueOf(jA02), Long.valueOf(jA01), "text_screen_shown", strA05, str, C27862DAx.A04(z2, z, zA1Y), C18O.A0x("agent_index", null), i);
        if (this.A0M) {
            this.A0M = false;
            A07(this, FocusTextEvent.A03);
        }
    }

    public final void A0A(ThreadKey threadKey) {
        C24750yX.A0G(threadKey, 0);
        if (threadKey.A14()) {
            CAq cAq = (CAq) C273418w.A0D(this.A03);
            long jA0w = threadKey.A0w();
            InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(cAq, 0);
            MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
            C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new DT2(2, jA0w, new CBW(cAq, interfaceExecutorC879147rA0P), cAq, mailboxFutureImplA04), false);
            C22388Ako.A04(mailboxFutureImplA04, this, 31);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x002c  */
    @Override // p000X.InterfaceC30163EAx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bfb() {
        boolean z;
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(this.A05);
        C2ON c2on = this.A00;
        String strA04 = A04(this);
        String strA03 = A03(this);
        String strA05 = A05(this);
        String str = ((AiBotImmersiveRepository) C273418w.A0D(this.A04)).A06;
        C23924BRb c23924BRbA02 = A02(this);
        if (c23924BRbA02 != null) {
            z = c23924BRbA02.A0e;
        }
        C23924BRb c23924BRbA022 = A02(this);
        boolean z2 = c23924BRbA022 != null && c23924BRbA022.A00();
        long jA02 = C27862DAx.A02(strA04);
        long jA01 = C27862DAx.A01(strA03);
        if (strA03 == null) {
            strA05 = null;
        }
        C27862DAx.A05(c2on, c27862DAxA0N, Long.valueOf(jA02), Long.valueOf(jA01), "voice_screen_x_button_clicked", strA05, str, C27862DAx.A04(true, z, z2), C05A.A0E(), 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    @Override // p000X.InterfaceC30163EAx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bfu(boolean z) {
        boolean z2;
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(this.A05);
        C2ON c2on = this.A00;
        String strA04 = A04(this);
        String strA03 = A03(this);
        String strA05 = A05(this);
        String str = ((AiBotImmersiveRepository) C273418w.A0D(this.A04)).A06;
        boolean zA08 = A08(this, A02(this));
        C23924BRb c23924BRbA02 = A02(this);
        if (c23924BRbA02 != null) {
            z2 = c23924BRbA02.A0e;
        }
        boolean zA1Y = AbstractC22360AkL.A1Y(A02(this), 1);
        long jA02 = C27862DAx.A02(strA04);
        long jA01 = C27862DAx.A01(strA03);
        if (strA03 == null) {
            strA05 = null;
        }
        C27862DAx.A05(c2on, c27862DAxA0N, Long.valueOf(jA02), Long.valueOf(jA01), "text_screen_icebreaker_clicked", strA05, str, C27862DAx.A04(zA08, z2, zA1Y), C05A.A0E(), 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0034  */
    @Override // p000X.InterfaceC30163EAx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bfv() {
        boolean z;
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(this.A05);
        C2ON c2on = this.A00;
        String strA04 = A04(this);
        String strA03 = A03(this);
        String strA05 = A05(this);
        String str = ((AiBotImmersiveRepository) C273418w.A0D(this.A04)).A06;
        boolean zA08 = A08(this, A02(this));
        C23924BRb c23924BRbA02 = A02(this);
        if (c23924BRbA02 != null) {
            z = c23924BRbA02.A0e;
        }
        C23924BRb c23924BRbA022 = A02(this);
        boolean z2 = c23924BRbA022 != null && c23924BRbA022.A00();
        long jA02 = C27862DAx.A02(strA04);
        long jA01 = C27862DAx.A01(strA03);
        if (strA03 == null) {
            strA05 = null;
        }
        C27862DAx.A05(c2on, c27862DAxA0N, Long.valueOf(jA02), Long.valueOf(jA01), "text_screen_icebreaker_impression", strA05, str, C27862DAx.A04(zA08, z, z2), C05A.A0E(), 0);
        C81093pf c81093pfA0O = AbstractC22357AkI.A0O(this.A06);
        c81093pfA0O.A02 = true;
        c81093pfA0O.A0D("icebreakers_shown");
        C81093pf.A01(c81093pfA0O);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    @Override // p000X.InterfaceC30163EAx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BhE() {
        boolean z;
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(this.A05);
        C2ON c2on = this.A00;
        String strA04 = A04(this);
        String strA03 = A03(this);
        String strA05 = A05(this);
        String str = ((AiBotImmersiveRepository) C273418w.A0D(this.A04)).A06;
        boolean zA08 = A08(this, A02(this));
        C23924BRb c23924BRbA02 = A02(this);
        if (c23924BRbA02 != null) {
            z = c23924BRbA02.A0e;
        }
        c27862DAxA0N.A0A(c2on, null, strA04, strA03, strA05, str, zA08, z, AbstractC22360AkL.A1Y(A02(this), 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x002c  */
    @Override // p000X.InterfaceC30163EAx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BhV() {
        boolean z;
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(this.A05);
        C2ON c2on = this.A00;
        String strA04 = A04(this);
        String strA03 = A03(this);
        String strA05 = A05(this);
        String str = ((AiBotImmersiveRepository) C273418w.A0D(this.A04)).A06;
        C23924BRb c23924BRbA02 = A02(this);
        if (c23924BRbA02 != null) {
            z = c23924BRbA02.A0e;
        }
        C23924BRb c23924BRbA022 = A02(this);
        boolean z2 = c23924BRbA022 != null && c23924BRbA022.A00();
        long jA02 = C27862DAx.A02(strA04);
        long jA01 = C27862DAx.A01(strA03);
        if (strA03 == null) {
            strA05 = null;
        }
        C27862DAx.A05(c2on, c27862DAxA0N, Long.valueOf(jA02), Long.valueOf(jA01), "voice_screen_text_input_clicked", strA05, str, C27862DAx.A04(true, z, z2), C05A.A0E(), 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0029  */
    @Override // p000X.InterfaceC30163EAx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bhj() {
        boolean z;
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(this.A05);
        C2ON c2on = this.A00;
        String strA04 = A04(this);
        String strA03 = A03(this);
        A05(this);
        String str = ((AiBotImmersiveRepository) C273418w.A0D(this.A04)).A06;
        C23924BRb c23924BRbA02 = A02(this);
        if (c23924BRbA02 != null) {
            z = c23924BRbA02.A0e;
        }
        c27862DAxA0N.A0B(c2on, null, strA04, strA03, str, z, AbstractC22360AkL.A1Y(A02(this), 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0034  */
    @Override // p000X.InterfaceC30163EAx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CFV() {
        boolean z;
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(this.A05);
        C2ON c2on = this.A00;
        String strA04 = A04(this);
        String strA03 = A03(this);
        String strA05 = A05(this);
        boolean z2 = A01(this).A04.A0U;
        String str = ((AiBotImmersiveRepository) C273418w.A0D(this.A04)).A06;
        C23924BRb c23924BRbA02 = A02(this);
        if (c23924BRbA02 != null) {
            z = c23924BRbA02.A0e;
        }
        C23924BRb c23924BRbA022 = A02(this);
        boolean z3 = c23924BRbA022 != null && c23924BRbA022.A00();
        long jA02 = C27862DAx.A02(strA04);
        long jA01 = C27862DAx.A01(strA03);
        if (strA03 == null) {
            strA05 = null;
        }
        C27862DAx.A05(c2on, c27862DAxA0N, Long.valueOf(jA02), Long.valueOf(jA01), "voice_screen_mic_button_clicked", strA05, str, C27862DAx.A04(true, z, z3), C18O.A0x("new_mic_state", String.valueOf(z2)), 0);
    }
}

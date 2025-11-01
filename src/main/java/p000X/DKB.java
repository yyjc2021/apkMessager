package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;

/* loaded from: classes6.dex */
public abstract class DKB implements EB1 {
    public final Context A00;
    public final View A01;
    public final C0X0 A02;
    public final C2ON A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final MigColorScheme A08;
    public final boolean A09;

    public DKB(View view, C0X0 c0x0, C2ON c2on, FbUserSession fbUserSession, MigColorScheme migColorScheme, boolean z) {
        C18P.A1I(fbUserSession, migColorScheme);
        this.A04 = fbUserSession;
        this.A08 = migColorScheme;
        this.A03 = c2on;
        this.A02 = c0x0;
        this.A01 = view;
        this.A09 = z;
        this.A05 = AbstractC22354AkF.A0G();
        this.A06 = C273318u.A00(477);
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 82614);
        this.A00 = AbstractC93734aB.A0B(view);
    }

    private boolean A03() {
        return this instanceof C0E ? !((BST) AbstractC22356AkH.A0Q(((C0E) this).A00).A0D.getValue()).A05 : C23156Ay8.A00(((C0D) this).A00).A04.A0Q;
    }

    public C23924BRb A00() {
        return this instanceof C0E ? AbstractC22356AkH.A0Q(((C0E) this).A00).A06() : C23156Ay8.A00(((C0D) this).A00).A01;
    }

    public Integer A01() {
        return this instanceof C0E ? C0RG.A00 : AbstractC22355AkG.A0Q(((C0D) this).A00).A0I.getValue() == COB.A03 ? C0RG.A01 : C0RG.A0C;
    }

    public String A02() {
        return (this instanceof C0E ? AbstractC22356AkH.A0Q(((C0E) this).A00).A07 : (AiBotImmersiveRepository) C273418w.A0D(AbstractC22355AkG.A0Q(((C0D) this).A00).A04)).A06;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a A[PHI: r5
      0x002a: PHI (r5v3 boolean) = (r5v0 boolean), (r5v4 boolean) binds: [B:10:0x0028, B:8:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031 A[PHI: r5
      0x0031: PHI (r5v2 boolean) = (r5v0 boolean), (r5v3 boolean) binds: [B:10:0x0028, B:12:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    @Override // p000X.EB1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bop() {
        String str;
        String str2;
        boolean z;
        boolean z2;
        C23924BRb c23924BRbA00 = A00();
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(this.A07);
        C2ON c2on = this.A03;
        String str3 = null;
        if (c23924BRbA00 != null) {
            str = c23924BRbA00.A0I;
            str2 = c23924BRbA00.A0D;
            str3 = c23924BRbA00.A0H;
        } else {
            str = null;
            str2 = null;
        }
        Integer numA01 = A01();
        String strA02 = A02();
        if (c23924BRbA00 != null) {
            z = true;
            if (!c23924BRbA00.A0e) {
                z = false;
                if (c23924BRbA00 != null) {
                    z2 = c23924BRbA00.A00();
                }
            }
        }
        long jA00 = C27862DAx.A00(numA01, str);
        long jA01 = C27862DAx.A01(str2);
        if (str2 == null) {
            str3 = null;
        }
        C27862DAx.A05(c2on, c27862DAxA0N, Long.valueOf(jA00), Long.valueOf(jA01), "header_ai_studio_button_rendered", str3, strA02, C27862DAx.A04(true, z, z2), AbstractC27678Czn.A01(numA01), 0);
    }

    @Override // p000X.EB1
    public void Bq0() {
        String str;
        String str2;
        C23924BRb c23924BRbA00 = A00();
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(this.A07);
        C2ON c2on = this.A03;
        String str3 = null;
        if (c23924BRbA00 != null) {
            str = c23924BRbA00.A0I;
            str2 = c23924BRbA00.A0D;
            str3 = c23924BRbA00.A0H;
        } else {
            str = null;
            str2 = null;
        }
        c27862DAxA0N.A08(c2on, A01(), str, str2, str3, A02(), A03());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a A[PHI: r7
      0x002a: PHI (r7v3 boolean) = (r7v0 boolean), (r7v4 boolean) binds: [B:10:0x0028, B:8:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031 A[PHI: r7
      0x0031: PHI (r7v2 boolean) = (r7v0 boolean), (r7v3 boolean) binds: [B:10:0x0028, B:12:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    @Override // p000X.EB1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bv6() {
        String str;
        String str2;
        boolean z;
        boolean z2;
        C23924BRb c23924BRbA00 = A00();
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(this.A07);
        C2ON c2on = this.A03;
        String str3 = null;
        if (c23924BRbA00 != null) {
            str = c23924BRbA00.A0I;
            str2 = c23924BRbA00.A0D;
            str3 = c23924BRbA00.A0H;
        } else {
            str = null;
            str2 = null;
        }
        Integer numA01 = A01();
        String strA02 = A02();
        if (c23924BRbA00 != null) {
            z = true;
            if (!c23924BRbA00.A0e) {
                z = false;
                if (c23924BRbA00 != null) {
                    z2 = c23924BRbA00.A00();
                }
            }
        }
        long jA00 = C27862DAx.A00(numA01, str);
        long jA01 = C27862DAx.A01(str2);
        if (str2 == null) {
            str3 = null;
        }
        C27862DAx.A05(c2on, c27862DAxA0N, Long.valueOf(jA00), Long.valueOf(jA01), "header_ai_studio_button_clicked", str3, strA02, C27862DAx.A04(true, z, z2), AbstractC27678Czn.A01(numA01), 0);
        C22367AkT c22367AkTA0G = C18O.A0G();
        if (c22367AkTA0G != null) {
            Context context = this.A00;
            FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
            InterfaceC09800Mt[] interfaceC09800MtArr = C22367AkT.A09;
            if (AbstractC22357AkI.A0P(c22367AkTA0G.A00).A15(fbUserSessionA08)) {
                C22367AkT.A04(context, c2on, true);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030 A[PHI: r2
      0x0030: PHI (r2v6 boolean) = (r2v0 boolean), (r2v7 boolean) binds: [B:10:0x002e, B:8:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0037 A[PHI: r2
      0x0037: PHI (r2v5 boolean) = (r2v0 boolean), (r2v6 boolean) binds: [B:10:0x002e, B:12:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002d  */
    @Override // p000X.EB1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bv8() {
        String str;
        String str2;
        boolean z;
        boolean z2;
        C23924BRb c23924BRbA00 = A00();
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(this.A07);
        C2ON c2on = this.A03;
        String str3 = null;
        if (c23924BRbA00 != null) {
            str = c23924BRbA00.A0I;
            str2 = c23924BRbA00.A0D;
            str3 = c23924BRbA00.A0H;
        } else {
            str = null;
            str2 = null;
        }
        boolean z3 = !A03();
        Integer numA01 = A01();
        String strA02 = A02();
        if (c23924BRbA00 != null) {
            z = true;
            if (!c23924BRbA00.A0e) {
                z = false;
                if (c23924BRbA00 != null) {
                    z2 = c23924BRbA00.A00();
                }
            }
        }
        C24750yX.A0G(numA01, 5);
        long jA02 = C27862DAx.A02(str);
        long jA01 = C27862DAx.A01(str2);
        if (str2 == null) {
            str3 = null;
        }
        C27862DAx.A05(c2on, c27862DAxA0N, Long.valueOf(jA02), Long.valueOf(jA01), "header_speaker_button_clicked", str3, strA02, C27862DAx.A04(true, z, z2), AbstractC93754aD.A0y("state", AbstractC27678Czn.A00(numA01), AbstractC22357AkI.A14("new_mute_state", z3)), 0);
        if (this instanceof C0E) {
            ((C41768JnD) AbstractC22356AkH.A0Q(((C0E) this).A00).A09.getValue()).A04(!((BST) r2.A0C.getValue()).A05);
            return;
        }
        C23156Ay8 c23156Ay8A0Q = AbstractC22355AkG.A0Q(((C0D) this).A00);
        C23154Ay6 c23154Ay6 = c23156Ay8A0Q.A0B;
        boolean z4 = C23156Ay8.A01(c23156Ay8A0Q).A04.A0Q;
        MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = c23154Ay6.A04;
        if (metaAiRsysSdkRealTimeSession != null) {
            metaAiRsysSdkRealTimeSession.A04(z4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0056  */
    @Override // p000X.EB1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bv9() {
        boolean z;
        boolean z2;
        boolean z3;
        C23924BRb c23924BRbA00 = A00();
        if (c23924BRbA00 != null) {
            ThreadKey threadKey = c23924BRbA00.A0B;
            FbUserSession fbUserSession = this.A04;
            View view = this.A01;
            MigColorScheme migColorScheme = this.A08;
            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
            C2ON c2on = this.A03;
            String str = c23924BRbA00.A0I;
            BTM btm = c23924BRbA00.A0A;
            Uri uri = (Uri) btm.A00;
            boolean zA13 = threadKey.A13();
            C0M4 c0m4 = this.A05.A00;
            boolean zA1X = C18N.A1X(C1CO.A04(c0m4), 72342406204367610L);
            boolean zA1W = C18O.A1W(c23924BRbA00.A07, EnumC25983CMd.ONLY_ME);
            boolean z4 = c23924BRbA00.A0Z;
            if (AbstractC22355AkG.A1Z(fbUserSession, btm.A01)) {
                z = C18N.A1X(C1CO.A09(c0m4), 2342168481099831829L);
            }
            if (!c23924BRbA00.A0c) {
                z2 = false;
            } else if (this.A09) {
                c0m4.get();
                if (C18N.A1X(C1CO.A05(fbUserSession), 72340890083334277L)) {
                    z2 = true;
                }
            } else if (C18N.A1X(C1CO.A04(c0m4), 72340890083530886L)) {
            }
            if (c23924BRbA00.A0X) {
                z3 = C18N.A1X(C1CO.A04(c0m4), 72341650292743591L);
            }
            AbstractC26257CaS.A00(uri, view, c2on, fbUserSession, c45761zkA0O, migColorScheme, str, C29692Dwl.A00(this, c23924BRbA00, 30), C29692Dwl.A00(this, c23924BRbA00, 31), C29692Dwl.A00(this, c23924BRbA00, 32), C29692Dwl.A00(this, threadKey, 33), C29692Dwl.A00(this, c23924BRbA00, 34), C29692Dwl.A00(this, c23924BRbA00, 35), C29692Dwl.A00(this, c23924BRbA00, 36), C29692Dwl.A00(this, c23924BRbA00, 37), C18N.A1X(C1CO.A04(c0m4), 72343329622206319L) ? C29684Dwd.A01(this, 31) : null, true, zA13, zA1X, zA1W, z4, z, z2, z3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a A[PHI: r5
      0x002a: PHI (r5v3 boolean) = (r5v0 boolean), (r5v4 boolean) binds: [B:10:0x0028, B:8:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031 A[PHI: r5
      0x0031: PHI (r5v2 boolean) = (r5v0 boolean), (r5v3 boolean) binds: [B:10:0x0028, B:12:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    @Override // p000X.EB1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void ByF() {
        String str;
        String str2;
        boolean z;
        boolean z2;
        C23924BRb c23924BRbA00 = A00();
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(this.A07);
        C2ON c2on = this.A03;
        String str3 = null;
        if (c23924BRbA00 != null) {
            str = c23924BRbA00.A0I;
            str2 = c23924BRbA00.A0D;
            str3 = c23924BRbA00.A0H;
        } else {
            str = null;
            str2 = null;
        }
        Integer numA01 = A01();
        String strA02 = A02();
        if (c23924BRbA00 != null) {
            z = true;
            if (!c23924BRbA00.A0e) {
                z = false;
                if (c23924BRbA00 != null) {
                    z2 = c23924BRbA00.A00();
                }
            }
        }
        long jA00 = C27862DAx.A00(numA01, str);
        long jA01 = C27862DAx.A01(str2);
        if (str2 == null) {
            str3 = null;
        }
        C27862DAx.A05(c2on, c27862DAxA0N, Long.valueOf(jA00), Long.valueOf(jA01), "header_more_menu_button_rendered", str3, strA02, C27862DAx.A04(true, z, z2), AbstractC27678Czn.A01(numA01), 0);
    }

    @Override // p000X.EB1
    public void CGs() {
        B6C b6c;
        Cx0 cx0;
        if (!(this instanceof C0D) || (cx0 = (b6c = ((C0D) this).A00).keyboardInsetManager) == null) {
            return;
        }
        cx0.A00(C29684Dwd.A01(b6c, 5));
    }

    @Override // p000X.EB1
    public void CMl() {
        C23924BRb c23924BRbA00 = A00();
        if (c23924BRbA00 != null) {
            ((HTL) C273418w.A0D(this.A06)).A14(this.A00, this.A04, new DR1(this, 0)).DAf(c23924BRbA00.A0B, 0, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a A[PHI: r5
      0x002a: PHI (r5v3 boolean) = (r5v0 boolean), (r5v4 boolean) binds: [B:10:0x0028, B:8:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0031 A[PHI: r5
      0x0031: PHI (r5v2 boolean) = (r5v0 boolean), (r5v3 boolean) binds: [B:10:0x0028, B:12:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    @Override // p000X.EB1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CMp() {
        String str;
        String str2;
        boolean z;
        boolean z2;
        C23924BRb c23924BRbA00 = A00();
        C27862DAx c27862DAxA0N = AbstractC22357AkI.A0N(this.A07);
        C2ON c2on = this.A03;
        String str3 = null;
        if (c23924BRbA00 != null) {
            str = c23924BRbA00.A0I;
            str2 = c23924BRbA00.A0D;
            str3 = c23924BRbA00.A0H;
        } else {
            str = null;
            str2 = null;
        }
        Integer numA01 = A01();
        String strA02 = A02();
        if (c23924BRbA00 != null) {
            z = true;
            if (!c23924BRbA00.A0e) {
                z = false;
                if (c23924BRbA00 != null) {
                    z2 = c23924BRbA00.A00();
                }
            }
        }
        long jA00 = C27862DAx.A00(numA01, str);
        long jA01 = C27862DAx.A01(str2);
        if (str2 == null) {
            str3 = null;
        }
        C27862DAx.A05(c2on, c27862DAxA0N, Long.valueOf(jA00), Long.valueOf(jA01), "header_rendered", str3, strA02, C27862DAx.A04(true, z, z2), AbstractC27678Czn.A01(numA01), 0);
    }
}

package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.crypto.gen.CryptoE2eeModel;
import com.facebook.user.model.UserKey;
import com.google.common.base.Objects;

/* renamed from: X.981, reason: invalid class name */
/* loaded from: classes5.dex */
public final class AnonymousClass981 implements InterfaceC22199AhX {
    public C98J A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;
    public final C273418w A05;
    public final C80113nm A06;
    public final Context A07;
    public final FbUserSession A08;
    public final C4H8 A09;
    public final String A0A;

    public AnonymousClass981(Context context, FbUserSession fbUserSession, String str, String str2) {
        C18Q.A0W(context, fbUserSession, str);
        this.A07 = context;
        this.A08 = fbUserSession;
        this.A0A = str;
        this.A05 = AbstractC165607oQ.A0O();
        this.A06 = AbstractC79973nY.A02(str2);
        this.A09 = new C90k(this, 2);
    }

    public static final void A00(AnonymousClass981 anonymousClass981) {
        boolean z;
        C176128Kb c176128Kb;
        C98E c98e;
        UserKey userKey;
        String strA06;
        C8MC c8mcB4a = ((C4FH) AbstractC29061Hl.A04(anonymousClass981.A07, anonymousClass981.A08, 65714)).B4a(anonymousClass981.A0A);
        if (c8mcB4a != null) {
            String str = c8mcB4a.A09;
            C8MA c8ma = c8mcB4a.A03;
            boolean z2 = c8ma.A08;
            boolean z3 = c8ma.A06;
            boolean z4 = C8R2.A08(AbstractC165637oT.A0i(anonymousClass981.A06)).size() <= 2;
            if (Objects.equal(Boolean.valueOf(z2), Boolean.valueOf(anonymousClass981.A02))) {
                z = false;
            } else {
                anonymousClass981.A02 = z2;
                C98J c98j = anonymousClass981.A00;
                if (c98j != null && (userKey = (c98e = (c176128Kb = c98j.A00).A0f).A06) != null && C8r3.A0S(c176128Kb) && !c98e.A07) {
                    C4FH c4fh = (C4FH) C273418w.A0D(c176128Kb.A0B);
                    String str2 = userKey.f3830id;
                    C24750yX.A0C(str2);
                    C8MC c8mcB4a2 = c4fh.B4a(str2);
                    if (c8mcB4a2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String strA01 = C8MF.A01(c8mcB4a2);
                    InterfaceC22199AhX interfaceC22199AhX = c176128Kb.A03;
                    if (interfaceC22199AhX == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    boolean zBZp = interfaceC22199AhX.BZp();
                    C185848of c185848of = (C185848of) C273418w.A0D(c176128Kb.A0S);
                    if (zBZp) {
                        strA06 = (strA01 == null || strA01.length() == 0) ? c185848of.A00.getString(2132035381) : AbstractC93744aC.A0l(c185848of.A00.getResources(), strA01, 2132035380);
                        C24750yX.A0F(strA06);
                    } else {
                        C80023nd c80023ndA0M = C8r3.A0M(c176128Kb);
                        String str3 = userKey.f3830id;
                        C24750yX.A0C(str3);
                        strA06 = c185848of.A06(strA01, C8JG.A02(c80023ndA0M, str3), true);
                    }
                    View view = (View) ((InterfaceC22321Aji) C8r3.A0N(c176128Kb));
                    C24750yX.A0G(strA06, 0);
                    AbstractC49542Gf.A07(view, strA06);
                }
                z = true;
            }
            if (!Objects.equal(str, anonymousClass981.A01) || z3 != anonymousClass981.A04 || z4 != anonymousClass981.A03) {
                anonymousClass981.A01 = str;
                anonymousClass981.A04 = z3;
                anonymousClass981.A03 = z4;
            } else if (!z) {
                return;
            }
            C98J c98j2 = anonymousClass981.A00;
            if (c98j2 != null) {
                C176128Kb.A0C(c98j2.A00);
            }
        }
    }

    @Override // p000X.InterfaceC22199AhX
    public String AX2(Context context) {
        int i;
        C24750yX.A0G(context, 0);
        C8MC c8mcB4a = ((C4FH) AbstractC29061Hl.A04(context, this.A08, 65714)).B4a(this.A0A);
        if (c8mcB4a == null) {
            C273418w.A06(this.A05).DBI("RemoteParticipantAccessibilityManager", "ParticipantInfo not found, using fallback label");
            return C18N.A0t(context, 2132031528);
        }
        String str = c8mcB4a.A09;
        if (str == null) {
            str = "";
        }
        C24750yX.A0C(str);
        C8MA c8ma = c8mcB4a.A03;
        boolean z = c8ma.A08;
        boolean z2 = c8ma.A06;
        C80113nm c80113nm = this.A06;
        boolean z3 = C8R2.A08((CallModel) AbstractC165607oQ.A0u(c80113nm).A00(CallModel.class)).size() <= 2;
        CryptoE2eeModel cryptoE2eeModel = (CryptoE2eeModel) AbstractC165607oQ.A0u(c80113nm).A00(CryptoE2eeModel.class);
        boolean z4 = false;
        if (cryptoE2eeModel != null && cryptoE2eeModel.mode == 2 && C8R2.A00((CallModel) AbstractC165607oQ.A0u(c80113nm).A00(CallModel.class)) > 1) {
            z4 = true;
        }
        if (z) {
            if (z2) {
                if (z3) {
                    i = 2132032400;
                    if (z4) {
                        i = 2132032401;
                    }
                } else {
                    i = 2132031520;
                    if (z4) {
                        i = 2132031525;
                    }
                }
            } else if (z3) {
                i = 2132031533;
                if (z4) {
                    i = 2132031534;
                }
            } else {
                i = 2132031526;
                if (z4) {
                    i = 2132031527;
                }
            }
        } else if (z2) {
            if (z3) {
                i = 2132031529;
                if (z4) {
                    i = 2132031530;
                }
            } else {
                i = 2132031521;
                if (z4) {
                    i = 2132031522;
                }
            }
        } else if (z3) {
            i = 2132031531;
            if (z4) {
                i = 2132031532;
            }
        } else {
            i = 2132031523;
            if (z4) {
                i = 2132031524;
            }
        }
        String strA0f = C18O.A0f(context, str, i);
        if (strA0f != null) {
            return strA0f;
        }
        C24750yX.A0F(strA0f);
        return strA0f;
    }

    @Override // p000X.InterfaceC22199AhX
    public boolean BZp() {
        return this.A02;
    }

    @Override // p000X.InterfaceC22199AhX
    public void DCK(C98J c98j) {
        C24750yX.A0G(c98j, 0);
        this.A00 = c98j;
        InterfaceC89804Gu interfaceC89804Gu = (InterfaceC89804Gu) AbstractC29061Hl.A04(this.A07, this.A08, 65714);
        C4H8 c4h8 = this.A09;
        interfaceC89804Gu.A6Q(c4h8);
        c4h8.CJE();
    }

    @Override // p000X.InterfaceC22199AhX
    public void DDI() {
        ((InterfaceC89804Gu) AbstractC29061Hl.A04(this.A07, this.A08, 65714)).Coy(this.A09);
        this.A00 = null;
    }
}

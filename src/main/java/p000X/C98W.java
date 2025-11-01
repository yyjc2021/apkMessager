package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function0;

/* renamed from: X.98W, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C98W implements InterfaceC22199AhX {
    public C98J A00;
    public boolean A01;
    public EnumC174368Cd A02;
    public Function0 A03;
    public boolean A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C80113nm A08;
    public final Context A09;
    public final FbUserSession A0A;
    public final InterfaceC21965AdO A0B;
    public final AbstractC191298zS A0C;

    public C98W(Context context, FbUserSession fbUserSession, String str) {
        C18Q.A0W(str, fbUserSession, context);
        this.A0A = fbUserSession;
        this.A09 = context;
        this.A06 = AbstractC165607oQ.A0O();
        this.A05 = AbstractC29061Hl.A00(context, fbUserSession, 66073);
        this.A07 = AbstractC29061Hl.A00(context, fbUserSession, 65713);
        this.A08 = AbstractC79973nY.A02(str);
        this.A0C = new C1917191o(this, 7);
        this.A0B = new InterfaceC21965AdO() { // from class: X.98y
            @Override // p000X.InterfaceC21965AdO
            public void Bsm() {
                C98W.A00(this.A00);
            }
        };
    }

    public static final void A00(C98W c98w) {
        boolean z;
        C80023nd c80023ndA0u = AbstractC165607oQ.A0u(c98w.A08);
        boolean z2 = (c80023ndA0u == null || !C8JG.A00(c80023ndA0u).A00()) && AbstractC165637oT.A0m(c98w.A07).A09 == C0RG.A00;
        if (z2 != c98w.A04) {
            c98w.A04 = z2;
            z = true;
        } else {
            z = false;
        }
        EnumC174368Cd enumC174368Cd = ((C175338Gh) C273418w.A0D(c98w.A05)).A00;
        if (enumC174368Cd != c98w.A02) {
            c98w.A02 = enumC174368Cd;
        } else if (!z) {
            return;
        }
        C98J c98j = c98w.A00;
        if (c98j != null) {
            C176128Kb.A0C(c98j.A00);
        }
    }

    @Override // p000X.InterfaceC22199AhX
    public String AX2(Context context) {
        String string;
        String strA0f;
        C24750yX.A0G(context, 0);
        C80023nd c80023ndA0u = AbstractC165607oQ.A0u(this.A08);
        if ((c80023ndA0u == null || !C8JG.A00(c80023ndA0u).A00()) && AbstractC165637oT.A0m(this.A07).A09 == C0RG.A00) {
            EnumC174368Cd enumC174368Cd = ((C175338Gh) C273418w.A0D(this.A05)).A00;
            if (enumC174368Cd == null) {
                C273418w.A06(this.A06).DBI("SelfParticipantAccessibilityManager", "No camera direction available when camera is on");
                string = "";
            } else {
                string = context.getString(enumC174368Cd == EnumC174368Cd.FRONT ? 2132024829 : 2132024828);
                C24750yX.A0F(string);
            }
            strA0f = C18O.A0f(context, string, 2132024831);
        } else {
            strA0f = context.getString(2132024830);
        }
        String strA0s = AbstractC165617oR.A0s(context, strA0f, C18N.A0t(context, AbstractC165637oT.A0m(this.A07).A0R ? 2132024832 : 2132024833), 2132024827);
        C24750yX.A0C(strA0s);
        return strA0s;
    }

    @Override // p000X.InterfaceC22199AhX
    public boolean BZp() {
        return this.A04;
    }

    @Override // p000X.InterfaceC22199AhX
    public void DCK(C98J c98j) {
        C24750yX.A0G(c98j, 0);
        this.A00 = c98j;
        C0M4 c0m4 = this.A07.A00;
        C49W c49w = (C49W) c0m4.get();
        AbstractC191298zS abstractC191298zS = this.A0C;
        c49w.A7U(abstractC191298zS);
        this.A03 = this.A08.A01(new C190528y9(this, 4), true);
        C175338Gh c175338Gh = (C175338Gh) C273418w.A0D(this.A05);
        InterfaceC21965AdO interfaceC21965AdO = this.A0B;
        C24750yX.A0G(interfaceC21965AdO, 0);
        c175338Gh.A03.add(interfaceC21965AdO);
        abstractC191298zS.A06(AbstractC165627oS.A0u(c0m4).A09, AbstractC165627oS.A0u(c0m4).A09);
        abstractC191298zS.A02();
        interfaceC21965AdO.Bsm();
    }

    @Override // p000X.InterfaceC22199AhX
    public void DDI() {
        AbstractC165617oR.A0V(this.A07).CpX(this.A0C);
        Function0 function0 = this.A03;
        if (function0 != null) {
            function0.invoke();
        }
        this.A03 = null;
        C175338Gh c175338Gh = (C175338Gh) C273418w.A0D(this.A05);
        InterfaceC21965AdO interfaceC21965AdO = this.A0B;
        C24750yX.A0G(interfaceC21965AdO, 0);
        c175338Gh.A03.remove(interfaceC21965AdO);
        this.A00 = null;
    }
}

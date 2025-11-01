package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Aoq, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22628Aoq extends AbstractC22629Aor implements InterfaceC44383Kvl {
    public final C135566Xe A00;
    public final C22630Aos A01;
    public final C26279Cao A02;
    public final C36511HWn A03;
    public final String A04;
    public final Function2 A05;
    public final boolean A06;
    public final boolean A07;

    public C22628Aoq(C22639Ap1 c22639Ap1, C26279Cao c26279Cao, HX8 hx8, C36511HWn c36511HWn, String str, Function2 function2, boolean z, boolean z2) {
        C24750yX.A0G(c22639Ap1, 4);
        C135566Xe c135566Xe = hx8.A07 ? c22639Ap1.A01 : null;
        FbUserSession fbUserSession = c22639Ap1.A00;
        C22630Aos c22630Aos = new C22630Aos(fbUserSession, AbstractC93734aB.A1C(fbUserSession));
        this.A04 = str;
        this.A00 = c135566Xe;
        this.A03 = c36511HWn;
        this.A02 = c26279Cao;
        this.A01 = c22630Aos;
        this.A05 = function2;
        this.A06 = z;
        this.A07 = z2;
        new HWi(AnonymousClass001.A0t());
    }

    public static final String A00(C36509HWk c36509HWk, C22628Aoq c22628Aoq) {
        return (String) c22628Aoq.A05.invoke(c36509HWk.A03, c36509HWk.A04);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC44383Kvl
    public void ASW(C36509HWk c36509HWk, HUH huh) {
        C52819Pty c52819Pty;
        String strA00;
        CKK ckk;
        long j;
        float fA02;
        Map map;
        boolean zA0Q = C24750yX.A0Q(0, c36509HWk, huh);
        C135566Xe c135566Xe = this.A00;
        if (c135566Xe != null && this.A07) {
            int iA02 = (int) (huh.A02(c36509HWk) * 100.0f);
            int iA00 = (int) (AbstractC22363AkO.A00(c36509HWk, huh) * 100.0f);
            if (super.A02.get(A00(c36509HWk, this)) == null) {
                new BSO();
            }
            long j2 = huh.A00;
            Integer numValueOf = Integer.valueOf(iA02);
            Integer numValueOf2 = Integer.valueOf(iA00);
            Integer numA03 = huh.A03(c36509HWk);
            C24750yX.A0C(numA03);
            boolean zA1W = C18O.A1W(numA03, C0RG.A0C);
            Object objA00 = A00(c36509HWk, this);
            synchronized (c135566Xe) {
                C24750yX.A0G(objA00, 0);
                map = c135566Xe.A09;
                map.get(objA00);
            }
            C36511HWn c36511HWn = this.A03;
            C24750yX.A0C(huh.A03(c36509HWk));
            InterfaceC55946Rsz interfaceC55946RszCja = c36511HWn.A00.Cja();
            String strA002 = A00(c36509HWk, this);
            String str = this.A04;
            C24750yX.A0G(strA002, zA0Q ? 1 : 0);
            C22630Aos c22630Aos = this.A01;
            synchronized (c135566Xe) {
                C184638mJ c184638mJ = (C184638mJ) map.get(strA002);
                if (c184638mJ == null) {
                    if (!zA1W || !c135566Xe.A01.A01) {
                        c184638mJ = new C184638mJ(strA002, str);
                        map.put(strA002, c184638mJ);
                    }
                }
                c184638mJ.A00 = interfaceC55946RszCja;
                C135566Xe.A06(c184638mJ, null, null, numValueOf2, null, null, null, null, null, numValueOf, null, j2);
                if (zA1W) {
                    Op1 op1A00 = C135566Xe.A00(c135566Xe, c184638mJ);
                    c22630Aos.A00(op1A00, Boolean.valueOf(zA0Q), op1A00.A05);
                    map.remove(strA002);
                }
            }
            return;
        }
        int iIntValue = huh.A03(c36509HWk).intValue();
        if (iIntValue != 0) {
            if (iIntValue == zA0Q) {
                if (this.A06) {
                    return;
                }
                fA02 = huh.A02(c36509HWk);
                if (c135566Xe != null) {
                    String strA003 = A00(c36509HWk, this);
                    C24750yX.A0G(strA003, 0);
                    c135566Xe.A0A.get(strA003);
                    c52819Pty = null;
                    strA00 = A00(c36509HWk, this);
                    ckk = CKK.A09;
                    j = huh.A00;
                    C135566Xe.A05(new C28041DJm(ckk, c52819Pty, this, strA00, fA02, j), c135566Xe, this.A01);
                }
                return;
            }
            if (c135566Xe == null) {
                return;
            }
            String strA004 = A00(c36509HWk, this);
            C24750yX.A0G(strA004, 0);
            c135566Xe.A0A.get(strA004);
            c52819Pty = null;
            strA00 = A00(c36509HWk, this);
            ckk = CKK.A05;
        } else {
            if (c135566Xe == null) {
                return;
            }
            String strA005 = A00(c36509HWk, this);
            C24750yX.A0G(strA005, 0);
            c135566Xe.A0A.get(strA005);
            InterfaceC55946Rsz interfaceC55946RszAnf = this.A03.A00.Anf();
            c52819Pty = interfaceC55946RszAnf instanceof C52819Pty ? (C52819Pty) interfaceC55946RszAnf : null;
            strA00 = A00(c36509HWk, this);
            ckk = CKK.A02;
        }
        j = huh.A00;
        fA02 = 0.0f;
        C135566Xe.A05(new C28041DJm(ckk, c52819Pty, this, strA00, fA02, j), c135566Xe, this.A01);
    }
}

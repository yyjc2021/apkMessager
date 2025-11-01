package p000X;

import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes6.dex */
public final class DPZ implements InterfaceC30147EAh {
    public int A00;
    public int A01;
    public long A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public boolean A06;

    private final boolean A00() {
        C273418w.A0G(this.A04);
        return C18N.A1X(C1CO.A0B(this.A03, 0), 36324428208166450L) && this.A00 >= C18N.A08(C273418w.A09(this.A04), 36605903185059646L);
    }

    @Override // p000X.InterfaceC30147EAh
    public EnumC34131dQ As2() {
        return !AuR() ? EnumC34131dQ.A5u : EnumC34131dQ.A1o;
    }

    @Override // p000X.InterfaceC30147EAh
    public boolean AuR() {
        if (this.A06) {
            return ((C27524Cwg) C273418w.A0D(this.A05)).A00(this.A03, this.A02);
        }
        return false;
    }

    @Override // p000X.InterfaceC30147EAh
    public String BDI() {
        return "update_contact_info";
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    @Override // p000X.InterfaceC30147EAh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String BGp(Resources resources) throws Resources.NotFoundException {
        String string;
        if (this.A06) {
            if (((C27524Cwg) C273418w.A0D(this.A05)).A00(this.A03, this.A02)) {
                string = AbstractC93744aC.A0l(resources, AbstractC22354AkF.A0y((C78543ks) C273418w.A0D(((C27524Cwg) C273418w.A0D(this.A05)).A02), C0RG.A04, AbstractC22355AkG.A04(this.A01)), 2132031900);
            } else {
                int i = A00() ? 2132031901 : 2132031898;
                string = resources.getString(i);
            }
        }
        C24750yX.A0F(string);
        return string;
    }

    @Override // p000X.InterfaceC30147EAh
    public String BK1(Resources resources) {
        int i;
        if (this.A06) {
            if (((C27524Cwg) C273418w.A0D(this.A05)).A00(this.A03, this.A02)) {
                i = 2132031908;
            } else {
                i = 2132031911;
                if (A00()) {
                    i = 2132031909;
                }
            }
        } else {
            i = 2132031906;
        }
        return AbstractC93744aC.A0k(resources, i);
    }
}

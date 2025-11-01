package p000X;

import com.facebook.messaging.lockbox.LockBoxStorageManager;

/* loaded from: classes11.dex */
public final class THD {
    public C27425Cus A00;
    public T9r A01;
    public C33801cn A02;
    public U9X A03;
    public LockBoxStorageManager A04;
    public InterfaceC75803de A05;
    public boolean A06;

    public static final void A00(CP8 cp8, C22I c22i, String str) {
        C23227AzL c23227AzL;
        Exception exc = null;
        if ((cp8 instanceof C23227AzL) && (c23227AzL = (C23227AzL) cp8) != null) {
            exc = c23227AzL.A00;
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("when ");
        sbA0k.append(str);
        C18960nH.A0F("LocalStorageManager", AnonymousClass001.A0Z(exc, " got Fetch TPID Error: ", sbA0k));
        c22i.A05(new C0UP(exc));
    }

    public final C22I A01() {
        C22I c22iA00 = C22I.A00();
        U9X u9x = this.A03;
        if (u9x != null) {
            u9x.AV3("FETCH_TPID_API_START");
        }
        C58828TdM.A00(this.A00.A00(), c22iA00, this, 1);
        return c22iA00;
    }

    public final C22I A02() {
        C22I c22iA00 = C22I.A00();
        C58828TdM.A00(this.A00.A00(), c22iA00, this, 4);
        return c22iA00;
    }

    public final C22I A03() {
        C22I c22iA00 = C22I.A00();
        U9X u9x = this.A03;
        if (u9x != null) {
            u9x.AV3("FETCH_TPID_API_START");
        }
        C58828TdM.A00(this.A00.A00(), c22iA00, this, 5);
        return c22iA00;
    }

    public final C22I A04(String str) {
        C22I c22iA00;
        C48Y c58820TdE;
        C24750yX.A0G(str, 0);
        C22I c22iA002 = C22I.A00();
        if (!this.A06) {
            c22iA00 = C22I.A00();
            C33801cn c33801cn = this.A02;
            C58828TdM.A00(c33801cn.A00.A02(C39P.A03, str), c22iA00, this, 6);
            c58820TdE = new C58820TdE(c22iA002, 0);
        } else {
            if (this.A04 == null) {
                c22iA002.A05(new C23230AzO(S99.A00));
                return c22iA002;
            }
            LockBoxStorageManager.logger = this.A05;
            c22iA00 = LockBoxStorageManager.lockBoxGetSecretWithSourceAsync(str, AbstractC68933Dq.A00(C0RG.A00));
            c58820TdE = new C58828TdM(c22iA002, this, 7);
        }
        c22iA00.A04(c58820TdE);
        return c22iA002;
    }

    public final C22I A05(String str) {
        C24750yX.A0G(str, 0);
        C22I c22iA00 = C22I.A00();
        U9X u9x = this.A03;
        if (u9x != null) {
            u9x.AV3("FETCH_TPID_API_START");
        }
        this.A00.A00().A04(new C58823TdH(c22iA00, this, str, 0));
        return c22iA00;
    }
}

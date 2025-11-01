package p000X;

import android.content.Context;
import android.provider.Settings;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GKN {
    public static final String A07 = AbstractC10760Rg.A0Z("/", FQ1.A39.name());
    public static final String A08 = AbstractC10760Rg.A0Z("/", FQ1.A3A.name());
    public Context A00;
    public final C0M4 A01 = AbstractC93744aC.A0H();
    public final C0M4 A02;
    public final C0M4 A03;
    public final C58962lG A04;
    public final C0M4 A05;
    public final C0M4 A06;

    public GKN() {
        Context contextA00 = FbInjector.A00();
        this.A00 = contextA00;
        this.A02 = ECF.A0U(contextA00, 16843);
        this.A03 = C271818c.A00(32864);
        this.A05 = AbstractC93744aC.A0I(49239);
        this.A06 = C271818c.A00(66542);
        this.A04 = ECI.A0e();
    }

    /* JADX WARN: Finally extract failed */
    public void A00() throws FQN {
        if (Settings.Global.getInt(((C1068650b) this.A05.get()).A02, "auto_time", 0) != 0) {
            ((C182788iw) this.A06.get()).A00(0L);
            return;
        }
        FbUserSession fbUserSessionA01 = C1BN.A01();
        C81243pv c81243pvCfH = ((HOL) this.A02.get()).CfH();
        Gz1 gz1 = new Gz1();
        gz1.A02 = new C58952lF();
        gz1.A00 = fbUserSessionA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        try {
            try {
                FAq fAqA02 = ((C81233pu) this.A03.get()).A02(gz1, A08);
                C0M4 c0m4 = this.A01;
                long jA0D = C18P.A0D(c0m4);
                C58962lG c58962lG = this.A04;
                Long lValueOf = Long.valueOf(jA0D);
                C35734H0c c35734H0c = new C35734H0c();
                c35734H0c.time = lValueOf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                byte[] bArrA00 = c58962lG.A00(c35734H0c);
                int length = bArrA00.length;
                byte[] bArr = new byte[length + 1];
                System.arraycopy(bArrA00, 0, bArr, 1, length);
                GKF gkfA05 = c81243pvCfH.A05(fAqA02, A07, bArr);
                long jA0D2 = jA0D + ((C18P.A0D(c0m4) - jA0D) / 2);
                c81243pvCfH.A07();
                if (!gkfA05.A04) {
                    throw new FQN("Result was not success", gkfA05.A02);
                }
                Object obj = gkfA05.A03;
                if (obj == null) {
                    throw new FQN("empty response");
                }
                ((C182788iw) this.A06.get()).A00(jA0D2 - ((C35735H0d) obj).time.longValue());
            } catch (Exception unused) {
                throw new FQN("can not publish");
            }
        } catch (Throwable th) {
            c81243pvCfH.A07();
            throw th;
        }
    }
}

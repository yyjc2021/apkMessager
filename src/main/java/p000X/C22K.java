package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.22K */
/* loaded from: classes2.dex */
public final class C22K {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;

    public C22K(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A02 = C273518x.A00(67421);
        this.A06 = C273518x.A00(83197);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A04 = C273318u.A01(contextA00, 131125);
        this.A05 = AbstractC29061Hl.A02(fbUserSession, 131124);
        this.A03 = AbstractC29061Hl.A02(fbUserSession, 131741);
        this.A01 = AbstractC29061Hl.A02(fbUserSession, 82610);
    }

    @NeverInline
    public static final D9I A00(C22K c22k) {
        return (D9I) C273418w.A0D(c22k.A06);
    }

    @NeverInline
    public static final TVh A01(C22K c22k) {
        return (TVh) C273418w.A0D(c22k.A05);
    }

    private final void A02(String str) {
        A00(this).A08("eligibility_cancel_reason", str);
        A00(this).A02();
    }

    public C22I A03(Integer num) {
        C24750yX.A0G(num, 0);
        A00(this).A04(C0RG.A15, num);
        A00(this).A07("TRIGGER_EXPIRATION_MANUAL_CANCEL_INVOKED");
        C22I c22iA00 = C22I.A00();
        C22I c22iA002 = C22I.A00();
        ((C99364kY) C273418w.A0D(this.A01)).A00().addResultCallback(new C56234Ryi(c22iA002, this, 14));
        C22I.A02(c22iA002, this, c22iA00, 11);
        return c22iA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Integer A04() {
        Integer num;
        String str;
        Integer num2;
        Integer num3;
        Integer num4;
        String str2;
        Integer num5;
        Integer num6;
        A00(this).A04(C0RG.A1G, C0RG.A02);
        C0M4 c0m4 = this.A02.A00;
        if (((C22L) c0m4.get()).A01()) {
            A00(this).A07("TRIGGER_EXPIRATION_ME_CONFIG_ENABLED");
            if (((C46947MXo) C273418w.A0D(this.A03)).A00() <= 0) {
                str = "not_cutover";
            } else {
                A00(this).A07("TRIGGER_EXPIRATION_CUTOVER");
                if (((CZS) C273418w.A0D(this.A04)).A05(this.A00)) {
                    str = "eb_enabled";
                } else {
                    A00(this).A07("TRIGGER_EXPIRATION_EB_DISABLED_FOR_CURRENT_DEVICE");
                    if (((C22L) c0m4.get()).A00() < 0) {
                        str = "retention_days_inavlid";
                    } else {
                        A00(this).A07("TRIGGER_EXPIRATION_VALID_RETENTION_DAY");
                        num = C0RG.A00;
                        num2 = C0RG.A00;
                        if (num == num2) {
                            return num;
                        }
                        if (A05()) {
                            BT0 bt0A08 = A01(this).A08();
                            TVh tVhA01 = A01(this);
                            BT0 bt0 = new BT0(C18N.A1W(TVh.A02(tVhA01), AbstractC462821t.A01(TVh.A00(tVhA01), C1DM.A78)), TVh.A02(tVhA01).BGH(AbstractC462821t.A01(TVh.A00(tVhA01), C1DM.A79)), 3);
                            if (bt0A08.A01 && bt0A08.A00 != null) {
                                A02("state_sync_disabled");
                                num3 = C0RG.A0C;
                            } else if (!bt0.A01 || bt0.A00 == null) {
                                A00(this).A07("TRIGGER_EXPIRATION_STATE_SYNC_NOOP");
                                num3 = num2;
                            } else {
                                A00(this).A03();
                                num3 = C0RG.A0Y;
                            }
                        }
                        if (num3 != num2) {
                            return num3;
                        }
                        c0m4.get();
                        if (C18N.A1X(C1CO.A08(), 36320661523022492L)) {
                            TVh tVhA012 = A01(this);
                            if (!TVh.A02(tVhA012).Ac7(AbstractC462821t.A01(TVh.A00(tVhA012), C1DM.A73), false)) {
                                TVh tVhA013 = A01(this);
                                if (!TVh.A02(tVhA013).Ac7(AbstractC462821t.A01(TVh.A00(tVhA013), C1DM.A6p), false)) {
                                    A00(this).A07("TRIGGER_EXPIRATION_DATABASE_DROP_NOOP");
                                    num4 = num2;
                                }
                            }
                            A00(this).A03();
                            num4 = C0RG.A0N;
                        }
                        if (num4 != num2) {
                            return num4;
                        }
                        C0M4 c0m42 = this.A04.A00;
                        if (((CZS) c0m42.get()).A04()) {
                            A00(this).A07("TRIGGER_EXPIRATION_ME_ENABLED");
                            double dA01 = ((C119605kR) C273418w.A0D(r2.A02)).A01() / 1000000.0d;
                            C273418w.A0G(((CZS) c0m42.get()).A03);
                            C1BN.A0E(C18N.A0D());
                            if (dA01 < C18N.A0B(C1CO.A08(), 36602136498411648L) * 1000) {
                                A00(this).A07("TRIGGER_EXPIRATION_LOW_DISK_DETECTED");
                                long jA00 = ((C22L) c0m4.get()).A00();
                                c0m4.get();
                                C1BN.A0F(C18N.A0D(), null);
                                if (C18N.A1X(C1CO.A08(), 36320661522760346L)) {
                                    C46947MXo c46947MXo = (C46947MXo) C273418w.A0D(this.A03);
                                    long jA002 = c46947MXo.A00();
                                    if (jA002 <= 0 || jA00 < 0 || C273418w.A00(c46947MXo.A00) <= jA002 + (jA00 * 86400000)) {
                                        str2 = "not_n_days_passed_cutover";
                                    }
                                }
                                A00(this).A07("TRIGGER_EXPIRATION_N_DAYS_PASSED_CUTOVER");
                                num5 = num2;
                                if (num5 == num2) {
                                    return num5;
                                }
                                if (C18N.A1X(C1CO.A09(c0m4), 36320661524136609L)) {
                                    A02("force_skip_trigger");
                                    num6 = C0RG.A01;
                                } else {
                                    A00(this).A07("TRIGGER_EXPIRATION_NO_FORCE_SKIP_NEEDED");
                                    num6 = num2;
                                }
                                if (num6 != num2) {
                                    return num6;
                                }
                                A00(this).A03();
                                return C0RG.A0N;
                            }
                            str2 = "diskspace_not_low";
                        } else {
                            str2 = "me_disabled";
                        }
                        A02(str2);
                        num5 = C0RG.A01;
                        if (num5 == num2) {
                        }
                    }
                }
            }
        } else {
            str = "me_config_disabled";
        }
        A02(str);
        num = C0RG.A01;
        num2 = C0RG.A00;
        if (num == num2) {
        }
    }

    public boolean A05() {
        C273418w.A0G(this.A02);
        return C18N.A1X(C1CO.A08(), 36320661522629272L) && ((C46947MXo) C273418w.A0D(this.A03)).A00() > 0 && !((CZS) C273418w.A0D(this.A04)).A05(this.A00);
    }
}

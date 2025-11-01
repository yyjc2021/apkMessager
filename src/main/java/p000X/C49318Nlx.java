package p000X;

import android.os.Parcelable;
import com.facebook.account.recovery.common.protocol.AccountRecoverySendConfirmationCodeMethod$Result;
import com.facebook.account.recovery.common.protocol.AccountRecoveryValidateCodeMethod$Params;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.http.protocol.ApiErrorResult;
import redex.C$StoreFenceHelper;

/* renamed from: X.Nlx */
/* loaded from: classes9.dex */
public final class C49318Nlx implements C4G0 {
    public static String A0C;
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public InterfaceC76673fl A0B;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v5, types: [com.facebook.account.recovery.common.protocol.AccountRecoverySendConfirmationCodeMethod$Result] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Object] */
    @Override // p000X.C4G0
    public OperationResult BQf(C1NL c1nl) throws C79183m8 {
        Object parcelable;
        C1UK c1ukA0W;
        C0M4 c0m4;
        ?? A0c;
        String str = c1nl.A06;
        if (!"account_recovery_search_account".equals(str)) {
            if ("account_recovery_send_code".equals(str)) {
                Parcelable parcelable2 = c1nl.A00.getParcelable("accountRecoverySendCodeParamsKey");
                C1UK c1ukA0W2 = AbstractC44812L6r.A0W();
                A0c = (AccountRecoverySendConfirmationCodeMethod$Result) AbstractC44810L6p.A0c(c1nl.A02, AbstractC44810L6p.A0F(this.A08), c1ukA0W2, parcelable2);
                String str2 = A0c.mAutoConfMetadata;
                if (str2 != null) {
                    A0C = str2;
                }
                if (!A0c.mSuccess.booleanValue()) {
                    return OperationResult.A02(EnumC37701k2.OTHER);
                }
            } else {
                if ("account_recovery_validate_code".equals(str)) {
                    AccountRecoveryValidateCodeMethod$Params accountRecoveryValidateCodeMethod$Params = (AccountRecoveryValidateCodeMethod$Params) c1nl.A00.getParcelable("accountRecoveryValidateCodeParamsKey");
                    NFL nfl = (NFL) this.A06.get();
                    boolean zA1X = C18N.A1X(C18N.A0N(((C48242Mxj) this.A04.get()).A00), 2324140742420926922L);
                    String str3 = accountRecoveryValidateCodeMethod$Params.A0D;
                    String strA00 = str3;
                    if (zA1X) {
                        strA00 = nfl.A02(str3);
                    }
                    int iA00 = 0;
                    A0c = 0;
                    int i = 0;
                    do {
                        try {
                            C0M4 c0m42 = nfl.A01;
                            L8B.A03(c0m42, i);
                            String str4 = accountRecoveryValidateCodeMethod$Params.A0C;
                            String str5 = accountRecoveryValidateCodeMethod$Params.A09;
                            String str6 = accountRecoveryValidateCodeMethod$Params.A0E;
                            boolean zBooleanValue = Boolean.valueOf(accountRecoveryValidateCodeMethod$Params.A0B).booleanValue();
                            String str7 = accountRecoveryValidateCodeMethod$Params.A01;
                            String str8 = accountRecoveryValidateCodeMethod$Params.A00;
                            String str9 = accountRecoveryValidateCodeMethod$Params.A08;
                            String str10 = accountRecoveryValidateCodeMethod$Params.A03;
                            String str11 = accountRecoveryValidateCodeMethod$Params.A05;
                            String str12 = accountRecoveryValidateCodeMethod$Params.A0A;
                            String str13 = accountRecoveryValidateCodeMethod$Params.A02;
                            String str14 = accountRecoveryValidateCodeMethod$Params.A06;
                            String str15 = accountRecoveryValidateCodeMethod$Params.A04;
                            String str16 = A0C;
                            boolean z = accountRecoveryValidateCodeMethod$Params.A0F;
                            AccountRecoveryValidateCodeMethod$Params accountRecoveryValidateCodeMethod$Params2 = new AccountRecoveryValidateCodeMethod$Params();
                            accountRecoveryValidateCodeMethod$Params2.A0C = str4;
                            accountRecoveryValidateCodeMethod$Params2.A09 = str5;
                            accountRecoveryValidateCodeMethod$Params2.A0D = strA00;
                            accountRecoveryValidateCodeMethod$Params2.A0B = String.valueOf(zBooleanValue);
                            accountRecoveryValidateCodeMethod$Params2.A01 = str7;
                            accountRecoveryValidateCodeMethod$Params2.A00 = str8;
                            accountRecoveryValidateCodeMethod$Params2.A08 = str9;
                            accountRecoveryValidateCodeMethod$Params2.A0E = str6;
                            accountRecoveryValidateCodeMethod$Params2.A03 = str10;
                            accountRecoveryValidateCodeMethod$Params2.A05 = str11;
                            accountRecoveryValidateCodeMethod$Params2.A0A = str12;
                            accountRecoveryValidateCodeMethod$Params2.A02 = str13;
                            accountRecoveryValidateCodeMethod$Params2.A06 = str14;
                            accountRecoveryValidateCodeMethod$Params2.A04 = str15;
                            accountRecoveryValidateCodeMethod$Params2.A07 = str16;
                            accountRecoveryValidateCodeMethod$Params2.A0F = z;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C1UK c1ukA0W3 = AbstractC44812L6r.A0W();
                            A0c = AbstractC44810L6p.A0c(c1nl.A02, AbstractC44810L6p.A0F(this.A09), c1ukA0W3, accountRecoveryValidateCodeMethod$Params2);
                            L8B.A04(c0m42, i);
                            break;
                        } catch (C79183m8 e) {
                            ApiErrorResult apiErrorResult = e.result;
                            if (apiErrorResult != null) {
                                if (apiErrorResult.A00() == 418) {
                                    NFL.A01(nfl, 418, i);
                                    if (i == 0) {
                                        strA00 = NFL.A00(nfl, e, str3);
                                    } else {
                                        if (i != 1) {
                                            throw e;
                                        }
                                        strA00 = str3;
                                    }
                                    i++;
                                } else {
                                    iA00 = apiErrorResult.A00();
                                }
                            }
                            NFL.A01(nfl, iA00, i);
                            throw e;
                        }
                    } while (i < 3);
                }
                if (C18M.A00(906).equals(str)) {
                    parcelable = c1nl.A00.getParcelable("accountRecoveryValidateFlashCallParamsKey");
                    c1ukA0W = AbstractC44812L6r.A0W();
                    c0m4 = this.A0A;
                } else {
                    if (C18M.A00(905).equals(str)) {
                        Parcelable parcelable3 = c1nl.A00.getParcelable("accountRecoveryAppActivationsParamsKey");
                        return new OperationResult(AbstractC44812L6r.A0W().A05(c1nl.A02, AbstractC44810L6p.A0F(this.A03), null, parcelable3).toString(), null);
                    }
                    if (C18M.A00(225).equals(str)) {
                        parcelable = c1nl.A00.getParcelable("openIDConnectAccountRecoveryParamsKey");
                        c1ukA0W = AbstractC44812L6r.A0W();
                        c0m4 = this.A05;
                    } else if (C18M.A00(908).equals(str)) {
                        parcelable = c1nl.A00.getString("url");
                        c1ukA0W = AbstractC44812L6r.A0W();
                        c0m4 = this.A02;
                    } else if (C18M.A00(904).equals(str)) {
                        parcelable = c1nl.A00.getParcelable("accountRecoveryAddNewEmailParamsKey");
                        c1ukA0W = AbstractC44812L6r.A0W();
                        c0m4 = this.A01;
                    } else {
                        if (!C18M.A00(907).equals(str)) {
                            throw new C50277OJv(str);
                        }
                        parcelable = c1nl.A00.getParcelable("accountRecoveryLaraEndpointParamsKey");
                        c1ukA0W = AbstractC44812L6r.A0W();
                        c0m4 = this.A00;
                    }
                }
            }
            return OperationResult.A05(A0c);
        }
        parcelable = c1nl.A00.getParcelable("accountRecoverySearchAccountParamsKey");
        c1ukA0W = AbstractC44812L6r.A0W();
        c0m4 = this.A07;
        A0c = AbstractC44810L6p.A0c(c1nl.A02, AbstractC44810L6p.A0F(c0m4), c1ukA0W, parcelable);
        return OperationResult.A05(A0c);
    }
}

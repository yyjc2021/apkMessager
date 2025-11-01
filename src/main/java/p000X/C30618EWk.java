package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.error.GraphQLError;
import com.facebook.messaging.nativepagereply.faq.data.model.AutomatedResponseCustomQuestionSettingModel;
import java.util.concurrent.ExecutionException;

/* renamed from: X.EWk */
/* loaded from: classes7.dex */
public final class C30618EWk extends C45I {

    /* renamed from: $t */
    public final int f1708$t;
    public final Object A00;
    public final Object A01;
    public final boolean A02;

    public C30618EWk(int i, Object obj, Object obj2, boolean z) {
        this.f1708$t = i;
        this.A02 = z;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.C45I
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        HT4 ht4A0J;
        Enum enumA0h;
        switch (this.f1708$t) {
            case 0:
                if (this.A02) {
                    C54046Qn1 c54046Qn1 = (C54046Qn1) C273418w.A0D(((Qml) this.A01).A05);
                    try {
                        C54046Qn1.A04(c54046Qn1, true);
                        C54046Qn1.A02(c54046Qn1, true);
                        C54046Qn1.A03(c54046Qn1, false);
                        C54046Qn1.A05(c54046Qn1, true);
                        c54046Qn1.A06++;
                        AbstractC62122ri abstractC62122riA00 = C54046Qn1.A00(c54046Qn1, "fgl_write_success");
                        if (abstractC62122riA00 != null) {
                            long jNow = c54046Qn1.A0B.now();
                            long j = jNow - c54046Qn1.A0A;
                            long j2 = jNow - c54046Qn1.A07;
                            abstractC62122riA00.A08("write_duration_ms", j);
                            abstractC62122riA00.A08("request_duration_ms", j2);
                            abstractC62122riA00.A03();
                        }
                        c54046Qn1.A0A = Long.MIN_VALUE;
                        c54046Qn1.A08 = Long.MIN_VALUE;
                        c54046Qn1.A07 = Long.MIN_VALUE;
                    } catch (IllegalStateException unused) {
                    }
                }
                ((Qml) this.A01).A03 = null;
                break;
            case 1:
                ((JLV) this.A01).A00.A01(this.A02, 0L);
                break;
            default:
                HT4 ht4 = (HT4) obj;
                C32749Fam c32749Fam = (C32749Fam) this.A01;
                ((GE2) C273418w.A0D(c32749Fam.A03)).A03("Location: BusinessInboxFAQMutator, Success Message: Updated FAQ fuzzy match setting successfully");
                GE2 ge2 = (GE2) C273418w.A0D(c32749Fam.A03);
                boolean z = this.A02;
                FbUserSession fbUserSession = ge2.A00;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1057));
                if (c62112rgA0A.isSampled()) {
                    EnumC32510FNm enumC32510FNm = z ? EnumC32510FNm.FUZZY_EMBEDDING : EnumC32510FNm.EXACT;
                    C62112rg.A06(c62112rgA0A, AbstractC22351AkC.A00(50));
                    c62112rgA0A.A5q(EnumC52251Piw.MESSENGER, AbstractC22351AkC.A00(65));
                    EQ5 eq5 = new EQ5();
                    eq5.A01(enumC32510FNm, "level");
                    C62112rg.A03(eq5, c62112rgA0A, fbUserSession);
                }
                if (ht4 != null && (ht4A0J = C18N.A0J(ht4, C31223Ej5.class, -1407835809, -1622341374)) != null && (enumA0h = ht4A0J.A0h(FMW.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1980805258)) != null) {
                    AutomatedResponseCustomQuestionSettingModel automatedResponseCustomQuestionSettingModel = ((C179408bz) C273418w.A0D(c32749Fam.A01)).A02().A01;
                    if (automatedResponseCustomQuestionSettingModel != null) {
                        C179408bz c179408bz = (C179408bz) C273418w.A0D(c32749Fam.A01);
                        G3H g3h = new G3H();
                        g3h.A02 = automatedResponseCustomQuestionSettingModel.A02;
                        g3h.A00 = automatedResponseCustomQuestionSettingModel.A00;
                        g3h.A03 = automatedResponseCustomQuestionSettingModel.A03;
                        g3h.A01 = automatedResponseCustomQuestionSettingModel.A01;
                        g3h.A03 = C18O.A1W(enumA0h, FMW.FUZZY_EMBEDDING);
                        C179408bz.A01(new AutomatedResponseCustomQuestionSettingModel(g3h), c179408bz, true);
                        break;
                    } else {
                        ((GE2) C273418w.A0D(c32749Fam.A03)).A04("Location: BusinessInboxFAQMutator, Error Message: Unable update fuzzy match setting locally");
                        break;
                    }
                }
                break;
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        String simpleName;
        Class<?> cls;
        switch (this.f1708$t) {
            case 0:
                C24750yX.A0G(th, 0);
                if (this.A02) {
                    C54046Qn1 c54046Qn1 = (C54046Qn1) C273418w.A0D(((Qml) this.A01).A05);
                    try {
                        C54046Qn1.A04(c54046Qn1, true);
                        C54046Qn1.A02(c54046Qn1, true);
                        C54046Qn1.A03(c54046Qn1, false);
                        C54046Qn1.A05(c54046Qn1, true);
                        c54046Qn1.A05++;
                        C1BN.A09();
                        AbstractC62122ri abstractC62122riA00 = C54046Qn1.A00(c54046Qn1, "fgl_write_fail");
                        if (abstractC62122riA00 != null) {
                            long jNow = c54046Qn1.A0B.now();
                            long j = jNow - c54046Qn1.A0A;
                            long j2 = jNow - c54046Qn1.A07;
                            abstractC62122riA00.A08("write_duration_ms", j);
                            abstractC62122riA00.A08("request_duration_ms", j2);
                            C2L6 c2l6A0v = AbstractC93734aB.A0v();
                            c2l6A0v.A0r("class", AnonymousClass001.A0X(th));
                            if (th instanceof LGD) {
                                GraphQLError graphQLError = ((LGD) th).error;
                                if (graphQLError != null) {
                                    c2l6A0v.A0n("graphql_error_code", graphQLError.code);
                                }
                            } else if (th instanceof ExecutionException) {
                                Throwable cause = th.getCause();
                                if (cause == null || (cls = cause.getClass()) == null || (simpleName = cls.getSimpleName()) == null) {
                                    simpleName = "";
                                }
                                c2l6A0v.A0r(AbstractC50862Ofx.A00(227), simpleName);
                            }
                            abstractC62122riA00.A04(c2l6A0v, "write_throwable");
                            abstractC62122riA00.A03();
                        }
                        c54046Qn1.A0A = Long.MIN_VALUE;
                        c54046Qn1.A08 = Long.MIN_VALUE;
                        c54046Qn1.A07 = Long.MIN_VALUE;
                    } catch (IllegalStateException unused) {
                    }
                }
                ((Qml) this.A01).A03 = null;
                break;
            case 1:
                break;
            default:
                C32749Fam c32749Fam = (C32749Fam) this.A01;
                ((GE2) C273418w.A0D(c32749Fam.A03)).A04(AbstractC10760Rg.A0Z("Location: BusinessInboxFAQMutator, Error Message: Fail to update FAQ fuzzy match setting, ", th != null ? th.getMessage() : null));
                GE2 ge2 = (GE2) C273418w.A0D(c32749Fam.A03);
                boolean z = this.A02;
                FbUserSession fbUserSession = ge2.A00;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "business_inbox_faq_fuzzy_match_save_failure");
                if (c62112rgA0A.isSampled()) {
                    EnumC32510FNm enumC32510FNm = z ? EnumC32510FNm.FUZZY_EMBEDDING : EnumC32510FNm.EXACT;
                    C62112rg.A06(c62112rgA0A, AbstractC22351AkC.A00(50));
                    c62112rgA0A.A5q(EnumC52251Piw.MESSENGER, AbstractC22351AkC.A00(65));
                    EQ6 eq6 = new EQ6();
                    eq6.A01(enumC32510FNm, "level");
                    C62112rg.A03(eq6, c62112rgA0A, fbUserSession);
                }
                ((HPH) this.A00).C4r();
                break;
        }
    }
}

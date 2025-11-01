package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* loaded from: classes5.dex */
public final class AB0 implements InterfaceC162207iM {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C56308S0a A01;
    public final /* synthetic */ C190328xm A02;
    public final /* synthetic */ C1721481w A03;
    public final /* synthetic */ C37781kC A04;
    public final /* synthetic */ Integer A05;

    public AB0(C56308S0a c56308S0a, C190328xm c190328xm, C1721481w c1721481w, C37781kC c37781kC, Integer num, long j) {
        this.A03 = c1721481w;
        this.A00 = j;
        this.A04 = c37781kC;
        this.A01 = c56308S0a;
        this.A05 = num;
        this.A02 = c190328xm;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005d A[PHI: r2
      0x005d: PHI (r2v1 java.lang.Integer) = (r2v0 java.lang.Integer), (r2v13 java.lang.Integer) binds: [B:58:0x0102, B:24:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a9 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fb  */
    @Override // p000X.InterfaceC162207iM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void BUf(InterfaceC50532OXf interfaceC50532OXf) {
        Integer numValueOf;
        Integer num;
        String strBGD;
        int iIntValue;
        InterfaceC90164Io interfaceC90164IoA08;
        long j;
        HT4 ht4;
        HT4 ht4A0J;
        C9Ye c9Ye;
        HT4 ht42;
        HT4 ht4A0J2;
        String strA0t = (interfaceC50532OXf == null || (ht42 = (HT4) interfaceC50532OXf.BAr()) == null || (ht4A0J2 = C18N.A0J(ht42, C9EM.class, 1698695344, 2049805556)) == null) ? null : ht4A0J2.A0t(277028763);
        C1721481w c1721481w = this.A03;
        if (interfaceC50532OXf == null || (ht4 = (HT4) interfaceC50532OXf.BAr()) == null || (ht4A0J = C18N.A0J(ht4, C9EM.class, 1698695344, 2049805556)) == null || (c9Ye = (C9Ye) ht4A0J.A0h(C9Ye.A01, 1635686852)) == null) {
            numValueOf = null;
            if (strA0t != null && strA0t.length() != 0) {
                if (c1721481w.A0A && c1721481w.A07) {
                    C56308S0a c56308S0a = this.A01;
                    String strValueOf = String.valueOf(this.A00);
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = c56308S0a.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new S0X(c56308S0a, mailboxFutureImplA04, strValueOf, 6), false);
                }
                num = this.A05;
                if (num == null && (iIntValue = num.intValue()) != 0 && iIntValue != 2013 && iIntValue != 3040 && iIntValue != 3042 && iIntValue != 5000) {
                    switch (iIntValue) {
                        default:
                            switch (iIntValue) {
                                case 2000:
                                    interfaceC90164IoA08 = C1CO.A08();
                                    j = 36888735371036464L;
                                    strBGD = ((MobileConfigUnsafeContext) interfaceC90164IoA08).BGD(j);
                                    if (strBGD == null || strBGD.length() == 0) {
                                    }
                                    break;
                                case 2004:
                                    interfaceC90164IoA08 = C1CO.A08();
                                    j = 36888735371102001L;
                                    strBGD = ((MobileConfigUnsafeContext) interfaceC90164IoA08).BGD(j);
                                    if (strBGD == null) {
                                        break;
                                    }
                                case 2009:
                                    interfaceC90164IoA08 = C1CO.A08();
                                    j = 36888735371167538L;
                                    strBGD = ((MobileConfigUnsafeContext) interfaceC90164IoA08).BGD(j);
                                    if (strBGD == null) {
                                    }
                                    break;
                            }
                        case SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE /* 1000 */:
                        case 1001:
                        case 1002:
                        case 1003:
                        case 1004:
                        case 1005:
                        case 1006:
                        case 1007:
                        case 1008:
                        case 1009:
                        case 1010:
                        case 1011:
                        case 1012:
                        case 1013:
                        case 1014:
                        case 1015:
                        case 1016:
                        case 1017:
                        case 1018:
                            break;
                    }
                } else {
                    strBGD = null;
                }
                C37781kC c37781kC = this.A04;
                long j2 = this.A00;
                AF1 af1 = new AF1(0, j2, this.A01, c1721481w, c37781kC);
                InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(c37781kC, 0);
                C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rA0P);
                int iA00 = AbstractC62092re.A00(af1, c1070751e, "runTamClientXmaDataclassUpdateRFXmaDataclass");
                C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rA0P, new NsN(c1070751e, c37781kC, strBGD, strA0t, iA00, 2, j2), false), iA00);
                return;
            }
        } else {
            int iOrdinal = c9Ye.ordinal();
            int i = 2;
            if (iOrdinal == 2) {
                numValueOf = Integer.valueOf(i);
                if (numValueOf == null) {
                    if (strA0t != null) {
                        if (c1721481w.A0A) {
                            C56308S0a c56308S0a2 = this.A01;
                            String strValueOf2 = String.valueOf(this.A00);
                            InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c56308S0a2.mMailboxApiHandleMetaProvider.ARm(0);
                            MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rARm2);
                            C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rARm2, new S0X(c56308S0a2, mailboxFutureImplA042, strValueOf2, 6), false);
                        }
                        num = this.A05;
                        if (num == null) {
                            strBGD = null;
                        }
                        C37781kC c37781kC2 = this.A04;
                        long j22 = this.A00;
                        AF1 af12 = new AF1(0, j22, this.A01, c1721481w, c37781kC2);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(c37781kC2, 0);
                        C1070751e c1070751e2 = new C1070751e(interfaceExecutorC879147rA0P2);
                        int iA002 = AbstractC62092re.A00(af12, c1070751e2, "runTamClientXmaDataclassUpdateRFXmaDataclass");
                        C18N.A1U(C18P.A1V(c1070751e2, interfaceExecutorC879147rA0P2, new NsN(c1070751e2, c37781kC2, strBGD, strA0t, iA002, 2, j22), false), iA002);
                        return;
                    }
                }
            } else if (iOrdinal != 1) {
                if (iOrdinal == 3) {
                    i = 0;
                    numValueOf = Integer.valueOf(i);
                    if (numValueOf == null) {
                    }
                }
                numValueOf = null;
                if (strA0t != null) {
                }
            } else {
                numValueOf = 1;
            }
        }
        long j3 = this.A00;
        C1721481w.A03(this.A04, numValueOf != null ? numValueOf.intValue() : 2, j3);
        C1721481w.A01(this.A01, c1721481w, "fail_fetch_qpl_result", j3, false);
    }
}

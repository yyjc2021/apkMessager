package p000X;

import java.util.ArrayList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.SLq */
/* loaded from: classes11.dex */
public final class C56615SLq extends H08 {
    public static final C58942lE A02 = ECF.A0z("deltaNewTransfer", (byte) 12, 1);
    public static final C58942lE A0D = ECK.A0v("deltaTransferStatus", (byte) 12);
    public static final C58942lE A07 = ECK.A0w("deltaPaymentMethodUpdated", (byte) 12);
    public static final C58942lE A06 = ECH.A0X("deltaPaymentMethodRemoved", (byte) 12);
    public static final C58942lE A05 = ECH.A0Y("deltaPaymentMethodPrimary", (byte) 12);
    public static final C58942lE A0A = ECH.A0Z("deltaPinCode", (byte) 12);
    public static final C58942lE A08 = ECH.A0a("deltaPaymentNoOp", (byte) 12);
    public static final C58942lE A04 = ECF.A0z("deltaPaymentForcedFetch", (byte) 12, 8);
    public static final C58942lE A03 = ECH.A0b("deltaPaymentEnable", (byte) 12);
    public static final C58942lE A01 = ECF.A0z("deltaNewPaymentRequest", (byte) 12, 10);
    public static final C58942lE A09 = ECF.A0z("deltaPaymentRequestStatus", (byte) 12, 11);
    public static final C58942lE A0C = new C58942lE("deltaPlatformItemInterest", (byte) 12, 12);
    public static final C58942lE A0B = ECF.A0z("deltaPinProtectedThread", (byte) 12, 13);
    public static final Map A00 = AnonymousClass001.A0w();

    public static Object A00(C56615SLq c56615SLq, int i) {
        int i2 = c56615SLq.setField_;
        if (i2 == i) {
            return c56615SLq.value_;
        }
        throw AnonymousClass001.A0T(AbstractC10760Rg.A0x(ECE.A00(292), c56615SLq.getFieldDesc(i).A01, ECE.A00(221), c56615SLq.getFieldDesc(i2).A01));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.H08
    public Object A07(C58942lE c58942lE, AbstractC30253EFc abstractC30253EFc) {
        C59225TkT c59225TkT;
        switch (c58942lE.A03) {
            case 1:
                if (c58942lE.A00 == A02.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayList = null;
                    Long lA0C = null;
                    Long lA0C2 = null;
                    Long lA0C3 = null;
                    Long lA0C4 = null;
                    SYK syk = null;
                    String strA0l = null;
                    Long lA0C5 = null;
                    Integer numA0B = null;
                    Long lA0C6 = null;
                    Long lA0C7 = null;
                    SYN synA00 = null;
                    SYL syl = null;
                    Long lA0C8 = null;
                    String strA0l2 = null;
                    Long lA0C9 = null;
                    String strA0l3 = null;
                    Boolean boolA09 = null;
                    SY9 sy9 = null;
                    Long lA0C10 = null;
                    Long lA0C11 = null;
                    Long lA0C12 = null;
                    while (true) {
                        C58942lE c58942lEA0h = abstractC30253EFc.A0h();
                        byte b = c58942lEA0h.A00;
                        if (b == 0) {
                            abstractC30253EFc.A0p();
                            C59225TkT c59225TkT2 = new C59225TkT();
                            c59225TkT2.transferFbId = lA0C;
                            c59225TkT2.senderFbId = lA0C2;
                            c59225TkT2.recipientFbId = lA0C3;
                            c59225TkT2.timestampMs = lA0C4;
                            c59225TkT2.initialStatus = syk;
                            c59225TkT2.currency = strA0l;
                            c59225TkT2.amount = lA0C5;
                            c59225TkT2.amountOffset = numA0B;
                            c59225TkT2.offlineThreadingId = lA0C6;
                            c59225TkT2.requestFbId = lA0C7;
                            c59225TkT2.senderStatus = synA00;
                            c59225TkT2.receiverStatus = syl;
                            c59225TkT2.amountFBDiscount = lA0C8;
                            c59225TkT2.commerceOrderId = strA0l2;
                            c59225TkT2.platformItemId = lA0C9;
                            c59225TkT2.memoText = strA0l3;
                            c59225TkT2.hasMemoMultimedia = boolA09;
                            c59225TkT2.transferType = sy9;
                            c59225TkT2.themeId = lA0C10;
                            c59225TkT2.groupThreadFbId = lA0C11;
                            c59225TkT2.irisSeqId = lA0C12;
                            c59225TkT2.irisTags = arrayList;
                            c59225TkT = c59225TkT2;
                        } else {
                            short s = c58942lEA0h.A03;
                            if (s != 1000) {
                                if (s != 1015) {
                                    switch (s) {
                                        case 1:
                                            if (b == 10) {
                                                lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 2:
                                            if (b == 10) {
                                                lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 3:
                                            if (b == 10) {
                                                lA0C3 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 4:
                                            if (b == 10) {
                                                lA0C4 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 5:
                                            if (b == 8) {
                                                syk = (SYK) AbstractC93744aC.A0h(SYK.A00, abstractC30253EFc.A0f());
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 6:
                                            if (b == 11) {
                                                strA0l = abstractC30253EFc.A0l();
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 7:
                                            if (b == 10) {
                                                lA0C5 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 8:
                                            if (b == 8) {
                                                numA0B = AbstractC30253EFc.A0B(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 9:
                                            if (b == 10) {
                                                lA0C6 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 10:
                                            if (b == 10) {
                                                lA0C7 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 11:
                                            if (b == 8) {
                                                synA00 = SYN.A00(abstractC30253EFc.A0f());
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 12:
                                            if (b == 8) {
                                                syl = (SYL) AbstractC93744aC.A0h(SYL.A00, abstractC30253EFc.A0f());
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 13:
                                            if (b == 10) {
                                                lA0C8 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 14:
                                            if (b == 11) {
                                                strA0l2 = abstractC30253EFc.A0l();
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 15:
                                            if (b == 10) {
                                                lA0C9 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 16:
                                            if (b == 11) {
                                                strA0l3 = abstractC30253EFc.A0l();
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 17:
                                            if (b == 2) {
                                                boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 18:
                                            if (b == 8) {
                                                int iA0f = abstractC30253EFc.A0f();
                                                if (iA0f != 1) {
                                                    if (iA0f != 2) {
                                                        if (iA0f != 3) {
                                                            sy9 = null;
                                                            break;
                                                        } else {
                                                            sy9 = SY9.MESSENGER_COMMERCE;
                                                            break;
                                                        }
                                                    } else {
                                                        sy9 = SY9.P2P_INCENTIVE;
                                                        break;
                                                    }
                                                } else {
                                                    sy9 = SY9.P2P_TRANSFER;
                                                    break;
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 19:
                                            if (b == 10) {
                                                lA0C10 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        case 20:
                                            if (b == 10) {
                                                lA0C11 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                break;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b);
                                                break;
                                            }
                                        default:
                                            TIF.A00(abstractC30253EFc, b);
                                            break;
                                    }
                                } else if (b == 15) {
                                    int i = abstractC30253EFc.A0i().A01;
                                    arrayList = new ArrayList(Math.max(0, i));
                                    if (i < 0) {
                                        break;
                                    } else {
                                        for (int i2 = 0; i2 < i; i2++) {
                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayList);
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b);
                                }
                            } else if (b == 10) {
                                lA0C12 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        }
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c59225TkT;
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 2:
                if (c58942lE.A00 == A0D.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F = null;
                    Long lA0C13 = null;
                    Long lA0C14 = null;
                    SYK syk2 = null;
                    SYN synA002 = null;
                    SYL syl2 = null;
                    Long lA0C15 = null;
                    while (true) {
                        C58942lE c58942lEA0h2 = abstractC30253EFc.A0h();
                        byte b2 = c58942lEA0h2.A00;
                        if (b2 == 0) {
                            abstractC30253EFc.A0p();
                            C59220TkO c59220TkO = new C59220TkO();
                            c59220TkO.transferFbId = lA0C13;
                            c59220TkO.timestampMs = lA0C14;
                            c59220TkO.newStatus = syk2;
                            c59220TkO.newSenderStatus = synA002;
                            c59220TkO.newReceiverStatus = syl2;
                            c59220TkO.irisSeqId = lA0C15;
                            c59220TkO.irisTags = arrayListA1F;
                            c59225TkT = c59220TkO;
                            break;
                        } else {
                            short s2 = c58942lEA0h2.A03;
                            if (s2 != 1) {
                                if (s2 != 2) {
                                    if (s2 != 3) {
                                        if (s2 != 4) {
                                            if (s2 != 5) {
                                                if (s2 != 1000) {
                                                    if (s2 == 1015 && b2 == 15) {
                                                        int iA07 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                        arrayListA1F = ECK.A1F(iA07);
                                                        if (iA07 >= 0) {
                                                            for (int i3 = 0; i3 < iA07; i3++) {
                                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F);
                                                            }
                                                        }
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b2);
                                                    }
                                                } else if (b2 == 10) {
                                                    lA0C15 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b2);
                                                }
                                            } else if (b2 == 8) {
                                                syl2 = (SYL) AbstractC93744aC.A0h(SYL.A00, abstractC30253EFc.A0f());
                                            } else {
                                                TIF.A00(abstractC30253EFc, b2);
                                            }
                                        } else if (b2 == 8) {
                                            synA002 = SYN.A00(abstractC30253EFc.A0f());
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                        }
                                    } else if (b2 == 8) {
                                        syk2 = (SYK) AbstractC93744aC.A0h(SYK.A00, abstractC30253EFc.A0f());
                                    } else {
                                        TIF.A00(abstractC30253EFc, b2);
                                    }
                                } else if (b2 == 10) {
                                    lA0C14 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b2);
                                }
                            } else if (b2 == 10) {
                                lA0C13 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b2);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 3:
                if (c58942lE.A00 == A07.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C16 = null;
                    Long lA0C17 = null;
                    ArrayList arrayListA1F2 = null;
                    while (true) {
                        C58942lE c58942lEA0h3 = abstractC30253EFc.A0h();
                        byte b3 = c58942lEA0h3.A00;
                        if (b3 == 0) {
                            abstractC30253EFc.A0p();
                            C59207TkB c59207TkB = new C59207TkB();
                            c59207TkB.paymentMethodId = lA0C16;
                            c59207TkB.irisSeqId = lA0C17;
                            c59207TkB.irisTags = arrayListA1F2;
                            c59225TkT = c59207TkB;
                            break;
                        } else {
                            short s3 = c58942lEA0h3.A03;
                            if (s3 != 1) {
                                if (s3 != 1000) {
                                    if (s3 == 1015 && b3 == 15) {
                                        int iA072 = AbstractC30253EFc.A07(abstractC30253EFc);
                                        arrayListA1F2 = ECK.A1F(iA072);
                                        if (iA072 >= 0) {
                                            for (int i4 = 0; i4 < iA072; i4++) {
                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F2);
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b3);
                                    }
                                } else if (b3 == 10) {
                                    lA0C17 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b3);
                                }
                            } else if (b3 == 10) {
                                lA0C16 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b3);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 4:
                if (c58942lE.A00 == A06.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C18 = null;
                    Long lA0C19 = null;
                    ArrayList arrayListA1F3 = null;
                    while (true) {
                        C58942lE c58942lEA0h4 = abstractC30253EFc.A0h();
                        byte b4 = c58942lEA0h4.A00;
                        if (b4 == 0) {
                            abstractC30253EFc.A0p();
                            C59206TkA c59206TkA = new C59206TkA();
                            c59206TkA.paymentMethodId = lA0C18;
                            c59206TkA.irisSeqId = lA0C19;
                            c59206TkA.irisTags = arrayListA1F3;
                            c59225TkT = c59206TkA;
                            break;
                        } else {
                            short s4 = c58942lEA0h4.A03;
                            if (s4 != 1) {
                                if (s4 != 1000) {
                                    if (s4 == 1015 && b4 == 15) {
                                        int iA073 = AbstractC30253EFc.A07(abstractC30253EFc);
                                        arrayListA1F3 = ECK.A1F(iA073);
                                        if (iA073 >= 0) {
                                            for (int i5 = 0; i5 < iA073; i5++) {
                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F3);
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b4);
                                    }
                                } else if (b4 == 10) {
                                    lA0C19 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b4);
                                }
                            } else if (b4 == 10) {
                                lA0C18 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b4);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 5:
                if (c58942lE.A00 == A05.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C20 = null;
                    Long lA0C21 = null;
                    ArrayList arrayListA1F4 = null;
                    while (true) {
                        C58942lE c58942lEA0h5 = abstractC30253EFc.A0h();
                        byte b5 = c58942lEA0h5.A00;
                        if (b5 == 0) {
                            abstractC30253EFc.A0p();
                            C59205Tk9 c59205Tk9 = new C59205Tk9();
                            c59205Tk9.paymentMethodId = lA0C20;
                            c59205Tk9.irisSeqId = lA0C21;
                            c59205Tk9.irisTags = arrayListA1F4;
                            c59225TkT = c59205Tk9;
                        } else {
                            short s5 = c58942lEA0h5.A03;
                            if (s5 != 1) {
                                if (s5 != 1000) {
                                    if (s5 == 1015 && b5 == 15) {
                                        int iA074 = AbstractC30253EFc.A07(abstractC30253EFc);
                                        arrayListA1F4 = ECK.A1F(iA074);
                                        if (iA074 < 0) {
                                            break;
                                        } else {
                                            for (int i6 = 0; i6 < iA074; i6++) {
                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F4);
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b5);
                                    }
                                } else if (b5 == 10) {
                                    lA0C21 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b5);
                                }
                            } else if (b5 == 10) {
                                lA0C20 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b5);
                            }
                        }
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c59225TkT;
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 6:
                if (c58942lE.A00 == A0A.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C22 = null;
                    Boolean boolA092 = null;
                    Long lA0C23 = null;
                    ArrayList arrayListA1F5 = null;
                    while (true) {
                        C58942lE c58942lEA0h6 = abstractC30253EFc.A0h();
                        byte b6 = c58942lEA0h6.A00;
                        if (b6 == 0) {
                            abstractC30253EFc.A0p();
                            C59214TkI c59214TkI = new C59214TkI();
                            c59214TkI.pinFbId = lA0C22;
                            c59214TkI.paymentsProtected = boolA092;
                            c59214TkI.irisSeqId = lA0C23;
                            c59214TkI.irisTags = arrayListA1F5;
                            c59225TkT = c59214TkI;
                            break;
                        } else {
                            short s6 = c58942lEA0h6.A03;
                            if (s6 != 1) {
                                if (s6 != 2) {
                                    if (s6 != 1000) {
                                        if (s6 == 1015 && b6 == 15) {
                                            int iA075 = AbstractC30253EFc.A07(abstractC30253EFc);
                                            arrayListA1F5 = ECK.A1F(iA075);
                                            if (iA075 >= 0) {
                                                for (int i7 = 0; i7 < iA075; i7++) {
                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F5);
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b6);
                                        }
                                    } else if (b6 == 10) {
                                        lA0C23 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b6);
                                    }
                                } else if (b6 == 2) {
                                    boolA092 = AbstractC30253EFc.A09(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b6);
                                }
                            } else if (b6 == 10) {
                                lA0C22 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b6);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 7:
                if (c58942lE.A00 == A08.A00) {
                    abstractC30253EFc.A0o();
                    Integer numA0B2 = null;
                    Long lA0C24 = null;
                    ArrayList arrayListA1F6 = null;
                    while (true) {
                        C58942lE c58942lEA0h7 = abstractC30253EFc.A0h();
                        byte b7 = c58942lEA0h7.A00;
                        if (b7 == 0) {
                            abstractC30253EFc.A0p();
                            C59208TkC c59208TkC = new C59208TkC();
                            c59208TkC.numNoOps = numA0B2;
                            c59208TkC.irisSeqId = lA0C24;
                            c59208TkC.irisTags = arrayListA1F6;
                            c59225TkT = c59208TkC;
                            break;
                        } else {
                            short s7 = c58942lEA0h7.A03;
                            if (s7 != 1) {
                                if (s7 != 1000) {
                                    if (s7 == 1015 && b7 == 15) {
                                        int iA076 = AbstractC30253EFc.A07(abstractC30253EFc);
                                        arrayListA1F6 = ECK.A1F(iA076);
                                        if (iA076 >= 0) {
                                            for (int i8 = 0; i8 < iA076; i8++) {
                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F6);
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b7);
                                    }
                                } else if (b7 == 10) {
                                    lA0C24 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b7);
                                }
                            } else if (b7 == 8) {
                                numA0B2 = AbstractC30253EFc.A0B(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b7);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 8:
                if (c58942lE.A00 == A04.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C25 = null;
                    Boolean boolA093 = null;
                    Long lA0C26 = null;
                    ArrayList arrayListA1F7 = null;
                    while (true) {
                        C58942lE c58942lEA0h8 = abstractC30253EFc.A0h();
                        byte b8 = c58942lEA0h8.A00;
                        if (b8 == 0) {
                            abstractC30253EFc.A0p();
                            C59213TkH c59213TkH = new C59213TkH();
                            c59213TkH.fetchTransferFbId = lA0C25;
                            c59213TkH.fetchPaymentMethods = boolA093;
                            c59213TkH.irisSeqId = lA0C26;
                            c59213TkH.irisTags = arrayListA1F7;
                            c59225TkT = c59213TkH;
                            break;
                        } else {
                            short s8 = c58942lEA0h8.A03;
                            if (s8 != 1) {
                                if (s8 != 2) {
                                    if (s8 != 1000) {
                                        if (s8 == 1015 && b8 == 15) {
                                            int iA077 = AbstractC30253EFc.A07(abstractC30253EFc);
                                            arrayListA1F7 = ECK.A1F(iA077);
                                            if (iA077 >= 0) {
                                                for (int i9 = 0; i9 < iA077; i9++) {
                                                    AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F7);
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b8);
                                        }
                                    } else if (b8 == 10) {
                                        lA0C26 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b8);
                                    }
                                } else if (b8 == 2) {
                                    boolA093 = AbstractC30253EFc.A09(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b8);
                                }
                            } else if (b8 == 10) {
                                lA0C25 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b8);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 9:
                if (c58942lE.A00 == A03.A00) {
                    abstractC30253EFc.A0o();
                    Boolean boolA094 = null;
                    Long lA0C27 = null;
                    ArrayList arrayListA1F8 = null;
                    while (true) {
                        C58942lE c58942lEA0h9 = abstractC30253EFc.A0h();
                        byte b9 = c58942lEA0h9.A00;
                        if (b9 == 0) {
                            abstractC30253EFc.A0p();
                            C59204Tk8 c59204Tk8 = new C59204Tk8();
                            c59204Tk8.enabled = boolA094;
                            c59204Tk8.irisSeqId = lA0C27;
                            c59204Tk8.irisTags = arrayListA1F8;
                            c59225TkT = c59204Tk8;
                            break;
                        } else {
                            short s9 = c58942lEA0h9.A03;
                            if (s9 != 1) {
                                if (s9 != 1000) {
                                    if (s9 == 1015 && b9 == 15) {
                                        int iA078 = AbstractC30253EFc.A07(abstractC30253EFc);
                                        arrayListA1F8 = ECK.A1F(iA078);
                                        if (iA078 >= 0) {
                                            for (int i10 = 0; i10 < iA078; i10++) {
                                                AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F8);
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b9);
                                    }
                                } else if (b9 == 10) {
                                    lA0C27 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b9);
                                }
                            } else if (b9 == 2) {
                                boolA094 = AbstractC30253EFc.A09(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b9);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 10:
                if (c58942lE.A00 == A01.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayList2 = null;
                    Long lA0C28 = null;
                    Long lA0C29 = null;
                    Long lA0C30 = null;
                    Long lA0C31 = null;
                    MLI mliA00 = null;
                    String strA0l4 = null;
                    Long lA0C32 = null;
                    Integer numA0B3 = null;
                    Long lA0C33 = null;
                    String strA0l5 = null;
                    Boolean boolA095 = null;
                    Long lA0C34 = null;
                    Long lA0C35 = null;
                    Long lA0C36 = null;
                    while (true) {
                        C58942lE c58942lEA0h10 = abstractC30253EFc.A0h();
                        byte b10 = c58942lEA0h10.A00;
                        if (b10 == 0) {
                            abstractC30253EFc.A0p();
                            C59232Tka c59232Tka = new C59232Tka();
                            c59232Tka.requestFbId = lA0C28;
                            c59232Tka.requesterFbId = lA0C29;
                            c59232Tka.requesteeFbId = lA0C30;
                            c59232Tka.timestampMs = lA0C31;
                            c59232Tka.initialStatus = mliA00;
                            c59232Tka.currency = strA0l4;
                            c59232Tka.amount = lA0C32;
                            c59232Tka.amountOffset = numA0B3;
                            c59232Tka.offlineThreadingId = lA0C33;
                            c59232Tka.memoText = strA0l5;
                            c59232Tka.hasMemoMultimedia = boolA095;
                            c59232Tka.themeId = lA0C34;
                            c59232Tka.groupThreadFbId = lA0C35;
                            c59232Tka.irisSeqId = lA0C36;
                            c59232Tka.irisTags = arrayList2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C59232Tka.A00(c59232Tka);
                            return c59232Tka;
                        }
                        short s10 = c58942lEA0h10.A03;
                        if (s10 != 1000) {
                            if (s10 != 1015) {
                                switch (s10) {
                                    case 1:
                                        if (b10 == 10) {
                                            lA0C28 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b10);
                                            break;
                                        }
                                    case 2:
                                        if (b10 == 10) {
                                            lA0C29 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b10);
                                            break;
                                        }
                                    case 3:
                                        if (b10 == 10) {
                                            lA0C30 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b10);
                                            break;
                                        }
                                    case 4:
                                        if (b10 == 10) {
                                            lA0C31 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b10);
                                            break;
                                        }
                                    case 5:
                                        if (b10 == 8) {
                                            mliA00 = MLI.A00(abstractC30253EFc.A0f());
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b10);
                                            break;
                                        }
                                    case 6:
                                        if (b10 == 11) {
                                            strA0l4 = abstractC30253EFc.A0l();
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b10);
                                            break;
                                        }
                                    case 7:
                                        if (b10 == 10) {
                                            lA0C32 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b10);
                                            break;
                                        }
                                    case 8:
                                        if (b10 == 8) {
                                            numA0B3 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b10);
                                            break;
                                        }
                                    case 9:
                                        if (b10 == 10) {
                                            lA0C33 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b10);
                                            break;
                                        }
                                    case 10:
                                        if (b10 == 11) {
                                            strA0l5 = abstractC30253EFc.A0l();
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b10);
                                            break;
                                        }
                                    case 11:
                                        if (b10 == 2) {
                                            boolA095 = AbstractC30253EFc.A09(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b10);
                                            break;
                                        }
                                    case 12:
                                        if (b10 == 10) {
                                            lA0C34 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b10);
                                            break;
                                        }
                                    case 13:
                                        if (b10 == 10) {
                                            lA0C35 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b10);
                                            break;
                                        }
                                    default:
                                        TIF.A00(abstractC30253EFc, b10);
                                        break;
                                }
                            } else if (b10 == 15) {
                                int i11 = abstractC30253EFc.A0i().A01;
                                arrayList2 = new ArrayList(Math.max(0, i11));
                                if (i11 < 0) {
                                    break;
                                } else {
                                    for (int i12 = 0; i12 < i11; i12++) {
                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayList2);
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b10);
                            }
                        } else if (b10 == 10) {
                            lA0C36 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b10);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 11:
                if (c58942lE.A00 == A09.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F9 = null;
                    Long lA0C37 = null;
                    Long lA0C38 = null;
                    MLI mliA002 = null;
                    Long lA0C39 = null;
                    Long lA0C40 = null;
                    while (true) {
                        C58942lE c58942lEA0h11 = abstractC30253EFc.A0h();
                        byte b11 = c58942lEA0h11.A00;
                        if (b11 == 0) {
                            abstractC30253EFc.A0p();
                            C59231TkZ c59231TkZ = new C59231TkZ();
                            c59231TkZ.requestFbId = lA0C37;
                            c59231TkZ.timestampMs = lA0C38;
                            c59231TkZ.newStatus = mliA002;
                            c59231TkZ.transferFbId = lA0C39;
                            c59231TkZ.irisSeqId = lA0C40;
                            c59231TkZ.irisTags = arrayListA1F9;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C59231TkZ.A00(c59231TkZ);
                            return c59231TkZ;
                        }
                        short s11 = c58942lEA0h11.A03;
                        if (s11 != 1) {
                            if (s11 != 2) {
                                if (s11 != 3) {
                                    if (s11 != 4) {
                                        if (s11 != 1000) {
                                            if (s11 == 1015 && b11 == 15) {
                                                int iA079 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                arrayListA1F9 = ECK.A1F(iA079);
                                                if (iA079 >= 0) {
                                                    for (int i13 = 0; i13 < iA079; i13++) {
                                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F9);
                                                    }
                                                }
                                            } else {
                                                TIF.A00(abstractC30253EFc, b11);
                                            }
                                        } else if (b11 == 10) {
                                            lA0C40 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b11);
                                        }
                                    } else if (b11 == 10) {
                                        lA0C39 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b11);
                                    }
                                } else if (b11 == 8) {
                                    mliA002 = MLI.A00(abstractC30253EFc.A0f());
                                } else {
                                    TIF.A00(abstractC30253EFc, b11);
                                }
                            } else if (b11 == 10) {
                                lA0C38 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b11);
                            }
                        } else if (b11 == 10) {
                            lA0C37 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b11);
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 12:
                if (c58942lE.A00 == A0C.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayList3 = null;
                    Long lA0C41 = null;
                    Long lA0C42 = null;
                    Long lA0C43 = null;
                    Boolean boolA096 = null;
                    Boolean boolA097 = null;
                    Long lA0C44 = null;
                    String strA0l6 = null;
                    String strA0l7 = null;
                    Long lA0C45 = null;
                    Integer numA0B4 = null;
                    SYH syh = null;
                    String strA0l8 = null;
                    ArrayList arrayList4 = null;
                    Long lA0C46 = null;
                    Boolean boolA098 = null;
                    Long lA0C47 = null;
                    String strA0l9 = null;
                    String strA0l10 = null;
                    Long lA0C48 = null;
                    while (true) {
                        C58942lE c58942lEA0h12 = abstractC30253EFc.A0h();
                        byte b12 = c58942lEA0h12.A00;
                        if (b12 == 0) {
                            abstractC30253EFc.A0p();
                            C59233Tkb c59233Tkb = new C59233Tkb();
                            c59233Tkb.platformItemFbId = lA0C41;
                            c59233Tkb.sellerFbId = lA0C42;
                            c59233Tkb.buyerFbId = lA0C43;
                            c59233Tkb.shouldShowToSeller = boolA096;
                            c59233Tkb.shouldShowToBuyer = boolA097;
                            c59233Tkb.timestampMs = lA0C44;
                            c59233Tkb.name = strA0l6;
                            c59233Tkb.currency = strA0l7;
                            c59233Tkb.priceAmount = lA0C45;
                            c59233Tkb.priceAmountOffset = numA0B4;
                            c59233Tkb.availability = syh;
                            c59233Tkb.referenceURL = strA0l8;
                            c59233Tkb.photoFbIds = arrayList4;
                            c59233Tkb.platformContextFbId = lA0C46;
                            c59233Tkb.shouldShowPayOption = boolA098;
                            c59233Tkb.groupThreadFbId = lA0C47;
                            c59233Tkb.groupName = strA0l9;
                            c59233Tkb.locationName = strA0l10;
                            c59233Tkb.irisSeqId = lA0C48;
                            c59233Tkb.irisTags = arrayList3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C59233Tkb.A00(c59233Tkb);
                            return c59233Tkb;
                        }
                        short s12 = c58942lEA0h12.A03;
                        if (s12 != 1000) {
                            if (s12 != 1015) {
                                switch (s12) {
                                    case 1:
                                        if (b12 == 10) {
                                            lA0C41 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b12);
                                            break;
                                        }
                                    case 2:
                                        if (b12 == 10) {
                                            lA0C42 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b12);
                                            break;
                                        }
                                    case 3:
                                        if (b12 == 10) {
                                            lA0C43 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b12);
                                            break;
                                        }
                                    case 4:
                                        if (b12 == 2) {
                                            boolA096 = AbstractC30253EFc.A09(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b12);
                                            break;
                                        }
                                    case 5:
                                        if (b12 == 2) {
                                            boolA097 = AbstractC30253EFc.A09(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b12);
                                            break;
                                        }
                                    case 6:
                                        if (b12 == 10) {
                                            lA0C44 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b12);
                                            break;
                                        }
                                    case 7:
                                        if (b12 == 11) {
                                            strA0l6 = abstractC30253EFc.A0l();
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b12);
                                            break;
                                        }
                                    case 8:
                                        if (b12 == 11) {
                                            strA0l7 = abstractC30253EFc.A0l();
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b12);
                                            break;
                                        }
                                    case 9:
                                        if (b12 == 10) {
                                            lA0C45 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b12);
                                            break;
                                        }
                                    case 10:
                                        if (b12 == 8) {
                                            numA0B4 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b12);
                                            break;
                                        }
                                    case 11:
                                        if (b12 == 8) {
                                            int iA0f2 = abstractC30253EFc.A0f();
                                            if (iA0f2 != 1) {
                                                if (iA0f2 != 2) {
                                                    if (iA0f2 != 3) {
                                                        if (iA0f2 != 4) {
                                                            if (iA0f2 != 5) {
                                                                syh = null;
                                                                break;
                                                            } else {
                                                                syh = SYH.DISCONTINUED;
                                                                break;
                                                            }
                                                        } else {
                                                            syh = SYH.AVAILABLE_FOR_ORDER;
                                                            break;
                                                        }
                                                    } else {
                                                        syh = SYH.PREORDER;
                                                        break;
                                                    }
                                                } else {
                                                    syh = SYH.OUT_OF_STOCK;
                                                    break;
                                                }
                                            } else {
                                                syh = SYH.IN_STOCK;
                                                break;
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b12);
                                            break;
                                        }
                                    case 12:
                                        if (b12 == 11) {
                                            strA0l8 = abstractC30253EFc.A0l();
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b12);
                                            break;
                                        }
                                    case 13:
                                        if (b12 == 15) {
                                            int i14 = abstractC30253EFc.A0i().A01;
                                            arrayList4 = new ArrayList(Math.max(0, i14));
                                            if (i14 < 0) {
                                                break;
                                            } else {
                                                for (int i15 = 0; i15 < i14; i15++) {
                                                    AbstractC30253EFc.A0K(abstractC30253EFc, arrayList4);
                                                }
                                                break;
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b12);
                                            break;
                                        }
                                    case 14:
                                        if (b12 == 10) {
                                            lA0C46 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b12);
                                            break;
                                        }
                                    case 15:
                                        if (b12 == 2) {
                                            boolA098 = AbstractC30253EFc.A09(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b12);
                                            break;
                                        }
                                    case 16:
                                        if (b12 == 10) {
                                            lA0C47 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b12);
                                            break;
                                        }
                                    case 17:
                                        if (b12 == 11) {
                                            strA0l9 = abstractC30253EFc.A0l();
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b12);
                                            break;
                                        }
                                    case 18:
                                        if (b12 == 11) {
                                            strA0l10 = abstractC30253EFc.A0l();
                                            break;
                                        } else {
                                            TIF.A00(abstractC30253EFc, b12);
                                            break;
                                        }
                                    default:
                                        TIF.A00(abstractC30253EFc, b12);
                                        break;
                                }
                            } else if (b12 == 15) {
                                int i16 = abstractC30253EFc.A0i().A01;
                                arrayList3 = new ArrayList(Math.max(0, i16));
                                if (i16 >= 0) {
                                    for (int i17 = 0; i17 < i16; i17++) {
                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayList3);
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b12);
                            }
                        } else if (b12 == 10) {
                            lA0C48 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b12);
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 13:
                if (c58942lE.A00 == A0B.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F10 = null;
                    ArrayList arrayListA1F11 = null;
                    ArrayList arrayListA1F12 = null;
                    ArrayList arrayListA1F13 = null;
                    ArrayList arrayListA1F14 = null;
                    Long lA0C49 = null;
                    while (true) {
                        C58942lE c58942lEA0h13 = abstractC30253EFc.A0h();
                        byte b13 = c58942lEA0h13.A00;
                        if (b13 == 0) {
                            abstractC30253EFc.A0p();
                            C59216TkK c59216TkK = new C59216TkK();
                            c59216TkK.protectedProfileIdsAdded = arrayListA1F11;
                            c59216TkK.protectedProfileIdsRemoved = arrayListA1F12;
                            c59216TkK.unprotectedProfileIdsAdded = arrayListA1F13;
                            c59216TkK.unprotectedProfileIdsRemoved = arrayListA1F14;
                            c59216TkK.irisSeqId = lA0C49;
                            c59216TkK.irisTags = arrayListA1F10;
                            c59225TkT = c59216TkK;
                            break;
                        } else {
                            short s13 = c58942lEA0h13.A03;
                            int i18 = 0;
                            if (s13 != 1) {
                                if (s13 != 2) {
                                    if (s13 != 3) {
                                        if (s13 != 4) {
                                            if (s13 != 1000) {
                                                if (s13 == 1015 && b13 == 15) {
                                                    int iA0710 = AbstractC30253EFc.A07(abstractC30253EFc);
                                                    arrayListA1F10 = ECK.A1F(iA0710);
                                                    if (iA0710 >= 0) {
                                                        while (i18 < iA0710) {
                                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F10);
                                                            i18++;
                                                        }
                                                    }
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b13);
                                                }
                                            } else if (b13 == 10) {
                                                lA0C49 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b13);
                                            }
                                        } else if (b13 == 15) {
                                            int iA0711 = AbstractC30253EFc.A07(abstractC30253EFc);
                                            arrayListA1F14 = ECK.A1F(iA0711);
                                            if (iA0711 >= 0) {
                                                while (i18 < iA0711) {
                                                    AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1F14);
                                                    i18++;
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b13);
                                        }
                                    } else if (b13 == 15) {
                                        int iA0712 = AbstractC30253EFc.A07(abstractC30253EFc);
                                        arrayListA1F13 = ECK.A1F(iA0712);
                                        if (iA0712 >= 0) {
                                            while (i18 < iA0712) {
                                                AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1F13);
                                                i18++;
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b13);
                                    }
                                } else if (b13 == 15) {
                                    int iA0713 = AbstractC30253EFc.A07(abstractC30253EFc);
                                    arrayListA1F12 = ECK.A1F(iA0713);
                                    if (iA0713 >= 0) {
                                        while (i18 < iA0713) {
                                            AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1F12);
                                            i18++;
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b13);
                                }
                            } else if (b13 == 15) {
                                int iA0714 = AbstractC30253EFc.A07(abstractC30253EFc);
                                arrayListA1F11 = ECK.A1F(iA0714);
                                if (iA0714 >= 0) {
                                    while (i18 < iA0714) {
                                        AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1F11);
                                        i18++;
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b13);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            default:
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
        }
    }

    @Override // p000X.H08
    public void A09(AbstractC30253EFc abstractC30253EFc, short s) {
        switch (s) {
            case 1:
                ((C59225TkT) this.value_).DM3(abstractC30253EFc);
                return;
            case 2:
                ((C59220TkO) this.value_).DM3(abstractC30253EFc);
                return;
            case 3:
                ((C59207TkB) this.value_).DM3(abstractC30253EFc);
                return;
            case 4:
                ((C59206TkA) this.value_).DM3(abstractC30253EFc);
                return;
            case 5:
                ((C59205Tk9) this.value_).DM3(abstractC30253EFc);
                return;
            case 6:
                ((C59214TkI) this.value_).DM3(abstractC30253EFc);
                return;
            case 7:
                ((C59208TkC) this.value_).DM3(abstractC30253EFc);
                return;
            case 8:
                ((C59213TkH) this.value_).DM3(abstractC30253EFc);
                return;
            case 9:
                ((C59204Tk8) this.value_).DM3(abstractC30253EFc);
                return;
            case 10:
                ((C59232Tka) this.value_).DM3(abstractC30253EFc);
                return;
            case 11:
                ((C59231TkZ) this.value_).DM3(abstractC30253EFc);
                return;
            case 12:
                ((C59233Tkb) this.value_).DM3(abstractC30253EFc);
                return;
            case 13:
                ((C59216TkK) this.value_).DM3(abstractC30253EFc);
                return;
            default:
                throw C18O.A0V("Cannot write union with unknown field ", s);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof C56615SLq) {
            return A0A((H08) obj);
        }
        return false;
    }

    @Override // p000X.H08
    public C58942lE getFieldDesc(int i) {
        switch (i) {
            case 1:
                return A02;
            case 2:
                return A0D;
            case 3:
                return A07;
            case 4:
                return A06;
            case 5:
                return A05;
            case 6:
                return A0A;
            case 7:
                return A08;
            case 8:
                return A04;
            case 9:
                return A03;
            case 10:
                return A01;
            case 11:
                return A09;
            case 12:
                return A0C;
            case 13:
                return A0B;
            default:
                throw AbstractC10760Rg.A03("Unknown field id ", i);
        }
    }

    public int hashCode() {
        return H08.A03(this);
    }
}

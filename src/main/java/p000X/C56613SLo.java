package p000X;

import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.SLo */
/* loaded from: classes11.dex */
public final class C56613SLo extends H08 {
    public static final C58942lE A01 = ECF.A0z("facebookContext", (byte) 12, 1);
    public static final C58942lE A02 = ECK.A0v("instagramContext", (byte) 12);
    public static final C58942lE A03 = ECK.A0w("oculusContext", (byte) 12);
    public static final Map A00 = AnonymousClass001.A0w();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.H08
    public Object A07(C58942lE c58942lE, AbstractC30253EFc abstractC30253EFc) {
        C59215TkJ c59215TkJ;
        short s = c58942lE.A03;
        if (s == 1) {
            if (c58942lE.A00 == A01.A00) {
                abstractC30253EFc.A0o();
                C59200Tk2 c59200Tk2 = null;
                C59198Tk0 c59198Tk0 = null;
                C59199Tk1 c59199Tk1 = null;
                C59229TkX c59229TkXA00 = null;
                C59197Tjz c59197Tjz = null;
                while (true) {
                    C58942lE c58942lEA0h = abstractC30253EFc.A0h();
                    byte b = c58942lEA0h.A00;
                    if (b == 0) {
                        break;
                    }
                    short s2 = c58942lEA0h.A03;
                    if (s2 != 1) {
                        if (s2 != 2) {
                            if (s2 != 3) {
                                if (s2 != 4) {
                                    if (s2 == 5 && b == 12) {
                                        abstractC30253EFc.A0o();
                                        SYM symA00 = null;
                                        C59210TkE c59210TkE = null;
                                        while (true) {
                                            C58942lE c58942lEA0h2 = abstractC30253EFc.A0h();
                                            byte b2 = c58942lEA0h2.A00;
                                            if (b2 == 0) {
                                                break;
                                            }
                                            short s3 = c58942lEA0h2.A03;
                                            if (s3 != 1) {
                                                if (s3 == 2 && b2 == 12) {
                                                    abstractC30253EFc.A0o();
                                                    Long lA0C = null;
                                                    SYI syi = null;
                                                    SYF syf = null;
                                                    while (true) {
                                                        C58942lE c58942lEA0h3 = abstractC30253EFc.A0h();
                                                        byte b3 = c58942lEA0h3.A00;
                                                        if (b3 == 0) {
                                                            break;
                                                        }
                                                        short s4 = c58942lEA0h3.A03;
                                                        if (s4 != 1) {
                                                            if (s4 != 2) {
                                                                if (s4 == 3 && b3 == 8) {
                                                                    int iA0f = abstractC30253EFc.A0f();
                                                                    syf = iA0f != 0 ? iA0f != 1 ? iA0f != 2 ? iA0f != 3 ? null : SYF.AVAILABLE : SYF.AWAY : SYF.FOCUSING : SYF.UNKNOWN;
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b3);
                                                                }
                                                            } else if (b3 == 8) {
                                                                int iA0f2 = abstractC30253EFc.A0f();
                                                                syi = iA0f2 != 0 ? iA0f2 != 1 ? iA0f2 != 2 ? iA0f2 != 3 ? iA0f2 != 4 ? null : SYI.AVAILABLE : SYI.AWAY : SYI.BUSY : SYI.FOCUSING : SYI.UNKNOWN;
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b3);
                                                            }
                                                        } else if (b3 == 10) {
                                                            lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b3);
                                                        }
                                                    }
                                                    abstractC30253EFc.A0p();
                                                    c59210TkE = new C59210TkE();
                                                    c59210TkE.copresenceObjectID = lA0C;
                                                    c59210TkE.richAvailability = syi;
                                                    c59210TkE.copresenceRichAvailability = syf;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b2);
                                                }
                                            } else if (b2 == 8) {
                                                symA00 = SYM.A00(abstractC30253EFc.A0f());
                                            } else {
                                                TIF.A00(abstractC30253EFc, b2);
                                            }
                                        }
                                        abstractC30253EFc.A0p();
                                        c59200Tk2 = new C59200Tk2();
                                        c59200Tk2.type = symA00;
                                        c59200Tk2.newContext = c59210TkE;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    }
                                } else if (b == 12) {
                                    abstractC30253EFc.A0o();
                                    SYM symA002 = null;
                                    C59201Tk3 c59201Tk3 = null;
                                    while (true) {
                                        C58942lE c58942lEA0h4 = abstractC30253EFc.A0h();
                                        byte b4 = c58942lEA0h4.A00;
                                        if (b4 == 0) {
                                            break;
                                        }
                                        short s5 = c58942lEA0h4.A03;
                                        if (s5 != 1) {
                                            if (s5 == 2 && b4 == 12) {
                                                abstractC30253EFc.A0o();
                                                Long lA0C2 = null;
                                                SYB syb = null;
                                                while (true) {
                                                    C58942lE c58942lEA0h5 = abstractC30253EFc.A0h();
                                                    byte b5 = c58942lEA0h5.A00;
                                                    if (b5 == 0) {
                                                        break;
                                                    }
                                                    short s6 = c58942lEA0h5.A03;
                                                    if (s6 != 1) {
                                                        if (s6 == 2 && b5 == 8) {
                                                            int iA0f3 = abstractC30253EFc.A0f();
                                                            syb = iA0f3 != 1 ? iA0f3 != 2 ? iA0f3 != 3 ? null : SYB.CommunityChannel : SYB.Group : SYB.OneToOne;
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b5);
                                                        }
                                                    } else if (b5 == 10) {
                                                        lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b5);
                                                    }
                                                }
                                                abstractC30253EFc.A0p();
                                                c59201Tk3 = new C59201Tk3();
                                                c59201Tk3.threadId = lA0C2;
                                                c59201Tk3.threadType = syb;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b4);
                                            }
                                        } else if (b4 == 8) {
                                            symA002 = SYM.A00(abstractC30253EFc.A0f());
                                        } else {
                                            TIF.A00(abstractC30253EFc, b4);
                                        }
                                    }
                                    abstractC30253EFc.A0p();
                                    c59197Tjz = new C59197Tjz();
                                    c59197Tjz.type = symA002;
                                    c59197Tjz.newContext = c59201Tk3;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                }
                            } else if (b == 12) {
                                c59229TkXA00 = C59229TkX.A00(abstractC30253EFc);
                            }
                            TIF.A00(abstractC30253EFc, b);
                        } else if (b == 12) {
                            abstractC30253EFc.A0o();
                            SYM symA003 = null;
                            C59179Tjh c59179Tjh = null;
                            while (true) {
                                C58942lE c58942lEA0h6 = abstractC30253EFc.A0h();
                                byte b6 = c58942lEA0h6.A00;
                                if (b6 == 0) {
                                    break;
                                }
                                short s7 = c58942lEA0h6.A03;
                                if (s7 != 1) {
                                    if (s7 == 2 && b6 == 12) {
                                        abstractC30253EFc.A0o();
                                        while (true) {
                                            byte b7 = abstractC30253EFc.A0h().A00;
                                            if (b7 == 0) {
                                                break;
                                            }
                                            TIF.A00(abstractC30253EFc, b7);
                                        }
                                        abstractC30253EFc.A0p();
                                        c59179Tjh = new C59179Tjh();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b6);
                                    }
                                } else if (b6 == 8) {
                                    symA003 = SYM.A00(abstractC30253EFc.A0f());
                                } else {
                                    TIF.A00(abstractC30253EFc, b6);
                                }
                            }
                            abstractC30253EFc.A0p();
                            c59199Tk1 = new C59199Tk1();
                            c59199Tk1.type = symA003;
                            c59199Tk1.newContext = c59179Tjh;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } else {
                            TIF.A00(abstractC30253EFc, b);
                        }
                    } else if (b == 12) {
                        abstractC30253EFc.A0o();
                        SYM symA004 = null;
                        C59184Tjm c59184Tjm = null;
                        while (true) {
                            C58942lE c58942lEA0h7 = abstractC30253EFc.A0h();
                            byte b8 = c58942lEA0h7.A00;
                            if (b8 == 0) {
                                break;
                            }
                            short s8 = c58942lEA0h7.A03;
                            if (s8 != 1) {
                                if (s8 == 2 && b8 == 12) {
                                    abstractC30253EFc.A0o();
                                    Long lA0C3 = null;
                                    while (true) {
                                        C58942lE c58942lEA0h8 = abstractC30253EFc.A0h();
                                        byte b9 = c58942lEA0h8.A00;
                                        if (b9 == 0) {
                                            break;
                                        }
                                        if (c58942lEA0h8.A03 == 1 && b9 == 10) {
                                            lA0C3 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b9);
                                        }
                                    }
                                    abstractC30253EFc.A0p();
                                    c59184Tjm = new C59184Tjm();
                                    c59184Tjm.latestAlohaProxyUserId = lA0C3;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    TIF.A00(abstractC30253EFc, b8);
                                }
                            } else if (b8 == 8) {
                                symA004 = SYM.A00(abstractC30253EFc.A0f());
                            } else {
                                TIF.A00(abstractC30253EFc, b8);
                            }
                        }
                        abstractC30253EFc.A0p();
                        c59198Tk0 = new C59198Tk0();
                        c59198Tk0.type = symA004;
                        c59198Tk0.newContext = c59184Tjm;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                }
                abstractC30253EFc.A0p();
                C59215TkJ c59215TkJ2 = new C59215TkJ();
                c59215TkJ2.portalMutation = c59198Tk0;
                c59215TkJ2.sidebandMutation = c59199Tk1;
                c59215TkJ2.oculusMutation = c59229TkXA00;
                c59215TkJ2.messengerThreadCopresenceMutation = c59197Tjz;
                c59215TkJ2.workroomsMutation = c59200Tk2;
                c59215TkJ = c59215TkJ2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c59215TkJ;
            }
            TIF.A00(abstractC30253EFc, c58942lE.A00);
            return null;
        }
        if (s != 2) {
            if (s == 3 && c58942lE.A00 == A03.A00) {
                abstractC30253EFc.A0o();
                C59229TkX c59229TkXA002 = null;
                while (true) {
                    C58942lE c58942lEA0h9 = abstractC30253EFc.A0h();
                    byte b10 = c58942lEA0h9.A00;
                    if (b10 == 0) {
                        break;
                    }
                    if (c58942lEA0h9.A03 == 1 && b10 == 12) {
                        c59229TkXA002 = C59229TkX.A00(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b10);
                    }
                }
                abstractC30253EFc.A0p();
                C59182Tjk c59182Tjk = new C59182Tjk();
                c59182Tjk.oculusMutation = c59229TkXA002;
                c59215TkJ = c59182Tjk;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c59215TkJ;
            }
            TIF.A00(abstractC30253EFc, c58942lE.A00);
            return null;
        }
        if (c58942lE.A00 == A02.A00) {
            abstractC30253EFc.A0o();
            C59195Tjx c59195Tjx = null;
            C59194Tjw c59194Tjw = null;
            while (true) {
                C58942lE c58942lEA0h10 = abstractC30253EFc.A0h();
                byte b11 = c58942lEA0h10.A00;
                if (b11 == 0) {
                    abstractC30253EFc.A0p();
                    C59196Tjy c59196Tjy = new C59196Tjy();
                    c59196Tjy.threadCopresenceMutation = c59195Tjx;
                    c59196Tjy.reelsTogetherMutation = c59194Tjw;
                    c59215TkJ = c59196Tjy;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c59215TkJ;
                }
                short s9 = c58942lEA0h10.A03;
                if (s9 != 1) {
                    if (s9 == 2 && b11 == 12) {
                        abstractC30253EFc.A0o();
                        SYM symA005 = null;
                        C59217TkL c59217TkL = null;
                        while (true) {
                            C58942lE c58942lEA0h11 = abstractC30253EFc.A0h();
                            byte b12 = c58942lEA0h11.A00;
                            if (b12 == 0) {
                                abstractC30253EFc.A0p();
                                c59194Tjw = new C59194Tjw();
                                c59194Tjw.type = symA005;
                                c59194Tjw.newContext = c59217TkL;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            } else {
                                short s10 = c58942lEA0h11.A03;
                                if (s10 != 1) {
                                    if (s10 == 2 && b12 == 12) {
                                        abstractC30253EFc.A0o();
                                        Long lA0C4 = null;
                                        SY3 sy3 = null;
                                        Long lA0C5 = null;
                                        Long lA0C6 = null;
                                        Boolean boolA09 = null;
                                        String strA0l = null;
                                        while (true) {
                                            C58942lE c58942lEA0h12 = abstractC30253EFc.A0h();
                                            byte b13 = c58942lEA0h12.A00;
                                            if (b13 != 0) {
                                                switch (c58942lEA0h12.A03) {
                                                    case 1:
                                                        if (b13 != 8) {
                                                            TIF.A00(abstractC30253EFc, b13);
                                                            break;
                                                        } else if (abstractC30253EFc.A0f() == 1) {
                                                            sy3 = SY3.A01;
                                                            break;
                                                        } else {
                                                            sy3 = null;
                                                            break;
                                                        }
                                                    case 2:
                                                        if (b13 != 10) {
                                                            TIF.A00(abstractC30253EFc, b13);
                                                            break;
                                                        } else {
                                                            lA0C5 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            break;
                                                        }
                                                    case 3:
                                                        if (b13 != 10) {
                                                            TIF.A00(abstractC30253EFc, b13);
                                                            break;
                                                        } else {
                                                            lA0C6 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            break;
                                                        }
                                                    case 4:
                                                        if (b13 != 2) {
                                                            TIF.A00(abstractC30253EFc, b13);
                                                            break;
                                                        } else {
                                                            boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                            break;
                                                        }
                                                    case 5:
                                                        if (b13 != 11) {
                                                            TIF.A00(abstractC30253EFc, b13);
                                                            break;
                                                        } else {
                                                            strA0l = abstractC30253EFc.A0l();
                                                            break;
                                                        }
                                                    case 6:
                                                        if (b13 != 10) {
                                                            TIF.A00(abstractC30253EFc, b13);
                                                            break;
                                                        } else {
                                                            lA0C4 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            break;
                                                        }
                                                    default:
                                                        TIF.A00(abstractC30253EFc, b13);
                                                        break;
                                                }
                                            } else {
                                                abstractC30253EFc.A0p();
                                                c59217TkL = new C59217TkL();
                                                c59217TkL.surfaceType = sy3;
                                                c59217TkL.surfaceId = lA0C5;
                                                c59217TkL.clipId = lA0C6;
                                                c59217TkL.isInLobby = boolA09;
                                                c59217TkL.mutationId = strA0l;
                                                c59217TkL.clientTimestamp = lA0C4;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            }
                                        }
                                    } else {
                                        TIF.A00(abstractC30253EFc, b12);
                                    }
                                } else if (b12 == 8) {
                                    symA005 = SYM.A00(abstractC30253EFc.A0f());
                                } else {
                                    TIF.A00(abstractC30253EFc, b12);
                                }
                            }
                        }
                    } else {
                        TIF.A00(abstractC30253EFc, b11);
                    }
                } else if (b11 == 12) {
                    abstractC30253EFc.A0o();
                    SYM symA006 = null;
                    C59218TkM c59218TkM = null;
                    while (true) {
                        C58942lE c58942lEA0h13 = abstractC30253EFc.A0h();
                        byte b14 = c58942lEA0h13.A00;
                        if (b14 == 0) {
                            abstractC30253EFc.A0p();
                            c59195Tjx = new C59195Tjx();
                            c59195Tjx.type = symA006;
                            c59195Tjx.newContext = c59218TkM;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } else {
                            short s11 = c58942lEA0h13.A03;
                            if (s11 != 1) {
                                if (s11 == 2 && b14 == 12) {
                                    abstractC30253EFc.A0o();
                                    String strA0l2 = null;
                                    Long lA0C7 = null;
                                    SYB syb2 = null;
                                    Boolean boolA092 = null;
                                    String strA0l3 = null;
                                    Long lA0C8 = null;
                                    while (true) {
                                        C58942lE c58942lEA0h14 = abstractC30253EFc.A0h();
                                        byte b15 = c58942lEA0h14.A00;
                                        if (b15 != 0) {
                                            switch (c58942lEA0h14.A03) {
                                                case 1:
                                                    if (b15 != 10) {
                                                        TIF.A00(abstractC30253EFc, b15);
                                                        break;
                                                    } else {
                                                        lA0C7 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    }
                                                case 2:
                                                    if (b15 != 8) {
                                                        TIF.A00(abstractC30253EFc, b15);
                                                        break;
                                                    } else {
                                                        int iA0f4 = abstractC30253EFc.A0f();
                                                        if (iA0f4 == 1) {
                                                            syb2 = SYB.OneToOne;
                                                            break;
                                                        } else if (iA0f4 == 2) {
                                                            syb2 = SYB.Group;
                                                            break;
                                                        } else if (iA0f4 == 3) {
                                                            syb2 = SYB.CommunityChannel;
                                                            break;
                                                        } else {
                                                            syb2 = null;
                                                            break;
                                                        }
                                                    }
                                                case 3:
                                                    if (b15 != 2) {
                                                        TIF.A00(abstractC30253EFc, b15);
                                                        break;
                                                    } else {
                                                        boolA092 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                        break;
                                                    }
                                                case 4:
                                                    if (b15 != 11) {
                                                        TIF.A00(abstractC30253EFc, b15);
                                                        break;
                                                    } else {
                                                        strA0l3 = abstractC30253EFc.A0l();
                                                        break;
                                                    }
                                                case 5:
                                                    if (b15 != 10) {
                                                        TIF.A00(abstractC30253EFc, b15);
                                                        break;
                                                    } else {
                                                        lA0C8 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        break;
                                                    }
                                                case 6:
                                                    if (b15 != 11) {
                                                        TIF.A00(abstractC30253EFc, b15);
                                                        break;
                                                    } else {
                                                        strA0l2 = abstractC30253EFc.A0l();
                                                        break;
                                                    }
                                                default:
                                                    TIF.A00(abstractC30253EFc, b15);
                                                    break;
                                            }
                                        } else {
                                            abstractC30253EFc.A0p();
                                            c59218TkM = new C59218TkM();
                                            c59218TkM.threadId = lA0C7;
                                            c59218TkM.threadType = syb2;
                                            c59218TkM.isInReelsTogether = boolA092;
                                            c59218TkM.mutationId = strA0l3;
                                            c59218TkM.clientTimestamp = lA0C8;
                                            c59218TkM.igThreadId = strA0l2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b14);
                                }
                            } else if (b14 == 8) {
                                symA006 = SYM.A00(abstractC30253EFc.A0f());
                            } else {
                                TIF.A00(abstractC30253EFc, b14);
                            }
                        }
                    }
                } else {
                    TIF.A00(abstractC30253EFc, b11);
                }
            }
        }
        TIF.A00(abstractC30253EFc, c58942lE.A00);
        return null;
    }

    @Override // p000X.H08
    public void A09(AbstractC30253EFc abstractC30253EFc, short s) {
        if (s == 1) {
            ((C59215TkJ) this.value_).DM3(abstractC30253EFc);
        } else if (s == 2) {
            ((C59196Tjy) this.value_).DM3(abstractC30253EFc);
        } else {
            if (s != 3) {
                throw C18O.A0V("Cannot write union with unknown field ", s);
            }
            ((C59182Tjk) this.value_).DM3(abstractC30253EFc);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof C56613SLo) {
            return A0A((H08) obj);
        }
        return false;
    }

    @Override // p000X.H08
    public C58942lE getFieldDesc(int i) {
        if (i == 1) {
            return A01;
        }
        if (i == 2) {
            return A02;
        }
        if (i == 3) {
            return A03;
        }
        throw AbstractC10760Rg.A03("Unknown field id ", i);
    }

    public int hashCode() {
        return H08.A03(this);
    }
}

package p000X;

import java.util.ArrayList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class SLm extends H08 {
    public static final C58942lE A01 = ECF.A0z("add_actions", (byte) 12, 1);
    public static final C58942lE A02 = ECK.A0v("add_ranges", (byte) 12);
    public static final Map A00 = AnonymousClass001.A0w();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.H08
    public Object A07(C58942lE c58942lE, AbstractC30253EFc abstractC30253EFc) {
        C59180Tji c59180Tji;
        short s = c58942lE.A03;
        if (s != 1) {
            if (s == 2 && c58942lE.A00 == A02.A00) {
                abstractC30253EFc.A0o();
                ArrayList arrayListA1F = null;
                while (true) {
                    C58942lE c58942lEA0h = abstractC30253EFc.A0h();
                    byte b = c58942lEA0h.A00;
                    if (b == 0) {
                        abstractC30253EFc.A0p();
                        C59181Tjj c59181Tjj = new C59181Tjj();
                        c59181Tjj.ranges = arrayListA1F;
                        c59180Tji = c59181Tjj;
                        break;
                    }
                    if (c58942lEA0h.A03 == 1 && b == 15) {
                        int iA07 = AbstractC30253EFc.A07(abstractC30253EFc);
                        int iA09 = 0;
                        arrayListA1F = ECK.A1F(iA07);
                        if (iA07 < 0) {
                            break;
                        }
                        while (iA09 < iA07) {
                            abstractC30253EFc.A0o();
                            SY8 sy8 = null;
                            C59189Tjr c59189Tjr = null;
                            FEm fEm = null;
                            Double dValueOf = null;
                            while (true) {
                                C58942lE c58942lEA0h2 = abstractC30253EFc.A0h();
                                byte b2 = c58942lEA0h2.A00;
                                if (b2 == 0) {
                                    break;
                                }
                                short s2 = c58942lEA0h2.A03;
                                if (s2 != 1) {
                                    if (s2 != 2) {
                                        if (s2 != 3) {
                                            if (s2 == 4 && b2 == 4) {
                                                dValueOf = Double.valueOf(abstractC30253EFc.A0d());
                                            } else {
                                                TIF.A00(abstractC30253EFc, b2);
                                            }
                                        } else if (b2 == 12) {
                                            fEm = new FEm();
                                            fEm.A08(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b2);
                                        }
                                    } else if (b2 == 12) {
                                        abstractC30253EFc.A0o();
                                        SY5 sy5 = null;
                                        SLl sLl = null;
                                        while (true) {
                                            C58942lE c58942lEA0h3 = abstractC30253EFc.A0h();
                                            byte b3 = c58942lEA0h3.A00;
                                            if (b3 == 0) {
                                                break;
                                            }
                                            short s3 = c58942lEA0h3.A03;
                                            if (s3 != 1) {
                                                if (s3 == 2 && b3 == 12) {
                                                    sLl = new SLl();
                                                    sLl.A08(abstractC30253EFc);
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b3);
                                                }
                                            } else if (b3 == 8) {
                                                int iA0f = abstractC30253EFc.A0f();
                                                sy5 = iA0f != 0 ? iA0f != 1 ? null : SY5.MESSAGE : SY5.UNKNOWN_TARGET_TYPE;
                                            } else {
                                                TIF.A00(abstractC30253EFc, b3);
                                            }
                                        }
                                        abstractC30253EFc.A0p();
                                        c59189Tjr = new C59189Tjr();
                                        c59189Tjr.type = sy5;
                                        c59189Tjr.data = sLl;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    } else {
                                        TIF.A00(abstractC30253EFc, b2);
                                    }
                                } else if (b2 == 8) {
                                    int iA0f2 = abstractC30253EFc.A0f();
                                    sy8 = iA0f2 != 0 ? iA0f2 != 1 ? iA0f2 != 2 ? null : SY8.INTENT : SY8.ENTITY : SY8.UNKNOWN_RANGE_TYPE;
                                } else {
                                    TIF.A00(abstractC30253EFc, b2);
                                }
                            }
                            abstractC30253EFc.A0p();
                            C59212TkG c59212TkG = new C59212TkG();
                            c59212TkG.type = sy8;
                            c59212TkG.target = c59189Tjr;
                            c59212TkG.data = fEm;
                            c59212TkG.confidence = dValueOf;
                            iA09 = ECK.A09(c59212TkG, arrayListA1F, iA09);
                        }
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                }
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c59180Tji;
            }
            TIF.A00(abstractC30253EFc, c58942lE.A00);
            return null;
        }
        if (c58942lE.A00 == A01.A00) {
            abstractC30253EFc.A0o();
            ArrayList arrayListA1F2 = null;
            while (true) {
                C58942lE c58942lEA0h4 = abstractC30253EFc.A0h();
                byte b4 = c58942lEA0h4.A00;
                if (b4 == 0) {
                    abstractC30253EFc.A0p();
                    C59180Tji c59180Tji2 = new C59180Tji();
                    c59180Tji2.actions = arrayListA1F2;
                    c59180Tji = c59180Tji2;
                } else if (c58942lEA0h4.A03 == 1 && b4 == 15) {
                    int iA072 = AbstractC30253EFc.A07(abstractC30253EFc);
                    int iA092 = 0;
                    arrayListA1F2 = ECK.A1F(iA072);
                    if (iA072 >= 0) {
                        while (iA092 < iA072) {
                            abstractC30253EFc.A0o();
                            Double dValueOf2 = null;
                            String strA0l = null;
                            String strA0l2 = null;
                            SYO syo = null;
                            String strA0l3 = null;
                            C32389FEr c32389FEr = null;
                            String strA0l4 = null;
                            String strA0l5 = null;
                            C59190Tjs c59190Tjs = null;
                            C59202Tk5 c59202Tk5 = null;
                            C59211TkF c59211TkF = null;
                            Double dValueOf3 = null;
                            Double dValueOf4 = null;
                            Boolean boolA09 = null;
                            String strA0l6 = null;
                            while (true) {
                                C58942lE c58942lEA0h5 = abstractC30253EFc.A0h();
                                byte b5 = c58942lEA0h5.A00;
                                if (b5 != 0) {
                                    switch (c58942lEA0h5.A03) {
                                        case 1:
                                            if (b5 != 4) {
                                                TIF.A00(abstractC30253EFc, b5);
                                                break;
                                            } else {
                                                dValueOf2 = Double.valueOf(abstractC30253EFc.A0d());
                                                break;
                                            }
                                        case 2:
                                            if (b5 != 11) {
                                                TIF.A00(abstractC30253EFc, b5);
                                                break;
                                            } else {
                                                strA0l = abstractC30253EFc.A0l();
                                                break;
                                            }
                                        case 3:
                                            if (b5 != 11) {
                                                TIF.A00(abstractC30253EFc, b5);
                                                break;
                                            } else {
                                                strA0l2 = abstractC30253EFc.A0l();
                                                break;
                                            }
                                        case 4:
                                            if (b5 != 8) {
                                                TIF.A00(abstractC30253EFc, b5);
                                                break;
                                            } else {
                                                syo = (SYO) AbstractC93744aC.A0h(SYO.A00, abstractC30253EFc.A0f());
                                                break;
                                            }
                                        case 5:
                                            if (b5 != 11) {
                                                TIF.A00(abstractC30253EFc, b5);
                                                break;
                                            } else {
                                                strA0l3 = abstractC30253EFc.A0l();
                                                break;
                                            }
                                        case 6:
                                            if (b5 != 12) {
                                                TIF.A00(abstractC30253EFc, b5);
                                                break;
                                            } else {
                                                c32389FEr = new C32389FEr();
                                                c32389FEr.A08(abstractC30253EFc);
                                                break;
                                            }
                                        case 7:
                                            if (b5 != 11) {
                                                TIF.A00(abstractC30253EFc, b5);
                                                break;
                                            } else {
                                                strA0l4 = abstractC30253EFc.A0l();
                                                break;
                                            }
                                        case 8:
                                            if (b5 != 11) {
                                                TIF.A00(abstractC30253EFc, b5);
                                                break;
                                            } else {
                                                strA0l5 = abstractC30253EFc.A0l();
                                                break;
                                            }
                                        case 9:
                                            if (b5 != 12) {
                                                TIF.A00(abstractC30253EFc, b5);
                                                break;
                                            } else {
                                                abstractC30253EFc.A0o();
                                                String strA0l7 = null;
                                                String strA0l8 = null;
                                                while (true) {
                                                    C58942lE c58942lEA0h6 = abstractC30253EFc.A0h();
                                                    byte b6 = c58942lEA0h6.A00;
                                                    if (b6 == 0) {
                                                        abstractC30253EFc.A0p();
                                                        c59190Tjs = new C59190Tjs();
                                                        c59190Tjs.other_user_fbid = strA0l7;
                                                        c59190Tjs.thread_fbid = strA0l8;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        break;
                                                    } else {
                                                        short s4 = c58942lEA0h6.A03;
                                                        if (s4 != 1) {
                                                            if (s4 == 2 && b6 == 11) {
                                                                strA0l8 = abstractC30253EFc.A0l();
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b6);
                                                            }
                                                        } else if (b6 == 11) {
                                                            strA0l7 = abstractC30253EFc.A0l();
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b6);
                                                        }
                                                    }
                                                }
                                            }
                                            break;
                                        case 10:
                                            if (b5 != 12) {
                                                TIF.A00(abstractC30253EFc, b5);
                                                break;
                                            } else {
                                                abstractC30253EFc.A0o();
                                                Long lA0C = null;
                                                Long lA0C2 = null;
                                                SY7 sy7 = null;
                                                while (true) {
                                                    C58942lE c58942lEA0h7 = abstractC30253EFc.A0h();
                                                    byte b7 = c58942lEA0h7.A00;
                                                    if (b7 == 0) {
                                                        abstractC30253EFc.A0p();
                                                        c59202Tk5 = new C59202Tk5();
                                                        c59202Tk5.timestamp = lA0C;
                                                        c59202Tk5.mtl = lA0C2;
                                                        c59202Tk5.display_mode = sy7;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        break;
                                                    } else {
                                                        short s5 = c58942lEA0h7.A03;
                                                        if (s5 != 1) {
                                                            if (s5 != 2) {
                                                                if (s5 == 3 && b7 == 8) {
                                                                    int iA0f3 = abstractC30253EFc.A0f();
                                                                    sy7 = iA0f3 != 0 ? iA0f3 != 1 ? iA0f3 != 2 ? null : SY7.IN_THREAD_ONLY : SY7.ON_ENTER_ONLY : SY7.ALWAYS;
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b7);
                                                                }
                                                            } else if (b7 == 10) {
                                                                lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b7);
                                                            }
                                                        } else if (b7 == 10) {
                                                            lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b7);
                                                        }
                                                    }
                                                }
                                            }
                                            break;
                                        case 11:
                                            if (b5 != 12) {
                                                TIF.A00(abstractC30253EFc, b5);
                                                break;
                                            } else {
                                                abstractC30253EFc.A0o();
                                                String strA0l9 = null;
                                                String strA0l10 = null;
                                                String strA0l11 = null;
                                                C59188Tjq c59188Tjq = null;
                                                while (true) {
                                                    C58942lE c58942lEA0h8 = abstractC30253EFc.A0h();
                                                    byte b8 = c58942lEA0h8.A00;
                                                    if (b8 == 0) {
                                                        abstractC30253EFc.A0p();
                                                        c59211TkF = new C59211TkF();
                                                        c59211TkF.title = strA0l9;
                                                        c59211TkF.subtitle = strA0l10;
                                                        c59211TkF.image_url = strA0l11;
                                                        c59211TkF.auxiliary_action = c59188Tjq;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        break;
                                                    } else {
                                                        short s6 = c58942lEA0h8.A03;
                                                        if (s6 != 1) {
                                                            if (s6 != 2) {
                                                                if (s6 != 3) {
                                                                    if (s6 == 4 && b8 == 12) {
                                                                        abstractC30253EFc.A0o();
                                                                        SYD syd = null;
                                                                        SLk sLk = null;
                                                                        while (true) {
                                                                            C58942lE c58942lEA0h9 = abstractC30253EFc.A0h();
                                                                            byte b9 = c58942lEA0h9.A00;
                                                                            if (b9 == 0) {
                                                                                abstractC30253EFc.A0p();
                                                                                c59188Tjq = new C59188Tjq();
                                                                                c59188Tjq.type = syd;
                                                                                c59188Tjq.parameters = sLk;
                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            } else {
                                                                                short s7 = c58942lEA0h9.A03;
                                                                                if (s7 != 1) {
                                                                                    if (s7 == 2 && b9 == 12) {
                                                                                        sLk = new SLk();
                                                                                        sLk.A08(abstractC30253EFc);
                                                                                    } else {
                                                                                        TIF.A00(abstractC30253EFc, b9);
                                                                                    }
                                                                                } else if (b9 == 8) {
                                                                                    int iA0f4 = abstractC30253EFc.A0f();
                                                                                    syd = iA0f4 != 0 ? iA0f4 != 1 ? iA0f4 != 2 ? iA0f4 != 3 ? null : SYD.SEND : SYD.SAVE : SYD.SHARE_MEDIA : SYD.UNKNOWN_AUXILIARY_ACTION_TYPE;
                                                                                } else {
                                                                                    TIF.A00(abstractC30253EFc, b9);
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b8);
                                                                    }
                                                                } else if (b8 == 11) {
                                                                    strA0l11 = abstractC30253EFc.A0l();
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b8);
                                                                }
                                                            } else if (b8 == 11) {
                                                                strA0l10 = abstractC30253EFc.A0l();
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b8);
                                                            }
                                                        } else if (b8 == 11) {
                                                            strA0l9 = abstractC30253EFc.A0l();
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b8);
                                                        }
                                                    }
                                                }
                                            }
                                            break;
                                        case 12:
                                            if (b5 != 4) {
                                                TIF.A00(abstractC30253EFc, b5);
                                                break;
                                            } else {
                                                dValueOf3 = Double.valueOf(abstractC30253EFc.A0d());
                                                break;
                                            }
                                        case 13:
                                            if (b5 != 4) {
                                                TIF.A00(abstractC30253EFc, b5);
                                                break;
                                            } else {
                                                dValueOf4 = Double.valueOf(abstractC30253EFc.A0d());
                                                break;
                                            }
                                        case 14:
                                            if (b5 != 2) {
                                                TIF.A00(abstractC30253EFc, b5);
                                                break;
                                            } else {
                                                boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                                                break;
                                            }
                                        case 15:
                                            if (b5 != 11) {
                                                TIF.A00(abstractC30253EFc, b5);
                                                break;
                                            } else {
                                                strA0l6 = abstractC30253EFc.A0l();
                                                break;
                                            }
                                        default:
                                            TIF.A00(abstractC30253EFc, b5);
                                            break;
                                    }
                                } else {
                                    break;
                                }
                            }
                            abstractC30253EFc.A0p();
                            C59224TkS c59224TkS = new C59224TkS();
                            c59224TkS.confidence = dValueOf2;
                            c59224TkS.f3411id = strA0l;
                            c59224TkS.label = strA0l2;
                            c59224TkS.type = syo;
                            c59224TkS.sub_type = strA0l3;
                            c59224TkS.data = c32389FEr;
                            c59224TkS.icon = strA0l4;
                            c59224TkS.message_id = strA0l5;
                            c59224TkS.thread_key = c59190Tjs;
                            c59224TkS.expiration = c59202Tk5;
                            c59224TkS.view_info_v2 = c59211TkF;
                            c59224TkS.action_confidence = dValueOf3;
                            c59224TkS.item_confidence = dValueOf4;
                            c59224TkS.is_explored = boolA09;
                            c59224TkS.query_type = strA0l6;
                            iA092 = ECK.A09(c59224TkS, arrayListA1F2, iA092);
                        }
                    }
                } else {
                    TIF.A00(abstractC30253EFc, b4);
                }
            }
            AbstractC30253EFc.A0D();
            throw C0RU.createAndThrow();
        }
        TIF.A00(abstractC30253EFc, c58942lE.A00);
        return null;
    }

    @Override // p000X.H08
    public void A09(AbstractC30253EFc abstractC30253EFc, short s) {
        if (s == 1) {
            ((C59180Tji) this.value_).DM3(abstractC30253EFc);
        } else {
            if (s != 2) {
                throw C18O.A0V("Cannot write union with unknown field ", s);
            }
            ((C59181Tjj) this.value_).DM3(abstractC30253EFc);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof SLm) {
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
        throw AbstractC10760Rg.A03("Unknown field id ", i);
    }

    public int hashCode() {
        return H08.A03(this);
    }
}

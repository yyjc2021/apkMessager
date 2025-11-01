package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public abstract class H08 implements InterfaceC36431HSl {
    public int setField_ = 0;
    public Object value_ = null;

    public static int A03(H08 h08) {
        return Arrays.deepHashCode(new Object[]{Integer.valueOf(h08.setField_), h08.value_});
    }

    public static FEn A04(AbstractC30253EFc abstractC30253EFc) {
        FEn fEn = new FEn();
        fEn.A08(abstractC30253EFc);
        return fEn;
    }

    public static C56612SLn A05(AbstractC30253EFc abstractC30253EFc) {
        C56612SLn c56612SLn = new C56612SLn();
        c56612SLn.A08(abstractC30253EFc);
        return c56612SLn;
    }

    public static void A06(AbstractC30253EFc abstractC30253EFc, Iterator it) {
        ((H08) it.next()).DM3(abstractC30253EFc);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Object A07(C58942lE c58942lE, AbstractC30253EFc abstractC30253EFc) {
        H08 c32391FEt;
        C35768H1k c35768H1k;
        if (this instanceof C32388FEq) {
            short s = c58942lE.A03;
            if (s != 1) {
                if (s == 2 && c58942lE.A00 == C32388FEq.A01.A00) {
                    return H4F.A00(abstractC30253EFc);
                }
            } else if (c58942lE.A00 == C32388FEq.A00.A00) {
                return H5C.A00(abstractC30253EFc);
            }
            TIF.A00(abstractC30253EFc, c58942lE.A00);
            return null;
        }
        if (this instanceof C32390FEs) {
            short s2 = c58942lE.A03;
            if (s2 != 1) {
                if (s2 == 2 && c58942lE.A00 == C32390FEs.A01.A00) {
                    return H4F.A00(abstractC30253EFc);
                }
            } else if (c58942lE.A00 == C32390FEs.A00.A00) {
                return H5C.A00(abstractC30253EFc);
            }
            TIF.A00(abstractC30253EFc, c58942lE.A00);
            return null;
        }
        if (this instanceof C32387FEp) {
            short s3 = c58942lE.A03;
            if (s3 == 1) {
                if (c58942lE.A00 == C32387FEp.A00.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C = null;
                    String strA0l = null;
                    while (true) {
                        C58942lE c58942lEA0h = abstractC30253EFc.A0h();
                        byte b = c58942lEA0h.A00;
                        if (b == 0) {
                            break;
                        }
                        short s4 = c58942lEA0h.A03;
                        if (s4 != 1) {
                            if (s4 == 2 && b == 11) {
                                strA0l = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        } else if (b == 10) {
                            lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b);
                        }
                    }
                    abstractC30253EFc.A0p();
                    C35768H1k c35768H1k2 = new C35768H1k();
                    c35768H1k2.reported_timestamp_ms = lA0C;
                    c35768H1k2.token = strA0l;
                    c35768H1k = c35768H1k2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c35768H1k;
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            }
            if (s3 == 2 && c58942lE.A00 == C32387FEp.A01.A00) {
                abstractC30253EFc.A0o();
                Long lA0C2 = null;
                String strA0l2 = null;
                EnumC32560FPk enumC32560FPk = null;
                while (true) {
                    C58942lE c58942lEA0h2 = abstractC30253EFc.A0h();
                    byte b2 = c58942lEA0h2.A00;
                    if (b2 == 0) {
                        break;
                    }
                    short s5 = c58942lEA0h2.A03;
                    if (s5 != 1) {
                        if (s5 != 2) {
                            if (s5 == 3 && b2 == 8) {
                                int iA0f = abstractC30253EFc.A0f();
                                enumC32560FPk = iA0f != 0 ? iA0f != 1 ? iA0f != 2 ? iA0f != 3 ? null : EnumC32560FPk.NON_REVEALABLE : EnumC32560FPk.REVEALABLE : EnumC32560FPk.CLEAR : EnumC32560FPk.UNKNOWN;
                            } else {
                                TIF.A00(abstractC30253EFc, b2);
                            }
                        } else if (b2 == 11) {
                            strA0l2 = abstractC30253EFc.A0l();
                        } else {
                            TIF.A00(abstractC30253EFc, b2);
                        }
                    } else if (b2 == 10) {
                        lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                    } else {
                        TIF.A00(abstractC30253EFc, b2);
                    }
                }
                abstractC30253EFc.A0p();
                H2C h2c = new H2C();
                h2c.reviewed_timestamp_ms = lA0C2;
                h2c.token = strA0l2;
                h2c.visibility = enumC32560FPk;
                c35768H1k = h2c;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c35768H1k;
            }
            TIF.A00(abstractC30253EFc, c58942lE.A00);
            return null;
        }
        if (!(this instanceof FEl)) {
            if (this instanceof C32391FEt) {
                short s6 = c58942lE.A03;
                if (s6 != 1) {
                    if (s6 != 2) {
                        if (s6 != 3) {
                            if (s6 != 4) {
                                if (s6 == 5 && c58942lE.A00 == C32391FEt.A01.A00) {
                                    return AbstractC30253EFc.A09(abstractC30253EFc);
                                }
                            } else if (c58942lE.A00 == C32391FEt.A00.A00) {
                                return abstractC30253EFc.A17();
                            }
                        } else if (c58942lE.A00 == C32391FEt.A02.A00) {
                            return AbstractC30253EFc.A0C(abstractC30253EFc);
                        }
                    } else if (c58942lE.A00 == C32391FEt.A04.A00) {
                        return abstractC30253EFc.A0l();
                    }
                } else if (c58942lE.A00 == C32391FEt.A03.A00) {
                    return C35823H3n.A00(abstractC30253EFc);
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            }
            if (this instanceof C32386FEo) {
                short s7 = c58942lE.A03;
                if (s7 == 1) {
                    if (c58942lE.A00 == C32386FEo.A01.A00) {
                        c32391FEt = new C32391FEt();
                        c32391FEt.A08(abstractC30253EFc);
                        return c32391FEt;
                    }
                    TIF.A00(abstractC30253EFc, c58942lE.A00);
                    return null;
                }
                if (s7 == 2 && c58942lE.A00 == C32386FEo.A00.A00) {
                    c32391FEt = new FEn();
                    c32391FEt.A08(abstractC30253EFc);
                    return c32391FEt;
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            }
            if (this instanceof FEn) {
                short s8 = c58942lE.A03;
                if (s8 != 1) {
                    if (s8 == 2 && c58942lE.A00 == FEn.A01.A00) {
                        return C35823H3n.A00(abstractC30253EFc);
                    }
                } else if (c58942lE.A00 == FEn.A00.A00) {
                    int iA07 = AbstractC30253EFc.A07(abstractC30253EFc);
                    ArrayList arrayListA1F = ECK.A1F(iA07);
                    if (iA07 >= 0) {
                        for (int i = 0; i < iA07; i++) {
                            abstractC30253EFc.A0o();
                            String strA0l3 = null;
                            C32386FEo c32386FEo = null;
                            Boolean boolA09 = null;
                            while (true) {
                                C58942lE c58942lEA0h3 = abstractC30253EFc.A0h();
                                byte b3 = c58942lEA0h3.A00;
                                if (b3 == 0) {
                                    break;
                                }
                                short s9 = c58942lEA0h3.A03;
                                if (s9 != 1) {
                                    if (s9 != 2) {
                                        if (s9 == 3 && b3 == 2) {
                                            boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b3);
                                        }
                                    } else if (b3 == 12) {
                                        c32386FEo = new C32386FEo();
                                        c32386FEo.A08(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b3);
                                    }
                                } else if (b3 == 11) {
                                    strA0l3 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b3);
                                }
                            }
                            abstractC30253EFc.A0p();
                            H25 h25 = new H25();
                            h25.key = strA0l3;
                            h25.f2003op = c32386FEo;
                            h25.dropIfKeyExists = boolA09;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (strA0l3 == null) {
                                throw FEj.A01(h25, "Required field 'key' was not present! Struct: ");
                            }
                            arrayListA1F.add(h25);
                        }
                        return arrayListA1F;
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            }
            boolean z = this instanceof FEk;
            short s10 = c58942lE.A03;
            if (z) {
                if (s10 != 1 || c58942lE.A00 != FEk.A00.A00) {
                    TIF.A00(abstractC30253EFc, c58942lE.A00);
                    return null;
                }
                abstractC30253EFc.A0o();
                FPS fps = null;
                while (true) {
                    C58942lE c58942lEA0h4 = abstractC30253EFc.A0h();
                    byte b4 = c58942lEA0h4.A00;
                    if (b4 == 0) {
                        break;
                    }
                    if (c58942lEA0h4.A03 == 1 && b4 == 8) {
                        int iA0f2 = abstractC30253EFc.A0f();
                        fps = iA0f2 != 0 ? iA0f2 != 1 ? iA0f2 != 2 ? null : FPS.UNDISCOVERED_THIRD_PARTY_PLATFORM : FPS.DISCOVERED_THIRD_PARTY_PLATFORM : FPS.NO_INTEGRATION;
                    } else {
                        TIF.A00(abstractC30253EFc, b4);
                    }
                }
                abstractC30253EFc.A0p();
                H0T h0t = new H0T();
                h0t.platformIntegrationType = fps;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                if (fps != null) {
                    return h0t;
                }
                throw FEj.A01(h0t, "Required field 'platformIntegrationType' was not present! Struct: ");
            }
            if (s10 != 1) {
                if (s10 == 2 && c58942lE.A00 == FEm.A01.A00) {
                    abstractC30253EFc.A0o();
                    FPO fpo = null;
                    ArrayList arrayListA1F2 = null;
                    while (true) {
                        C58942lE c58942lEA0h5 = abstractC30253EFc.A0h();
                        byte b5 = c58942lEA0h5.A00;
                        if (b5 == 0) {
                            abstractC30253EFc.A0p();
                            C35750H0s c35750H0s = new C35750H0s();
                            c35750H0s.type = fpo;
                            c35750H0s.entities = arrayListA1F2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35750H0s;
                        }
                        short s11 = c58942lEA0h5.A03;
                        if (s11 != 1) {
                            if (s11 == 2 && b5 == 15) {
                                int iA072 = AbstractC30253EFc.A07(abstractC30253EFc);
                                arrayListA1F2 = ECK.A1F(iA072);
                                if (iA072 < 0) {
                                    break;
                                }
                                for (int i2 = 0; i2 < iA072; i2++) {
                                    arrayListA1F2.add(C35825H3p.A00(abstractC30253EFc));
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b5);
                            }
                        } else if (b5 == 8) {
                            int iA0f3 = abstractC30253EFc.A0f();
                            fpo = iA0f3 != 0 ? iA0f3 != 1 ? iA0f3 != 2 ? null : FPO.MARKETPLACE_SCAM_CTA : FPO.EVENT_CTA : FPO.UNKNOWN_INTENT_TYPE;
                        } else {
                            TIF.A00(abstractC30253EFc, b5);
                        }
                    }
                }
            } else if (c58942lE.A00 == FEm.A00.A00) {
                return C35825H3p.A00(abstractC30253EFc);
            }
            TIF.A00(abstractC30253EFc, c58942lE.A00);
            return null;
            AbstractC30253EFc.A0D();
            throw C0RU.createAndThrow();
        }
        if (c58942lE.A03 != 1 || c58942lE.A00 != FEl.A00.A00) {
            TIF.A00(abstractC30253EFc, c58942lE.A00);
            return null;
        }
        abstractC30253EFc.A0o();
        C35826H3q c35826H3qA00 = null;
        C35824H3o c35824H3oA00 = null;
        while (true) {
            C58942lE c58942lEA0h6 = abstractC30253EFc.A0h();
            byte b6 = c58942lEA0h6.A00;
            if (b6 == 0) {
                abstractC30253EFc.A0p();
                C35762H1e c35762H1e = new C35762H1e();
                c35762H1e.defaultBackground = c35826H3qA00;
                c35762H1e.backgroundColorInfo = c35824H3oA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c35762H1e;
            }
            short s12 = c58942lEA0h6.A03;
            if (s12 != 1) {
                if (s12 == 2 && b6 == 12) {
                    c35824H3oA00 = C35824H3o.A00(abstractC30253EFc);
                } else {
                    TIF.A00(abstractC30253EFc, b6);
                }
            } else if (b6 == 12) {
                c35826H3qA00 = C35826H3q.A00(abstractC30253EFc);
            } else {
                TIF.A00(abstractC30253EFc, b6);
            }
        }
    }

    public void A08(AbstractC30253EFc abstractC30253EFc) {
        this.setField_ = 0;
        this.value_ = null;
        abstractC30253EFc.A0o();
        C58942lE c58942lEA0h = abstractC30253EFc.A0h();
        if (c58942lEA0h.A00 != 0) {
            Object objA07 = A07(c58942lEA0h, abstractC30253EFc);
            this.value_ = objA07;
            if (objA07 != null) {
                this.setField_ = c58942lEA0h.A03;
            }
            abstractC30253EFc.A0h();
        }
        abstractC30253EFc.A0p();
    }

    public void A09(AbstractC30253EFc abstractC30253EFc, short s) {
        if (this instanceof C32388FEq) {
            if (s != 1) {
                if (s != 2) {
                    throw C18O.A0V("Cannot write union with unknown field ", s);
                }
                ((H4F) this.value_).DM3(abstractC30253EFc);
                return;
            }
            ((H5C) this.value_).DM3(abstractC30253EFc);
        }
        if (!(this instanceof C32390FEs)) {
            if (this instanceof C32387FEp) {
                if (s == 1) {
                    ((C35768H1k) this.value_).DM3(abstractC30253EFc);
                    return;
                } else {
                    if (s != 2) {
                        throw C18O.A0V("Cannot write union with unknown field ", s);
                    }
                    ((H2C) this.value_).DM3(abstractC30253EFc);
                    return;
                }
            }
            if (this instanceof C32392FEu) {
                switch (s) {
                    case 1:
                        ((C35844H4i) this.value_).DM3(abstractC30253EFc);
                        return;
                    case 2:
                        ((C35790H2g) this.value_).DM3(abstractC30253EFc);
                        return;
                    case 3:
                        ((C35845H4j) this.value_).DM3(abstractC30253EFc);
                        return;
                    case 4:
                        ((H4O) this.value_).DM3(abstractC30253EFc);
                        return;
                    case 5:
                        ((H4P) this.value_).DM3(abstractC30253EFc);
                        return;
                    case 6:
                        ((H2X) this.value_).DM3(abstractC30253EFc);
                        return;
                    case 7:
                        ((H2W) this.value_).DM3(abstractC30253EFc);
                        return;
                    default:
                        throw C18O.A0V("Cannot write union with unknown field ", s);
                }
            }
            if (this instanceof FEl) {
                if (s != 1) {
                    throw C18O.A0V("Cannot write union with unknown field ", s);
                }
                ((C35762H1e) this.value_).DM3(abstractC30253EFc);
                return;
            }
            if (this instanceof C32391FEt) {
                if (s != 1) {
                    if (s == 2) {
                        abstractC30253EFc.A12((String) this.value_);
                        return;
                    }
                    if (s == 3) {
                        C18Q.A0T(abstractC30253EFc, (Number) this.value_);
                        return;
                    } else if (s == 4) {
                        abstractC30253EFc.A15((byte[]) this.value_);
                        return;
                    } else {
                        if (s != 5) {
                            throw C18O.A0V("Cannot write union with unknown field ", s);
                        }
                        AbstractC30253EFc.A0H(abstractC30253EFc, (Boolean) this.value_);
                        return;
                    }
                }
            } else {
                if (this instanceof C32386FEo) {
                    if (s != 1 && s != 2) {
                        throw C18O.A0V("Cannot write union with unknown field ", s);
                    }
                    ((H08) this.value_).DM3(abstractC30253EFc);
                    return;
                }
                if (this instanceof FEn) {
                    if (s == 1) {
                        List list = (List) this.value_;
                        AbstractC30253EFc.A0Y(abstractC30253EFc, list, (byte) 12);
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((H25) it.next()).DM3(abstractC30253EFc);
                        }
                        return;
                    }
                    if (s != 2) {
                        throw C18O.A0V("Cannot write union with unknown field ", s);
                    }
                } else {
                    if (!(this instanceof C32394FEw)) {
                        if (this instanceof FEk) {
                            if (s != 1) {
                                throw C18O.A0V("Cannot write union with unknown field ", s);
                            }
                            ((H0T) this.value_).DM3(abstractC30253EFc);
                            return;
                        }
                        if (this instanceof FEm) {
                            if (s == 1) {
                                ((C35825H3p) this.value_).DM3(abstractC30253EFc);
                                return;
                            } else {
                                if (s != 2) {
                                    throw C18O.A0V("Cannot write union with unknown field ", s);
                                }
                                ((C35750H0s) this.value_).DM3(abstractC30253EFc);
                                return;
                            }
                        }
                        switch (s) {
                            case 1:
                                ((C35787H2d) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 2:
                                ((H0H) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 3:
                                ((H0C) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 4:
                                ((H0I) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 5:
                                ((H0K) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 6:
                                ((C35748H0q) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 7:
                                ((C35745H0n) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 8:
                                ((C35799H2p) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 9:
                                ((C35747H0p) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 10:
                                ((H0F) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 11:
                                ((C35738H0g) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 12:
                                ((C35744H0m) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 13:
                                ((C35739H0h) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 14:
                                ((C35778H1u) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 15:
                                ((H0D) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 16:
                                ((H0E) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 17:
                                ((H2M) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 18:
                                ((H2N) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 19:
                                ((C35746H0o) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 20:
                                ((C35775H1r) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 21:
                                ((C35743H0l) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 22:
                                ((C35741H0j) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 23:
                                ((C35798H2o) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 24:
                                ((C35737H0f) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 25:
                                ((H0L) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 26:
                                ((C35740H0i) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 27:
                                ((C35777H1t) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 28:
                                ((H0G) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 29:
                                ((C35776H1s) this.value_).DM3(abstractC30253EFc);
                                return;
                            case 30:
                                ((H0J) this.value_).DM3(abstractC30253EFc);
                                return;
                            default:
                                throw C18O.A0V("Cannot write union with unknown field ", s);
                        }
                    }
                    if (s == 1001) {
                        ((C35808H2y) this.value_).DM3(abstractC30253EFc);
                        return;
                    }
                    if (s == 1002) {
                        ((C35859H4x) this.value_).DM3(abstractC30253EFc);
                        return;
                    }
                    switch (s) {
                        case 1:
                            ((H2P) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 2:
                            break;
                        case 3:
                            ((C35818H3i) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 4:
                            ((C35812H3c) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 5:
                            ((H3A) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 6:
                            ((C35813H3d) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 7:
                            ((H3R) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 8:
                            ((H3W) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 9:
                            ((H3H) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 10:
                            ((H3J) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 11:
                            ((H3C) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 12:
                            ((H3S) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 13:
                            ((H34) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 14:
                            ((C35814H3e) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 15:
                            ((C35817H3h) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 16:
                            ((H3T) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 17:
                            ((H3Z) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 18:
                            ((H3E) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 19:
                            ((H59) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 20:
                            ((H3D) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 21:
                            ((H39) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 22:
                            ((H3Q) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 23:
                            ((C35803H2t) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 24:
                            ((H3G) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 25:
                            ((C35810H3a) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 26:
                            ((C35819H3j) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 27:
                            ((H3O) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 28:
                            ((H32) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 29:
                            ((H31) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 30:
                            ((H33) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 31:
                            ((C35804H2u) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 32:
                            ((H30) this.value_).DM3(abstractC30253EFc);
                            return;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                            ((C35809H2z) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 34:
                            ((H3F) this.value_).DM3(abstractC30253EFc);
                            return;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                            ((C35849H4n) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 36:
                            ((C35850H4o) this.value_).DM3(abstractC30253EFc);
                            return;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                            ((H50) this.value_).DM3(abstractC30253EFc);
                            return;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                            ((C35857H4v) this.value_).DM3(abstractC30253EFc);
                            return;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                            ((C35851H4p) this.value_).DM3(abstractC30253EFc);
                            return;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                            ((H5K) this.value_).DM3(abstractC30253EFc);
                            return;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                            ((H52) this.value_).DM3(abstractC30253EFc);
                            return;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                            ((C35801H2r) this.value_).DM3(abstractC30253EFc);
                            return;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                            ((H3P) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 44:
                            ((C35811H3b) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 45:
                            ((C35861H4z) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 46:
                            ((H3N) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 47:
                            ((H57) this.value_).DM3(abstractC30253EFc);
                            return;
                        case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                            ((H54) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 49:
                            ((H3I) this.value_).DM3(abstractC30253EFc);
                            return;
                        case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                            ((H35) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 51:
                            ((H5J) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 52:
                            ((C35802H2s) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 53:
                            ((H38) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 54:
                            ((H37) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 55:
                            ((H58) this.value_).DM3(abstractC30253EFc);
                            return;
                        case C0251MC.android_payment.__CONFIG__ /* 56 */:
                            ((H55) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 57:
                            ((H51) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 58:
                            ((H5L) this.value_).DM3(abstractC30253EFc);
                            return;
                        case 59:
                            ((H3V) this.value_).DM3(abstractC30253EFc);
                            return;
                        default:
                            throw C18O.A0V("Cannot write union with unknown field ", s);
                    }
                }
            }
            ((C35823H3n) this.value_).DM3(abstractC30253EFc);
            return;
        }
        if (s != 1) {
            if (s != 2) {
                throw C18O.A0V("Cannot write union with unknown field ", s);
            }
            ((H4F) this.value_).DM3(abstractC30253EFc);
            return;
        }
        ((H5C) this.value_).DM3(abstractC30253EFc);
    }

    public boolean A0A(H08 h08) {
        if (h08 != null && getClass() == h08.getClass()) {
            if (h08 != this) {
                if (this.setField_ == h08.setField_) {
                    Object obj = this.value_;
                    Object obj2 = h08.value_;
                    if (obj != null) {
                        if (obj2 != null) {
                            return GTE.A0C(obj, obj2);
                        }
                    } else if (obj2 == null) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        String strDFG;
        Object[] objArr;
        String str;
        Object obj = this.value_;
        if (obj == null) {
            objArr = new Object[]{AnonymousClass001.A0X(this)};
            str = "<%s uninitialized>";
        } else {
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                int length = bArr.length;
                int iMin = Math.min(length, 128);
                for (int i2 = 0; i2 < iMin; i2++) {
                    if (i2 != 0) {
                        sbA0k.append(" ");
                    }
                    String hexString = Integer.toHexString(bArr[i2]);
                    if (hexString.length() <= 1) {
                        hexString = AbstractC10760Rg.A0Z(ConstantsKt.CAMERA_ID_FRONT, hexString);
                    }
                    sbA0k.append(hexString);
                }
                if (length > 128) {
                    sbA0k.append(" ...");
                }
                strDFG = sbA0k.toString();
            } else {
                strDFG = ECK.A1b(InterfaceC36431HSl.class, obj) ? ((InterfaceC36431HSl) obj).DFG(i, z) : obj.toString();
            }
            objArr = new Object[]{AnonymousClass001.A0X(this), getFieldDesc(this.setField_).A01, strDFG};
            str = "<%s %s:%s>";
        }
        return String.format(str, objArr);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (this.setField_ == 0 || this.value_ == null) {
            FEj fEj = new FEj("Cannot write a TUnion with no set value!");
            fEj.type_ = 0;
            throw fEj;
        }
        abstractC30253EFc.A0r();
        abstractC30253EFc.A0y(getFieldDesc(this.setField_));
        A09(abstractC30253EFc, (short) this.setField_);
        abstractC30253EFc.A0q();
        abstractC30253EFc.A0s();
    }

    public abstract C58942lE getFieldDesc(int i);

    public String toString() {
        return DFG(1, true);
    }
}

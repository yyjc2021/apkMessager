package p000X;

import java.util.ArrayList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.SLp, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56614SLp extends H08 {
    public static final C58942lE A01 = ECF.A0z("additionalContacts", (byte) 12, 1);
    public static final C58942lE A03 = ECK.A0v("pollingModeAmendment", (byte) 12);
    public static final C58942lE A04 = ECK.A0w("presenceReportingAmendment", (byte) 12);
    public static final C58942lE A02 = ECH.A0X("contextualPresenceReportingAmendment", (byte) 12);
    public static final Map A00 = AnonymousClass001.A0w();

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.H08
    public Object A07(C58942lE c58942lE, AbstractC30253EFc abstractC30253EFc) {
        C59185Tjn c59185Tjn;
        short s = c58942lE.A03;
        if (s == 1) {
            if (c58942lE.A00 == A01.A00) {
                abstractC30253EFc.A0o();
                ArrayList arrayListA1F = null;
                while (true) {
                    C58942lE c58942lEA0h = abstractC30253EFc.A0h();
                    byte b = c58942lEA0h.A00;
                    if (b == 0) {
                        abstractC30253EFc.A0p();
                        C59185Tjn c59185Tjn2 = new C59185Tjn();
                        c59185Tjn2.additionalContacts = arrayListA1F;
                        c59185Tjn = c59185Tjn2;
                        break;
                    }
                    if (c58942lEA0h.A03 == 1 && b == 15) {
                        int iA07 = AbstractC30253EFc.A07(abstractC30253EFc);
                        arrayListA1F = ECK.A1F(iA07);
                        if (iA07 < 0) {
                            AbstractC30253EFc.A0D();
                            throw C0RU.createAndThrow();
                        }
                        for (int i = 0; i < iA07; i++) {
                            AbstractC30253EFc.A0K(abstractC30253EFc, arrayListA1F);
                        }
                    } else {
                        TIF.A00(abstractC30253EFc, b);
                    }
                }
            }
            TIF.A00(abstractC30253EFc, c58942lE.A00);
            return null;
        }
        if (s == 2) {
            if (c58942lE.A00 == A03.A00) {
                abstractC30253EFc.A0o();
                SYG syg = null;
                while (true) {
                    C58942lE c58942lEA0h2 = abstractC30253EFc.A0h();
                    byte b2 = c58942lEA0h2.A00;
                    if (b2 == 0) {
                        break;
                    }
                    if (c58942lEA0h2.A03 == 1 && b2 == 8) {
                        int iA0f = abstractC30253EFc.A0f();
                        syg = iA0f != 1 ? iA0f != 2 ? iA0f != 3 ? iA0f != 4 ? null : SYG.EnableRealtimeUpdatesOnly : SYG.Disabled : SYG.AdditionalContactsPolling : SYG.BuddyListPolling;
                    } else {
                        TIF.A00(abstractC30253EFc, b2);
                    }
                }
                abstractC30253EFc.A0p();
                C59187Tjp c59187Tjp = new C59187Tjp();
                c59187Tjp.newPollingMode = syg;
                c59185Tjn = c59187Tjp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c59185Tjn;
            }
            TIF.A00(abstractC30253EFc, c58942lE.A00);
            return null;
        }
        if (s != 3) {
            if (s == 4 && c58942lE.A00 == A02.A00) {
                abstractC30253EFc.A0o();
                C59183Tjl c59183Tjl = null;
                while (true) {
                    C58942lE c58942lEA0h3 = abstractC30253EFc.A0h();
                    byte b3 = c58942lEA0h3.A00;
                    if (b3 == 0) {
                        break;
                    }
                    if (c58942lEA0h3.A03 == 1 && b3 == 12) {
                        abstractC30253EFc.A0o();
                        C56613SLo c56613SLo = null;
                        while (true) {
                            C58942lE c58942lEA0h4 = abstractC30253EFc.A0h();
                            byte b4 = c58942lEA0h4.A00;
                            if (b4 == 0) {
                                break;
                            }
                            if (c58942lEA0h4.A03 == 1 && b4 == 12) {
                                c56613SLo = new C56613SLo();
                                c56613SLo.A08(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b4);
                            }
                        }
                        abstractC30253EFc.A0p();
                        c59183Tjl = new C59183Tjl();
                        c59183Tjl.contextMutationArgument = c56613SLo;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    } else {
                        TIF.A00(abstractC30253EFc, b3);
                    }
                }
                abstractC30253EFc.A0p();
                C59186Tjo c59186Tjo = new C59186Tjo();
                c59186Tjo.contextualPresenceReportingPayload = c59183Tjl;
                c59185Tjn = c59186Tjo;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c59185Tjn;
            }
            TIF.A00(abstractC30253EFc, c58942lE.A00);
            return null;
        }
        if (c58942lE.A00 == A04.A00) {
            abstractC30253EFc.A0o();
            C59230TkY c59230TkY = null;
            while (true) {
                C58942lE c58942lEA0h5 = abstractC30253EFc.A0h();
                byte b5 = c58942lEA0h5.A00;
                if (b5 == 0) {
                    break;
                }
                if (c58942lEA0h5.A03 == 1 && b5 == 12) {
                    abstractC30253EFc.A0o();
                    Boolean boolA09 = null;
                    EnumC110355Fb enumC110355Fb = null;
                    Long lA0C = null;
                    String strA0l = null;
                    while (true) {
                        C58942lE c58942lEA0h6 = abstractC30253EFc.A0h();
                        byte b6 = c58942lEA0h6.A00;
                        if (b6 == 0) {
                            break;
                        }
                        short s2 = c58942lEA0h6.A03;
                        if (s2 != 1) {
                            if (s2 != 2) {
                                if (s2 != 3) {
                                    if (s2 == 4 && b6 == 11) {
                                        strA0l = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b6);
                                    }
                                } else if (b6 == 10) {
                                    lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b6);
                                }
                            } else if (b6 == 8) {
                                int iA0f2 = abstractC30253EFc.A0f();
                                enumC110355Fb = iA0f2 != 1 ? iA0f2 != 2 ? iA0f2 != 3 ? null : EnumC110355Fb.OFFLINE : EnumC110355Fb.IDLE : EnumC110355Fb.ACTIVE;
                            } else {
                                TIF.A00(abstractC30253EFc, b6);
                            }
                        } else if (b6 == 2) {
                            boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b6);
                        }
                    }
                    abstractC30253EFc.A0p();
                    c59230TkY = new C59230TkY();
                    c59230TkY.foregrounded = boolA09;
                    c59230TkY.availability = enumC110355Fb;
                    c59230TkY.capabilities = lA0C;
                    c59230TkY.mutationId = strA0l;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    TIF.A00(abstractC30253EFc, b5);
                }
            }
            abstractC30253EFc.A0p();
            C59228TkW c59228TkW = new C59228TkW();
            c59228TkW.reportingArguments = c59230TkY;
            c59185Tjn = c59228TkW;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c59185Tjn;
        }
        TIF.A00(abstractC30253EFc, c58942lE.A00);
        return null;
    }

    @Override // p000X.H08
    public void A09(AbstractC30253EFc abstractC30253EFc, short s) {
        if (s == 1) {
            ((C59185Tjn) this.value_).DM3(abstractC30253EFc);
            return;
        }
        if (s == 2) {
            ((C59187Tjp) this.value_).DM3(abstractC30253EFc);
        } else if (s == 3) {
            ((C59228TkW) this.value_).DM3(abstractC30253EFc);
        } else {
            if (s != 4) {
                throw C18O.A0V("Cannot write union with unknown field ", s);
            }
            ((C59186Tjo) this.value_).DM3(abstractC30253EFc);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof C56614SLp) {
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
            return A03;
        }
        if (i == 3) {
            return A04;
        }
        if (i == 4) {
            return A02;
        }
        throw AbstractC10760Rg.A03("Unknown field id ", i);
    }

    public int hashCode() {
        return H08.A03(this);
    }
}

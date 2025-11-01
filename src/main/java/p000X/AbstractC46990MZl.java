package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.logging.PaymentsLoggingSessionData;
import com.facebook.payments.model.PaymentItemType;
import com.google.common.collect.ImmutableList;

/* renamed from: X.MZl */
/* loaded from: classes9.dex */
public abstract class AbstractC46990MZl {
    public OU8 A01(InterfaceC50579Oau interfaceC50579Oau, InterfaceC50567OZc interfaceC50567OZc) {
        FbUserSession fbUserSessionA01;
        int i;
        if (this instanceof C46337Lwx) {
            fbUserSessionA01 = C1BN.A06(C18Q.A09());
            i = 2;
        } else if (this instanceof C46330Lwq) {
            fbUserSessionA01 = C1BN.A01();
            i = 1;
        } else {
            if (this instanceof C46327Lwn) {
                return ((AbstractC46990MZl) ((C46327Lwn) this).A02.get()).A01(interfaceC50579Oau, interfaceC50567OZc);
            }
            if (this instanceof C46336Lww) {
                return new C49683Nts(interfaceC50579Oau, interfaceC50567OZc, (C46336Lww) this);
            }
            if (!(this instanceof C46328Lwo)) {
                return null;
            }
            fbUserSessionA01 = C1BN.A01();
            i = 0;
        }
        return new C49684Ntt(i, fbUserSessionA01, interfaceC50579Oau, interfaceC50567OZc, this);
    }

    public InterfaceC50423ORz A02(InterfaceC50567OZc interfaceC50567OZc) {
        int i;
        if (this instanceof C46327Lwn) {
            return ((AbstractC46990MZl) ((C46327Lwn) this).A02.get()).A02(interfaceC50567OZc);
        }
        if (this instanceof C46329Lwp) {
            i = 3;
        } else if (this instanceof C46328Lwo) {
            i = 2;
        } else if (this instanceof C46332Lws) {
            i = 1;
        } else {
            if (!(this instanceof C46334Lwu)) {
                return null;
            }
            i = 0;
        }
        return new C49685Ntu(interfaceC50567OZc, this, i);
    }

    public MWY A03(FbUserSession fbUserSession, OYj oYj, InterfaceC50567OZc interfaceC50567OZc, MIE mie) {
        int i;
        int i2;
        int i3;
        if (this instanceof C46333Lwt) {
            i3 = 9;
        } else if (this instanceof C46331Lwr) {
            i3 = 8;
        } else if (this instanceof C46337Lwx) {
            AbstractC47312Mfz abstractC47312Mfz = AbstractC47312Mfz.$redex_init_class;
            int iOrdinal = mie.ordinal();
            if (iOrdinal == 0 || iOrdinal == 2) {
                i2 = 4;
                return new C46325Lwl(interfaceC50567OZc, interfaceC50567OZc, this, i2);
            }
            if (iOrdinal != 4 && iOrdinal != 6) {
                throw AnonymousClass002.A05(mie, "Unexpected PinPage ", AnonymousClass001.A0k());
            }
            i3 = 7;
        } else {
            if (this instanceof C46330Lwq) {
                return ((C46330Lwq) this).A04.A03(fbUserSession, oYj, interfaceC50567OZc, mie);
            }
            if (this instanceof C46327Lwn) {
                return ((AbstractC46990MZl) ((C46327Lwn) this).A02.get()).A03(fbUserSession, oYj, interfaceC50567OZc, mie);
            }
            if (this instanceof C46335Lwv) {
                AbstractC47311Mfy abstractC47311Mfy = AbstractC47311Mfy.$redex_init_class;
                int iOrdinal2 = mie.ordinal();
                if (iOrdinal2 == 3 || iOrdinal2 == 1) {
                    i2 = 3;
                    return new C46325Lwl(interfaceC50567OZc, interfaceC50567OZc, this, i2);
                }
                if (iOrdinal2 != 7 && iOrdinal2 != 5) {
                    throw AnonymousClass002.A05(mie, "Unexpected PinPage ", AnonymousClass001.A0k());
                }
                i3 = 6;
            } else if (this instanceof C46336Lww) {
                AbstractC47310Mfx abstractC47310Mfx = AbstractC47310Mfx.$redex_init_class;
                int iOrdinal3 = mie.ordinal();
                if (iOrdinal3 == 0 || iOrdinal3 == 2) {
                    i2 = 2;
                    return new C46325Lwl(interfaceC50567OZc, interfaceC50567OZc, this, i2);
                }
                if (iOrdinal3 != 4 && iOrdinal3 != 6) {
                    throw AnonymousClass002.A05(mie, "Unexpected PinPage ", AnonymousClass001.A0k());
                }
                i3 = 5;
            } else if (this instanceof C46329Lwp) {
                i3 = 4;
            } else {
                if (!(this instanceof C46332Lws)) {
                    if (this instanceof C46338Lwy) {
                        AbstractC47309Mfw abstractC47309Mfw = AbstractC47309Mfw.$redex_init_class;
                        int iOrdinal4 = mie.ordinal();
                        if (iOrdinal4 == 0 || iOrdinal4 == 1) {
                            i2 = 1;
                        } else {
                            if (iOrdinal4 != 4 && iOrdinal4 != 5) {
                                throw AnonymousClass002.A05(mie, "Unexpected PinPage ", AnonymousClass001.A0k());
                            }
                            i3 = 2;
                        }
                    } else {
                        if (!(this instanceof C46334Lwu)) {
                            return null;
                        }
                        AbstractC47308Mfv abstractC47308Mfv = AbstractC47308Mfv.$redex_init_class;
                        switch (mie.ordinal()) {
                            case 8:
                            case 9:
                                i = 0;
                                return new C46326Lwm(interfaceC50567OZc, fbUserSession, oYj, interfaceC50567OZc, this, i);
                            case 10:
                            case 11:
                                i2 = 0;
                                break;
                            case 12:
                            case 13:
                                i = 1;
                                return new C46326Lwm(interfaceC50567OZc, fbUserSession, oYj, interfaceC50567OZc, this, i);
                            default:
                                throw AnonymousClass002.A05(mie, "Unexpected page: ", AnonymousClass001.A0k());
                        }
                    }
                    return new C46325Lwl(interfaceC50567OZc, interfaceC50567OZc, this, i2);
                }
                i3 = 3;
            }
        }
        return new C46326Lwm(interfaceC50567OZc, interfaceC50567OZc, fbUserSession, oYj, this, i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ImmutableList A04() {
        MIE mie;
        MIE mie2;
        MIE mie3;
        MIE mie4;
        MIE mie5;
        if (this instanceof C46333Lwt) {
            return ImmutableList.m412of((Object) MIE.A0P, (Object) MIE.A0J);
        }
        if (this instanceof C46331Lwr) {
            return ImmutableList.m411of((Object) MIE.A0P);
        }
        if (!(this instanceof C46337Lwx)) {
            if (this instanceof C46330Lwq) {
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.add((Object) MIE.A0M);
                return C1C4.A02(builder, ((C46330Lwq) this).A04.A04());
            }
            if (this instanceof C46327Lwn) {
                return ((AbstractC46990MZl) ((C46327Lwn) this).A02.get()).A04();
            }
            if (this instanceof C46335Lwv) {
                if (NOr.A02()) {
                    mie4 = MIE.A0C;
                    mie5 = MIE.A09;
                } else {
                    mie4 = MIE.A0A;
                    mie5 = MIE.A07;
                }
            } else if (this instanceof C46336Lww) {
                if (NOr.A02()) {
                    mie = MIE.A0H;
                    mie2 = MIE.A0K;
                    mie3 = MIE.A0L;
                }
                mie = MIE.A0M;
                mie2 = MIE.A0B;
                mie3 = MIE.A08;
            } else {
                if (this instanceof C46329Lwp) {
                    return ImmutableList.m411of((Object) MIE.A0G);
                }
                if (this instanceof C46328Lwo) {
                    return ImmutableList.m411of((Object) (NOr.A02() ? MIE.A0F : MIE.A0E));
                }
                if (this instanceof C46332Lws) {
                    return ImmutableList.m412of((Object) MIE.A0D, (Object) MIE.A0J);
                }
                boolean z = this instanceof C46338Lwy;
                boolean zA02 = NOr.A02();
                if (z) {
                    if (!zA02) {
                        mie4 = MIE.A0B;
                        mie5 = MIE.A08;
                    }
                } else if (zA02) {
                    mie = MIE.A06;
                    mie2 = MIE.A04;
                    mie3 = MIE.A02;
                } else {
                    mie = MIE.A05;
                    mie2 = MIE.A03;
                    mie3 = MIE.A01;
                }
            }
            return ImmutableList.m412of((Object) mie4, (Object) mie5);
        }
        if (NOr.A02()) {
            mie = MIE.A0N;
            mie2 = MIE.A0K;
            mie3 = MIE.A0L;
        }
        mie = MIE.A0M;
        mie2 = MIE.A0B;
        mie3 = MIE.A08;
        return ImmutableList.m413of((Object) mie, (Object) mie2, (Object) mie3);
    }

    public void A05() {
        C5LB c5lbA0b;
        String str;
        NG5 ng5;
        if (this instanceof C46333Lwt) {
            c5lbA0b = ((C46333Lwt) this).A05;
            str = "VERIFY_PIN_API_REQUEST";
        } else {
            if (this instanceof C46331Lwr) {
                ((C46331Lwr) this).A04.A02();
                return;
            }
            if (!(this instanceof C46337Lwx)) {
                if (this instanceof C46330Lwq) {
                    ng5 = ((C46330Lwq) this).A03;
                } else if (this instanceof C46327Lwn) {
                    C46327Lwn c46327Lwn = (C46327Lwn) this;
                    ((AbstractC46990MZl) c46327Lwn.A02.get()).A05();
                    c5lbA0b = AbstractC36439HSu.A0b(c46327Lwn.A03);
                    str = "DISABLE_PIN_API_REQUEST";
                } else {
                    if (this instanceof C46335Lwv) {
                        C46335Lwv c46335Lwv = (C46335Lwv) this;
                        if (AbstractC85763z2.A02(c46335Lwv.A02)) {
                            c46335Lwv.A02.cancel(true);
                            return;
                        }
                        return;
                    }
                    if (this instanceof C46336Lww) {
                        C0M4 c0m4 = ((C46336Lww) this).A07;
                        AbstractC36439HSu.A0b(c0m4).A06("CHANGE_PIN_STATUS_REQUEST");
                        AbstractC36439HSu.A0b(c0m4).A06("UPDATE_PIN_WITH_PASSWORD_API_REQUEST");
                        c5lbA0b = AbstractC36439HSu.A0b(c0m4);
                        str = "VERIFY_PASSWORD_API_REQUEST";
                    } else if (this instanceof C46329Lwp) {
                        c5lbA0b = ((C46329Lwp) this).A04;
                        str = "DISABLE_PIN_API_REQUEST";
                    } else if (this instanceof C46328Lwo) {
                        ng5 = ((C46328Lwo) this).A03;
                    } else if (this instanceof C46332Lws) {
                        c5lbA0b = ((C46332Lws) this).A05;
                        str = "DISABLE_PIN_API_REQUEST";
                    } else if (this instanceof C46338Lwy) {
                        c5lbA0b = ((C46338Lwy) this).A07;
                        str = "ENABLE_PIN_API_REQUEST";
                    } else {
                        C46334Lwu c46334Lwu = (C46334Lwu) this;
                        c46334Lwu.A05.A01();
                        c5lbA0b = c46334Lwu.A08;
                        c5lbA0b.A06("VERIFY_PIN_API_REQUEST_BEFORE_CHANGE_PIN");
                        str = "UPDATE_PIN_API_REQUEST";
                    }
                }
                ng5.A01();
                return;
            }
            C0M4 c0m42 = ((C46337Lwx) this).A07;
            AbstractC36439HSu.A0b(c0m42).A06("CHANGE_PIN_STATUS_REQUEST");
            AbstractC36439HSu.A0b(c0m42).A06("UPDATE_PIN_WITH_PASSWORD_API_REQUEST");
            c5lbA0b = AbstractC36439HSu.A0b(c0m42);
            str = "VERIFY_PASSWORD_API_REQUEST";
        }
        c5lbA0b.A06(str);
    }

    public void A06(PaymentsLoggingSessionData paymentsLoggingSessionData, PaymentItemType paymentItemType) {
        if (this instanceof C46333Lwt) {
            C46333Lwt c46333Lwt = (C46333Lwt) this;
            c46333Lwt.A00 = paymentsLoggingSessionData;
            c46333Lwt.A01 = paymentItemType;
            return;
        }
        if (this instanceof C46331Lwr) {
            C46331Lwr c46331Lwr = (C46331Lwr) this;
            c46331Lwr.A00 = paymentsLoggingSessionData;
            c46331Lwr.A01 = paymentItemType;
            return;
        }
        if (this instanceof C46337Lwx) {
            C46337Lwx c46337Lwx = (C46337Lwx) this;
            c46337Lwx.A01 = paymentsLoggingSessionData;
            c46337Lwx.A02 = paymentItemType;
            return;
        }
        if (this instanceof C46330Lwq) {
            C46330Lwq c46330Lwq = (C46330Lwq) this;
            c46330Lwq.A04.A06(paymentsLoggingSessionData, paymentItemType);
            c46330Lwq.A00 = paymentsLoggingSessionData;
            c46330Lwq.A01 = paymentItemType;
            return;
        }
        if (this instanceof C46327Lwn) {
            ((AbstractC46990MZl) ((C46327Lwn) this).A02.get()).A06(paymentsLoggingSessionData, paymentItemType);
            return;
        }
        if (this instanceof C46335Lwv) {
            C46335Lwv c46335Lwv = (C46335Lwv) this;
            c46335Lwv.A00 = paymentsLoggingSessionData;
            c46335Lwv.A01 = paymentItemType;
            return;
        }
        if (this instanceof C46336Lww) {
            C46336Lww c46336Lww = (C46336Lww) this;
            c46336Lww.A00 = paymentsLoggingSessionData;
            c46336Lww.A01 = paymentItemType;
            return;
        }
        if (this instanceof C46329Lwp) {
            C46329Lwp c46329Lwp = (C46329Lwp) this;
            c46329Lwp.A00 = paymentsLoggingSessionData;
            c46329Lwp.A01 = paymentItemType;
            return;
        }
        if (this instanceof C46328Lwo) {
            C46328Lwo c46328Lwo = (C46328Lwo) this;
            c46328Lwo.A00 = paymentsLoggingSessionData;
            c46328Lwo.A01 = paymentItemType;
        } else if (this instanceof C46332Lws) {
            C46332Lws c46332Lws = (C46332Lws) this;
            c46332Lws.A00 = paymentsLoggingSessionData;
            c46332Lws.A01 = paymentItemType;
        } else if (this instanceof C46338Lwy) {
            C46338Lwy c46338Lwy = (C46338Lwy) this;
            c46338Lwy.A01 = paymentsLoggingSessionData;
            c46338Lwy.A02 = paymentItemType;
        } else {
            C46334Lwu c46334Lwu = (C46334Lwu) this;
            c46334Lwu.A00 = paymentsLoggingSessionData;
            c46334Lwu.A01 = paymentItemType;
        }
    }
}

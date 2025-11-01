package p000X;

import java.util.ArrayList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.FEr */
/* loaded from: classes7.dex */
public final class C32389FEr extends H08 {
    public static final C58942lE A0K = ECF.A0z("reminder", (byte) 12, 1);
    public static final C58942lE A0M = ECK.A0v("safe_location", (byte) 12);
    public static final C58942lE A07 = ECK.A0w("event", (byte) 12);
    public static final C58942lE A0N = ECH.A0X("schedule_call", (byte) 12);
    public static final C58942lE A0R = ECH.A0Y("sticker", (byte) 12);
    public static final C58942lE A04 = ECH.A0Z("camera", (byte) 12);
    public static final C58942lE A0J = ECH.A0a("poll", (byte) 12);
    public static final C58942lE A0I = ECK.A0x("payment", (byte) 12);
    public static final C58942lE A0T = ECH.A0b("transportation", (byte) 12);
    public static final C58942lE A09 = ECF.A0z("food", (byte) 12, 10);
    public static final C58942lE A05 = ECF.A0z("chat_extension", (byte) 12, 11);
    public static final C58942lE A0H = new C58942lE("page_profile", (byte) 12, 12);
    public static final C58942lE A0C = ECH.A0c("local_pages_picker", (byte) 12);
    public static final C58942lE A0S = ECK.A0y("text", (byte) 12);
    public static final C58942lE A0B = ECF.A0z("gif", (byte) 12, 15);
    public static final C58942lE A0A = ECK.A0z("games", (byte) 12);
    public static final C58942lE A03 = ECK.A10("calendar", (byte) 12);
    public static final C58942lE A06 = ECF.A0z("check_marketplace", (byte) 12, 18);
    public static final C58942lE A0P = ECF.A0z("services_appointment", (byte) 12, 19);
    public static final C58942lE A01 = ECF.A0z("address", (byte) 12, 20);
    public static final C58942lE A0G = ECF.A0z("page_create_appointment", (byte) 12, 21);
    public static final C58942lE A0F = ECF.A0z("one_click_create_appointment", (byte) 12, 22);
    public static final C58942lE A08 = ECF.A0z("feedback", (byte) 12, 23);
    public static final C58942lE A02 = ECF.A0z("add_to_group_chat", (byte) 12, 24);
    public static final C58942lE A0U = ECF.A0z("work_integration_data", (byte) 12, 25);
    public static final C58942lE A0D = ECF.A0z("marketplace_mark_as_x_data", (byte) 12, 26);
    public static final C58942lE A0Q = ECF.A0z("share_contact_info_data", (byte) 12, 27);
    public static final C58942lE A0L = ECF.A0z("request_appointment", (byte) 12, 28);
    public static final C58942lE A0E = ECF.A0z("marketplace_save_to_faq", (byte) 12, 29);
    public static final C58942lE A0O = ECF.A0z("schedule_phone_call", (byte) 12, 30);
    public static final Map A00 = AnonymousClass001.A0w();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.H08
    public Object A07(C58942lE c58942lE, AbstractC30253EFc abstractC30253EFc) {
        C35787H2d c35787H2d;
        switch (c58942lE.A03) {
            case 1:
                if (c58942lE.A00 == A0K.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C = null;
                    Long lA0C2 = null;
                    String strA0l = null;
                    String strA0l2 = null;
                    String strA0l3 = null;
                    while (true) {
                        C58942lE c58942lEA0h = abstractC30253EFc.A0h();
                        byte b = c58942lEA0h.A00;
                        if (b == 0) {
                            abstractC30253EFc.A0p();
                            C35787H2d c35787H2d2 = new C35787H2d();
                            c35787H2d2.timestamp = lA0C2;
                            c35787H2d2.topic = strA0l;
                            c35787H2d2.message_sender_id = strA0l2;
                            c35787H2d2.message_text = strA0l3;
                            c35787H2d2.message_timestamp = lA0C;
                            c35787H2d = c35787H2d2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        short s = c58942lEA0h.A03;
                        if (s != 1) {
                            if (s != 2) {
                                if (s != 3) {
                                    if (s != 4) {
                                        if (s == 5 && b == 10) {
                                            lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                                        } else {
                                            TIF.A00(abstractC30253EFc, b);
                                        }
                                    } else if (b == 11) {
                                        strA0l3 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b);
                                    }
                                } else if (b == 11) {
                                    strA0l2 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b);
                                }
                            } else if (b == 11) {
                                strA0l = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b);
                            }
                        } else if (b == 10) {
                            lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 2:
                if (c58942lE.A00 == A0M.A00) {
                    abstractC30253EFc.A0o();
                    String strA0l4 = null;
                    while (true) {
                        C58942lE c58942lEA0h2 = abstractC30253EFc.A0h();
                        byte b2 = c58942lEA0h2.A00;
                        if (b2 == 0) {
                            abstractC30253EFc.A0p();
                            H0H h0h = new H0H();
                            h0h.query = strA0l4;
                            c35787H2d = h0h;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        if (c58942lEA0h2.A03 == 1 && b2 == 11) {
                            strA0l4 = abstractC30253EFc.A0l();
                        } else {
                            TIF.A00(abstractC30253EFc, b2);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 3:
                if (c58942lE.A00 == A07.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C3 = null;
                    while (true) {
                        C58942lE c58942lEA0h3 = abstractC30253EFc.A0h();
                        byte b3 = c58942lEA0h3.A00;
                        if (b3 == 0) {
                            abstractC30253EFc.A0p();
                            H0C h0c = new H0C();
                            h0c.timestamp = lA0C3;
                            c35787H2d = h0c;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        if (c58942lEA0h3.A03 == 1 && b3 == 10) {
                            lA0C3 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b3);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 4:
                if (c58942lE.A00 == A0N.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C4 = null;
                    while (true) {
                        C58942lE c58942lEA0h4 = abstractC30253EFc.A0h();
                        byte b4 = c58942lEA0h4.A00;
                        if (b4 == 0) {
                            abstractC30253EFc.A0p();
                            H0I h0i = new H0I();
                            h0i.timestamp = lA0C4;
                            c35787H2d = h0i;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        if (c58942lEA0h4.A03 == 1 && b4 == 10) {
                            lA0C4 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b4);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 5:
                if (c58942lE.A00 == A0R.A00) {
                    abstractC30253EFc.A0o();
                    String strA0l5 = null;
                    while (true) {
                        C58942lE c58942lEA0h5 = abstractC30253EFc.A0h();
                        byte b5 = c58942lEA0h5.A00;
                        if (b5 == 0) {
                            abstractC30253EFc.A0p();
                            H0K h0k = new H0K();
                            h0k.sticker_id = strA0l5;
                            c35787H2d = h0k;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        if (c58942lEA0h5.A03 == 1 && b5 == 11) {
                            strA0l5 = abstractC30253EFc.A0l();
                        } else {
                            TIF.A00(abstractC30253EFc, b5);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 6:
                if (c58942lE.A00 == A04.A00) {
                    abstractC30253EFc.A0o();
                    String strA0l6 = null;
                    String strA0l7 = null;
                    while (true) {
                        C58942lE c58942lEA0h6 = abstractC30253EFc.A0h();
                        byte b6 = c58942lEA0h6.A00;
                        if (b6 == 0) {
                            abstractC30253EFc.A0p();
                            C35748H0q c35748H0q = new C35748H0q();
                            c35748H0q.query = strA0l6;
                            c35748H0q.target_user_id = strA0l7;
                            c35787H2d = c35748H0q;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        short s2 = c58942lEA0h6.A03;
                        if (s2 != 1) {
                            if (s2 == 2 && b6 == 11) {
                                strA0l7 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b6);
                            }
                        } else if (b6 == 11) {
                            strA0l6 = abstractC30253EFc.A0l();
                        } else {
                            TIF.A00(abstractC30253EFc, b6);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 7:
                if (c58942lE.A00 == A0J.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F = null;
                    String strA0l8 = null;
                    while (true) {
                        C58942lE c58942lEA0h7 = abstractC30253EFc.A0h();
                        byte b7 = c58942lEA0h7.A00;
                        if (b7 == 0) {
                            abstractC30253EFc.A0p();
                            C35745H0n c35745H0n = new C35745H0n();
                            c35745H0n.options = arrayListA1F;
                            c35745H0n.topic = strA0l8;
                            c35787H2d = c35745H0n;
                            break;
                        } else {
                            short s3 = c58942lEA0h7.A03;
                            if (s3 != 1) {
                                if (s3 == 2 && b7 == 11) {
                                    strA0l8 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b7);
                                }
                            } else if (b7 == 15) {
                                int iA07 = AbstractC30253EFc.A07(abstractC30253EFc);
                                arrayListA1F = ECK.A1F(iA07);
                                if (iA07 >= 0) {
                                    for (int i = 0; i < iA07; i++) {
                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F);
                                    }
                                }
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
                if (c58942lE.A00 == A0I.A00) {
                    abstractC30253EFc.A0o();
                    Boolean boolA09 = null;
                    Long lA0C5 = null;
                    String strA0l9 = null;
                    String strA0l10 = null;
                    Long lA0C6 = null;
                    String strA0l11 = null;
                    Boolean boolA092 = null;
                    while (true) {
                        C58942lE c58942lEA0h8 = abstractC30253EFc.A0h();
                        byte b8 = c58942lEA0h8.A00;
                        if (b8 == 0) {
                            abstractC30253EFc.A0p();
                            C35799H2p c35799H2p = new C35799H2p();
                            c35799H2p.amount = lA0C5;
                            c35799H2p.currency = strA0l9;
                            c35799H2p.type = strA0l10;
                            c35799H2p.recipient_id = lA0C6;
                            c35799H2p.recipient_name = strA0l11;
                            c35799H2p.show_mfs_dialog = boolA092;
                            c35799H2p.incentive_enabled = boolA09;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            if (strA0l10 != null) {
                                return c35799H2p;
                            }
                            throw FEj.A01(c35799H2p, "Required field 'type' was not present! Struct: ");
                        }
                        switch (c58942lEA0h8.A03) {
                            case 1:
                                if (b8 == 10) {
                                    lA0C5 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b8);
                                    break;
                                }
                            case 2:
                                if (b8 == 11) {
                                    strA0l9 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b8);
                                    break;
                                }
                            case 3:
                                if (b8 == 11) {
                                    strA0l10 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b8);
                                    break;
                                }
                            case 4:
                                if (b8 == 10) {
                                    lA0C6 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b8);
                                    break;
                                }
                            case 5:
                                if (b8 == 11) {
                                    strA0l11 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b8);
                                    break;
                                }
                            case 6:
                                if (b8 == 2) {
                                    boolA092 = AbstractC30253EFc.A09(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b8);
                                    break;
                                }
                            case 7:
                                if (b8 == 2) {
                                    boolA09 = AbstractC30253EFc.A09(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b8);
                                    break;
                                }
                            default:
                                TIF.A00(abstractC30253EFc, b8);
                                break;
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 9:
                if (c58942lE.A00 == A0T.A00) {
                    abstractC30253EFc.A0o();
                    String strA0l12 = null;
                    String strA0l13 = null;
                    while (true) {
                        C58942lE c58942lEA0h9 = abstractC30253EFc.A0h();
                        byte b9 = c58942lEA0h9.A00;
                        if (b9 == 0) {
                            abstractC30253EFc.A0p();
                            C35747H0p c35747H0p = new C35747H0p();
                            c35747H0p.provider = strA0l12;
                            c35747H0p.destination = strA0l13;
                            c35787H2d = c35747H0p;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        short s4 = c58942lEA0h9.A03;
                        if (s4 != 1) {
                            if (s4 == 2 && b9 == 11) {
                                strA0l13 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b9);
                            }
                        } else if (b9 == 11) {
                            strA0l12 = abstractC30253EFc.A0l();
                        } else {
                            TIF.A00(abstractC30253EFc, b9);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 10:
                if (c58942lE.A00 == A09.A00) {
                    abstractC30253EFc.A0o();
                    C35742H0k c35742H0k = null;
                    while (true) {
                        C58942lE c58942lEA0h10 = abstractC30253EFc.A0h();
                        byte b10 = c58942lEA0h10.A00;
                        if (b10 == 0) {
                            abstractC30253EFc.A0p();
                            H0F h0f = new H0F();
                            h0f.entities = c35742H0k;
                            c35787H2d = h0f;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        if (c58942lEA0h10.A03 == 1 && b10 == 12) {
                            abstractC30253EFc.A0o();
                            String strA0l14 = null;
                            String strA0l15 = null;
                            while (true) {
                                C58942lE c58942lEA0h11 = abstractC30253EFc.A0h();
                                byte b11 = c58942lEA0h11.A00;
                                if (b11 == 0) {
                                    abstractC30253EFc.A0p();
                                    c35742H0k = new C35742H0k();
                                    c35742H0k.cuisine = strA0l14;
                                    c35742H0k.restaurant = strA0l15;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    short s5 = c58942lEA0h11.A03;
                                    if (s5 != 1) {
                                        if (s5 == 2 && b11 == 11) {
                                            strA0l15 = abstractC30253EFc.A0l();
                                        } else {
                                            TIF.A00(abstractC30253EFc, b11);
                                        }
                                    } else if (b11 == 11) {
                                        strA0l14 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b11);
                                    }
                                }
                            }
                        } else {
                            TIF.A00(abstractC30253EFc, b10);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 11:
                if (c58942lE.A00 == A05.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C7 = null;
                    String strA0l16 = null;
                    while (true) {
                        C58942lE c58942lEA0h12 = abstractC30253EFc.A0h();
                        byte b12 = c58942lEA0h12.A00;
                        if (b12 == 0) {
                            abstractC30253EFc.A0p();
                            C35738H0g c35738H0g = new C35738H0g();
                            c35738H0g.page_id = lA0C7;
                            c35738H0g.extension_data = strA0l16;
                            c35787H2d = c35738H0g;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        short s6 = c58942lEA0h12.A03;
                        if (s6 != 1) {
                            if (s6 == 2 && b12 == 11) {
                                strA0l16 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b12);
                            }
                        } else if (b12 == 10) {
                            lA0C7 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b12);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 12:
                if (c58942lE.A00 == A0H.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C8 = null;
                    String strA0l17 = null;
                    while (true) {
                        C58942lE c58942lEA0h13 = abstractC30253EFc.A0h();
                        byte b13 = c58942lEA0h13.A00;
                        if (b13 == 0) {
                            abstractC30253EFc.A0p();
                            C35744H0m c35744H0m = new C35744H0m();
                            c35744H0m.page_id = lA0C8;
                            c35744H0m.page_name = strA0l17;
                            c35787H2d = c35744H0m;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        short s7 = c58942lEA0h13.A03;
                        if (s7 != 1) {
                            if (s7 == 2 && b13 == 11) {
                                strA0l17 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b13);
                            }
                        } else if (b13 == 10) {
                            lA0C8 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b13);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 13:
                if (c58942lE.A00 == A0C.A00) {
                    abstractC30253EFc.A0o();
                    String strA0l18 = null;
                    String strA0l19 = null;
                    while (true) {
                        C58942lE c58942lEA0h14 = abstractC30253EFc.A0h();
                        byte b14 = c58942lEA0h14.A00;
                        if (b14 == 0) {
                            abstractC30253EFc.A0p();
                            C35739H0h c35739H0h = new C35739H0h();
                            c35739H0h.query_string = strA0l18;
                            c35739H0h.title = strA0l19;
                            c35787H2d = c35739H0h;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        short s8 = c58942lEA0h14.A03;
                        if (s8 != 1) {
                            if (s8 == 2 && b14 == 11) {
                                strA0l19 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b14);
                            }
                        } else if (b14 == 11) {
                            strA0l18 = abstractC30253EFc.A0l();
                        } else {
                            TIF.A00(abstractC30253EFc, b14);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 14:
                if (c58942lE.A00 == A0S.A00) {
                    abstractC30253EFc.A0o();
                    EnumC32568FPs enumC32568FPs = null;
                    String strA0l20 = null;
                    Long lA0C9 = null;
                    while (true) {
                        C58942lE c58942lEA0h15 = abstractC30253EFc.A0h();
                        byte b15 = c58942lEA0h15.A00;
                        if (b15 == 0) {
                            abstractC30253EFc.A0p();
                            C35778H1u c35778H1u = new C35778H1u();
                            c35778H1u.type = enumC32568FPs;
                            c35778H1u.cluster = strA0l20;
                            c35778H1u.reply_story_id = lA0C9;
                            c35787H2d = c35778H1u;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        short s9 = c58942lEA0h15.A03;
                        if (s9 != 1) {
                            if (s9 != 2) {
                                if (s9 == 3 && b15 == 10) {
                                    lA0C9 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b15);
                                }
                            } else if (b15 == 11) {
                                strA0l20 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b15);
                            }
                        } else if (b15 == 8) {
                            int iA0f = abstractC30253EFc.A0f();
                            enumC32568FPs = iA0f != 0 ? iA0f != 1 ? iA0f != 2 ? iA0f != 3 ? iA0f != 4 ? iA0f != 5 ? null : EnumC32568FPs.SMART_REPLIES : EnumC32568FPs.HAPPY_FATHERS_DAY : EnumC32568FPs.HAPPY_BIRTHDAY : EnumC32568FPs.AT_WORK : EnumC32568FPs.AT_HOME : EnumC32568FPs.UNKNOWN_TEXT_ACTION_TYPE;
                        } else {
                            TIF.A00(abstractC30253EFc, b15);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 15:
                if (c58942lE.A00 == A0B.A00) {
                    abstractC30253EFc.A0o();
                    String strA0l21 = null;
                    while (true) {
                        C58942lE c58942lEA0h16 = abstractC30253EFc.A0h();
                        byte b16 = c58942lEA0h16.A00;
                        if (b16 == 0) {
                            abstractC30253EFc.A0p();
                            H0D h0d = new H0D();
                            h0d.search_str = strA0l21;
                            c35787H2d = h0d;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        if (c58942lEA0h16.A03 == 1 && b16 == 11) {
                            strA0l21 = abstractC30253EFc.A0l();
                        } else {
                            TIF.A00(abstractC30253EFc, b16);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 16:
                if (c58942lE.A00 == A0A.A00) {
                    abstractC30253EFc.A0o();
                    String strA0l22 = null;
                    while (true) {
                        C58942lE c58942lEA0h17 = abstractC30253EFc.A0h();
                        byte b17 = c58942lEA0h17.A00;
                        if (b17 == 0) {
                            abstractC30253EFc.A0p();
                            H0E h0e = new H0E();
                            h0e.native_uri = strA0l22;
                            c35787H2d = h0e;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        if (c58942lEA0h17.A03 == 1 && b17 == 11) {
                            strA0l22 = abstractC30253EFc.A0l();
                        } else {
                            TIF.A00(abstractC30253EFc, b17);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 17:
                if (c58942lE.A00 == A03.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C10 = null;
                    Long lA0C11 = null;
                    Integer numA0B = null;
                    Integer numA0B2 = null;
                    while (true) {
                        C58942lE c58942lEA0h18 = abstractC30253EFc.A0h();
                        byte b18 = c58942lEA0h18.A00;
                        if (b18 == 0) {
                            abstractC30253EFc.A0p();
                            H2M h2m = new H2M();
                            h2m.begin_after = lA0C10;
                            h2m.end_before = lA0C11;
                            h2m.slot_length = numA0B;
                            h2m.max_slots_count = numA0B2;
                            c35787H2d = h2m;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        short s10 = c58942lEA0h18.A03;
                        if (s10 != 1) {
                            if (s10 != 2) {
                                if (s10 != 3) {
                                    if (s10 == 4 && b18 == 8) {
                                        numA0B2 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b18);
                                    }
                                } else if (b18 == 8) {
                                    numA0B = AbstractC30253EFc.A0B(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b18);
                                }
                            } else if (b18 == 10) {
                                lA0C11 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b18);
                            }
                        } else if (b18 == 10) {
                            lA0C10 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b18);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 18:
                if (c58942lE.A00 == A06.A00) {
                    abstractC30253EFc.A0o();
                    String strA0l23 = null;
                    Long lA0C12 = null;
                    Boolean boolA093 = null;
                    String strA0l24 = null;
                    while (true) {
                        C58942lE c58942lEA0h19 = abstractC30253EFc.A0h();
                        byte b19 = c58942lEA0h19.A00;
                        if (b19 == 0) {
                            abstractC30253EFc.A0p();
                            H2N h2n = new H2N();
                            h2n.query = strA0l23;
                            h2n.product_item_id = lA0C12;
                            h2n.is_b2c = boolA093;
                            h2n.similar_items_uri = strA0l24;
                            c35787H2d = h2n;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        short s11 = c58942lEA0h19.A03;
                        if (s11 != 1) {
                            if (s11 != 2) {
                                if (s11 != 3) {
                                    if (s11 == 4 && b19 == 11) {
                                        strA0l24 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b19);
                                    }
                                } else if (b19 == 2) {
                                    boolA093 = AbstractC30253EFc.A09(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b19);
                                }
                            } else if (b19 == 10) {
                                lA0C12 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b19);
                            }
                        } else if (b19 == 11) {
                            strA0l23 = abstractC30253EFc.A0l();
                        } else {
                            TIF.A00(abstractC30253EFc, b19);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 19:
                if (c58942lE.A00 == A0P.A00) {
                    abstractC30253EFc.A0o();
                    Integer numA0B3 = null;
                    String strA0l25 = null;
                    while (true) {
                        C58942lE c58942lEA0h20 = abstractC30253EFc.A0h();
                        byte b20 = c58942lEA0h20.A00;
                        if (b20 == 0) {
                            abstractC30253EFc.A0p();
                            C35746H0o c35746H0o = new C35746H0o();
                            c35746H0o.timestamp = numA0B3;
                            c35746H0o.url = strA0l25;
                            c35787H2d = c35746H0o;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        short s12 = c58942lEA0h20.A03;
                        if (s12 != 1) {
                            if (s12 == 2 && b20 == 11) {
                                strA0l25 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b20);
                            }
                        } else if (b20 == 8) {
                            numA0B3 = AbstractC30253EFc.A0B(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b20);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 20:
                if (c58942lE.A00 == A01.A00) {
                    abstractC30253EFc.A0o();
                    String strA0l26 = null;
                    Integer numA0B4 = null;
                    Integer numA0B5 = null;
                    while (true) {
                        C58942lE c58942lEA0h21 = abstractC30253EFc.A0h();
                        byte b21 = c58942lEA0h21.A00;
                        if (b21 == 0) {
                            abstractC30253EFc.A0p();
                            C35775H1r c35775H1r = new C35775H1r();
                            c35775H1r.address = strA0l26;
                            c35775H1r.latitude = numA0B4;
                            c35775H1r.longitude = numA0B5;
                            c35787H2d = c35775H1r;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        short s13 = c58942lEA0h21.A03;
                        if (s13 != 1) {
                            if (s13 != 2) {
                                if (s13 == 3 && b21 == 8) {
                                    numA0B5 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b21);
                                }
                            } else if (b21 == 8) {
                                numA0B4 = AbstractC30253EFc.A0B(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b21);
                            }
                        } else if (b21 == 11) {
                            strA0l26 = abstractC30253EFc.A0l();
                        } else {
                            TIF.A00(abstractC30253EFc, b21);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 21:
                if (c58942lE.A00 == A0G.A00) {
                    abstractC30253EFc.A0o();
                    Integer numA0B6 = null;
                    Long lA0C13 = null;
                    while (true) {
                        C58942lE c58942lEA0h22 = abstractC30253EFc.A0h();
                        byte b22 = c58942lEA0h22.A00;
                        if (b22 == 0) {
                            abstractC30253EFc.A0p();
                            C35743H0l c35743H0l = new C35743H0l();
                            c35743H0l.timestamp = numA0B6;
                            c35743H0l.page_id = lA0C13;
                            c35787H2d = c35743H0l;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        short s14 = c58942lEA0h22.A03;
                        if (s14 != 1) {
                            if (s14 == 2 && b22 == 10) {
                                lA0C13 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b22);
                            }
                        } else if (b22 == 8) {
                            numA0B6 = AbstractC30253EFc.A0B(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b22);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 22:
                if (c58942lE.A00 == A0F.A00) {
                    abstractC30253EFc.A0o();
                    Integer numA0B7 = null;
                    Long lA0C14 = null;
                    while (true) {
                        C58942lE c58942lEA0h23 = abstractC30253EFc.A0h();
                        byte b23 = c58942lEA0h23.A00;
                        if (b23 == 0) {
                            abstractC30253EFc.A0p();
                            C35741H0j c35741H0j = new C35741H0j();
                            c35741H0j.timestamp = numA0B7;
                            c35741H0j.page_id = lA0C14;
                            c35787H2d = c35741H0j;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        short s15 = c58942lEA0h23.A03;
                        if (s15 != 1) {
                            if (s15 == 2 && b23 == 10) {
                                lA0C14 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b23);
                            }
                        } else if (b23 == 8) {
                            numA0B7 = AbstractC30253EFc.A0B(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b23);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 23:
                if (c58942lE.A00 == A08.A00) {
                    abstractC30253EFc.A0o();
                    String strA0l27 = null;
                    EnumC32542FOs enumC32542FOs = null;
                    String strA0l28 = null;
                    String strA0l29 = null;
                    String strA0l30 = null;
                    String strA0l31 = null;
                    String strA0l32 = null;
                    while (true) {
                        C58942lE c58942lEA0h24 = abstractC30253EFc.A0h();
                        byte b24 = c58942lEA0h24.A00;
                        if (b24 == 0) {
                            abstractC30253EFc.A0p();
                            C35798H2o c35798H2o = new C35798H2o();
                            c35798H2o.type = enumC32542FOs;
                            c35798H2o.prompt_text = strA0l28;
                            c35798H2o.thumbsup_response = strA0l29;
                            c35798H2o.thumbsdown_response = strA0l30;
                            c35798H2o.prompt_description = strA0l31;
                            c35798H2o.positive_option_text = strA0l32;
                            c35798H2o.negative_option_text = strA0l27;
                            c35787H2d = c35798H2o;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        switch (c58942lEA0h24.A03) {
                            case 1:
                                if (b24 == 8) {
                                    int iA0f2 = abstractC30253EFc.A0f();
                                    if (iA0f2 != 0) {
                                        if (iA0f2 != 1) {
                                            enumC32542FOs = null;
                                            break;
                                        } else {
                                            enumC32542FOs = EnumC32542FOs.BIRTHDAY_OPT_IN;
                                            break;
                                        }
                                    } else {
                                        enumC32542FOs = EnumC32542FOs.SUGGESTION_FEEDBACK;
                                        break;
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b24);
                                    break;
                                }
                            case 2:
                                if (b24 == 11) {
                                    strA0l28 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b24);
                                    break;
                                }
                            case 3:
                                if (b24 == 11) {
                                    strA0l29 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b24);
                                    break;
                                }
                            case 4:
                                if (b24 == 11) {
                                    strA0l30 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b24);
                                    break;
                                }
                            case 5:
                                if (b24 == 11) {
                                    strA0l31 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b24);
                                    break;
                                }
                            case 6:
                                if (b24 == 11) {
                                    strA0l32 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b24);
                                    break;
                                }
                            case 7:
                                if (b24 == 11) {
                                    strA0l27 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b24);
                                    break;
                                }
                            default:
                                TIF.A00(abstractC30253EFc, b24);
                                break;
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 24:
                if (c58942lE.A00 == A02.A00) {
                    abstractC30253EFc.A0o();
                    ArrayList arrayListA1F2 = null;
                    Integer numA0B8 = null;
                    while (true) {
                        C58942lE c58942lEA0h25 = abstractC30253EFc.A0h();
                        byte b25 = c58942lEA0h25.A00;
                        if (b25 == 0) {
                            abstractC30253EFc.A0p();
                            C35737H0f c35737H0f = new C35737H0f();
                            c35737H0f.uid_to_add = arrayListA1F2;
                            c35737H0f.thread_id = numA0B8;
                            c35787H2d = c35737H0f;
                            break;
                        } else {
                            short s16 = c58942lEA0h25.A03;
                            if (s16 != 1) {
                                if (s16 == 2 && b25 == 8) {
                                    numA0B8 = AbstractC30253EFc.A0B(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b25);
                                }
                            } else if (b25 == 15) {
                                int iA072 = AbstractC30253EFc.A07(abstractC30253EFc);
                                arrayListA1F2 = ECK.A1F(iA072);
                                if (iA072 >= 0) {
                                    for (int i2 = 0; i2 < iA072; i2++) {
                                        AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F2);
                                    }
                                }
                            } else {
                                TIF.A00(abstractC30253EFc, b25);
                            }
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 25:
                if (c58942lE.A00 == A0U.A00) {
                    abstractC30253EFc.A0o();
                    String strA0l33 = null;
                    while (true) {
                        C58942lE c58942lEA0h26 = abstractC30253EFc.A0h();
                        byte b26 = c58942lEA0h26.A00;
                        if (b26 == 0) {
                            abstractC30253EFc.A0p();
                            H0L h0l = new H0L();
                            h0l.app_name = strA0l33;
                            c35787H2d = h0l;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        if (c58942lEA0h26.A03 == 1 && b26 == 11) {
                            strA0l33 = abstractC30253EFc.A0l();
                        } else {
                            TIF.A00(abstractC30253EFc, b26);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 26:
                if (c58942lE.A00 == A0D.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C15 = null;
                    FPN fpn = null;
                    while (true) {
                        C58942lE c58942lEA0h27 = abstractC30253EFc.A0h();
                        byte b27 = c58942lEA0h27.A00;
                        if (b27 == 0) {
                            abstractC30253EFc.A0p();
                            C35740H0i c35740H0i = new C35740H0i();
                            c35740H0i.product_item_id = lA0C15;
                            c35740H0i.product_status = fpn;
                            c35787H2d = c35740H0i;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        short s17 = c58942lEA0h27.A03;
                        if (s17 != 1) {
                            if (s17 == 2 && b27 == 8) {
                                int iA0f3 = abstractC30253EFc.A0f();
                                fpn = iA0f3 != 0 ? iA0f3 != 1 ? iA0f3 != 2 ? null : FPN.PENDING : FPN.SOLD : FPN.AVAILABLE;
                            } else {
                                TIF.A00(abstractC30253EFc, b27);
                            }
                        } else if (b27 == 10) {
                            lA0C15 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b27);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 27:
                if (c58942lE.A00 == A0Q.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C16 = null;
                    String strA0l34 = null;
                    String strA0l35 = null;
                    while (true) {
                        C58942lE c58942lEA0h28 = abstractC30253EFc.A0h();
                        byte b28 = c58942lEA0h28.A00;
                        if (b28 == 0) {
                            abstractC30253EFc.A0p();
                            C35777H1t c35777H1t = new C35777H1t();
                            c35777H1t.about_user_id = lA0C16;
                            c35777H1t.info_type = strA0l34;
                            c35777H1t.value = strA0l35;
                            c35787H2d = c35777H1t;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        short s18 = c58942lEA0h28.A03;
                        if (s18 != 1) {
                            if (s18 != 2) {
                                if (s18 == 3 && b28 == 11) {
                                    strA0l35 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b28);
                                }
                            } else if (b28 == 11) {
                                strA0l34 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b28);
                            }
                        } else if (b28 == 10) {
                            lA0C16 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b28);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 28:
                if (c58942lE.A00 == A0L.A00) {
                    abstractC30253EFc.A0o();
                    Integer numA0B9 = null;
                    while (true) {
                        C58942lE c58942lEA0h29 = abstractC30253EFc.A0h();
                        byte b29 = c58942lEA0h29.A00;
                        if (b29 == 0) {
                            abstractC30253EFc.A0p();
                            H0G h0g = new H0G();
                            h0g.timestamp = numA0B9;
                            c35787H2d = h0g;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        if (c58942lEA0h29.A03 == 1 && b29 == 8) {
                            numA0B9 = AbstractC30253EFc.A0B(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b29);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 29:
                if (c58942lE.A00 == A0E.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C17 = null;
                    String strA0l36 = null;
                    String strA0l37 = null;
                    while (true) {
                        C58942lE c58942lEA0h30 = abstractC30253EFc.A0h();
                        byte b30 = c58942lEA0h30.A00;
                        if (b30 == 0) {
                            abstractC30253EFc.A0p();
                            C35776H1s c35776H1s = new C35776H1s();
                            c35776H1s.product_item_id = lA0C17;
                            c35776H1s.question = strA0l36;
                            c35776H1s.answer = strA0l37;
                            c35787H2d = c35776H1s;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        short s19 = c58942lEA0h30.A03;
                        if (s19 != 1) {
                            if (s19 != 2) {
                                if (s19 == 3 && b30 == 11) {
                                    strA0l37 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b30);
                                }
                            } else if (b30 == 11) {
                                strA0l36 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b30);
                            }
                        } else if (b30 == 10) {
                            lA0C17 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b30);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 30:
                if (c58942lE.A00 == A0O.A00) {
                    abstractC30253EFc.A0o();
                    String strA0l38 = null;
                    while (true) {
                        C58942lE c58942lEA0h31 = abstractC30253EFc.A0h();
                        byte b31 = c58942lEA0h31.A00;
                        if (b31 == 0) {
                            abstractC30253EFc.A0p();
                            H0J h0j = new H0J();
                            h0j.url = strA0l38;
                            c35787H2d = h0j;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c35787H2d;
                        }
                        if (c58942lEA0h31.A03 == 1 && b31 == 11) {
                            strA0l38 = abstractC30253EFc.A0l();
                        } else {
                            TIF.A00(abstractC30253EFc, b31);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            default:
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof C32389FEr) {
            return A0A((H08) obj);
        }
        return false;
    }

    @Override // p000X.H08
    public C58942lE getFieldDesc(int i) {
        switch (i) {
            case 1:
                return A0K;
            case 2:
                return A0M;
            case 3:
                return A07;
            case 4:
                return A0N;
            case 5:
                return A0R;
            case 6:
                return A04;
            case 7:
                return A0J;
            case 8:
                return A0I;
            case 9:
                return A0T;
            case 10:
                return A09;
            case 11:
                return A05;
            case 12:
                return A0H;
            case 13:
                return A0C;
            case 14:
                return A0S;
            case 15:
                return A0B;
            case 16:
                return A0A;
            case 17:
                return A03;
            case 18:
                return A06;
            case 19:
                return A0P;
            case 20:
                return A01;
            case 21:
                return A0G;
            case 22:
                return A0F;
            case 23:
                return A08;
            case 24:
                return A02;
            case 25:
                return A0U;
            case 26:
                return A0D;
            case 27:
                return A0Q;
            case 28:
                return A0L;
            case 29:
                return A0E;
            case 30:
                return A0O;
            default:
                throw AbstractC10760Rg.A03("Unknown field id ", i);
        }
    }

    public int hashCode() {
        return H08.A03(this);
    }
}

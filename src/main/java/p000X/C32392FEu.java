package p000X;

import java.util.ArrayList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.FEu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32392FEu extends H08 {
    public static final C58942lE A03 = ECF.A0z("pollSticker", (byte) 12, 1);
    public static final C58942lE A04 = ECK.A0v("reactionSticker", (byte) 12);
    public static final C58942lE A07 = ECK.A0w("sliderPollSticker", (byte) 12);
    public static final C58942lE A01 = ECH.A0X("eventInfoBar", (byte) 12);
    public static final C58942lE A02 = ECH.A0Y("linkSticker", (byte) 12);
    public static final C58942lE A06 = ECH.A0Z("resharedPost", (byte) 12);
    public static final C58942lE A05 = ECH.A0a("resharedContent", (byte) 12);
    public static final Map A00 = AnonymousClass001.A0w();

    public static Object A00(C32392FEu c32392FEu, int i) {
        int i2 = c32392FEu.setField_;
        if (i2 == i) {
            return c32392FEu.value_;
        }
        throw AnonymousClass001.A0T(AbstractC10760Rg.A0x("Cannot get field '", c32392FEu.getFieldDesc(i).A01, "' because union is currently set to ", c32392FEu.getFieldDesc(i2).A01));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.H08
    public Object A07(C58942lE c58942lE, AbstractC30253EFc abstractC30253EFc) {
        C35790H2g c35790H2g;
        switch (c58942lE.A03) {
            case 1:
                if (c58942lE.A00 == A03.A00) {
                    abstractC30253EFc.A0o();
                    H5I h5iA00 = null;
                    Long lA0C = null;
                    ArrayList arrayListA1F = null;
                    String strA0l = null;
                    String strA0l2 = null;
                    H4Z h4z = null;
                    while (true) {
                        C58942lE c58942lEA0h = abstractC30253EFc.A0h();
                        byte b = c58942lEA0h.A00;
                        if (b == 0) {
                            abstractC30253EFc.A0p();
                            C35844H4i c35844H4i = new C35844H4i();
                            c35844H4i.pollId = lA0C;
                            c35844H4i.pollOptions = arrayListA1F;
                            c35844H4i.style = strA0l;
                            c35844H4i.questionText = strA0l2;
                            c35844H4i.votingControlBounds = h4z;
                            c35844H4i.stringVotingControlBounds = h5iA00;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C35844H4i.A00(c35844H4i);
                            return c35844H4i;
                        }
                        switch (c58942lEA0h.A03) {
                            case 1:
                                if (b == 10) {
                                    lA0C = AbstractC30253EFc.A0C(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b);
                                }
                            case 2:
                                if (b == 15) {
                                    int iA07 = AbstractC30253EFc.A07(abstractC30253EFc);
                                    arrayListA1F = ECK.A1F(iA07);
                                    if (iA07 < 0) {
                                        break;
                                    } else {
                                        for (int i = 0; i < iA07; i++) {
                                            AbstractC30253EFc.A0L(abstractC30253EFc, arrayListA1F);
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b);
                                }
                            case 3:
                                if (b == 11) {
                                    strA0l = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b);
                                }
                            case 4:
                                if (b == 11) {
                                    strA0l2 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b);
                                }
                            case 5:
                                if (b == 12) {
                                    abstractC30253EFc.A0o();
                                    Double dValueOf = null;
                                    Double dValueOf2 = null;
                                    Double dValueOf3 = null;
                                    Double dValueOf4 = null;
                                    Double dValueOf5 = null;
                                    while (true) {
                                        C58942lE c58942lEA0h2 = abstractC30253EFc.A0h();
                                        byte b2 = c58942lEA0h2.A00;
                                        if (b2 == 0) {
                                            abstractC30253EFc.A0p();
                                            h4z = new H4Z();
                                            h4z.xCoordinate = dValueOf2;
                                            h4z.yCoordinate = dValueOf3;
                                            h4z.width = dValueOf4;
                                            h4z.height = dValueOf5;
                                            h4z.rotation = dValueOf;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            H4Z.A00(h4z);
                                        } else {
                                            short s = c58942lEA0h2.A03;
                                            if (s != 1) {
                                                if (s != 2) {
                                                    if (s != 3) {
                                                        if (s != 4) {
                                                            if (s == 5 && b2 == 4) {
                                                                dValueOf = Double.valueOf(abstractC30253EFc.A0d());
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b2);
                                                            }
                                                        } else if (b2 == 4) {
                                                            dValueOf5 = Double.valueOf(abstractC30253EFc.A0d());
                                                        } else {
                                                            TIF.A00(abstractC30253EFc, b2);
                                                        }
                                                    } else if (b2 == 4) {
                                                        dValueOf4 = Double.valueOf(abstractC30253EFc.A0d());
                                                    } else {
                                                        TIF.A00(abstractC30253EFc, b2);
                                                    }
                                                } else if (b2 == 4) {
                                                    dValueOf3 = Double.valueOf(abstractC30253EFc.A0d());
                                                } else {
                                                    TIF.A00(abstractC30253EFc, b2);
                                                }
                                            } else if (b2 == 4) {
                                                dValueOf2 = Double.valueOf(abstractC30253EFc.A0d());
                                            } else {
                                                TIF.A00(abstractC30253EFc, b2);
                                            }
                                        }
                                    }
                                } else {
                                    TIF.A00(abstractC30253EFc, b);
                                }
                                break;
                            case 6:
                                if (b == 12) {
                                    h5iA00 = H5I.A00(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b);
                                }
                            default:
                                TIF.A00(abstractC30253EFc, b);
                        }
                    }
                    AbstractC30253EFc.A0D();
                    throw C0RU.createAndThrow();
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 2:
                if (c58942lE.A00 == A04.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C2 = null;
                    Long lA0C3 = null;
                    H5I h5iA002 = null;
                    String strA0l3 = null;
                    ArrayList arrayListA1F2 = null;
                    while (true) {
                        C58942lE c58942lEA0h3 = abstractC30253EFc.A0h();
                        byte b3 = c58942lEA0h3.A00;
                        if (b3 == 0) {
                            abstractC30253EFc.A0p();
                            C35790H2g c35790H2g2 = new C35790H2g();
                            c35790H2g2.reactionStickerId = lA0C3;
                            c35790H2g2.bounds = h5iA002;
                            c35790H2g2.reactionStickerUri = strA0l3;
                            c35790H2g2.assets = arrayListA1F2;
                            c35790H2g2.imageAssetId = lA0C2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35790H2g = c35790H2g2;
                            if (lA0C3 == null) {
                                throw FEj.A02(c35790H2g2, "Required field 'reactionStickerId' was not present! Struct: ");
                            }
                            if (h5iA002 == null) {
                                throw FEj.A02(c35790H2g2, "Required field 'bounds' was not present! Struct: ");
                            }
                        } else {
                            short s2 = c58942lEA0h3.A03;
                            if (s2 != 1) {
                                if (s2 != 2) {
                                    if (s2 != 3) {
                                        if (s2 != 4) {
                                            if (s2 == 5 && b3 == 10) {
                                                lA0C2 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                            } else {
                                                TIF.A00(abstractC30253EFc, b3);
                                            }
                                        } else if (b3 == 15) {
                                            int iA072 = AbstractC30253EFc.A07(abstractC30253EFc);
                                            arrayListA1F2 = ECK.A1F(iA072);
                                            if (iA072 < 0) {
                                                break;
                                            } else {
                                                for (int i2 = 0; i2 < iA072; i2++) {
                                                    abstractC30253EFc.A0o();
                                                    Long lA0C4 = null;
                                                    H5I h5iA003 = null;
                                                    String strA0l4 = null;
                                                    String strA0l5 = null;
                                                    while (true) {
                                                        C58942lE c58942lEA0h4 = abstractC30253EFc.A0h();
                                                        byte b4 = c58942lEA0h4.A00;
                                                        if (b4 == 0) {
                                                            abstractC30253EFc.A0p();
                                                            H2V h2v = new H2V();
                                                            h2v.assetId = lA0C4;
                                                            h2v.initialStateBounds = h5iA003;
                                                            h2v.assetUri = strA0l4;
                                                            h2v.assetType = strA0l5;
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            if (lA0C4 == null) {
                                                                throw FEj.A02(h2v, "Required field 'assetId' was not present! Struct: ");
                                                            }
                                                            if (h5iA003 == null) {
                                                                throw FEj.A02(h2v, "Required field 'initialStateBounds' was not present! Struct: ");
                                                            }
                                                            arrayListA1F2.add(h2v);
                                                        } else {
                                                            short s3 = c58942lEA0h4.A03;
                                                            if (s3 != 1) {
                                                                if (s3 != 2) {
                                                                    if (s3 != 3) {
                                                                        if (s3 == 4 && b4 == 11) {
                                                                            strA0l5 = abstractC30253EFc.A0l();
                                                                        } else {
                                                                            TIF.A00(abstractC30253EFc, b4);
                                                                        }
                                                                    } else if (b4 == 11) {
                                                                        strA0l4 = abstractC30253EFc.A0l();
                                                                    } else {
                                                                        TIF.A00(abstractC30253EFc, b4);
                                                                    }
                                                                } else if (b4 == 12) {
                                                                    h5iA003 = H5I.A00(abstractC30253EFc);
                                                                } else {
                                                                    TIF.A00(abstractC30253EFc, b4);
                                                                }
                                                            } else if (b4 == 10) {
                                                                lA0C4 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                                            } else {
                                                                TIF.A00(abstractC30253EFc, b4);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            TIF.A00(abstractC30253EFc, b3);
                                        }
                                    } else if (b3 == 11) {
                                        strA0l3 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b3);
                                    }
                                } else if (b3 == 12) {
                                    h5iA002 = H5I.A00(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b3);
                                }
                            } else if (b3 == 10) {
                                lA0C3 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b3);
                            }
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 3:
                if (c58942lE.A00 == A07.A00) {
                    abstractC30253EFc.A0o();
                    H5I h5iA004 = null;
                    Long lA0C5 = null;
                    String strA0l6 = null;
                    String strA0l7 = null;
                    String strA0l8 = null;
                    String strA0l9 = null;
                    String strA0l10 = null;
                    while (true) {
                        C58942lE c58942lEA0h5 = abstractC30253EFc.A0h();
                        byte b5 = c58942lEA0h5.A00;
                        if (b5 == 0) {
                            abstractC30253EFc.A0p();
                            C35845H4j c35845H4j = new C35845H4j();
                            c35845H4j.sliderPollId = lA0C5;
                            c35845H4j.style = strA0l6;
                            c35845H4j.questionText = strA0l7;
                            c35845H4j.emoji = strA0l8;
                            c35845H4j.questionTextColor = strA0l9;
                            c35845H4j.backgroundColor = strA0l10;
                            c35845H4j.bounds = h5iA004;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            C35845H4j.A00(c35845H4j);
                            return c35845H4j;
                        }
                        switch (c58942lEA0h5.A03) {
                            case 1:
                                if (b5 == 10) {
                                    lA0C5 = AbstractC30253EFc.A0C(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b5);
                                    break;
                                }
                            case 2:
                                if (b5 == 11) {
                                    strA0l6 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b5);
                                    break;
                                }
                            case 3:
                                if (b5 == 11) {
                                    strA0l7 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b5);
                                    break;
                                }
                            case 4:
                                if (b5 == 11) {
                                    strA0l8 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b5);
                                    break;
                                }
                            case 5:
                                if (b5 == 11) {
                                    strA0l9 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b5);
                                    break;
                                }
                            case 6:
                                if (b5 == 11) {
                                    strA0l10 = abstractC30253EFc.A0l();
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b5);
                                    break;
                                }
                            case 7:
                                if (b5 == 12) {
                                    h5iA004 = H5I.A00(abstractC30253EFc);
                                    break;
                                } else {
                                    TIF.A00(abstractC30253EFc, b5);
                                    break;
                                }
                            default:
                                TIF.A00(abstractC30253EFc, b5);
                                break;
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 4:
                if (c58942lE.A00 == A01.A00) {
                    abstractC30253EFc.A0o();
                    Long lA0C6 = null;
                    Long lA0C7 = null;
                    String strA0l11 = null;
                    H5I h5iA005 = null;
                    while (true) {
                        C58942lE c58942lEA0h6 = abstractC30253EFc.A0h();
                        byte b6 = c58942lEA0h6.A00;
                        if (b6 == 0) {
                            abstractC30253EFc.A0p();
                            H4O h4o = new H4O();
                            h4o.eventInfoBarId = lA0C6;
                            h4o.eventId = lA0C7;
                            h4o.eventInfoBarStyle = strA0l11;
                            h4o.stickerBounds = h5iA005;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            H4O.A00(h4o);
                            return h4o;
                        }
                        short s4 = c58942lEA0h6.A03;
                        if (s4 != 1) {
                            if (s4 != 2) {
                                if (s4 != 3) {
                                    if (s4 == 4 && b6 == 12) {
                                        h5iA005 = H5I.A00(abstractC30253EFc);
                                    } else {
                                        TIF.A00(abstractC30253EFc, b6);
                                    }
                                } else if (b6 == 11) {
                                    strA0l11 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b6);
                                }
                            } else if (b6 == 10) {
                                lA0C7 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b6);
                            }
                        } else if (b6 == 10) {
                            lA0C6 = AbstractC30253EFc.A0C(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b6);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 5:
                if (c58942lE.A00 == A02.A00) {
                    abstractC30253EFc.A0o();
                    String strA0l12 = null;
                    String strA0l13 = null;
                    H5I h5iA006 = null;
                    String strA0l14 = null;
                    while (true) {
                        C58942lE c58942lEA0h7 = abstractC30253EFc.A0h();
                        byte b7 = c58942lEA0h7.A00;
                        if (b7 == 0) {
                            abstractC30253EFc.A0p();
                            H4P h4p = new H4P();
                            h4p.linkStickerUrl = strA0l12;
                            h4p.linkStickerStyle = strA0l13;
                            h4p.linkStickerBounds = h5iA006;
                            h4p.integrityContextIdentifier = strA0l14;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            H4P.A00(h4p);
                            return h4p;
                        }
                        short s5 = c58942lEA0h7.A03;
                        if (s5 != 1) {
                            if (s5 != 2) {
                                if (s5 != 3) {
                                    if (s5 == 4 && b7 == 11) {
                                        strA0l14 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b7);
                                    }
                                } else if (b7 == 12) {
                                    h5iA006 = H5I.A00(abstractC30253EFc);
                                } else {
                                    TIF.A00(abstractC30253EFc, b7);
                                }
                            } else if (b7 == 11) {
                                strA0l13 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b7);
                            }
                        } else if (b7 == 11) {
                            strA0l12 = abstractC30253EFc.A0l();
                        } else {
                            TIF.A00(abstractC30253EFc, b7);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 6:
                if (c58942lE.A00 == A06.A00) {
                    abstractC30253EFc.A0o();
                    H5I h5iA007 = null;
                    String strA0l15 = null;
                    String strA0l16 = null;
                    String strA0l17 = null;
                    while (true) {
                        C58942lE c58942lEA0h8 = abstractC30253EFc.A0h();
                        byte b8 = c58942lEA0h8.A00;
                        if (b8 == 0) {
                            abstractC30253EFc.A0p();
                            H2X h2x = new H2X();
                            h2x.bounds = h5iA007;
                            h2x.actionTitle = strA0l15;
                            h2x.attachedStoryId = strA0l16;
                            h2x.attachedStoryUrl = strA0l17;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35790H2g = h2x;
                            if (h5iA007 == null) {
                                throw FEj.A02(h2x, "Required field 'bounds' was not present! Struct: ");
                            }
                            if (strA0l15 == null) {
                                throw FEj.A02(h2x, "Required field 'actionTitle' was not present! Struct: ");
                            }
                            return c35790H2g;
                        }
                        short s6 = c58942lEA0h8.A03;
                        if (s6 != 1) {
                            if (s6 != 2) {
                                if (s6 != 3) {
                                    if (s6 == 4 && b8 == 11) {
                                        strA0l17 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b8);
                                    }
                                } else if (b8 == 11) {
                                    strA0l16 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b8);
                                }
                            } else if (b8 == 11) {
                                strA0l15 = abstractC30253EFc.A0l();
                            } else {
                                TIF.A00(abstractC30253EFc, b8);
                            }
                        } else if (b8 == 12) {
                            h5iA007 = H5I.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b8);
                        }
                    }
                }
                TIF.A00(abstractC30253EFc, c58942lE.A00);
                return null;
            case 7:
                if (c58942lE.A00 == A05.A00) {
                    abstractC30253EFc.A0o();
                    H5I h5iA008 = null;
                    Long lA0C8 = null;
                    String strA0l18 = null;
                    String strA0l19 = null;
                    while (true) {
                        C58942lE c58942lEA0h9 = abstractC30253EFc.A0h();
                        byte b9 = c58942lEA0h9.A00;
                        if (b9 == 0) {
                            abstractC30253EFc.A0p();
                            H2W h2w = new H2W();
                            h2w.bounds = h5iA008;
                            h2w.contentId = lA0C8;
                            h2w.contentUrl = strA0l18;
                            h2w.contentTitle = strA0l19;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c35790H2g = h2w;
                            if (h5iA008 == null) {
                                throw FEj.A02(h2w, "Required field 'bounds' was not present! Struct: ");
                            }
                            if (lA0C8 == null) {
                                throw FEj.A02(h2w, "Required field 'contentId' was not present! Struct: ");
                            }
                            return c35790H2g;
                        }
                        short s7 = c58942lEA0h9.A03;
                        if (s7 != 1) {
                            if (s7 != 2) {
                                if (s7 != 3) {
                                    if (s7 == 4 && b9 == 11) {
                                        strA0l19 = abstractC30253EFc.A0l();
                                    } else {
                                        TIF.A00(abstractC30253EFc, b9);
                                    }
                                } else if (b9 == 11) {
                                    strA0l18 = abstractC30253EFc.A0l();
                                } else {
                                    TIF.A00(abstractC30253EFc, b9);
                                }
                            } else if (b9 == 10) {
                                lA0C8 = AbstractC30253EFc.A0C(abstractC30253EFc);
                            } else {
                                TIF.A00(abstractC30253EFc, b9);
                            }
                        } else if (b9 == 12) {
                            h5iA008 = H5I.A00(abstractC30253EFc);
                        } else {
                            TIF.A00(abstractC30253EFc, b9);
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
        if (obj instanceof C32392FEu) {
            return A0A((H08) obj);
        }
        return false;
    }

    @Override // p000X.H08
    public C58942lE getFieldDesc(int i) {
        switch (i) {
            case 1:
                return A03;
            case 2:
                return A04;
            case 3:
                return A07;
            case 4:
                return A01;
            case 5:
                return A02;
            case 6:
                return A06;
            case 7:
                return A05;
            default:
                throw AbstractC10760Rg.A03("Unknown field id ", i);
        }
    }

    public int hashCode() {
        return H08.A03(this);
    }
}

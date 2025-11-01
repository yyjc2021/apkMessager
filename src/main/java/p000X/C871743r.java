package p000X;

/* renamed from: X.43r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C871743r extends AbstractC91864Qo {
    public int A00;
    public EnumC39391nP A01;
    public C111175Jf A02;
    public C111175Jf A03;
    public C91904Qs A04;
    public C91904Qs A05;
    public Integer A06;

    /* JADX WARN: Code restructure failed: missing block: B:77:0x00e4, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final EnumC39391nP A00(C871743r c871743r, C91904Qs c91904Qs) throws C79393mV {
        C111175Jf c111175Jf;
        C91904Qs c91904Qs2;
        C91904Qs c91904QsA08;
        C91904Qs c91904QsA082;
        String str;
        while (true) {
            EnumC39391nP enumC39391nPA22 = ((AbstractC91864Qo) c871743r).A00.A22();
            if (enumC39391nPA22 == null) {
                break;
            }
            int i = enumC39391nPA22._id;
            boolean z = false;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        c91904Qs2 = c871743r.A05;
                        c111175Jf = c871743r.A02;
                        c91904Qs2.A09();
                        if (c111175Jf != null) {
                            C111175Jf c111175Jf2 = C111175Jf.A00;
                            c871743r.A02 = c111175Jf;
                            if (c111175Jf == c111175Jf2 || c871743r.A06 == C0RG.A0C) {
                                break;
                            }
                            c91904QsA082 = c91904Qs2.A07(c111175Jf, false);
                            c871743r.A05 = c91904QsA082;
                        }
                    } else if (i != 4) {
                        if (i != 5) {
                            C111175Jf c111175Jf3 = c871743r.A02;
                            if (c111175Jf3 == C111175Jf.A00) {
                                break;
                            }
                            if (c111175Jf3 != null) {
                                c871743r.A05.A09();
                                if (c871743r.A00 == 0) {
                                    c871743r.A00 = 1;
                                    break;
                                }
                            } else {
                                continue;
                            }
                        } else {
                            AbstractC78133k5 abstractC78133k5 = ((AbstractC91864Qo) c871743r).A00;
                            String strA1p = abstractC78133k5.A1p();
                            C91904Qs c91904Qs3 = c871743r.A05;
                            c91904Qs3.A01 = strA1p;
                            c91904Qs3.A02 = true;
                            C111175Jf c111175Jf4 = c91904Qs3.A00;
                            if (c111175Jf4 == C111175Jf.A00) {
                                c871743r.A02 = c111175Jf4;
                                break;
                            }
                            if (c111175Jf4 == null) {
                                abstractC78133k5.A22();
                            } else {
                                c871743r.A02 = c111175Jf4;
                            }
                        }
                    }
                    ((AbstractC91864Qo) c871743r).A00.A2B();
                }
                C91904Qs c91904Qs4 = c871743r.A05;
                boolean z2 = false;
                if (c91904Qs4 == c91904Qs) {
                    z2 = true;
                    if (c91904Qs4.A03) {
                        z = true;
                    }
                }
                C91904Qs c91904Qs5 = c91904Qs4.A05;
                c871743r.A05 = c91904Qs5;
                c871743r.A02 = c91904Qs5.A00;
                if (z) {
                    break;
                }
                if (z2) {
                    return null;
                }
            } else {
                c111175Jf = c871743r.A02;
                C111175Jf c111175Jf5 = C111175Jf.A00;
                if (c111175Jf == c111175Jf5) {
                    c871743r.A05 = c871743r.A05.A08(c111175Jf, true);
                    return enumC39391nPA22;
                }
                if (c111175Jf != null) {
                    c91904Qs2 = c871743r.A05;
                    c91904Qs2.A09();
                    c871743r.A02 = c111175Jf;
                    if (c111175Jf != c111175Jf5) {
                        if (c871743r.A06 == C0RG.A0C) {
                            break;
                        }
                        c91904QsA082 = c91904Qs2.A08(c111175Jf, false);
                        c871743r.A05 = c91904QsA082;
                    } else {
                        c91904QsA08 = c91904Qs2.A08(c111175Jf, true);
                        break;
                    }
                } else {
                    ((AbstractC91864Qo) c871743r).A00.A2B();
                }
            }
        }
        c91904QsA08 = c91904Qs2.A07(c111175Jf, true);
        c871743r.A05 = c91904QsA08;
        c871743r.A04 = c91904Qs;
        while (true) {
            EnumC39391nP enumC39391nPA06 = c91904Qs.A06();
            if (enumC39391nPA06 != null) {
                return enumC39391nPA06;
            }
            if (c91904Qs == c871743r.A05) {
                str = "Internal error: failed to locate expected buffered tokens";
                break;
            }
            C91904Qs c91904Qs6 = c91904Qs.A05;
            if (c91904Qs6 != c91904Qs) {
                while (true) {
                    if (c91904Qs6 != null) {
                        C91904Qs c91904Qs7 = c91904Qs6.A05;
                        if (c91904Qs7 == c91904Qs) {
                            break;
                        }
                        c91904Qs6 = c91904Qs7;
                    } else {
                        c91904Qs6 = null;
                        break;
                    }
                }
                c91904Qs = c91904Qs6;
            }
            c871743r.A04 = c91904Qs;
            if (c91904Qs == null) {
                str = "Unexpected problem: chain of filtered context broken";
                break;
            }
        }
        throw c871743r.A18(str);
    }

    @Override // p000X.AbstractC91864Qo, p000X.AbstractC78133k5
    public AbstractC78133k5 A2B() {
        EnumC39391nP enumC39391nP = this.A01;
        if (enumC39391nP == EnumC39391nP.A06 || enumC39391nP == EnumC39391nP.A05) {
            int i = 1;
            while (true) {
                EnumC39391nP enumC39391nPA22 = A22();
                if (enumC39391nPA22 == null) {
                    break;
                }
                if (enumC39391nPA22._isStructStart) {
                    i++;
                } else if (enumC39391nPA22._isStructEnd && i - 1 == 0) {
                    return this;
                }
            }
        }
        return this;
    }
}

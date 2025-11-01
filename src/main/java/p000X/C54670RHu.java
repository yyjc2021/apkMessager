package p000X;

import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.io.StringReader;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import redex.C$StoreFenceHelper;

/* renamed from: X.RHu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54670RHu implements InterfaceC55963RtL {
    public int A00;
    public int A01;
    public int A02;
    public InterfaceC56085Rva A04;
    public RI8 A05;
    public C54203QyH A06;
    public RI6 A07;
    public InterfaceC56108Rw8 A08;
    public final C6OJ A09 = AbstractC50863Ofy.A0R(6);
    public long A03 = -1;

    @Override // p000X.InterfaceC55963RtL
    public /* synthetic */ List BEZ() {
        return ImmutableList.m410of();
    }

    @Override // p000X.InterfaceC55963RtL
    public void BTS(InterfaceC56085Rva interfaceC56085Rva) {
        this.A04 = interfaceC56085Rva;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:159:0x033b  */
    @Override // p000X.InterfaceC55963RtL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int Ckh(InterfaceC56108Rw8 interfaceC56108Rw8, C53417QGi c53417QGi) throws XmlPullParserException, NumberFormatException, IOException {
        int i;
        String strA04;
        String str;
        String str2;
        long j;
        int i2 = this.A02;
        if (i2 == 0) {
            C6OJ c6oj = this.A09;
            c6oj.A0V(2);
            interfaceC56108Rw8.readFully(c6oj.A02, 0, 2);
            int iA0G = c6oj.A0G();
            this.A00 = iA0G;
            if (iA0G != 65498) {
                if (iA0G >= 65488) {
                    if (iA0G <= 65497) {
                        return 0;
                    }
                } else if (iA0G == 65281) {
                    return 0;
                }
                i = 1;
            } else if (this.A03 != -1) {
                i = 4;
            }
        } else if (i2 == 1) {
            C6OJ c6oj2 = this.A09;
            i = 2;
            c6oj2.A0V(2);
            interfaceC56108Rw8.readFully(c6oj2.A02, 0, 2);
            this.A01 = c6oj2.A0G() - 2;
        } else {
            if (i2 == 2) {
                if (this.A00 == 65505) {
                    C6OJ c6ojA00 = InterfaceC56108Rw8.A00(interfaceC56108Rw8, this.A01);
                    if (this.A06 == null && "http://ns.adobe.com/xap/1.0/".equals(C6OJ.A04(c6ojA00)) && (strA04 = C6OJ.A04(c6ojA00)) != null) {
                        long length = interfaceC56108Rw8.getLength();
                        C54203QyH c54203QyH = null;
                        if (length != -1) {
                            try {
                                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                                xmlPullParserNewPullParser.setInput(new StringReader(strA04));
                                xmlPullParserNewPullParser.next();
                                if (!AbstractC53791QbN.A02("x:xmpmeta", xmlPullParserNewPullParser)) {
                                    throw new C152217Ae("Couldn't find xmp metadata", null, 1, true);
                                }
                                ImmutableList immutableListM410of = ImmutableList.m410of();
                                long j2 = -9223372036854775807L;
                                loop0: while (true) {
                                    xmlPullParserNewPullParser.next();
                                    if (AbstractC53791QbN.A02("rdf:Description", xmlPullParserNewPullParser)) {
                                        String[] strArr = QDD.A02;
                                        int i3 = 0;
                                        while (true) {
                                            String strA00 = AbstractC53791QbN.A00(strArr[i3], xmlPullParserNewPullParser);
                                            if (strA00 == null) {
                                                i3++;
                                                if (i3 >= 4) {
                                                    break loop0;
                                                }
                                            } else {
                                                if (Integer.parseInt(strA00) != 1) {
                                                    break;
                                                }
                                                String[] strArr2 = QDD.A01;
                                                int i4 = 0;
                                                while (true) {
                                                    j2 = -9223372036854775807L;
                                                    if (i4 >= 4) {
                                                        break;
                                                    }
                                                    String strA002 = AbstractC53791QbN.A00(strArr2[i4], xmlPullParserNewPullParser);
                                                    if (strA002 != null) {
                                                        long j3 = Long.parseLong(strA002);
                                                        if (j3 != -1) {
                                                            j2 = j3;
                                                        }
                                                    } else {
                                                        i4++;
                                                    }
                                                }
                                                String[] strArr3 = QDD.A00;
                                                int i5 = 0;
                                                while (true) {
                                                    String strA003 = AbstractC53791QbN.A00(strArr3[i5], xmlPullParserNewPullParser);
                                                    if (strA003 != null) {
                                                        long j4 = Long.parseLong(strA003);
                                                        C52565PpY c52565PpY = new C52565PpY();
                                                        c52565PpY.A02 = "image/jpeg";
                                                        c52565PpY.A00 = 0L;
                                                        c52565PpY.A01 = 0L;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        C52565PpY c52565PpY2 = new C52565PpY();
                                                        c52565PpY2.A02 = "video/mp4";
                                                        c52565PpY2.A00 = j4;
                                                        c52565PpY2.A01 = 0L;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        immutableListM410of = ImmutableList.m412of((Object) c52565PpY, (Object) c52565PpY2);
                                                        break;
                                                    }
                                                    i5++;
                                                    if (i5 >= 2) {
                                                        immutableListM410of = ImmutableList.m410of();
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        if (AbstractC53791QbN.A02("Container:Directory", xmlPullParserNewPullParser)) {
                                            str = "Container";
                                            str2 = "Item";
                                        } else if (AbstractC53791QbN.A02("GContainer:Directory", xmlPullParserNewPullParser)) {
                                            str = "GContainer";
                                            str2 = "GContainerItem";
                                        }
                                        ImmutableList.Builder builder = ImmutableList.builder();
                                        String strA0Z = AbstractC10760Rg.A0Z(str, ":Item");
                                        String strA0Z2 = AbstractC10760Rg.A0Z(str, ":Directory");
                                        do {
                                            xmlPullParserNewPullParser.next();
                                            if (AbstractC53791QbN.A02(strA0Z, xmlPullParserNewPullParser)) {
                                                String strA0Z3 = AbstractC10760Rg.A0Z(str2, ":Mime");
                                                String strA0Z4 = AbstractC10760Rg.A0Z(str2, ":Semantic");
                                                String strA0Z5 = AbstractC10760Rg.A0Z(str2, ":Length");
                                                String strA0Z6 = AbstractC10760Rg.A0Z(str2, ":Padding");
                                                String strA004 = AbstractC53791QbN.A00(strA0Z3, xmlPullParserNewPullParser);
                                                String strA005 = AbstractC53791QbN.A00(strA0Z4, xmlPullParserNewPullParser);
                                                String strA006 = AbstractC53791QbN.A00(strA0Z5, xmlPullParserNewPullParser);
                                                String strA007 = AbstractC53791QbN.A00(strA0Z6, xmlPullParserNewPullParser);
                                                if (strA004 == null || strA005 == null) {
                                                    immutableListM410of = ImmutableList.m410of();
                                                    break;
                                                }
                                                long j5 = strA006 != null ? Long.parseLong(strA006) : 0L;
                                                long j6 = strA007 != null ? Long.parseLong(strA007) : 0L;
                                                C52565PpY c52565PpY3 = new C52565PpY();
                                                c52565PpY3.A02 = strA004;
                                                c52565PpY3.A00 = j5;
                                                c52565PpY3.A01 = j6;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                builder.add((Object) c52565PpY3);
                                            }
                                        } while (!AbstractC53791QbN.A01(strA0Z2, xmlPullParserNewPullParser));
                                        immutableListM410of = builder.build();
                                    }
                                    if (AbstractC53791QbN.A01("x:xmpmeta", xmlPullParserNewPullParser)) {
                                        if (!immutableListM410of.isEmpty() && immutableListM410of.size() >= 2) {
                                            int iA05 = AnonymousClass001.A05(immutableListM410of);
                                            long j7 = -1;
                                            long j8 = -1;
                                            long j9 = -1;
                                            long j10 = -1;
                                            boolean z = false;
                                            while (true) {
                                                if (iA05 < 0) {
                                                    break;
                                                }
                                                C52565PpY c52565PpY4 = (C52565PpY) immutableListM410of.get(iA05);
                                                boolean zEquals = "video/mp4".equals(c52565PpY4.A02) | z;
                                                if (iA05 == 0) {
                                                    length -= c52565PpY4.A01;
                                                    j = 0;
                                                } else {
                                                    j = length - c52565PpY4.A00;
                                                }
                                                long j11 = length;
                                                length = j;
                                                if (!zEquals || j == j11) {
                                                    z = zEquals;
                                                } else {
                                                    j10 = j11 - j;
                                                    j9 = j;
                                                    z = false;
                                                }
                                                if (iA05 == 0) {
                                                    j7 = j;
                                                    j8 = j11;
                                                    break;
                                                }
                                                iA05--;
                                            }
                                            if (j9 != -1 && j10 != -1 && j7 != -1 && j8 != -1) {
                                                c54203QyH = new C54203QyH();
                                                c54203QyH.A02 = j7;
                                                c54203QyH.A01 = j8;
                                                c54203QyH.A00 = j2;
                                                c54203QyH.A04 = j9;
                                                c54203QyH.A03 = j10;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            }
                                        }
                                    }
                                }
                            } catch (C152217Ae | NumberFormatException | XmlPullParserException unused) {
                                AbstractC116545dq.A04("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                            }
                        }
                        this.A06 = c54203QyH;
                        if (c54203QyH != null) {
                            this.A03 = c54203QyH.A04;
                        }
                    }
                } else {
                    interfaceC56108Rw8.DB5(this.A01);
                }
                this.A02 = 0;
                return 0;
            }
            if (i2 != 4) {
                if (i2 != 5) {
                    if (i2 == 6) {
                        return -1;
                    }
                    throw AbstractC50863Ofy.A0g();
                }
                if (this.A05 == null || interfaceC56108Rw8 != this.A08) {
                    this.A08 = interfaceC56108Rw8;
                    long j12 = this.A03;
                    RI8 ri8 = new RI8();
                    ri8.A01 = interfaceC56108Rw8;
                    AbstractC116205dI.A05(C18O.A1S((interfaceC56108Rw8.B6d() > j12 ? 1 : (interfaceC56108Rw8.B6d() == j12 ? 0 : -1))));
                    ri8.A00 = j12;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A05 = ri8;
                }
                RI6 ri6 = this.A07;
                AbstractC116205dI.A01(ri6);
                int iCkh = ri6.Ckh(this.A05, c53417QGi);
                if (iCkh != 1) {
                    return iCkh;
                }
                c53417QGi.A00 += this.A03;
                return iCkh;
            }
            long jB6d = interfaceC56108Rw8.B6d();
            long j13 = this.A03;
            if (jB6d != j13) {
                c53417QGi.A00 = j13;
                return 1;
            }
            if (interfaceC56108Rw8.Cgr(this.A09.A02, 0, 1, true)) {
                interfaceC56108Rw8.Cs1();
                if (this.A07 == null) {
                    this.A07 = new RI6(InterfaceC56086Rvb.A00, 8);
                }
                long j14 = this.A03;
                RI8 ri82 = new RI8();
                ri82.A01 = interfaceC56108Rw8;
                AbstractC116205dI.A05(C18O.A1S((interfaceC56108Rw8.B6d() > j14 ? 1 : (interfaceC56108Rw8.B6d() == j14 ? 0 : -1))));
                ri82.A00 = j14;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A05 = ri82;
                if (this.A07.DBG(ri82)) {
                    RI6 ri62 = this.A07;
                    long j15 = this.A03;
                    InterfaceC56085Rva interfaceC56085Rva = this.A04;
                    AbstractC116205dI.A01(interfaceC56085Rva);
                    RIB rib = new RIB();
                    rib.A00 = j15;
                    rib.A01 = interfaceC56085Rva;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ri62.BTS(rib);
                    C54203QyH c54203QyH2 = this.A06;
                    AbstractC116205dI.A01(c54203QyH2);
                    InterfaceC56085Rva interfaceC56085Rva2 = this.A04;
                    AbstractC116205dI.A01(interfaceC56085Rva2);
                    InterfaceC56102Rvs interfaceC56102RvsDFQ = interfaceC56085Rva2.DFQ(1024, 4);
                    C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                    c133136NoA0M.A01("image/jpeg");
                    c133136NoA0M.A0S = new C6OY(c54203QyH2);
                    InterfaceC56102Rvs.A00(c133136NoA0M, interfaceC56102RvsDFQ);
                    i = 5;
                } else {
                    InterfaceC56085Rva interfaceC56085Rva3 = this.A04;
                    AbstractC116205dI.A01(interfaceC56085Rva3);
                    interfaceC56085Rva3.ARX();
                    RIS.A00(this.A04);
                    i = 6;
                }
            }
        }
        this.A02 = i;
        return 0;
    }

    @Override // p000X.InterfaceC55963RtL
    public void CuT(long j, long j2) {
        if (j == 0) {
            this.A02 = 0;
            this.A07 = null;
        } else if (this.A02 == 5) {
            RI6 ri6 = this.A07;
            AbstractC116205dI.A01(ri6);
            ri6.CuT(j, j2);
        }
    }

    @Override // p000X.InterfaceC55963RtL
    public boolean DBG(InterfaceC56108Rw8 interfaceC56108Rw8) {
        C6OJ c6oj = this.A09;
        boolean zA03 = InterfaceC56108Rw8.A03(c6oj, interfaceC56108Rw8, 2);
        if (c6oj.A0G() != 65496) {
            return false;
        }
        InterfaceC56108Rw8.A02(c6oj, interfaceC56108Rw8, 2, zA03 ? 1 : 0);
        int iA0G = c6oj.A0G();
        this.A00 = iA0G;
        if (iA0G == 65504) {
            InterfaceC56108Rw8.A02(c6oj, interfaceC56108Rw8, 2, zA03 ? 1 : 0);
            interfaceC56108Rw8.A81(c6oj.A0G() - 2);
            InterfaceC56108Rw8.A02(c6oj, interfaceC56108Rw8, 2, zA03 ? 1 : 0);
            iA0G = c6oj.A0G();
            this.A00 = iA0G;
        }
        if (iA0G != 65505) {
            return false;
        }
        interfaceC56108Rw8.A81(2);
        InterfaceC56108Rw8.A02(c6oj, interfaceC56108Rw8, 6, 0);
        return c6oj.A0L() == 1165519206 && c6oj.A0G() == 0;
    }

    @Override // p000X.InterfaceC55963RtL
    public void release() {
    }
}

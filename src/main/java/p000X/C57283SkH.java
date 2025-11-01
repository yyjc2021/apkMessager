package p000X;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.SkH, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C57283SkH {
    public int A00;
    public C56474S9m A01;
    public C56474S9m A02;
    public C56474S9m A03;
    public C56474S9m A04;
    public C56474S9m A05;
    public C56474S9m A06;
    public C56474S9m A07;
    public C56474S9m A08;
    public C56474S9m A09;
    public C56474S9m A0A;
    public C56474S9m A0B;
    public C56474S9m A0C;
    public C56474S9m A0D;
    public C56474S9m A0E;
    public C56474S9m A0F;
    public C56474S9m A0G;
    public C56474S9m A0H;
    public C56474S9m A0I;
    public C56474S9m A0J;
    public C56474S9m A0K;
    public C56474S9m A0L;
    public C56473S9l A0M;
    public C56473S9l A0N;
    public C56473S9l A0O;
    public C56475S9n A0P;
    public C56475S9n A0Q;
    public C56475S9n A0R;
    public C56475S9n A0S;
    public C56475S9n A0T;
    public C56476S9o A0U;
    public C56476S9o A0V;
    public S9X A0W;
    public C56478S9q A0X;
    public C56478S9q A0Y;
    public C56478S9q A0Z;
    public C56478S9q A0a;
    public C56478S9q A0b;
    public C56478S9q A0c;
    public C56478S9q A0d;
    public C56478S9q A0e;
    public C56478S9q A0f;
    public C56479S9r A0g;
    public C58574TVu A0h;
    public C57270Sk3 A0i;
    public C57184SiE A0j;
    public Object A0k;
    public List A0l;
    public List[] A0m;

    public void A00() {
        C58574TVu c58574TVu;
        StringBuilder sbA0k;
        String str;
        synchronized (this.A0k) {
            List list = this.A0m[this.A00];
            try {
                int size = list.size();
                C58574TVu c58574TVu2 = this.A0h;
                C57247SjZ c57247SjZA09 = c58574TVu2.A09();
                C56479S9r c56479S9r = this.A0g;
                c57247SjZA09.A00(c56479S9r, size);
                this.A0W.D00(size);
                this.A0W.A8D();
                this.A0W.D64(size);
                for (int i = 0; i < size; i++) {
                    TG9 tg9 = (TG9) list.get(i);
                    this.A0W.A02(i);
                    Long l = tg9.A0N;
                    C56474S9m c56474S9m = this.A0G;
                    if (l != null) {
                        C56474S9m.A00(c56474S9m, l, i);
                    } else {
                        c56474S9m.A04(i);
                    }
                    Long l2 = tg9.A0E;
                    C56474S9m c56474S9m2 = this.A07;
                    if (l2 != null) {
                        C56474S9m.A00(c56474S9m2, l2, i);
                    } else {
                        c56474S9m2.A04(i);
                    }
                    Long l3 = tg9.A0L;
                    C56474S9m c56474S9m3 = this.A0E;
                    if (l3 != null) {
                        C56474S9m.A00(c56474S9m3, l3, i);
                    } else {
                        c56474S9m3.A04(i);
                    }
                    Long l4 = tg9.A0O;
                    C56474S9m c56474S9m4 = this.A0H;
                    if (l4 != null) {
                        C56474S9m.A00(c56474S9m4, l4, i);
                    } else {
                        c56474S9m4.A04(i);
                    }
                    Long l5 = tg9.A0P;
                    C56474S9m c56474S9m5 = this.A0I;
                    if (l5 != null) {
                        C56474S9m.A00(c56474S9m5, l5, i);
                    } else {
                        c56474S9m5.A04(i);
                    }
                    Long l6 = tg9.A0F;
                    C56474S9m c56474S9m6 = this.A08;
                    if (l6 != null) {
                        C56474S9m.A00(c56474S9m6, l6, i);
                    } else {
                        c56474S9m6.A04(i);
                    }
                    Long l7 = tg9.A0Q;
                    C56474S9m c56474S9m7 = this.A0J;
                    if (l7 != null) {
                        C56474S9m.A00(c56474S9m7, l7, i);
                    } else {
                        c56474S9m7.A04(i);
                    }
                    Long l8 = tg9.A0B;
                    C56474S9m c56474S9m8 = this.A04;
                    if (l8 != null) {
                        C56474S9m.A00(c56474S9m8, l8, i);
                    } else {
                        c56474S9m8.A04(i);
                    }
                    Long l9 = tg9.A0D;
                    C56474S9m c56474S9m9 = this.A06;
                    if (l9 != null) {
                        C56474S9m.A00(c56474S9m9, l9, i);
                    } else {
                        c56474S9m9.A04(i);
                    }
                    String str2 = tg9.A0U;
                    C56478S9q c56478S9q = this.A0Y;
                    if (str2 != null) {
                        c56478S9q.A04(i);
                        C58354TBg.A00(this.A0Y, str2, i);
                    } else {
                        c56478S9q.A05(i);
                    }
                    Integer num = tg9.A04;
                    C56475S9n c56475S9n = this.A0Q;
                    if (num != null) {
                        C56475S9n.A00(c56475S9n, num, i);
                    } else {
                        c56475S9n.A04(i);
                    }
                    Long l10 = tg9.A0H;
                    C56474S9m c56474S9m10 = this.A0A;
                    if (l10 != null) {
                        C56474S9m.A00(c56474S9m10, l10, i);
                    } else {
                        c56474S9m10.A04(i);
                    }
                    Long l11 = tg9.A0G;
                    C56474S9m c56474S9m11 = this.A09;
                    if (l11 != null) {
                        C56474S9m.A00(c56474S9m11, l11, i);
                    } else {
                        c56474S9m11.A04(i);
                    }
                    Long l12 = tg9.A0K;
                    C56474S9m c56474S9m12 = this.A0D;
                    if (l12 != null) {
                        C56474S9m.A00(c56474S9m12, l12, i);
                    } else {
                        c56474S9m12.A04(i);
                    }
                    Long l13 = tg9.A0J;
                    C56474S9m c56474S9m13 = this.A0C;
                    if (l13 != null) {
                        C56474S9m.A00(c56474S9m13, l13, i);
                    } else {
                        c56474S9m13.A04(i);
                    }
                    Boolean bool = tg9.A00;
                    C56473S9l c56473S9l = this.A0M;
                    if (bool != null) {
                        c56473S9l.A05(i, bool.booleanValue());
                    } else {
                        c56473S9l.A04(i);
                    }
                    Boolean bool2 = tg9.A02;
                    C56473S9l c56473S9l2 = this.A0O;
                    if (bool2 != null) {
                        c56473S9l2.A05(i, bool2.booleanValue());
                    } else {
                        c56473S9l2.A04(i);
                    }
                    Integer num2 = tg9.A05;
                    C56475S9n c56475S9n2 = this.A0R;
                    if (num2 != null) {
                        C56475S9n.A00(c56475S9n2, num2, i);
                    } else {
                        c56475S9n2.A04(i);
                    }
                    String str3 = tg9.A0T;
                    C56478S9q c56478S9q2 = this.A0X;
                    if (str3 != null) {
                        c56478S9q2.A04(i);
                        C58354TBg.A00(this.A0X, str3, i);
                    } else {
                        c56478S9q2.A05(i);
                    }
                    String str4 = tg9.A0Y;
                    C56478S9q c56478S9q3 = this.A0c;
                    if (str4 != null) {
                        c56478S9q3.A04(i);
                        C58354TBg.A00(this.A0c, str4, i);
                    } else {
                        c56478S9q3.A05(i);
                    }
                    Integer num3 = tg9.A03;
                    C56475S9n c56475S9n3 = this.A0P;
                    if (num3 != null) {
                        C56475S9n.A00(c56475S9n3, num3, i);
                    } else {
                        c56475S9n3.A04(i);
                    }
                    String str5 = tg9.A0a;
                    C56478S9q c56478S9q4 = this.A0e;
                    if (str5 != null) {
                        c56478S9q4.A04(i);
                        C58354TBg.A00(this.A0e, str5, i);
                    } else {
                        c56478S9q4.A05(i);
                    }
                    Integer num4 = tg9.A07;
                    C56475S9n c56475S9n4 = this.A0T;
                    if (num4 != null) {
                        C56475S9n.A00(c56475S9n4, num4, i);
                    } else {
                        c56475S9n4.A04(i);
                    }
                    String str6 = tg9.A0b;
                    C56478S9q c56478S9q5 = this.A0f;
                    if (str6 != null) {
                        c56478S9q5.A04(i);
                        C58354TBg.A00(this.A0f, str6, i);
                    } else {
                        c56478S9q5.A05(i);
                    }
                    Long l14 = tg9.A0S;
                    C56474S9m c56474S9m14 = this.A0L;
                    if (l14 != null) {
                        C56474S9m.A00(c56474S9m14, l14, i);
                    } else {
                        c56474S9m14.A04(i);
                    }
                    Long l15 = tg9.A0R;
                    C56474S9m c56474S9m15 = this.A0K;
                    if (l15 != null) {
                        C56474S9m.A00(c56474S9m15, l15, i);
                    } else {
                        c56474S9m15.A04(i);
                    }
                    String str7 = tg9.A0Z;
                    C56478S9q c56478S9q6 = this.A0d;
                    if (str7 != null) {
                        c56478S9q6.A04(i);
                        C58354TBg.A00(this.A0d, str7, i);
                    } else {
                        c56478S9q6.A05(i);
                    }
                    Long l16 = tg9.A08;
                    C56474S9m c56474S9m16 = this.A01;
                    if (l16 != null) {
                        C56474S9m.A00(c56474S9m16, l16, i);
                    } else {
                        c56474S9m16.A04(i);
                    }
                    Long l17 = tg9.A0I;
                    C56474S9m c56474S9m17 = this.A0B;
                    if (l17 != null) {
                        C56474S9m.A00(c56474S9m17, l17, i);
                    } else {
                        c56474S9m17.A04(i);
                    }
                    Long l18 = tg9.A0A;
                    C56474S9m c56474S9m18 = this.A03;
                    if (l18 != null) {
                        C56474S9m.A00(c56474S9m18, l18, i);
                    } else {
                        c56474S9m18.A04(i);
                    }
                    Long l19 = tg9.A09;
                    C56474S9m c56474S9m19 = this.A02;
                    if (l19 != null) {
                        C56474S9m.A00(c56474S9m19, l19, i);
                    } else {
                        c56474S9m19.A04(i);
                    }
                    String str8 = tg9.A0V;
                    C56478S9q c56478S9q7 = this.A0Z;
                    if (str8 != null) {
                        c56478S9q7.A04(i);
                        C58354TBg.A00(this.A0Z, str8, i);
                    } else {
                        c56478S9q7.A05(i);
                    }
                    String str9 = tg9.A0X;
                    C56478S9q c56478S9q8 = this.A0b;
                    if (str9 != null) {
                        c56478S9q8.A04(i);
                        C58354TBg.A00(this.A0b, str9, i);
                    } else {
                        c56478S9q8.A05(i);
                    }
                    String str10 = tg9.A0W;
                    C56478S9q c56478S9q9 = this.A0a;
                    if (str10 != null) {
                        c56478S9q9.A04(i);
                        C58354TBg.A00(this.A0a, str10, i);
                    } else {
                        c56478S9q9.A05(i);
                    }
                    Boolean bool3 = tg9.A01;
                    C56473S9l c56473S9l3 = this.A0N;
                    if (bool3 != null) {
                        c56473S9l3.A05(i, bool3.booleanValue());
                    } else {
                        c56473S9l3.A04(i);
                    }
                    Long l20 = tg9.A0C;
                    C56474S9m c56474S9m20 = this.A05;
                    if (l20 != null) {
                        C56474S9m.A00(c56474S9m20, l20, i);
                    } else {
                        c56474S9m20.A04(i);
                    }
                    Integer num5 = tg9.A06;
                    C56475S9n c56475S9n5 = this.A0S;
                    if (num5 != null) {
                        C56475S9n.A00(c56475S9n5, num5, i);
                    } else {
                        c56475S9n5.A04(i);
                    }
                    Long l21 = tg9.A0M;
                    C56474S9m c56474S9m21 = this.A0F;
                    if (l21 != null) {
                        C56474S9m.A00(c56474S9m21, l21, i);
                    } else {
                        c56474S9m21.A04(i);
                    }
                    int iA02 = this.A0V.A02(i);
                    InterfaceC60179UCj interfaceC60179UCj = (InterfaceC60179UCj) this.A0V.Aeb().get(0);
                    int iBMh = interfaceC60179UCj.BMh();
                    List list2 = tg9.A0d;
                    interfaceC60179UCj.D64(iBMh + list2.size());
                    C57184SiE c57184SiE = this.A0j;
                    S9X s9x = (S9X) interfaceC60179UCj;
                    c57184SiE.A00 = s9x;
                    ArrayList arrayListA00 = S9X.A00(s9x);
                    c57184SiE.A01 = AbstractC56225RyY.A0d(arrayListA00, 0);
                    c57184SiE.A02 = AbstractC56225RyY.A0d(arrayListA00, 1);
                    c57184SiE.A05 = arrayListA00;
                    for (int i2 = 0; i2 < list2.size(); i2++) {
                        if (list2.get(i2) != null) {
                            C58431TFc c58431TFc = (C58431TFc) list2.get(i2);
                            int i3 = i2 + iA02;
                            c57184SiE.A00.A02(i3);
                            String str11 = c58431TFc.A00;
                            C56478S9q c56478S9q10 = c57184SiE.A01;
                            if (str11 != null) {
                                c56478S9q10.A04(i3);
                                C58354TBg.A00(c57184SiE.A01, str11, i3);
                            } else {
                                c56478S9q10.A05(i3);
                            }
                            String str12 = c58431TFc.A01;
                            if (str12 != null) {
                                c57184SiE.A02.A04(i3);
                                C58354TBg.A00(c57184SiE.A02, str12, i3);
                            } else {
                                c57184SiE.A02.A05(i3);
                            }
                        } else {
                            int i4 = i2 + iA02;
                            while (i4 >= AbstractC56226RyZ.A0M(s9x.A02)) {
                                S9X.A01(s9x);
                            }
                            AbstractC58549TNi.A01(i4, s9x.A02);
                        }
                    }
                    C56476S9o c56476S9o = this.A0V;
                    int size2 = list2.size();
                    int i5 = (i + 1) * 4;
                    c56476S9o.A06.putInt(i5, c56476S9o.A06.getInt(i5) + size2);
                    int iA022 = this.A0U.A02(i);
                    InterfaceC60179UCj interfaceC60179UCj2 = (InterfaceC60179UCj) this.A0U.Aeb().get(0);
                    int iBMh2 = interfaceC60179UCj2.BMh();
                    List list3 = tg9.A0c;
                    interfaceC60179UCj2.D64(iBMh2 + list3.size());
                    C57270Sk3 c57270Sk3 = this.A0i;
                    S9X s9x2 = (S9X) interfaceC60179UCj2;
                    c57270Sk3.A00(s9x2);
                    for (int i6 = 0; i6 < list3.size(); i6++) {
                        if (list3.get(i6) != null) {
                            list3.get(i6);
                            c57270Sk3.A00.A02(i6 + iA022);
                            throw AnonymousClass001.A0R("mTimestamp");
                        }
                        int i7 = i6 + iA022;
                        while (i7 >= AbstractC56226RyZ.A0M(s9x2.A02)) {
                            S9X.A01(s9x2);
                        }
                        AbstractC58549TNi.A01(i7, s9x2.A02);
                    }
                    C56476S9o c56476S9o2 = this.A0U;
                    int size3 = list3.size();
                    c56476S9o2.A06.putInt(i5, c56476S9o2.A06.getInt(i5) + size3);
                }
                c58574TVu2.A0B(c56479S9r);
            } catch (C56839SYc e) {
                e = e;
                c58574TVu = this.A0h;
                sbA0k = AnonymousClass001.A0k();
                str = "RequestResponseInfo: ";
                C58574TVu.A06(c58574TVu, str, sbA0k, e);
                list.clear();
            } catch (IOException e2) {
                e = e2;
                c58574TVu = this.A0h;
                sbA0k = AnonymousClass001.A0k();
                str = "RequestResponseInfo:IOException: ";
                C58574TVu.A06(c58574TVu, str, sbA0k, e);
                list.clear();
            }
            list.clear();
        }
    }
}

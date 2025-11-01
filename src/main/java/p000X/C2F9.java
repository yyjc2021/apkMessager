package p000X;

import android.content.ContentResolver;
import android.net.Uri;
import android.util.Pair;
import dalvik.annotation.optimization.NeverInline;
import java.io.Closeable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.2F9 */
/* loaded from: classes2.dex */
public final class C2F9 {
    public Map A00;
    public Map A01;
    public Map A02;
    public final long A03;
    public final C89894Hg A04;
    public final C4GP A05;
    public final InterfaceC90594Kq A06;
    public final InterfaceC872143w A07;
    public final Set A08;
    public final C0K4 A09;
    public final C0K4 A0A;
    public final C0K4 A0B;
    public final C0K4 A0C;
    public final C0K4 A0D;
    public final C0K4 A0E;
    public final C0K4 A0F;
    public final C0K4 A0G;
    public final C0K4 A0H;
    public final C0K4 A0I;
    public final C0K4 A0J;
    public final C0K4 A0K;
    public final C0K4 A0L;
    public final C0K4 A0M;
    public final C0K4 A0N;
    public final C0K4 A0O;
    public final C0K4 A0P;
    public final boolean A0Q;
    public final boolean A0R;
    public final boolean A0S;
    public final ContentResolver A0T;
    public final EnumC48592Cb A0U;
    public final C0K4 A0V;
    public final boolean A0W;
    public final boolean A0X;
    public final boolean A0Y;

    public C2F9(ContentResolver contentResolver, EnumC48592Cb enumC48592Cb, C89894Hg c89894Hg, C4GP c4gp, InterfaceC90594Kq interfaceC90594Kq, InterfaceC872143w interfaceC872143w, Set set, long j, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        C24750yX.A0G(contentResolver, 1);
        C24750yX.A0G(c4gp, 3);
        C24750yX.A0G(enumC48592Cb, 6);
        this.A0T = contentResolver;
        this.A04 = c89894Hg;
        this.A05 = c4gp;
        this.A0X = z;
        this.A06 = interfaceC90594Kq;
        this.A0U = enumC48592Cb;
        this.A0Y = z2;
        this.A0S = z3;
        this.A0W = z4;
        this.A07 = interfaceC872143w;
        this.A08 = set;
        this.A03 = j;
        this.A0Q = z5;
        this.A0R = z6;
        this.A02 = new LinkedHashMap();
        this.A00 = new LinkedHashMap();
        this.A01 = new LinkedHashMap();
        this.A0M = AnonymousClass016.A01(new C61772r7(this, 45));
        this.A0H = AnonymousClass016.A01(new C61772r7(this, 39));
        this.A0F = AnonymousClass016.A01(new C61772r7(this, 37));
        this.A0N = AnonymousClass016.A01(new C61772r7(this, 46));
        this.A0B = AnonymousClass016.A01(new C61772r7(this, 33));
        this.A0O = AnonymousClass016.A01(new C61772r7(this, 47));
        this.A0C = AnonymousClass016.A01(new C61772r7(this, 34));
        this.A0I = AnonymousClass016.A01(new C61772r7(this, 40));
        this.A0A = AnonymousClass016.A01(new C61772r7(this, 32));
        this.A09 = AnonymousClass016.A01(new C61772r7(this, 31));
        this.A0J = AnonymousClass016.A01(new C61772r7(this, 41));
        this.A0L = AnonymousClass016.A01(new C61772r7(this, 44));
        this.A0G = AnonymousClass016.A01(new C61772r7(this, 38));
        this.A0V = AnonymousClass016.A01(new C61772r7(this, 43));
        this.A0P = AnonymousClass016.A01(new C61772r7(this, 48));
        this.A0K = AnonymousClass016.A01(new C61772r7(this, 42));
        this.A0E = AnonymousClass016.A01(new C61772r7(this, 36));
        this.A0D = AnonymousClass016.A01(new C61772r7(this, 35));
    }

    public static final C50482Kh A00(C2F9 c2f9, InterfaceC88784By interfaceC88784By) {
        InterfaceC90384Js interfaceC90384Js;
        C4KP c4kp;
        C50452Kd c50452Kd;
        InterfaceC90384Js interfaceC90384Js2;
        C4KP c4kp2;
        C50452Kd c50452Kd2;
        if (c2f9.A0W) {
            if (C2B6.A00().Bc3()) {
                C2B6.A03("ProducerSequenceFactory#newDiskCacheSequence");
                try {
                    if (c2f9.A0S) {
                        C89894Hg c89894Hg = c2f9.A04;
                        C71623Qx c71623QxA07 = c89894Hg.A07(interfaceC88784By);
                        interfaceC90384Js = c89894Hg.A06;
                        c4kp = c89894Hg.A07;
                        c50452Kd = new InterfaceC88784By(interfaceC90384Js, c4kp, c71623QxA07) { // from class: X.2Kd
                            public final InterfaceC90384Js A00;
                            public final C4KP A01;
                            public final InterfaceC88784By A02;

                            public C50452Kd(InterfaceC90384Js interfaceC90384Js3, C4KP c4kp3, InterfaceC88784By c71623QxA072) {
                                this.A00 = interfaceC90384Js3;
                                this.A01 = c4kp3;
                                this.A02 = c71623QxA072;
                            }

                            @Override // p000X.InterfaceC88784By
                            public void CjS(InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
                                C24750yX.A0G(interfaceC877346o, 0);
                                C24750yX.A0G(c4Hb, 1);
                                C46J c46j = (C46J) c4Hb;
                                if (c46j.A06.mValue >= EnumC49242Fa.DISK_CACHE.mValue) {
                                    c4Hb.CkD("disk", "nil-result_write");
                                    interfaceC877346o.CHQ(null, 1);
                                } else {
                                    if ((c46j.A07.A00 & 32) == 0) {
                                        interfaceC877346o = new C870142y(this.A00, this.A01, interfaceC877346o, c4Hb);
                                    }
                                    this.A02.CjS(interfaceC877346o, c4Hb);
                                }
                            }
                        };
                    } else {
                        C89894Hg c89894Hg2 = c2f9.A04;
                        interfaceC90384Js3 = c89894Hg2.A06;
                        c4kp3 = c89894Hg2.A07;
                        c50452Kd = new InterfaceC88784By(interfaceC90384Js3, c4kp3, interfaceC88784By) { // from class: X.2Kd
                            public final InterfaceC90384Js A00;
                            public final C4KP A01;
                            public final InterfaceC88784By A02;

                            public C50452Kd(InterfaceC90384Js interfaceC90384Js3, C4KP c4kp3, InterfaceC88784By interfaceC88784By2) {
                                this.A00 = interfaceC90384Js3;
                                this.A01 = c4kp3;
                                this.A02 = interfaceC88784By2;
                            }

                            @Override // p000X.InterfaceC88784By
                            public void CjS(InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
                                C24750yX.A0G(interfaceC877346o, 0);
                                C24750yX.A0G(c4Hb, 1);
                                C46J c46j = (C46J) c4Hb;
                                if (c46j.A06.mValue >= EnumC49242Fa.DISK_CACHE.mValue) {
                                    c4Hb.CkD("disk", "nil-result_write");
                                    interfaceC877346o.CHQ(null, 1);
                                } else {
                                    if ((c46j.A07.A00 & 32) == 0) {
                                        interfaceC877346o = new C870142y(this.A00, this.A01, interfaceC877346o, c4Hb);
                                    }
                                    this.A02.CjS(interfaceC877346o, c4Hb);
                                }
                            }
                        };
                    }
                    interfaceC88784By2 = new C50462Ke(interfaceC90384Js3, c4kp3, c50452Kd);
                } finally {
                    C2B6.A02();
                }
            } else {
                boolean z = c2f9.A0S;
                C89894Hg c89894Hg3 = c2f9.A04;
                if (z) {
                    C71623Qx c71623QxA072 = c89894Hg3.A07(interfaceC88784By2);
                    interfaceC90384Js2 = c89894Hg3.A06;
                    c4kp2 = c89894Hg3.A07;
                    c50452Kd2 = new InterfaceC88784By(interfaceC90384Js2, c4kp2, c71623QxA072) { // from class: X.2Kd
                        public final InterfaceC90384Js A00;
                        public final C4KP A01;
                        public final InterfaceC88784By A02;

                        public C50452Kd(InterfaceC90384Js interfaceC90384Js22, C4KP c4kp22, InterfaceC88784By c71623QxA0722) {
                            this.A00 = interfaceC90384Js22;
                            this.A01 = c4kp22;
                            this.A02 = c71623QxA0722;
                        }

                        @Override // p000X.InterfaceC88784By
                        public void CjS(InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
                            C24750yX.A0G(interfaceC877346o, 0);
                            C24750yX.A0G(c4Hb, 1);
                            C46J c46j = (C46J) c4Hb;
                            if (c46j.A06.mValue >= EnumC49242Fa.DISK_CACHE.mValue) {
                                c4Hb.CkD("disk", "nil-result_write");
                                interfaceC877346o.CHQ(null, 1);
                            } else {
                                if ((c46j.A07.A00 & 32) == 0) {
                                    interfaceC877346o = new C870142y(this.A00, this.A01, interfaceC877346o, c4Hb);
                                }
                                this.A02.CjS(interfaceC877346o, c4Hb);
                            }
                        }
                    };
                } else {
                    interfaceC90384Js22 = c89894Hg3.A06;
                    c4kp22 = c89894Hg3.A07;
                    c50452Kd2 = new InterfaceC88784By(interfaceC90384Js22, c4kp22, interfaceC88784By2) { // from class: X.2Kd
                        public final InterfaceC90384Js A00;
                        public final C4KP A01;
                        public final InterfaceC88784By A02;

                        public C50452Kd(InterfaceC90384Js interfaceC90384Js22, C4KP c4kp22, InterfaceC88784By interfaceC88784By2) {
                            this.A00 = interfaceC90384Js22;
                            this.A01 = c4kp22;
                            this.A02 = interfaceC88784By2;
                        }

                        @Override // p000X.InterfaceC88784By
                        public void CjS(InterfaceC877346o interfaceC877346o, C4Hb c4Hb) {
                            C24750yX.A0G(interfaceC877346o, 0);
                            C24750yX.A0G(c4Hb, 1);
                            C46J c46j = (C46J) c4Hb;
                            if (c46j.A06.mValue >= EnumC49242Fa.DISK_CACHE.mValue) {
                                c4Hb.CkD("disk", "nil-result_write");
                                interfaceC877346o.CHQ(null, 1);
                            } else {
                                if ((c46j.A07.A00 & 32) == 0) {
                                    interfaceC877346o = new C870142y(this.A00, this.A01, interfaceC877346o, c4Hb);
                                }
                                this.A02.CjS(interfaceC877346o, c4Hb);
                            }
                        }
                    };
                }
                interfaceC88784By2 = new C50462Ke(interfaceC90384Js22, c4kp22, c50452Kd2);
            }
        }
        C89894Hg c89894Hg4 = c2f9.A04;
        InterfaceC88784By interfaceC88784ByA0B = c89894Hg4.A0B(interfaceC88784By2);
        return new AbstractC90374Jr(c89894Hg4.A07, c89894Hg4.A0A, interfaceC88784ByA0B, c89894Hg4.A0C) { // from class: X.2Kh
            public final C4KP A00;

            public C50482Kh(C4KP c4kp3, C44S c44s, InterfaceC88784By interfaceC88784ByA0B2, boolean z2) {
                super(c44s, interfaceC88784ByA0B2, "EncodedCacheKeyMultiplexProducer", "multiplex_enc_cnt", z2);
                this.A00 = c4kp3;
            }

            @Override // p000X.AbstractC90374Jr
            public /* bridge */ /* synthetic */ Pair A00(C4Hb c4Hb) {
                C46J c46j = (C46J) c4Hb;
                return Pair.create(this.A00.Am0(c46j.A07, c46j.A08), c46j.A06);
            }

            @Override // p000X.AbstractC90374Jr
            public /* bridge */ /* synthetic */ Closeable A01(Closeable closeable) {
                C2CF c2cf = (C2CF) closeable;
                if (c2cf != null) {
                    return C2CF.A01(c2cf);
                }
                return null;
            }
        };
    }

    @NeverInline
    private final InterfaceC88784By A01() {
        return (InterfaceC88784By) this.A0V.getValue();
    }

    public static final InterfaceC88784By A02(C2F9 c2f9, InterfaceC88784By interfaceC88784By) {
        C89894Hg c89894Hg = c2f9.A04;
        InterfaceC88864Cj interfaceC88864Cj = c89894Hg.A08;
        C4KP c4kp = c89894Hg.A07;
        return new C50582Ks(c4kp, interfaceC88864Cj, c89894Hg.A0C(new C50552Ko(c4kp, c89894Hg.A0A, new C50542Kn(c4kp, interfaceC88864Cj, interfaceC88784By)), c2f9.A06));
    }

    @NeverInline
    public static final InterfaceC88784By A03(C2F9 c2f9, InterfaceC88784By interfaceC88784By) {
        C89894Hg c89894Hg = c2f9.A04;
        Executor executorAVK = c89894Hg.A09.AVK();
        return A04(c2f9, interfaceC88784By, new InterfaceC165327nm[]{new C1078154j(c89894Hg.A00, c89894Hg.A0B, executorAVK)});
    }

    public static final InterfaceC88784By A04(C2F9 c2f9, InterfaceC88784By interfaceC88784By, InterfaceC165327nm[] interfaceC165327nmArr) {
        C50492Ki c50492Ki = new C50492Ki(A00(c2f9, interfaceC88784By));
        C89894Hg c89894Hg = c2f9.A04;
        InterfaceC872143w interfaceC872143w = c2f9.A07;
        return c2f9.A08(new C1078454m(c89894Hg.A0D(new C1078354l(interfaceC165327nmArr), interfaceC872143w, true), new C1078254k(c89894Hg.A0D(c50492Ki, interfaceC872143w, true), c89894Hg.A09.AVG(), c2f9.A03)));
    }

    private final synchronized InterfaceC88784By A05(InterfaceC88784By interfaceC88784By) {
        InterfaceC88784By interfaceC88784By2;
        Map map = this.A01;
        InterfaceC88784By interfaceC88784By3 = (InterfaceC88784By) map.get(interfaceC88784By);
        interfaceC88784By2 = interfaceC88784By3;
        if (interfaceC88784By3 == null) {
            C89894Hg c89894Hg = this.A04;
            int i = c89894Hg.A05;
            int i2 = c89894Hg.A04;
            boolean z = c89894Hg.A01;
            C71603Qv c71603Qv = new C71603Qv();
            C18N.A1T(i <= i2);
            C0CO.A02(interfaceC88784By);
            c71603Qv.A02 = interfaceC88784By;
            c71603Qv.A01 = i;
            c71603Qv.A00 = i2;
            c71603Qv.A03 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            map.put(interfaceC88784By, c71603Qv);
            interfaceC88784By2 = c71603Qv;
        }
        return interfaceC88784By2;
    }

    @NeverInline
    private final synchronized InterfaceC88784By A06(InterfaceC88784By interfaceC88784By) {
        InterfaceC88784By interfaceC88784ByA08;
        Map map = this.A02;
        interfaceC88784ByA08 = (InterfaceC88784By) map.get(interfaceC88784By);
        if (interfaceC88784ByA08 == null) {
            C89894Hg c89894Hg = this.A04;
            interfaceC88784ByA08 = c89894Hg.A08(c89894Hg.A09(interfaceC88784By));
            map.put(interfaceC88784By, interfaceC88784ByA08);
        }
        return interfaceC88784ByA08;
    }

    /* JADX WARN: Code restructure failed: missing block: B:117:0x0069, code lost:
    
        if (r11.A03() != false) goto L118;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final InterfaceC88784By A07(C2CD c2cd) {
        InterfaceC88784By interfaceC88784ByA01;
        C0K4 c0k4;
        if (!C2B6.A00().Bc3()) {
            Uri uri = c2cd.A05;
            C24750yX.A0C(uri);
            int i = c2cd.A04;
            if (i != 0) {
                switch (i) {
                    case 2:
                        break;
                    case 3:
                        if (!c2cd.A03()) {
                            c0k4 = this.A0J;
                            break;
                        }
                        return A01();
                    case 4:
                        if (!c2cd.A03()) {
                            String type = this.A0T.getType(uri);
                            if (type != null && C24750yX.A0W("video/", 1, type)) {
                                c0k4 = this.A0L;
                                break;
                            } else {
                                c0k4 = this.A0G;
                                break;
                            }
                        }
                        return A01();
                    case 5:
                        c0k4 = this.A0E;
                        break;
                    case 6:
                        c0k4 = this.A0K;
                        break;
                    case 7:
                        c0k4 = this.A0D;
                        break;
                    case 8:
                        c0k4 = this.A0P;
                        break;
                    default:
                        Set set = this.A08;
                        if (set != null) {
                            Iterator it = set.iterator();
                            while (it.hasNext()) {
                                InterfaceC88784By interfaceC88784ByA00 = ((C2F7) it.next()).A00(this.A04, this, this.A06, c2cd);
                                if (interfaceC88784ByA00 != null) {
                                    return interfaceC88784ByA00;
                                }
                            }
                        }
                        StringBuilder sbA0n = AnonymousClass001.A0n("Unsupported uri scheme! Uri is: <");
                        sbA0n.append(AbstractC93854aO.A00(uri));
                        sbA0n.append("> ");
                        sbA0n.append(set != null ? Integer.valueOf(set.size()) : null);
                        throw AnonymousClass001.A0M(" custom factories", sbA0n);
                }
            } else {
                c0k4 = this.A0N;
            }
            return (InterfaceC88784By) c0k4.getValue();
        }
        C2B6.A03("ProducerSequenceFactory#getBasicDecodedImageSequence");
        try {
            Uri uri2 = c2cd.A05;
            C24750yX.A0C(uri2);
            int i2 = c2cd.A04;
            if (i2 != 0) {
                switch (i2) {
                    case 2:
                        if (!c2cd.A03()) {
                            interfaceC88784ByA01 = (InterfaceC88784By) this.A0L.getValue();
                            break;
                        } else {
                            interfaceC88784ByA01 = A01();
                            break;
                        }
                    case 3:
                        if (!c2cd.A03()) {
                            interfaceC88784ByA01 = (InterfaceC88784By) this.A0J.getValue();
                            break;
                        } else {
                            interfaceC88784ByA01 = A01();
                            break;
                        }
                    case 4:
                        if (!c2cd.A03()) {
                            String type2 = this.A0T.getType(uri2);
                            if (type2 != null && C24750yX.A0W("video/", 1, type2)) {
                                interfaceC88784ByA01 = (InterfaceC88784By) this.A0L.getValue();
                                break;
                            } else {
                                interfaceC88784ByA01 = (InterfaceC88784By) this.A0G.getValue();
                                break;
                            }
                        } else {
                            interfaceC88784ByA01 = A01();
                            break;
                        }
                        break;
                    case 5:
                        interfaceC88784ByA01 = (InterfaceC88784By) this.A0E.getValue();
                        break;
                    case 6:
                        interfaceC88784ByA01 = (InterfaceC88784By) this.A0K.getValue();
                        break;
                    case 7:
                        interfaceC88784ByA01 = (InterfaceC88784By) this.A0D.getValue();
                        break;
                    case 8:
                        interfaceC88784ByA01 = (InterfaceC88784By) this.A0P.getValue();
                        break;
                    default:
                        Set set2 = this.A08;
                        if (set2 != null) {
                            Iterator it2 = set2.iterator();
                            while (it2.hasNext()) {
                                interfaceC88784ByA01 = ((C2F7) it2.next()).A00(this.A04, this, this.A06, c2cd);
                                if (interfaceC88784ByA01 != null) {
                                    break;
                                }
                            }
                        }
                        StringBuilder sbA0n2 = AnonymousClass001.A0n("Unsupported uri scheme! Uri is: <");
                        sbA0n2.append(AbstractC93854aO.A00(uri2));
                        sbA0n2.append("> ");
                        sbA0n2.append(set2 != null ? Integer.valueOf(set2.size()) : null);
                        throw AnonymousClass001.A0M(" custom factories", sbA0n2);
                }
            } else {
                interfaceC88784ByA01 = (InterfaceC88784By) this.A0N.getValue();
            }
            return interfaceC88784ByA01;
        } finally {
            C2B6.A02();
        }
    }

    public final InterfaceC88784By A08(InterfaceC88784By interfaceC88784By) {
        C24750yX.A0G(interfaceC88784By, 0);
        if (!C2B6.A00().Bc3()) {
            return A02(this, this.A04.A00(interfaceC88784By));
        }
        C2B6.A03("ProducerSequenceFactory#newBitmapCacheGetToDecodeSequence");
        try {
            return A02(this, this.A04.A00(interfaceC88784By));
        } finally {
            C2B6.A02();
        }
    }

    public final InterfaceC88784By A09(C2CD c2cd) {
        InterfaceC88784By c82703sY;
        InterfaceC88784By interfaceC88784ByA07 = A07(c2cd);
        if (this.A0Y) {
            interfaceC88784ByA07 = A05(interfaceC88784ByA07);
        }
        synchronized (this) {
            Map map = this.A00;
            c82703sY = (InterfaceC88784By) map.get(interfaceC88784ByA07);
            if (c82703sY == null) {
                c82703sY = new C82703sY(interfaceC88784ByA07);
                map.put(interfaceC88784ByA07, c82703sY);
            }
        }
        return c82703sY;
    }

    public final InterfaceC88784By A0A(C2CD c2cd) {
        InterfaceC88784By interfaceC88784ByA07;
        if (C2B6.A00().Bc3()) {
            C2B6.A03("ProducerSequenceFactory#getDecodedImageProducerSequence");
            try {
                interfaceC88784ByA07 = A07(c2cd);
                if (c2cd.A0F != null) {
                    interfaceC88784ByA07 = A06(interfaceC88784ByA07);
                }
                if (this.A0Y) {
                    interfaceC88784ByA07 = A05(interfaceC88784ByA07);
                }
            } finally {
                C2B6.A02();
            }
        } else {
            interfaceC88784ByA07 = A07(c2cd);
            if (c2cd.A0F != null) {
                interfaceC88784ByA07 = A06(interfaceC88784ByA07);
            }
            if (this.A0Y) {
                return A05(interfaceC88784ByA07);
            }
        }
        return interfaceC88784ByA07;
    }

    public final InterfaceC88784By A0B(C2CD c2cd) {
        C0K4 c0k4;
        AbstractC93854aO.A01(c2cd);
        int i = c2cd.A04;
        if (i == 0) {
            c0k4 = this.A0O;
        } else {
            if (i != 2 && i != 3) {
                Uri uri = c2cd.A05;
                C24750yX.A0C(uri);
                throw AbstractC10760Rg.A04("Unsupported uri scheme for encoded image fetch! Uri is: ", AbstractC93854aO.A00(uri));
            }
            c0k4 = this.A0I;
        }
        Object value = c0k4.getValue();
        C24750yX.A0C(value);
        return (InterfaceC88784By) value;
    }

    public final synchronized C50502Kj A0C(C4GP c4gp) {
        C50502Kj c50502KjA0D;
        C24750yX.A0G(c4gp, 0);
        if (C2B6.A00().Bc3()) {
            C2B6.A03("ProducerSequenceFactory#createCommonNetworkFetchToEncodedMemorySequence");
            try {
                C89894Hg c89894Hg = this.A04;
                c50502KjA0D = c89894Hg.A0D(new C50492Ki(A00(this, c89894Hg.A0A(c4gp))), this.A07, this.A0X && this.A0U != EnumC48592Cb.A04);
            } finally {
                C2B6.A02();
            }
        } else {
            C89894Hg c89894Hg2 = this.A04;
            c50502KjA0D = c89894Hg2.A0D(new C50492Ki(A00(this, c89894Hg2.A0A(c4gp))), this.A07, this.A0X && this.A0U != EnumC48592Cb.A04);
        }
        return c50502KjA0D;
    }
}

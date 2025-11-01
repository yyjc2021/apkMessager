package p000X;

import java.util.HashSet;
import java.util.List;

/* renamed from: X.3mJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C79273mJ {
    public static final C79273mJ A00 = new C79273mJ();

    public static final int A00(EnumC34711eb enumC34711eb) {
        AbstractC79283mK abstractC79283mK = AbstractC79283mK.$redex_init_class;
        switch (enumC34711eb.ordinal()) {
            case 0:
                return 0;
            case 1:
            case 5:
            case 7:
            case 8:
            case 10:
            default:
                return 8;
            case 2:
            case 3:
                return 7;
            case 4:
                return 5;
            case 6:
            case 15:
                return 3;
            case 9:
                return 6;
            case 11:
                return 1;
            case 12:
            case 14:
                return 4;
            case 13:
                return 2;
        }
    }

    public static final int A01(EnumC34711eb enumC34711eb) {
        AbstractC79283mK abstractC79283mK = AbstractC79283mK.$redex_init_class;
        switch (enumC34711eb.ordinal()) {
            case 0:
                return 0;
            case 1:
            case 5:
            case 7:
            case 8:
            case 10:
            default:
                return 8;
            case 2:
            case 3:
                return 7;
            case 4:
                return 5;
            case 6:
            case 15:
                return 3;
            case 9:
                return 6;
            case 11:
                return 1;
            case 12:
            case 14:
                return 4;
            case 13:
                return 2;
        }
    }

    public static final int A02(EnumC34711eb enumC34711eb) {
        AbstractC79283mK abstractC79283mK = AbstractC79283mK.$redex_init_class;
        switch (enumC34711eb.ordinal()) {
            case 0:
                return 0;
            case 1:
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
            default:
                return 7;
            case 2:
            case 3:
                return 5;
            case 4:
                return 4;
            case 6:
            case 15:
                return 6;
            case 11:
                return 1;
            case 12:
            case 14:
                return 3;
            case 13:
                return 2;
        }
    }

    public static final int A03(EnumC34711eb enumC34711eb) {
        AbstractC79283mK abstractC79283mK = AbstractC79283mK.$redex_init_class;
        switch (enumC34711eb.ordinal()) {
            case 0:
                return 0;
            case 1:
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
            default:
                return 8;
            case 2:
            case 3:
                return 7;
            case 4:
                return 6;
            case 6:
                return 4;
            case 11:
                return 1;
            case 12:
            case 14:
                return 5;
            case 13:
                return 2;
            case 15:
                return 3;
        }
    }

    public static final int A04(EnumC34711eb enumC34711eb) {
        AbstractC79283mK abstractC79283mK = AbstractC79283mK.$redex_init_class;
        switch (enumC34711eb.ordinal()) {
            case 0:
                return 0;
            case 1:
            case 5:
            case 7:
            case 8:
            case 10:
            default:
                return 9;
            case 2:
            case 3:
                return 8;
            case 4:
                return 6;
            case 6:
                return 4;
            case 9:
                return 7;
            case 11:
                return 1;
            case 12:
            case 14:
                return 5;
            case 13:
                return 2;
            case 15:
                return 3;
        }
    }

    public final List A05(EnumC34711eb enumC34711eb, Boolean bool, Iterable iterable, boolean z) {
        int iA0E;
        List listA1H;
        int i;
        C02M.A05("MessengerPriorityTabOrderGenerator.filterAndOrderTabList", -2097489849);
        try {
            if (AbstractC12100Xa.A0E(iterable) <= 2) {
                listA1H = AbstractC12100Xa.A0m(iterable);
                i = -2032850868;
            } else {
                HashSet hashSetA0h = AbstractC12100Xa.A0h(iterable);
                EnumC34711eb enumC34711eb2 = EnumC34711eb.A0A;
                hashSetA0h.remove(enumC34711eb2);
                hashSetA0h.remove(EnumC34711eb.A02);
                hashSetA0h.remove(EnumC34711eb.A07);
                if (hashSetA0h.size() < 1) {
                    throw AnonymousClass001.A0T("Enable at least one TabType Beside INBOX and AI");
                }
                if (z) {
                    iA0E = AbstractC12100Xa.A0E(iterable);
                    if (iA0E > 5) {
                        iA0E = 5;
                    }
                } else {
                    iA0E = 5;
                    if (AbstractC12100Xa.A0E(iterable) < 5) {
                        iA0E = 3;
                    }
                }
                if (iA0E == 3) {
                    List listA0n = AbstractC12100Xa.A0n(hashSetA0h);
                    if (listA0n.size() > 1) {
                        C0VB.A02(listA0n, new C4NA(bool, 1));
                    }
                    listA1H = AbstractC16250gj.A1H(enumC34711eb2, enumC34711eb, (EnumC34711eb) listA0n.get(0));
                } else if (z && iA0E == 4) {
                    List listA0n2 = AbstractC12100Xa.A0n(hashSetA0h);
                    if (listA0n2.size() > 1) {
                        C0VB.A02(listA0n2, new C4NA(bool, 2));
                    }
                    listA1H = AbstractC16250gj.A1H(enumC34711eb2, enumC34711eb, (EnumC34711eb) listA0n2.get(0), (EnumC34711eb) listA0n2.get(1));
                } else {
                    List listA0n3 = AbstractC12100Xa.A0n(hashSetA0h);
                    if (listA0n3.size() > 1) {
                        C0VB.A02(listA0n3, new C4NA(bool, 3));
                    }
                    listA1H = AbstractC16250gj.A1H(enumC34711eb2, (EnumC34711eb) listA0n3.get(0), enumC34711eb, (EnumC34711eb) listA0n3.get(1), (EnumC34711eb) listA0n3.get(2));
                }
                i = 295528654;
            }
            C02M.A00(i);
            return listA1H;
        } catch (Throwable th) {
            C02M.A00(-229422946);
            throw th;
        }
    }
}

package p000X;

import com.facebook.xapp.messaging.threadview.model.botresponse.AIImagineMediaInfo;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.6EI, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6EI {
    @NeverInline
    public static final CNW A00(InterfaceC164647mX interfaceC164647mX) {
        C24750yX.A0G(interfaceC164647mX, 0);
        if (interfaceC164647mX instanceof C5W2) {
            return CNW.TEXT;
        }
        if (interfaceC164647mX instanceof C113955Wf) {
            return CNW.XMA;
        }
        if (interfaceC164647mX instanceof C5WZ) {
            return CNW.IMAGE;
        }
        return null;
    }

    @NeverInline
    public static final EnumC142706lu A01(InterfaceC164647mX interfaceC164647mX) {
        BotResponseMetadata botResponseMetadata;
        if (interfaceC164647mX == null || (botResponseMetadata = (BotResponseMetadata) interfaceC164647mX.B09(C1299469t.A00)) == null) {
            return null;
        }
        return botResponseMetadata.A00;
    }

    public static final EnumC198319Ym A02(InterfaceC164647mX interfaceC164647mX) {
        BotResponseMetadata botResponseMetadata;
        if (interfaceC164647mX == null || (botResponseMetadata = (BotResponseMetadata) interfaceC164647mX.B09(C1299469t.A00)) == null) {
            return null;
        }
        return botResponseMetadata.A01;
    }

    @NeverInline
    public static final Long A03(InterfaceC164647mX interfaceC164647mX) {
        BotResponseMetadata botResponseMetadata;
        if (interfaceC164647mX == null || (botResponseMetadata = (BotResponseMetadata) interfaceC164647mX.B09(C1299469t.A00)) == null) {
            return null;
        }
        return botResponseMetadata.A09;
    }

    public static final Long A04(InterfaceC164647mX interfaceC164647mX) {
        List listA08;
        AIImagineMediaInfo aIImagineMediaInfo;
        Long l;
        AIImagineMediaInfo aIImagineMediaInfo2;
        List listA082 = A08(interfaceC164647mX);
        Long l2 = (listA082 == null || (aIImagineMediaInfo2 = (AIImagineMediaInfo) AbstractC12100Xa.A0V(listA082)) == null) ? null : aIImagineMediaInfo2.A01;
        if (interfaceC164647mX instanceof C5WZ) {
            C5WZ c5wz = (C5WZ) interfaceC164647mX;
            ImmutableList immutableList = c5wz.A01;
            if (immutableList.size() > 1 && c5wz.A00 != null) {
                Iterator<E> it = immutableList.iterator();
                int i = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String str = ((Photo) it.next()).A0D;
                    Photo photo = c5wz.A00;
                    if (C24750yX.areEqual(str, photo != null ? photo.A0D : null)) {
                        if (i <= -1 || (listA08 = A08(interfaceC164647mX)) == null || (aIImagineMediaInfo = (AIImagineMediaInfo) AbstractC12100Xa.A0a(listA08, i)) == null || (l = aIImagineMediaInfo.A01) == null) {
                            break;
                        }
                        return l;
                    }
                    i++;
                }
            }
        }
        return l2;
    }

    @NeverInline
    public static final String A05(InterfaceC164647mX interfaceC164647mX) {
        BotResponseMetadata botResponseMetadata;
        if (interfaceC164647mX == null || (botResponseMetadata = (BotResponseMetadata) interfaceC164647mX.B09(C1299469t.A00)) == null) {
            return null;
        }
        return botResponseMetadata.A0E;
    }

    public static final String A06(InterfaceC164647mX interfaceC164647mX) {
        BotResponseMetadata botResponseMetadata;
        if (interfaceC164647mX == null || (botResponseMetadata = (BotResponseMetadata) interfaceC164647mX.B09(C1299469t.A00)) == null) {
            return null;
        }
        return botResponseMetadata.A0G;
    }

    public static final String A07(InterfaceC164647mX interfaceC164647mX) {
        BotResponseMetadata botResponseMetadata;
        if (interfaceC164647mX == null || (botResponseMetadata = (BotResponseMetadata) interfaceC164647mX.B09(C1299469t.A00)) == null || botResponseMetadata.A03 == null) {
            return null;
        }
        return botResponseMetadata.A0E;
    }

    public static final List A08(InterfaceC164647mX interfaceC164647mX) {
        BotResponseMetadata botResponseMetadata;
        if (interfaceC164647mX == null || (botResponseMetadata = (BotResponseMetadata) interfaceC164647mX.B09(C1299469t.A00)) == null) {
            return null;
        }
        return botResponseMetadata.A0J;
    }

    public static final boolean A09(InterfaceC164647mX interfaceC164647mX) {
        return (interfaceC164647mX == null || interfaceC164647mX.B09(C1299469t.A00) == null) ? false : true;
    }

    public static final boolean A0A(InterfaceC164647mX interfaceC164647mX) {
        BotResponseMetadata botResponseMetadata;
        String str;
        return (interfaceC164647mX == null || (botResponseMetadata = (BotResponseMetadata) interfaceC164647mX.B09(C1299469t.A00)) == null || (str = botResponseMetadata.A0E) == null || AbstractC18130li.A0Q(str) || botResponseMetadata.A08 != C0RG.A00) ? false : true;
    }

    @NeverInline
    public static final boolean A0B(InterfaceC164647mX interfaceC164647mX) {
        List listA08;
        AIImagineMediaInfo aIImagineMediaInfo;
        return A0C(interfaceC164647mX) && (listA08 = A08(interfaceC164647mX)) != null && (aIImagineMediaInfo = (AIImagineMediaInfo) AbstractC12100Xa.A0V(listA08)) != null && aIImagineMediaInfo.A04;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean A0C(InterfaceC164647mX interfaceC164647mX) {
        if (!A0A(interfaceC164647mX) || !(interfaceC164647mX instanceof C5WZ)) {
            return false;
        }
        ImmutableList immutableList = ((C5WZ) interfaceC164647mX).A01;
        return (immutableList.isEmpty() || ((Photo) immutableList.get(0)).A0K) ? false : true;
    }

    public static final boolean A0D(InterfaceC164647mX interfaceC164647mX) {
        if ((A0A(interfaceC164647mX) && A01(interfaceC164647mX) == EnumC142706lu.IMAGINE) || A0E(interfaceC164647mX)) {
            return true;
        }
        return A0A(interfaceC164647mX) && A01(interfaceC164647mX) == EnumC142706lu.IMAGINE_RESTYLE;
    }

    public static final boolean A0E(InterfaceC164647mX interfaceC164647mX) {
        return A0A(interfaceC164647mX) && A01(interfaceC164647mX) == EnumC142706lu.MEMU;
    }

    public static final boolean A0F(InterfaceC164647mX interfaceC164647mX) {
        C186258ph c186258ph;
        if (interfaceC164647mX == null || (c186258ph = (C186258ph) interfaceC164647mX.B09(C131106Et.A00)) == null) {
            return false;
        }
        return c186258ph.A00;
    }

    public static final boolean A0G(InterfaceC164647mX interfaceC164647mX) {
        BotResponseMetadata botResponseMetadata;
        return interfaceC164647mX != null && (botResponseMetadata = (BotResponseMetadata) interfaceC164647mX.B09(C1299469t.A00)) != null && botResponseMetadata.A08 == C0RG.A01 && botResponseMetadata.A03 == null;
    }

    public static final boolean A0H(InterfaceC164647mX interfaceC164647mX) {
        C6EJ c6ej;
        C186288pk c186288pk;
        List list;
        C186318pn c186318pn;
        InterfaceC21909AcT interfaceC21909AcT = null;
        if (interfaceC164647mX != null && (c186288pk = (C186288pk) interfaceC164647mX.B09(C69U.A00)) != null && (list = (List) c186288pk.A00) != null && (c186318pn = (C186318pn) AbstractC12100Xa.A0V(list)) != null) {
            interfaceC21909AcT = (InterfaceC21909AcT) c186318pn.A01;
        }
        if (!(interfaceC21909AcT instanceof C6EJ) || (c6ej = (C6EJ) interfaceC21909AcT) == null) {
            return false;
        }
        return C24750yX.areEqual(c6ej.A02, "survey_platform_invite");
    }

    public static final boolean A0I(InterfaceC21908AcS interfaceC21908AcS, String str) {
        BotResponseMetadata botResponseMetadata;
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        C142746ly c142746ly = (C142746ly) c131016Ek.A01.A01.A00(C142746ly.A01);
        InterfaceC164647mX interfaceC164647mX = c142746ly != null ? c142746ly.A00 : null;
        InterfaceC164647mX interfaceC164647mX2 = c131016Ek.A00;
        if (C24750yX.areEqual(interfaceC164647mX, interfaceC164647mX2) && A0F(interfaceC164647mX2)) {
            return C24750yX.areEqual((interfaceC164647mX2 == null || (botResponseMetadata = (BotResponseMetadata) interfaceC164647mX2.B09(C1299469t.A00)) == null) ? null : botResponseMetadata.A0D, str) && !A0H(interfaceC164647mX2);
        }
        return false;
    }
}

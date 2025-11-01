package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.user.model.User;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.GSv */
/* loaded from: classes7.dex */
public final class C34447GSv {
    public FOI A00;
    public final C273418w A01;
    public final C273418w A02;

    public C34447GSv(FbUserSession fbUserSession, Context context) {
        C18P.A1I(context, fbUserSession);
        this.A01 = AbstractC93734aB.A0X();
        this.A02 = AbstractC29061Hl.A00(context, fbUserSession, 49244);
    }

    public static final FOI A00(ThreadKey threadKey, C34447GSv c34447GSv) {
        FOI foi = c34447GSv.A00;
        if (foi != null) {
            return foi;
        }
        if (threadKey != null) {
            if (threadKey.A12()) {
                return FOI.SECURE_OVER_WA_CANONICAL;
            }
            if (threadKey.A11()) {
                return FOI.SECURE_OVER_WA_GROUP;
            }
            if (threadKey.A1L()) {
                return FOI.GROUP_THREAD;
            }
            if (ThreadKey.A0k(threadKey)) {
                return FOI.DISAPPEARING_THREAD;
            }
            if (threadKey.A1Q()) {
                return FOI.STORY;
            }
            if (ThreadKey.A0q(threadKey)) {
                User userA02 = ((C1072752b) C273418w.A0D(c34447GSv.A02)).A02(threadKey);
                return (userA02 == null || !userA02.A0D()) ? FOI.CANONICAL_THREAD : FOI.PAGE;
            }
        }
        return FOI.EMPTY_THREAD;
    }

    public static final EU2 A01(FOX fox, EnumC32520FNw enumC32520FNw, ThreadKey threadKey, C34447GSv c34447GSv, String str) {
        EU2 eu2 = new EU2();
        ECH.A1D(A00(threadKey, c34447GSv), fox, eu2, Property.SYMBOL_Z_ORDER_SOURCE);
        AbstractC165607oQ.A1I(eu2, "source_owner", 0);
        eu2.A07(TraceFieldType.RequestID, str);
        eu2.A01(enumC32520FNw, "source_type");
        return eu2;
    }

    public static String A02(AbstractC09640Lv abstractC09640Lv, ThreadKey threadKey, Long l) {
        abstractC09640Lv.A07("id", A04(threadKey, l));
        return "id";
    }

    public static final String A03(ThreadKey threadKey, C34447GSv c34447GSv, EnumC32502FMu enumC32502FMu) {
        EnumC32502FMu enumC32502FMu2;
        String strName;
        if (enumC32502FMu != null && enumC32502FMu != EnumC32502FMu.A0I && (strName = enumC32502FMu.name()) != null) {
            return strName;
        }
        if (threadKey == null) {
            enumC32502FMu2 = EnumC32502FMu.A07;
        } else if (threadKey.A12()) {
            enumC32502FMu2 = EnumC32502FMu.A0E;
        } else if (threadKey.A11()) {
            enumC32502FMu2 = EnumC32502FMu.A0F;
        } else if (threadKey.A1L()) {
            enumC32502FMu2 = EnumC32502FMu.A08;
        } else if (ThreadKey.A0k(threadKey)) {
            enumC32502FMu2 = EnumC32502FMu.A06;
        } else if (threadKey.A1Q()) {
            enumC32502FMu2 = EnumC32502FMu.A0G;
        } else if (ThreadKey.A0q(threadKey)) {
            User userA02 = ((C1072752b) C273418w.A0D(c34447GSv.A02)).A02(threadKey);
            enumC32502FMu2 = (userA02 == null || !userA02.A0D()) ? EnumC32502FMu.A03 : EnumC32502FMu.A0C;
        } else {
            enumC32502FMu2 = EnumC32502FMu.A0I;
        }
        return enumC32502FMu2.name();
    }

    public static final String A04(ThreadKey threadKey, Long l) {
        String string;
        if (l != null && (string = l.toString()) != null) {
            return string;
        }
        if (threadKey != null) {
            String strA0g = C18O.A0g(threadKey);
            if (strA0g == null) {
                strA0g = "";
            }
            if (strA0g != null) {
                return strA0g;
            }
        }
        return "";
    }

    public static void A05(C0Ma c0Ma, ThreadKey threadKey, C34447GSv c34447GSv, EnumC32502FMu enumC32502FMu, String str) {
        c0Ma.A0B("other_user_id", Long.valueOf(Long.parseLong(str)));
        c0Ma.A0C(Property.SYMBOL_Z_ORDER_SOURCE, A03(threadKey, c34447GSv, enumC32502FMu));
    }

    public static void A06(C0Ma c0Ma, ThreadKey threadKey, C34447GSv c34447GSv, Enum r6) {
        c0Ma.A0C("entry_point", r6.name());
        c0Ma.A0C(Property.SYMBOL_Z_ORDER_SOURCE, A03(threadKey, c34447GSv, null));
        c0Ma.A0B("thread_id", Long.valueOf(threadKey.A0w()));
    }

    public final void A07(FOX fox, EnumC32520FNw enumC32520FNw, ThreadKey threadKey, Long l, String str, long j) {
        AbstractC93764aE.A0k(2, fox, str, enumC32520FNw);
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(this.A01), "ls_messenger_integrity_block_facebook_failed"), 76);
        if (C0JZ.A00(c56332fOA0I)) {
            ER0 er0 = new ER0();
            String strA02 = A02(er0, threadKey, l);
            C30520EQz c30520EQz = new C30520EQz();
            ECG.A1E(c30520EQz, strA02, j);
            ECJ.A0u(c56332fOA0I, A01(fox, enumC32520FNw, threadKey, this, str), er0, c30520EQz);
        }
    }

    public final void A08(FOX fox, EnumC32520FNw enumC32520FNw, ThreadKey threadKey, Long l, String str, long j) {
        AbstractC93764aE.A0k(2, fox, str, enumC32520FNw);
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(this.A01), C18M.A00(1504)), 77);
        if (C0JZ.A00(c56332fOA0I)) {
            ER2 er2 = new ER2();
            String strA02 = A02(er2, threadKey, l);
            ER1 er1 = new ER1();
            ECG.A1E(er1, strA02, j);
            ECJ.A0u(c56332fOA0I, A01(fox, enumC32520FNw, threadKey, this, str), er2, er1);
        }
    }

    public final void A09(FOX fox, EnumC32520FNw enumC32520FNw, ThreadKey threadKey, Long l, String str, long j) {
        AbstractC93764aE.A0k(2, fox, str, enumC32520FNw);
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(this.A01), "ls_messenger_integrity_unblock_facebook_failed"), 80);
        if (C0JZ.A00(c56332fOA0I)) {
            ER8 er8 = new ER8();
            String strA02 = A02(er8, threadKey, l);
            ER7 er7 = new ER7();
            ECG.A1E(er7, strA02, j);
            ECJ.A0u(c56332fOA0I, A01(fox, enumC32520FNw, threadKey, this, str), er8, er7);
        }
    }

    public final void A0A(FOX fox, EnumC32520FNw enumC32520FNw, ThreadKey threadKey, Long l, String str, long j) {
        AbstractC93764aE.A0k(2, fox, str, enumC32520FNw);
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(this.A01), C18M.A00(1507)), 81);
        if (C0JZ.A00(c56332fOA0I)) {
            ERA era = new ERA();
            String strA02 = A02(era, threadKey, l);
            ER9 er9 = new ER9();
            ECG.A1E(er9, strA02, j);
            ECJ.A0u(c56332fOA0I, A01(fox, enumC32520FNw, threadKey, this, str), era, er9);
        }
    }

    public final void A0B(EnumC32520FNw enumC32520FNw, ThreadKey threadKey, FNA fna, EnumC32502FMu enumC32502FMu, Long l, String str) {
        C24750yX.A0G(enumC32520FNw, 3);
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(this.A01), C18M.A00(1714)), 102);
        if (C0JZ.A00(c56332fOA0I)) {
            ECI.A1F(c56332fOA0I, fna);
            c56332fOA0I.A0C(Property.SYMBOL_Z_ORDER_SOURCE, A03(threadKey, this, enumC32502FMu));
            c56332fOA0I.A0C("other_user_id", str);
            c56332fOA0I.A0C("thread_id", A04(threadKey, l));
            c56332fOA0I.A0C("source_type", enumC32520FNw.name());
            c56332fOA0I.Beo();
        }
    }

    public final void A0C(EnumC32520FNw enumC32520FNw, ThreadKey threadKey, FNA fna, EnumC32502FMu enumC32502FMu, Long l, String str) {
        C24750yX.A0G(str, 1);
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(this.A01), C18M.A00(1715)), 103);
        if (C0JZ.A00(c56332fOA0I)) {
            ECI.A1F(c56332fOA0I, fna);
            c56332fOA0I.A0C("other_user_id", str);
            c56332fOA0I.A0C(Property.SYMBOL_Z_ORDER_SOURCE, A03(threadKey, this, enumC32502FMu));
            c56332fOA0I.A0C("thread_id", A04(threadKey, l));
            c56332fOA0I.A0C("source_type", enumC32520FNw.name());
            c56332fOA0I.Beo();
        }
    }

    public final void A0D(EnumC32520FNw enumC32520FNw, ThreadKey threadKey, FNA fna, EnumC32502FMu enumC32502FMu, Long l, String str, String str2) {
        C24750yX.A0G(str, 1);
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(this.A01), C18M.A00(1713)), 101);
        if (C0JZ.A00(c56332fOA0I)) {
            ECI.A1F(c56332fOA0I, fna);
            A05(c56332fOA0I, threadKey, this, enumC32502FMu, str);
            if (str2 == null) {
                str2 = "";
            }
            c56332fOA0I.A0C(TraceFieldType.RequestID, str2);
            ECJ.A0w(c56332fOA0I, enumC32520FNw, AbstractC93754aD.A0A(AbstractC18180ln.A0g(A04(threadKey, l))));
        }
    }

    public final void A0E(EnumC32520FNw enumC32520FNw, ThreadKey threadKey, FNA fna, EnumC32502FMu enumC32502FMu, Long l, String str, String str2) {
        C24750yX.A0G(str, 1);
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(this.A01), C18M.A00(1718)), 111);
        if (C0JZ.A00(c56332fOA0I)) {
            ECI.A1F(c56332fOA0I, fna);
            A05(c56332fOA0I, threadKey, this, enumC32502FMu, str);
            if (str2 == null) {
                str2 = "";
            }
            c56332fOA0I.A0C(TraceFieldType.RequestID, str2);
            ECJ.A0w(c56332fOA0I, enumC32520FNw, AbstractC93754aD.A0A(AbstractC18180ln.A0g(A04(threadKey, l))));
        }
    }

    public final void A0F(EnumC32520FNw enumC32520FNw, ThreadKey threadKey, FNA fna, EnumC32502FMu enumC32502FMu, Long l, String str, String str2, String str3) {
        C24750yX.A0G(str, 1);
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(this.A01), "messenger_integrity_block_messages_failed"), 100);
        if (C0JZ.A00(c56332fOA0I)) {
            ECI.A1F(c56332fOA0I, fna);
            A05(c56332fOA0I, threadKey, this, enumC32502FMu, str);
            if (str2 == null) {
                str2 = "";
            }
            c56332fOA0I.A0C(TraceFieldType.RequestID, str2);
            if (str3 == null) {
                str3 = "";
            }
            c56332fOA0I.A0C("failure_reason", str3);
            ECJ.A0w(c56332fOA0I, enumC32520FNw, AbstractC93754aD.A0A(AbstractC18180ln.A0g(A04(threadKey, l))));
        }
    }

    public final void A0G(EnumC32520FNw enumC32520FNw, ThreadKey threadKey, FNA fna, EnumC32502FMu enumC32502FMu, Long l, String str, String str2, String str3) {
        C24750yX.A0G(str, 1);
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(this.A01), "messenger_integrity_unblock_messages_failed"), 110);
        if (C0JZ.A00(c56332fOA0I)) {
            ECI.A1F(c56332fOA0I, fna);
            A05(c56332fOA0I, threadKey, this, enumC32502FMu, str);
            if (str2 == null) {
                str2 = "";
            }
            c56332fOA0I.A0C(TraceFieldType.RequestID, str2);
            if (str3 == null) {
                str3 = "";
            }
            c56332fOA0I.A0C("failure_reason", str3);
            ECJ.A0w(c56332fOA0I, enumC32520FNw, AbstractC93754aD.A0A(AbstractC18180ln.A0g(A04(threadKey, l))));
        }
    }

    public final void A0H(EnumC32520FNw enumC32520FNw, FNA fna, String str) {
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(this.A01), C18M.A00(1525)), 88);
        if (C0JZ.A00(c56332fOA0I)) {
            ECI.A1F(c56332fOA0I, fna);
            c56332fOA0I.A0C(Property.SYMBOL_Z_ORDER_SOURCE, "GROUP_THREAD");
            ECJ.A0w(c56332fOA0I, enumC32520FNw, Long.parseLong(str));
        }
    }

    public final void A0I(String str, int i, long j) {
        C24750yX.A0G(str, 3);
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(this.A01), "business_integrity_user_control_click"), 18);
        if (C0JZ.A00(c56332fOA0I)) {
            EQ7 eq7 = new EQ7();
            AbstractC165607oQ.A1I(eq7, Property.SYMBOL_Z_ORDER_SOURCE, 4);
            AbstractC165607oQ.A1I(eq7, "type", i);
            c56332fOA0I.A09(eq7, "action");
            c56332fOA0I.A0C("page_id", str);
            c56332fOA0I.A0C("thread_id", String.valueOf(j));
            c56332fOA0I.Beo();
        }
    }
}

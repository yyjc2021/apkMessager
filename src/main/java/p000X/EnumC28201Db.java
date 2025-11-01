package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import dalvik.annotation.optimization.NeverInline;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.1Db, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class EnumC28201Db {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC28201Db[] A01;
    public static final EnumC28201Db A02;
    public static final EnumC28201Db A03;
    public static final EnumC28201Db A04;
    public static final EnumC28201Db A05;
    public static final EnumC28201Db A06;
    public static final EnumC28201Db A07;
    public static final EnumC28201Db A08;
    public static final EnumC28201Db A09;
    public static final EnumC28201Db A0A;
    public static final EnumC28201Db A0B;
    public static final EnumC28201Db A0C;
    public static final EnumC28201Db A0D;
    public static final EnumC28201Db A0E;
    public static final EnumC28201Db A0F;
    public static final EnumC28201Db A0G;
    public static final EnumC28201Db A0H;
    public static final EnumC28201Db A0I;
    public static final EnumC28201Db A0J;
    public static final EnumC28201Db A0K;
    public static final EnumC28201Db A0L;
    public static final EnumC28201Db A0M;
    public static final EnumC28201Db A0N;
    public static final EnumC28201Db A0O;
    public static final EnumC28201Db A0P;
    public final int value;

    static {
        EnumC28201Db enumC28201Db = new EnumC28201Db("ALL", 0, 0);
        A02 = enumC28201Db;
        EnumC28201Db enumC28201Db2 = new EnumC28201Db("SMS", 1, 0);
        A0M = enumC28201Db2;
        EnumC28201Db enumC28201Db3 = new EnumC28201Db("PENDING", 2, 0);
        A0J = enumC28201Db3;
        EnumC28201Db enumC28201Db4 = new EnumC28201Db("PINNED", 3, 0);
        A0K = enumC28201Db4;
        EnumC28201Db enumC28201Db5 = new EnumC28201Db("BUSINESS_INBOX_FOLLOW_UP", 4, 0);
        A06 = enumC28201Db5;
        EnumC28201Db enumC28201Db6 = new EnumC28201Db("FROM_ADS", 5, 16);
        A0B = enumC28201Db6;
        EnumC28201Db enumC28201Db7 = new EnumC28201Db("BIIM_PRIORITY", 6, 0);
        A05 = enumC28201Db7;
        EnumC28201Db enumC28201Db8 = new EnumC28201Db("BIIM_HIGH_INTENT", 7, 0);
        A03 = enumC28201Db8;
        EnumC28201Db enumC28201Db9 = new EnumC28201Db("UNREAD", 8, 1);
        A0P = enumC28201Db9;
        EnumC28201Db enumC28201Db10 = new EnumC28201Db("BIIM_OUTBOUND", 9, 0);
        A04 = enumC28201Db10;
        EnumC28201Db enumC28201Db11 = new EnumC28201Db("READ_BUT_UNRESPONDED", 10, 6);
        A0L = enumC28201Db11;
        EnumC28201Db enumC28201Db12 = new EnumC28201Db("FRIENDS", 11, 0);
        A0A = enumC28201Db12;
        EnumC28201Db enumC28201Db13 = new EnumC28201Db("CHANNELS", 12, 0);
        A07 = enumC28201Db13;
        EnumC28201Db enumC28201Db14 = new EnumC28201Db("SUBTHREAD", 13, 21);
        A0N = enumC28201Db14;
        EnumC28201Db enumC28201Db15 = new EnumC28201Db("CHANNELS_INCLUDING_UNJOINED", 14, 31);
        A09 = enumC28201Db15;
        EnumC28201Db enumC28201Db16 = new EnumC28201Db("CHANNELS_AND_INVITES_EXCLUDING_COMMUNITIES", 15, 33);
        A08 = enumC28201Db16;
        EnumC28201Db enumC28201Db17 = new EnumC28201Db("LOCKED_CHATS", 16, 0);
        A0D = enumC28201Db17;
        EnumC28201Db enumC28201Db18 = new EnumC28201Db("GROUPS", 17, 2);
        A0C = enumC28201Db18;
        EnumC28201Db enumC28201Db19 = new EnumC28201Db("MARKETPLACE_UNRESPONDED", 18, 39);
        A0G = enumC28201Db19;
        EnumC28201Db enumC28201Db20 = new EnumC28201Db("MARKETPLACE_RESPONDED", 19, 40);
        A0F = enumC28201Db20;
        EnumC28201Db enumC28201Db21 = new EnumC28201Db("MARKETPLACE_VERY_RESPONSIVE", 20, 41);
        A0H = enumC28201Db21;
        EnumC28201Db enumC28201Db22 = new EnumC28201Db("MARKETPLACE_HIGHLY_RATED", 21, 42);
        A0E = enumC28201Db22;
        EnumC28201Db enumC28201Db23 = new EnumC28201Db("MESSAGE_REQUESTS", 22, 47);
        A0I = enumC28201Db23;
        EnumC28201Db enumC28201Db24 = new EnumC28201Db(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 23, 0);
        A0O = enumC28201Db24;
        EnumC28201Db[] enumC28201DbArr = {enumC28201Db, enumC28201Db2, enumC28201Db3, enumC28201Db4, enumC28201Db5, enumC28201Db6, enumC28201Db7, enumC28201Db8, enumC28201Db9, enumC28201Db10, enumC28201Db11, enumC28201Db12, enumC28201Db13, enumC28201Db14, enumC28201Db15, enumC28201Db16, enumC28201Db17, enumC28201Db18, enumC28201Db19, enumC28201Db20, enumC28201Db21, enumC28201Db22, enumC28201Db23, enumC28201Db24};
        A01 = enumC28201DbArr;
        A00 = AbstractC269016z.A00(enumC28201DbArr);
    }

    public EnumC28201Db(String str, int i, int i2) {
        this.value = i2;
    }

    @NeverInline
    public static EnumC28201Db valueOf(String str) {
        return (EnumC28201Db) Enum.valueOf(EnumC28201Db.class, str);
    }

    public static EnumC28201Db[] values() {
        return (EnumC28201Db[]) A01.clone();
    }
}

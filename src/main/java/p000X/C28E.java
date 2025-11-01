package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.28E, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C28E implements CallerContextable {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C28E[] A01;
    public static final C28E A02;
    public static final C28E A03;
    public static final C28E A04;
    public static final C28E A05;
    public static final C28E A06;
    public static final C28E A07;
    public static final String __redex_internal_original_name = "RefreshType";

    static {
        C28E c28e = new C28E() { // from class: X.28F
            public static final String __redex_internal_original_name = "RefreshType$AUTOMATIC_REFRESH";

            @Override // p000X.C28E
            public C28M A00(EnumC28201Db enumC28201Db, String str) {
                C24750yX.A0G(enumC28201Db, 0);
                return C28L.A00(CallerContext.A0E(str, "messages", "thread_list_refresh_auto"), enumC28201Db, 0, false, false, false);
            }
        };
        A02 = c28e;
        C28E c28e2 = new C28E() { // from class: X.28G
            public static final String __redex_internal_original_name = "RefreshType$FORCE_AUTOMATIC_REFRESH";
        };
        A04 = c28e2;
        C28E c28e3 = new C28E() { // from class: X.28H
            public static final String __redex_internal_original_name = "RefreshType$REFRESH_AFTER_RESUME";

            @Override // p000X.C28E
            public C28M A00(EnumC28201Db enumC28201Db, String str) {
                C24750yX.A0G(enumC28201Db, 0);
                return C28L.A00(CallerContext.A0E(str, "messages", "thread_list_refresh_after_resume"), enumC28201Db, 0, false, false, false);
            }
        };
        A07 = c28e3;
        C28E c28e4 = new C28E() { // from class: X.28I
            public static final String __redex_internal_original_name = "RefreshType$EXPLICIT_USER_REFRESH";
        };
        A03 = c28e4;
        C28E c28e5 = new C28E() { // from class: X.28J
            public static final String __redex_internal_original_name = "RefreshType$RECEIPTS_REFRESH";
        };
        A06 = c28e5;
        C28E c28e6 = new C28E() { // from class: X.28K
            public static final String __redex_internal_original_name = "RefreshType$INBOX_FILTER_CHANGE";
        };
        A05 = c28e6;
        C28E[] c28eArr = {c28e, c28e2, c28e3, c28e4, c28e5, c28e6};
        A01 = c28eArr;
        A00 = AbstractC269016z.A00(c28eArr);
    }

    public C28E(String str, int i) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C28M A00(EnumC28201Db enumC28201Db, String str) {
        int i;
        boolean z;
        String str2;
        String str3;
        boolean z2;
        CallerContext callerContextA0E;
        boolean z3;
        if (this instanceof C28G) {
            i = 0;
            C24750yX.A0G(enumC28201Db, 0);
            z = true;
            str2 = "messages";
            str3 = "thread_list_force_refresh_auto";
        } else {
            if (this instanceof C28K) {
                i = 0;
                C24750yX.A0G(enumC28201Db, 0);
                z2 = 1;
                callerContextA0E = CallerContext.A0E(str, "messages", "thread_list_refresh_filter");
                z3 = 0;
                z = true;
                return C28L.A00(callerContextA0E, enumC28201Db, i, z3, z2, z);
            }
            boolean z4 = this instanceof C28J;
            i = 0;
            C24750yX.A0G(enumC28201Db, 0);
            z = true;
            str2 = "messages";
            if (!z4) {
                return C28L.A00(CallerContext.A0E(str, "messages", "thread_list_refresh_user"), enumC28201Db, 0, false, true, false);
            }
            str3 = "thread_list_refresh_receipts";
        }
        callerContextA0E = CallerContext.A0E(str, str2, str3);
        z3 = i;
        z2 = i;
        return C28L.A00(callerContextA0E, enumC28201Db, i, z3, z2, z);
    }
}

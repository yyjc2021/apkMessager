package p000X;

import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.MarkThreadFields;
import com.google.common.base.Preconditions;
import java.util.Locale;

/* renamed from: X.Gdb */
/* loaded from: classes7.dex */
public final class C34683Gdb implements CallerContextable {
    public static final String __redex_internal_original_name = "WebMarkThreadsHandler";
    public final C0M4 A00 = C271818c.A00(65736);
    public final C0M4 A05 = C271818c.A00(100850);
    public final C0M4 A09 = C271918d.A00(100846);
    public final C0M4 A0A = C271818c.A00(100845);
    public final C0M4 A06 = C271818c.A00(100849);
    public final C0M4 A07 = C271818c.A00(100848);
    public final C0M4 A08 = C271818c.A00(100847);
    public final C0M4 A02 = C271818c.A00(82986);
    public final C0M4 A03 = C271818c.A00(82086);
    public final C0M4 A04 = C271818c.A00(32774);
    public final C0M4 A01 = C271918d.A00(100206);

    public static C34102G5i A00(C34683Gdb c34683Gdb, MarkThreadFields markThreadFields, Integer num, String str, String str2, String str3, int i, long j) {
        int i2;
        GPb gPb = (GPb) c34683Gdb.A01.get();
        long j2 = markThreadFields.A02;
        ThreadKey threadKey = markThreadFields.A06;
        GPb.A02 = str2;
        ELR elr = gPb.A00;
        C34102G5i c34102G5iA03 = elr.A03(AbstractC10760Rg.A0Y(threadKey.A0z(), j2, ":"), str, 0, 1L, C18O.A1W(num, C0RG.A00));
        if (c34102G5iA03 == null) {
            return null;
        }
        c34102G5iA03.A09 = str2;
        c34102G5iA03.A00 = i;
        if (elr.A06() || (i2 = c34102G5iA03.A02) >= 10) {
            return c34102G5iA03;
        }
        c34102G5iA03.A02 = i2 + 1;
        GPb.A00(c34102G5iA03, gPb, Long.toString(threadKey.A0w()), threadKey.A06.toString().toLowerCase(Locale.US), str, str3, i, j, false);
        return c34102G5iA03;
    }

    public static AbstractC34888Gh3 A01(C34683Gdb c34683Gdb, Integer num) {
        C0M4 c0m4;
        if (num == C0RG.A01) {
            c0m4 = c34683Gdb.A05;
        } else if (num == C0RG.A00) {
            c0m4 = c34683Gdb.A09;
        } else if (num == C0RG.A0C) {
            c0m4 = c34683Gdb.A0A;
        } else if (num == C0RG.A0Y) {
            c0m4 = c34683Gdb.A06;
        } else if (num == C0RG.A0N) {
            c0m4 = c34683Gdb.A07;
        } else {
            if (num != C0RG.A0j) {
                throw new IllegalArgumentException();
            }
            c0m4 = c34683Gdb.A08;
        }
        return (AbstractC34888Gh3) c0m4.get();
    }

    public static void A02(C34683Gdb c34683Gdb, MarkThreadFields markThreadFields, Exception exc, String str, int i, long j) {
        Integer num = C0RG.A01;
        String message = exc.getMessage();
        Preconditions.checkNotNull(message);
        C34102G5i c34102G5iA00 = A00(c34683Gdb, markThreadFields, num, message, AnonymousClass001.A0X(exc), str, i, j);
        if (c34102G5iA00 == null || c34102G5iA00.A01 < 4) {
            return;
        }
        GPb gPb = (GPb) c34683Gdb.A01.get();
        ThreadKey threadKey = markThreadFields.A06;
        C34102G5i c34102G5iA02 = gPb.A00.A02(AbstractC10760Rg.A0Y(threadKey.A0z(), markThreadFields.A02, ":"));
        if (c34102G5iA02 != null) {
            GPb.A00(c34102G5iA02, gPb, Long.toString(threadKey.A0w()), threadKey.A06.toString().toLowerCase(Locale.US), c34102G5iA02.A08, str, c34102G5iA02.A00, j, true);
        }
    }
}

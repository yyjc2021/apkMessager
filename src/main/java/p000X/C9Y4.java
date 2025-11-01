package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* renamed from: X.9Y4 */
/* loaded from: classes5.dex */
public final class C9Y4 extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C9Y4[] A01;
    public static final C9Y4 A02;
    public static final C9Y4 A03;

    static {
        C9Y4 c9y4 = new C9Y4(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A03 = c9y4;
        C9Y4 c9y42 = new C9Y4("PLAYING", 1);
        A02 = c9y42;
        C9Y4[] c9y4Arr = {c9y4, c9y42, new C9Y4("PAUSED", 2)};
        A01 = c9y4Arr;
        A00 = AbstractC269016z.A00(c9y4Arr);
    }

    public C9Y4(String str, int i) {
        super(str, i);
    }

    public static C9Y4 valueOf(String str) {
        return (C9Y4) Enum.valueOf(C9Y4.class, str);
    }

    public static C9Y4[] values() {
        return (C9Y4[]) A01.clone();
    }
}

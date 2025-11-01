package p000X;

import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import kotlin.enums.EnumEntries;

/* renamed from: X.Iwq */
/* loaded from: classes8.dex */
public final class EnumC39907Iwq extends Enum {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39907Iwq[] A01;
    public static final EnumC39907Iwq A07;
    public final Interpolator value;
    public static final EnumC39907Iwq A02 = new EnumC39907Iwq("ENTER_EXIT_IN", 0.14f, 1.0f, 0.34f, 0);
    public static final EnumC39907Iwq A03 = new EnumC39907Iwq("ENTER_EXIT_OUT", 0.45f, 0.1f, 0.2f, 1);
    public static final EnumC39907Iwq A0C = new EnumC39907Iwq("SWAP_SHUFFLE_IN", 0.14f, 1.0f, 0.34f, 2);
    public static final EnumC39907Iwq A0D = new EnumC39907Iwq("SWAP_SHUFFLE_OUT", 0.45f, 0.1f, 0.2f, 3);
    public static final EnumC39907Iwq A08 = new EnumC39907Iwq("MOVE_IN", 0.17f, 0.17f, 0.0f, 4);
    public static final EnumC39907Iwq A09 = new EnumC39907Iwq("MOVE_OUT", 0.17f, 0.17f, 0.0f, 5);
    public static final EnumC39907Iwq A04 = new EnumC39907Iwq("EXPAND_COLLAPSE_IN", 0.17f, 0.17f, 0.0f, 6);
    public static final EnumC39907Iwq A05 = new EnumC39907Iwq("EXPAND_COLLAPSE_OUT", 0.17f, 0.17f, 0.0f, 7);
    public static final EnumC39907Iwq A0A = new EnumC39907Iwq("PASSIVE_MOVE_IN", 0.5f, 0.0f, 0.1f, 8);
    public static final EnumC39907Iwq A0B = new EnumC39907Iwq("PASSIVE_MOVE_OUT", 0.5f, 0.0f, 0.1f, 9);
    public static final EnumC39907Iwq A06 = new EnumC39907Iwq("FADE_IN", 0.0f, 0.0f, 1.0f, 10);

    static {
        EnumC39907Iwq enumC39907Iwq = new EnumC39907Iwq("FADE_OUT", 0.0f, 0.0f, 1.0f, 11);
        A07 = enumC39907Iwq;
        EnumC39907Iwq[] enumC39907IwqArr = {A02, A03, A0C, A0D, A08, A09, A04, A05, A0A, A0B, A06, enumC39907Iwq};
        A01 = enumC39907IwqArr;
        A00 = AbstractC269016z.A00(enumC39907IwqArr);
    }

    public EnumC39907Iwq(String str, float f, float f2, float f3, int i) {
        super(str, i);
        this.value = new PathInterpolator(f, f2, f3, 1.0f);
    }

    public static EnumC39907Iwq valueOf(String str) {
        return (EnumC39907Iwq) Enum.valueOf(EnumC39907Iwq.class, str);
    }

    public static EnumC39907Iwq[] values() {
        return (EnumC39907Iwq[]) A01.clone();
    }
}

package p000X;

import com.google.common.collect.ImmutableMap;
import kotlin.jvm.functions.Function0;

/* loaded from: classes9.dex */
public final class ON8 extends C0RQ implements Function0 {
    public static final ON8 A00 = new ON8();

    public ON8() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        ImmutableMap.Builder builderA0O = C18O.A0O();
        C0K4 c0k4 = NP7.A0C;
        return ECF.A16(builderA0O, "ml-cc-csc", AbstractC44813L6s.A0o("password", AbstractC44814L6t.A0u(builderA0O, "ml-cc-exp", AbstractC44813L6s.A0o("birthdate|dob|invaliddate", AbstractC44814L6t.A0u(builderA0O, "ml-cc-exp-year", AbstractC44813L6s.A0o("cardmonthyear", AbstractC44814L6t.A0u(builderA0O, "ml-cc-exp-month", AbstractC44813L6s.A0o("cardmonthyear", AbstractC44813L6s.A0n(c0k4)), c0k4)), c0k4)), c0k4)));
    }
}

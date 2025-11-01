package p000X;

import kotlinx.datetime.DateTimeUnit$Companion;
import kotlinx.serialization.Serializable;
import redex.C$StoreFenceHelper;

@Serializable(with = C36261HLm.class)
/* loaded from: classes7.dex */
public abstract class GHU {
    public static final C36253HLd A00;
    public static final C36253HLd A01;
    public static final C36253HLd A02;
    public static final C36253HLd A03;
    public static final DateTimeUnit$Companion Companion = new DateTimeUnit$Companion();

    static {
        new C36255HLf(1L);
        new C36255HLf(AbstractC53294QAv.A00(new C36255HLf(AbstractC53294QAv.A00(new C36255HLf(AbstractC53294QAv.A00(new C36255HLf(AbstractC53294QAv.A00(new C36255HLf(AbstractC53294QAv.A00(1L, 1000L)).A00, 1000L)).A00, 1000L)).A00, 60L)).A00, 60L));
        new C36252HLc().A00 = 1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        new C36252HLc().A00 = 7;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C36253HLd c36253HLd = new C36253HLd(1);
        A01 = c36253HLd;
        A02 = c36253HLd.A00(3);
        C36253HLd c36253HLdA00 = c36253HLd.A00(12);
        A03 = c36253HLdA00;
        A00 = c36253HLdA00.A00(100);
    }
}

package p000X;

import com.facebook.msys.mca.MailboxNullable;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class HL3 extends C0RQ implements Function1 {
    public static final HL3 A00 = new HL3();

    public HL3() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((MailboxNullable) obj).value;
    }
}

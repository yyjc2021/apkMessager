package p000X;

import com.facebook.msys.mca.MailboxNullable;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class HLK extends C0RQ implements Function1 {
    public static final HLK A00 = new HLK();

    public HLK() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ECS ecsA0n = AbstractC22354AkF.A0n((MailboxNullable) obj);
        if (ecsA0n != null) {
            return Integer.valueOf(ecsA0n.mResultSet.getInteger(0, 0));
        }
        throw AnonymousClass001.A0P("No unseen missed calls count found");
    }
}

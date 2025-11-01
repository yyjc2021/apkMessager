package p000X;

import com.facebook.user.model.User;
import kotlin.jvm.functions.Function1;

/* renamed from: X.HKq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C36240HKq extends C0RQ implements Function1 {
    public static final C36240HKq A00 = new C36240HKq();

    public C36240HKq() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return Boolean.valueOf(C18O.A1W(((User) obj).A02(), C2MA.NOT_BLOCKED));
    }
}

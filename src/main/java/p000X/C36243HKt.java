package p000X;

import com.facebook.user.model.User;
import kotlin.jvm.functions.Function1;

/* renamed from: X.HKt, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C36243HKt extends C0RQ implements Function1 {
    public static final C36243HKt A00 = new C36243HKt();

    public C36243HKt() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        User user = (User) obj;
        return Boolean.valueOf(user != null ? AbstractC165627oS.A1V(user.A1m ? 1 : 0) : false);
    }
}

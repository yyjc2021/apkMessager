package p000X;

import android.net.Uri;
import com.facebook.user.model.UserKey;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2rD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61832rD extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f115$t;
    public final int A00;
    public final int A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C61832rD(Object obj, int i, int i2, int i3) {
        super(1);
        this.f115$t = i3;
        this.A02 = obj;
        this.A01 = i;
        this.A00 = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        if (this.f115$t != 0) {
            Function1 function1 = (Function1) obj;
            C24750yX.A0G(function1, 0);
            C23Q.A00((C23Q) this.A02).A01(new C187358rd(function1, 16), this.A00, this.A01);
            return C0Es.A00;
        }
        UserKey userKey = (UserKey) obj;
        C51182Of c51182Of = ((C51332Ox) this.A02).A02;
        if (userKey == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        Uri uriA03 = c51182Of.A03(C53512a1.A02(userKey), this.A01, this.A00);
        return uriA03 == null ? Uri.EMPTY : uriA03;
    }
}

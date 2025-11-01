package p000X;

import android.content.Context;
import com.meta.common.appcontext.AppContext;

/* renamed from: X.1Y9 */
/* loaded from: classes2.dex */
public final class C1Y9 implements C4H2 {
    public static final C1Y9 A02 = new C1Y9();
    public C1YD A00;
    public final C273418w A01 = C273518x.A00(67656);

    public C1Y9() {
        Context context = AppContext.A01;
        boolean z = ((C1YA) this.A01.A00.get()).A00() ? C18P.A0N(context == null ? AppContext.A01() : context).A4s : false;
        this.A00 = z ? new C1YD(new AnonymousClass346(null)) : new C1YD(null);
    }

    @Override // p000X.C4H2
    public Boolean BZU(String str) {
        return this.A00.BZU(str);
    }
}

package p000X;

import android.content.Context;
import com.facebook.browser.lite.ipc.AutofillContactDataCallback;
import java.util.Map;

/* loaded from: classes9.dex */
public final class LUK extends AbstractC47658Mm4 {

    /* renamed from: $t */
    public final int f2727$t = 2;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LUK(NOT not, AutofillContactDataCallback autofillContactDataCallback) {
        super(not);
        this.A00 = not;
        this.A01 = autofillContactDataCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LUK(NOT not, Map map) {
        super(not);
        this.A00 = not;
        this.A01 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LUK(Context context, NOT not) {
        super(not);
        this.A00 = not;
        this.A01 = context;
    }
}

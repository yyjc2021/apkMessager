package p000X;

import android.os.Bundle;
import com.facebook.browser.lite.ipc.IsUrlSavedCallback;

/* loaded from: classes9.dex */
public final class LUM extends AbstractC47658Mm4 {

    /* renamed from: $t */
    public final int f2729$t = 0;
    public final Object A00;
    public final Object A01;
    public final String A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LUM(NOT not, IsUrlSavedCallback isUrlSavedCallback, String str) {
        super(not);
        this.A00 = not;
        this.A02 = str;
        this.A01 = isUrlSavedCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LUM(NOT not, Integer num, String str) {
        super(not);
        this.A00 = not;
        this.A01 = num;
        this.A02 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LUM(Bundle bundle, NOT not, String str) {
        super(not);
        this.A00 = not;
        this.A02 = str;
        this.A01 = bundle;
    }
}

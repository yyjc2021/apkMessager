package p000X;

import android.content.Context;
import android.os.PowerManager;

/* renamed from: X.Hoe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37356Hoe extends AbstractC40908JXl {
    public final PowerManager A00;
    public final /* synthetic */ HZ0 A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37356Hoe(Context context, HZ0 hz0) {
        super(hz0);
        this.A01 = hz0;
        this.A00 = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}

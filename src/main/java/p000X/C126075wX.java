package p000X;

import android.content.Context;
import android.os.PowerManager;
import java.util.concurrent.ExecutorService;

/* renamed from: X.5wX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C126075wX {
    public static final C126085wY A02 = new C126085wY();
    public static volatile C126075wX A03;
    public final PowerManager A00;
    public final ExecutorService A01;

    public C126075wX(Context context) {
        Object systemService = context.getSystemService("power");
        if (systemService == null) {
            C24750yX.A0K(systemService, "null cannot be cast to non-null type android.os.PowerManager");
            throw C0RU.createAndThrow();
        }
        this.A00 = (PowerManager) systemService;
        this.A01 = (ExecutorService) C272118f.A01(66322);
    }
}

package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.common.network.FbNetworkManager;

/* renamed from: X.2gr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C56972gr {
    public final Handler A00;
    public final C1GO A01;
    public final FbNetworkManager A02;
    public final L77 A03;
    public final Context A04;

    public C56972gr(Context context, Handler handler, C1GO c1go, FbNetworkManager fbNetworkManager, L77 l77) {
        C24750yX.A0G(l77, 2);
        C24750yX.A0G(handler, 5);
        this.A04 = context;
        this.A03 = l77;
        this.A01 = c1go;
        this.A02 = fbNetworkManager;
        this.A00 = handler;
    }
}

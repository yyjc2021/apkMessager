package p000X;

import android.content.Context;
import java.util.Map;

/* renamed from: X.Nr6, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49591Nr6 implements HMs {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ N64 A02;

    public C49591Nr6(Context context, C0X0 c0x0, N64 n64) {
        this.A02 = n64;
        this.A00 = context;
        this.A01 = c0x0;
    }

    @Override // p000X.HMs
    public final void CTl(String str, String str2, Map map, Map map2, int i) {
        Map mapA0E = map2;
        Map mapA0E2 = map;
        if (map == null) {
            mapA0E2 = null;
        }
        if (map2 == null) {
            mapA0E = null;
        }
        Context context = this.A00;
        C0X0 c0x0 = this.A01;
        if (mapA0E2 == null) {
            mapA0E2 = C05A.A0E();
        }
        if (mapA0E == null) {
            mapA0E = C05A.A0E();
        }
        N64.A00(context, c0x0, str, str2, mapA0E2, mapA0E, i);
    }
}

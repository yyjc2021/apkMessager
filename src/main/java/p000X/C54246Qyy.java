package p000X;

import android.media.MediaCrypto;
import androidx.media3.common.util.Util;
import java.util.UUID;

/* renamed from: X.Qyy, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54246Qyy implements InterfaceC55509Rja {
    public static final boolean A03;
    public MediaCrypto A00;
    public UUID A01;
    public byte[] A02;

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    static {
        boolean z;
        if ("Amazon".equals(Util.A03)) {
            String str = Util.A04;
            z = "AFTM".equals(str) || "AFTB".equals(str);
        }
        A03 = z;
    }
}

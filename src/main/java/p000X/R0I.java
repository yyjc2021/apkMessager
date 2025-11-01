package p000X;

import android.net.Uri;
import androidx.media3.common.util.Util;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

/* loaded from: classes10.dex */
public final class R0I implements InterfaceC55612RlZ {
    @Override // p000X.InterfaceC55612RlZ
    public /* bridge */ /* synthetic */ Object CgQ(Uri uri, InputStream inputStream) {
        return Long.valueOf(Util.A0E(new BufferedReader(new InputStreamReader(inputStream)).readLine()));
    }
}

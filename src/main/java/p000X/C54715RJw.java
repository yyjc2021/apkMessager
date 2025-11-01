package p000X;

import android.util.SparseArray;
import com.google.common.collect.ImmutableList;
import java.io.IOException;

/* renamed from: X.RJw */
/* loaded from: classes10.dex */
public final class C54715RJw implements AutoCloseable {
    public SparseArray A00;
    public C53513QKy A01;
    public QO5 A02;
    public static final ImmutableList A04 = ImmutableList.m418of((Object) "video/av01", (Object) "video/3gpp", (Object) "video/avc", (Object) "video/hevc", (Object) "video/mp4v-es", (Object) "video/x-vnd.on2.vp9", (Object) "video/apv", (Object) "video/dolby-vision");
    public static final ImmutableList A03 = ImmutableList.m416of((Object) "audio/mp4a-latm", (Object) "audio/3gpp", (Object) "audio/amr-wb", (Object) "audio/opus", (Object) "audio/vorbis", (Object) "audio/raw");

    @Override // java.lang.AutoCloseable
    public void close() throws C52302PkG, IOException {
        try {
            C53513QKy c53513QKy = this.A01;
            try {
                C53513QKy.A00(c53513QKy);
            } finally {
                c53513QKy.A0A.close();
                c53513QKy.A06.close();
            }
        } catch (IOException e) {
            throw new C52302PkG("Failed to close the muxer", e);
        }
    }
}

package p000X;

import android.database.Cursor;
import com.facebook.ipc.media.MediaItem;
import java.util.List;
import kotlin.Deprecated;

/* renamed from: X.Rvd */
/* loaded from: classes10.dex */
public interface InterfaceC56088Rvd {
    public static final QUW A00 = QUW.A00;

    void AGM(C2D2 c2d2);

    @Deprecated(message = "Use fetchMetaDataForFirstNItemsFuture")
    List ATi(Cursor cursor, int i, boolean z);

    C2D2 Ad6();

    MediaItem AyW(Cursor cursor, int i, int i2, long j, boolean z, boolean z2);
}

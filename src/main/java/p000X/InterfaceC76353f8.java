package p000X;

import android.graphics.ColorSpace;
import java.io.OutputStream;

/* renamed from: X.3f8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public interface InterfaceC76353f8 {
    boolean canResize(C2CF c2cf, C49272Fd c49272Fd, C78303kQ c78303kQ);

    boolean canTranscode(C2Da c2Da);

    String getIdentifier();

    C113735Vf transcode(C2CF c2cf, OutputStream outputStream, C49272Fd c49272Fd, C78303kQ c78303kQ, C2Da c2Da, Integer num, ColorSpace colorSpace);
}

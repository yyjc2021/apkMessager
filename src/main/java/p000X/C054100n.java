package p000X;

import com.facebook.common.dextricks.classid.ClassId;
import com.facebook.profilo.logger.MultiBufferLogger;

/* renamed from: X.00n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C054100n implements InterfaceC16460iL {
    public MultiBufferLogger A00;

    @Override // p000X.InterfaceC16460iL
    public void AF3(String str, Class cls) {
        this.A00.writeStandardEntry(6, 81, 0L, 0, 0, 0, ClassId.getClassId(cls));
    }

    @Override // p000X.InterfaceC16460iL
    public void AF4(String str) {
        this.A00.writeStandardEntry(6, 82, 0L, 0, 0, 0, 0L);
    }

    @Override // p000X.InterfaceC16460iL
    public void AF5(String str) {
        this.A00.writeStandardEntry(6, 80, 0L, 0, 0, 0, 0L);
    }
}

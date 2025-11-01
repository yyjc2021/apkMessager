package p000X;

import java.util.Collections;
import java.util.List;

/* renamed from: X.Tce, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58786Tce implements InterfaceC60179UCj {
    public static final C58786Tce A00 = new C58786Tce();

    @Override // p000X.InterfaceC60211UDq
    public boolean A8D() {
        return true;
    }

    @Override // p000X.InterfaceC60179UCj
    public List Aeb() {
        return Collections.emptyList();
    }

    @Override // p000X.InterfaceC60211UDq
    public C58455TGw Aog() {
        return new C58455TGw(new C58438TFl(new C56467S9f(), null, true), "$data$", null);
    }

    @Override // p000X.InterfaceC60179UCj
    public List Aoi() {
        return Collections.emptyList();
    }

    @Override // p000X.InterfaceC60211UDq
    public int B2c() {
        return 0;
    }

    @Override // p000X.InterfaceC60211UDq
    public int BMh() {
        return 0;
    }

    @Override // p000X.InterfaceC60179UCj
    public void BU0(List list) {
        if (!list.isEmpty()) {
            throw AnonymousClass001.A0L("Zero vector has no children");
        }
    }

    @Override // p000X.InterfaceC60211UDq
    public void D00(int i) {
    }

    @Override // p000X.InterfaceC60211UDq
    public void D64(int i) {
    }

    @Override // p000X.InterfaceC60211UDq
    public void clear() {
    }

    @Override // p000X.InterfaceC60211UDq, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}

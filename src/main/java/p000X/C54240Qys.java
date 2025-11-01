package p000X;

import android.net.Uri;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.Qys, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54240Qys implements InterfaceC56106Rw6 {
    public static final C54240Qys A00 = new C54240Qys();

    @Override // p000X.InterfaceC56106Rw6
    public void A7p(InterfaceC55897Rrz interfaceC55897Rrz) {
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public /* synthetic */ Map BAo() {
        return Collections.emptyMap();
    }

    @Override // p000X.InterfaceC56106Rw6
    public Uri BME() {
        return null;
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public long Cf9(C6OB c6ob) throws IOException {
        throw AnonymousClass001.A0H("PlaceholderDataSource cannot be opened");
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public void close() {
    }

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) {
        throw AnonymousClass001.A0p();
    }
}

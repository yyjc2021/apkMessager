package p000X;

import com.facebook.native_bridge.NativeDataPromise;
import java.util.Map;

/* renamed from: X.Oye, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51710Oye extends AbstractC58797Tcp {
    public final Map A00 = AnonymousClass001.A0w();

    @Override // p000X.AbstractC58797Tcp
    public void A00(String str, NativeDataPromise nativeDataPromise) {
        Object obj = this.A00.get(str);
        if (obj == null) {
            nativeDataPromise.setException("Key not found");
        } else {
            nativeDataPromise.setValue(obj);
        }
    }

    @Override // p000X.AbstractC58797Tcp
    public void A01(String str, NativeDataPromise nativeDataPromise) {
        this.A00.remove(str);
        nativeDataPromise.setValue(AnonymousClass001.A0K());
    }

    @Override // p000X.AbstractC58797Tcp
    public void A02(String str, String str2, NativeDataPromise nativeDataPromise) {
        this.A00.put(str, str2);
        if (nativeDataPromise != null) {
            nativeDataPromise.setValue(AnonymousClass001.A0K());
        }
    }
}

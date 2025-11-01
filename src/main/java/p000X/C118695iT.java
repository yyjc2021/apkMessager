package p000X;

import com.facebook.papaya.client.ICallback;
import java.util.Map;

/* renamed from: X.5iT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C118695iT implements ICallback {
    public ICallback A00;

    @Override // com.facebook.papaya.client.ICallback
    public synchronized void onExecutorComplete(String str, Map map) {
        ICallback iCallback = this.A00;
        if (iCallback != null) {
            iCallback.onExecutorComplete(str, map);
        }
    }
}

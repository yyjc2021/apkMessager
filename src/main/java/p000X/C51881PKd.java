package p000X;

import com.fasterxml.jackson.databind.JsonSerializer;
import java.io.IOException;
import java.io.Serializable;

/* renamed from: X.PKd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51881PKd extends C51892PKv implements Serializable {
    public static final long serialVersionUID = 1;
    public C51892PKv _delegate;
    public Class[] _views;

    @Override // p000X.C51892PKv
    public void A08(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws IOException {
        Class<?> cls = abstractC90784Lo._serializationView;
        if (cls != null) {
            int length = this._views.length;
            for (int i = 0; i < length; i++) {
                if (!this._views[i].isAssignableFrom(cls)) {
                }
            }
            return;
        }
        this._delegate.A08(c4mk, abstractC90784Lo, obj);
    }

    @Override // p000X.C51892PKv
    public void A0A(JsonSerializer jsonSerializer) {
        this._delegate.A0A(jsonSerializer);
    }
}

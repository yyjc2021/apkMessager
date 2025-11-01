package p000X;

import com.facebook.zero.sdk.json.JSONObjectImpl;

/* renamed from: X.3CX */
/* loaded from: classes2.dex */
public final class C3CX {
    public AbstractC38141kx A00;

    public JSONObjectImpl A00() {
        AbstractC38141kx abstractC38141kx = this.A00;
        if (!abstractC38141kx.A0Y()) {
            throw AnonymousClass001.A0H("node is not an object");
        }
        JSONObjectImpl jSONObjectImpl = new JSONObjectImpl();
        jSONObjectImpl.nodeInner = abstractC38141kx;
        return jSONObjectImpl;
    }
}

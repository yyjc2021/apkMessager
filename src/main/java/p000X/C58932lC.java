package p000X;

/* renamed from: X.2lC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C58932lC implements InterfaceC36431HSl, Cloneable {
    public final String clientRequestId;
    public final boolean isForeground;
    public final int keepAliveTimeout;
    public static final C58942lE A01 = new C58942lE("inForegroundApp", (byte) 2, 1);
    public static final C58942lE A00 = new C58942lE("clientRequestId", (byte) 11, 9);
    public static final C58942lE A02 = new C58942lE("keepAliveTimeout", (byte) 8, 3);

    public C58932lC(boolean z, String str, int i) {
        this.isForeground = z;
        this.clientRequestId = str;
        this.keepAliveTimeout = i;
    }

    @Override // p000X.InterfaceC36431HSl
    public String DFG(int i, boolean z) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ForegroundStateMessage isForeground:");
        sbA0k.append(this.isForeground);
        sbA0k.append(" clientId:");
        return AnonymousClass001.A0e(this.clientRequestId, sbA0k);
    }

    @Override // p000X.InterfaceC36431HSl
    public void DM3(AbstractC30253EFc abstractC30253EFc) {
        if (abstractC30253EFc != null) {
            abstractC30253EFc.A0r();
            abstractC30253EFc.A0q();
            abstractC30253EFc.A0s();
            abstractC30253EFc.A0r();
            abstractC30253EFc.A0y(A01);
            abstractC30253EFc.A14(this.isForeground);
            abstractC30253EFc.A0y(A02);
            abstractC30253EFc.A0w(this.keepAliveTimeout);
            abstractC30253EFc.A0y(A00);
            abstractC30253EFc.A12(this.clientRequestId);
            abstractC30253EFc.A0q();
            abstractC30253EFc.A0s();
        }
    }

    public Object clone() {
        return super.clone();
    }
}

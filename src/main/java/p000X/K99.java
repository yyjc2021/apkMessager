package p000X;

import com.facebook.messaging.montage.composer.canvas.CanvasEditorView;

/* loaded from: classes8.dex */
public final class K99 implements C0M4, InterfaceC12750aj {

    /* renamed from: $t */
    public final int f2377$t;
    public final Object A00;

    public K99(Object obj, int i) {
        this.f2377$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C0M4, p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        return 2 - this.f2377$t != 0 ? this.A00 : new JVN((CanvasEditorView) this.A00);
    }
}

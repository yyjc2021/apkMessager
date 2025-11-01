package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.RQf, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class RunnableC54854RQf implements Runnable {
    public static final String __redex_internal_original_name = "AvatarControllerImpl$setAudioClipPlayer$1$1";
    public final /* synthetic */ C52790PtQ A00;
    public final /* synthetic */ ByteBuffer A01;

    public RunnableC54854RQf(C52790PtQ c52790PtQ, ByteBuffer byteBuffer) {
        this.A00 = c52790PtQ;
        this.A01 = byteBuffer;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        InterfaceC56159Rwy interfaceC56159Rwy = this.A00.A04;
        if (interfaceC56159Rwy == null) {
            str = "audioCoordinator";
        } else {
            ByteBuffer byteBuffer = this.A01;
            P37 p37 = (P37) interfaceC56159Rwy;
            InterfaceC56103Rvt interfaceC56103Rvt = p37.A00;
            P3F p3f = QV8.A00;
            InterfaceC56160Rwz interfaceC56160RwzAfJ = interfaceC56103Rvt.AfJ(p3f);
            C24750yX.A0C(interfaceC56160RwzAfJ);
            P2X p2x = (P2X) ((InterfaceC56132RwX) interfaceC56160RwzAfJ);
            C53599QQx c53599QQx = p2x.A01;
            if (c53599QQx != null) {
                if (c53599QQx.A01(p2x.A00, byteBuffer, byteBuffer.remaining()) != 0) {
                    C18960nH.A0E("BasicAudioPostProcessorComponent", "Failed to push buffers to queue");
                }
                InterfaceC56160Rwz interfaceC56160RwzAfJ2 = p37.A00.AfJ(p3f);
                C24750yX.A0C(interfaceC56160RwzAfJ2);
                C53599QQx c53599QQx2 = ((P2X) ((InterfaceC56132RwX) interfaceC56160RwzAfJ2)).A01;
                if (c53599QQx2 != null) {
                    c53599QQx2.A00();
                    return;
                }
            }
            str = "audioProcessorController";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}

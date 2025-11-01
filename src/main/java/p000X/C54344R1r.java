package p000X;

import android.util.Pair;
import com.facebook.cameracore.audio.fbaaudiopostprocessing.AudioPostProcessorCallback;
import java.nio.ByteBuffer;

/* renamed from: X.R1r */
/* loaded from: classes10.dex */
public final class C54344R1r implements AudioPostProcessorCallback {
    public int A00;
    public ByteBuffer A01;
    public final /* synthetic */ C53599QQx A02;

    public C54344R1r(C53599QQx c53599QQx) {
        this.A02 = c53599QQx;
    }

    @Override // com.facebook.cameracore.audio.fbaaudiopostprocessing.AudioPostProcessorCallback
    public Object requestOutputBuffer() {
        InterfaceC55787Rpd interfaceC55787Rpd = this.A02.A00;
        if (interfaceC55787Rpd == null) {
            return null;
        }
        Pair pairCrU = interfaceC55787Rpd.CrU();
        ByteBuffer byteBuffer = (ByteBuffer) pairCrU.first;
        this.A01 = byteBuffer;
        this.A00 = AbstractC50864Ofz.A06(pairCrU);
        return byteBuffer;
    }

    @Override // com.facebook.cameracore.audio.fbaaudiopostprocessing.AudioPostProcessorCallback
    public void returnOutputBuffer() {
        C53599QQx c53599QQx = this.A02;
        InterfaceC55787Rpd interfaceC55787Rpd = c53599QQx.A00;
        if (interfaceC55787Rpd != null) {
            interfaceC55787Rpd.CIr(this.A01, this.A00, c53599QQx.A02);
            this.A01 = null;
        }
    }
}

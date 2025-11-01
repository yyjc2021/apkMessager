package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.flexiblesampling.SamplingPolicyConfig;
import java.io.ByteArrayOutputStream;
import java.util.Collections;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* renamed from: X.4jm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C98934jm implements InterfaceC164767mj {
    public long A00;
    public Context A01;
    public InterfaceC88444Ad A02;
    public C4GN A03;
    public C40F A04;
    public C94964cV A05;
    public InterfaceC89934Hl A06;
    public C4JX A07;
    public SamplingPolicyConfig A08;
    public ByteArrayOutputStream A09;
    public boolean A0A;
    public HandlerC99004jt A0B;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.4jt] */
    private HandlerC99004jt A00() {
        HandlerC99004jt handlerC99004jt = this.A0B;
        if (handlerC99004jt != null) {
            return handlerC99004jt;
        }
        final Looper looper = this.A03.AJW("Analytics-NormalPri-InMemory-Scheduler", 10).getLooper();
        ?? r0 = new Handler(looper) { // from class: X.4jt
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                int i = message.what;
                if (i != 1) {
                    throw AbstractC10760Rg.A03("Unknown what=", i);
                }
                ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) message.obj;
                C98934jm c98934jm = this;
                C153067Dr c153067Dr = new C153067Dr(c98934jm.A04, byteArrayOutputStream);
                c153067Dr.A00 = byteArrayOutputStream;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                InterfaceC89934Hl interfaceC89934Hl = c98934jm.A06;
                Integer num = c98934jm.A05.A08;
                Iterator it = Collections.singletonList(c153067Dr).iterator();
                C40U c40u = new C40U(new C48987NeY(), interfaceC89934Hl, c98934jm.A07, c98934jm.A08, num, it);
                while (c40u.A00.hasNext()) {
                    c40u.A00();
                }
            }
        };
        this.A0B = r0;
        return r0;
    }

    @Override // p000X.InterfaceC164767mj
    public void Blh() {
        if (this.A09 == null) {
            throw AnonymousClass001.A0P("mByteArrayOutputStream is null");
        }
        HandlerC99004jt handlerC99004jtA00 = A00();
        ByteArrayOutputStream byteArrayOutputStream = this.A09;
        handlerC99004jtA00.removeMessages(1, byteArrayOutputStream);
        C18N.A1C(handlerC99004jtA00, byteArrayOutputStream, 1);
    }

    @Override // p000X.InterfaceC164767mj
    public void Blm() {
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC164767mj
    public void Bln(C1UH c1uh) {
        if (this.A09 == null) {
            throw AnonymousClass001.A0P("mByteArrayOutputStream is null");
        }
        if (this.A0A) {
            return;
        }
        this.A0A = true;
        HandlerC99004jt handlerC99004jtA00 = A00();
        ByteArrayOutputStream byteArrayOutputStream = this.A09;
        handlerC99004jtA00.sendMessageDelayed(handlerC99004jtA00.obtainMessage(1, byteArrayOutputStream), this.A00);
    }

    @Override // p000X.InterfaceC164767mj
    public void Blo(C1UH[] c1uhArr, int i, int i2) {
        if (this.A09 == null) {
            throw AnonymousClass001.A0P("mByteArrayOutputStream is null");
        }
        if (this.A0A) {
            return;
        }
        this.A0A = true;
        HandlerC99004jt handlerC99004jtA00 = A00();
        ByteArrayOutputStream byteArrayOutputStream = this.A09;
        handlerC99004jtA00.sendMessageDelayed(handlerC99004jtA00.obtainMessage(1, byteArrayOutputStream), this.A00);
    }

    @Override // p000X.InterfaceC164767mj
    public void Bmo(String str) {
        if (this.A09 != null) {
            HandlerC99004jt handlerC99004jtA00 = A00();
            ByteArrayOutputStream byteArrayOutputStream = this.A09;
            handlerC99004jtA00.removeMessages(1, byteArrayOutputStream);
            C18N.A1C(handlerC99004jtA00, byteArrayOutputStream, 1);
        }
    }

    @Override // p000X.InterfaceC164767mj
    public /* bridge */ /* synthetic */ void D0W(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) obj;
        if (this.A09 != byteArrayOutputStream) {
            this.A09 = byteArrayOutputStream;
            this.A0A = false;
        }
    }

    @Override // p000X.InterfaceC164767mj
    public void DFy() {
        if (this.A09 != null) {
            HandlerC99004jt handlerC99004jtA00 = A00();
            ByteArrayOutputStream byteArrayOutputStream = this.A09;
            handlerC99004jtA00.removeMessages(1, byteArrayOutputStream);
            C18N.A1C(handlerC99004jtA00, byteArrayOutputStream, 1);
        }
    }
}

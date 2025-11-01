package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.proxygen.LigerSamplePolicy;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.Qpt */
/* loaded from: classes10.dex */
public final class C54130Qpt implements Handler.Callback {
    public Handler A00;
    public Looper A01;
    public QEG A02;
    public HashMap A03;
    public HashMap A04;
    public volatile boolean A05;

    public void A00(InterfaceC55682Rmj interfaceC55682Rmj) {
        Handler handler;
        if (this.A05 || (handler = this.A00) == null) {
            return;
        }
        handler.removeMessages(1, interfaceC55682Rmj);
        HashMap map = this.A03;
        if (C18O.A1Y(map.get(interfaceC55682Rmj), true)) {
            AbstractC93734aB.A1U(interfaceC55682Rmj, map, false);
            C18N.A1C(handler, interfaceC55682Rmj, 2);
        }
        handler.sendMessageDelayed(handler.obtainMessage(1, interfaceC55682Rmj), LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        Number numberA0j;
        C24750yX.A0G(message, 0);
        int i = message.what;
        if (i == 1) {
            HashMap map = this.A04;
            Object obj = message.obj;
            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.onecamera.components.mediapipeline.gl.context.GlRenderMonitorElement");
            AbstractC93734aB.A1T(obj, map, System.currentTimeMillis());
            HashMap map2 = this.A03;
            Object obj2 = message.obj;
            C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.onecamera.components.mediapipeline.gl.context.GlRenderMonitorElement");
            AbstractC93734aB.A1U(obj2, map2, true);
            QEG qeg = this.A02;
            if (qeg != null) {
                Object obj3 = message.obj;
                C24750yX.A0K(obj3, "null cannot be cast to non-null type com.facebook.onecamera.components.mediapipeline.gl.context.GlRenderMonitorElement");
                InterfaceC55682Rmj interfaceC55682Rmj = (InterfaceC55682Rmj) obj3;
                C24750yX.A0G(interfaceC55682Rmj, 0);
                C51665OxI c51665OxI = qeg.A00;
                InterfaceC56158Rwx interfaceC56158Rwx = c51665OxI.A04;
                if (interfaceC56158Rwx != null) {
                    interfaceC56158Rwx.Bg6("media_pipeline_render_stuck", interfaceC55682Rmj.AlN(), null, AbstractC165607oQ.A06(interfaceC55682Rmj));
                }
                c51665OxI.A03.A00(PhV.A0U);
            }
        } else if (i == 2) {
            HashMap map3 = this.A04;
            Object obj4 = message.obj;
            C24750yX.A0K(obj4, "null cannot be cast to non-null type com.facebook.onecamera.components.mediapipeline.gl.context.GlRenderMonitorElement");
            Number numberA0j2 = AbstractC50863Ofy.A0j(obj4, map3);
            if (numberA0j2 != null) {
                long jA0K = AbstractC50863Ofy.A0K(numberA0j2.longValue()) + LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
                QEG qeg2 = this.A02;
                if (qeg2 != null) {
                    Object obj5 = message.obj;
                    C24750yX.A0K(obj5, "null cannot be cast to non-null type com.facebook.onecamera.components.mediapipeline.gl.context.GlRenderMonitorElement");
                    InterfaceC55682Rmj interfaceC55682Rmj2 = (InterfaceC55682Rmj) obj5;
                    C24750yX.A0G(interfaceC55682Rmj2, 0);
                    InterfaceC56158Rwx interfaceC56158Rwx2 = qeg2.A00.A04;
                    if (interfaceC56158Rwx2 != null) {
                        HashMap mapA0w = AnonymousClass001.A0w();
                        AbstractC44810L6p.A1N("render_stuck_time", mapA0w, jA0K);
                        interfaceC56158Rwx2.Bg6("media_pipeline_render_stuck_time", interfaceC55682Rmj2.AlN(), mapA0w, AbstractC165607oQ.A06(interfaceC55682Rmj2));
                        return true;
                    }
                }
            }
        } else if (i == 3) {
            HashMap map4 = this.A04;
            Iterator itA0t = C18O.A0t(map4);
            while (itA0t.hasNext()) {
                InterfaceC55682Rmj interfaceC55682Rmj3 = (InterfaceC55682Rmj) C18N.A0o(itA0t);
                if (C18O.A1Y(this.A03.get(interfaceC55682Rmj3), true) && (numberA0j = AbstractC50863Ofy.A0j(interfaceC55682Rmj3, map4)) != null) {
                    long jA0K2 = AbstractC50863Ofy.A0K(numberA0j.longValue()) + LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
                    QEG qeg3 = this.A02;
                    if (qeg3 != null) {
                        C24750yX.A0G(interfaceC55682Rmj3, 0);
                        InterfaceC56158Rwx interfaceC56158Rwx3 = qeg3.A00.A04;
                        if (interfaceC56158Rwx3 != null) {
                            HashMap mapA0w2 = AnonymousClass001.A0w();
                            AbstractC44810L6p.A1N("render_stuck_time", mapA0w2, jA0K2);
                            interfaceC56158Rwx3.Bg6("media_pipeline_render_stuck_forever", interfaceC55682Rmj3.AlN(), mapA0w2, AbstractC165607oQ.A06(interfaceC55682Rmj3));
                        }
                    }
                }
            }
            map4.clear();
            this.A03.clear();
            return true;
        }
        return true;
    }
}

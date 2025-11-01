package p000X;

import android.content.Context;
import android.os.Looper;
import com.facebook.papaya.client.ICallback;
import com.facebook.papaya.client.PapayaJNI;
import com.facebook.papaya.client.engine.IEngineFactory;
import com.facebook.papaya.log.LogSink;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.5iV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C118715iV {
    public Context A00;
    public ICallback A01;
    public C118675iR A02;
    public LogSink A03;
    public boolean A04;

    public final synchronized void A00() {
        if (C24750yX.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
            throw C18N.A0k();
        }
        if (!this.A04) {
            C118675iR c118675iR = this.A02;
            PapayaJNI.initialize(c118675iR.A06, c118675iR.A04, this.A00, c118675iR.A00, c118675iR.A05, c118675iR.A07, c118675iR.A01.A00());
            Iterator it = c118675iR.A03.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                String strA0j = AnonymousClass001.A0j(entryA13);
                IEngineFactory iEngineFactory = (IEngineFactory) entryA13.getValue();
                if (strA0j == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (iEngineFactory == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                PapayaJNI.registerEngine(strA0j, iEngineFactory);
            }
            PapayaJNI.addLogSink("global_log_sink", c118675iR.A02, this.A03);
            PapayaJNI.setCallback(this.A01);
            this.A04 = true;
        }
    }
}

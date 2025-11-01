package p000X;

import android.content.Context;
import com.facebook.rsys.audio.gen.AudioOutputRoute;
import java.util.Collections;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.9lE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203689lE {
    public static final C9U0 A00(Context context, C201509hJ c201509hJ, AbstractC201729hk abstractC201729hk, InterfaceC22218Ahv interfaceC22218Ahv, C210439zu c210439zu, Executor executor, boolean z, boolean z2) {
        C24750yX.A0I(context, interfaceC22218Ahv);
        C9U0 c9u0 = new C9U0();
        c9u0.A05 = new Object();
        c9u0.A07 = Collections.synchronizedCollection(AnonymousClass001.A0t());
        c9u0.A06 = AudioOutputRoute.UNKNOWN.identifier;
        c9u0.A08 = executor;
        c9u0.A0D = z;
        c9u0.A0E = abstractC201729hk.A01();
        c9u0.A0G = z2;
        c9u0.A03 = interfaceC22218Ahv;
        c9u0.A04 = c210439zu;
        c9u0.A02 = c201509hJ;
        C21294AFz c21294AFz = new C21294AFz();
        c21294AFz.A00 = c9u0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC190368xq abstractC190368xq = (AbstractC190368xq) c201509hJ.A00;
        abstractC190368xq.A02 = c21294AFz;
        C8C9 c8c9 = abstractC190368xq.A01;
        if (c8c9 != null) {
            c21294AFz.CwT(c8c9);
        }
        c9u0.A0F = abstractC201729hk.A02();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9u0;
    }
}

package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.service.model.FetchMessageParams;
import java.util.concurrent.Future;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GBX {
    public int A00;
    public FbUserSession A01;
    public C06G A02;
    public C06G A03;
    public C06G A04;
    public C51192Og A05;
    public HTL A06;
    public C0M4 A07;
    public C1OF A08;
    public C34674GdS A09;
    public C33944Fyb A0A;

    public static final GBX A00(Object obj) {
        GBX gbx = new GBX();
        gbx.A07 = C271818c.A00(65750);
        gbx.A08 = ECK.A0T();
        gbx.A06 = (HTL) AbstractC272018e.A05(115492);
        gbx.A00 = 0;
        gbx.A03 = new C06G();
        gbx.A05 = new C51192Og();
        gbx.A02 = new C06G();
        gbx.A04 = new C06G();
        gbx.A0A = new C33944Fyb(gbx);
        gbx.A01 = (FbUserSession) obj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gbx;
    }

    public void A01(Message message) {
        ThreadKey threadKey;
        String str = message.A1f;
        if (str == null || (threadKey = message.A0V) == null) {
            return;
        }
        synchronized (this) {
            C06G c06g = this.A03;
            if (c06g.contains(str)) {
                return;
            }
            C51192Og c51192Og = this.A05;
            Long l = (Long) c51192Og.get(str);
            long jA0E = C18P.A0E(this.A07);
            if (l == null || l.longValue() <= jA0E - 600000) {
                synchronized (this) {
                    c06g.add(str);
                    c51192Og.put(str, Long.valueOf(jA0E));
                    C06G c06g2 = this.A02;
                    FetchMessageParams fetchMessageParams = new FetchMessageParams();
                    fetchMessageParams.A01 = str;
                    fetchMessageParams.A00 = threadKey;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c06g2.add(fetchMessageParams);
                    this.A04.add(threadKey);
                    int i = this.A00 + 1;
                    this.A00 = i;
                    Bundle bundleA0G = C18N.A0G();
                    bundleA0G.putParcelableArray("FetchMessageParams", (Parcelable[]) c06g2.toArray(new FetchMessageParams[0]));
                    C34674GdS c34674GdS = this.A09;
                    if (c34674GdS != null) {
                        synchronized (c34674GdS) {
                            try {
                                Future future = c34674GdS.A0A;
                                if (future != null) {
                                    future.cancel(false);
                                    c34674GdS.A0A = null;
                                }
                                C47g c47g = c34674GdS.A05;
                                if (c47g != null) {
                                    c47g.cancel(false);
                                    c34674GdS.A05 = null;
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        this.A09 = null;
                    }
                    HTL htl = this.A06;
                    Context contextA00 = FbInjector.A00();
                    FbUserSession fbUserSession = this.A01;
                    C33944Fyb c33944Fyb = this.A0A;
                    AbstractC272018e.A0F(htl);
                    try {
                        C34674GdS c34674GdS2 = new C34674GdS();
                        c34674GdS2.A08 = C271818c.A00(16429);
                        c34674GdS2.A06 = ECG.A0C();
                        c34674GdS2.A01 = 0L;
                        c34674GdS2.A0B = false;
                        c34674GdS2.A02 = contextA00;
                        c34674GdS2.A07 = ECK.A0P();
                        c34674GdS2.A04 = fbUserSession;
                        c34674GdS2.A09 = c33944Fyb;
                        c34674GdS2.A00 = i;
                        c34674GdS2.A03 = bundleA0G;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        AbstractC272018e.A0D();
                        this.A09 = c34674GdS2;
                        if (!c34674GdS2.A0B) {
                            c34674GdS2.A0B = true;
                            C34674GdS.A00(c34674GdS2);
                        }
                    } catch (Throwable th2) {
                        AbstractC272018e.A0D();
                        throw th2;
                    }
                }
            }
        }
    }
}

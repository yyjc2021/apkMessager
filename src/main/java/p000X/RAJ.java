package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.mediapipeline.featureconfig.ProductFeatureConfig;
import com.facebook.cameracore.mediapipeline.services.weather.WeatherServiceDataSource;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.videocodec.effects.persistence.common.PersistedGLRenderer;
import com.google.common.collect.SingletonImmutableSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RAJ implements InterfaceC36363HPo {
    public static final Set A09;
    public static final Set A0A = new SingletonImmutableSet("FbMsqrdRenderer");
    public Context A00;
    public FbUserSession A01;
    public C53710QYr A02;
    public C174888Ek A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C8ER A08;

    static {
        HashSet hashSetA0x = AnonymousClass001.A0x();
        A09 = hashSetA0x;
        hashSetA0x.add(C174978Eu.class);
    }

    @Override // p000X.InterfaceC36363HPo
    public /* bridge */ /* synthetic */ InterfaceC22245AiP ALY(FbUserSession fbUserSession, PersistedGLRenderer persistedGLRenderer) {
        C8EY c8ey = new C8EY(C8EX.A03, 0, false);
        C174888Ek c174888Ek = this.A03;
        C32964Fg8 c32964Fg8 = (C32964Fg8) C28231Dh.A01(this.A00, 99727);
        C28051Cd c28051CdA00 = ((G7O) AbstractC272018e.A05(98659)).A00();
        QLG qlg = (QLG) c32964Fg8.A01(persistedGLRenderer.A00, QLG.class);
        C53710QYr c53710QYr = this.A02;
        if (c53710QYr == null) {
            R3P r3p = new R3P();
            r3p.setDeviceLocaleIdentifier(((C1D3) this.A05.get()).A04().toString());
            QYq qYqA00 = C53710QYr.A00(this.A00);
            qYqA00.A04 = new ProductFeatureConfig(0, false, false, false, true, true);
            qYqA00.A00(C51694OyM.A01, new C51694OyM(null));
            C48619NCr c48619NCr = C51687OyE.A01;
            C51687OyE c51687OyE = new C51687OyE();
            c51687OyE.A00 = r3p;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC53982QkK.A00(c48619NCr, qYqA00, c51687OyE);
            qYqA00.A00(AbstractC51709Oyc.A02, (AbstractC53982QkK) this.A04.get());
            C48619NCr c48619NCr2 = C51691OyI.A01;
            WeatherServiceDataSource weatherServiceDataSource = (WeatherServiceDataSource) this.A07.get();
            C51691OyI c51691OyI = new C51691OyI();
            c51691OyI.A00 = weatherServiceDataSource;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            qYqA00.A00(c48619NCr2, c51691OyI);
            qYqA00.A02 = new C47681MmR();
            AbstractC53982QkK.A02(qYqA00);
            c53710QYr = new C53710QYr(qYqA00);
            this.A02 = c53710QYr;
        }
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) this.A06.get();
        A2S a2s = new A2S();
        HashMap map = qlg.A0N;
        if (map != null) {
            a2s.A0c = AbstractC50863Ofy.A12(map);
        }
        String str = qlg.A0L;
        String str2 = qlg.A0M;
        String str3 = qlg.A0I;
        String str4 = qlg.A0J;
        boolean z = qlg.A0U;
        a2s.A0V = str;
        a2s.A0W = str2;
        a2s.A0S = str3;
        a2s.A0T = str4;
        a2s.A0k = z;
        a2s.A0j = qlg.A0T;
        a2s.A0E = qlg.A0C;
        a2s.A0N = qlg.A0E;
        String str5 = qlg.A0F;
        a2s.A05(str5);
        a2s.A0R = qlg.A0H;
        a2s.A06(qlg.A0G);
        a2s.A0i = qlg.A0S;
        a2s.A09 = qlg.A09;
        a2s.A0A = qlg.A0A;
        a2s.A0D = qlg.A0K;
        a2s.A0F = qlg.A0D;
        a2s.A05 = qlg.A08;
        a2s.A0m = qlg.A0V;
        a2s.A0e = qlg.A0O;
        a2s.A0n = qlg.A0W;
        if (qlg.A0R) {
            int i = qlg.A03;
            int i2 = qlg.A02;
            int i3 = qlg.A01;
            boolean z2 = qlg.A0P;
            a2s.A0g = true;
            a2s.A02 = i;
            a2s.A01 = i2;
            a2s.A00 = i3;
            a2s.A0f = z2;
        }
        QYq qYq = new QYq(c53710QYr);
        qYq.A00(C51702OyU.A05, new C51702OyU(new C51711Oyf(fbSharedPreferences, (C28051Cd) c28051CdA00.A06(str5)), new C51710Oye(), new C51710Oye(), new C51710Oye(), new C51710Oye()));
        if (qlg.A0Q) {
            C48619NCr c48619NCr3 = C51684OyB.A01;
            R3K r3k = new R3K(qlg.A07, qlg.A05, qlg.A04, qlg.A06, qlg.A00);
            C51684OyB c51684OyB = new C51684OyB();
            c51684OyB.A00 = r3k;
            qYq.A00(c48619NCr3, c51684OyB);
        }
        String str6 = qlg.A0B;
        if (!AbstractC29281Ij.A09(str6)) {
            qYq.A00(C51693OyL.A01, new C51693OyL(str6));
        }
        a2s.A04 = new C53710QYr(qYq);
        C209529xi c209529xi = new C209529xi(a2s);
        C8ES c8es = new C8ES(this.A08);
        c8es.A01(c174888Ek, c8ey);
        c8es.A01 = fbUserSession;
        c8es.A03 = c209529xi;
        return c8es.A00();
    }

    @Override // p000X.InterfaceC36363HPo
    public Set DEA() {
        return A0A;
    }
}

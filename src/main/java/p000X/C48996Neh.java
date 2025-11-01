package p000X;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.HandlerThread;
import com.facebook.common.time.RealtimeSinceBootClock;
import com.facebook.proxygen.LigerSamplePolicy;
import com.google.common.collect.EvictingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import redex.C$StoreFenceHelper;

/* renamed from: X.Neh */
/* loaded from: classes9.dex */
public final class C48996Neh implements InterfaceC50548OXz, OWR {
    public static final C48202Mvr A04;
    public NNS A00;
    public C48993Nee A01;
    public NPn A02;
    public final Context A03;

    static {
        Integer num = C0RG.A0C;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A04 = new C48202Mvr(null, num, null, 10000L, 50.0f, 0.6666667f, 0, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT, false, false, false, false, false);
    }

    public C48996Neh(Context context) {
        this.A03 = context;
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        C99214kJ c99214kJ = new C99214kJ(context, locationManager, true);
        HandlerThread handlerThread = new HandlerThread("FbLite:backgroundLooper", 9);
        AbstractC11190Tg.A00(handlerThread);
        C79O c79o = new C79O(AnonymousClass001.A0A(handlerThread));
        C79O c79o2 = new C79O(AnonymousClass001.A09());
        C17980lP c17980lP = C17980lP.A00;
        RealtimeSinceBootClock realtimeSinceBootClock = RealtimeSinceBootClock.A00;
        C48308Mz1 c48308Mz1 = new C48308Mz1();
        c48308Mz1.A00 = c17980lP;
        c48308Mz1.A01 = realtimeSinceBootClock;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        NNS nns = new NNS();
        nns.A01 = c99214kJ;
        nns.A00 = locationManager;
        nns.A03 = c48308Mz1;
        nns.A05 = null;
        nns.A04 = null;
        nns.A06 = null;
        nns.A07 = new EvictingQueue(10);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = nns;
        C24750yX.A0J(c17980lP, realtimeSinceBootClock);
        C47173Mdd c47173Mdd = new C47173Mdd();
        AbstractC22363AkO.A1U(c99214kJ, c17980lP, realtimeSinceBootClock, c79o);
        C18O.A1P(c79o2, 5, nns);
        C46174Lsj c46174Lsj = new C46174Lsj(c17980lP, realtimeSinceBootClock, c99214kJ, null, null, null, null, c47173Mdd, nns, null, null, c79o2, c79o);
        c46174Lsj.A02 = c99214kJ;
        c46174Lsj.A05 = c79o;
        c46174Lsj.A00 = locationManager;
        c46174Lsj.A06 = new AtomicBoolean();
        c46174Lsj.A03 = new NRK(c46174Lsj);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c46174Lsj;
    }

    @Override // p000X.InterfaceC50548OXz
    public InterfaceC50548OXz AIX() {
        return new C48996Neh(this.A03);
    }

    @Override // p000X.InterfaceC50548OXz
    public Location Ahh(String str) {
        C48673NGf c48673NGfA03 = this.A00.A03(AbstractC10760Rg.A0Z("FacebookGeoLocation:", str), MJh.A0j);
        if (c48673NGfA03 == null) {
            return null;
        }
        return new Location(c48673NGfA03.A00);
    }

    @Override // p000X.OWR
    public void C3G(MM9 mm9) {
    }

    @Override // p000X.OWR
    public void CDB(C48673NGf c48673NGf) {
        C48993Nee c48993Nee = this.A01;
        if (c48993Nee != null) {
            c48993Nee.A01(new Location(c48673NGf.A00));
        }
    }

    @Override // p000X.InterfaceC50548OXz
    public void CmR(C48993Nee c48993Nee, String str) {
        if (this.A01 != null) {
            throw AnonymousClass001.A0T("Only one listener can be set per instance of this class");
        }
        this.A01 = c48993Nee;
        this.A02.A0C(this, A04, str, MJh.A0j);
    }

    @Override // p000X.InterfaceC50548OXz
    public void DGy() {
        this.A02.A0B();
        this.A01 = null;
    }
}

package p000X;

import android.app.AlarmManager;
import android.content.Context;
import android.os.SystemClock;
import com.facebook.rti.common.time.RealtimeSinceBootClock;
import com.facebook.rti.push.service.FbnsServiceDelegate;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.15i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C264815i extends C13P {
    public C072109v A00;
    public C264715h A01;
    public C15t A02;
    public C16H A03;

    public void A01(C072109v c072109v, C0EH c0eh, C13Z c13z, AnonymousClass162 anonymousClass162) {
        this.A00 = c072109v;
        C07890Cs c07890Cs = (C07890Cs) AbstractC07800Ch.A00;
        Context context = c13z.A0B;
        C07870Cq c07870CqA02 = c07890Cs.A02();
        C24750yX.A0H(context, 1, c07870CqA02);
        C11K c11k = new C11K();
        c11k.A00 = context;
        c11k.A01 = c07870CqA02;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        super.A00(C11L.A01(c11k), c13z, FbnsServiceDelegate.A0G);
        C11T c11tA00 = AbstractC07930Cw.A00(context, c07870CqA02, C0RG.A01);
        C07900Ct c07900Ct = this.A05;
        C0DM c0dm = this.A06;
        C16H c16h = new C16H();
        c16h.A02 = c07900Ct;
        c16h.A00 = context;
        c16h.A01 = c07870CqA02;
        C11T c11tA002 = AbstractC07930Cw.A00(context, c07870CqA02, C0RG.A0N);
        String string = ((C07920Cv) c11tA002).getString("mqtt_version", "");
        String str = c0dm.A00;
        if (!string.equals(str)) {
            c16h.A02();
            C11S c11sAQE = c11tA002.AQE();
            c11sAQE.CkG("mqtt_version", str);
            c11sAQE.AGz();
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c16h;
        C254711j c254711j = this.A0W;
        RealtimeSinceBootClock realtimeSinceBootClock = this.A04;
        C072109v c072109v2 = this.A00;
        C071709r c071709r = this.A07;
        C15t c15t = new C15t();
        c15t.A03 = C072009u.A00;
        c15t.A09 = new ConcurrentHashMap();
        c15t.A08 = new C18570mT(c15t, 1);
        c15t.A01 = context;
        c15t.A07 = c254711j;
        C11L c11lA00 = c254711j.A00(AlarmManager.class, "alarm");
        if (!c11lA00.A04()) {
            throw AnonymousClass001.A0L("Cannot acquire Alarm service");
        }
        c15t.A00 = (AlarmManager) c11lA00.A03();
        c15t.A04 = c07870CqA02.A00(context, AbstractC07930Cw.A01(C0RG.A1O));
        c15t.A05 = realtimeSinceBootClock;
        c15t.A02 = c072109v2;
        c15t.A06 = c071709r;
        c15t.A0A = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = c15t;
        C256712d c256712d = this.A0H;
        RealtimeSinceBootClock realtimeSinceBootClock2 = this.A04;
        C10V c10v = super.A01;
        C264715h c264715h = new C264715h();
        c264715h.A07 = context.getPackageName();
        c264715h.A05 = c256712d;
        c264715h.A03 = realtimeSinceBootClock2;
        c264715h.A01 = c10v;
        c264715h.A00 = SystemClock.elapsedRealtime();
        c264715h.A02 = c11tA00;
        c264715h.A04 = c0eh;
        c264715h.A06 = anonymousClass162;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c264715h;
    }
}

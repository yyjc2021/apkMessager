package p000X;

import android.os.SystemClock;
import com.facebook.proxygen.TraceFieldType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class R42 implements InterfaceC13230bV {
    @Override // p000X.InterfaceC13230bV
    public Integer B1V() {
        return C0RG.A0G;
    }

    @Override // p000X.InterfaceC13230bV
    public /* synthetic */ boolean BRP(Integer num) {
        return false;
    }

    @Override // p000X.InterfaceC13230bV
    public void Chi(C19700oY c19700oY, EnumC20320pd enumC20320pd) throws JSONException {
        JSONObject jSONObjectA15;
        String str;
        long millis;
        C52845PuP c52845PuP;
        JSONObject jSONObjectA152 = AnonymousClass001.A15();
        jSONObjectA152.put("uptimeMillis", SystemClock.uptimeMillis());
        jSONObjectA152.put("currentTimeMillis", System.currentTimeMillis());
        C53501QKk c53501QKk = QDI.A01;
        if (c53501QKk != null) {
            ConcurrentLinkedQueue concurrentLinkedQueue = c53501QKk.A03;
            if (!concurrentLinkedQueue.isEmpty()) {
                ArrayList arrayListA1R = AnonymousClass177.A1R(concurrentLinkedQueue);
                Iterator it = concurrentLinkedQueue.iterator();
                while (it.hasNext()) {
                    AbstractC82143rW abstractC82143rW = (AbstractC82143rW) it.next();
                    C24750yX.A0F(abstractC82143rW);
                    if (abstractC82143rW instanceof C91774Qf) {
                        C91774Qf c91774Qf = (C91774Qf) abstractC82143rW;
                        jSONObjectA15 = AnonymousClass001.A15();
                        Map map = c91774Qf.A04;
                        Iterator itA12 = AnonymousClass001.A12(map);
                        while (itA12.hasNext()) {
                            AbstractC44813L6s.A1C(itA12, jSONObjectA15);
                        }
                        jSONObjectA15.put("type", c91774Qf.A03);
                        jSONObjectA15.put("thread", c91774Qf.A02);
                        jSONObjectA15.put("renderStateId", ((AbstractC82143rW) c91774Qf).A01);
                        jSONObjectA15.put("timestamp", c91774Qf.A01);
                        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                        str = TraceFieldType.Duration;
                        Object obj = map.get(TraceFieldType.Duration);
                        millis = timeUnit.toMillis((!(obj instanceof C52845PuP) || (c52845PuP = (C52845PuP) obj) == null) ? 0L : c52845PuP.A00);
                    } else if (abstractC82143rW instanceof C81993rC) {
                        C81993rC c81993rC = (C81993rC) abstractC82143rW;
                        jSONObjectA15 = AnonymousClass001.A15();
                        Iterator itA122 = AnonymousClass001.A12(c81993rC.A04);
                        while (itA122.hasNext()) {
                            AbstractC44813L6s.A1C(itA122, jSONObjectA15);
                        }
                        jSONObjectA15.put("type", c81993rC.A03);
                        jSONObjectA15.put("thread", c81993rC.A02);
                        jSONObjectA15.put("renderStateId", c81993rC.A01);
                        str = "timestamp";
                        millis = c81993rC.A00;
                    } else {
                        jSONObjectA15 = AnonymousClass001.A15();
                        arrayListA1R.add(jSONObjectA15);
                    }
                    jSONObjectA15.put(str, millis);
                    arrayListA1R.add(jSONObjectA15);
                }
                jSONObjectA152.put("events", new JSONArray((Collection) arrayListA1R));
            }
        }
        if (QDI.A00 != null && AbstractC53344QDa.A01 != 0) {
            JSONObject jSONObjectA153 = AnonymousClass001.A15();
            jSONObjectA153.put("count", AbstractC53344QDa.A01);
            jSONObjectA153.put(TraceFieldType.Duration, AbstractC53344QDa.A02);
            JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
            Iterator it2 = AbstractC53344QDa.A04.iterator();
            while (it2.hasNext()) {
                jSONArrayA12.put(((C52793PtT) it2.next()).A00());
            }
            jSONObjectA153.put("long_spans", jSONArrayA12);
            jSONObjectA152.put("main_thread_waits", jSONObjectA153);
        }
        String strA03 = C24750yX.A03(jSONObjectA152);
        if (c19700oY != null) {
            c19700oY.A0A(AbstractC19630oQ.A7C, strA03);
        }
    }
}

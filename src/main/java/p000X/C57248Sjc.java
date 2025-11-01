package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.Sjc */
/* loaded from: classes11.dex */
public final class C57248Sjc {
    public TE9 A00;
    public Map A01;

    public ArrayList A00(byte[] bArr) {
        Object c56636SMt;
        C24750yX.A0G(bArr, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        try {
            JSONObject jSONObject = new JSONObject(new String(bArr, AnonymousClass062.A05)).getJSONObject("data");
            C24750yX.A0C(jSONObject);
            Iterator<E> it = new C56499SBf(jSONObject).A07("slide_delta_processor", C56498SBe.class).iterator();
            while (it.hasNext()) {
                C56498SBe c56498SBe = (C56498SBe) it.next();
                C24750yX.A0F(c56498SBe);
                Function1 function1 = (Function1) this.A01.get(c56498SBe.A0B("__typename"));
                if (function1 == null) {
                    Long lA0g = AbstractC18180ln.A0g(c56498SBe.A0B(AbstractC50862Ofx.A00(49)));
                    if (lA0g == null) {
                        c56636SMt = AbstractC22358AkJ.A0q("Sequence ID is null", "MessengerUQPPUnsupportedDeltaApplicatorFactory");
                    } else {
                        long jLongValue = lA0g.longValue();
                        c56498SBe.A0B("__typename");
                        C59247Tkq c59247Tkq = new C59247Tkq();
                        c59247Tkq.A00 = jLongValue;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c56636SMt = new C56636SMt(c59247Tkq);
                    }
                } else {
                    c56636SMt = (AbstractC40741JQk) function1.invoke(c56498SBe);
                }
                arrayListA0t.add(c56636SMt);
            }
            return arrayListA0t;
        } catch (Exception e) {
            arrayListA0t.add(AbstractC22358AkJ.A0q(AbstractC10760Rg.A1C("Failed to parse delta: ", e), "MessengerDeltaParser"));
            return arrayListA0t;
        }
    }
}

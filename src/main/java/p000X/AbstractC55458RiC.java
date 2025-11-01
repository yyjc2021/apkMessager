package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.json.JsonObject;

/* renamed from: X.RiC */
/* loaded from: classes10.dex */
public abstract class AbstractC55458RiC extends AbstractC55099RaG {
    public final String A0H() {
        ArrayList arrayList = this.A01;
        return arrayList.isEmpty() ? "$" : AbstractC12100Xa.A0b(".", "$.", "", arrayList, null, -1);
    }

    public String A0I(SerialDescriptor serialDescriptor, int i) {
        String next;
        Number numberA0m;
        if (this instanceof C55460RiG) {
            return String.valueOf(i);
        }
        if (!(this instanceof C55462RiI)) {
            return serialDescriptor.AlO(i);
        }
        C55462RiI c55462RiI = (C55462RiI) this;
        if (c55462RiI instanceof C55461RiH) {
            return C18N.A0w(((C55461RiH) c55462RiI).A02, i / 2);
        }
        C5I4 c5i4 = ((AbstractC55432Rhm) c55462RiI).A01;
        C24750yX.areEqual(serialDescriptor.AvE(), C5IL.A00);
        String strAlO = serialDescriptor.AlO(i);
        if (((AbstractC55432Rhm) c55462RiI).A02.A0E) {
            JsonObject jsonObject = c55462RiI.A02;
            if (!jsonObject.keySet().contains(strAlO)) {
                Map map = (Map) c5i4.A01.A00(new C55050RYn(serialDescriptor, c5i4), serialDescriptor, C5IR.A00);
                Iterator<String> it = jsonObject.keySet().iterator();
                while (true) {
                    next = null;
                    if (!it.hasNext() || ((numberA0m = C18N.A0m((next = it.next()), map)) != null && numberA0m.intValue() == i)) {
                        break;
                    }
                }
                String str = next;
                if (str != null) {
                    return str;
                }
            }
        }
        return strAlO;
    }
}

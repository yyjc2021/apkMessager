package p000X;

import android.util.SparseIntArray;
import com.facebook.mqttlite.MqttServiceDelegate;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.util.List;

/* renamed from: X.2u4 */
/* loaded from: classes2.dex */
public final class C63462u4 implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f228$t;
    public final Object A00;

    public C63462u4(Object obj, int i) {
        this.f228$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC12750aj
    public final Object get() throws NumberFormatException {
        String str;
        int i;
        switch (this.f228$t) {
            case 2:
                InterfaceC12750aj interfaceC12750aj = (InterfaceC12750aj) this.A00;
                C3BO c3bo = new C3BO();
                c3bo.A01 = new SparseIntArray();
                c3bo.A00 = new SparseIntArray();
                if (interfaceC12750aj != null) {
                    C3LT c3lt = (C3LT) interfaceC12750aj.get();
                    if (c3lt != null) {
                        List<C78023jr> list = c3lt.A03;
                        c3bo.A01 = new SparseIntArray(list.size());
                        c3bo.A00 = new SparseIntArray(C3LT.A00(c3lt).size());
                        for (C78023jr c78023jr : list) {
                            int i2 = c78023jr.A03;
                            c3bo.A01.put((i2 << 12) + c78023jr.A04, c78023jr.A07);
                            c3bo.A00.put(i2, c78023jr.A02);
                        }
                        c3bo.A02 = true;
                        return c3bo;
                    }
                    str = "Failed to create state. The ParamsMapList was null";
                } else {
                    str = "Failed to create state. The ParamsMapListProvider was null";
                }
                C18960nH.A0E("MobileConfigStableSpecifierTranslation", str);
                return c3bo;
            case 3:
                return ((MqttServiceDelegate) this.A00).A03.get();
            case 4:
                return ((C3TR) this.A00).A00();
            case 5:
                C0M4 c0m4 = (C0M4) this.A00;
                boolean z = C1FS.A00;
                return new C92414Tu(c0m4);
            default:
                C29521Jt c29521Jt = (C29521Jt) this.A00;
                C0M4 c0m42 = c29521Jt.A01;
                InterfaceC76533fV interfaceC76533fV = (InterfaceC76533fV) (C18N.A1W(C18N.A0Q(c0m42), C29521Jt.A05) ? c29521Jt.A03 : c29521Jt.A02).get();
                try {
                    FbSharedPreferences fbSharedPreferencesA0Q = C18N.A0Q(c0m42);
                    C28051Cd c28051Cd = C29521Jt.A09;
                    C24750yX.A0G(c28051Cd, 1);
                    i = Integer.parseInt(((C19F) fbSharedPreferencesA0Q).A3Y(c28051Cd, "-1"));
                } catch (NumberFormatException e) {
                    AbstractC19000nL.A04("QPLOverlay", "Failed to parse auto dismiss delay", e);
                    i = -1;
                }
                interfaceC76533fV.DHd(i);
                return interfaceC76533fV;
        }
    }
}

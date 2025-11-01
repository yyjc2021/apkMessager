package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.5PI */
/* loaded from: classes4.dex */
public final class C5PI extends AbstractC72213Tn {
    public Map A00;
    public final C273418w A01;
    public final C0M4 A02;
    public final C0M4 A03;

    public C5PI() {
        C32411Zu c32411Zu = (C32411Zu) AbstractC272018e.A05(67165);
        C24750yX.A0G(c32411Zu, 1);
        super.A02 = c32411Zu;
        super.A00 = new C1HG(c32411Zu.A00);
        super.A01 = c32411Zu.A01("remote_wipe");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A02 = AbstractC93734aB.A0b();
        this.A03 = C273518x.A00(131090);
        this.A01 = C273518x.A00(131128);
    }

    public static final void A00(Map map, JSONObject jSONObject, int i) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String strA0h = AnonymousClass001.A0h(itKeys);
            String string = jSONObject.getString(strA0h);
            C24750yX.A0F(strA0h);
            int length = strA0h.length() - 1;
            int i2 = 0;
            boolean z = false;
            while (i2 <= length) {
                int i3 = length;
                if (!z) {
                    i3 = i2;
                }
                boolean zA1K = AbstractC93764aE.A1K(strA0h, i3);
                if (z) {
                    if (!zA1K) {
                        break;
                    } else {
                        length--;
                    }
                } else if (zA1K) {
                    i2++;
                } else {
                    z = true;
                }
            }
            String strA00 = AbstractC118025go.A00(i, AbstractC93754aD.A0o(length, i2, strA0h));
            C24750yX.A0F(string);
            String strA01 = AbstractC118025go.A01(string);
            if (strA00 != null) {
                map.put(strA00, strA01);
            }
        }
    }

    @Override // p000X.AbstractC72213Tn
    public synchronized Map A01() {
        Map map;
        if (this.A00 == null) {
            InterfaceC90164Io interfaceC90164Io = (InterfaceC90164Io) this.A02.get();
            C1Ed c1Ed = (C1Ed) this.A03.get();
            HashMap mapA0w = AnonymousClass001.A0w();
            this.A00 = mapA0w;
            MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164Io;
            mapA0w.putAll(AbstractC118025go.A03(mobileConfigUnsafeContext.BGD(36876189772022492L), 4));
            Map map2 = this.A00;
            if (map2 == null) {
                C24750yX.A0O("_cleanupPaths");
            } else {
                map2.putAll(AbstractC118025go.A03(mobileConfigUnsafeContext.BGD(36876189771956955L), 5));
                Map map3 = this.A00;
                if (map3 == null) {
                    C24750yX.A0O("_cleanupPaths");
                } else {
                    map3.putAll(AbstractC118025go.A03(mobileConfigUnsafeContext.BGD(36876189771891418L), 3));
                    Map map4 = this.A00;
                    if (map4 == null) {
                        C24750yX.A0O("_cleanupPaths");
                    } else {
                        map4.putAll(AbstractC118025go.A03(mobileConfigUnsafeContext.BGD(36876189772088029L), -1));
                        Map map5 = this.A00;
                        if (map5 == null) {
                            C24750yX.A0O("_cleanupPaths");
                        } else {
                            map5.putAll(AbstractC118025go.A03(c1Ed.BGD(18861795557245665L), 4));
                            Map map6 = this.A00;
                            if (map6 == null) {
                                C24750yX.A0O("_cleanupPaths");
                            } else {
                                map6.putAll(AbstractC118025go.A03(c1Ed.BGD(18861795557180128L), 5));
                                Map map7 = this.A00;
                                if (map7 == null) {
                                    C24750yX.A0O("_cleanupPaths");
                                } else {
                                    map7.putAll(AbstractC118025go.A03(c1Ed.BGD(18861795557114591L), 3));
                                    Map map8 = this.A00;
                                    if (map8 == null) {
                                        C24750yX.A0O("_cleanupPaths");
                                    } else {
                                        map8.putAll(AbstractC118025go.A03(c1Ed.BGD(18861795557311202L), -1));
                                        String strBGD = mobileConfigUnsafeContext.BGD(36876189772939998L);
                                        C24750yX.A0C(strBGD);
                                        if (strBGD.length() == 0) {
                                            map = this.A00;
                                            if (map == null) {
                                                C24750yX.A0O("_cleanupPaths");
                                            }
                                        } else {
                                            try {
                                                JSONObject jSONObjectA18 = C18N.A18(strBGD);
                                                JSONObject jSONObject = jSONObjectA18.getJSONObject("root");
                                                C24750yX.A0C(jSONObject);
                                                Map map9 = this.A00;
                                                if (map9 == null) {
                                                    C24750yX.A0O("_cleanupPaths");
                                                } else {
                                                    A00(map9, jSONObject, 4);
                                                    JSONObject jSONObject2 = jSONObjectA18.getJSONObject("caches");
                                                    C24750yX.A0C(jSONObject2);
                                                    Map map10 = this.A00;
                                                    if (map10 == null) {
                                                        C24750yX.A0O("_cleanupPaths");
                                                    } else {
                                                        A00(map10, jSONObject2, 3);
                                                        JSONObject jSONObject3 = jSONObjectA18.getJSONObject("files");
                                                        C24750yX.A0C(jSONObject3);
                                                        Map map11 = this.A00;
                                                        if (map11 == null) {
                                                            C24750yX.A0O("_cleanupPaths");
                                                        } else {
                                                            A00(map11, jSONObject3, 5);
                                                            JSONObject jSONObject4 = jSONObjectA18.getJSONObject("unsafe");
                                                            C24750yX.A0C(jSONObject4);
                                                            Map map12 = this.A00;
                                                            if (map12 == null) {
                                                                C24750yX.A0O("_cleanupPaths");
                                                            } else {
                                                                A00(map12, jSONObject4, -1);
                                                            }
                                                        }
                                                    }
                                                }
                                                throw C0RU.createAndThrow();
                                            } catch (JSONException unused) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            throw C0RU.createAndThrow();
        }
        map = this.A00;
        if (map == null) {
            C24750yX.A0O("_cleanupPaths");
            throw C0RU.createAndThrow();
        }
        return map;
    }

    @Override // p000X.AbstractC72213Tn
    public boolean A02(String str, String str2) {
        boolean zA0Q = C24750yX.A0Q(0, str, str2);
        try {
            ((LightweightQuickPerformanceLogger) C273418w.A0D(this.A01)).markerStart(38477987);
            boolean zA02 = super.A02(str, str2);
            if (((LightweightQuickPerformanceLogger) C273418w.A0D(this.A01)).isMarkerOn(38477987, zA0Q)) {
                ((LightweightQuickPerformanceLogger) C273418w.A0D(this.A01)).markerAnnotate(38477987, "path", str);
                ((LightweightQuickPerformanceLogger) C273418w.A0D(this.A01)).markerAnnotate(38477987, "hash", str2);
                ((LightweightQuickPerformanceLogger) C273418w.A0D(this.A01)).markerAnnotate(38477987, "cleaned", zA02);
            }
            ((LightweightQuickPerformanceLogger) C273418w.A0D(this.A01)).markerEnd(38477987, (short) 2);
            return zA02;
        } catch (Throwable th) {
            if (((LightweightQuickPerformanceLogger) C273418w.A0D(this.A01)).isMarkerOn(38477987, zA0Q)) {
                ((LightweightQuickPerformanceLogger) C273418w.A0D(this.A01)).markerAnnotate(38477987, "path", str);
                ((LightweightQuickPerformanceLogger) C273418w.A0D(this.A01)).markerAnnotate(38477987, "hash", str2);
                ((LightweightQuickPerformanceLogger) C273418w.A0D(this.A01)).markerAnnotate(38477987, "cleaned", false);
            }
            ((LightweightQuickPerformanceLogger) C273418w.A0D(this.A01)).markerEnd(38477987, (short) 2);
            throw th;
        }
    }
}

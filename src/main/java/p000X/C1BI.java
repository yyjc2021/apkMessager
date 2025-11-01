package p000X;

import android.content.Context;
import android.os.HandlerThread;
import android.util.Pair;
import com.facebook.inject.FbInjector;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1BI */
/* loaded from: classes2.dex */
public final class C1BI {
    public final Boolean A00;
    public final Boolean A01;
    public final ArrayList A02;
    public final HashMap A03;

    /* JADX WARN: Removed duplicated region for block: B:116:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1BI() throws JSONException {
        Pair pairCreate;
        int i;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0G(contextA00, 0);
        String str = C16320gt.A01(contextA00).A2L;
        if (str != null) {
            Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24750yX.A0G(contextA002, 0);
            Boolean boolValueOf = Boolean.valueOf(C16320gt.A01(contextA002).A4D);
            Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24750yX.A0G(contextA003, 0);
            Boolean boolValueOf2 = Boolean.valueOf(C16320gt.A01(contextA003).A4t);
            Context contextA004 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
            C24750yX.A0G(contextA004, 0);
            String str2 = C16320gt.A01(contextA004).A2K;
            if (str2 != null) {
                this.A00 = boolValueOf;
                this.A01 = boolValueOf2;
                str = str2.isEmpty() ? str : str2;
                ArrayList arrayList = null;
                if (!str.isEmpty()) {
                    try {
                        JSONArray jSONArray = new JSONObject(str).getJSONArray("groups");
                        HashMap map = new HashMap();
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i2);
                            try {
                                i = jSONObject.getInt("priority");
                            } catch (JSONException unused) {
                                i = EnumC275419y.A02.androidThreadPriority;
                            }
                            C78563ku c78563ku = new C78563ku(jSONObject.getString("name"), i);
                            JSONArray jSONArray2 = jSONObject.getJSONArray("handlers");
                            for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                                String string = jSONArray2.getString(i3);
                                if (string.endsWith("*")) {
                                    arrayList2.add(Pair.create(string.substring(0, string.length() - 1), c78563ku));
                                } else {
                                    map.put(string, c78563ku);
                                }
                            }
                        }
                        Collections.sort(arrayList2, new C62702se(2));
                        pairCreate = Pair.create(map, arrayList2);
                    } catch (Exception e) {
                        C117015ee.A00("FbHandlerThreadCache", null, e);
                    }
                    if (pairCreate != null) {
                        this.A03 = (HashMap) pairCreate.first;
                        arrayList = (ArrayList) pairCreate.second;
                    } else {
                        this.A03 = boolValueOf.booleanValue() ? AnonymousClass001.A0w() : null;
                    }
                }
                this.A02 = arrayList;
                return;
            }
            C16390h0.A00(str2);
        } else {
            C16390h0.A00(str);
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x006e A[Catch: all -> 0x009c, TryCatch #0 {, blocks: (B:65:0x001d, B:68:0x0027, B:70:0x002c, B:72:0x0033, B:74:0x0043, B:75:0x0048, B:77:0x004d, B:79:0x0055, B:83:0x0066, B:82:0x005d, B:84:0x0069, B:90:0x0078, B:92:0x0080, B:95:0x0087, B:87:0x006e), top: B:101:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0087 A[Catch: all -> 0x009c, TRY_LEAVE, TryCatch #0 {, blocks: (B:65:0x001d, B:68:0x0027, B:70:0x002c, B:72:0x0033, B:74:0x0043, B:75:0x0048, B:77:0x004d, B:79:0x0055, B:83:0x0066, B:82:0x005d, B:84:0x0069, B:90:0x0078, B:92:0x0080, B:95:0x0087, B:87:0x006e), top: B:101:0x001d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public HandlerThread A00(C4ER c4er, String str, int i) {
        HandlerThread handlerThreadAIn;
        HashMap map = this.A03;
        if (map == null && this.A02 == null && !this.A00.booleanValue()) {
            HandlerThread handlerThreadAIn2 = c4er.AIn(str, i, false);
            handlerThreadAIn2.getThreadId();
            return handlerThreadAIn2;
        }
        synchronized (this) {
            C78563ku c78563ku = map != null ? (C78563ku) map.get(str) : null;
            if (c78563ku == null) {
                ArrayList arrayList = this.A02;
                c78563ku = null;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            break;
                        }
                        Pair pair = (Pair) arrayList.get(i2);
                        if (str.startsWith((String) pair.first)) {
                            c78563ku = (C78563ku) pair.second;
                            break;
                        }
                        i2++;
                    }
                }
            }
            if (c78563ku != null) {
                WeakReference weakReference = c78563ku.A00;
                handlerThreadAIn = weakReference != null ? null : (HandlerThread) weakReference.get();
                if (handlerThreadAIn != null || (this.A01.booleanValue() && handlerThreadAIn.getLooper() == null)) {
                    handlerThreadAIn = c4er.AIn(c78563ku.A02, c78563ku.A01, true);
                    handlerThreadAIn.getThreadId();
                    c78563ku.A00 = new WeakReference(handlerThreadAIn);
                }
            } else if (this.A00.booleanValue()) {
                c78563ku = new C78563ku(str, i);
                if (map != null) {
                    map.put(str, c78563ku);
                }
                WeakReference weakReference2 = c78563ku.A00;
                if (weakReference2 != null) {
                }
                if (handlerThreadAIn != null) {
                    handlerThreadAIn = c4er.AIn(c78563ku.A02, c78563ku.A01, true);
                    handlerThreadAIn.getThreadId();
                    c78563ku.A00 = new WeakReference(handlerThreadAIn);
                }
            } else {
                handlerThreadAIn = c4er.AIn(str, i, false);
                handlerThreadAIn.getThreadId();
            }
        }
        return handlerThreadAIn;
    }
}

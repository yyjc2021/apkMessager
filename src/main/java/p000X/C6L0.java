package p000X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.media3.common.util.Util;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.6L0 */
/* loaded from: classes4.dex */
public final class C6L0 extends AbstractC50897Ogb implements Handler.Callback {
    public List A00;
    public final Handler A01;
    public final C132446Kx A02;

    public C6L0(Looper looper, InterfaceC132456Ky interfaceC132456Ky, C132446Kx c132446Kx, String str) {
        super(new C6L1(looper, interfaceC132456Ky, c132446Kx));
        this.A01 = looper == null ? null : new Handler(looper, this);
        this.A02 = c132446Kx;
        if (str == null || str.isEmpty()) {
            return;
        }
        try {
            this.A00 = A00(str);
        } catch (JSONException unused) {
            Log.e("HeroMetadataRenderer", "Error in parsing IMF spec");
        }
    }

    public static final ArrayList A00(String str) throws JSONException {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        JSONArray jSONArray = C18N.A18(str).getJSONObject("trackCompositions").getJSONArray("4");
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i).getJSONObject("dataTrack");
            String string = jSONObject.getString("trackName");
            JSONObject jSONObjectA18 = C18N.A18(jSONObject.getString("trackDataJson"));
            String string2 = jSONObjectA18.getString("stickerType");
            String string3 = jSONObjectA18.getString(ECE.A00(19));
            C24750yX.A0F(string2);
            C24750yX.A0F(string3);
            C18P.A1I(string2, string3);
            JSONArray jSONArray2 = jSONObject.getJSONArray("dataSegments");
            int length2 = jSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
                jSONObject2.getJSONObject("timeRange").getJSONObject("startTime").getLong("timeValue");
                jSONObject2.getJSONObject("timeRange").getJSONObject("endTime").getLong("timeValue");
                JSONObject jSONObjectA182 = C18N.A18(jSONObject2.getString("segmentDataJson"));
                C24750yX.A0F(string);
                jSONObjectA182.getDouble("relativeX");
                jSONObjectA182.getDouble("relativeY");
                jSONObjectA182.getDouble("relativeWidth");
                jSONObjectA182.getDouble("relativeHeight");
                jSONObjectA182.getDouble("rotationDegrees");
                C24750yX.A0G(string, 1);
                C7NA c7na = new C7NA();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c7na);
            }
        }
        return arrayListA0t;
    }

    @Override // p000X.AbstractC50897Ogb, p000X.InterfaceC56110RwA
    public void Cpp(long j, long j2) {
        List list = this.A00;
        if (list != null) {
            UUID uuid = AbstractC51151Ol2.A04;
            long jA0C = Util.A0C(j);
            Handler handler = this.A01;
            if (handler != null) {
                AbstractC93734aB.A1I(handler, Long.valueOf(jA0C), 1);
            } else {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            }
        }
        super.Cpp(j, j2);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        List list;
        if (message.what != 1) {
            throw new IllegalStateException();
        }
        if (message.obj != null && (list = this.A00) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        return true;
    }
}

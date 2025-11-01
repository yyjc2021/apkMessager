package p000X;

import android.text.TextUtils;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.NfV */
/* loaded from: classes9.dex */
public final class C49039NfV implements InterfaceC50508OVz {

    /* renamed from: $t */
    public final int f2870$t;
    public final Object A00;

    public C49039NfV(Object obj, int i) {
        this.f2870$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC50508OVz
    public void C4R() {
        switch (this.f2870$t) {
            case 0:
                NOT notA00 = NOT.A00();
                C49134NhH c49134NhH = (C49134NhH) this.A00;
                notA00.A07(c49134NhH.A00, c49134NhH.A03);
                break;
            case 1:
                break;
            default:
                LV0.A00((LV0) this.A00);
                break;
        }
    }

    @Override // p000X.InterfaceC50508OVz
    public void CQQ(String str) throws JSONException {
        LV0 lv0;
        try {
            switch (this.f2870$t) {
                case 0:
                    if (str != null) {
                        ((C49134NhH) this.A00).A03.put("image_urls", str);
                    }
                    NOT notA00 = NOT.A00();
                    C49134NhH c49134NhH = (C49134NhH) this.A00;
                    notA00.A07(c49134NhH.A00, c49134NhH.A03);
                    return;
                case 1:
                    return;
                case 2:
                    if (!TextUtils.isEmpty(str)) {
                        lv0 = (LV0) this.A00;
                        if (lv0.A0G) {
                            JSONObject jSONObjectA18 = C18N.A18(str);
                            Iterator<String> itKeys = jSONObjectA18.keys();
                            while (itKeys.hasNext()) {
                                String strA0h = AnonymousClass001.A0h(itKeys);
                                JSONObject jSONObject = jSONObjectA18.getJSONObject(strA0h);
                                int i = jSONObject.getInt(Property.ICON_TEXT_FIT_WIDTH);
                                int i2 = jSONObject.getInt(Property.ICON_TEXT_FIT_HEIGHT);
                                if (i != 0 || i2 != 0) {
                                    Map map = lv0.A0A;
                                    long j = i;
                                    O6B o6b = new O6B();
                                    o6b.width = j;
                                    o6b.height = i2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    map.put(strA0h, o6b);
                                }
                            }
                            break;
                        }
                    } else {
                        return;
                    }
                    break;
                case 3:
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    lv0 = (LV0) this.A00;
                    if (lv0.A0G) {
                        JSONObject jSONObjectA182 = C18N.A18(str);
                        lv0.A06 = jSONObjectA182.getString("text_and_dom");
                        lv0.A08 = jSONObjectA182.getString("text_only");
                        lv0.A07 = jSONObjectA182.getString("dom_only");
                        break;
                    } else {
                        return;
                    }
                default:
                    if (str == null) {
                        return;
                    }
                    lv0 = (LV0) this.A00;
                    if (lv0.A0G) {
                        JSONArray jSONArray = new JSONArray(str);
                        if (jSONArray.length() >= 2) {
                            lv0.A05 = jSONArray.getString(0);
                            lv0.A04 = jSONArray.getString(1);
                            break;
                        } else {
                            jSONArray.length();
                            return;
                        }
                    }
                    break;
            }
        } catch (JSONException unused) {
        }
        LV0.A00(lv0);
    }
}

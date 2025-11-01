package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.assistant.stella.ipc.common.model.StellaMediaItem;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.proxygen.TraceFieldType;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.IOException;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.F4k */
/* loaded from: classes7.dex */
public final class C32185F4k extends GSH {
    public final C0M4 A02 = AbstractC93734aB.A0b();
    public final C0M4 A01 = C271818c.A00(65777);
    public final C0M4 A00 = ECG.A0C();

    /* JADX WARN: Removed duplicated region for block: B:114:0x015a  */
    @Override // p000X.GSH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ListenableFuture handleRequest(Context context, C32759Fb1 c32759Fb1, JSONObject jSONObject, FbUserSession fbUserSession) {
        FN3 fn3;
        boolean z;
        if (jSONObject != null) {
            boolean zOptBoolean = jSONObject.optBoolean("is_group_thread", false);
            boolean zOptBoolean2 = jSONObject.optBoolean("is_e2ee", true);
            boolean zOptBoolean3 = jSONObject.optBoolean("is_self", false);
            String strOptString = jSONObject.optString("recipient_id");
            String strOptString2 = jSONObject.optString("message_text");
            int iOptInt = jSONObject.optInt(AnonymousClass000.A00(29));
            String strOptString3 = jSONObject.optString(AbstractC93724aA.A00(144));
            String strOptString4 = jSONObject.optString("media_items", "");
            boolean zIsEmpty = TextUtils.isEmpty(strOptString4);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (!zIsEmpty) {
                try {
                    List<AbstractMap> list = (List) C37991kY.A00().A0S(strOptString4, List.class);
                    if (list == null) {
                        C18960nH.A0E("InboxMessageUtils", "Media Item list is null");
                    } else {
                        for (AbstractMap abstractMap : list) {
                            int iA01 = abstractMap.get(Property.ICON_TEXT_FIT_WIDTH) != null ? AnonymousClass001.A01(abstractMap.get(Property.ICON_TEXT_FIT_WIDTH)) : 0;
                            int iA012 = abstractMap.get(Property.ICON_TEXT_FIT_HEIGHT) != null ? AnonymousClass001.A01(abstractMap.get(Property.ICON_TEXT_FIT_HEIGHT)) : 0;
                            long jA07 = abstractMap.get("durationMs") != null ? AnonymousClass001.A07(abstractMap.get("durationMs")) : 0L;
                            String strA17 = AbstractC93734aB.A17(TraceFieldType.Uri, abstractMap);
                            String strA172 = AbstractC93734aB.A17("thumbnailUri", abstractMap);
                            StellaMediaItem stellaMediaItem = new StellaMediaItem();
                            stellaMediaItem.uri = strA17;
                            stellaMediaItem.height = iA012;
                            stellaMediaItem.width = iA01;
                            stellaMediaItem.thumbnailUri = strA172;
                            stellaMediaItem.mediaDurationMs = jA07;
                            arrayListA0t.add(stellaMediaItem);
                        }
                    }
                } catch (IOException e) {
                    C18960nH.A0Q("InboxMessageUtils", e, "Failed to parse result");
                }
            }
            String strOptString5 = jSONObject.optString("photo_uri", "");
            if (!TextUtils.isEmpty(strOptString5)) {
                int iOptInt2 = jSONObject.optInt("media_height", 0);
                int iOptInt3 = jSONObject.optInt("media_width", 0);
                String strOptString6 = jSONObject.optString("media_thumbnail_uri");
                long jOptLong = jSONObject.optLong("media_duration_ms", 0L);
                StellaMediaItem stellaMediaItem2 = new StellaMediaItem();
                stellaMediaItem2.uri = strOptString5;
                stellaMediaItem2.height = iOptInt2;
                stellaMediaItem2.width = iOptInt3;
                stellaMediaItem2.thumbnailUri = strOptString6;
                stellaMediaItem2.mediaDurationMs = jOptLong;
                arrayListA0t.add(stellaMediaItem2);
            }
            if (zOptBoolean3) {
                strOptString = ((FbUserSessionImpl) fbUserSession).A00;
            }
            if (arrayListA0t.size() >= 1) {
                String[] strArrA00 = AbstractC105624xc.A00(context, new String[]{"android.permission.READ_EXTERNAL_STORAGE"});
                int length = strArrA00.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        z = true;
                        break;
                    }
                    if (!((L77) this.A01.get()).A08(strArrA00[i])) {
                        z = false;
                        break;
                    }
                    i++;
                }
                if (!z) {
                    fn3 = FN3.A0F;
                }
            }
            boolean z2 = true;
            if (TextUtils.isEmpty(strOptString2)) {
                boolean z3 = arrayListA0t.isEmpty();
                if (!TextUtils.isEmpty(strOptString) && !z3) {
                    z2 = false;
                }
                if (!z2) {
                    GSJ gsjA00 = GSJ.A00(context, FKA.A00, c32759Fb1.A03, c32759Fb1.A01, 300L);
                    gsjA00.A05();
                    C48402Bh c48402BhA00 = ((C32873Fdl) AbstractC272018e.A07(context, 100383)).A00(C18N.A0B(C18N.A0N(this.A02), 36594332542896297L));
                    C35931H7v c35931H7v = new C35931H7v(context, fbUserSession, this, strOptString, zOptBoolean2, zOptBoolean);
                    C0M4 c0m4 = this.A00;
                    C2AC c2acA0n = ECI.A0n(c0m4, new H80(context, fbUserSession, this, gsjA00, strOptString2, strOptString3, arrayListA0t, iOptInt), ECI.A0n(c0m4, c35931H7v, c48402BhA00));
                    C1E6.A0C(c0m4, new EGA(26, fbUserSession, gsjA00, this), c2acA0n);
                    return c2acA0n;
                }
                fn3 = FN3.A0B;
            }
        } else {
            fn3 = FN3.A0B;
        }
        return C1E6.A09(GSH.error(fn3));
    }
}

package p000X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.plugins.fbstorieseditor.impl.MontageFbStoriesEditorLauncherImpl;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.F9f, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32280F9f extends AbstractC41993JtO {
    public L02 A00;

    @Override // p000X.AbstractC41993JtO
    public void A07(C118825ig c118825ig) throws JSONException {
        Bundle bundleA0G;
        Context context = c118825ig.A00;
        C24750yX.A0C(context);
        L02 l02 = this.A00;
        String strBGC = l02.BGC(35, "");
        C24750yX.A0C(strBGC);
        String string = l02.getString(36);
        if (string == null) {
            bundleA0G = C18N.A0G();
        } else {
            try {
                JSONObject jSONObjectA18 = C18N.A18(string);
                bundleA0G = C18N.A0G();
                Iterator<String> itKeys = jSONObjectA18.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    C24750yX.A0K(next, "null cannot be cast to non-null type kotlin.String");
                    String str = next;
                    String string2 = jSONObjectA18.getString(str);
                    C24750yX.A0C(string2);
                    bundleA0G.putString(str, string2);
                }
            } catch (JSONException unused) {
                C18P.A0O().DBI("FBMessengerStoriesOpenCameraAction", "error converting json");
                bundleA0G = C18N.A0G();
            }
        }
        String string3 = bundleA0G.getString("inspiration_session_id");
        JYW jywA00 = JYW.A00(AbstractC93764aE.A08(context));
        ((C34194GBx) AbstractC272018e.A05(101143)).A00(Pih.CTA_BUTTON, string3, "music", -1L);
        if (!strBGC.equals("music_story")) {
            Intent intentA1A = MontageComposerActivity.A1A(context, AbstractC147896v0.A02(context, (C81463qK) AbstractC272018e.A05(83179), C6HZ.A04, C6HV.A0R), NavigationTrigger.A03("messenger_montage_end_card"));
            Activity activity = (Activity) AnonymousClass039.A00(context, Activity.class);
            if (activity != null) {
                AbstractC10200Or.A06(activity, intentA1A, 101);
                return;
            }
            return;
        }
        if (string3 == null) {
            throw C18N.A0j();
        }
        H9N h9n = new H9N();
        C34072G3i c34072G3i = jywA00.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c34072G3i.A03;
        c1ye.A05(AbstractC36434HSp.A00(117), "onOpenMusicPickerFromEndCard");
        try {
            if (C34072G3i.A00(c34072G3i)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04(AbstractC36434HSp.A00(50), "onOpenMusicPickerFromEndCard");
                try {
                    try {
                        MontageFbStoriesEditorLauncherImpl.A00(context, c34072G3i.A02.A00, new RunnableC36077HDt(context, bundleA0G, string3), h9n, string3);
                        C18P.A18(c1ye);
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}

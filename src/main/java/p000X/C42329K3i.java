package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.locationsharing.core.models.LiveLocationSession;
import com.facebook.messaging.livelocation.bindings.LiveLocationForegroundService;
import com.facebook.messaging.livelocation.xma.LiveLocationActiveXMAView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.resources.p103ui.FbTextView;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.K3i */
/* loaded from: classes8.dex */
public final class C42329K3i implements InterfaceC36416HRw, HRT {

    /* renamed from: $t */
    public final int f2354$t;
    public final Object A00;
    public final Object A01;

    public C42329K3i(Object obj, Object obj2, int i) {
        this.f2354$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.HRT
    public void onError(Throwable th) {
        switch (this.f2354$t) {
            case 0:
                C37744Hvw.A04((C37744Hvw) this.A00, th);
                break;
            case 1:
            case 2:
            default:
                ((HRT) ((C42331K3k) this.A00).A01).onError(th);
                break;
            case 3:
                ((C119555kK) AbstractC165617oR.A0o(this.A00)).A00(null, ((ThreadKey) this.A01).A0x());
                break;
            case 4:
                C24750yX.A0G(th, 0);
                C18960nH.A0Q("LiveLocationActiveXMAView", th, "Failed to stop live location.");
                break;
            case 5:
                C18960nH.A0Q("ShareLocationRequestHandler", th, "\u1f527 [stopLiveLocationForRecipient] Failed to stop live location session");
                GSH.A02(FN3.A0T, (AbstractC62992t9) ((KJT) this.A00).A02);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x00ab  */
    @Override // p000X.InterfaceC36416HRw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onSuccess() throws JSONException {
        boolean z;
        switch (this.f2354$t) {
            case 0:
                C37744Hvw c37744Hvw = (C37744Hvw) this.A00;
                c37744Hvw.A0E.A01((C37744Hvw) this.A01, C0RG.A00, c37744Hvw.A0L, false);
                return;
            case 1:
                ((InterfaceC36417HRx) ((C42331K3k) this.A00).A01).onSuccess(this.A01);
                return;
            case 2:
                LinkedList linkedList = (LinkedList) this.A01;
                if (linkedList.isEmpty()) {
                    ((InterfaceC36416HRw) ((C42331K3k) this.A00).A01).onSuccess();
                    return;
                }
                LiveLocationSession liveLocationSession = (LiveLocationSession) linkedList.removeFirst();
                C24750yX.A0G(liveLocationSession, 0);
                int i = liveLocationSession.A00;
                if (i != -1) {
                    z = i == -2;
                }
                C42337K3q c42337K3q = (C42337K3q) ((C42331K3k) this.A00).A00;
                new C42340K3t(z ? c42337K3q.A01 : c42337K3q.A02, c42337K3q.A03, null, liveLocationSession).A00(this);
                return;
            case 3:
                ((C119555kK) AbstractC165617oR.A0o(this.A00)).A00(null, ((ThreadKey) this.A01).A0x());
                return;
            case 4:
                LiveLocationActiveXMAView liveLocationActiveXMAView = (LiveLocationActiveXMAView) this.A01;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                Context context = liveLocationActiveXMAView.getContext();
                Intent intentA0E = C18N.A0E(context, LiveLocationForegroundService.class);
                intentA0E.putExtra("ACTION_EXTRA_KEY", "ACTION_STOP_SHARING");
                intentA0E.putExtra("SOURCE_EXTRA_KEY", AbstractC47205MeE.A00(C0RG.A0Y));
                ((C4UV) C273418w.A0D(liveLocationActiveXMAView.A0M)).A00(context, intentA0E, fbUserSession);
                FbTextView fbTextView = liveLocationActiveXMAView.A06;
                if (fbTextView == null) {
                    C24750yX.A0O("subtitleStop");
                    throw C0RU.createAndThrow();
                }
                fbTextView.setVisibility(4);
                return;
            default:
                KJT kjt = (KJT) this.A00;
                String str = kjt.A05;
                AbstractC40987JaH abstractC40987JaH = ((C38823Iad) kjt.A00).A03;
                LiveLocationSession liveLocationSession2 = (LiveLocationSession) this.A01;
                if (abstractC40987JaH.A02 || abstractC40987JaH.A01) {
                    abstractC40987JaH.A03();
                    abstractC40987JaH.A02 = false;
                }
                try {
                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                    jSONObjectA15.put("success", true);
                    jSONObjectA15.put("message", AbstractC10760Rg.A0Z("Live location sharing stopped with ", str));
                    jSONObjectA15.put("session_id", liveLocationSession2.A08);
                    ((AbstractC62992t9) kjt.A02).set(GSH.success(jSONObjectA15.toString()));
                    return;
                } catch (JSONException e) {
                    C18960nH.A0Q("ShareLocationRequestHandler", e, "Error creating JSON response for stop live location");
                    GSH.A02(FN3.A0U, (AbstractC62992t9) kjt.A02);
                    return;
                }
        }
    }
}

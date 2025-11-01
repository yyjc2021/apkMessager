package p000X;

import android.view.View;
import com.facebook.fbavatar.cdsavatareditor.richavatarretextureview.impl.AvatarRetextureSparkPreviewController;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class R34 implements InterfaceC55636Rlz {
    public static final String A03;
    public C51698OyQ A00;
    public QN8 A01;
    public C53460QIj A02;

    static {
        Map map = C08O.A03;
        A03 = AbstractC069208n.A01(R34.class);
    }

    @Override // p000X.InterfaceC55636Rlz
    public void AOG(JSONObject jSONObject) throws JSONException {
        C52730PsO c52730PsO;
        try {
            String string = jSONObject.getString("type");
            JSONObject jSONObjectA15 = AnonymousClass001.A15();
            if (jSONObject.has("data")) {
                jSONObjectA15 = jSONObject.getJSONObject("data");
            }
            C53460QIj c53460QIj = this.A02;
            C24750yX.A0F(string);
            C24750yX.A0G(string, 0);
            AvatarRetextureSparkPreviewController avatarRetextureSparkPreviewController = c53460QIj.A00;
            InterfaceC44543KyP interfaceC44543KyP = avatarRetextureSparkPreviewController.A03;
            if (interfaceC44543KyP != null) {
                HTZ htz = c53460QIj.A02;
                C118825ig c118825ig = c53460QIj.A01;
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                AbstractC42681u7.A02(null, null, new C29050DmC(c118825ig, htz, interfaceC44543KyP, jSONObjectA15, string, null, 1), AbstractC42831uN.A02(AbstractC42631u1.A00), 3);
            }
            if (!string.equals("ready") || (c52730PsO = avatarRetextureSparkPreviewController.A02.A04) == null) {
                return;
            }
            View viewB7A = c52730PsO.A0H.B7A();
            C24750yX.A0C(viewB7A);
            viewB7A.setAlpha(1.0f);
        } catch (JSONException e) {
            C18960nH.A0H(A03, "didReceiveEngineEvent could not get event type or data", e);
        }
    }
}

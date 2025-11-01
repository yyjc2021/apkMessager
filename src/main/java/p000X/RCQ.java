package p000X;

import android.content.Intent;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class RCQ implements InterfaceC55944Rsv {
    public final C53431QHa A00;
    public final MediaResource A01;
    public final C53509QKu A02;
    public final /* synthetic */ MWD A03;

    public RCQ(MWD mwd, C53431QHa c53431QHa, MediaResource mediaResource, C53509QKu c53509QKu) {
        this.A03 = mwd;
        this.A01 = mediaResource;
        this.A02 = c53509QKu;
        this.A00 = c53431QHa;
    }

    @Override // p000X.InterfaceC55944Rsv
    public /* bridge */ /* synthetic */ void BtM(Object obj) {
        ((C117295fK) this.A03.A08.get()).A0H(this.A01, null, 0);
        this.A00.A01 = (Exception) obj;
    }

    @Override // p000X.InterfaceC55944Rsv
    public /* bridge */ /* synthetic */ void C4a(Object obj) {
        Exception exc = (Exception) obj;
        ((C117295fK) this.A03.A08.get()).A0D(this.A01, null, exc, null, 0);
        this.A00.A01 = exc;
    }

    @Override // p000X.InterfaceC55944Rsv
    public void CMr(float f) {
        C49Y c49y = (C49Y) this.A03.A07.get();
        MediaResource mediaResource = this.A01;
        Intent intent = new Intent(AbstractC93724aA.A00(34));
        intent.putExtra("resource", mediaResource);
        intent.putExtra(MDo.__redex_internal_original_name, f);
        c49y.Cur(intent);
    }

    @Override // p000X.InterfaceC55944Rsv
    public void onStart() {
        ((C117295fK) this.A03.A08.get()).A0A(this.A01);
    }

    @Override // p000X.InterfaceC55944Rsv
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        String strA0r;
        JSONObject jSONObjectA18;
        boolean z;
        QPc qPc = (QPc) obj;
        try {
            C24750yX.A0G(qPc, 0);
            PeU peU = qPc.A00;
            if (peU == PeU.A03 || peU == PeU.A02) {
                Map map = qPc.A01.A03;
                if (map.size() != 1) {
                    throw C18N.A0k();
                }
                C53928Qj7 c53928Qj7 = (C53928Qj7) C18O.A0u(map).next();
                strA0r = c53928Qj7.A05;
                jSONObjectA18 = C18N.A18(c53928Qj7.A03);
            } else {
                jSONObjectA18 = C18N.A18(qPc.A01.A00.A00);
                strA0r = AbstractC44810L6p.A0r("media_id", jSONObjectA18);
            }
            String strA00 = ECE.A00(678);
            boolean zOptBoolean = jSONObjectA18.optBoolean(strA00, false);
            if (jSONObjectA18.optBoolean(strA00)) {
                z = jSONObjectA18.optBoolean("success");
            }
            jSONObjectA18.optInt("err_code", 0);
            String strOptString = jSONObjectA18.optString("err_str", "");
            C24750yX.A0C(strOptString);
            boolean zOptBoolean2 = jSONObjectA18.optBoolean("isRetryable", false);
            String strOptString2 = jSONObjectA18.optString("message_id", "");
            C24750yX.A0C(strOptString2);
            C24750yX.A0G(strA0r, 1);
            C53509QKu c53509QKu = this.A02;
            c53509QKu.A05 = strA0r;
            c53509QKu.A0A = zOptBoolean;
            c53509QKu.A0B = z;
            c53509QKu.A04 = strOptString;
            c53509QKu.A09 = zOptBoolean2;
            c53509QKu.A06 = strOptString2;
        } catch (JSONException e) {
            C18960nH.A0Q("MessengerVideoLiteUploadOperation", e, "Failed parse upload result json");
            this.A00.A01 = e;
            this.A02.A04 = e.getMessage();
        }
    }
}

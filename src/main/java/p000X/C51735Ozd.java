package p000X;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.Ozd, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51735Ozd extends MZe {
    public C52548PpH A00;
    public C53733QZw A01;
    public C54044Qmv A02;
    public QQI A03;
    public InterfaceC55828RqO A04;
    public InterfaceC56004Ru8 A05;
    public Map A06;

    @Override // p000X.MZe
    public void A00() {
        this.A04.onFailure(new Exception("settings call canceled"));
    }

    @Override // p000X.MZe
    public void A02(Exception exc, Map map, int i, boolean z) {
        C24750yX.A0G(exc, 0);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        if (arrayListA0t.isEmpty()) {
            C52548PpH c52548PpH = this.A00;
            InterfaceC56076RvQ interfaceC56076RvQ = c52548PpH.A01;
            long j = c52548PpH.A00;
            C24750yX.A0G(interfaceC56076RvQ, 0);
            Q8G.A00(c52548PpH.A01, exc, "media_upload_fetch_upload_settings_failure", c52548PpH.A02, interfaceC56076RvQ.now() - j);
        }
        QQI qqi = this.A03;
        C53733QZw c53733QZw = this.A01;
        C54044Qmv c54044Qmv = this.A02;
        C24750yX.A0G(qqi, 1);
        arrayListA0t.addAll(C53749QaG.A04.A00(c53733QZw, c54044Qmv, qqi));
        this.A04.BwS(arrayListA0t);
    }

    @Override // p000X.MZe
    public void A03(String str, int i, Map map) {
        List listA0t;
        C24750yX.A0G(str, 0);
        C52548PpH c52548PpH = this.A00;
        c52548PpH.A02.put("server_response", str);
        InterfaceC56076RvQ interfaceC56076RvQ = c52548PpH.A01;
        long j = c52548PpH.A00;
        C24750yX.A0G(interfaceC56076RvQ, 0);
        Q8G.A00(c52548PpH.A01, null, "media_upload_fetch_upload_settings_success", c52548PpH.A02, interfaceC56076RvQ.now() - j);
        try {
            JSONObject jSONObjectA18 = C18N.A18(str);
            int iOptInt = jSONObjectA18.optInt("transcode_dimension");
            int iOptInt2 = jSONObjectA18.optInt("transcode_bit_rate_bps");
            boolean zOptBoolean = jSONObjectA18.optBoolean("should_expand_to_transcode_dimension");
            int iOptInt3 = jSONObjectA18.optInt("gop_size_seconds");
            ArrayList arrayListA01 = C53749QaG.A04.A01(this.A01, this.A02, this.A03, iOptInt, iOptInt2, iOptInt3, zOptBoolean, false);
            C24750yX.A0K(arrayListA01, "null cannot be cast to non-null type kotlin.collections.MutableList<com.facebook.videolite.uploader.StrategyConfig>");
            listA0t = C07260Aa.A01(arrayListA01);
        } catch (JSONException unused) {
        }
        if (listA0t == null) {
            listA0t = AnonymousClass001.A0t();
        }
        QQI qqi = this.A03;
        C53733QZw c53733QZw = this.A01;
        C54044Qmv c54044Qmv = this.A02;
        C24750yX.A0G(qqi, 1);
        listA0t.addAll(C53749QaG.A04.A00(c53733QZw, c54044Qmv, qqi));
        this.A04.BwS(listA0t);
    }
}

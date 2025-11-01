package p000X;

import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.google.common.collect.ImmutableList;
import java.util.Map;

/* renamed from: X.Ghm, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34933Ghm implements C4ZB {
    public final FbUserSession A00;
    public final /* synthetic */ EXw A01;

    public C34933Ghm(FbUserSession fbUserSession, EXw eXw) {
        this.A01 = eXw;
        this.A00 = fbUserSession;
    }

    @Override // p000X.C4ZB
    public Iterable B3O() {
        return ImmutableList.m411of((Object) new C43S(TriState.NO, this.A01.A02, null, null, "mqtt_config"));
    }

    @Override // p000X.C4ZB
    public void CIa(Map map) {
        String string;
        AbstractC38141kx abstractC38141kx;
        Map map2 = (Map) map.get("mqtt_config");
        if (map2 == null || (abstractC38141kx = (AbstractC38141kx) map2.get("mqtt_config")) == null) {
            string = "";
        } else {
            string = abstractC38141kx.toString();
            EXw eXw = this.A01;
            eXw.A00 = Math.min(eXw.A00, abstractC38141kx.A0H("fetch_delay_hours").A0C(eXw.A00));
        }
        C0M4 c0m4 = this.A01.A01;
        c0m4.get();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        C48c c48cA0V = C18P.A0V(c0m4);
        c48cA0V.CkF(C51042Np.A03, string);
        c48cA0V.commit();
    }
}

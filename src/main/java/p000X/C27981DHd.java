package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.HashMap;

/* renamed from: X.DHd */
/* loaded from: classes6.dex */
public final class C27981DHd implements C48Y {
    public final /* synthetic */ C26166CVo A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public C27981DHd(C26166CVo c26166CVo, String str, String str2) {
        this.A00 = c26166CVo;
        this.A01 = str;
        this.A02 = str2;
    }

    @Override // p000X.C48Y
    public /* bridge */ /* synthetic */ void Ct4(Object obj) {
        MutableLiveData mutableLiveData;
        C22G c22gA0G;
        C23933BRk c23933BRk;
        User user;
        Name name;
        CP8 cp8 = (CP8) obj;
        if (cp8 instanceof C93844aN) {
            C26214CYv c26214CYv = (C26214CYv) ((C93844aN) cp8).A00;
            long j = c26214CYv.A00;
            String str = c26214CYv.A01;
            C26166CVo c26166CVo = this.A00;
            String str2 = this.A01;
            String str3 = this.A02;
            ((C5LH) C273418w.A0D(c26166CVo.A06)).A03(EnumC118325hV.A02, str, AbstractC22361AkM.A0s(c26166CVo.A07), str2, j).A04(new C27982DHe(str3, c26166CVo, 1));
            mutableLiveData = c26166CVo.A02;
            C23933BRk c23933BRk2 = (C23933BRk) mutableLiveData.getValue();
            if (c23933BRk2 == null) {
                c23933BRk2 = new C23933BRk(null, null, null, null, true, false, false);
            }
            UserKey userKeyA0a = C18N.A0a(str3);
            String strA00 = null;
            try {
                C2BR c2br = (C2BR) C273418w.A0D(c26166CVo.A05);
                FbUserSession fbUserSession = c26166CVo.A03;
                Context context = c26166CVo.A00;
                C24750yX.A0F(userKeyA0a);
                user = (User) c2br.A00(context, fbUserSession, userKeyA0a).A00().get();
            } catch (Exception e) {
                C18960nH.A0H("NetworkVerificationDisplayQrCodeViewData", "Fetch user by userKey failed", e);
                user = null;
            }
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put(SU8.CHARACTER_SET, "UTF-8");
            mapA0w.put(SU8.QR_VERSION, 4);
            Uri.Builder builderAppendPath = AbstractC22364AkP.A07().appendPath("nv");
            builderAppendPath.appendQueryParameter("code", str);
            Bitmap bitmapA00 = TRa.A00(c26166CVo.A08, TRX.A00(C0RG.A01, C24750yX.A03(builderAppendPath.build()), mapA0w), 200, 200);
            c22gA0G = AbstractC22357AkI.A0G(c26166CVo.A04);
            if (user != null && (strA00 = (name = user.A0a).firstName) == null) {
                strA00 = name.A00();
            }
            c23933BRk = new C23933BRk(bitmapA00, userKeyA0a, str, strA00, false, c23933BRk2.A05, c23933BRk2.A04);
        } else {
            C26166CVo c26166CVo2 = this.A00;
            mutableLiveData = c26166CVo2.A02;
            C23933BRk c23933BRk3 = (C23933BRk) mutableLiveData.getValue();
            if (c23933BRk3 == null) {
                c23933BRk3 = new C23933BRk(null, null, null, null, true, false, false);
            }
            c22gA0G = AbstractC22357AkI.A0G(c26166CVo2.A04);
            c23933BRk = new C23933BRk(c23933BRk3.A00, c23933BRk3.A01, c23933BRk3.A03, c23933BRk3.A02, c23933BRk3.A06, true, c23933BRk3.A04);
        }
        c22gA0G.A00(mutableLiveData, c23933BRk);
    }
}

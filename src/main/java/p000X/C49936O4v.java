package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Map;

/* renamed from: X.O4v */
/* loaded from: classes9.dex */
public final class C49936O4v implements C4LW {
    public final /* synthetic */ Intent A00;
    public final /* synthetic */ Bundle A01;
    public final /* synthetic */ FragmentActivity A02;
    public final /* synthetic */ InterfaceC12540aG A03;
    public final /* synthetic */ FbUserSession A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ boolean A06;

    public C49936O4v(Intent intent, Bundle bundle, FragmentActivity fragmentActivity, InterfaceC12540aG interfaceC12540aG, FbUserSession fbUserSession, boolean z, boolean z2) {
        this.A02 = fragmentActivity;
        this.A03 = interfaceC12540aG;
        this.A01 = bundle;
        this.A06 = z;
        this.A05 = z2;
        this.A00 = intent;
        this.A04 = fbUserSession;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) throws C0FX {
        C24750yX.A0G(th, 0);
        C21760sC c21760sC = AbstractC21730s9.A00;
        Intent intentPutExtra = AbstractC76803hP.A03().putExtra("result_type", "new_token").putExtra("error", th.getMessage());
        FragmentActivity fragmentActivity = this.A02;
        c21760sC.A00(fragmentActivity, intentPutExtra, 0);
        fragmentActivity.finish();
        NN8 nn8 = NN8.A00;
        InterfaceC12540aG interfaceC12540aG = this.A03;
        Integer num = C0RG.A0j;
        Bundle bundle = this.A01;
        String message = th.getMessage();
        Class<?> cls = th.getClass();
        Map map = C08O.A03;
        C24750yX.A0G(cls, 1);
        nn8.A02(bundle, interfaceC12540aG, num, message, AbstractC069208n.A01(cls), AbstractC22810u3.A00(th));
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws C0FX {
        Object obj2;
        Object obj3;
        String strA0t;
        Intent flags;
        C10E c10eA05;
        Context applicationContext;
        InterfaceC50532OXf interfaceC50532OXf = (InterfaceC50532OXf) obj;
        if (interfaceC50532OXf == null || (obj2 = (InterfaceC50645Obz) interfaceC50532OXf.BAr()) == null || (obj3 = (InterfaceC50644Oby) ((HT4) obj2).A0L(-1594480571, C45465LeN.class, -1520415721)) == null || (strA0t = ((HT4) obj3).A0t(-1718941799)) == null) {
            C21760sC c21760sC = AbstractC21730s9.A00;
            Intent intentPutExtra = AbstractC76803hP.A03().putExtra("result_type", "new_token").putExtra("error", "null login url");
            FragmentActivity fragmentActivity = this.A02;
            c21760sC.A00(fragmentActivity, intentPutExtra, 0);
            NN8.A00.A02(this.A01, this.A03, C0RG.A0j, "null login url", null, null);
            fragmentActivity.finish();
            return;
        }
        Bundle bundle = this.A01;
        String string = bundle.getString("experience_id");
        if (C18N.A1X(C1CO.A08(), 36321743855896708L) && string != null && string.length() != 0) {
            strA0t = C24750yX.A03(AbstractC93734aB.A0F(AbstractC22356AkH.A0A(AbstractC93734aB.A0G(strA0t).buildUpon(), "IASTag", string).toString()));
        }
        Uri uriA0G = AbstractC93734aB.A0G(strA0t);
        if (!this.A06) {
            if (this.A05) {
                Intent intent = this.A00;
                if (intent != null) {
                    Intent flags2 = new Intent(intent).setData(uriA0G).setFlags(268435456);
                    C24750yX.A0C(flags2);
                    AbstractC10200Or.A09(this.A02, flags2);
                } else {
                    flags = new Intent("android.intent.action.VIEW", uriA0G).setFlags(268435456);
                    C24750yX.A0C(flags);
                    flags.putExtra("fb_iab_click_source_intent_key", AbstractC27654CzP.A01(C0RG.A0Y));
                    c10eA05 = AbstractC22359AkK.A0q().A05();
                    applicationContext = this.A02.getApplicationContext();
                }
            } else {
                new NEi().A01().A00(this.A02, uriA0G);
            }
            NN8.A00.A02(bundle, this.A03, C0RG.A01, null, null, null);
        }
        flags = new Intent("android.intent.action.VIEW", uriA0G);
        c10eA05 = AbstractC22359AkK.A0q().A03();
        applicationContext = this.A02;
        c10eA05.A0B(applicationContext, flags);
        NN8.A00.A02(bundle, this.A03, C0RG.A01, null, null, null);
    }
}

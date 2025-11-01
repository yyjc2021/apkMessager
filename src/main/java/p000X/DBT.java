package p000X;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.base.Charsets;
import java.nio.charset.Charset;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DBT implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f1152$t;
    public final Object A00;
    public final Object A01;

    public DBT(Object obj, Object obj2, int i) {
        this.f1152$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.f1152$t) {
            case 0:
                if (i == -1) {
                    try {
                        Intent intentA08 = AnonymousClass001.A08(AbstractC44809L6o.A00(4));
                        Context context = (Context) this.A00;
                        Uri uriA04 = null;
                        try {
                            uriA04 = C0C4.A04(AbstractC10760Rg.A0Z("package:", context.getPackageName()));
                        } catch (SecurityException | UnsupportedOperationException unused) {
                        }
                        intentA08.setData(uriA04);
                        ((C06I) this.A01).A01().A0B(context, intentA08);
                        break;
                    } catch (ActivityNotFoundException unused2) {
                        ((C06I) this.A01).A01().A0B((Context) this.A00, AnonymousClass001.A08("android.settings.SETTINGS"));
                        return;
                    }
                }
                break;
            case 1:
                C24750yX.A0G(dialogInterface, 0);
                Uri uriA042 = null;
                try {
                    uriA042 = C0C4.A04(AbstractC93724aA.A00(1201));
                } catch (SecurityException | UnsupportedOperationException unused3) {
                }
                Intent intentA082 = AnonymousClass001.A08("android.intent.action.VIEW");
                intentA082.setData(uriA042);
                ((C27330Cso) this.A01).A04.A05().A0B((Context) this.A00, intentA082);
                dialogInterface.dismiss();
                break;
            case 2:
                try {
                    BRR brr = (BRR) this.A01;
                    String str = brr.A07;
                    String str2 = brr.A09;
                    CE0 ce0 = new CE0();
                    ce0.A07 = str2;
                    if (str2 == null) {
                        str2 = StrictModeDI.empty;
                    }
                    BT1 bt1 = new BT1(str2, str2, 11);
                    ce0.A02 = bt1;
                    ce0.A01 = bt1;
                    ce0.A00 = 6;
                    ce0.A04 = "";
                    HashMap mapA0w = AnonymousClass001.A0w();
                    mapA0w.put("productId", str);
                    mapA0w.put("purchaseToken", "mockPayment");
                    mapA0w.put(AbstractC44809L6o.A00(486), ce0.A07);
                    mapA0w.put("obfuscatedAccountId", ce0.A07);
                    ce0.A05 = C24750yX.A03(new JSONObject(mapA0w));
                    String str3 = str;
                    if (str == null) {
                        str3 = "";
                    }
                    ce0.A0A = C24750yX.A07(str3);
                    ce0.A03 = C0RG.A01;
                    ce0.A06 = "mockPayment";
                    AbstractC29151Hw abstractC29151Hw = AbstractC29151Hw.A02;
                    Charset charset = Charsets.UTF_8;
                    C24750yX.A0D(charset);
                    byte[] bytes = "mockSignature".getBytes(charset);
                    C24750yX.A0C(bytes);
                    String strA03 = abstractC29151Hw.A03(bytes);
                    C24750yX.A0C(strA03);
                    ce0.A08 = strA03;
                    String str4 = str;
                    if (str == null) {
                        str4 = "";
                    }
                    ce0.A0B = C24750yX.A07(str4);
                    if (str == null) {
                        str = "";
                    }
                    ce0.A09 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    ((CwM) this.A00).A00.A07(C24750yX.A07(ce0), true);
                } catch (JSONException unused4) {
                    ((CwM) this.A00).A00();
                }
                dialogInterface.dismiss();
                break;
        }
    }
}

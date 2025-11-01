package p000X;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messenger.bugreporter.bottomsheet.MessengerBugReporterMenuBottomSheetDialogFragment;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NQa implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f2798$t;
    public final Object A00;
    public final String A01;

    public NQa(String str, Object obj, int i) {
        this.f2798$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        InterfaceC15950gF c14540dl;
        Uri uri;
        C46350Lxg c46350Lxg;
        switch (this.f2798$t) {
            case 0:
                LLK llk = (LLK) this.A00;
                String str = this.A01;
                if (dialogInterface instanceof AlertDialog) {
                    ((Dialog) dialogInterface).setOnDismissListener(null);
                }
                if (llk.A0S != null) {
                    llk.A0T(MJR.A1R, C0RG.A00);
                }
                Intent intent = llk.A08;
                boolean z = false;
                if (intent != null && intent.getBooleanExtra("BrowserLiteIntent.EXTRA_IAB_PLAY_STORE_ALLEYOOP_ENABLED", false)) {
                    z = true;
                }
                Context context = llk.A07;
                Intent intentA00 = AbstractC48714NMp.A00(str);
                if (intentA00 != null) {
                    try {
                        try {
                        } catch (Exception e) {
                            NBY.A01.A04("BrowserContextHelper", e.toString(), new Object[0]);
                        }
                        if (context.getPackageManager().resolveActivity(intentA00, 0) == null) {
                            String str2 = intentA00.getPackage();
                            if (!TextUtils.isEmpty(str2)) {
                                Iterator it = AbstractC48714NMp.A00.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        OZW ozw = (OZW) it.next();
                                        Bundle bundleAJe = ozw.AJe(null, str2, z);
                                        if (ozw.DG4(context, bundleAJe)) {
                                            if (bundleAJe.getStringArrayList("package_names") == LVG.A00) {
                                                AbstractC44813L6s.A10(llk, str, z);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        AbstractC48714NMp.A02(context, intentA00);
                    } catch (Exception e2) {
                        NBY.A01.A04("BrowserContextHelper", AbstractC10760Rg.A0x("url passed in: ", str, "\n", e2.getMessage()), C18N.A1Z());
                    }
                }
                Iterator it2 = llk.A0q.iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
                break;
            case 1:
                Context context2 = (Context) this.A00;
                AbstractC18000lS.A02(context2, this.A01, null);
                CallerContext callerContext = MessengerBugReporterMenuBottomSheetDialogFragment.A0K;
                AbstractC165607oQ.A1G(context2, "Copied submission ID to clipboard!", 1);
                break;
            default:
                String str3 = this.A01;
                if (str3.startsWith("fb")) {
                    c46350Lxg = (C46350Lxg) this.A00;
                    Intent intentAu1 = ((HQV) c46350Lxg.A0P.get()).Au1(c46350Lxg.A00, str3);
                    if (intentAu1 != null) {
                        AbstractC10200Or.A09(c46350Lxg.A00, intentAu1);
                        break;
                    } else {
                        c14540dl = new C14860eI(new C16070gR("android.intent.action.VIEW"));
                        uri = Uri.parse(str3);
                    }
                } else {
                    c14540dl = new C14550dm(new C16070gR("android.intent.action.VIEW")) { // from class: X.0dl
                        public C14540dl(AbstractC18500mL abstractC18500mL, String str13) {
                            C16070gR c16070gR = new C16070gR(str13);
                            C25070zm c25070zmA06 = C09a.A00().A06();
                            AbstractC18500mL[] abstractC18500mLArr = {AbstractC15710fm.A00(), abstractC18500mL};
                            C14390dW c14390dW = new C14390dW();
                            c14390dW.A00 = abstractC18500mLArr;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            super(c25070zmA06, new C15470fK().A00(), c16070gR, c14390dW);
                        }
                    };
                    uri = Uri.parse(str3);
                    c46350Lxg = (C46350Lxg) this.A00;
                }
                c14540dl.Bd4(c46350Lxg.A00, uri);
                break;
        }
    }
}

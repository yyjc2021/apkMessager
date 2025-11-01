package p000X;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.zero.activity.ZeroIntentInterstitialActivity;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* renamed from: X.Hyb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37841Hyb extends FDX {
    public C0M4 A00;
    public InterfaceC76673fl A01;
    public C0V8 A02;
    public C0V8 A03;
    public C40691qE A04;
    public Set A05;
    public InterfaceC12750aj A06;

    public static Intent A00(Context context, Intent intent, int i, boolean z) {
        Intent intent2 = new Intent();
        intent2.setClass(context, ZeroIntentInterstitialActivity.class);
        intent2.putExtra("destination_intent", intent);
        intent2.putExtra("request_code", i);
        intent2.putExtra("start_for_result", z);
        intent2.putExtra("zero_feature_key_string", "url_interstitial");
        intent2.addFlags(intent.getFlags());
        intent2.addFlags(65536);
        return intent2;
    }

    public static Uri A01(Uri uri, String str) {
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.query(null);
        Iterator<String> it = queryParameterNames.iterator();
        boolean z = false;
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (strA0h.equals("u")) {
                builderBuildUpon.appendQueryParameter(strA0h, str);
                z = true;
            } else {
                List<String> queryParameters = uri.getQueryParameters(strA0h);
                if (queryParameters != null) {
                    Iterator<String> it2 = queryParameters.iterator();
                    while (it2.hasNext()) {
                        builderBuildUpon.appendQueryParameter(strA0h, AnonymousClass001.A0h(it2));
                    }
                }
            }
        }
        if (!z) {
            builderBuildUpon.appendQueryParameter("u", str);
        }
        return builderBuildUpon.build();
    }

    private Integer A03(Intent intent, FbUserSession fbUserSession) {
        if (AnonymousClass001.A1U(this.A06.get())) {
            C40691qE c40691qE = this.A04;
            if (c40691qE.A05("url_interstitial") && !intent.getBooleanExtra("zero_dialog_shown", false)) {
                Iterator it = this.A05.iterator();
                while (true) {
                    if (it.hasNext()) {
                        TriState triStateBYZ = ((InterfaceC44360KvO) it.next()).BYZ(intent);
                        if (triStateBYZ == TriState.YES) {
                            break;
                        }
                        if (triStateBYZ == TriState.NO) {
                            break;
                        }
                    } else if (intent.getComponent() == null || "com.facebook.katana".equals(intent.getComponent().getPackageName())) {
                        if (intent.getData() != null && C0CU.A06(intent.getData())) {
                            Uri uriA01 = C0CU.A01(intent.getData());
                            C0M4 c0m4 = this.A00;
                            if (((L6W) c0m4.get()).ADb(uriA01, fbUserSession)) {
                                JSE jseCsr = ((L6W) c0m4.get()).Csr(uriA01);
                                Uri uriA0H = AbstractC93734aB.A0H(jseCsr.A02 ? jseCsr.A01 : jseCsr.A00);
                                Uri data = intent.getData();
                                Preconditions.checkArgument(C0CU.A06(data));
                                intent.setData(A01(data, uriA0H.toString()));
                                return C0RG.A00;
                            }
                        } else if ((intent.getData() == null || intent.getComponent() != null || !c40691qE.A06("dialog_when_leaving_app")) && intent.getData() != null && ((L6W) this.A00.get()).ADb(intent.getData(), fbUserSession)) {
                            return C0RG.A00;
                        }
                    }
                }
                return C0RG.A01;
            }
        }
        return C0RG.A0C;
    }

    private void A04(Intent intent) {
        if (intent.getData() != null) {
            JSE jseCsr = ((L6W) this.A00.get()).Csr(intent.getData());
            intent.setDataAndType(AbstractC93734aB.A0H(jseCsr.A02 ? jseCsr.A01 : jseCsr.A00), intent.getType());
        }
    }

    public static void A05(Intent intent, Object obj) {
        Preconditions.checkState(Objects.equal(obj, intent.getComponent()));
    }

    @Override // p000X.C10E
    public boolean A0A(Activity activity, Intent intent, int i) {
        Intent intentA0G;
        ComponentName component = intent.getComponent();
        try {
            int iIntValue = A03(intent, AbstractC22358AkJ.A0N(activity)).intValue();
            if (iIntValue != 0) {
                if (iIntValue == 1 && (intentA0G = AbstractC36436HSr.A0G(activity, A00(activity, intent, i, true), this.A03)) != null) {
                    AbstractC10200Or.A06(activity, intentA0G, i);
                    return true;
                }
                return false;
            }
            A04(intent);
            Intent intentA0G2 = AbstractC36436HSr.A0G(activity, intent, this.A02);
            if (intentA0G2 != null) {
                activity.startActivityForResult(intentA0G2, i);
                return true;
            }
            return false;
        } finally {
            A05(intent, component);
        }
    }

    @Override // p000X.C10E
    public boolean A0B(Context context, Intent intent) {
        Intent intentA0G;
        ComponentName component = intent.getComponent();
        try {
            int iIntValue = A03(intent, AbstractC22358AkJ.A0N(context)).intValue();
            if (iIntValue != 0) {
                if (iIntValue == 1 && (intentA0G = AbstractC36436HSr.A0G(context, A00(context, intent, 0, false), this.A03)) != null) {
                    AbstractC10200Or.A09(context, intentA0G);
                    return true;
                }
                return false;
            }
            A04(intent);
            Intent intentA0G2 = AbstractC36436HSr.A0G(context, intent, this.A02);
            if (intentA0G2 != null) {
                context.startActivity(intentA0G2);
                return true;
            }
            return false;
        } finally {
            A05(intent, component);
        }
    }

    @Override // p000X.C10E
    public boolean A0D(Intent intent, Fragment fragment, int i) {
        Intent intentA0G;
        ComponentName component = intent.getComponent();
        Context context = fragment.getContext();
        try {
            int iIntValue = A03(intent, AbstractC22358AkJ.A0N(fragment.getContext())).intValue();
            if (iIntValue != 0) {
                if (iIntValue == 1 && (intentA0G = AbstractC36436HSr.A0G(context, A00(context, intent, i, true), this.A03)) != null) {
                    AbstractC10200Or.A04(intentA0G, fragment, i);
                    return true;
                }
                return false;
            }
            A04(intent);
            Intent intentA0G2 = AbstractC36436HSr.A0G(context, intent, this.A02);
            if (intentA0G2 != null) {
                fragment.startActivityForResult(intentA0G2, i);
                return true;
            }
            return false;
        } finally {
            A05(intent, component);
        }
    }

    @Override // p000X.FDX
    public int A0E() {
        return 1;
    }
}

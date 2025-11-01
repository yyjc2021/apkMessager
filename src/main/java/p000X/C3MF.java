package p000X;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.mapbox.mapboxsdk.BuildConfig;
import java.util.Locale;

/* renamed from: X.3MF */
/* loaded from: classes2.dex */
public final class C3MF {
    public String A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public boolean A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public final Uri.Builder A0G = new Uri.Builder();
    public final C0M4 A0I = C271918d.A00(32884);
    public final C0M4 A0H = C271818c.A00(131140);

    public static final C3MF A00() {
        return new C3MF();
    }

    public static void A01(C3MF c3mf) {
        if (c3mf.A0F) {
            throw AnonymousClass001.A0P("You should only generate the url once per instance!");
        }
    }

    public Uri A02() {
        A01(this);
        Uri.Builder builder = this.A0G;
        builder.scheme("https").authority(AbstractC76793hO.A00(547)).appendPath("mreg");
        if (this.A0A) {
            C83923vA c83923vA = (C83923vA) this.A0I.get();
            String strReplace = C18O.A0e().replace("-", "");
            C48c c48cA0V = C18P.A0V(c83923vA.A01);
            c48cA0V.CkF(AbstractC37941kT.A08, strReplace);
            c48cA0V.commit();
            builder.appendQueryParameter("client_key", strReplace);
        }
        if (this.A0E) {
            builder.appendQueryParameter("e_token", this.A02);
        }
        C0M4 c0m4 = this.A0I;
        String strA01 = C30851Pw.A01(((C83923vA) c0m4.get()).A03.get());
        String upperCase = null;
        if (!TextUtils.isEmpty(strA01)) {
            try {
                upperCase = C0DI.A00(strA01).toUpperCase(Locale.US);
            } catch (RuntimeException unused) {
            }
        }
        if (upperCase != null) {
            builder.appendQueryParameter("d_hash", upperCase);
        }
        this.A0H.get();
        builder.appendQueryParameter("cid", "256002347743983");
        ((C83923vA) c0m4.get()).A00.get();
        String[] strArrSplit = BuildConfig.VERSION_NAME.split("\\.");
        builder.appendQueryParameter("app_version", String.valueOf(strArrSplit.length > 0 ? Integer.parseInt(strArrSplit[0]) : -1));
        if (this.A08) {
            builder.appendQueryParameter("tg", this.A04);
        }
        if (this.A06) {
            builder.appendQueryParameter("cct", this.A05 ? ConstantsKt.CAMERA_ID_BACK : ConstantsKt.CAMERA_ID_FRONT);
        }
        if (this.A07) {
            builder.appendQueryParameter("src", this.A03);
        }
        if (this.A0D) {
            builder.appendQueryParameter("is_from_msite_sso", ConstantsKt.CAMERA_ID_BACK);
        }
        if (this.A0C) {
            builder.appendQueryParameter("initial_browser_name", this.A00);
        }
        if (this.A09) {
            builder.appendQueryParameter("is_as", ConstantsKt.CAMERA_ID_BACK);
        }
        if (this.A0B) {
            builder.appendQueryParameter("mb", this.A01);
        }
        this.A0F = true;
        return builder.build();
    }
}

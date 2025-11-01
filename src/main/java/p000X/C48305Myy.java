package p000X;

import android.graphics.Rect;
import android.view.View;
import com.facebook.common.build.BuildConstants;

/* renamed from: X.Myy, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48305Myy {
    public final C273418w A01 = C273518x.A00(131140);
    public final C273418w A00 = C273318u.A00(114756);

    public void A00(C56332fO c56332fO, C2TX c2tx, int i, int i2) {
        C45236LaO c45236LaOA00;
        String str;
        String str2;
        C24750yX.A0G(c2tx, 1);
        if (!C0JZ.A00(c56332fO) || (c45236LaOA00 = C45238LaS.A00.A00(null)) == null) {
            return;
        }
        C273418w.A0D(this.A01);
        Rect rectA00 = LaR.A00.A00((View) c45236LaOA00.A03);
        String string = AbstractC47148MdB.A00(c45236LaOA00).toString();
        if (string != null) {
            c56332fO.A0C("tree", string);
            c56332fO.A0B("client_sample_rate", C18N.A0l(i));
            c56332fO.A0C("root_view_bounds_on_screen", rectA00.flattenToString());
            C56022ep c56022ep = (C56022ep) c2tx.A00().orNull();
            if (c56022ep == null || (str = c56022ep.A01) == null) {
                str = "(null)";
            }
            c56332fO.A0C("client_current_module", str);
            C56022ep c56022ep2 = (C56022ep) c2tx.A00().orNull();
            if (c56022ep2 == null || (str2 = c56022ep2.A02) == null) {
                str2 = "(null)";
            }
            c56332fO.A0C("client_current_module_tag", str2);
            C273418w.A0G(this.A00);
            c56332fO.A0C("pipeline", "messenger_android");
            c56332fO.A0B("build_id", C18N.A0l(BuildConstants.A01()));
            c56332fO.A0B("logging_version", C18N.A0l(i2));
            c56332fO.Beo();
        }
    }
}

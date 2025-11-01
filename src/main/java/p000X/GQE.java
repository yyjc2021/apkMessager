package p000X;

import android.content.Context;
import android.os.Build;
import android.view.MenuItem;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GQE {
    public Context A00;
    public C0X0 A01;
    public D5Q A02;
    public MigColorScheme A03;

    public static final ImmutableList A00(GQE gqe) {
        ImmutableList.Builder builder = ImmutableList.builder();
        Context context = gqe.A00;
        builder.add((Object) new C35512Gtb(EnumC34131dQ.A4F, gqe, C18N.A0t(context, 2132027365), 76));
        builder.add((Object) new C35512Gtb(EnumC34131dQ.A4E, gqe, C18N.A0t(context, 2132027363), 77));
        return AbstractC22358AkJ.A0r(builder, new C35512Gtb(EnumC34131dQ.A1h, gqe, C18N.A0t(context, 2132031652), 78));
    }

    public static final void A01(FbUserSession fbUserSession, GQE gqe, String str, String str2, int i, long j) {
        String str3;
        switch (i) {
            case 76:
                str3 = "POSITIVE";
                break;
            case 77:
                str3 = "NEGATIVE";
                break;
            case 78:
                gqe.A02(fbUserSession, str2, str, "REPORT", false);
                HRJ hrj = (HRJ) C273318u.A05(gqe.A00, 65696);
                C35162Glc c35162Glc = new C35162Glc(hrj, gqe, 1);
                C0X0 c0x0 = gqe.A01;
                C135276Vx c135276Vx = (C135276Vx) hrj;
                C24750yX.A0G(c0x0, 1);
                GD9 gd9A0b = AbstractC22360AkL.A0b(c135276Vx);
                gd9A0b.A08 = EnumC113315Th.A05;
                gd9A0b.A00 = EnumC113335Tj.A13;
                gd9A0b.A0B = str;
                C2N6.A07(str, "objectId");
                gd9A0b.A04 = ThreadKey.A0E(j);
                c135276Vx.A06.A03(c0x0, fbUserSession, new FRXParams(gd9A0b));
                c0x0.A0Z.add(new C34548GbL(c35162Glc, hrj, 2));
                return;
            default:
                return;
        }
        gqe.A02(fbUserSession, str2, str, str3, true);
        D5Q d5q = gqe.A02;
        if (d5q != null) {
            d5q.A01();
        }
        gqe.A02 = null;
    }

    private final void A02(FbUserSession fbUserSession, String str, String str2, String str3, boolean z) {
        LEO leo = new LEO("com.bloks.www.fb.ai_comments.feedback.frx.controller", AbstractC165637oT.A10("feedback_type", str3, C18N.A17(AbstractC22351AkC.A00(15), str), C18N.A17("suggestion_id", str2), C18N.A17("location", "messenger_montage_viewer")));
        LEM.A00(this.A00, fbUserSession, new EWP(this, z), (LEM) C272118f.A01(131715), leo, C05A.A0E());
    }

    public final void A03(View view, FbUserSession fbUserSession, String str, String str2, long j) {
        AbstractC93764aE.A0j(0, fbUserSession, str, str2);
        C271818c c271818cA00 = C271818c.A00(16710);
        C273318u.A05(this.A00, 68400);
        MigColorScheme migColorScheme = this.A03;
        EOX eoxA00 = GQ3.A00(view, migColorScheme, 48);
        C4GG c4ggA0e = C18N.A0e(A00(this));
        while (c4ggA0e.hasNext()) {
            InterfaceC36411HRl interfaceC36411HRl = (InterfaceC36411HRl) c4ggA0e.next();
            MenuItem menuItemAdd = eoxA00.A04.add(interfaceC36411HRl.getTitle());
            menuItemAdd.setOnMenuItemClickListener(new Ga4(fbUserSession, this, interfaceC36411HRl, str, str2, j));
            menuItemAdd.setIcon(((C45761zk) c271818cA00.get()).A0A(interfaceC36411HRl.As2(), migColorScheme.BOc()));
        }
        if (Build.VERSION.SDK_INT >= 29) {
            eoxA00.A00();
        }
        eoxA00.A01();
    }
}

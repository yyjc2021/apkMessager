package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import com.google.common.base.Optional;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.82X */
/* loaded from: classes5.dex */
public final class C82X {
    public final FbUserSession A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;

    public C82X(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 66676);
        this.A02 = C273518x.A00(65663);
        this.A01 = C273518x.A00(68152);
        this.A03 = C273318u.A00(68059);
    }

    private final C28051Cd A00() {
        C1DM c1dm = (C1DM) this.A03.A00.get();
        C4JC c4jcA06 = ((C29051Hk) c1dm.A00.A00.get()).A05(AbstractC28041Cc.A0B, "messenger/custom_reactions/", true).A06(((FbUserSessionImpl) this.A00).A00);
        C24750yX.A0C(c4jcA06);
        return (C28051Cd) c4jcA06;
    }

    @NeverInline
    public static final void A01(C82X c82x, String str) {
        if (C18N.A1X(C273418w.A09(c82x.A01), 36313128150309666L)) {
            C48c c48cA0A = C273418w.A0A(c82x.A02);
            c48cA0A.CkH(c82x.A00(), str);
            c48cA0A.commit();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List A02() {
        String strA0X;
        this.A01.A00.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313128150309666L)) {
            strA0X = ((FbSharedPreferences) this.A02.A00.get()).BGH(A00());
            if (strA0X == null) {
                strA0X = "";
            }
            if (!strA0X.equals("")) {
                ((C2Vc) this.A04.A00.get()).A03("custom_reactions", strA0X);
            }
        } else {
            Optional optionalA02 = ((C2Vc) this.A04.A00.get()).A02("custom_reactions");
            if (optionalA02.isPresent()) {
                Object obj = optionalA02.get();
                C24750yX.A0C(obj);
                A01(this, (String) obj);
                strA0X = (String) optionalA02.get();
                if (strA0X == null) {
                    strA0X = AbstractC18140lj.A0X(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 7);
                }
            }
        }
        List listA0N = AbstractC18130li.A0N(strA0X, new String[]{InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1}, 0);
        ArrayList arrayList = new ArrayList(AnonymousClass177.A1Q(listA0N, 10));
        Iterator it = listA0N.iterator();
        while (it.hasNext()) {
            List listA0N2 = AbstractC18130li.A0N((String) it.next(), new String[]{"|"}, 0);
            String str = (String) (listA0N2.size() > 0 ? listA0N2.get(0) : "");
            CharSequence charSequence = "NONE";
            CharSequence charSequence2 = (CharSequence) (1 < listA0N2.size() ? listA0N2.get(1) : "NONE");
            if (!AbstractC18130li.A0Q(charSequence2)) {
                charSequence = charSequence2;
            }
            arrayList.add(new Reaction(str, AbstractC131246Fo.A00((String) charSequence)));
        }
        return arrayList;
    }
}

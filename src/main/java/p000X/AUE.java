package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes5.dex */
public final class AUE implements Runnable {
    public static final String __redex_internal_original_name = "RtcExpressionCircularEffectsAdapter$applyOrDownloadItem$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C92Q A01;
    public final /* synthetic */ C9AM A02;

    public AUE(C92Q c92q, C9AM c9am, int i) {
        this.A02 = c9am;
        this.A01 = c92q;
        this.A00 = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00eb  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        C9AM c9am = this.A02;
        C175488Hc c175488Hc = (C175488Hc) AbstractC165617oR.A0n(c9am, 67691);
        C92Q c92q = this.A01;
        if (!c175488Hc.A0B(c92q) && !C9AM.A06(c92q, c9am)) {
            C9AM.A03(c92q, c9am, this.A00);
            return;
        }
        Integer numA00 = C9AM.A00(c9am);
        EffectItem effectItemA01 = c92q.A01();
        int i = this.A00;
        if ((numA00 == null || numA00.intValue() != i) && ((effectItemA01 == null || effectItemA01.A01() != -1) && C18N.A1X(AbstractC93744aC.A0L(((C205369ok) C273418w.A0D(c9am.A0A)).A00), 36319050908842898L))) {
            AbstractC93754aD.A0I(c9am.A0G).post(new RunnableC21587ASl(c9am, i));
        }
        FbUserSession fbUserSession = c9am.A03;
        Context context = c9am.A01;
        if (!((C175488Hc) AbstractC29061Hl.A04(context, fbUserSession, 67691)).A0B(c92q) && !C9AM.A06(c92q, c9am)) {
            C78353kW c78353kW = C78343kV.A03;
            String str = C9AM.A0O;
            C24750yX.A0D(str);
            c78353kW.A06(str, "Attempting to apply effect that is not downloaded.", C18N.A1Z());
            return;
        }
        Integer numA002 = C9AM.A00(c9am);
        InterfaceC22267Ain interfaceC22267Ain = c92q instanceof C193779Co ? ((C193779Co) c92q).A00 : null;
        if (effectItemA01 != null && effectItemA01.A01() == c9am.A00) {
            C9AM.A01(fbUserSession, c92q, c9am, numA002, i);
        } else if (numA002 != null && numA002.intValue() == i) {
            C8JB c8jb = (C8JB) AbstractC29061Hl.A04(context, fbUserSession, 66075);
            if (c8jb.A0E() == C8I3.AVATAR_SDK_PRESETS) {
                return;
            }
            C8I7 c8i7 = (C8I7) AbstractC29061Hl.A04(context, fbUserSession, 66475);
            if (effectItemA01 == null) {
                if (c8i7.A0F()) {
                    C273418w.A0G(c9am.A07);
                    if (C123985sb.A00(fbUserSession) && c8jb.A0E() == C8I3.AVATAR_BACKGROUND) {
                        return;
                    }
                }
                interfaceC22267Ain = (InterfaceC22267Ain) ((A2B) AbstractC29061Hl.A04(context, fbUserSession, 66396)).A0E.getValue();
            } else if (!((C8I7) AbstractC165617oR.A0n(c9am, 66475)).A0F() || ((BaseItem) effectItemA01).A04 != C8I3.THIRD_PARTY) {
                C8I3 c8i3 = ((BaseItem) effectItemA01).A04;
                C24750yX.A0C(c8i3);
                C92Q c92q2 = c8i3 != C8I3.FILTERS ? C92Q.A04 : C92Q.A03;
                effectItemA01 = c92q2.A01();
            }
            i = 0;
        }
        if (effectItemA01 == null || effectItemA01.A01() != c9am.A00) {
            AbstractC93754aD.A0I(c9am.A0G).post(new AVX(c92q, effectItemA01, interfaceC22267Ain, c9am, numA002, null, i));
        }
    }
}

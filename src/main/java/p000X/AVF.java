package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.art.EffectItem;

/* loaded from: classes5.dex */
public final class AVF implements Runnable {
    public static final String __redex_internal_original_name = "RtcExpressionCircularEffectsAdapter$onBindViewHolder$2$1";
    public final /* synthetic */ double A00;
    public final /* synthetic */ C92Q A01;
    public final /* synthetic */ EnumC39817IvO A02;
    public final /* synthetic */ C9AT A03;
    public final /* synthetic */ C9AM A04;

    public AVF(C92Q c92q, EnumC39817IvO enumC39817IvO, C9AT c9at, C9AM c9am, double d) {
        this.A03 = c9at;
        this.A02 = enumC39817IvO;
        this.A00 = d;
        this.A01 = c92q;
        this.A04 = c9am;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C9AT c9at = this.A03;
        EnumC39817IvO enumC39817IvO = this.A02;
        boolean zA0A = c9at.A0A(enumC39817IvO, this.A00);
        C92Q c92q = this.A01;
        EffectItem effectItemA01 = c92q.A01();
        C9AM c9am = this.A04;
        FbUserSession fbUserSession = c9am.A03;
        EffectItem effectItem = ((C8HU) AbstractC29061Hl.A04(c9am.A01, fbUserSession, 66018)).A04;
        if (enumC39817IvO == EnumC39817IvO.A02 && C9AM.A05(c92q, c9am)) {
            if (!C24750yX.areEqual(effectItemA01 != null ? AbstractC165617oR.A0k(effectItemA01) : null, effectItem != null ? AbstractC165617oR.A0k(effectItem) : null) && C18N.A1X(AbstractC93744aC.A0L(((C205369ok) C273418w.A0D(c9am.A0A)).A00), 36319050908842898L)) {
                c9at.A08.setVisibility(0);
            }
        }
        if (zA0A) {
            ((C1918191y) C273418w.A0D(c9am.A0B)).A02(fbUserSession, c92q.A00(), C9AM.A05(c92q, c9am));
        }
    }
}

package p000X;

import android.content.Context;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* renamed from: X.EHq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30311EHq extends AbstractC30302EHh {
    public EHM A00;
    public EnumC143056mU A01;
    public Integer A02;
    public boolean A03;
    public final FbUserSession A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C868442g A0B;
    public final G0f A0C;
    public final MigColorScheme A0D;
    public final Runnable A0E;
    public final Context A0F;

    public C30311EHq(ViewGroup viewGroup, FbUserSession fbUserSession, C30300EHf c30300EHf) {
        super(viewGroup, c30300EHf, R.id._name_removed__res_0x7f0b17df);
        this.A04 = fbUserSession;
        this.A0C = new G0f();
        Context contextA0B = AbstractC93734aB.A0B(viewGroup);
        this.A0D = (MigColorScheme) AbstractC272018e.A07(contextA0B, 66203);
        this.A05 = AbstractC165607oQ.A0M();
        this.A09 = C273518x.A00(98438);
        this.A08 = C273318u.A00(100780);
        this.A07 = C273518x.A00(16427);
        this.A0A = C273518x.A00(16426);
        this.A02 = C0RG.A00;
        this.A0F = contextA0B;
        this.A06 = C273318u.A00(98510);
        this.A0B = (C868442g) C272118f.A01(99625);
        this.A01 = EnumC143056mU.A0X;
        this.A0E = new HAY(this);
    }

    public static final MontageCard A00(C30311EHq c30311EHq) {
        MontageCard montageCardA0r;
        MontageMetadata montageMetadata;
        MontageBucket montageBucket = ((AbstractC30302EHh) c30311EHq).A01;
        if (montageBucket == null || (montageCardA0r = ECF.A0r(montageBucket)) == null || (montageMetadata = montageCardA0r.A0A) == null || !montageMetadata.A0V) {
            return null;
        }
        return montageCardA0r;
    }

    public static final void A01(C30311EHq c30311EHq) {
        EHM ehm;
        if (c30311EHq.A00 != null) {
            C273418w.A0G(c30311EHq.A09);
            if (C18N.A1X(C1CO.A05(c30311EHq.A04), 72341422657510285L) && (ehm = c30311EHq.A00) != null) {
                C4GG c4ggA0e = C18N.A0e(ehm.A00.A0W.A03);
                while (c4ggA0e.hasNext()) {
                    AbstractC30302EHh abstractC30302EHh = (AbstractC30302EHh) c4ggA0e.next();
                    if (abstractC30302EHh instanceof C30309EHo) {
                        abstractC30302EHh.A04();
                    }
                }
            }
        }
        c30311EHq.A04();
    }
}

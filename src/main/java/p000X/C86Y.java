package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.MontageUser;
import com.facebook.messaging.montage.viewer.MontageViewerActivity;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.SingletonImmutableSet;

/* renamed from: X.86Y, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C86Y implements InterfaceC22181AhA {
    public static final EnumC143056mU A02 = EnumC143056mU.A0R;
    public final FbUserSession A00;
    public final C273418w A01 = C273518x.A00(16437);

    public C86Y(FbUserSession fbUserSession) {
        this.A00 = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(Context context, ImmutableList immutableList) {
        boolean z;
        MontageCard montageCard = (MontageCard) AbstractC12100Xa.A0a(immutableList, 0);
        if (montageCard != null) {
            C5QF c5qf = new C5QF();
            c5qf.A0D(montageCard.A0G);
            c5qf.A1q = montageCard.A0K;
            Message messageA0g = AbstractC93734aB.A0g(c5qf);
            C55052cz c55052cz = MontageBucketPreview.A0H;
            MontageUser montageUser = montageCard.A08;
            String str = montageUser != null ? montageUser.A02 : null;
            boolean z2 = montageCard.A0Q;
            if (!z2) {
                z = montageCard.A0R;
            }
            Intent intentA1A = MontageViewerActivity.A1A(context, messageA0g, c55052cz.A01(montageCard, str, 1, z, z2), A02, "");
            C24750yX.A0C(intentA1A);
            AbstractC10200Or.A09(context, intentA1A);
        }
    }

    @Override // p000X.InterfaceC22181AhA
    public int AX0(InterfaceC21908AcS interfaceC21908AcS) {
        return 0;
    }

    @Override // p000X.InterfaceC22181AhA
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        return true;
    }

    @Override // p000X.InterfaceC22181AhA
    public void Bud(Context context, View view, InterfaceC21908AcS interfaceC21908AcS) {
        AbstractC93754aD.A1K(context, interfaceC21908AcS);
        C6EL c6el = (C6EL) ((C131016Ek) interfaceC21908AcS).A00;
        FbUserSession fbUserSession = this.A00;
        C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 65743);
        Long lA0g = AbstractC18180ln.A0g(c6el.A08);
        String str = c6el.A04;
        if (str != null && C18N.A1X(C1CO.A03(), 72342891535541480L)) {
            ((C140926iV) C272118f.A01(100027)).A0L(context, AbstractC93734aB.A0F(str), fbUserSession, EnumC93794aH.A0i);
            return;
        }
        if (lA0g == null) {
            A00(context, C18N.A0c());
            return;
        }
        ((C51442Pk) C273418w.A0D(c273418wA02)).BeF(new SingletonImmutableSet(lA0g), C273418w.A0E(this.A01), new C22660ApM(47, context, this));
    }
}

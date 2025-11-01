package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.List;
import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* renamed from: X.Amd, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22499Amd implements InterfaceC164367m2 {
    public C23129Axg A00;
    public boolean A01;
    public final Fragment A02;
    public final FbUserSession A03;
    public final ThreadKey A04;
    public final InterfaceC30135E9v A05;
    public final EBO A06;
    public final InterfaceC90084Ig A07;

    public C22499Amd(Fragment fragment, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC30135E9v interfaceC30135E9v, EBO ebo, InterfaceC90084Ig interfaceC90084Ig) {
        C24750yX.A0G(interfaceC30135E9v, 4);
        AbstractC93754aD.A1M(ebo, interfaceC90084Ig);
        this.A02 = fragment;
        this.A03 = fbUserSession;
        this.A04 = threadKey;
        this.A05 = interfaceC30135E9v;
        this.A06 = ebo;
        this.A07 = interfaceC90084Ig;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0105  */
    @Override // p000X.InterfaceC164367m2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB AJq(AbstractC89334Eq abstractC89334Eq, C41681s6 c41681s6, Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C4H5 c4h5) {
        C24750yX.A0I(c41681s6, interfaceC1518978u);
        C24750yX.A0G(c4h5, 4);
        C147186tn c147186tn = (C147186tn) interfaceC1518978u.AW9(C147186tn.class);
        Context context = c41681s6.A0C;
        MigColorScheme migColorSchemeA0Z = AbstractC93754aD.A0Z(context, 66203);
        AnonymousClass710 anonymousClass710 = (AnonymousClass710) interfaceC1518978u.AW9(AnonymousClass710.class);
        C70B c70b = (C70B) interfaceC1518978u.AW9(C70B.class);
        FbUserSession fbUserSession = this.A03;
        int i = c147186tn.A00;
        C23129Axg c23129Axg = this.A00;
        if (c23129Axg == null) {
            AbstractC272018e.A05(147891);
            Fragment fragment = this.A02;
            ThreadKey threadKey = this.A04;
            String str = anonymousClass710.A01;
            C70z c70z = anonymousClass710.A00;
            InterfaceC30135E9v interfaceC30135E9v = this.A05;
            EBO ebo = this.A06;
            C03R c03r = anonymousClass710.A02;
            InterfaceC90084Ig interfaceC90084Ig = this.A07;
            C26165CVg c26165CVg = new C26165CVg();
            c26165CVg.A00 = fbUserSession;
            c26165CVg.A03 = c4h5;
            c26165CVg.A04 = interfaceC30135E9v;
            c26165CVg.A05 = ebo;
            c26165CVg.A07 = c03r;
            c26165CVg.A06 = interfaceC90084Ig;
            c26165CVg.A01 = C27791Ba.A00(context, 82765);
            c26165CVg.A02 = C273518x.A00(68070);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC93754aD.A1M(str, c70z);
            c23129Axg = new C23129Axg();
            c23129Axg.A00 = fragment;
            c23129Axg.A01 = fbUserSession;
            c23129Axg.A08 = threadKey;
            c23129Axg.A0C = str;
            c23129Axg.A0A = c70z;
            c23129Axg.A09 = c26165CVg;
            c23129Axg.A02 = C273318u.A00(68069);
            c23129Axg.A06 = C273318u.A00(83272);
            c23129Axg.A04 = C273518x.A00(68070);
            c23129Axg.A03 = C273318u.A00(83266);
            c23129Axg.A07 = C273318u.A00(68072);
            c23129Axg.A05 = C273318u.A00(83002);
            c23129Axg.A0B = (C6SQ) C272118f.A01(68533);
            c23129Axg.A0D = AbstractC07270Ab.A00(C25699C4w.A00);
            C27460CvU c27460CvU = (C27460CvU) C273418w.A0D(c23129Axg.A05);
            EnumEntries enumEntries = COD.A00;
            List listA00 = c27460CvU.A00(fbUserSession, AbstractC26462Cdw.A00(fbUserSession));
            if (!C18N.A1X(C273418w.A09(c23129Axg.A04), 36322976511118938L)) {
                boolean z = C18N.A1V(C1DO.A0A, C1CO.A08(), 36325300086724865L);
                c23129Axg.A0E = AbstractC22352AkD.A10(new BTB(listA00, 45, z));
                if (!c23129Axg.A01()) {
                    C273418w.A0G(c23129Axg.A04);
                    if (C18N.A1X(C1CO.A0A(c23129Axg.A01), 36322976513085035L)) {
                        c23129Axg.A0D.D60(C25700C4x.A00);
                    } else {
                        c23129Axg.A00(context, COD.A08, null, false);
                    }
                    C273418w.A0G(c23129Axg.A04);
                    FbUserSession fbUserSession2 = c23129Axg.A01;
                    if (C146706t0.A00(fbUserSession2)) {
                        Object objA0D = C273418w.A0D(c23129Axg.A06);
                        C4D0 viewModelScope = ViewModelKt.getViewModelScope(c23129Axg);
                        C187458rp c187458rp = new C187458rp(c23129Axg, 23);
                        C24750yX.A0G(fbUserSession2, 1);
                        AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22684Apk(fbUserSession2, objA0D, c187458rp, context, (InterfaceC09350Kg) null, 23, 42), viewModelScope, 2);
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A00 = c23129Axg;
                }
            }
        }
        boolean z2 = anonymousClass710.A05;
        int i2 = c70b.A00;
        C24750yX.A0G(migColorSchemeA0Z, 2);
        C25175Brg c25175Brg = new C25175Brg();
        c25175Brg.A02 = fbUserSession;
        c25175Brg.A05 = migColorSchemeA0Z;
        c25175Brg.A00 = i;
        c25175Brg.A04 = c23129Axg;
        c25175Brg.A06 = z2;
        c25175Brg.A01 = i2;
        c25175Brg.A03 = C273518x.A00(68070);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25175Brg;
    }

    @Override // p000X.InterfaceC164367m2
    public /* synthetic */ C1GB AKY(C41681s6 c41681s6, InterfaceC1518978u interfaceC1518978u, C4H5 c4h5) {
        return null;
    }

    @Override // p000X.InterfaceC164367m2
    public boolean BV2(InterfaceC1518978u interfaceC1518978u) {
        C24750yX.A0G(interfaceC1518978u, 0);
        AnonymousClass710 anonymousClass710 = (AnonymousClass710) interfaceC1518978u.AW9(AnonymousClass710.class);
        boolean z = this.A01;
        boolean z2 = anonymousClass710.A04;
        if (z != z2) {
            C23129Axg c23129Axg = this.A00;
            if (c23129Axg != null) {
                ((C167637sr) C273418w.A0D(c23129Axg.A02)).A00();
            }
            this.A00 = null;
        }
        this.A01 = z2;
        return z2;
    }
}

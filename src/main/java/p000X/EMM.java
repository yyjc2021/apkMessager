package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class EMM implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f1687$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public EMM(int i, Object obj, Object obj2, Object obj3) {
        this.f1687$t = i;
        this.A00 = obj3;
        this.A01 = obj2;
        this.A02 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.f1687$t) {
            case 0:
                GTB gtb = (GTB) this.A00;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                Context context = (Context) this.A02;
                try {
                    Uri uriA04 = C0C4.A04((String) obj);
                    if (uriA04 != null) {
                        gtb.A0D(context, uriA04, fbUserSession, EnumC93794aH.A0j);
                        return null;
                    }
                } catch (SecurityException | UnsupportedOperationException unused) {
                }
                ((G9P) gtb.A0C.get()).A00("MessengerBrowserLauncher", "Failed to parse urlString");
                return null;
            case 1:
                AbstractCollection abstractCollection = (AbstractCollection) this.A00;
                C0M4 c0m4 = (C0M4) this.A01;
                ImmutableList immutableList = (ImmutableList) this.A02;
                AbstractCollection abstractCollection2 = (AbstractCollection) obj;
                if (abstractCollection2.size() == abstractCollection.size()) {
                    return abstractCollection2;
                }
                C18960nH.A0F("MsysUserRepositoryImpl", "Not all users were loaded from Msys");
                return ((C48332Ba) c0m4.get()).A01(immutableList);
            case 2:
                C30430EMt c30430EMt = (C30430EMt) this.A00;
                C6HV c6hv = (C6HV) this.A02;
                C40974Ja4 c40974Ja4 = (C40974Ja4) ((C32951Fft) c30430EMt.A00).A0B.get();
                String strA0t = ((HT4) obj).A0t(-373202742);
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40974Ja4.A00), "messenger_story_creation");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A0B();
                    C30563ESq c30563ESq = new C30563ESq();
                    ECF.A1M(C2KN.A0U, c30563ESq);
                    c30563ESq.A01(C2KO.A11, "minor_surface");
                    c30563ESq.A01(C6HW.A00(c6hv), "entry_point");
                    c62112rgA0A.A7h(c30563ESq, "surface");
                    C30566ESt c30566ESt = new C30566ESt();
                    AbstractC22352AkD.A1A(C2KS.A03, c30566ESt);
                    C30564ESr c30564ESr = new C30564ESr();
                    c30564ESr.A07("id", strA0t);
                    c30566ESt.A02(c30564ESr, "asset");
                    c62112rgA0A.A7h(c30566ESt, "target");
                    c62112rgA0A.A0D("ai_ready_made_content");
                    c62112rgA0A.Beo();
                }
                return C0Es.A00;
            default:
                EMP emp = (EMP) this.A00;
                G3O g3o = (G3O) this.A01;
                InterfaceC36423HSd interfaceC36423HSd = (InterfaceC36423HSd) this.A02;
                C22795Arn c22795Arn = (C22795Arn) obj;
                HRI hri = emp.A09;
                if (hri == null) {
                    return null;
                }
                hri.Boo(interfaceC36423HSd, c22795Arn.A09, String.valueOf(g3o.A00), AbstractC33282Fmw.A00(g3o.A01), c22795Arn.A02, c22795Arn.A01, false);
                return null;
        }
    }
}

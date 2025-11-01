package p000X;

import androidx.lifecycle.LifecycleCoroutineScope;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.presence.api.model.Note;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bkk */
/* loaded from: classes6.dex */
public final class C24745Bkk extends C1H4 {
    public LifecycleCoroutineScope A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public Note A03;
    public BS3 A04;
    public C27046Cnx A05;
    public Function0 A06;
    public Function1 A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29540DuJ.A00);
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C29539DuI.A00);
        Note note = this.A03;
        C2JI.A00(c479229a, new C22687Apn(14, c2jgA00, this, c1075453gA00, c479229a), C18N.A1a(note.A05));
        C2JI.A00(c479229a, C22472AmC.A09(c479229a, this, c2jgA00, 40), new Object[]{c2jgA00.A00()});
        C29X c29xA0E = AbstractC22362AkN.A0E();
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (!((Collection) c2jgA00.A00()).isEmpty()) {
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            MigColorScheme migColorScheme = this.A02;
            FbUserSession fbUserSession = this.A01;
            BS3 bs3 = this.A04;
            List list = (List) c2jgA00.A00();
            C27046Cnx c27046Cnx = this.A05;
            AbstractC165637oT.A11(1, migColorScheme, fbUserSession, bs3);
            C24750yX.A0G(list, 5);
            C24649BjC c24649BjC = new C24649BjC();
            c24649BjC.A01 = migColorScheme;
            c24649BjC.A00 = fbUserSession;
            c24649BjC.A02 = note;
            c24649BjC.A03 = bs3;
            c24649BjC.A05 = list;
            c24649BjC.A04 = c27046Cnx;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC165627oS.A1G(c24649BjC, c41681s62, c2h4A0V2, c2h4A0V);
        }
        return C2H5.A0F(c41681s6, c2h4A0V, c29xA0E);
    }
}

package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.p116ui.emoji.model.DrawableBackedEmoji;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.Brq */
/* loaded from: classes6.dex */
public final class C25185Brq extends C1H4 {
    public FbUserSession A00;
    public TriState A01;
    public C41681s6 A02;
    public E9O A03;
    public ThreadCustomization A04;
    public C27596CyH A05;
    public MigColorScheme A06;
    public ThreadThemeInfo A07;
    public boolean A08;

    public static final boolean A05(C2JG c2jg, C113975Wi c113975Wi, C25185Brq c25185Brq) {
        ThreadCustomization threadCustomization;
        return c25185Brq.A08 || (c113975Wi.A01() && c25185Brq.A01.asBoolean(false) && (AbstractC165627oS.A1Y(c2jg) || ((threadCustomization = c25185Brq.A04) != null && C24750yX.areEqual(threadCustomization.A02, ThreadCustomization.A03.A02))));
    }

    public static final boolean A06(C113975Wi c113975Wi, C25185Brq c25185Brq) {
        if (!c113975Wi.A01()) {
            return false;
        }
        TriState triState = c25185Brq.A01;
        return triState.asBoolean(false) || (C18N.A1X(C1CO.A08(), 36317113879375910L) && triState.isSet());
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0149  */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        C1GB c1gb;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = this.A02;
        Context contextA00 = C41681s6.A00(c41681s6);
        FbUserSession fbUserSession = this.A00;
        C113975Wi c113975Wi = (C113975Wi) AbstractC29061Hl.A06(fbUserSession, 67754);
        C146096ru c146096ru = (C146096ru) AbstractC29061Hl.A06(fbUserSession, 67751);
        C208559vc c208559vc = (C208559vc) AbstractC272018e.A05(69526);
        C209289xI c209289xI = (C209289xI) AbstractC272018e.A05(69522);
        C201289gp c201289gp = (C201289gp) AbstractC29061Hl.A06(fbUserSession, 69490);
        ThreadCustomization threadCustomization = this.A04;
        String str = threadCustomization != null ? threadCustomization.A02 : null;
        DrawableBackedEmoji drawableBackedEmoji = new DrawableBackedEmoji();
        drawableBackedEmoji.A00 = 0;
        drawableBackedEmoji.A01 = "HOTLIKE";
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ImmutableList immutableListA0y = AbstractC93734aB.A0y(drawableBackedEmoji);
        C2JG c2jgA00 = C2JB.A00(c479229a, C29677DwW.A00(this, c113975Wi, 11));
        C2JG c2jgA002 = C2JB.A00(c479229a, new C22475AmF(this, 39));
        C2JG c2jgA003 = C2JB.A00(c479229a, new C22475AmF(this, 40));
        C2JG c2jgA004 = C2JB.A00(c479229a, C22496Ama.A00(c2jgA002, this, c113975Wi, 9));
        C2JI.A00(c479229a, new C22552AnX(3, c2jgA002, c2jgA003, c2jgA004, this, c113975Wi, c2jgA00), new Object[]{Boolean.valueOf(this.A08), this.A01, threadCustomization});
        C29Y c29y = C29X.A02;
        MigColorScheme migColorScheme = this.A06;
        float fA00 = C0CS.A00(contextA00, 12.0f);
        float[] fArr = new float[8];
        AbstractC22353AkE.A1W(fArr, fA00, 0, 1, 2);
        fArr[3] = fA00;
        AbstractC165637oT.A1U(fArr, 0.0f);
        C29X c29xA00 = C61682qx.A00(AbstractC165637oT.A0V(C0RG.A00, new C64X(fArr, migColorScheme.AlR()), 2), C0RG.A1O, 0, AbstractC22359AkK.A06());
        C41681s6 c41681s62 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
        if (c113975Wi.A01()) {
            C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
            AbstractC22356AkH.A1O(c2heA0n, 2132031284);
            c2heA0n.A1t(AnonymousClass277.ALL, 8.0f);
            c2heA0n.A0G();
            AbstractC93744aC.A1H(c2h4A0V, c2heA0n);
        }
        if (!AbstractC165627oS.A1Y(c2jgA003)) {
            String str2 = str;
            if (str == null) {
                str2 = "HOTLIKE";
            }
            if (c2jgA004.A00() == EnumC25940CKm.A03) {
                C24066BZn c24066BZnA05 = C25481BxJ.A05(c41681s6);
                c24066BZnA05.A2O(fbUserSession);
                c24066BZnA05.A2Q(migColorScheme);
                ThreadThemeInfo threadThemeInfo = this.A07;
                C25481BxJ c25481BxJ = c24066BZnA05.A01;
                c25481BxJ.A09 = threadThemeInfo;
                c25481BxJ.A0F = true;
                C47R[] c47rArr = ReactionsSet.A02;
                c24066BZnA05.A01.A06 = new ReactionsSet(C18N.A13(str2), C18N.A13(str2));
                int iA00 = c201289gp.A00();
                C25481BxJ c25481BxJ2 = c24066BZnA05.A01;
                c25481BxJ2.A00 = iA00;
                c25481BxJ2.A04 = this.A03;
                c24066BZnA05.A2P(new DMA(this, 1));
                c24066BZnA05.A2R(c209289xI.A00(fbUserSession, immutableListA0y));
                c2h4A0V.A00(C24066BZn.A06(c24066BZnA05));
            }
            if (c2jgA004.A00() == EnumC25940CKm.A02) {
                C25439Bwd c25439Bwd = new C25439Bwd();
                C23993BWs c23993BWs = new C23993BWs(c25439Bwd, c41681s6, 0, 0);
                String[] strArr = {"colorScheme", "fbUserSession", "listener", "selectedEmoji"};
                c23993BWs.A03 = strArr;
                BitSet bitSetA1D = AbstractC93734aB.A1D(4);
                c23993BWs.A02 = bitSetA1D;
                c23993BWs.A01 = c25439Bwd;
                c23993BWs.A00 = c41681s6;
                bitSetA1D.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c25439Bwd.A02 = migColorScheme;
                bitSetA1D.set(0);
                c25439Bwd.A00 = fbUserSession;
                bitSetA1D.set(1);
                if (str == null) {
                    str = "HOTLIKE";
                }
                c25439Bwd.A03 = str;
                bitSetA1D.set(3);
                c25439Bwd.A01 = new DMB(c146096ru, c208559vc, this);
                bitSetA1D.set(2);
                c23993BWs.A0T();
                AbstractC88894Cm.A05(bitSetA1D, strArr, 4);
                c23993BWs.A0D();
                c1gb = c23993BWs.A01;
            }
            if (AbstractC165627oS.A1Y(c2jgA00)) {
                c2h4A0V.A00(new C120725mb(null, null, EnumC44251wz.A04, null, migColorScheme, EnumC120715ma.A03, new DST(c2jgA004, 4), AbstractC26537CfL.A00(AbstractC165617oR.A0y(AbstractC480029j.A08(c2h4A0V, 2132022073), AbstractC480029j.A08(c2h4A0V, 2132018994))), ((EnumC25940CKm) c2jgA004.A00()).index, true, false, false));
            }
            return C2H5.A0F(c41681s62, c2h4A0V, c29xA00);
        }
        C25334Buw c25334Buw = new C25334Buw();
        C23994BWt c23994BWt = new C23994BWt(c25334Buw, c41681s6, 0, 0);
        String[] strArrA1a = AbstractC22356AkH.A1a();
        c23994BWt.A03 = strArrA1a;
        BitSet bitSetA1D2 = AbstractC93734aB.A1D(2);
        c23994BWt.A02 = bitSetA1D2;
        c23994BWt.A01 = c25334Buw;
        c23994BWt.A00 = c41681s6;
        bitSetA1D2.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c25334Buw.A00 = fbUserSession;
        bitSetA1D2.set(1);
        c25334Buw.A01 = migColorScheme;
        bitSetA1D2.set(0);
        c23994BWt.A0T();
        AbstractC88894Cm.A05(bitSetA1D2, strArrA1a, 2);
        c23994BWt.A0D();
        c1gb = c23994BWt.A01;
        c2h4A0V.A00(c1gb);
        if (AbstractC165627oS.A1Y(c2jgA00)) {
        }
        return C2H5.A0F(c41681s62, c2h4A0V, c29xA00);
    }
}

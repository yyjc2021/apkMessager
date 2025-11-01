package p000X;

import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.AyX */
/* loaded from: classes6.dex */
public final class C23179AyX extends AbstractC56454S8e {
    public static final AbstractC57285SkJ A0C = new C37484Hrc(2);
    public int A00;
    public FbUserSession A01;
    public CRT A02;
    public MsgrQuicksnapViewerFragment A03;
    public C27844D9j A04;
    public C26989Cmr A05;
    public C26990Cms A06;
    public MigColorScheme A07;
    public Function0 A08;
    public Function0 A09;
    public Function2 A0A;
    public Function2 A0B;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        LithoView lithoView;
        C24845BmM c24845BmM;
        C23212Az4 c23212Az4 = (C23212Az4) c44c;
        C24750yX.A0G(c23212Az4, 0);
        C23934BRl c23934BRl = (C23934BRl) ((AbstractC56454S8e) this).A00.A02.get(i);
        int iOrdinal = c23934BRl.A01.ordinal();
        if (iOrdinal == 0) {
            LithoView lithoView2 = c23212Az4.A00;
            FbUserSession fbUserSession = this.A01;
            MigColorScheme migColorScheme = this.A07;
            MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment = this.A03;
            Function2 function2 = this.A0A;
            Function2 function22 = this.A0B;
            Function0 function0 = this.A08;
            CRT crt = this.A02;
            C26989Cmr c26989Cmr = this.A05;
            C27844D9j c27844D9j = this.A04;
            C26990Cms c26990Cms = this.A06;
            C24750yX.A0G(fbUserSession, 2);
            AbstractC93764aE.A14(migColorScheme, msgrQuicksnapViewerFragment, function2);
            AbstractC165637oT.A1O(function22, function0);
            AbstractC165617oR.A1W(crt, 10, c26989Cmr);
            AbstractC22360AkL.A1R(c27844D9j, c26990Cms);
            C24845BmM c24845BmM2 = new C24845BmM();
            c24845BmM2.A02 = this.A00 | 9221401712017801216L;
            c24845BmM2.A03 = fbUserSession;
            c24845BmM2.A06 = c23934BRl;
            c24845BmM2.A00 = 6.0f;
            c24845BmM2.A0A = migColorScheme;
            c24845BmM2.A05 = msgrQuicksnapViewerFragment;
            c24845BmM2.A0C = function2;
            c24845BmM2.A0D = function22;
            c24845BmM2.A0B = function0;
            c24845BmM2.A04 = crt;
            c24845BmM2.A01 = i;
            c24845BmM2.A08 = c26989Cmr;
            c24845BmM2.A07 = c27844D9j;
            c24845BmM2.A09 = c26990Cms;
            c24845BmM = c24845BmM2;
            lithoView = lithoView2;
        } else {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            LithoView lithoView3 = c23212Az4.A00;
            MigColorScheme migColorScheme2 = this.A07;
            Function0 function02 = this.A09;
            AbstractC22360AkL.A1O(migColorScheme2, function02);
            C24409BfK c24409BfK = new C24409BfK();
            c24409BfK.A01 = this.A00 | 9221401712017801216L;
            c24409BfK.A00 = 6.0f;
            c24409BfK.A02 = migColorScheme2;
            c24409BfK.A03 = function02;
            c24845BmM = c24409BfK;
            lithoView = lithoView3;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A11(c24845BmM);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        C24750yX.A0G(viewGroup, 0);
        LithoView lithoViewA01 = LithoView.A01(viewGroup.getContext(), null);
        AbstractC22359AkK.A19(lithoViewA01);
        lithoViewA01.setClipToPadding(false);
        lithoViewA01.setClipChildren(false);
        C23212Az4 c23212Az4 = new C23212Az4(lithoViewA01);
        c23212Az4.A00 = lithoViewA01;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c23212Az4;
    }
}

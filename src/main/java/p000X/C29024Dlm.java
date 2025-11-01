package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.montage.composer.analytics.perf.MontageQuickPerformanceLogger;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dlm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C29024Dlm extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1444$t;
    public int A00;
    public Object A01;
    public final int A02;
    public final int A03;
    public final Object A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29024Dlm(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i, int i2, int i3) {
        super(2, interfaceC09350Kg);
        this.f1444$t = i3;
        this.A04 = obj;
        this.A02 = i;
        this.A03 = i2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        int i;
        int i2;
        int i3;
        Object obj3;
        Object obj4;
        int i4;
        int i5;
        int i6;
        switch (this.f1444$t) {
            case 0:
                obj2 = this.A04;
                i = this.A02;
                i2 = this.A03;
                i3 = 0;
                break;
            case 1:
                obj2 = this.A04;
                i = this.A02;
                i2 = this.A03;
                i3 = 1;
                break;
            case 2:
                obj3 = this.A04;
                obj4 = this.A01;
                i4 = this.A03;
                i5 = this.A02;
                i6 = 2;
                return new C29024Dlm(obj3, obj4, interfaceC09350Kg, i4, i5, i6);
            default:
                obj3 = this.A04;
                i4 = this.A03;
                i5 = this.A02;
                obj4 = this.A01;
                i6 = 3;
                return new C29024Dlm(obj3, obj4, interfaceC09350Kg, i4, i5, i6);
        }
        C29024Dlm c29024Dlm = new C29024Dlm(obj2, interfaceC09350Kg, i, i2, i3);
        c29024Dlm.A01 = obj;
        return c29024Dlm;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29024Dlm) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        String str;
        switch (this.f1444$t) {
            case 0:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                BSa bSa = (BSa) this.A01;
                B5S b5s = (B5S) this.A04;
                int i = this.A02;
                int i2 = this.A03;
                LithoView lithoView = b5s.A00;
                if (lithoView != null) {
                    int i3 = C25236Bsn.A0K;
                    C0K4 c0k4 = b5s.A08;
                    FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b5s.A06);
                    MigColorScheme migColorScheme = b5s.A02;
                    if (migColorScheme == null) {
                        C24750yX.A0O("darkColorScheme");
                        throw C0RU.createAndThrow();
                    }
                    AbstractC27651CzM abstractC27651CzM = b5s.A01;
                    if (abstractC27651CzM == null) {
                        throw AnonymousClass001.A0O();
                    }
                    boolean z = bSa.A09;
                    String str2 = bSa.A00;
                    String str3 = bSa.A07;
                    Context context = b5s.getContext();
                    if (context == null) {
                        throw AnonymousClass001.A0O();
                    }
                    String string = context.getString(2132018351, AnonymousClass001.A1a(Integer.valueOf(i), i2));
                    C24750yX.A0C(string);
                    Bundle bundle = b5s.mArguments;
                    String string2 = bundle != null ? bundle.getString("UgcEnhancedCreationAvatarFragment.persona_id") : null;
                    String strA07 = AiBotCreationViewModel.A07(b5s.A09);
                    C0M4 c0m4 = b5s.A05.A00;
                    boolean zA1X = AbstractC22362AkN.A1X(c0m4, c0k4);
                    boolean zA1Y = AbstractC22362AkN.A1Y(c0m4, c0k4);
                    boolean zA1E = AbstractC22355AkG.A0R(c0m4).A1E(AbstractC165607oQ.A0C(c0k4));
                    boolean zA1X2 = C18N.A1X(AbstractC22359AkK.A0k(AbstractC22355AkG.A0R(c0m4), c0k4.getValue()), 72341650291301780L);
                    c0m4.get();
                    boolean zA0f = C34781ei.A0f(AbstractC165607oQ.A0C(c0k4));
                    AbstractC36459HTy abstractC36459HTy = b5s.A04;
                    C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(b5s, 12);
                    C24750yX.A0G(fbUserSessionA0C, 1);
                    C24750yX.A0G(migColorSchemeA0o, 2);
                    C24750yX.A0G(abstractC36459HTy, 18);
                    C25236Bsn c25236Bsn = new C25236Bsn();
                    c25236Bsn.A02 = fbUserSessionA0C;
                    c25236Bsn.A05 = migColorSchemeA0o;
                    c25236Bsn.A06 = migColorScheme;
                    c25236Bsn.A04 = abstractC27651CzM;
                    c25236Bsn.A0F = z;
                    c25236Bsn.A07 = str2;
                    c25236Bsn.A0A = str3;
                    c25236Bsn.A0B = string;
                    c25236Bsn.A09 = string2;
                    c25236Bsn.A08 = strA07;
                    c25236Bsn.A00 = i;
                    c25236Bsn.A01 = i2;
                    c25236Bsn.A0H = zA1X;
                    c25236Bsn.A0D = zA1Y;
                    c25236Bsn.A0G = zA1E;
                    c25236Bsn.A0E = zA1X2;
                    c25236Bsn.A0I = zA0f;
                    c25236Bsn.A03 = abstractC36459HTy;
                    c25236Bsn.A0C = c22615AoZA0w;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView.A11(c25236Bsn);
                }
                if (!bSa.A09) {
                    C0M4 c0m42 = b5s.A07.A00;
                    DA3 da3 = (DA3) c0m42.get();
                    b5s.A08.getValue();
                    C0K4 c0k42 = b5s.A09;
                    C2ON c2onA01 = AiBotCreationViewModel.A01(c0k42);
                    String strA08 = AiBotCreationViewModel.A08(c0k42);
                    String strA072 = AiBotCreationViewModel.A07(c0k42);
                    C24750yX.A0G(strA072, 3);
                    C1NF c1nf = (C1NF) C273418w.A03(da3.A00);
                    C1OD c1od = C1OD.A02;
                    C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, "gen_ai_studio_msgr_creation_client_event");
                    if (c62112rgA00.isSampled()) {
                        AbstractC22363AkO.A17(c2onA01, c62112rgA00, strA072, "enhanced_creation_avatar_screen_create_new_image_shown", strA08);
                    }
                    DA3 da32 = (DA3) c0m42.get();
                    C2ON c2onA012 = AiBotCreationViewModel.A01(c0k42);
                    String strA082 = AiBotCreationViewModel.A08(c0k42);
                    String strA073 = AiBotCreationViewModel.A07(c0k42);
                    C24750yX.A0G(strA073, 2);
                    C62112rg c62112rgA002 = C1NF.A00((C1NF) C273418w.A03(da32.A00), c1od, "gen_ai_studio_msgr_creation_client_event");
                    if (c62112rgA002.isSampled()) {
                        AbstractC22363AkO.A17(c2onA012, c62112rgA002, strA073, "enhanced_creation_avatar_screen_edit_image_shown", strA082);
                    }
                    String str4 = bSa.A06;
                    if (str4 == null || str4.length() == 0 || (str = bSa.A00) == null || str.length() == 0 || bSa.A02 != null) {
                        String strA0z = AbstractC22362AkN.A0z(b5s);
                        String strA0k = bSa.A02;
                        if (strA0k == null) {
                            strA0k = AbstractC93744aC.A0k(AbstractC93744aC.A05(b5s), 2132022295);
                        }
                        B5S.A01(b5s, strA0z, strA0k);
                        break;
                    }
                }
                break;
            case 1:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C22454Alu c22454Alu = (C22454Alu) this.A01;
                B5J b5j = (B5J) this.A04;
                int i4 = this.A02;
                int i5 = this.A03;
                LithoView lithoView2 = b5j.A00;
                if (lithoView2 != null) {
                    C0K4 c0k43 = b5j.A07;
                    FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(c0k43);
                    MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(b5j.A04);
                    AbstractC27651CzM abstractC27651CzM2 = b5j.A01;
                    if (abstractC27651CzM2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    Context context2 = b5j.getContext();
                    if (context2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    String strA0s = AbstractC165617oR.A0s(context2, AbstractC22352AkD.A0k(i4), AbstractC22352AkD.A0k(i5), 2132018351);
                    C24750yX.A0C(strA0s);
                    boolean z2 = c22454Alu.A08;
                    String strA074 = AiBotCreationViewModel.A07(b5j.A08);
                    String str5 = c22454Alu.A07;
                    if (str5 == null) {
                        str5 = "";
                    }
                    C45441zC c45441zC = b5j.A06;
                    boolean zA1b = AbstractC22362AkN.A1b(c0k43);
                    C0M4 c0m43 = b5j.A03.A00;
                    boolean zA1X3 = AbstractC22362AkN.A1X(c0m43, c0k43);
                    boolean zA1Y2 = AbstractC22362AkN.A1Y(c0m43, c0k43);
                    c0m43.get();
                    boolean zA0f2 = C34781ei.A0f(AbstractC165607oQ.A0C(c0k43));
                    C22615AoZ c22615AoZA0w2 = AbstractC22352AkD.A0w(b5j, 17);
                    C24750yX.A0G(fbUserSessionA0C2, 1);
                    C24750yX.A0G(migColorSchemeA0o2, 2);
                    AbstractC165617oR.A1V(strA074, 7, c45441zC);
                    C25238Bsp c25238Bsp = new C25238Bsp();
                    c25238Bsp.A02 = fbUserSessionA0C2;
                    c25238Bsp.A06 = migColorSchemeA0o2;
                    c25238Bsp.A05 = abstractC27651CzM2;
                    c25238Bsp.A09 = strA0s;
                    c25238Bsp.A0D = z2;
                    c25238Bsp.A03 = c22454Alu;
                    c25238Bsp.A07 = strA074;
                    c25238Bsp.A00 = i4;
                    c25238Bsp.A01 = i5;
                    c25238Bsp.A08 = str5;
                    c25238Bsp.A04 = c45441zC;
                    c25238Bsp.A0C = zA1b;
                    c25238Bsp.A0E = zA1X3;
                    c25238Bsp.A0B = zA1Y2;
                    c25238Bsp.A0F = zA0f2;
                    c25238Bsp.A0A = c22615AoZA0w2;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView2.A11(c25238Bsp);
                }
                String str6 = c22454Alu.A06;
                if (str6 != null) {
                    String strA0z2 = AbstractC22362AkN.A0z(b5j);
                    C93784aG c93784aGA0l = AbstractC22358AkJ.A0l();
                    Context context3 = b5j.getContext();
                    if (context3 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C23061AwO c23061AwOA04 = c93784aGA0l.A04(context3);
                    c23061AwOA04.A0J(str6);
                    c23061AwOA04.A0F(DialogInterfaceOnClickListenerC27875DBp.A00, AbstractC22363AkO.A0k(c23061AwOA04, b5j, strA0z2));
                    AbstractC22355AkG.A17(c23061AwOA04);
                    break;
                }
                break;
            case 2:
                C0AY c0ay = C0AY.A02;
                if (this.A00 != 0) {
                    C0AX.A01(obj);
                    break;
                } else {
                    C0AX.A01(obj);
                    MontageQuickPerformanceLogger montageQuickPerformanceLogger = (MontageQuickPerformanceLogger) this.A04;
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    int i6 = this.A03;
                    int i7 = this.A02;
                    this.A00 = 1;
                    if (MontageQuickPerformanceLogger.A01(fbUserSession, montageQuickPerformanceLogger, this, i6, i7) == c0ay) {
                        return c0ay;
                    }
                }
                break;
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                DEc dEc = (DEc) this.A04;
                int i8 = this.A03;
                Integer numA0k = AbstractC22352AkD.A0k(i8);
                int i9 = this.A02;
                dEc.A03 = C18N.A17(numA0k, AbstractC22352AkD.A0k(i9));
                if (i8 == i9) {
                    ((C27541Cwy) dEc.A0F.getValue()).A00(C18N.A17(this.A01, AbstractC22352AkD.A0k(i8)));
                    break;
                }
                break;
        }
        return C0Es.A00;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29024Dlm(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i, int i2, int i3) {
        super(2, interfaceC09350Kg);
        this.f1444$t = i3;
        this.A04 = obj;
        this.A01 = obj2;
        this.A03 = i;
        this.A02 = i2;
    }
}

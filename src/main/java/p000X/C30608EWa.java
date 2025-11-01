package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.settings.plugins.interfaces.mesettings.settingsitem.MeSettingsKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.EWa, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30608EWa extends C4J4 {
    public Context A00;
    public FbUserSession A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public FiB A0B;
    public C113345Tk A0C;
    public C33907Fxw A0D;
    public C33912Fy1 A0E;
    public C33912Fy1 A0F;
    public C33912Fy1 A0G;
    public C33912Fy1 A0H;
    public C33912Fy1 A0I;
    public C33912Fy1 A0J;
    public C33912Fy1 A0K;
    public C33912Fy1 A0L;
    public C33912Fy1 A0M;
    public C33912Fy1 A0N;
    public C33912Fy1 A0O;
    public C33912Fy1 A0P;
    public C33912Fy1 A0Q;
    public C33912Fy1 A0R;
    public InterfaceC162497ip A0S;
    public EWZ A0T;
    public MigColorScheme A0U;
    public ImmutableList A0V;
    public Boolean A0W;
    public String A0X;

    public static ImmutableList A00(C30608EWa c30608EWa, ImmutableList immutableList, int i) {
        ImmutableList.Builder builder = ImmutableList.builder();
        if (!immutableList.isEmpty()) {
            String string = c30608EWa.A00.getString(i);
            MigColorScheme migColorScheme = c30608EWa.A0U;
            C18P.A1I(string, migColorScheme);
            C5AM c5am = new C5AM();
            c5am.A01 = string;
            c5am.A00 = migColorScheme;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            builder.add((Object) c5am);
        }
        return C1C4.A02(builder, immutableList);
    }

    public static void A01(C30608EWa c30608EWa, ImmutableList.Builder builder, @MeSettingsKey C33912Fy1 c33912Fy1, String str) {
        Boolean bool;
        c30608EWa.A02.get();
        if (C34411du.A00(C1BN.A06(C18Q.A09())) != 1 || MeSettingsKey.A00.contains(str)) {
            ImmutableList immutableListALr = c33912Fy1.A00.A00.ALr(c30608EWa.A0U, str);
            if (immutableListALr != null) {
                C4GG it = immutableListALr.iterator();
                while (it.hasNext()) {
                    GLA gla = (GLA) it.next();
                    if (gla == null || (bool = gla.A04) == null || !bool.booleanValue()) {
                        FbUserSession fbUserSession = c30608EWa.A01;
                        String str2 = c30608EWa.A0X;
                        C24750yX.A0G(fbUserSession, 0);
                        if (gla != null) {
                            CharSequence charSequence = gla.A08;
                            C24750yX.A0C(charSequence);
                            if (!D9O.A00(fbUserSession, charSequence, str2)) {
                                c30608EWa.A0A.get();
                                InterfaceC163557ke interfaceC163557keA00 = GFo.A00(c30608EWa.A0D, gla, c30608EWa.A0U);
                                String str3 = str;
                                String str4 = gla.A09;
                                if (str4 != null) {
                                    str3 = str4;
                                }
                                InterfaceC162497ip interfaceC162497ip = c30608EWa.A0S;
                                if (interfaceC163557keA00 != null) {
                                    if (str3 != null && interfaceC162497ip != null) {
                                        C5EK c5ek = new C5EK();
                                        c5ek.A00 = interfaceC162497ip;
                                        c5ek.A01 = str3;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        interfaceC163557keA00 = new AnonymousClass575(interfaceC163557keA00, c5ek);
                                    }
                                    builder.add((Object) interfaceC163557keA00);
                                }
                            }
                        }
                    }
                }
                return;
            }
            GLA glaALq = c33912Fy1.A00.A00.ALq(c30608EWa.A0U, str);
            if (glaALq != null) {
                Boolean bool2 = glaALq.A04;
                if (bool2 == null || !bool2.booleanValue()) {
                    FbUserSession fbUserSession2 = c30608EWa.A01;
                    String str5 = c30608EWa.A0X;
                    C24750yX.A0G(fbUserSession2, 0);
                    CharSequence charSequence2 = glaALq.A08;
                    C24750yX.A0C(charSequence2);
                    if (D9O.A00(fbUserSession2, charSequence2, str5)) {
                        return;
                    }
                    c30608EWa.A0A.get();
                    InterfaceC163557ke interfaceC163557keA002 = GFo.A00(c30608EWa.A0D, glaALq, c30608EWa.A0U);
                    String str6 = glaALq.A09;
                    if (str6 != null) {
                        str = str6;
                    }
                    InterfaceC162497ip interfaceC162497ip2 = c30608EWa.A0S;
                    if (interfaceC163557keA002 != null) {
                        if (str != null && interfaceC162497ip2 != null) {
                            C5EK c5ek2 = new C5EK();
                            c5ek2.A00 = interfaceC162497ip2;
                            c5ek2.A01 = str;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            interfaceC163557keA002 = new AnonymousClass575(interfaceC163557keA002, c5ek2);
                        }
                        builder.add((Object) interfaceC163557keA002);
                    }
                }
            }
        }
    }

    public static void A02(C30608EWa c30608EWa, ImmutableList.Builder builder, @MeSettingsKey C33912Fy1 c33912Fy1, String... strArr) {
        for (String str : strArr) {
            A01(c30608EWa, builder, c33912Fy1, str);
        }
    }

    public static boolean A03(C30608EWa c30608EWa) {
        c30608EWa.A09.get();
        return C2AO.A03() && !((C34831en) c30608EWa.A08.get()).A01(c30608EWa.A01);
    }

    @Override // p000X.C4J4
    public void A06() {
        ((C84163ve) this.A05.get()).A00();
    }

    public ImmutableList A07(FbUserSession fbUserSession) {
        if (((C34331dm) C272118f.A01(67365)).A03(fbUserSession, 84)) {
            C47924MqZ c47924MqZ = (C47924MqZ) this.A07.get();
            Context context = this.A00;
            String str = this.A0X;
            MigColorScheme migColorScheme = this.A0U;
            C24750yX.A0I(fbUserSession, context);
            if (C18N.A1X(C1CO.A0B(migColorScheme, 3), 36317049454211074L)) {
                C27211Cqg c27211Cqg = new C27211Cqg(context, fbUserSession, c47924MqZ);
                C5AG c5ag = new C5AG();
                c5ag.A01 = migColorScheme;
                c5ag.A02 = str;
                c5ag.A00 = c27211Cqg;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return ImmutableList.m411of((Object) c5ag);
            }
        }
        return ImmutableList.m410of();
    }
}

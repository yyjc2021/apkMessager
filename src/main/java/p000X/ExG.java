package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.integrity.frx.model.EvidencePage;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public final class ExG extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 10)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C1GB A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public GQK A02;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public EvidencePage A03;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A04;

    public ExG() {
        super("EvidenceComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01d9 A[PHI: r16
      0x01d9: PHI (r16v2 boolean) = (r16v0 boolean), (r16v3 boolean) binds: [B:116:0x0236, B:102:0x01d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0243  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        FLV flvA01;
        boolean zA1X;
        InterfaceC90164Io interfaceC90164IoA08;
        long j;
        int i;
        InterfaceC163557ke interfaceC163557keA00;
        int i2;
        FbUserSession fbUserSession = this.A00;
        C1GB c1gb = this.A01;
        EvidencePage evidencePage = this.A03;
        GQK gqk = this.A02;
        MigColorScheme migColorScheme = this.A04;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0k(1, fbUserSession, evidencePage, gqk);
        C24750yX.A0G(migColorScheme, 5);
        Context context = c41681s6.A0C;
        GA6 ga6 = (GA6) AbstractC165607oQ.A13(context, 99577);
        C273418w c273418wA00 = C273318u.A00(100058);
        ImmutableList.Builder builder = ImmutableList.builder();
        User user = evidencePage.A01;
        if (user == null) {
            String str = evidencePage.A07;
            if (str != null) {
                String str2 = evidencePage.A06;
                C27552CxL c27552CxL = new C27552CxL();
                c27552CxL.A02 = AbstractC93744aC.A03(str, str2);
                c27552CxL.A07 = str;
                c27552CxL.A01 = 2;
                c27552CxL.A05 = str2;
                c27552CxL.A00 = 4;
                c27552CxL.A04 = migColorScheme;
                builder.add((Object) c27552CxL.A00());
            }
            String strA0t = C18N.A0t(context, 2132026213);
            DAl dAl = new DAl();
            dAl.A08(strA0t);
            dAl.A07 = migColorScheme;
            dAl.A05 = DAC.A02(EnumC34141dR.A2A, C2JK.SIZE_32, new GwI(gqk, fbUserSession, 2), migColorScheme, strA0t);
            ECK.A1U(C57A.A09, new Gv2(gqk, fbUserSession, 14), dAl, builder);
            flvA01 = evidencePage.A01();
            if (flvA01 != FLV.A02 && flvA01 != FLV.A04) {
                ImmutableList immutableList = evidencePage.A03;
                C24750yX.A0C(immutableList);
                builder.addAll(ga6.A01(fbUserSession, new C35175Glp(fbUserSession, gqk), migColorScheme, immutableList));
                ImmutableList immutableList2 = evidencePage.A02;
                if (immutableList2 != null && !immutableList2.isEmpty()) {
                    String strA0t2 = C18N.A0t(context, 2132026212);
                    InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A04;
                    C24750yX.A0D(interfaceC90634Ku);
                    builder.add((Object) new C1086258j(null, null, interfaceC90634Ku, null, migColorScheme, strA0t2, null, null, null, 1, strA0t2.hashCode(), true));
                    builder.addAll(ga6.A01(fbUserSession, new C35175Glp(fbUserSession, gqk), migColorScheme, immutableList2));
                }
            }
        } else {
            flvA01 = evidencePage.A01();
            z = flvA01 == FLV.A02;
            C273418w.A0G(c273418wA00);
            boolean z = evidencePage.A09;
            boolean zA0C = user.A0C();
            if (z) {
                if (zA0C && !z) {
                    interfaceC90164IoA08 = C1CO.A08();
                    j = 36314876201477037L;
                }
                zA1X = C18N.A1X(interfaceC90164IoA08, j);
                int i3 = zA1X ? 2132026228 : 2132026231;
                String strA0t3 = C18N.A0t(context, i3);
                if (z) {
                    i = 2132026229;
                    if (zA1X) {
                        i = 2132026226;
                    }
                } else {
                    i = 2132026230;
                    if (zA1X) {
                        i = 2132026227;
                    }
                }
                String string = context.getString(i);
                C27552CxL c27552CxL2 = new C27552CxL();
                c27552CxL2.A02 = AbstractC93744aC.A03(strA0t3, string);
                c27552CxL2.A07 = strA0t3;
                c27552CxL2.A01 = 2;
                c27552CxL2.A05 = string;
                c27552CxL2.A00 = 4;
                c27552CxL2.A04 = migColorScheme;
                builder.add((Object) c27552CxL2.A00());
                interfaceC163557keA00 = GA6.A00(fbUserSession, new C35175Glp(fbUserSession, gqk), ga6, migColorScheme, user, null);
                if (interfaceC163557keA00 == null) {
                    throw AnonymousClass001.A0O();
                }
                builder.add((Object) interfaceC163557keA00);
                z = zA1X;
            } else if (!zA0C) {
                zA1X = true;
                String strA0t32 = C18N.A0t(context, i3);
                if (z) {
                }
                String string2 = context.getString(i);
                C27552CxL c27552CxL22 = new C27552CxL();
                c27552CxL22.A02 = AbstractC93744aC.A03(strA0t32, string2);
                c27552CxL22.A07 = strA0t32;
                c27552CxL22.A01 = 2;
                c27552CxL22.A05 = string2;
                c27552CxL22.A00 = 4;
                c27552CxL22.A04 = migColorScheme;
                builder.add((Object) c27552CxL22.A00());
                interfaceC163557keA00 = GA6.A00(fbUserSession, new C35175Glp(fbUserSession, gqk), ga6, migColorScheme, user, null);
                if (interfaceC163557keA00 == null) {
                }
            }
            interfaceC90164IoA08 = C1CO.A08();
            j = 2342157885415105452L;
            zA1X = C18N.A1X(interfaceC90164IoA08, j);
            if (zA1X) {
            }
            String strA0t322 = C18N.A0t(context, i3);
            if (z) {
            }
            String string22 = context.getString(i);
            C27552CxL c27552CxL222 = new C27552CxL();
            c27552CxL222.A02 = AbstractC93744aC.A03(strA0t322, string22);
            c27552CxL222.A07 = strA0t322;
            c27552CxL222.A01 = 2;
            c27552CxL222.A05 = string22;
            c27552CxL222.A00 = 4;
            c27552CxL222.A04 = migColorScheme;
            builder.add((Object) c27552CxL222.A00());
            interfaceC163557keA00 = GA6.A00(fbUserSession, new C35175Glp(fbUserSession, gqk), ga6, migColorScheme, user, null);
            if (interfaceC163557keA00 == null) {
            }
        }
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        AbstractC22353AkE.A1G(c26uA01, migColorScheme);
        c26uA01.A2P(c1gb);
        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
        c26uA012.A0Y(1.0f);
        ImmutableList immutableListA01 = C1C4.A01(builder);
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        c2SdA05.A2a(true);
        c2SdA05.A0Y(1.0f);
        c2SdA05.A2P(new C1520479l());
        AbstractC22352AkD.A1I(c41681s6);
        C25590Bz4 c25590Bz4 = new C25590Bz4();
        c25590Bz4.A00 = fbUserSession;
        List listA0t = c25590Bz4.A01;
        if (listA0t == Collections.EMPTY_LIST) {
            listA0t = AnonymousClass001.A0t();
            c25590Bz4.A01 = listA0t;
        }
        listA0t.add(immutableListA01);
        c2SdA05.A2W(c25590Bz4);
        c26uA012.A2P(c2SdA05.A2N());
        c26uA01.A2O(c26uA012);
        boolean z2 = evidencePage.A0A;
        if (user != null) {
            C24750yX.A0C(flvA01);
            boolean z3 = !z2;
            if (z2) {
                i2 = 2132026244;
            } else {
                i2 = 2132026218;
                if (z) {
                    i2 = 2132026219;
                }
            }
            C26u c26uA013 = C26D.A01(c41681s6, null, 0);
            c26uA013.A0L();
            C1287564u c1287564u = new C1287564u(c41681s6);
            c1287564u.A07(AnonymousClass277.TOP, 1.0f);
            c1287564u.A08(AnonymousClass277.ALL, migColorScheme.Abf());
            c26uA013.A1U(c1287564u.A01());
            Gw9 gw9 = new Gw9(0, gqk, flvA01, user, fbUserSession);
            String strA0C = c41681s6.A0E.A0C(i2);
            if (strA0C == null) {
                strA0C = "";
            }
            c26uA013.A2P(new C25098BqR(null, C29V.A0B, gw9, EnumC94054aj.A02, migColorScheme, strA0C, null, null, null, z3));
            AbstractC22353AkE.A1G(c26uA013, migColorScheme);
            c26uA01.A2P(c26uA013.A00);
        }
        return c26uA01.A00;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A04, this.A02, this.A00, this.A03, this.A01};
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        ExG exG = (ExG) super.makeShallowCopy();
        C1GB c1gb = exG.A01;
        exG.A01 = c1gb != null ? c1gb.makeShallowCopy() : null;
        return exG;
    }
}

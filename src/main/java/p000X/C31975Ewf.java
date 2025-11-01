package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.reactions.model.ReactionsSet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeReactionAssetInfo;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.Ewf */
/* loaded from: classes7.dex */
public final class C31975Ewf extends C1H4 {
    public static final float[] A0A = {60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f, 60.0f};
    public int A00;
    public AbstractC89334Eq A01;
    public FbUserSession A02;
    public EnumC28011By A03;
    public ThreadKey A04;
    public InterfaceC36378HQd A05;
    public G5K A06;
    public MigColorScheme A07;
    public ImmutableList A08;
    public boolean A09;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02f8 A[LOOP:4: B:184:0x02f2->B:186:0x02f8, LOOP_END] */
    @Override // p000X.C1H4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB render(C479229a c479229a) {
        int i;
        ImmutableList.Builder builder;
        List<C57335SlZ> listAWR;
        ImmutableList immutableListA01;
        C1GB c1gbA2N;
        C4GG c4ggA0e;
        C4GG c4ggA0e2;
        C4GG c4ggA0e3;
        Uri uri;
        Object next;
        ReactionsSet reactionsSet;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C22603AoM(this, 26));
        G5K g5k = this.A06;
        FbUserSession fbUserSession = this.A02;
        int iA01 = AnonymousClass001.A01(c2jgA00.A00());
        MigColorScheme migColorScheme = this.A07;
        ImmutableList immutableList = this.A08;
        InterfaceC36378HQd interfaceC36378HQd = this.A05;
        boolean z = this.A09;
        ThreadKey threadKey = this.A04;
        EnumC28011By enumC28011By = this.A03;
        AbstractC165637oT.A11(0, fbUserSession, migColorScheme, interfaceC36378HQd);
        if (iA01 < 0) {
            throw C18N.A0k();
        }
        if (iA01 != 0) {
            i = iA01 - 1;
            if (z) {
            }
            ImmutableList immutableList2 = g5k.A05;
            String str = (String) immutableList2.get(Math.min(i, ECF.A06(immutableList2)));
            C24750yX.A0F(str);
            builder = ImmutableList.builder();
            listAWR = new ArrayListMultimap(g5k.A02.A01).AWR(str);
            if (listAWR != null) {
                for (C57335SlZ c57335SlZ : listAWR) {
                    C24750yX.A0F(c57335SlZ);
                    InterfaceC163557ke interfaceC163557keA00 = G5K.A00(fbUserSession, enumC28011By, threadKey, interfaceC36378HQd, g5k, c57335SlZ, migColorScheme, immutableList, str);
                    if (interfaceC163557keA00 != null) {
                        builder.add((Object) interfaceC163557keA00);
                    }
                }
            }
            immutableListA01 = C1C4.A01(builder);
            C41681s6 c41681s6 = c479229a.A06;
            C2H4 c2h4A00 = C1GB.A00(c41681s6);
            C29Y c29y = C29X.A02;
            C64X c64x = new C64X(A0A, migColorScheme.AlR());
            Integer num = C0RG.A00;
            C29X c29xA01 = C61692qy.A01(null, num, c64x, 2);
            long jDoubleToRawLongBits = Double.doubleToRawLongBits(16.0d);
            C29X c29xA00 = C61682qx.A00(C61682qx.A00(c29xA01, C0RG.A0G, 0, jDoubleToRawLongBits), C0RG.A0H, 0, jDoubleToRawLongBits);
            long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(1.0d);
            Integer num2 = C0RG.A01;
            C29X c29xA002 = C61672qw.A00(c29xA00, num2, 1.0f, 1);
            Integer num3 = C0RG.A0C;
            C29X c29xA003 = C61682qx.A00(C61672qw.A00(c29xA002, num3, 1.0f, 1), num, 1, jDoubleToRawLongBits2);
            C41681s6 c41681s62 = c2h4A00.A00;
            C2H4 c2h4A002 = C1GB.A00(c41681s62);
            C29X c29xA004 = C61682qx.A00(null, C0RG.A0I, 0, jDoubleToRawLongBits);
            C41681s6 c41681s63 = c2h4A002.A00;
            C2H4 c2h4A003 = C1GB.A00(c41681s63);
            c2h4A003.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(AbstractC22361AkM.A0M(null, new C61672qw(num2, 1.0f, 1), num3, 1.0f, 1), num, 1, jDoubleToRawLongBits2), null, EnumC49722Gy.A04, C29V.A09, null, C29T.A0C, migColorScheme, null, c2h4A003.A00.A0E.A0C(2132025849), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false));
            AbstractC165627oS.A1H(new C9NO(new C49332Fj(new C29707Dx0(8, c2h4A003, this)), null, C9YR.A04, migColorScheme, "", true), c41681s63, c2h4A003, c2h4A002, c29xA004);
            if (immutableListA01.isEmpty()) {
            }
            c2h4A002.A00(c1gbA2N);
            C31882Euz c31882EuzA06 = C32057EyH.A06(c41681s63);
            c31882EuzA06.A2P(fbUserSession);
            c31882EuzA06.A2Q(migColorScheme);
            ImmutableList.Builder builder2 = ImmutableList.builder();
            if (!z) {
            }
            c4ggA0e = C18N.A0e(g5k.A05);
            while (c4ggA0e.hasNext()) {
            }
            c31882EuzA06.A2R(C1C4.A01(builder2));
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            if (!z) {
            }
            c4ggA0e2 = C18N.A0e(g5k.A05);
            while (c4ggA0e2.hasNext()) {
            }
            c31882EuzA06.A01.A08 = arrayListA0t;
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            if (!z) {
            }
            c4ggA0e3 = C18N.A0e(g5k.A05);
            while (c4ggA0e3.hasNext()) {
            }
            c31882EuzA06.A01.A07 = arrayListA0t2;
            Context context = c41681s63.A0C;
            c31882EuzA06.A01.A00 = (int) context.getResources().getDimension(C01882._name_removed__res_0x7f19002c);
            c31882EuzA06.A01.A01 = (int) context.getResources().getDimension(C01882._name_removed__res_0x7f19002c);
            int iA012 = AnonymousClass001.A01(c2jgA00.A00());
            C32057EyH c32057EyH = c31882EuzA06.A01;
            c32057EyH.A02 = iA012;
            c32057EyH.A05 = FKY.A02;
            c32057EyH.A04 = new C21249AEe(c2jgA00, this, 0);
            AbstractC165627oS.A1I(c31882EuzA06.A2N(), c41681s62, c2h4A002, c2h4A00, c29xA003);
            return C2H5.A03(c41681s6, c2h4A00);
        }
        if (!z) {
            builder = ImmutableList.builder();
            Iterator it = g5k.A02.A01.AS3().iterator();
            while (it.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(it);
                C24750yX.A0F(entryA13);
                String strA0j = AnonymousClass001.A0j(entryA13);
                C57335SlZ c57335SlZ2 = (C57335SlZ) entryA13.getValue();
                C24750yX.A0F(strA0j);
                C24750yX.A0F(c57335SlZ2);
                InterfaceC163557ke interfaceC163557keA002 = G5K.A00(fbUserSession, enumC28011By, threadKey, interfaceC36378HQd, g5k, c57335SlZ2, migColorScheme, immutableList, strA0j);
                if (interfaceC163557keA002 != null) {
                    builder.add((Object) interfaceC163557keA002);
                }
            }
            immutableListA01 = C1C4.A01(builder);
            C41681s6 c41681s64 = c479229a.A06;
            C2H4 c2h4A004 = C1GB.A00(c41681s64);
            C29Y c29y2 = C29X.A02;
            C64X c64x2 = new C64X(A0A, migColorScheme.AlR());
            Integer num4 = C0RG.A00;
            C29X c29xA012 = C61692qy.A01(null, num4, c64x2, 2);
            long jDoubleToRawLongBits3 = Double.doubleToRawLongBits(16.0d);
            C29X c29xA005 = C61682qx.A00(C61682qx.A00(c29xA012, C0RG.A0G, 0, jDoubleToRawLongBits3), C0RG.A0H, 0, jDoubleToRawLongBits3);
            long jDoubleToRawLongBits22 = Double.doubleToRawLongBits(1.0d);
            Integer num22 = C0RG.A01;
            C29X c29xA0022 = C61672qw.A00(c29xA005, num22, 1.0f, 1);
            Integer num32 = C0RG.A0C;
            C29X c29xA0032 = C61682qx.A00(C61672qw.A00(c29xA0022, num32, 1.0f, 1), num4, 1, jDoubleToRawLongBits22);
            C41681s6 c41681s622 = c2h4A004.A00;
            C2H4 c2h4A0022 = C1GB.A00(c41681s622);
            C29X c29xA0042 = C61682qx.A00(null, C0RG.A0I, 0, jDoubleToRawLongBits3);
            C41681s6 c41681s632 = c2h4A0022.A00;
            C2H4 c2h4A0032 = C1GB.A00(c41681s632);
            c2h4A0032.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(AbstractC22361AkM.A0M(null, new C61672qw(num22, 1.0f, 1), num32, 1.0f, 1), num4, 1, jDoubleToRawLongBits22), null, EnumC49722Gy.A04, C29V.A09, null, C29T.A0C, migColorScheme, null, c2h4A0032.A00.A0E.A0C(2132025849), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false));
            AbstractC165627oS.A1H(new C9NO(new C49332Fj(new C29707Dx0(8, c2h4A0032, this)), null, C9YR.A04, migColorScheme, "", true), c41681s632, c2h4A0032, c2h4A0022, c29xA0042);
            if (immutableListA01.isEmpty()) {
                C29X c29xA006 = C61672qw.A00(null, num22, 1.0f, 1);
                C2H4 c2h4A005 = C1GB.A00(c41681s632);
                C1071951t c1071951tA05 = C1071851s.A05(c2h4A005.A00, 0);
                c1071951tA05.A0p(50.0f);
                c1071951tA05.A0a(50.0f);
                c1071951tA05.A0D();
                c2h4A005.A00(c1071951tA05.A01);
                c1gbA2N = C2H5.A0Z(c41681s632, c2h4A005, c29xA006);
            } else {
                C31881Euy c31881EuyA05 = C32014Exa.A05(c41681s632);
                c31881EuyA05.A2R(fbUserSession);
                c31881EuyA05.A2S(immutableListA01);
                c31881EuyA05.A01.A02 = this.A01;
                c31881EuyA05.A0W(1.0f);
                c1gbA2N = c31881EuyA05.A2N();
                C24750yX.A0C(c1gbA2N);
            }
            c2h4A0022.A00(c1gbA2N);
            C31882Euz c31882EuzA062 = C32057EyH.A06(c41681s632);
            c31882EuzA062.A2P(fbUserSession);
            c31882EuzA062.A2Q(migColorScheme);
            ImmutableList.Builder builder22 = ImmutableList.builder();
            if (!z) {
                builder22.add((Object) c41681s632.A0P(2132025848));
            }
            c4ggA0e = C18N.A0e(g5k.A05);
            while (c4ggA0e.hasNext()) {
                String strA0h = AnonymousClass001.A0h(c4ggA0e);
                C58397TCz c58397TCz = g5k.A02;
                C24750yX.A0F(strA0h);
                C24750yX.A0G(strA0h, 0);
                C177528Vl c177528Vl = c58397TCz.A00;
                int iAgo = c177528Vl != null ? c177528Vl.Ago(strA0h) : 0;
                int size = c58397TCz.A01.AWR(strA0h).size();
                C177528Vl c177528Vl2 = c58397TCz.A00;
                if (c177528Vl2 == null || (reactionsSet = c177528Vl2.BOB(null)) == null) {
                    C18170lm c18170lm = C18170lm.A00;
                    reactionsSet = new ReactionsSet(c18170lm, c18170lm);
                }
                if (!reactionsSet.A01(strA0h) || !c58397TCz.A03 || iAgo - 1 != 0 || size != 0) {
                    if (iAgo > size) {
                        size = iAgo;
                    }
                    builder22.add((Object) new SpannableStringBuilder(C0RB.A00(g5k.A04, Integer.valueOf(size), Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), true, true, false)));
                }
            }
            c31882EuzA062.A2R(C1C4.A01(builder22));
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            if (!z) {
                arrayListA0t3.add(null);
            }
            c4ggA0e2 = C18N.A0e(g5k.A05);
            while (c4ggA0e2.hasNext()) {
                String strA0h2 = AnonymousClass001.A0h(c4ggA0e2);
                if (immutableList != null) {
                    C24750yX.A0F(strA0h2);
                    C24750yX.A0G(strA0h2, 1);
                    Iterator<E> it2 = immutableList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                        if (strA0h2.equals(((ThreadThemeReactionAssetInfo) next).A04)) {
                            break;
                        }
                    }
                    ThreadThemeReactionAssetInfo threadThemeReactionAssetInfo = (ThreadThemeReactionAssetInfo) next;
                    uri = threadThemeReactionAssetInfo != null ? threadThemeReactionAssetInfo.A01 : null;
                }
                arrayListA0t3.add(uri);
            }
            c31882EuzA062.A01.A08 = arrayListA0t3;
            ArrayList arrayListA0t22 = AnonymousClass001.A0t();
            if (!z) {
                arrayListA0t22.add(null);
            }
            c4ggA0e3 = C18N.A0e(g5k.A05);
            while (c4ggA0e3.hasNext()) {
                String strA0h3 = AnonymousClass001.A0h(c4ggA0e3);
                C184108lM c184108lM = g5k.A03;
                C24750yX.A0F(strA0h3);
                arrayListA0t22.add(c184108lM.A00(fbUserSession, strA0h3));
            }
            c31882EuzA062.A01.A07 = arrayListA0t22;
            Context context2 = c41681s632.A0C;
            c31882EuzA062.A01.A00 = (int) context2.getResources().getDimension(C01882._name_removed__res_0x7f19002c);
            c31882EuzA062.A01.A01 = (int) context2.getResources().getDimension(C01882._name_removed__res_0x7f19002c);
            int iA0122 = AnonymousClass001.A01(c2jgA00.A00());
            C32057EyH c32057EyH2 = c31882EuzA062.A01;
            c32057EyH2.A02 = iA0122;
            c32057EyH2.A05 = FKY.A02;
            c32057EyH2.A04 = new C21249AEe(c2jgA00, this, 0);
            AbstractC165627oS.A1I(c31882EuzA062.A2N(), c41681s622, c2h4A0022, c2h4A004, c29xA0032);
            return C2H5.A03(c41681s64, c2h4A004);
        }
        i = iA01;
        ImmutableList immutableList22 = g5k.A05;
        String str2 = (String) immutableList22.get(Math.min(i, ECF.A06(immutableList22)));
        C24750yX.A0F(str2);
        builder = ImmutableList.builder();
        listAWR = new ArrayListMultimap(g5k.A02.A01).AWR(str2);
        if (listAWR != null) {
        }
        immutableListA01 = C1C4.A01(builder);
        C41681s6 c41681s642 = c479229a.A06;
        C2H4 c2h4A0042 = C1GB.A00(c41681s642);
        C29Y c29y22 = C29X.A02;
        C64X c64x22 = new C64X(A0A, migColorScheme.AlR());
        Integer num42 = C0RG.A00;
        C29X c29xA0122 = C61692qy.A01(null, num42, c64x22, 2);
        long jDoubleToRawLongBits32 = Double.doubleToRawLongBits(16.0d);
        C29X c29xA0052 = C61682qx.A00(C61682qx.A00(c29xA0122, C0RG.A0G, 0, jDoubleToRawLongBits32), C0RG.A0H, 0, jDoubleToRawLongBits32);
        long jDoubleToRawLongBits222 = Double.doubleToRawLongBits(1.0d);
        Integer num222 = C0RG.A01;
        C29X c29xA00222 = C61672qw.A00(c29xA0052, num222, 1.0f, 1);
        Integer num322 = C0RG.A0C;
        C29X c29xA00322 = C61682qx.A00(C61672qw.A00(c29xA00222, num322, 1.0f, 1), num42, 1, jDoubleToRawLongBits222);
        C41681s6 c41681s6222 = c2h4A0042.A00;
        C2H4 c2h4A00222 = C1GB.A00(c41681s6222);
        C29X c29xA00422 = C61682qx.A00(null, C0RG.A0I, 0, jDoubleToRawLongBits32);
        C41681s6 c41681s6322 = c2h4A00222.A00;
        C2H4 c2h4A00322 = C1GB.A00(c41681s6322);
        c2h4A00322.A00(new C2H1(Layout.Alignment.ALIGN_NORMAL, TextUtils.TruncateAt.END, AbstractC43861wL.A03, null, C61682qx.A00(AbstractC22361AkM.A0M(null, new C61672qw(num222, 1.0f, 1), num322, 1.0f, 1), num42, 1, jDoubleToRawLongBits222), null, EnumC49722Gy.A04, C29V.A09, null, C29T.A0C, migColorScheme, null, c2h4A00322.A00.A0E.A0C(2132025849), null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, false, false, true, false, false, false, false));
        AbstractC165627oS.A1H(new C9NO(new C49332Fj(new C29707Dx0(8, c2h4A00322, this)), null, C9YR.A04, migColorScheme, "", true), c41681s6322, c2h4A00322, c2h4A00222, c29xA00422);
        if (immutableListA01.isEmpty()) {
        }
        c2h4A00222.A00(c1gbA2N);
        C31882Euz c31882EuzA0622 = C32057EyH.A06(c41681s6322);
        c31882EuzA0622.A2P(fbUserSession);
        c31882EuzA0622.A2Q(migColorScheme);
        ImmutableList.Builder builder222 = ImmutableList.builder();
        if (!z) {
        }
        c4ggA0e = C18N.A0e(g5k.A05);
        while (c4ggA0e.hasNext()) {
        }
        c31882EuzA0622.A2R(C1C4.A01(builder222));
        ArrayList arrayListA0t32 = AnonymousClass001.A0t();
        if (!z) {
        }
        c4ggA0e2 = C18N.A0e(g5k.A05);
        while (c4ggA0e2.hasNext()) {
        }
        c31882EuzA0622.A01.A08 = arrayListA0t32;
        ArrayList arrayListA0t222 = AnonymousClass001.A0t();
        if (!z) {
        }
        c4ggA0e3 = C18N.A0e(g5k.A05);
        while (c4ggA0e3.hasNext()) {
        }
        c31882EuzA0622.A01.A07 = arrayListA0t222;
        Context context22 = c41681s6322.A0C;
        c31882EuzA0622.A01.A00 = (int) context22.getResources().getDimension(C01882._name_removed__res_0x7f19002c);
        c31882EuzA0622.A01.A01 = (int) context22.getResources().getDimension(C01882._name_removed__res_0x7f19002c);
        int iA01222 = AnonymousClass001.A01(c2jgA00.A00());
        C32057EyH c32057EyH22 = c31882EuzA0622.A01;
        c32057EyH22.A02 = iA01222;
        c32057EyH22.A05 = FKY.A02;
        c32057EyH22.A04 = new C21249AEe(c2jgA00, this, 0);
        AbstractC165627oS.A1I(c31882EuzA0622.A2N(), c41681s6222, c2h4A00222, c2h4A0042, c29xA00322);
        return C2H5.A03(c41681s642, c2h4A0042);
    }
}

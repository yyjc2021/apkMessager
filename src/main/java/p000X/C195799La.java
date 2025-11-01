package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.memories.messagecontext.MemoryMessageContext;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9La, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195799La extends C1H4 {
    public long A00;
    public FbUserSession A01;
    public C89744Gn A02;
    public MemoryViewModel A03;
    public C23144Axv A04;
    public MigColorScheme A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C29680DwZ(this, 45));
        MemoryViewModel memoryViewModel = this.A03;
        C200399eH c200399eH = EnumC198219Yb.A02.imageConfig;
        float f = ((memoryViewModel.A0N ? c200399eH.A01 : c200399eH.A02) / memoryViewModel.A00) / 6.0f;
        C41681s6 c41681s6 = c479229a.A06;
        C168397uA c168397uA = new C168397uA(c41681s6, new C168387u9());
        FbUserSession fbUserSession = this.A01;
        c168397uA.A2P(fbUserSession);
        long j = this.A00;
        List list = memoryViewModel.A0K;
        List listA0p = AbstractC12100Xa.A0p(list, AbstractC165627oS.A08(c2jgA00));
        C24750yX.A0G(listA0p, 2);
        AMI ami = new AMI();
        ami.A00 = j;
        ami.A02 = listA0p;
        ami.A01 = new C205789pW();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c168397uA.A2S(ami);
        c168397uA.A2R(new C21406ALm());
        boolean z = true;
        C168387u9 c168387u9 = c168397uA.A01;
        c168387u9.A0m = true;
        Context contextA00 = C41681s6.A00(c41681s6);
        MigColorScheme migColorScheme = this.A05;
        C24750yX.A0G(migColorScheme, 2);
        if ((list instanceof Collection) && list.isEmpty()) {
            z = false;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = ((MemoryMessageContext) it.next()).A03;
                if (str != null && str.length() > 0) {
                    break;
                }
            }
            z = false;
        }
        C24750yX.A0G(fbUserSession, 0);
        C167377sO c167377sO = new C167377sO(contextA00);
        C96T c96t = new C96T(contextA00);
        C21449ANd c21449ANd = new C21449ANd();
        c21449ANd.A00 = EnumC149266xR.A0t;
        c21449ANd.A01 = new C206549qu(new C21390AKq());
        C165947oy c165947oy = C165947oy.A01;
        c21449ANd.A02 = c165947oy;
        c21449ANd.A03 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ImmutableList immutableListM412of = ImmutableList.m412of((Object) new C7s9(new C1509370m(C01882._name_removed__res_0x7f190119), new C2ZJ(EnumC45451zD.A06.A00()), new C2ZJ((z ? EnumC45451zD.A05 : EnumC45451zD.A06).A00()), new C1509370m(C01882._name_removed__res_0x7f190091), null, c165947oy, c165947oy, c165947oy, c165947oy, false, false), (Object) C1508970i.A02);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C7sP.A00(new AMM(), c96t, c167377sO, builderA0x);
        if (z) {
            builderA0x.add((Object) c21449ANd);
        }
        ALR alr = new ALR();
        alr.A00 = migColorScheme;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C165807ok c165807ok = (C165807ok) AbstractC272018e.A05(68580);
        ALO alo = new ALO();
        ALK alk = ALK.A00;
        ALT alt = ALT.A00;
        C147256tw c147256tw = C147256tw.A00;
        C148056vG c148056vG = C148056vG.A00;
        builderA0x.add((Object) new C169677wM(null, null, null, c147256tw, c148056vG, c148056vG, c148056vG, c165947oy, null, AnonymousClass730.A00, alk, alo, alr, alt, c165807ok, new C169687wN(), null, false, false));
        builderA0x.addAll(immutableListM412of);
        C168337u4 c168337u4 = C168337u4.A03;
        C168367u7 c168367u7A00 = C168367u7.A00(C5W3.A0U, new AnonymousClass706(), new C169287vh(null, new C169277vg(), c96t, null, AnonymousClass277.VERTICAL, true, false, false, false, false, false, false, false, false, false, false));
        C1508770g c1508770g = new C1508770g();
        c1508770g.A00(AnonymousClass709.A0e, builderA0x.build());
        C24750yX.A0F(immutableListM412of);
        c168387u9.A0T = C168377u8.A00(c168367u7A00, c1508770g, immutableListM412of);
        C89744Gn c89744Gn = this.A02;
        if (c89744Gn != null) {
            c168387u9.A0E = c89744Gn;
        }
        c168387u9.A0Z = this.A03.A0L ? C24750yX.A07(new C23194Aym(c2jgA00, this)) : null;
        C29Y c29y = C29X.A02;
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(null, num, 100.0f, 0);
        Integer num2 = C0RG.A01;
        C29X c29xA002 = C61672qw.A00(c29xA00, num2, 100.0f, 0);
        EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
        C28u c28u = C28u.FLEX_END;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA003 = C61672qw.A00(C61672qw.A00(C61672qw.A00(null, num, 100.0f, 0), num2, 50.0f, 0), C0RG.A09, f, 0);
        C41681s6 c41681s62 = c2h4A0V.A00;
        AbstractC165627oS.A1I(c168397uA.A2N(), c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, c29xA003);
        return C2H5.A0L(c41681s6, c2h4A0V, c29xA002, c28u, enumC49622Gn);
    }
}

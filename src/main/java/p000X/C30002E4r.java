package p000X;

import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.interfaces.PaginableList;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.publicchats.prompt.model.PromptArgs;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.E4r */
/* loaded from: classes6.dex */
public final class C30002E4r extends C0RQ implements Function3 {

    /* renamed from: $t */
    public final int f1589$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C30002E4r(int i, Object obj, Object obj2, Object obj3) {
        super(3);
        this.f1589$t = i;
        this.A02 = obj;
        this.A01 = obj2;
        this.A00 = obj3;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        BTJ btj;
        C22775ArS c22775ArS;
        C22614AoY c22614AoY;
        C22614AoY c22614AoYA01;
        C21D c21d;
        C08Q c08q;
        C2JG c2jg;
        Object obj4;
        Integer numValueOf;
        int i;
        switch (this.f1589$t) {
            case 0:
                C24750yX.A0G(null, 0);
                throw C0RU.createAndThrow();
            case 1:
                C27429Cuw c27429Cuw = (C27429Cuw) obj;
                ImageView imageView = (ImageView) obj2;
                ((Number) obj3).longValue();
                C18O.A1K(c27429Cuw, 0, imageView);
                int[] iArr = new int[5];
                C0CN c0cn = (C0CN) this.A00;
                int i2 = c0cn.element;
                C25276Btd c25276Btd = (C25276Btd) this.A02;
                int i3 = i2 + c25276Btd.A01;
                int i4 = 4;
                while (i2 < i3) {
                    int[] iArr2 = c25276Btd.A04;
                    iArr[i4] = iArr2[i2 % iArr2.length];
                    i4--;
                    i2++;
                }
                c0cn.element = i2 + 1;
                GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, iArr);
                gradientDrawable.setShape(0);
                gradientDrawable.setCornerRadius(AbstractC22360AkL.A05((C479229a) this.A01, c25276Btd.A00));
                imageView.setImageDrawable(gradientDrawable);
                return c27429Cuw.A00(C29693Dwm.A02(imageView, 5));
            case 2:
                C122265pH c122265pH = (C122265pH) obj;
                int iA01 = AnonymousClass001.A01(obj2);
                View view = (View) obj3;
                AbstractC93754aD.A1K(c122265pH, view);
                C24821Bly c24821Bly = (C24821Bly) this.A02;
                C479229a c479229a = (C479229a) this.A01;
                int size = c24821Bly.A08.size();
                C120855mo c120855mo = (C120855mo) this.A00;
                int iIntValue = c122265pH.A02.intValue();
                if (iIntValue == 0) {
                    InterfaceC30144EAe interfaceC30144EAe = c24821Bly.A02;
                    MigColorScheme migColorScheme = c24821Bly.A07;
                    interfaceC30144EAe.CQ1(view, c122265pH, migColorScheme);
                    AbstractC26408Ccz.A00(view, migColorScheme, C1CQ.ARE_FRIENDS);
                    AnonymousClass001.A09().postDelayed(new RunnableC28854Dhr(c479229a, c120855mo, iA01, size), 500L);
                } else if (iIntValue == 1) {
                    c24821Bly.A02.CEx(c122265pH);
                }
                return C0Es.A00;
            case 3:
                c22614AoY = (C22614AoY) obj;
                int iA012 = AnonymousClass001.A01(obj2);
                View view2 = (View) obj3;
                AbstractC93754aD.A1K(c22614AoY, view2);
                C24821Bly c24821Bly2 = (C24821Bly) this.A02;
                C479229a c479229a2 = (C479229a) this.A01;
                FbUserSession fbUserSession = c24821Bly2.A01;
                ImmutableList immutableList = c24821Bly2.A08;
                int size2 = iA012 + immutableList.size();
                int size3 = c24821Bly2.A09.size() + immutableList.size();
                C120855mo c120855mo2 = (C120855mo) this.A00;
                D98 d98 = D98.A00;
                AbstractC165607oQ.A1O(c479229a2.A06);
                c22614AoYA01 = d98.A01(c22614AoY, new DNI(view2, fbUserSession, c479229a2, c120855mo2, c24821Bly2, size2, size3));
                if (!C24750yX.areEqual(c22614AoYA01, c22614AoY)) {
                    c21d = c24821Bly2.A05;
                    c21d.A06(c22614AoY, c22614AoYA01);
                }
                return C0Es.A00;
            case 4:
                c22614AoY = (C22614AoY) obj;
                int iA013 = AnonymousClass001.A01(obj2);
                View view3 = (View) obj3;
                AbstractC93754aD.A1K(c22614AoY, view3);
                C24834BmB c24834BmB = (C24834BmB) this.A02;
                C479229a c479229a3 = (C479229a) this.A01;
                FbUserSession fbUserSession2 = c24834BmB.A01;
                int size4 = c24834BmB.A09.size();
                C120855mo c120855mo3 = (C120855mo) this.A00;
                int i5 = c24834BmB.A00;
                String str = i5 != 7 ? i5 != 15 ? "PYMK_MESSENGER_INBOX" : "PYMK_MESSENGER_INBOX_ALL_COUNT" : "PYMK_MESSENGER_HIGHLIGHTS_TAB";
                D98 d982 = D98.A00;
                AbstractC165607oQ.A1O(c479229a3.A06);
                c22614AoYA01 = d982.A01(c22614AoY, new DNK(view3, fbUserSession2, c479229a3, c120855mo3, c22614AoY, c24834BmB, str, iA013, size4));
                if (!C24750yX.areEqual(c22614AoYA01, c22614AoY)) {
                    c21d = c24834BmB.A04;
                    c21d.A06(c22614AoY, c22614AoYA01);
                }
                return C0Es.A00;
            case 5:
                Map map = (Map) obj;
                BTJ btj2 = (BTJ) obj3;
                if (btj2 != null) {
                    PaginableList paginableListWithMetadata = (PaginableList) btj2.A01;
                    if (map != null && !map.isEmpty()) {
                        ImmutableList immutableList2 = paginableListWithMetadata.list;
                        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList2);
                        Iterator<E> it = immutableList2.iterator();
                        while (it.hasNext()) {
                            BQR bqr = (BQR) it.next();
                            String str2 = bqr.A04;
                            if (map.containsKey(str2) && (c22775ArS = (C22775ArS) map.get(str2)) != null) {
                                String str3 = bqr.A04;
                                String str4 = bqr.A03;
                                String str5 = bqr.A06;
                                String str6 = bqr.A05;
                                long j = bqr.A00;
                                boolean z = bqr.A07;
                                BSk bSk = bqr.A01;
                                C24750yX.A0G(str3, 0);
                                C18Q.A0W(str4, str5, str6);
                                C24750yX.A0G(bSk, 7);
                                bqr = new BQR();
                                bqr.A04 = str3;
                                bqr.A03 = str4;
                                bqr.A06 = str5;
                                bqr.A05 = str6;
                                bqr.A00 = j;
                                bqr.A07 = z;
                                bqr.A02 = c22775ArS;
                                bqr.A01 = bSk;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                            arrayListA1R.add(bqr);
                        }
                        paginableListWithMetadata = PaginableList.withMetadata(ImmutableList.copyOf((Collection) arrayListA1R), paginableListWithMetadata);
                    }
                    boolean z2 = btj2.A02;
                    Integer num = (Integer) btj2.A00;
                    AbstractC93754aD.A1K(paginableListWithMetadata, num);
                    btj = new BTJ(paginableListWithMetadata, num, z2);
                } else {
                    btj = new BTJ(null, 7);
                }
                PromptArgs promptArgs = (PromptArgs) this.A01;
                return new BTJ(btj, new BSl(AbstractC22359AkK.A1Y(obj2) ? 0L : promptArgs.A00, promptArgs.A02, 3, promptArgs.A03), promptArgs.A05);
            case 6:
            case 7:
                AbstractC22352AkD.A1P(obj3);
                C24750yX.A0I(obj, obj2);
                return C0Es.A00;
            case 8:
                int iA014 = AnonymousClass001.A01(obj3);
                C24750yX.A0I(obj, obj2);
                c08q = ((IRN) this.A02).A0E;
                if (c08q != null) {
                    c2jg = (C2JG) this.A01;
                    c2jg.A05(new C43992Kon(obj, 33));
                    obj4 = this.A00;
                    numValueOf = Integer.valueOf(iA014);
                    i = 40;
                    c08q.invoke(obj4, obj2, numValueOf, new C43750KkY(c2jg, i));
                }
                return C0Es.A00;
            default:
                int iA015 = AnonymousClass001.A01(obj3);
                C24750yX.A0I(obj, obj2);
                c08q = ((IRN) this.A02).A0E;
                if (c08q != null) {
                    c2jg = (C2JG) this.A01;
                    c2jg.A05(new C43992Kon(obj, 34));
                    obj4 = this.A00;
                    numValueOf = Integer.valueOf(iA015);
                    i = 42;
                    c08q.invoke(obj4, obj2, numValueOf, new C43750KkY(c2jg, i));
                }
                return C0Es.A00;
        }
    }
}

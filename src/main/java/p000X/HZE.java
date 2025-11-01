package p000X;

import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.ViewModelStoreOwner;
import com.meta.wearable.comms.calling.hera.engine.base.Any;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes8.dex */
public final class HZE extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f2155$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public HZE(int i, Object obj, Object obj2) {
        super(0);
        this.f2155$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() throws IllegalStateException {
        Integer numValueOf;
        float f;
        Object obj;
        InterfaceC44399Kw2 interfaceC44399Kw2;
        HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory;
        switch (this.f2155$t) {
            case 3:
                C066307b c066307bA1J = AbstractC16250gj.A1J(((IM8) this.A01).A00);
                C2JG c2jg = (C2JG) this.A00;
                ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA1J);
                Iterator it = c066307bA1J.iterator();
                while (it.hasNext()) {
                    float f2 = 0.0f;
                    if (AbstractC22352AkD.A03(it) == AbstractC165627oS.A08(c2jg)) {
                        f2 = 1.0f;
                    }
                    arrayListA1R.add(new C45441zC(Float.valueOf(f2)));
                }
                return arrayListA1R;
            case 4:
                C23146Axx c23146Axx = ((IOO) this.A01).A00;
                C23146Axx.A00(c23146Axx);
                c23146Axx.A09.D60(EnumC25908CJg.A03);
                C41803Jns.A00(null, EnumC77263iL.A01, null, (C41803Jns) this.A00, "skip", null, 0, 76, 7);
                return C0Es.A00;
            case 5:
                ((C38477IMw) this.A01).A00.A0A(((C40959JZo) this.A00).A04);
                return C0Es.A00;
            case 6:
                ((C2JG) this.A01).A05(C43982KoZ.A00(this.A00, 49));
                return C0Es.A00;
            case 7:
                C36894Hf4 c36894Hf4 = (C36894Hf4) this.A00;
                c36894Hf4.A03();
                String strA0r = AbstractC93744aC.A0r(c36894Hf4.A01());
                IQL iql = (IQL) this.A01;
                Object objInvoke = null;
                Function3 function3 = iql.A06;
                if (function3 != null) {
                    int length = strA0r.length();
                    function3.invoke(length > 0 ? new C42878KPa(strA0r) : iql.A01.A04, null, Boolean.valueOf(length == 0));
                    return C0Es.A00;
                }
                return objInvoke;
            case 8:
                return null;
            case 9:
                C38478IMx c38478IMx = (C38478IMx) this.A01;
                AnonymousClass473 anonymousClass473 = c38478IMx.A00;
                C479229a c479229a = (C479229a) this.A00;
                return AbstractC33121bL.A06(anonymousClass473, new KL7(c479229a, c38478IMx), AbstractC42038JuL.A0B(c479229a, EnumC40033Iyx.A2Q, c38478IMx.A01.A04));
            case 10:
                C38478IMx c38478IMx2 = (C38478IMx) this.A01;
                C479229a c479229a2 = (C479229a) this.A00;
                EnumC40028Iys enumC40028Iys = c38478IMx2.A02;
                if (enumC40028Iys != null) {
                    C24750yX.A0G(c479229a2, 0);
                    float f3 = AbstractC41986JtH.A01(c479229a2, enumC40028Iys).A00;
                    Resources resourcesA09 = AbstractC165607oQ.A09(c479229a2.A06);
                    float f4 = f3 * resourcesA09.getDisplayMetrics().scaledDensity;
                    C4J2 c4j2 = AbstractC41986JtH.A01(c479229a2, enumC40028Iys).A02;
                    if (c4j2 instanceof C49932Hw) {
                        f = ((C49932Hw) c4j2).A00 * resourcesA09.getDisplayMetrics().scaledDensity;
                    } else {
                        if (!(c4j2 instanceof C36996Hgl)) {
                            throw C18N.A16();
                        }
                        f = ((C36996Hgl) c4j2).A00 * f4;
                    }
                    numValueOf = Integer.valueOf((int) f);
                } else {
                    numValueOf = null;
                }
                Context contextA00 = C41681s6.A00(c479229a2.A06);
                int iA03 = AbstractC42038JuL.A03(c479229a2, EnumC40033Iyx.A2Q, null);
                EnumC40033Iyx enumC40033Iyx = EnumC40033Iyx.A2w;
                int iA032 = AbstractC42038JuL.A03(c479229a2, enumC40033Iyx, null);
                int iA033 = AbstractC42038JuL.A03(c479229a2, enumC40033Iyx, null);
                int iIntValue = numValueOf != null ? numValueOf.intValue() / 2 : 0;
                return new C54212bL(contextA00, new C127105yr(numValueOf != null ? numValueOf.intValue() : -1, true, true, true), new C127095yq(C05A.A0E(), iIntValue, iIntValue, 4, 76), iA03, iA032, iA033, -1, 1, -1, true, true, true, true, false, true, false);
            case 11:
                C42889KPo c42889KPo = (C42889KPo) this.A01;
                obj = c42889KPo.A0B;
                Object obj2 = this.A00;
                synchronized (obj) {
                    C39705ItX.A00.mo3i("LinkedAppManagerImpl", "Disposing of a ACDC device monitor, since either `dispose()` was called, or it was garbage collected since there is no-longer a strong reference to the monitor");
                    c42889KPo.A0C.remove(obj2);
                    return C0Es.A00;
                }
            case 12:
                C42888KPn c42888KPn = (C42888KPn) this.A01;
                Object obj3 = c42888KPn.A02;
                Object obj4 = this.A00;
                synchronized (obj3) {
                    C03R c03r = (C03R) c42888KPn.A04.remove(obj4);
                    if (c03r != null && (interfaceC44399Kw2 = (InterfaceC44399Kw2) c03r.first) != null) {
                        interfaceC44399Kw2.AP5();
                    }
                    InterfaceC44399Kw2 interfaceC44399Kw22 = (InterfaceC44399Kw2) c42888KPn.A03.remove(obj4);
                    if (interfaceC44399Kw22 != null) {
                        interfaceC44399Kw22.AP5();
                    }
                }
                return C0Es.A00;
            case 13:
            case 14:
                if (((C42890KPp) this.A00).A04.AP5()) {
                    ((Function1) this.A01).invoke(EnumC39757IuQ.A03);
                }
                return C0Es.A00;
            case 15:
                C42895KPv c42895KPv = (C42895KPv) this.A01;
                obj = c42895KPv.A0R;
                InterfaceC880948m interfaceC880948m = (InterfaceC880948m) this.A00;
                synchronized (obj) {
                    C39705ItX.A00.mo3i(c42895KPv.A06, "Disposing of a device state monitor, since either `dispose()` was called, or it was garbage collected since there is no-longer a strong reference to the monitor");
                    interfaceC880948m.ADv(null);
                    c42895KPv.A0U.remove(interfaceC880948m);
                    return C0Es.A00;
                }
            case 16:
                Object obj5 = C41905JrR.A05;
                C41905JrR c41905JrR = (C41905JrR) this.A01;
                Object obj6 = this.A00;
                synchronized (obj5) {
                    C39705ItX.A00.mo0d("ManifestRecordStore", "Unsubscribing from manifest record store");
                    c41905JrR.A01.remove(obj6);
                }
                return C0Es.A00;
            case 17:
                C42894KPu c42894KPu = (C42894KPu) this.A01;
                obj = c42894KPu.A0I;
                InterfaceC880948m interfaceC880948m2 = (InterfaceC880948m) this.A00;
                synchronized (obj) {
                    C39705ItX.A00.mo3i(c42894KPu.A03, "Disposing of a device state monitor, since either `dispose()` was called, or it was garbage collected since there is no-longer a strong reference to the monitor");
                    interfaceC880948m2.ADv(null);
                    c42894KPu.A0K.remove(interfaceC880948m2);
                    return C0Es.A00;
                }
            case 18:
                return AbstractC10760Rg.A0F(((C0CN) this.A00).element, "Only found ", " digits in a row, but need to parse ", C43265Kbu.A00((C43265Kbu) this.A01));
            case 19:
                ((C29951Lo) this.A01).A00 = C0RG.A0C;
                AbstractC22352AkD.A1R(this.A00);
                return C0Es.A00;
            case 20:
                ((C51179Olz) this.A01).A00().dispatchBlocking((Any) this.A00);
                return C0Es.A00;
            default:
                Function0 function0 = (Function0) this.A00;
                if (function0 == null || (objInvoke = function0.invoke()) == null) {
                    ViewModelStoreOwner viewModelStoreOwnerA0E = AbstractC22356AkH.A0E(this.A01);
                    return (!(viewModelStoreOwnerA0E instanceof HasDefaultViewModelProviderFactory) || (hasDefaultViewModelProviderFactory = (HasDefaultViewModelProviderFactory) viewModelStoreOwnerA0E) == null) ? C33771ck.A00 : hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras();
                }
                return objInvoke;
        }
    }
}

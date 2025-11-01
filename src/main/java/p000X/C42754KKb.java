package p000X;

import android.content.Context;
import com.facebook.dsp.core.ColorData;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.KKb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42754KKb implements InterfaceC44798L6c {
    public EnumC41571rt A00;
    public Integer A01;

    @Override // p000X.InterfaceC44386Kvp
    public /* bridge */ /* synthetic */ Object CsN(Context context, InterfaceC44222Kt4 interfaceC44222Kt4) {
        Object obj;
        List listA07;
        EnumC39850Ivv enumC39850Ivv;
        Object obj2;
        int iA03;
        IFY ify;
        IFY ify2;
        boolean zA0Q = C24750yX.A0Q(0, context, interfaceC44222Kt4);
        if (!IFY.A00(zA0Q ? 1 : 0, interfaceC44222Kt4) || (ify2 = (IFY) interfaceC44222Kt4) == null || (obj = ify2.A00) == null) {
            obj = EnumC84963xC.A0R;
        }
        switch (this.A01.intValue()) {
            case 0:
                listA07 = C24750yX.A07(obj);
                enumC39850Ivv = EnumC39850Ivv.A02;
                break;
            case 1:
                listA07 = C24750yX.A07(obj);
                enumC39850Ivv = EnumC39850Ivv.A04;
                break;
            case 2:
                listA07 = C24750yX.A07(obj);
                enumC39850Ivv = EnumC39850Ivv.A0D;
                break;
            case 3:
                listA07 = C24750yX.A07(obj);
                enumC39850Ivv = EnumC39850Ivv.A0E;
                break;
            case 4:
                listA07 = C24750yX.A07(obj);
                enumC39850Ivv = EnumC39850Ivv.A0I;
                break;
            case 5:
                listA07 = C24750yX.A07(obj);
                enumC39850Ivv = EnumC39850Ivv.A0M;
                break;
            default:
                throw C18N.A16();
        }
        C2I2 c2i2A01 = C41989JtK.A01(enumC39850Ivv, listA07);
        EnumC41571rt enumC41571rt = this.A00;
        C24750yX.A0G(enumC41571rt, 2);
        if (!IFY.A00(zA0Q ? 1 : 0, interfaceC44222Kt4) || (ify = (IFY) interfaceC44222Kt4) == null || (obj2 = ify.A00) == null) {
            obj2 = EnumC84963xC.A0R;
        }
        Iterator it = C24750yX.A07(obj2).iterator();
        while (true) {
            if (it.hasNext()) {
                ColorData colorDataAGr = AbstractC36438HSt.A0c(it).AGr(enumC41571rt);
                if (colorDataAGr != null) {
                    iA03 = interfaceC44222Kt4.BWM() ? colorDataAGr.A00 : colorDataAGr.A01;
                }
            } else {
                iA03 = AbstractC22353AkE.A03(context, enumC41571rt);
            }
        }
        return AbstractC41133Jci.A01(c2i2A01, ((EnumC40076Izq) c2i2A01.A04).value, JC1.A00(c2i2A01.A03), iA03);
    }
}

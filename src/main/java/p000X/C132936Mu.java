package p000X;

import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* renamed from: X.6Mu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C132936Mu extends C51017Oib {
    @Override // p000X.C51017Oib, p000X.InterfaceC56065RvF
    public InterfaceC164687mb[] AKK() throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        if (!AbstractC116625dy.A02(EnumC116615dx.A0q)) {
            InterfaceC164687mb[] interfaceC164687mbArrAKK = super.AKK();
            C24750yX.A0C(interfaceC164687mbArrAKK);
            return interfaceC164687mbArrAKK;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C6ON(new R0P(new RI6()), null, this.A01));
        if (this.A02) {
            arrayList.add(new R0P(new RI4()));
        }
        if (this.A03) {
            arrayList.add(new R0P(new RI5()));
        }
        if (this.A04) {
            try {
                Object objNewInstance = Class.forName("X.RHw").getConstructor(null).newInstance(null);
                C24750yX.A0K(objNewInstance, "null cannot be cast to non-null type fb.androidx.media3.extractor.Extractor");
                arrayList.add(new R0P((InterfaceC55963RtL) objNewInstance));
            } catch (Exception e) {
                Log.e("M3MHeroExtractorFactory", AbstractC50862Ofx.A00(155), e);
            }
        }
        return (InterfaceC164687mb[]) arrayList.toArray(new InterfaceC164687mb[0]);
    }
}

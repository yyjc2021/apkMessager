package p000X;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9MD */
/* loaded from: classes5.dex */
public final class C9MD extends C1H4 {
    public FbUserSession A00;
    public C1GB A01;
    public InterfaceC22278Aiy A02;
    public InterfaceC22348Ak9 A03;
    public C207189sQ A04;
    public InterfaceC165467o1 A05;
    public ImmutableList A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C188138tl c188138tl;
        C24750yX.A0G(c479229a, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C44101wk c44101wk = new C44101wk(c41681s6);
        ImmutableList immutableList = this.A06;
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList);
        Iterator<E> it = immutableList.iterator();
        while (it.hasNext()) {
            InterfaceC164647mX interfaceC164647mX = (InterfaceC164647mX) it.next();
            C24750yX.A0F(interfaceC164647mX);
            Capabilities capabilities = Capabilities.A02;
            C6ER c6er = C6ER.A05;
            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
            arrayListA1R.add(AbstractC165637oT.A0q(capabilities, c6er, interfaceC164647mX));
        }
        InterfaceC164647mX interfaceC164647mX2 = (InterfaceC164647mX) AbstractC12100Xa.A0V(immutableList);
        int i = 0;
        boolean z = interfaceC164647mX2 != null ? ((AbstractC187088rA) interfaceC164647mX2).A0F : false;
        FbUserSession fbUserSession = this.A00;
        Context contextA00 = C41681s6.A00(c41681s6);
        InterfaceC22348Ak9 interfaceC22348Ak9 = this.A03;
        InterfaceC22278Aiy interfaceC22278Aiy = this.A02;
        InterfaceC165467o1 interfaceC165467o1 = this.A05;
        C207189sQ c207189sQ = this.A04;
        boolean z2 = this.A07;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0J(interfaceC22348Ak9, interfaceC22278Aiy);
        C24750yX.A0G(c207189sQ, 5);
        C167377sO c167377sO = new C167377sO(contextA00);
        List listA1E = AbstractC93734aB.A1E(new InterfaceC165467o1[]{new C168137tj(interfaceC22278Aiy, interfaceC22348Ak9, AbstractC144746pK.A00, StringTreeSet.OFFSET_BASE_ENCODING), new C7sP(c167377sO), interfaceC165467o1, new C169387vr(interfaceC22348Ak9, c167377sO)});
        C168337u4 c168337u4 = C168337u4.A03;
        AnonymousClass706 anonymousClass706 = new AnonymousClass706();
        C5W3 c5w3 = C5W3.A0U;
        if (z2) {
            C21452ANg c21452ANg = new C21452ANg();
            c21452ANg.A00 = 5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c188138tl = new C188138tl(c207189sQ, c21452ANg, 110);
        } else {
            c188138tl = null;
        }
        C168367u7 c168367u7A00 = C168367u7.A00(c5w3, anonymousClass706, new C169287vh(c188138tl, new C169277vg(), interfaceC22348Ak9, null, AnonymousClass277.VERTICAL, true, false, false, false, false, false, false, false, false, false, false));
        C1508770g c1508770g = new C1508770g();
        c1508770g.A00(AnonymousClass709.A0e, listA1E);
        c1508770g.A00 = C18N.A0c();
        C168337u4 c168337u42 = new C168337u4(new C168377u8(c1508770g), c168367u7A00);
        C28u c28u = z ? C28u.FLEX_END : C28u.FLEX_START;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Iterator it2 = arrayListA1R.iterator();
        while (it2.hasNext()) {
            it2.next();
            int i2 = i + 1;
            if (i < 0) {
                AbstractC16250gj.A1L();
                throw C0RU.createAndThrow();
            }
            C2GO c2goA00 = C2GL.A00(c44101wk);
            C6BA c6ba = C6BA.A00;
            C24750yX.A0D(c6ba);
            c2goA00.A2P(AbstractC169227va.A00(c44101wk, c6ba, (InterfaceC21908AcS) arrayListA1R.get(i), c168337u42, arrayListA1R, i));
            c2goA00.A1y(AnonymousClass277.BOTTOM, 8);
            c2h4A0V.A00(c2goA00.A2N());
            i = i2;
        }
        c2h4A0V.A00(this.A01);
        return C2H5.A0P(c41681s6, c2h4A0V, c28u);
    }
}

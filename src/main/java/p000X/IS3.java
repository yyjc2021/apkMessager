package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.ContextChain;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.List;

/* loaded from: classes8.dex */
public final class IS3 extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A02;

    public IS3() {
        super("NTImageComponent");
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        L02 l02 = this.A01;
        C118825ig c118825ig = this.A02;
        L02 l02B0l = l02.B0l(55);
        if (l02B0l == null) {
            return null;
        }
        boolean z = l02.getBoolean(99, false);
        String strBGC = l02.BGC(56, "COVER");
        int iAf3 = l02.Af3(c118825ig, 78, 105, 0);
        ContextChain contextChain = (ContextChain) c41681s6.A0M(ContextChain.class);
        List listA00 = JG7.A00(l02, 89);
        ContextChain contextChain2 = contextChain;
        for (int i = 0; i < listA00.size(); i++) {
            String strA0w = C18N.A0w(listA00, i);
            if (strA0w != null) {
                String[] strArrSplit = strA0w.split(":");
                if (strArrSplit.length == 2) {
                    contextChain = new ContextChain(contextChain2, strArrSplit[0], strArrSplit[1]);
                    contextChain2 = contextChain;
                }
            }
        }
        AbstractC88894Cm abstractC88894CmACZ = C36597Ha8.A06(l02B0l, c118825ig).ACZ("COVER".equals(l02.BGC(56, "COVER")) ? AbstractC36435HSq.A0X(l02.Ap7(94, 0.5f), l02.Ap7(95, 0.5f)) : null, contextChain, c41681s6, strBGC, iAf3);
        abstractC88894CmACZ.A28("android.widget.ImageView");
        if (z) {
            AnonymousClass205 anonymousClass205A0J = abstractC88894CmACZ.A00.A0J();
            anonymousClass205A0J.A0A = true;
            C42051so c42051soA02 = AnonymousClass205.A02(anonymousClass205A0J);
            c42051soA02.A03 = 180.0f;
            c42051soA02.A0H |= 67108864;
        }
        return abstractC88894CmACZ.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}

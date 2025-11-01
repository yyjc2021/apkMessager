package p000X;

import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;

/* loaded from: classes8.dex */
public final class ISM extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public L02 A01;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C118825ig A02;

    public ISM() {
        super("NTTapActionWrapperComponent");
    }

    @Override // p000X.AbstractC63432tz
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean z;
        switch (c89744Gn.A01) {
            case -1824988210:
                C112665Pu c112665Pu = (C112665Pu) obj;
                Object[] objArr = c89744Gn.A03;
                AbstractC41993JtO abstractC41993JtO = (AbstractC41993JtO) objArr[0];
                AbstractC41993JtO abstractC41993JtO2 = (AbstractC41993JtO) objArr[1];
                View view = c112665Pu.A01;
                MotionEvent motionEvent = c112665Pu.A00;
                if (motionEvent.getAction() == 1 && abstractC41993JtO != null) {
                    abstractC41993JtO.A06();
                    view.performClick();
                } else if (motionEvent.getAction() == 0 && abstractC41993JtO2 != null) {
                    abstractC41993JtO2.A06();
                }
            case -1615766424:
                z = true;
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                break;
            case 389827567:
                Object[] objArr2 = c89744Gn.A03;
                AbstractC41993JtO abstractC41993JtO3 = (AbstractC41993JtO) objArr2[0];
                AbstractC41993JtO abstractC41993JtO4 = (AbstractC41993JtO) objArr2[1];
                MotionEvent motionEvent2 = ((C133776Qc) obj).A00;
                motionEvent2.toString();
                if (motionEvent2.getAction() == 1 && abstractC41993JtO3 != null) {
                    abstractC41993JtO3.A06();
                } else if (motionEvent2.getAction() == 0 && abstractC41993JtO4 != null) {
                    abstractC41993JtO4.A06();
                }
                z = false;
                break;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) {
        L02 l02 = this.A01;
        C118825ig c118825ig = this.A02;
        L02 l02A02 = L02.A02(l02);
        if (l02A02 == null) {
            return null;
        }
        AbstractC88894Cm abstractC88894CmA00 = C36597Ha8.A00(c41681s6, l02A02, c118825ig);
        AbstractC41993JtO abstractC41993JtOA05 = C36597Ha8.A05(l02, c118825ig, 54);
        AbstractC41993JtO abstractC41993JtOA052 = C36597Ha8.A05(l02, c118825ig, 59);
        if (l02.getBoolean(48, true)) {
            abstractC88894CmA00.A1e(c41681s6.A0E(ISM.class, "NTTapActionWrapperComponent", -1615766424));
            abstractC88894CmA00.A1i(c41681s6.A0G(ISM.class, "NTTapActionWrapperComponent", new Object[]{abstractC41993JtOA05, abstractC41993JtOA052}, -1824988210));
            AbstractC22354AkF.A1H(abstractC88894CmA00, c41681s6, ISM.class, "NTTapActionWrapperComponent", 744681735);
        } else {
            abstractC88894CmA00.A1e(c41681s6.A0G(ISM.class, "NTTapActionWrapperComponent", new Object[]{abstractC41993JtOA05, abstractC41993JtOA052}, 389827567));
            abstractC88894CmA00.A1i(c41681s6.A0G(ISM.class, "NTTapActionWrapperComponent", new Object[]{abstractC41993JtOA05, abstractC41993JtOA052}, -1824988210));
        }
        return abstractC88894CmA00.A2N();
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A02, this.A00, this.A01};
    }
}

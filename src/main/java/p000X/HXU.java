package p000X;

import android.content.Context;

/* loaded from: classes8.dex */
public abstract class HXU {
    public static final Integer A00(Context context) {
        Integer num;
        C24750yX.A0G(context, 0);
        if (AbstractC36544HXx.A00) {
            Context context2 = AbstractC36544HXx.A01;
            C22681Aph c22681Aph = C22681Aph.A00;
            C36541HXu c36541HXu = C36541HXu.A00;
            C36543HXw c36543HXw = C36543HXw.A00;
            C36542HXv c36542HXv = C36542HXv.A00;
            C36545HXy c36545HXy = C36545HXy.A00;
            JGD jgd = new JGD();
            HY2 hy2 = HY2.A00;
            HY0 hy0 = new HY0(context2, new C44890LAj(AbstractC36544HXx.A02), c36541HXu, c22681Aph, c36542HXv, c36545HXy, new JG8(), hy2, HY3.A00, HY1.A00, c36543HXw, jgd);
            synchronized (HY0.class) {
                HY0.A0D = hy0;
                HY4 hy4 = HY0.A0C;
                C24750yX.A0G(hy4, 0);
                HY5.A00 = hy4;
            }
            AbstractC36971HgL.A00 = new C36972HgM();
            C36848HeJ c36848HeJ = (C36848HeJ) AbstractC272018e.A05(115549);
            C24750yX.A0G(c36848HeJ, 0);
            HY6.A00 = c36848HeJ;
            AbstractC36544HXx.A00 = false;
            num = C0RG.A01;
        } else {
            num = C0RG.A00;
        }
        C24750yX.A0C(num);
        return num;
    }
}

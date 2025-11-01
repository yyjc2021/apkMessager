package p000X;

import android.graphics.drawable.Drawable;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchiveReaction;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dx4 */
/* loaded from: classes6.dex */
public final class C29711Dx4 extends C0RQ implements Function1 {
    public final /* synthetic */ C03G $msgrQuicksnapReactionAnimationController;
    public final /* synthetic */ int[] $reactionAnimationCoordinates;
    public final /* synthetic */ C2H4 $this_Column;
    public final /* synthetic */ C25059Bpo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29711Dx4(C2H4 c2h4, C25059Bpo c25059Bpo, C03G c03g, int[] iArr) {
        super(1);
        this.$msgrQuicksnapReactionAnimationController = c03g;
        this.this$0 = c25059Bpo;
        this.$reactionAnimationCoordinates = iArr;
        this.$this_Column = c2h4;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        float f;
        S3Y s3y = (S3Y) obj;
        C24750yX.A0G(s3y, 0);
        this.$msgrQuicksnapReactionAnimationController.element = ((HTL) C271918d.A00(616).get()).A0s(s3y);
        C27161Cps c27161Cps = (C27161Cps) this.$msgrQuicksnapReactionAnimationController.element;
        if (c27161Cps != null) {
            C25059Bpo c25059Bpo = this.this$0;
            long j = C25059Bpo.A07;
            List list = c25059Bpo.A02.A07;
            ArrayList<String> arrayListA1R = AnonymousClass177.A1R(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayListA1R.add(((MsgrQuicksnapArchiveReaction) it.next()).A01);
            }
            int[] iArr = this.$reactionAnimationCoordinates;
            float f2 = iArr[0];
            float f3 = iArr[1];
            float fA02 = (AbstractC165617oR.A02(this.$this_Column, C25059Bpo.A07) / 2) + iArr[2];
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            int size = 30 / arrayListA1R.size();
            ArrayList arrayListA0u = AnonymousClass001.A0u(arrayListA1R.size() * size);
            for (String str : arrayListA1R) {
                if (str.length() != 0) {
                    for (int i = 0; i < size; i++) {
                        float f4 = size > 1 ? (((f3 - f2) * i) / (size - 1)) + f2 : (f2 + f3) / 2.0f;
                        Drawable drawableAlc = ((C2IP) AbstractC165627oS.A0y(c27161Cps.A00)).Alc(str, AbstractC143086mX.A00);
                        if (drawableAlc != null) {
                            C25813CDz c25813CDz = new C25813CDz(drawableAlc);
                            float fA00 = AbstractC22624Aom.A00(-700.0f);
                            float fA002 = AbstractC22624Aom.A00(-750.0f);
                            float f5 = (f2 + f3) / 2.0f;
                            float f6 = (f3 - f2) / 2.0f;
                            float fA01 = f6 > 0.0f ? AbstractC066207a.A01(AbstractC165607oQ.A01(f4, f5) / f6, 0.0f, 1.0f) : 0.0f;
                            float f7 = f4 < f5 ? -1.0f : 1.0f;
                            float f8 = 300.0f;
                            if (fA01 > 0.9f) {
                                f = 500.0f;
                                if (f7 < 0.0f) {
                                    f8 = -500.0f;
                                    f = -300.0f;
                                }
                            } else {
                                f = 300.0f;
                                f8 = -300.0f;
                            }
                            c25813CDz.A00 = new C59125Tid(fA00, fA002);
                            AbstractC22364AkP.A15(c25813CDz, f4, fA02);
                            c25813CDz.A03 = new C59125Tid(-720.0f, 720.0f);
                            c25813CDz.A05 = new C59125Tid(f8, f);
                            c25813CDz.A06 = new C59125Tid(-500.0f, 0.0f);
                            ((C59124Tic) c25813CDz).A00 = 10L;
                            arrayListA0u.add(c25813CDz);
                        }
                    }
                }
            }
            if (!arrayListA0u.isEmpty()) {
                Collections.shuffle(arrayListA0u);
                Iterator itA0z = C18N.A0z(arrayListA0u);
                while (itA0z.hasNext()) {
                    c27161Cps.A01.A02((C59124Tic) C18N.A0o(itA0z));
                }
            }
        }
        return C0Es.A00;
    }
}

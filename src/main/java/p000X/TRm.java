package p000X;

import com.facebook.hyperthrift.HyperThriftBase;
import com.facebook.systrace.SystraceMessage;
import com.facebook.tigon.tigonhuc.HucClient;
import com.google.common.base.Preconditions;
import java.util.AbstractCollection;
import java.util.AbstractList;
import java.util.AbstractMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes11.dex */
public final class TRm {
    public C51280OpE A00;
    public AbstractC30253EFc A01;

    public static void A00(HyperThriftBase hyperThriftBase, TRm tRm, String str) {
        SystraceMessage.A00(SystraceMessage.A00, AbstractC76793hO.A00(HucClient.BODY_UPLOAD_TIMEOUT_SECONDS), 4L).A01(str, "type");
        try {
            C56344S1w c56344S1wA00 = tRm.A00.A00(str);
            Object[] objArr = hyperThriftBase.A01;
            AbstractC30253EFc abstractC30253EFc = tRm.A01;
            abstractC30253EFc.A0r();
            C56345S1y[] c56345S1yArr = c56344S1wA00.A02;
            int length = c56345S1yArr.length;
            for (int i = 0; i < length; i++) {
                C56345S1y c56345S1y = c56345S1yArr[i];
                Object obj = objArr[i];
                if (obj != null && obj != HyperThriftBase.A02) {
                    A01(tRm, c56345S1y, obj);
                }
            }
            abstractC30253EFc.A0q();
            abstractC30253EFc.A0s();
        } finally {
            AbstractC56339S1j.A00();
        }
    }

    public static void A01(TRm tRm, C56345S1y c56345S1y, Object obj) {
        String str = c56345S1y.A01;
        if (str == null) {
            str = "";
        }
        AbstractC30253EFc abstractC30253EFc = tRm.A01;
        S1x s1x = c56345S1y.A00;
        abstractC30253EFc.A0y(ECF.A0z(str, AbstractC57473So5.A00(s1x.A00), c56345S1y.A02));
        tRm.A02(s1x, obj);
    }

    private void A02(S1x s1x, Object obj) {
        switch (s1x.A00) {
            case 2:
                AbstractC30253EFc.A0H(this.A01, (Boolean) obj);
                break;
            case 3:
                this.A01.A0t(((Number) obj).byteValue());
                break;
            case 4:
                this.A01.A0u(AbstractC50863Ofy.A01(obj));
                break;
            case 6:
                this.A01.A13(((Number) obj).shortValue());
                break;
            case 8:
            case 16:
                AbstractC30253EFc.A0J(this.A01, (Number) obj);
                break;
            case 10:
                C18Q.A0T(this.A01, (Number) obj);
                break;
            case 11:
                this.A01.A12((String) obj);
                break;
            case 12:
                A00((HyperThriftBase) obj, this, s1x.A03);
                break;
            case 13:
                AbstractMap abstractMap = (AbstractMap) obj;
                int size = abstractMap.size();
                AbstractC30253EFc abstractC30253EFc = this.A01;
                S1x s1x2 = s1x.A01;
                Preconditions.checkNotNull(s1x2);
                byte bA00 = AbstractC57473So5.A00(s1x2.A00);
                S1x s1x3 = s1x.A02;
                Preconditions.checkNotNull(s1x3);
                abstractC30253EFc.A10(new C56341S1p(bA00, AbstractC57473So5.A00(s1x3.A00), size));
                Iterator itA10 = AnonymousClass001.A10(abstractMap);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    A02(s1x2, entryA13.getKey());
                    A02(s1x3, entryA13.getValue());
                }
                break;
            case 14:
                AbstractCollection abstractCollection = (AbstractCollection) obj;
                int size2 = abstractCollection.size();
                AbstractC30253EFc abstractC30253EFc2 = this.A01;
                S1x s1x4 = s1x.A01;
                Preconditions.checkNotNull(s1x4);
                abstractC30253EFc2.A11(new C8NL(size2, AbstractC57473So5.A00(s1x4.A00)));
                Iterator it = abstractCollection.iterator();
                while (it.hasNext()) {
                    A02(s1x4, it.next());
                }
                break;
            case 15:
                AbstractList abstractList = (AbstractList) obj;
                int size3 = abstractList.size();
                AbstractC30253EFc abstractC30253EFc3 = this.A01;
                S1x s1x5 = s1x.A01;
                Preconditions.checkNotNull(s1x5);
                abstractC30253EFc3.A0z(new C83453u7(size3, AbstractC57473So5.A00(s1x5.A00)));
                for (int i = 0; i < size3; i++) {
                    A02(s1x5, abstractList.get(i));
                }
                break;
            case 19:
                this.A01.A0v(C18N.A00(obj));
                break;
            case 20:
                this.A01.A15((byte[]) obj);
                break;
        }
    }
}
